/* Central data store: loads bundled JSON (or imported overrides from IndexedDB),
 * builds the browse trees, search index, and scope filters.
 * DOM-free so it can be unit-tested in Node.
 */
(function (root, factory) {
  if (typeof module === 'object' && module.exports) module.exports = factory();
  else root.QBStore = factory();
}(typeof self !== 'undefined' ? self : this, function () {
  'use strict';

  var S = {
    questions: [], byId: {}, sheets: [],
    outlineTree: [], sourceTree: [],
    primers: [], primerByPath: {}, primerTitleIndex: {},
    meta: {}, settings: { theme: 'auto', newPerDay: 20, shuffleOptions: true, shuffleSeed: 1 },
    edits: new Map(),
    importedBankInfo: null, importedPrimersInfo: null
  };

  function lc(s) { return (s || '').toLowerCase().trim(); }

  // ---------- tree building ----------
  function buildTrees(taxonomy) {
    // Deep-copy outline skeleton and attach qid arrays
    var semesters = (taxonomy.semesters || []).map(function (sem) {
      return {
        name: sem.name,
        courses: sem.courses.map(function (c) {
          return {
            name: c.name, group: c.group || 'OTHER',
            topics: c.topics.map(function (t) {
              return {
                name: t.name,
                subtopics: t.subtopics.map(function (st) {
                  return {
                    name: st.name,
                    subsubtopics: (st.subsubtopics || []).map(function (ss) { return { name: ss.name, qids: [] }; }),
                    qids: []
                  };
                }),
                qids: [] // direct attachments (no/unknown subtopic)
              };
            })
          };
        })
      };
    });

    // Index the outline two ways. The COURSE index is the one that decides where a card
    // goes: a card carries a Subject Area, and that is the folder it belongs in. The topic
    // index is only a fallback for a card that has no Subject Area at all.
    //
    // This used to be the other way round - placement was by topic NAME, looked up globally
    // and first-wins - which meant the card's own Subject Area was ignored, and a topic the
    // outline had not heard of sent the card to "Other / untagged" no matter what folder the
    // reader had chosen for it. Choosing a folder has to put the card in that folder.
    var courseIdx = {}, topicIdx = {};
    semesters.forEach(function (sem) {
      sem.courses.forEach(function (c) {
        if (!courseIdx[lc(c.name)]) courseIdx[lc(c.name)] = c;
        c.topics.forEach(function (t) {
          if (!topicIdx[lc(t.name)]) topicIdx[lc(t.name)] = { topic: t, course: c, sem: sem };
        });
      });
    });

    // Find a topic under a course, creating it if the outline has not got it yet. A topic
    // invented here sits at the end of its course, which keeps the outline's own order.
    function topicUnder(course, name) {
      var want = name || 'General';   // a card filed without a topic sits under its subject's General
      var t = course.topics.find(function (x) { return lc(x.name) === lc(want); });
      if (!t) { t = { name: want, subtopics: [], qids: [] }; course.topics.push(t); }
      return t;
    }

    // Per-group bucket for topics not present in the outline
    var extraCourses = {}; // group -> course node
    function extraCourse(group) {
      if (!extraCourses[group]) extraCourses[group] = { name: group + ' — other topics', group: group, topics: [] };
      return extraCourses[group];
    }

    var sourceGroups = {}; // group -> {group, sheets: {name: qids[]}}

    S.questions.forEach(function (q) {
      // source tree
      var sg = sourceGroups[q.group] = sourceGroups[q.group] || { group: q.group, sheets: {} };
      (sg.sheets[q.sheet] = sg.sheets[q.sheet] || []).push(q.id);

      // outline tree - the card's Subject Area chooses the course, and the topic is created
      // under it when the outline does not already carry it
      var tNode;
      var course = courseIdx[lc(q.subjectArea)];
      if (course) {
        tNode = topicUnder(course, q.topic);
      } else {
        var hit = q.subjectArea ? null : topicIdx[lc(q.topic)];
        tNode = hit ? hit.topic : topicUnder(extraCourse(q.group), q.topic);
      }
      // a card may carry several subtopics ("A; B; C") or sub-subtopics ("X; Y"); it is listed under each of them
      var stNames = subtopicsOf(q).filter(function (n) { return lc(n) !== lc(tNode.name); });
      var ssNames = subsubtopicsOf(q);
      if (stNames.length) {
        stNames.forEach(function (stName) {
          var st = tNode.subtopics.find(function (x) { return lc(x.name) === lc(stName); });
          if (!st) { st = { name: stName, subsubtopics: [], qids: [] }; tNode.subtopics.push(st); }
          if (ssNames.length) {
            var matchedAny = false;
            ssNames.forEach(function (ssName) {
              var ss = st.subsubtopics.find(function (x) { return lc(x.name) === lc(ssName); });
              if (!ss && stNames.length === 1) {
                ss = { name: ssName, qids: [] };
                st.subsubtopics.push(ss);
              }
              if (ss) { ss.qids.push(q.id); matchedAny = true; }
            });
            if (!matchedAny) st.qids.push(q.id);
          } else {
            st.qids.push(q.id);
          }
        });
      } else {
        tNode.qids.push(q.id);
      }
    });

    // Append extras semester if any
    var extras = Object.keys(extraCourses);
    if (extras.length) {
      semesters.push({ name: 'Other / untagged', courses: extras.sort().map(function (g) { return extraCourses[g]; }) });
    }

    // prune empty sub-subtopics/subtopics/topics/courses/semesters & compute counts
    semesters.forEach(function (sem) {
      sem.courses.forEach(function (c) {
        c.topics.forEach(function (t) {
          t.subtopics.forEach(function (st) {
            st.subsubtopics = (st.subsubtopics || []).filter(function (ss) { return ss.qids.length; });
            var seenSt = {};
            st.qids.forEach(function (id) { seenSt[id] = 1; });
            st.subsubtopics.forEach(function (ss) { ss.qids.forEach(function (id) { seenSt[id] = 1; }); });
            st.count = Object.keys(seenSt).length;
          });
          t.subtopics = t.subtopics.filter(function (st) { return st.count > 0; });
          // a card under multiple subtopics/sub-subtopics still counts once
          var seenQ = {};
          t.qids.forEach(function (id) { seenQ[id] = 1; });
          t.subtopics.forEach(function (st) {
            st.qids.forEach(function (id) { seenQ[id] = 1; });
            st.subsubtopics.forEach(function (ss) { ss.qids.forEach(function (id) { seenQ[id] = 1; }); });
          });
          t.count = Object.keys(seenQ).length;
        });
        c.topics = c.topics.filter(function (t) { return t.count > 0; });
        c.count = c.topics.reduce(function (a, t) { return a + t.count; }, 0);
      });
      sem.courses = sem.courses.filter(function (c) { return c.count > 0; });
      sem.count = sem.courses.reduce(function (a, c) { return a + c.count; }, 0);
    });
    S.outlineTree = semesters.filter(function (sem) { return sem.count > 0; });

    S.sourceTree = Object.keys(sourceGroups).sort().map(function (g) {
      var sg = sourceGroups[g];
      return {
        group: g,
        sheets: Object.keys(sg.sheets).map(function (n) { return { name: n, qids: sg.sheets[n] }; }),
        count: Object.keys(sg.sheets).reduce(function (a, n) { return a + sg.sheets[n].length; }, 0)
      };
    });
  }

  function collectQids(node) {
    var out = [];
    (function walk(n) {
      if (!n) return;
      if (Array.isArray(n.qids)) out = out.concat(n.qids);
      ['subsubtopics', 'subtopics', 'topics', 'courses', 'sheets'].forEach(function (k) {
        if (Array.isArray(n[k])) n[k].forEach(walk);
      });
    })(node);
    var seen = {};
    return out.filter(function (id) { if (seen[id]) return false; seen[id] = 1; return true; });
  }

  /** The subtopics of a card, as a list. The Subtopic field holds them joined with "; ". */
  function subtopicsOf(q) {
    var seen = {}, out = [];
    String((q && q.subtopic) || '').split(/\s*;\s*/).forEach(function (n) {
      n = n.trim();
      if (n && !seen[lc(n)]) { seen[lc(n)] = 1; out.push(n); }
    });
    return out;
  }

  /** The sub-subtopics of a card, as a list. The Sub-subtopic field holds them joined with "; ". */
  function subsubtopicsOf(q) {
    var seen = {}, out = [];
    String((q && q.subsubtopic) || '').split(/\s*;\s*/).forEach(function (n) {
      n = n.trim();
      if (n && !seen[lc(n)]) { seen[lc(n)] = 1; out.push(n); }
    });
    return out;
  }

  // ---------- primers ----------
  function indexPrimers(notes) {
    S.primers = notes || [];
    S.primerByPath = {}; S.primerTitleIndex = {};
    S.primers.forEach(function (n) {
      S.primerByPath[n.path] = n;
      var tkey = lc(n.title);
      var prev = S.primerTitleIndex[tkey];
      if (!prev || n.path.split('/').length < prev.path.split('/').length) {
        S.primerTitleIndex[tkey] = n;
      }
      // Also index without numbering prefixes like "3.2 " or "07 - "
      var stripped = lc(n.title).replace(/^[\d.]+\s*[-–—]?\s*/, '');
      if (stripped && !S.primerTitleIndex[stripped]) S.primerTitleIndex[stripped] = n;
    });
  }

  function resolveWikilink(target) {
    var raw = target.split('|')[0].split('#')[0].replace(/\\+\s*$/, '').trim();
    var t = lc(raw);
    var candidates = [t];
    // filenames are Windows-sanitized (: * ? etc. -> '-'); try that form too
    var sanitized = t.replace(/[\\/:*?"<>|]/g, '-');
    if (sanitized !== t) candidates.push(sanitized);
    if (t.indexOf('/') !== -1) candidates.push(t.slice(t.lastIndexOf('/') + 1)); // path-style link -> basename
    for (var i = 0; i < candidates.length; i++) {
      var c = candidates[i];
      var hit = S.primerTitleIndex[c] || S.primerTitleIndex[c.replace(/^[\d.]+\s*[-–—]?\s*/, '')];
      if (hit) return hit;
    }
    // last resort: suffix match against full note paths
    var suffix = t + '.md';
    for (var j = 0; j < S.primers.length; j++) {
      var pth = lc(S.primers[j].path);
      if (pth === suffix || pth.slice(-suffix.length - 1) === '/' + suffix) return S.primers[j];
    }
    return null;
  }

  // ---------- search ----------
  function searchQuestions(query, limit) {
    var q = lc(query);
    if (!q) return [];
    var terms = q.split(/\s+/).filter(Boolean);
    var out = [];
    for (var i = 0; i < S.questions.length; i++) {
      var it = S.questions[i];
      var hay = it._hay || (it._hay = lc(it.q + ' ' + it.answerText + ' ' + it.topic + ' ' + it.subtopic + ' ' + (it.subsubtopic || '')));
      var ok = true, score = 0;
      for (var t = 0; t < terms.length; t++) {
        var pos = hay.indexOf(terms[t]);
        if (pos === -1) { ok = false; break; }
        score += (pos < it.q.length ? 2 : 1);
      }
      if (ok) out.push({ item: it, score: score });
      if (out.length > 800) break;
    }
    out.sort(function (a, b) { return b.score - a.score; });
    return out.slice(0, limit || 50).map(function (x) { return x.item; });
  }

  function searchPrimers(query, limit) {
    var q = lc(query);
    if (!q) return [];
    var terms = q.split(/\s+/).filter(Boolean);
    var out = [];
    S.primers.forEach(function (n) {
      var hayT = lc(n.title), hayB = lc(n.body);
      var ok = true, score = 0;
      terms.forEach(function (t) {
        if (hayT.indexOf(t) !== -1) score += 5;
        else if (hayB.indexOf(t) !== -1) score += 1;
        else ok = false;
      });
      if (ok) out.push({ item: n, score: score });
    });
    out.sort(function (a, b) { return b.score - a.score; });
    return out.slice(0, limit || 30).map(function (x) { return x.item; });
  }

  // ---------- selection trees (card / quiz filters) ----------
  /* Two pickable axes over the same questions:
   *   taxonomy: Subject Area > Topic > Subtopic   (the semester layer is flattened away)
   *   source:   Group > Sheet
   * Every node carries a stable key and the qids it OWNS, so a Set of checked keys
   * maps straight back to a set of questions (selectionQids). Counts match Browse
   * because both are built from the same outline/source trees.
   */
  // A card filed under several subtopics ("A; B; C") sits in each of them, so a node's count
  // is the number of DIFFERENT cards under it (same rule as Browse), not a sum of its children.
  function selNodeQids(n, out) {
    n.qids.forEach(function (id) { out.add(id); });
    n.children.forEach(function (c) { selNodeQids(c, out); });
    return out;
  }
  function countSelNodes(nodes) {
    nodes.forEach(function (n) {
      countSelNodes(n.children);
      n.count = selNodeQids(n, new Set()).size;
    });
  }
  function selectionTrees() {
    if (S._selTrees) return S._selTrees;
    var tax = [], byArea = {};
    S.outlineTree.forEach(function (sem) {
      sem.courses.forEach(function (c) {
        var akey = 'a:' + c.name;
        var area = byArea[akey];
        if (!area) { area = byArea[akey] = { key: akey, label: c.name, qids: [], children: [] }; tax.push(area); }
        c.topics.forEach(function (t) {
          var tkey = akey + '>t:' + t.name;
          var tn = { key: tkey, label: t.name, qids: t.qids.slice(), children: [] };
          t.subtopics.forEach(function (st) {
            var stkey = tkey + '>s:' + st.name;
            tn.children.push({
              key: stkey,
              label: st.name,
              qids: st.qids.slice(),
              children: (st.subsubtopics || []).map(function (ss) {
                return { key: stkey + '>ss:' + ss.name, label: ss.name, qids: ss.qids.slice(), children: [] };
              })
            });
          });
          area.children.push(tn);
        });
      });
    });
    var src = S.sourceTree.map(function (g) {
      return {
        key: 'g:' + g.group, label: g.group, qids: [],
        children: g.sheets.map(function (sh) {
          return { key: 'g:' + g.group + '>h:' + sh.name, label: sh.name, qids: sh.qids.slice(), children: [] };
        })
      };
    });
    countSelNodes(tax); countSelNodes(src);
    S._selTrees = { taxonomy: tax, source: src };
    return S._selTrees;
  }
  // Union of the qids owned by every checked key. A checked parent contributes its
  // own directly-attached questions; its children contribute theirs.
  // A checked key means that node and EVERYTHING under it as it stands now: a topic that is
  // ticked keeps every card filed under it, including cards in subtopics created or
  // re-filed after the pick. A node whose key is not checked contributes only through
  // whichever of its children are checked.
  function selectionQids(nodes, checked) {
    var out = new Set();
    function all(n) { n.qids.forEach(function (id) { out.add(id); }); n.children.forEach(all); }
    (function walk(list) {
      list.forEach(function (n) {
        if (checked.has(n.key)) all(n);
        else walk(n.children);
      });
    })(nodes);
    return out;
  }
  // Tick every node under a ticked one, so a subtopic created after the pick shows ticked.
  function expandSelection(nodes, checked) {
    var out = new Set(checked);
    function all(n) { out.add(n.key); n.children.forEach(all); }
    (function walk(list) { list.forEach(function (n) { if (checked.has(n.key)) all(n); else walk(n.children); }); })(nodes);
    return out;
  }
  // Live per-node counts: how many of a node's questions survive the OTHER filters
  // (kind, status, bookmarks, Browse scope, the other axis). Returns key -> count.
  function countSelection(nodes, eligible) {
    var map = {}, sets = {};
    (function walk(list) {
      list.forEach(function (n) {
        walk(n.children);
        var s = new Set();   // DIFFERENT eligible cards under n: a card filed under two subtopics counts once
        n.qids.forEach(function (id) { if (eligible.has(id)) s.add(id); });
        n.children.forEach(function (k) { sets[k.key].forEach(function (id) { s.add(id); }); });
        sets[n.key] = s; map[n.key] = s.size;
      });
    })(nodes);
    return map;
  }

  // Drop keys that no longer exist (bank re-imported with a different taxonomy).
  function pruneSelection(nodes, checked) {
    var live = new Set();
    (function walk(list) { list.forEach(function (n) { live.add(n.key); walk(n.children); }); })(nodes);
    var out = new Set();
    checked.forEach(function (k) { if (live.has(k)) out.add(k); });
    return out;
  }

  // ---------- scope filtering (flashcards / lists) ----------
  /* scope: {qids?, group?, kinds? ['mcq','open'], statuses? [..], bookmarked? Set,
   *         quality? {ver, src, warn} - which trust classes to deal,
   *         excludeIds? Set, selectSets? [Set,...] - a question must appear in EVERY
   *         set (axes are ANDed; picks within one axis are ORed by set membership)} */
  // A card whose Flag opens with a capitalised warning ("KEY DISPUTED - see MY NOTES") has
  // positive evidence against it: a wrong or disputed key, a defective source, a damaged stem.
  function warningOf(q) {
    var m = /^\s*([A-Z][A-Z ]{3,}?)\s+-\s+see MY NOTES/.exec((q && q.flag) || '');
    return m ? m[1] : '';
  }

  function filterQuestions(scope) {
    var base = scope.qids
      ? scope.qids.map(function (id) { return S.byId[id]; }).filter(Boolean)
      : S.questions;
    return base.filter(function (q) {
      if (scope.group && q.group !== scope.group) return false;
      if (scope.kinds && scope.kinds.indexOf(q.kind) === -1) return false;
      if (scope.statuses && scope.statuses.indexOf(q.status) === -1) return false;
      if (scope.quality) {
        // three classes, each switched on or off: warned / fact-verified / source-only
        if (warningOf(q)) { if (!scope.quality.warn) return false; }
        else if (q.status === 'confirmed') { if (!scope.quality.ver) return false; }
        else if (!scope.quality.src) return false;
      }
      if (scope.bookmarked && !scope.bookmarked.has(q.id)) return false;
      if (scope.excludeIds && scope.excludeIds.has(q.id)) return false;
      if (scope.selectSets) {
        for (var i = 0; i < scope.selectSets.length; i++) {
          if (!scope.selectSets[i].has(q.id)) return false;
        }
      }
      return true;
    });
  }

  // ---------- loading ----------
  function fetchJson(path) {
    return fetch(path).then(function (r) {
      if (!r.ok) throw new Error(path + ': HTTP ' + r.status);
      return r.json();
    });
  }

  // The bank comes as one file per subject area (data/bank/index.json lists them); the cards
  // are put back in their original order. data/bank.json is the older single-file form.
  function loadBank() {
    return fetchJson('data/bank/index.json').then(function (ix) {
      return Promise.all(ix.parts.map(function (p) { return fetchJson('data/bank/' + p.file); })).then(function (lists) {
        var qs = [];
        lists.forEach(function (l) { for (var i = 0; i < l.length; i++) qs.push(l[i]); });
        qs.sort(function (a, b) { return a._i - b._i; });
        qs.forEach(function (q) { delete q._i; });
        return { questions: qs, sheets: ix.sheets || [] };
      });
    }, function () { return fetchJson('data/bank.json'); });
  }

  /* provider: optional {bank, taxonomy, primers, meta} for tests */
  function init(provider) {
    var pData = provider
      ? Promise.resolve(provider)
      : Promise.all([
          loadBank(), fetchJson('data/taxonomy.json'),
          fetchJson('data/primers.json'), fetchJson('data/meta.json')
        ]).then(function (r) { return { bank: r[0], taxonomy: r[1], primers: r[2], meta: r[3] }; });

    var pOverrides = (typeof QBDB !== 'undefined')
      ? Promise.all([QBDB.get('kv', 'importedBank'), QBDB.get('kv', 'importedPrimers'),
                     QBDB.get('kv', 'settings'), QBDB.getAll('edits'), QBDB.get('kv', 'tagOverrides')])
      : Promise.resolve([null, null, null, new Map(), null]);

    return Promise.all([pData, pOverrides]).then(function (r) {
      var data = r[0], ovBank = r[1][0], ovPrimers = r[1][1], settings = r[1][2];
      if (settings) Object.assign(S.settings, settings);
      S.edits = r[1][3] || new Map();

      var bank = ovBank && ovBank.questions ? ovBank : data.bank;
      S.importedBankInfo = ovBank ? { at: ovBank.importedAt, files: ovBank.files, count: ovBank.questions.length } : null;
      S.questions = bank.questions || [];
      S.sheets = bank.sheets || [];
      S.byId = {};
      S.questions.forEach(function (q) { S.byId[q.id] = q; q.kind = kindOf(q); });

      // Edits are laid over the bank BEFORE the trees are built, so a card edited into a
      // different subject area or topic appears under the new one straight away.
      S._taxonomy = data.taxonomy || { semesters: [] };
      S.tagOverrides = r[1][4] || [];
      S.tagOverrides.forEach(function (o) { applyTagOverride(S._taxonomy, o); });
      applyEdits();
      S._selTrees = null;
      buildTrees(S._taxonomy);

      var primers = ovPrimers && ovPrimers.notes ? ovPrimers.notes : (data.primers.notes || []);
      S.importedPrimersInfo = ovPrimers ? { at: ovPrimers.importedAt, count: ovPrimers.notes.length } : null;
      S.primerRenames = {};
      (data.primers.renames || []).forEach(function (r) {
        if (r && r.old && r.new) S.primerRenames[r.old] = { path: r.new, title: r.title || '' };
      });
      indexPrimers(primers);

      // image attachments always come from the bundle (md imports don't carry images)
      S.attachments = {};
      // an entry is a file name, or {name, file} when the bundled copy was
      // converted (reading-pack figures are shipped as WebP under the same stem)
      (data.primers.attachments || []).forEach(function (n) {
        if (typeof n === 'string') S.attachments[lc(n)] = 'data/attachments/' + n;
        else if (n && n.name) S.attachments[lc(n.name)] = 'data/attachments/' + n.file;
      });

      S.meta = data.meta || {};
      return S;
    });
  }

  function saveSettings() {
    if (typeof QBDB !== 'undefined') QBDB.set('kv', 'settings', S.settings);
  }

  function resolveAttachment(target) {
    var name = lc(target.split('|')[0].split('#')[0].trim());
    if (name.indexOf('/') !== -1) name = name.slice(name.lastIndexOf('/') + 1);
    return (S.attachments && S.attachments[name]) || null;
  }


  // ---------- in-app card edits ----------
  // The bundled bank is read-only. An edit is stored as an override keyed on card id and
  // laid over the question object at load, so nothing is ever lost and any edit can be
  // reverted to what the workbook says. `original` keeps the pre-edit value of every field
  // touched, which is what makes revert exact and what the export writes as the "was".

  // store.js is DOM-free so it can be unit-tested in Node, where IndexedDB does not exist.
  // Persistence is therefore optional: the in-memory map is the truth for the session and
  // QBDB, when present, makes it survive a restart.
  function dbSet(store, k, v) {
    return (typeof QBDB !== 'undefined') ? QBDB.set(store, k, v) : Promise.resolve();
  }
  function dbDel(store, k) {
    return (typeof QBDB !== 'undefined') ? QBDB.del(store, k) : Promise.resolve();
  }

  var EDITABLE = ['q', 'A', 'B', 'C', 'D', 'answer', 'answerText', 'type',
                  'subjectArea', 'topic', 'subtopic', 'subsubtopic', 'source', 'flag', 'myNotes',
                  'status', 'basis', 'correction'];

  // How a card is reviewed. A card whose Type says it is a problem to solve is a
  // problem card even when the source printed options under it; everything else with
  // options is multiple choice, and a card with no options is open.
  function isProblemType(t) { return /problem|solv|comput/i.test(t || ''); }
  function kindOf(q) {
    if (isProblemType(q.type)) return 'open';
    return Object.keys(q.choices || {}).length ? 'mcq' : 'open';
  }
  function hasChoices(q) { return !!(q && q.choices && Object.keys(q.choices).length); }

  function applyOne(id, rec) {
    var q = S.byId[id];
    if (!q || !rec || !rec.fields) return;
    Object.keys(rec.fields).forEach(function (f) {
      if (EDITABLE.indexOf(f) < 0) return;
      if (f === 'A' || f === 'B' || f === 'C' || f === 'D') {
        q.choices = q.choices || {};
        var v = (rec.fields[f] || '').trim();
        if (v) q.choices[f] = v; else delete q.choices[f];
      } else {
        q[f] = rec.fields[f];
      }
    });
    q.kind = kindOf(q);
    delete q._hay;          // the search haystack is cached per card; an edit invalidates it
    q.edited = true;
  }

  function bankValue(q, f) {
    if (/^[A-D]$/.test(f)) return ((q.choices && q.choices[f]) || '').trim();
    return (q[f] == null ? '' : String(q[f])).trim();
  }
  function applyEdits() {
    if (!S.edits || !S.edits.size) return;
    S.edits.forEach(function (rec, id) {
      // Once the PC has written an edit into the workbook, the bank already says the same
      // thing; that part of the edit is spent and is dropped here.
      var q = S.byId[id];
      if (q && rec && rec.fields) {
        var spent = Object.keys(rec.fields).filter(function (f) { return bankValue(q, f) === String(rec.fields[f] == null ? '' : rec.fields[f]).trim(); });
        if (spent.length) {
          spent.forEach(function (f) { delete rec.fields[f]; if (rec.original) delete rec.original[f]; });
          if (!Object.keys(rec.fields).length) { S.edits.delete(id); dbDel('edits', id); return; }
          dbSet('edits', id, rec);
        }
      }
      applyOne(id, rec);
    });
  }

  /** Save an edit and rebuild everything that depends on it. Returns a promise. */
  function saveEdit(id, fields, original) {
    var p = stageEdit(id, fields, original);
    return p ? p.then(function () { rebuild(); return true; }) : Promise.resolve(false);
  }

  /** Save the same kind of change on many cards (a bulk move), rebuilding once. */
  function saveEdits(list) {
    var ps = [];
    list.forEach(function (it) { var p = stageEdit(it.id, it.fields, it.original); if (p) ps.push(p); });
    return Promise.all(ps).then(function () { rebuild(); return ps.length; });
  }

  // Lay one edit over its card and persist it; the caller rebuilds the trees.
  function stageEdit(id, fields, original) {
    var q = S.byId[id];
    if (!q) return null;
    original = original || {};
    var prev = S.edits.get(id) || { fields: {}, original: {}, at: null };
    Object.keys(fields).forEach(function (f) {
      if (EDITABLE.indexOf(f) < 0) return;
      if (!(f in prev.original)) {
        prev.original[f] = (f in original) ? original[f]
          : (/^[A-D]$/.test(f) ? ((q.choices && q.choices[f]) || '') : (q[f] == null ? '' : String(q[f])));
      }
      // an edit that puts the field back to what the workbook says is not an edit
      if (String(fields[f] || '') === String(prev.original[f] || '')) {
        delete prev.fields[f];
        delete prev.original[f];
      } else {
        prev.fields[f] = fields[f];
      }
    });
    prev.at = new Date().toISOString();
    if (!Object.keys(prev.fields).length) {
      if (!S.edits.has(id)) return Promise.resolve(false);
      return revertEdit(id);
    }
    S.edits.set(id, prev);
    applyOne(id, prev);      // the live card has to change now, not on the next load
    return dbSet('edits', id, prev);
  }

  function revertEdit(id) {
    var rec = S.edits.get(id);
    if (!rec) return Promise.resolve(false);
    var q = S.byId[id];
    if (q && rec.original) {
      Object.keys(rec.original).forEach(function (f) {
        if (f === 'A' || f === 'B' || f === 'C' || f === 'D') {
          q.choices = q.choices || {};
          var v = rec.original[f];
          if (v) q.choices[f] = v; else delete q.choices[f];
        } else {
          q[f] = rec.original[f];
        }
      });
      q.kind = kindOf(q);
      delete q._hay;
      delete q.edited;
    }
    S.edits.delete(id);
    return dbDel('edits', id).then(function () { rebuild(); return true; });
  }

  /** Rebuild everything derived from the questions, after an edit changed one. */
  function rebuild() {
    S.version = (S.version || 0) + 1;    // anything cached from card placement is stale now
    S._selTrees = null;
    buildTrees(S._taxonomy || { semesters: [] });
  }

  /** The subject areas the outline defines, in outline order. */
  function subjectAreas() {
    var out = [];
    ((S._taxonomy || {}).semesters || []).forEach(function (sem) {
      (sem.courses || []).forEach(function (c) { if (out.indexOf(c.name) < 0) out.push(c.name); });
    });
    return out;
  }

  /** The topics that a subject area owns, and their subtopics. Empty when unknown. */
  function topicsFor(area) {
    var out = [];
    ((S._taxonomy || {}).semesters || []).forEach(function (sem) {
      (sem.courses || []).forEach(function (c) {
        if (lc(c.name) !== lc(area)) return;
        (c.topics || []).forEach(function (t) {
          out.push({ name: t.name, subtopics: (t.subtopics || []).map(function (x) { return x.name; }) });
        });
      });
    });
    // topics and subtopics that cards already carry but the outline has not got, such as one
    // typed in with "Other..." on this phone, are offered too
    (S.questions || []).forEach(function (q) {
      if (lc(q.subjectArea) !== lc(area) || !q.topic) return;
      var t = out.find(function (x) { return lc(x.name) === lc(q.topic); });
      if (!t) { t = { name: q.topic, subtopics: [], own: true }; out.push(t); }
      subtopicsOf(q).forEach(function (sn) { if (!t.subtopics.some(function (x) { return lc(x) === lc(sn); })) t.subtopics.push(sn); });
    });
    return out;
  }
  /** The sub-subtopics that a (subjectArea, topic, subtopic) owns. Empty when unknown. */
  function subsubtopicsFor(area, topic, subtopic) {
    var out = [], seen = {};
    function add(n) { n = String(n || '').trim(); if (n && !seen[lc(n)]) { seen[lc(n)] = 1; out.push(n); } }
    ((S._taxonomy || {}).semesters || []).forEach(function (sem) {
      (sem.courses || []).forEach(function (c) {
        if (lc(c.name) !== lc(area)) return;
        (c.topics || []).forEach(function (t) {
          if (lc(t.name) !== lc(topic)) return;
          (t.subtopics || []).forEach(function (st) {
            if (lc(st.name) !== lc(subtopic)) return;
            (st.subsubtopics || []).forEach(function (ss) { add(ss.name); });
          });
        });
      });
    });
    (S.questions || []).forEach(function (q) {
      if (lc(q.subjectArea) !== lc(area) || lc(q.topic) !== lc(topic)) return;
      if (subtopic && !subtopicsOf(q).some(function (sn) { return lc(sn) === lc(subtopic); })) return;
      subsubtopicsOf(q).forEach(add);
    });
    return out;
  }

  // ---------- renaming and deleting tag names ----------
  // A rename or delete changes every card that carries the name (as ordinary card edits, so
  // they reach the workbook) and is also remembered here, so a name that comes from the
  // outline stops being offered. level: 'area' | 'topic' | 'subtopic' | 'subsubtopic'.
  function applyTagOverride(tax, o) {
    var to = o.to || '';
    (tax.semesters || []).forEach(function (sem) {
      if (o.level === 'area') {
        var courses = sem.courses || [];
        var src = courses.filter(function (c) { return lc(c.name) === lc(o.from); })[0];
        if (!src) return;
        var dst = to && courses.filter(function (c) { return c !== src && lc(c.name) === lc(to); })[0];
        if (!to) sem.courses = courses.filter(function (c) { return c !== src; });
        else if (dst) { mergeTopics(dst, src.topics || []); sem.courses = courses.filter(function (c) { return c !== src; }); }
        else src.name = to;
        return;
      }
      (sem.courses || []).forEach(function (c) {
        if (lc(c.name) !== lc(o.area)) return;
        var topics = c.topics || [];
        if (o.level === 'topic') {
          var t = topics.filter(function (x) { return lc(x.name) === lc(o.from); })[0];
          if (!t) return;
          var d = to && topics.filter(function (x) { return x !== t && lc(x.name) === lc(to); })[0];
          if (!to) c.topics = topics.filter(function (x) { return x !== t; });
          else if (d) { mergeSubs(d, t.subtopics || []); c.topics = topics.filter(function (x) { return x !== t; }); }
          else t.name = to;
          return;
        }
        topics.forEach(function (t) {
          if (lc(t.name) !== lc(o.topic)) return;
          var subs = t.subtopics || [];
          if (o.level === 'subtopic') {
            var st = subs.filter(function (x) { return lc(x.name) === lc(o.from); })[0];
            if (!st) return;
            var exists = to && subs.some(function (x) { return x !== st && lc(x.name) === lc(to); });
            if (!to || exists) t.subtopics = subs.filter(function (x) { return x !== st; });
            else st.name = to;
            return;
          }
          subs.forEach(function (st) {
            if (o.subtopic && lc(st.name) !== lc(o.subtopic)) return;
            var sss = st.subsubtopics || [];
            var ss = sss.filter(function (x) { return lc(x.name) === lc(o.from); })[0];
            if (!ss) return;
            var existsSs = to && sss.some(function (x) { return x !== ss && lc(x.name) === lc(to); });
            if (!to || existsSs) st.subsubtopics = sss.filter(function (x) { return x !== ss; });
            else ss.name = to;
          });
        });
      });
    });
  }
  function mergeSubs(dst, subs) {
    dst.subtopics = dst.subtopics || [];
    subs.forEach(function (s) { if (!dst.subtopics.some(function (x) { return lc(x.name) === lc(s.name); })) dst.subtopics.push(s); });
  }
  function mergeTopics(dst, topics) {
    dst.topics = dst.topics || [];
    topics.forEach(function (t) {
      var d = dst.topics.filter(function (x) { return lc(x.name) === lc(t.name); })[0];
      if (d) mergeSubs(d, t.subtopics || []); else dst.topics.push(t);
    });
  }
  /** The cards that carry a tag name. */
  function tagCards(level, area, topic, name, subtopic) {
    return (S.questions || []).filter(function (q) {
      if (level === 'area') return lc(q.subjectArea) === lc(name);
      if (lc(q.subjectArea) !== lc(area)) return false;
      if (level === 'topic') return lc(q.topic) === lc(name);
      if (lc(q.topic) !== lc(topic)) return false;
      if (level === 'subtopic') return subtopicsOf(q).some(function (n) { return lc(n) === lc(name); });
      if (subtopic && !subtopicsOf(q).some(function (n) { return lc(n) === lc(subtopic); })) return false;
      return subsubtopicsOf(q).some(function (n) { return lc(n) === lc(name); });
    });
  }
  /** Rename a tag on every card that carries it; an empty new name deletes it. */
  function renameTag(level, area, topic, from, to, subtopic) {
    to = String(to || '').replace(/;/g, ',').trim();
    if (!from || from === to) return Promise.resolve(0);
    var list = tagCards(level, area, topic, from, subtopic).map(function (q) {
      var f = {};
      if (level === 'area') { f.subjectArea = to; if (!to) { f.topic = ''; f.subtopic = ''; f.subsubtopic = ''; } }
      else if (level === 'topic') { f.topic = to; if (!to) { f.subtopic = ''; f.subsubtopic = ''; } }
      else if (level === 'subtopic') {
        var seen = {}, out = [];
        subtopicsOf(q).forEach(function (n) {
          var v = lc(n) === lc(from) ? to : n;
          if (v && !seen[lc(v)]) { seen[lc(v)] = 1; out.push(v); }
        });
        f.subtopic = out.join('; ');
        if (!to && !f.subtopic) f.subsubtopic = '';
      } else {
        var seenSs = {}, outSs = [];
        subsubtopicsOf(q).forEach(function (n) {
          var v = lc(n) === lc(from) ? to : n;
          if (v && !seenSs[lc(v)]) { seenSs[lc(v)] = 1; outSs.push(v); }
        });
        f.subsubtopic = outSs.join('; ');
      }
      return { id: q.id, fields: f };
    });
    var o = { level: level, area: area || '', topic: topic || '', subtopic: subtopic || '', from: from, to: to, at: new Date().toISOString() };
    S.tagOverrides = (S.tagOverrides || []).concat([o]);
    applyTagOverride(S._taxonomy || { semesters: [] }, o);
    dbSet('kv', 'tagOverrides', S.tagOverrides);
    return saveEdits(list).then(function () { rebuild(); return list.length; });
  }

  /** Subject areas that cards carry but the outline has not got. */
  function extraAreas() {
    var known = {}, out = [];
    subjectAreas().forEach(function (a) { known[lc(a)] = 1; });
    (S.questions || []).forEach(function (q) {
      if (q.subjectArea && !known[lc(q.subjectArea)]) { known[lc(q.subjectArea)] = 1; out.push(q.subjectArea); }
    });
    return out.sort();
  }

  function editsExport() {
    var out = { exportedAt: new Date().toISOString(), edits: {} };
    S.edits.forEach(function (rec, id) { out.edits[id] = rec; });
    return out;
  }

  // ---------- option shuffling ----------
  // Several source documents in this bank printed the correct option first: in one sheet
  // 193 of 320 consecutive cards key A. The answers are right, but the cards are weak as
  // multiple choice, because the letter itself gives the game away. Shuffling at deal time
  // fixes that without touching the data - which must stay faithful to the source.
  //
  // optionOrder(q) returns the SOURCE letters in the order they should be displayed:
  // ['C','A','D','B'] means the reader sees C's text as A, A's text as B, and so on.
  // The order is deterministic in the card id and the stored seed, so a card looks the
  // same every time you meet it until you press Reshuffle. That keeps a review session
  // consistent while still breaking the source's letter bias.

  function hash32(str) {
    var h = 2166136261;                       // FNV-1a
    for (var i = 0; i < str.length; i++) {
      h ^= str.charCodeAt(i);
      h = (h + ((h << 1) + (h << 4) + (h << 7) + (h << 8) + (h << 24))) >>> 0;
    }
    return h >>> 0;
  }

  function optionOrder(q) {
    var letters = q && q.choices ? Object.keys(q.choices).sort() : [];
    if (!S.settings.shuffleOptions || letters.length < 2) return letters;
    // Fisher-Yates driven by a small deterministic PRNG seeded from id + seed
    var seed = hash32(q.id + '#' + (S.settings.shuffleSeed || 1));
    var out = letters.slice();
    for (var i = out.length - 1; i > 0; i--) {
      seed = (seed * 1664525 + 1013904223) >>> 0;   // numerical recipes LCG
      var j = seed % (i + 1);
      var t = out[i]; out[i] = out[j]; out[j] = t;
    }
    return out;
  }

  /** Display letter (what the reader sees) for a source letter, or null. */
  function displayLetter(q, sourceLetter) {
    var order = optionOrder(q);
    var k = order.indexOf(sourceLetter);
    return k < 0 ? null : 'ABCDEFGH'.charAt(k);
  }

  function reshuffle() {
    S.settings.shuffleSeed = (Math.floor(Math.random() * 1e9) + 1);
    saveSettings();
  }

  return {
    state: S,
    init: init,
    optionOrder: optionOrder,
    saveEdit: saveEdit, saveEdits: saveEdits, extraAreas: extraAreas,
    revertEdit: revertEdit,
    editsExport: editsExport,
    subjectAreas: subjectAreas,
    topicsFor: topicsFor,
    subsubtopicsFor: subsubtopicsFor,
    tagCards: tagCards,
    renameTag: renameTag,
    subtopicsOf: subtopicsOf,
    subsubtopicsOf: subsubtopicsOf,
    EDITABLE: EDITABLE,
    displayLetter: displayLetter,
    reshuffle: reshuffle,
    collectQids: collectQids,
    resolveWikilink: resolveWikilink,
    resolveAttachment: resolveAttachment,
    selectionTrees: selectionTrees,
    selectionQids: selectionQids, expandSelection: expandSelection,
    countSelection: countSelection,
    pruneSelection: pruneSelection,
    searchQuestions: searchQuestions,
    searchPrimers: searchPrimers,
    filterQuestions: filterQuestions, warningOf: warningOf,
    kindOf: kindOf, hasChoices: hasChoices, isProblemType: isProblemType,
    version: function () { return S.version || 0; },
    saveSettings: saveSettings
  };
}));
