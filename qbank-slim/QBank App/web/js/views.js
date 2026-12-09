/* All app screens. */
var QBViews = (function () {
  'use strict';
  var h = QBUI.h, esc = QBUI.esc, toast = QBUI.toast, RT = QBUI.RT;
  var St = QBStore.state;

  var _currentList = null;   // [qid,...] context for prev/next in question view
  var _session = null;       // active flashcard session
  var _pendingScope = null;  // fixed list of cards handed to a new set
  var _pendingSetPref = null; // {pref, name}: filters a new set starts from (a topic, a sheet)

  // Accordion expand/collapse state, remembered for the app session.
  var _exp = { outline: new Set(), source: new Set(), primers: new Set() };
  var _searchQuery = '';      // last search text, restored across screen switches
  var _searchHistory = null;  // [terms,...], lazy-loaded from kv

  // ================= helpers =================
  function editedChip(q) {
    return q.edited ? h('span', { class: 'chip edited-chip', text: '\u270e edited' }) : null;
  }

  function statusChip(q) {
    // Three states. The label says what is known about the ANSWER, not about the copy.
    var lbl = {
      confirmed: 'fact verified',        // recomputed, cited, or two sources agree
      unchecked: 'source only',          // faithfully copied, fact not verified
      unknown:   'no verified answer'    // nothing recorded, or contested
    }[q.status] || q.status;
    return h('span', { class: 'chip ' + q.status, text: lbl });
  }
  function kindLabel(q) {
    if (QBStore.isProblemType(q.type)) return 'Problem solving';
    return q.kind === 'mcq' ? 'Multiple choice' : 'Open';
  }
  function kindChip(q) {
    return h('span', { class: 'chip info', text: kindLabel(q) });
  }
  function pct(a, b) { return b ? Math.round(100 * a / b) : 0; }

  // ---- answer feedback (shared by browse question view + flashcard session) ----
  function googleUrl(q) {
    var terms = ((q.q || '') + (q.answerText ? ' ' + q.answerText : '')).trim();
    return 'https://www.google.com/search?q=' + encodeURIComponent(terms);
  }
  function whyButton(q) {
    var inApp = !!window.QBAndroid; // on device the shell sends http links to the browser
    return h('a', {
      class: 'link-btn why-btn',
      href: googleUrl(q),
      target: inApp ? null : '_blank',
      rel: 'noopener noreferrer',
      text: 'Look up why this is the answer'
    });
  }
  // The Flag column carries verification/audit breadcrumbs, not an explanation.
  // Keep it reachable but demoted so it stops reading as "the reason".
  function flagNote(q) {
    if (!q.flag) return null;
    return h('details', { class: 'flagnote' },
      h('summary', { text: 'Verification note' }),
      h('div', { class: 'flagnote-body', text: q.flag }));
  }

  // The answer line has to name the letter the reader is actually looking at. When options
  // are shuffled that is not the letter the source printed, so both are given: the display
  // letter first, because that is what is on screen, and the source letter in brackets,
  // because that is what the workbook and the worked solutions refer to.
  function answerLine(q, noKeyText) {
    if (!q.answer) return q.answerText ? 'Answer: ' + q.answerText : (noKeyText || 'No answer key recorded.');
    var keys = (q.answers && q.answers.length) ? q.answers : [q.answer];
    if (q.kind !== 'mcq') {
      // options are not shown on a problem card, so the letter means nothing on screen
      var vals = keys.map(function (L) { return (q.choices && q.choices[L]) || ''; }).filter(Boolean);
      var txt = q.answerText || vals.join(' or ');
      return txt ? (keys.length > 1 && !q.answerText ? 'Accepted answers: ' : 'Answer: ') + txt : (noKeyText || 'No answer key recorded.');
    }
    var label = keys.map(function (L) { return QBStore.displayLetter(q, L) || L; }).join(' or ');
    return (keys.length > 1 ? 'Accepted answers: ' : 'Answer: ') + label + (q.answerText ? ' — ' + q.answerText : '');
  }
  // Options are shuffled, so the letter on screen can differ from the one the source printed.
  // That only matters when there is written text under the answer that cites the printed letter.
  function printedHint(q) {
    if (q.kind !== 'mcq') return null;
    var txt = [q.myNotes, q.correction, q.flag].join(' ');
    // only when that text really names an option letter ("key changed C -> B", "option D")
    if (!q.answer || !/\b(?:option|key|answer|choice|letter)s?\s*\(?[A-D]\b|\b[A-D]\s*(?:->|\u2192)\s*[A-D]\b/i.test(txt)) return null;
    var keys = (q.answers && q.answers.length) ? q.answers : [q.answer];
    var moved = keys.filter(function (L) { var sh = QBStore.displayLetter(q, L); return sh && sh !== L; });
    if (!moved.length) return null;
    return h('div', { class: 'printed-hint', text: 'The notes use the letters as printed: ' +
      moved.map(function (L) { return QBStore.displayLetter(q, L) + ' here is ' + L + ' in print'; }).join(', ') + '.' });
  }

  // A problem card hides the options the source printed; they stay one tap away, because
  // the notes and corrections often refer to them by letter.
  function printedOptions(q) {
    if (q.kind === 'mcq' || !QBStore.hasChoices(q)) return null;
    var keys = (q.answers && q.answers.length) ? q.answers : [q.answer];
    var box = h('div', { class: 'printed-opts' });
    Object.keys(q.choices).sort().forEach(function (L) {
      box.appendChild(h('div', { class: 'po-row' + (keys.indexOf(L) >= 0 ? ' po-key' : '') },
        h('span', { class: 'letter', text: L }), h('span', { text: q.choices[L] })));
    });
    return h('details', { class: 'flagnote po' }, h('summary', { text: 'Options as printed' }), box);
  }

  // A card whose printed key is wrong keeps that key, because the source is what it is.
  // The reader gets the warning and the correction on their own lines instead, so the two
  // are impossible to miss and impossible to confuse with the source's answer.
  function correctionBlock(q) {
    if (!q.correction) return null;
    var head = (q.flag || '').split(' - ')[0] || 'Check this card';
    return h('div', { class: 'correction' },
      h('div', { class: 'correction-head', text: '\u26A0 ' + head }),
      h('div', { class: 'correction-body' },
        h('strong', { text: 'Correct answer: ' }), q.correction));
  }

  function questionRow(q, listIds) {
    var a = RT.attempts.get(q.id);
    var markState = a ? (a.lastCorrect ? ' ✓' : ' ✗') : '';
    return h('button', {
      class: 'row-item',
      onclick: function () { _currentList = listIds; QBUI.go('#/q?id=' + encodeURIComponent(q.id)); }
    },
      h('div', { class: 'grow' },
        h('span', { class: 'title', text: (q.no ? q.no + '. ' : '') + q.q }),
        h('span', { class: 'sub' }, statusChip(q), kindChip(q),
          RT.bookmarks.has(q.id) ? h('span', { class: 'chip', text: '★' }) : null,
          h('span', { text: ' ' + q.sheet + markState }))),
      h('span', { class: 'chev', text: '›' }));
  }

  // How question lists can be sorted. `bank` keeps the order the bank (or the search) gave.
  var Q_SORTS = [['bank', 'Bank order'], ['az', 'Question A–Z'], ['wrong', 'Wrong last time first'],
                 ['untried', 'Not tried first'], ['due', 'Due soonest'], ['area', 'Subject area']];
  function sortQuestions(qs, how) {
    if (how === 'bank') return qs;
    var out = qs.slice(), now = Date.now();
    function att(q) { return RT.attempts.get(q.id); }
    function dueOf(q) { var st = RT.srs.get(q.id); return st && !QBSR.isNew(st) ? st.due : Infinity; }
    var cmp = {
      az: function (a, b) { return QBUI.cmpText(a.q, b.q); },
      wrong: function (a, b) { var x = att(a), y = att(b); return ((y && y.lastCorrect === false) ? 1 : 0) - ((x && x.lastCorrect === false) ? 1 : 0); },
      untried: function (a, b) { return (att(a) ? 1 : 0) - (att(b) ? 1 : 0); },
      due: function (a, b) { return dueOf(a) - dueOf(b); },
      area: function (a, b) { return QBUI.cmpText(a.subjectArea, b.subjectArea) || QBUI.cmpText(a.topic, b.topic); }
    }[how];
    if (!cmp) return qs;
    // stable: equal items keep their bank order
    return out.map(function (q, i) { return [q, i]; }).sort(function (x, y) { return cmp(x[0], y[0]) || x[1] - y[1]; }).map(function (x) { return x[0]; });
  }

  function renderQuestionList(main, qs, title, emptyMsg, sortKey, sortOpts) {
    QBUI.setTitle(title);
    if (!qs.length) { main.appendChild(h('div', { class: 'empty', text: emptyMsg || 'No questions here.' })); return; }
    var listEl = h('div', { class: 'row-list' });
    var countEl = h('span', { class: 'muted', text: qs.length + (qs.length === 1 ? ' question' : ' questions') });
    var sorter = QBUI.sortControl({ key: sortKey || 'qlist', options: sortOpts || Q_SORTS, onChange: function () { paint(); } });
    main.appendChild(h('div', { class: 'list-head' }, countEl, sorter.el));
    main.appendChild(listEl);
    var moreBtn = h('button', { class: 'btn secondary block', text: 'Load more', onclick: function () { more(); } });
    main.appendChild(moreBtn);
    var sorted = qs, ids = [], shown = 0;
    function more() {
      var next = sorted.slice(shown, shown + 100);
      next.forEach(function (q) { listEl.appendChild(questionRow(q, ids)); });
      shown += next.length;
      moreBtn.style.display = shown < sorted.length ? '' : 'none';
    }
    function paint() {
      sorted = sortQuestions(qs, sorter.value());
      ids = sorted.map(function (q) { return q.id; });
      listEl.innerHTML = ''; shown = 0;
      more();
    }
    paint();
  }

  // The two things to do with a list of questions: practise them now, or keep them as a set.
  // `setPref` holds the filters a new set should start from (a topic, a sheet, bookmarks).
  function listActions(main, qids, setPref, setName, noSet) {
    var row = h('div', { class: 'btnrow list-actions' },
      h('button', { class: 'btn', text: 'Practise these', onclick: function () {
        var pick = qids.slice();
        for (var i = pick.length - 1; i > 0; i--) { var j = Math.floor(Math.random() * (i + 1)); var t = pick[i]; pick[i] = pick[j]; pick[j] = t; }
        startPractice(pick.slice(0, 20), setName || 'Practice');
        _practice.again = function () { listActionsAgain(qids, setName); };
      } }),
      noSet ? null : h('button', { class: 'btn secondary', text: 'Make a review set', onclick: function () {
        _pendingSetPref = setPref ? { pref: setPref, name: setName } : null;
        _pendingScope = setPref ? null : { qids: qids.slice() };
        QBUI.go('#/cards/set?new=1' + (setPref ? '&pref=1' : '&scope=1'));
      } }));
    main.appendChild(row);
  }
  function listActionsAgain(qids, name) {
    var pick = qids.slice();
    for (var i = pick.length - 1; i > 0; i--) { var j = Math.floor(Math.random() * (i + 1)); var t = pick[i]; pick[i] = pick[j]; pick[j] = t; }
    startPractice(pick.slice(0, 20), name || 'Practice', true);
    _practice.again = function () { listActionsAgain(qids, name); };
  }
  // the key of a node in the filter trees plus every key under it
  function keysUnder(axis, key) {
    var out = [];
    (function walk(list) {
      list.forEach(function (n) {
        if (n.key === key) (function all(x) { out.push(x.key); x.children.forEach(all); })(n);
        else walk(n.children);
      });
    })(QBStore.selectionTrees()[axis]);
    return out;
  }
  function studyButton(main, qids, label, setPref, setName) {
    listActions(main, qids, setPref, setName);
  }

  // ================= accordion helpers =================
  // A collapsible folder row: tapping the header toggles a Set key and shows/hides children.
  // `headerContent` is built by the caller (title + count + sub). `key` uniquely identifies the node.
  function accordion(set, key, headerContent, buildChildren) {
    var children = h('div', { class: 'acc-children' });
    var chev = h('span', { class: 'chev', text: '›' });
    var header = h('button', {
      class: 'row-item acc-head',
      onclick: function () {
        var open = set.has(key);
        if (open) { set.delete(key); }
        else {
          set.add(key);
          if (!children.dataset.built) { children.appendChild(buildChildren()); children.dataset.built = '1'; }
        }
        children.style.display = set.has(key) ? '' : 'none';
        header.classList.toggle('open', set.has(key));
      }
    }, headerContent, chev);
    var wrap = h('div', { class: 'acc' }, header, children);
    if (set.has(key)) {
      children.appendChild(buildChildren());
      children.dataset.built = '1';
      header.classList.add('open');
    } else {
      children.style.display = 'none';
    }
    return wrap;
  }

  // Open an accordion node programmatically — used for deep-links like arriving at a Browse
  // group from a Home card. Pre-add the key to the Set BEFORE the accordion is built; the
  // accordion() helper pre-opens any node whose key is already present.

  // ================= primer drawer =================
  // Build the nested folder tree of primer notes. `onPick(path, title)` fires for each note tap.
  // Used by both the Primers list screen and the reader's left drawer so they stay consistent.
  function renderPrimerTree(container, dir, onPick, currentPath) {
    container.innerHTML = '';
    var folders = {}, notes = [];
    St.primers.forEach(function (n) {
      if (dir && n.path.indexOf(dir + '/') !== 0) return;
      var rest = dir ? n.path.slice(dir.length + 1) : n.path;
      var slash = rest.indexOf('/');
      if (slash === -1) notes.push(n);
      else { var f = rest.slice(0, slash); folders[f] = (folders[f] || 0) + 1; }
    });
    var natural = function (a, b) { return a.localeCompare(b, undefined, { numeric: true }); };
    var list = h('div', { class: 'row-list' });
    Object.keys(folders).sort(natural).forEach(function (f) {
      var key = dir ? dir + '/' + f : f;
      var headerContent = h('div', { class: 'grow' }, h('span', { class: 'title', text: '📁 ' + f }),
        h('span', { class: 'sub', text: folders[f] + ' notes' }));
      var buildChildren = function () {
        var inner = h('div', {});
        renderPrimerTree(inner, key, onPick, currentPath);
        return inner.firstChild || inner;
      };
      list.appendChild(accordion(_exp.primers, key, headerContent, buildChildren));
    });
    notes.sort(function (a, b) { return natural(a.title, b.title); }).forEach(function (n) {
      var isCurrent = currentPath && n.path === currentPath;
      list.appendChild(h('button', {
        class: 'row-item' + (isCurrent ? ' primer-current' : ''),
        onclick: function () { onPick(n.path, n.title); }
      }, h('div', { class: 'grow' }, h('span', { class: 'title', text: (isCurrent ? '● ' : '') + n.title }))));
    });
    container.appendChild(list);
  }

  function openPrimerDrawer() {
    var drawer = document.getElementById('drawer');
    var scrim = document.getElementById('drawerScrim');
    if (!drawer) return;
    renderPrimerTree(drawer, '', function (path, title) {
      location.hash = '#/primer?path=' + encodeURIComponent(path);
      closePrimerDrawer();
    }, _currentPrimerPath);
    drawer.insertBefore(h('div', { class: 'drawer-title', text: 'Primer contents' }), drawer.firstChild);
    drawer.classList.add('open');
    scrim.hidden = false;
  }
  function closePrimerDrawer() {
    var drawer = document.getElementById('drawer');
    var scrim = document.getElementById('drawerScrim');
    if (drawer) drawer.classList.remove('open');
    if (scrim) scrim.hidden = true;
  }
  var _currentPrimerPath = null;

  // ================= article pages (subject-area articles) =================
  function slugify(t) { return QBUI.slugify(t); }
  // Reading packs (the primer format): notes bundled under _packs/<subject>/,
  // listed under the subject area named in their frontmatter, in note-number order.
  function numKey(n) { return (n || '').split('.').map(function (x) { return x.replace(/\d+/, function (d) { return ('0000' + d).slice(-4); }); }).join('.'); }
  function cmpPacks(a, b) {
    var ao = typeof a.order === 'number', bo = typeof b.order === 'number';
    if (ao && bo && a.order !== b.order) return a.order - b.order;
    if (ao !== bo) return ao ? -1 : 1;
    var x = numKey(a.num), y = numKey(b.num);
    return x < y ? -1 : x > y ? 1 : a.title < b.title ? -1 : a.title > b.title ? 1 : 0;
  }
  function packsFor(areaName) {
    return St.primers.filter(function (n) { return n.kind === 'pack' && n.subject === areaName; })
      .sort(cmpPacks);
  }
  function packForTopic(topicName) {
    var t = (topicName || '').toLowerCase();
    for (var i = 0; i < St.primers.length; i++) {
      var n = St.primers[i];
      if (n.kind === 'pack' && (n.topic || '').toLowerCase() === t) return n;
    }
    return null;
  }
  function articleFor(areaName) {
    return St.primerByPath['_articles/' + areaName + '.md'] ||
      St.primerByPath['_articles/' + areaName.replace(/[\/:*?"<>|]/g, '-') + '.md'] || null;
  }
  var _headCache = {};
  function articleHeadings(note) {
    if (_headCache[note.path]) return _headCache[note.path];
    var body = note.body.replace(/```[\s\S]*?```/g, '').replace(/^>.*$/gm, '');
    var out = [], re = /^(#{2,4})\s+(.+?)\s*$/gm, m;
    while ((m = re.exec(body))) out.push({ lvl: m[1].length, text: m[2].replace(/\$([^$]+)\$/g, '$1') });
    var ids = QBUI.uniqueSlugs(out.map(function (x) { return x.text; }));
    out.forEach(function (x, i) { x.id = ids[i]; });
    return (_headCache[note.path] = out);
  }
  // Courses flattened in program order - the ladder (no semester layer).
  // SUPPLEMENTS are article-only areas beyond the question bank's courses.
  // `under`: listed inside another subject (Numerical Methods sits in Advanced Mathematics).
  // `after`: its own subject, placed after the named one (Mechatronics, once Elective 2).
  var SUPPLEMENTS = [
    { name: 'Numerical Methods', under: 'Advanced Mathematics for ME' }
  ];
  function yearOf(semName) {
    var m = /^(\d+\s*(st|nd|rd|th)\s+Year)/i.exec(semName || '');
    return m ? m[1] : (semName || 'Other');
  }
  // [{ year, subjects: [{ name, order, elective, nested: [supplement names] }] }] in program order
  function libraryLadder() {
    var years = [], byYear = {}, subj = {}, order = 0;
    var sems = (St._taxonomy && St._taxonomy.semesters && St._taxonomy.semesters.length) ? St._taxonomy.semesters : St.outlineTree;
    sems.forEach(function (sem) {
      var y = yearOf(sem.name);
      if (!byYear[y]) { byYear[y] = { year: y, subjects: [] }; years.push(byYear[y]); }
      sem.courses.forEach(function (c) {
        if (subj[c.name]) return;
        subj[c.name] = { name: c.name, order: order++, nested: [], year: byYear[y] };
        byYear[y].subjects.push(subj[c.name]);
      });
    });
    SUPPLEMENTS.forEach(function (sup) {
      if (subj[sup.name] || !articleFor(sup.name)) return;
      var host = subj[sup.under];
      if (host) { host.nested.push(sup.name); return; }
      var after = subj[sup.after || sup.under];
      var node = { name: sup.name, elective: !!sup.elective, nested: [] };
      if (after) {
        node.order = after.order + 0.5;
        node.year = after.year;
        var list = after.year.subjects;
        list.splice(list.indexOf(after) + 1, 0, node);
      } else {
        if (!years.length || years[years.length - 1].year !== 'Other') years.push({ year: 'Other', subjects: [] });
        node.order = order++;
        years[years.length - 1].subjects.push(node);
      }
      subj[sup.name] = node;
    });
    return years;
  }
  function topFolders() {
    var f = {};
    St.primers.forEach(function (n) {
      var i = n.path.indexOf('/');
      if (i !== -1) f[n.path.slice(0, i)] = 1;
    });
    return Object.keys(f);
  }
  // Saved sections (bookmarked headings on article pages), persisted in kv.
  var _marks = null;
  function loadMarks() {
    if (_marks) return Promise.resolve(_marks);
    return QBDB.get('kv', 'articleMarks').then(function (v) { return (_marks = v || {}); });
  }
  function saveMarks() { return QBDB.set('kv', 'articleMarks', _marks || {}); }

  var _article = null;  // { note, heads } for the open article page
  var _curSec = null;   // id of the section currently in view

  function markBtnSync() {
    var b = document.getElementById('artMarkBtn');
    if (!b || !_article) return;
    var id = _curSec || (_article.heads[0] && _article.heads[0].id);
    var on = !!(_marks && id && _marks[_article.note.path + '#' + id]);
    b.innerHTML = '<span class="ic">' + QBUI.icon(on ? 'bookmarkOn' : 'bookmark') + '</span>' + (on ? 'Saved' : 'Save section');
    b.classList.toggle('on', on);
  }
  function onArticleScroll() {
    if (!_article) return;
    var hs = document.querySelectorAll('#screen h2[id], #screen h3[id], #screen h4[id]');
    var cur = null;
    for (var i = 0; i < hs.length; i++) {
      var r = hs[i].getBoundingClientRect();
      if (r.top <= 90) cur = hs[i].id; else break;
    }
    _curSec = cur ? cur.replace(/^sec-/, '') : null;
    markBtnSync();
    var doc = document.documentElement;
    var max = Math.max(1, doc.scrollHeight - window.innerHeight);
    var frac = Math.min(1, Math.max(0, window.scrollY / max));
    var bar = document.getElementById('readProgress');
    if (bar) bar.style.transform = 'scaleX(' + frac + ')';
    var hd = document.querySelector('#screen .rd-title');
    document.body.classList.toggle('rd-scrolled', !!hd && hd.getBoundingClientRect().bottom < 56);
    rememberPlace(frac);
  }

  // Where each page was left, so it opens there again and the Library can say how far along it is.
  var _places = null, _placeTimer = null;
  function loadPlaces() {
    if (_places) return Promise.resolve(_places);
    return QBDB.get('kv', 'readPlaces').then(function (v) {
      _places = v || {};
      var ren = St.primerRenames || {}, changed = false;
      Object.keys(ren).forEach(function (oldP) {
        var nw = ren[oldP];
        if (_places[oldP] && nw && St.primerByPath[nw.path]) {
          if (!_places[nw.path]) _places[nw.path] = _places[oldP];
          delete _places[oldP];
          changed = true;
        }
      });
      if (changed) QBDB.set('kv', 'readPlaces', _places);
      return _places;
    });
  }
  function rememberPlace(frac) {
    if (!_article || !_places) return;
    var path = _article.note.path;
    var prev = _places[path] || {};
    var done = !!prev.done || frac >= 0.97;
    _places[path] = { y: window.scrollY, frac: frac, done: done, ts: Date.now() };
    clearTimeout(_placeTimer);
    _placeTimer = setTimeout(function () { QBDB.set('kv', 'readPlaces', _places); }, 600);
  }

  // Reader text settings: size and typeface, kept on this device.
  var READ_SIZES = [15, 16, 17, 19, 21];
  var _rp = { size: 2, serif: false };
  function applyReaderPrefs() {
    var r = document.documentElement.style;
    r.setProperty('--rd-size', READ_SIZES[_rp.size] + 'px');
    document.body.classList.toggle('rd-serif', !!_rp.serif);
    fitInlineMath();
  }
  // An inline formula longer than the line cannot wrap; it gets its own sideways scroll
  // instead of pushing the page wider than the screen.
  function fitInlineMath() {
    var md = document.querySelector('#screen .md.reader');
    if (!md) return;
    var W = md.clientWidth;
    var ks = md.querySelectorAll('.katex');
    for (var i = 0; i < ks.length; i++) {
      var k = ks[i];
      if (k.closest('.katex-display, .math-display, .tbl-wrap')) continue;
      var box = k.parentElement && k.parentElement.classList.contains('math-wide') ? k.parentElement : null;
      if (box) { box.classList.remove('math-wide'); }
      if (k.getBoundingClientRect().width > (k.closest('li, .callout, p, td') || md).clientWidth - 2) {
        if (!box) { box = document.createElement('span'); k.parentNode.insertBefore(box, k); box.appendChild(k); }
        box.classList.add('math-wide');
      }
    }
  }
  QBDB.get('kv', 'readerPrefs').then(function (v) { if (v) _rp = Object.assign(_rp, v); applyReaderPrefs(); });
  function openTextSettings() {
    var h2 = QBUI.h;
    var sizeRow = h2('div', { class: 'rd-size' });
    var smaller = h2('button', { class: 'rd-a small', text: 'A', 'aria-label': 'Smaller text' });
    var larger = h2('button', { class: 'rd-a large', text: 'A', 'aria-label': 'Larger text' });
    var dots = h2('div', { class: 'rd-dots' });
    function paint() {
      dots.innerHTML = '';
      READ_SIZES.forEach(function (_, i) { dots.appendChild(h2('span', { class: i <= _rp.size ? 'on' : '' })); });
      smaller.disabled = _rp.size === 0; larger.disabled = _rp.size === READ_SIZES.length - 1;
      fonts.forEach(function (b) { b.classList.toggle('on', b._serif === !!_rp.serif); });
      applyReaderPrefs();
      QBDB.set('kv', 'readerPrefs', _rp);
    }
    smaller.onclick = function () { if (_rp.size > 0) { _rp.size--; paint(); } };
    larger.onclick = function () { if (_rp.size < READ_SIZES.length - 1) { _rp.size++; paint(); } };
    sizeRow.appendChild(smaller); sizeRow.appendChild(dots); sizeRow.appendChild(larger);
    var fontRow = h2('div', { class: 'segmented rd-font' });
    var fonts = [['Original', false], ['Serif', true]].map(function (f) {
      var b = h2('button', { class: f[1] ? 'serif' : '', text: f[0], onclick: function () { _rp.serif = f[1]; paint(); } });
      b._serif = f[1];
      fontRow.appendChild(b);
      return b;
    });
    paint();
    QBCards.sheet({ title: 'Text', content: h2('div', null, sizeRow, fontRow), cancelText: 'Done' });
  }
  function toggleSectionMark() {
    if (!_article) return;
    var id = _curSec || (_article.heads[0] && _article.heads[0].id);
    if (!id) return;
    var head = null;
    for (var i = 0; i < _article.heads.length; i++) if (_article.heads[i].id === id) head = _article.heads[i];
    var key = _article.note.path + '#' + id;
    loadMarks().then(function (marks) {
      if (marks[key]) { delete marks[key]; toast('Section removed from saved'); }
      else {
        marks[key] = { path: _article.note.path, id: id, title: head ? head.text : id, area: _article.note.title, ts: Date.now() };
        toast('Section saved ★');
      }
      saveMarks();
      markBtnSync();
    });
  }
  function openArticleContents() {
    if (!_article) return;
    var drawer = document.getElementById('drawer');
    var scrim = document.getElementById('drawerScrim');
    if (!drawer) return;
    drawer.innerHTML = '';
    drawer.appendChild(h('div', { class: 'drawer-title', text: 'Contents' }));
    var list = h('div', { class: 'row-list' });
    _article.heads.forEach(function (hd) {
      var starred = _marks && _marks[_article.note.path + '#' + hd.id];
      var cur = _curSec === hd.id;
      list.appendChild(h('button', {
        class: 'row-item toc toc-' + hd.lvl + (cur ? ' primer-current' : ''),
        onclick: function () {
          var el = document.getElementById('sec-' + hd.id);
          if (el && el.scrollIntoView) el.scrollIntoView();
          closePrimerDrawer();
        }
      }, h('div', { class: 'grow' }, h('span', { class: 'title', text: hd.text })),
        starred ? h('span', { class: 'count', text: '★' }) : null));
    });
    drawer.appendChild(list);
    drawer.classList.add('open');
    scrim.hidden = false;
  }

  // ================= HOME =================
  QBUI.route('home', function (params, main) {
    QBUI.setTitle('Today');
    QBUI.setAction('settings', function () { QBUI.go('#/settings'); });
    var now = Date.now();
    var due = 0, learned = 0;
    RT.srs.forEach(function (s) { if (!QBSR.isNew(s)) { learned++; if (QBSR.isDue(s, now) && !QBSR.isHidden(s, now)) due++; } });

    // what needs doing today
    var hero = h('div', { class: 'hero' },
      h('div', { class: 'hero-kicker', text: new Date().toLocaleDateString(undefined, { weekday: 'long', month: 'long', day: 'numeric' }) }),
      h('div', { class: 'hero-row' },
        h('div', { class: 'hero-num', text: String(due) }),
        h('div', { class: 'hero-cap' },
          h('div', { class: 'hero-title', text: due === 1 ? 'card due' : 'cards due' }),
          learned ? h('button', { class: 'hero-sub hero-link', text: learned + ' in rotation \u203a', onclick: function () { QBUI.go('#/cardbrowser?filter=rotation'); } })
                  : h('div', { class: 'hero-sub', text: 'Start a deck to build your rotation' }))));
    hero.appendChild(h('button', {
      class: 'btn block', text: due ? 'Review now' : 'Study new cards',
      onclick: function () { if (due) startSession(defaultScope(), { maxNew: 0, maxRev: 500 }); else QBUI.tab('#/cards'); }
    }));
    main.appendChild(hero);

    main.appendChild(h('div', { class: 'tiles' },
      tile('bolt', 'Quick 10', 'Random questions', function () { randomQuiz(10); }),
      tile('target', 'Build a quiz', 'Pick topics', function () { QBUI.go('#/quiz'); }),
      tile('star', 'Bookmarks', RT.bookmarks.size + ' saved', function () { QBUI.go('#/qlist?bookmarked=1'); }),
      tile('redo', 'Mistakes', mistakeCount() + ' to go over', function () { QBUI.go('#/qlist?mistakes=1'); })));

    // Recents: the last things opened anywhere in the app
    var recBox = h('div');
    main.appendChild(recBox);
    Promise.all([QBUI.loadRecents(), QBUI.loadPins()]).then(function (res) {
      var list = res[0], okRow = function (e) { return !e.path || St.primerByPath[e.path]; };
      // pinned reading packs and pages first (pinned in the Library), then the latest activity
      var pinned = {};
      var pins = res[1].filter(okRow).map(function (e) { pinned[e.hash] = 1; return { kind: 'Pinned · ' + e.kind, title: e.title, hash: e.hash, path: e.path, pinned: true }; });
      var rows = pins.concat(list.filter(function (e) { return okRow(e) && !pinned[e.hash]; }).slice(0, 5));
      if (!rows.length) return;
      recBox.appendChild(sectionLabel('Recents'));
      var g = h('div', { class: 'group' });
      rows.forEach(function (e) {
        g.appendChild(h('button', { class: 'group-row nav', onclick: function () {
          var m = e.hash.match(/^#\/cards\?open=(.+)$/);
          if (!m) { QBUI.go(e.hash); return; }
          // a review set: start it from here, so Back from the session returns to Today
          loadSets().then(function () {
            var st = _sets.filter(function (x) { return x.id === decodeURIComponent(m[1]); })[0];
            if (st && !setIsBroken(st)) openSet(st);
            else { QBUI.forgetRecent(e.hash); toast('That set is no longer there.'); QBUI.navigate(); }
          });
        } },
          h('div', { class: 'grow' },
            h('span', { class: 'title', text: e.title }),
            h('span', { class: 'sub', text: [e.kind, e.pinned ? '' : agoText(e.at)].filter(Boolean).join(' \u00b7 ') })),
          h('span', { class: 'chev' })));
      });
      recBox.appendChild(g);
    });

    main.appendChild(sectionLabel('Progress'));
    var pg = h('div', { class: 'group' });
    St.sourceTree.forEach(function (gr) {
      var qids = QBStore.collectQids(gr);
      var att = 0, corr = 0;
      qids.forEach(function (id) { var a = RT.attempts.get(id); if (a) { att++; if (a.lastCorrect) corr++; } });
      pg.appendChild(h('button', {
        class: 'group-row nav', onclick: function () { QBUI.go('#/browse?mode=source&group=' + encodeURIComponent(gr.group)); }
      }, h('div', { class: 'grow' },
          h('span', { class: 'title', text: gr.group }),
          h('span', { class: 'sub', text: qids.length.toLocaleString() + ' questions · ' + att + ' tried' }),
          h('div', { class: 'meter thin' }, h('div', { style: 'width:' + Math.max(att ? 2 : 0, pct(att, qids.length)) + '%' }))),
        att ? h('span', { class: 'value', text: pct(corr, att) + '%' }) : null,
        h('span', { class: 'chev' })));
    });
    main.appendChild(pg);
    main.appendChild(h('p', { class: 'footnote', text: St.questions.length + ' questions in the bank' +
      (St.importedBankInfo ? ' (imported ' + new Date(St.importedBankInfo.at).toLocaleDateString() + ')' : '') }));
  });

  function agoText(t) {
    var m = Math.round((Date.now() - t) / 60000);
    if (m < 2) return 'just now';
    if (m < 60) return m + ' min ago';
    if (m < 60 * 24) return Math.round(m / 60) + ' h ago';
    var d = Math.round(m / 1440);
    return d === 1 ? 'yesterday' : d + ' days ago';
  }
  function mistakeCount() {
    var n = 0;
    RT.attempts.forEach(function (a, id) { if (a.lastCorrect === false && St.byId[id]) n++; });
    return n;
  }
  // a square shortcut on the home screen
  function tile(icon, title, sub, fn) {
    return h('button', { class: 'tile', onclick: fn },
      h('span', { class: 'tile-ic', html: QBUI.icon(icon) }),
      h('span', { class: 'tile-title', text: title }),
      h('span', { class: 'tile-sub', text: sub }));
  }
  // grey caps label above a group, with an optional link on the right
  function sectionLabel(text, linkText, href) {
    return h('div', { class: 'section-label' }, h('span', { text: text }),
      linkText ? h('a', { href: href, text: linkText }) : null);
  }
  // one reviewer note as a row; a reviewer with a drill gets a Drill button
  function nSecOf(n) { return articleHeadings(n).filter(function (x) { return x.lvl === 2; }).length; }
  function placeText(n) {
    var p = _places && _places[n.path];
    if (!p) return '';
    return p.done ? 'Finished' : (Math.round(p.frac * 100) >= 2 ? Math.round(p.frac * 100) + '% read' : '');
  }
  function reviewerRow(n, inGroup) {
    var lesson = (n.lesson || '').match(/^Lesson\s+[\d.]+/);
    var sub = [lesson ? lesson[0] : '', inGroup ? '' : n.subject, placeText(n)].filter(Boolean).join(' · ');
    var row = h('div', { class: 'group-row rev-row' },
      h('button', { class: 'grow rev-open', onclick: function () { location.hash = QBUI.noteHref(n); } },
        h('span', { class: 'title', text: n.title.replace(/\s+-\s+Reviewer$/, '') }),
        sub ? h('span', { class: 'sub', text: sub }) : null));
    if (n.drill) row.appendChild(h('button', {
      class: 'capsule', text: 'Drill',
      onclick: function () { location.hash = '#/drill?id=' + encodeURIComponent(n.drill); }
    }));
    else row.appendChild(h('span', { class: 'chev' }));
    return row;
  }

  function defaultScope() {
    // Study only cards that actually have an answer behind them. 'unknown' means
    // no answer recorded or an open dispute, so it is never dealt by default.
    return { statuses: ['confirmed', 'unchecked'], quality: { ver: true, src: true, warn: false } };
  }

  // ---- card quality: which trust classes a deck or quiz deals ----
  function qualityOf(f) {
    f = f || {};
    return { ver: f.qVer !== false, src: f.qSrc !== false, warn: !!f.qWarn };
  }
  function qualityBoxes(pref, onChange) {
    var q = qualityOf(pref);
    var ver = check('Fact-verified cards', q.ver);
    var src = check('Source-only cards (copied faithfully from the source, answer not independently checked)', q.src);
    var warn = check('Cards with a warning (disputed or wrong key, defective source, damaged question)', q.warn);
    var el = h('div', { class: 'quality-box group' }, h('div', { class: 'group-head', text: 'Card quality' }));
    [ver, src, warn].forEach(function (c) {
      el.appendChild(c.el);
      c.box.addEventListener('change', function () { onChange(); });
    });
    return {
      el: el,
      value: function () { return { qVer: ver.box.checked, qSrc: src.box.checked, qWarn: warn.box.checked }; }
    };
  }
  function randomQuiz(n) {
    dealQuiz(QBStore.filterQuestions(defaultScope()).filter(function (q) { return q.kind === 'mcq' && q.answer; }), n, 'Quick ' + n);
  }

  // ================= REVIEW (reviewers + lesson drills) =================
  var _revOpen = {};
  // one collapsible block per subject; `key` remembers whether it was left open
  function foldGroup(key, title, count, openByDefault, fill) {
    var det = h('details', { class: 'pick-subject fold-subject' }, h('summary', {},
      h('span', { class: 'grow', text: title }), h('span', { class: 'count', text: String(count) })));
    if (_revOpen[key] === undefined ? openByDefault : _revOpen[key]) det.open = true;
    det.addEventListener('toggle', function () { _revOpen[key] = det.open; });
    var g = h('div', { class: 'group' });
    fill(g);
    det.appendChild(g);
    return det;
  }
  QBUI.route('review', function (params, main) {
    QBUI.setTitle('Review');
    Promise.all([loadPlaces(), window.QBDrill ? QBDrill.load() : null]).then(function () {
      // ---- reviewers ----
      var revs = St.primers.filter(function (n) { return n.kind === 'reviewer'; });
      var revSort = QBUI.sortControl({ key: 'reviewers', options: [['new', 'Newest'], ['lesson', 'Lesson order'], ['az', 'Name A\u2013Z']],
        onChange: function () { paintRevs(); } });
      main.appendChild(h('div', { class: 'section-label set-head' }, h('span', { text: 'Reviewers' }), revs.length > 1 ? revSort.el : null));
      var revBox = h('div');
      main.appendChild(revBox);
      function paintRevs() {
        revBox.innerHTML = '';
        if (!revs.length) { revBox.appendChild(h('div', { class: 'group' }, h('div', { class: 'group-row' }, h('div', { class: 'grow' },
          h('span', { class: 'title', text: 'No reviewers yet' }),
          h('span', { class: 'sub', text: 'They arrive with the next update from the PC.' }))))); return; }
        var how = revSort.value(), bySubj = {}, newest = {};
        revs.forEach(function (n) {
          var k = n.subject || 'Other';
          (bySubj[k] = bySubj[k] || []).push(n);
          newest[k] = Math.max(newest[k] || 0, n.mtime || 0);
        });
        var subs = Object.keys(bySubj).sort(function (a, b) { return how === 'new' ? (newest[b] - newest[a]) || QBUI.cmpText(a, b) : QBUI.cmpText(a, b); });
        var first = Object.keys(bySubj).sort(function (a, b) { return newest[b] - newest[a]; })[0];
        subs.forEach(function (subj) {
          revBox.appendChild(foldGroup('r:' + subj, subj, bySubj[subj].length, subj === first, function (g) {
            bySubj[subj].slice().sort(function (a, b) {
              if (how === 'az') return QBUI.cmpText(a.title, b.title);
              if (how === 'lesson') return QBUI.cmpText(a.lesson || a.title, b.lesson || b.title);
              return (b.mtime || 0) - (a.mtime || 0);
            }).forEach(function (n) { g.appendChild(reviewerRow(n, true)); });
          }));
        });
      }
      paintRevs();

      // ---- lesson drills ----
      var drills = window.QBDrill ? QBDrill.list() : [];
      var drSort = QBUI.sortControl({ key: 'lessonDrills', options: [['lesson', 'Lesson order'], ['new', 'Newest'], ['az', 'Name A\u2013Z']],
        onChange: function () { paintDrills(); } });
      main.appendChild(h('div', { class: 'section-label set-head' }, h('span', { text: 'Lesson drills' }), drills.length > 1 ? drSort.el : null));
      var drBox = h('div');
      main.appendChild(drBox);
      function paintDrills() {
        drBox.innerHTML = '';
        if (!drills.length) { drBox.appendChild(h('div', { class: 'group' }, h('div', { class: 'group-row' }, h('div', { class: 'grow' },
          h('span', { class: 'title', text: 'No lesson drills yet' }),
          h('span', { class: 'sub', text: 'A lesson drill is made with each reviewer, for quizzes and exams.' }))))); return; }
        var how = drSort.value(), bySubj = {}, newest = {};
        drills.forEach(function (d) {
          var k = d.subject || 'Other';
          (bySubj[k] = bySubj[k] || []).push(d);
          newest[k] = Math.max(newest[k] || 0, d.mtime || 0);
        });
        var first = Object.keys(bySubj).sort(function (a, b) { return newest[b] - newest[a]; })[0];
        Object.keys(bySubj).sort(QBUI.cmpText).forEach(function (subj) {
          drBox.appendChild(foldGroup('d:' + subj, subj, bySubj[subj].length, subj === first, function (g) {
            bySubj[subj].slice().sort(function (a, b) {
              if (how === 'az') return QBUI.cmpText(a.title, b.title);
              if (how === 'new') return (b.mtime || 0) - (a.mtime || 0);
              return QBUI.cmpText(a.lesson || a.title, b.lesson || b.title);
            }).forEach(function (d) {
              var st = QBDrill.stats(d.id) || { total: 0, done: 0, right: 0 };
              g.appendChild(h('button', { class: 'group-row nav', onclick: function () { QBUI.go('#/drill?id=' + encodeURIComponent(d.id)); } },
                h('div', { class: 'grow' }, h('span', { class: 'title', text: d.title }),
                  h('span', { class: 'sub', text: st.total + ' questions' + (st.done ? ' \u00b7 ' + st.right + ' right' : '') })),
                h('span', { class: 'chev' })));
            });
          }));
        });
      }
      paintDrills();
    });
  });

  // ================= BROWSE =================
  QBUI.route('browse', function (params, main) {
    var mode = params.get('mode') || 'outline';
    var tabs = h('div', { class: 'btnrow' },
      h('button', { class: 'btn ' + (mode === 'outline' ? '' : 'secondary'), text: 'Course outline', onclick: function () { QBUI.swap('#/browse?mode=outline'); } }),
      h('button', { class: 'btn ' + (mode === 'source' ? '' : 'secondary'), text: 'Source sheets', onclick: function () { QBUI.swap('#/browse?mode=source'); } }));

    if (mode === 'source') return browseSource(params, main, tabs);
    return browseOutline(params, main, tabs);
  });

  // Browse lists can be shown in their own order, by name, or by size.
  function browseSorter(main, firstLabel) {
    var c = QBUI.sortControl({ key: 'browse', options: [['order', firstLabel], ['az', 'Name A–Z'], ['count', 'Most questions']],
      onChange: function () { QBUI.navigate(); } });
    return h('div', { class: 'list-head' }, h('span'), c.el);
  }
  // indices of `arr` in the chosen order (the indices are what the links use)
  function browseOrder(arr, countOf, nameOf) {
    var how = QBUI.sortValue('browse', 'order');
    var idx = arr.map(function (x, i) { return i; });
    if (how === 'order') return idx;
    nameOf = nameOf || function (x) { return x.name; };
    countOf = countOf || function (x) { return x.count || 0; };
    return idx.sort(function (a, b) {
      return how === 'az' ? QBUI.cmpText(nameOf(arr[a]), nameOf(arr[b])) || a - b : (countOf(arr[b]) - countOf(arr[a])) || a - b;
    });
  }
  function crumbLink(text, hash) { return h('a', { href: hash, text: text }); }

  // Course outline as a single nested accordion: Semester ▸ Course ▸ Topic ▸ (leaf rows).
  // Leaves route to the existing #/qlist screen, which keeps the "Study as flashcards" flow.
  function browseOutline(params, main, tabs) {
    var deepGroup = params.get('group'); // unused here, kept for clarity
    QBUI.setTitle('By subject and topic');
    main.appendChild(tabs);
    main.appendChild(browseSorter(main, 'Program order'));
    var list = h('div', { class: 'row-list' });
    St.outlineTree.forEach(function (sem, si) {
      var semKey = 's' + si;
      var semHeader = h('div', { class: 'grow' }, h('span', { class: 'title', text: sem.name }),
        h('span', { class: 'sub', text: sem.courses.length + ' courses' }));
      list.appendChild(accordion(_exp.outline, semKey,
        [semHeader, h('span', { class: 'count', text: String(sem.count) })],
        function () {
          var inner = h('div', { class: 'acc-children' });
          browseOrder(sem.courses).forEach(function (ci) {
            var c = sem.courses[ci];
            var cKey = semKey + 'c' + ci;
            var cHeader = h('div', { class: 'grow' }, h('span', { class: 'title', text: c.name }),
              h('span', { class: 'sub', text: c.group + ' · ' + c.topics.length + ' topics' }));
            inner.appendChild(accordion(_exp.outline, cKey,
              [cHeader, h('span', { class: 'count', text: String(c.count) })],
              function () {
                var tInner = h('div', { class: 'acc-children' });
                browseOrder(c.topics).forEach(function (ti) {
                  var t = c.topics[ti];
                  var tKey = cKey + 't' + ti;
                  var tHeader = h('div', { class: 'grow' }, h('span', { class: 'title', text: t.name }),
                    h('span', { class: 'sub', text: t.subtopics.length ? t.subtopics.length + ' subtopics' : 'no subtopics' }));
                  tInner.appendChild(accordion(_exp.outline, tKey,
                    [tHeader, h('span', { class: 'count', text: String(t.count) })],
                    function () {
                      var leafWrap = h('div', { class: 'acc-children' });
                      // "Read primer article" link when this topic has a matching note
                      var pack = packForTopic(t.name);
                      var art = pack || QBStore.resolveWikilink(t.name);
                      if (art) leafWrap.appendChild(h('button', { class: 'btn secondary block', text: pack ? '\ud83d\udcd6 Read the reading pack' : '\ud83d\udcd6 Read primer article', onclick: function () { location.hash = QBUI.noteHref(art); } }));
                      var all = QBStore.collectQids(t);
                      var leafList = h('div', { class: 'row-list' });
                      leafList.appendChild(h('button', { class: 'row-item', onclick: function () { location.hash = '#/qlist?mode=outline&sem=' + si + '&course=' + ci + '&topic=' + ti; } },
                        h('div', { class: 'grow' }, h('span', { class: 'title', text: 'All questions in this topic' })),
                        h('span', { class: 'count', text: String(all.length) }), h('span', { class: 'chev', text: '›' })));
                      if (t.qids.length && t.subtopics.length) {
                        leafList.appendChild(h('button', { class: 'row-item', onclick: function () { location.hash = '#/qlist?mode=outline&sem=' + si + '&course=' + ci + '&topic=' + ti + '&st=general'; } },
                          h('div', { class: 'grow' }, h('span', { class: 'title', text: '(directly tagged / general)' })),
                          h('span', { class: 'count', text: String(t.qids.length) }), h('span', { class: 'chev', text: '›' })));
                      }
                      browseOrder(t.subtopics, function (x) { return QBStore.collectQids(x).length; }).forEach(function (sti) {
                        var stn = t.subtopics[sti];
                        var stAll = QBStore.collectQids(stn);
                        if (stn.subsubtopics && stn.subsubtopics.length) {
                          var stKey = tKey + 'st' + sti;
                          var stHeader = h('div', { class: 'grow' }, h('span', { class: 'title', text: stn.name }),
                            h('span', { class: 'sub', text: stn.subsubtopics.length + ' sub-subtopics' }));
                          leafList.appendChild(accordion(_exp.outline, stKey,
                            [stHeader, h('span', { class: 'count', text: String(stAll.length) })],
                            function () {
                              var ssList = h('div', { class: 'row-list' });
                              ssList.appendChild(h('button', { class: 'row-item', onclick: function () { location.hash = '#/qlist?mode=outline&sem=' + si + '&course=' + ci + '&topic=' + ti + '&st=' + sti; } },
                                h('div', { class: 'grow' }, h('span', { class: 'title', text: 'All questions in this subtopic' })),
                                h('span', { class: 'count', text: String(stAll.length) }), h('span', { class: 'chev', text: '›' })));
                              if (stn.qids.length) {
                                ssList.appendChild(h('button', { class: 'row-item', onclick: function () { location.hash = '#/qlist?mode=outline&sem=' + si + '&course=' + ci + '&topic=' + ti + '&st=' + sti + '&ss=general'; } },
                                  h('div', { class: 'grow' }, h('span', { class: 'title', text: '(directly tagged / general)' })),
                                  h('span', { class: 'count', text: String(stn.qids.length) }), h('span', { class: 'chev', text: '›' })));
                              }
                              browseOrder(stn.subsubtopics, function (x) { return x.qids.length; }).forEach(function (ssi) {
                                var ssn = stn.subsubtopics[ssi];
                                ssList.appendChild(h('button', { class: 'row-item', onclick: function () { location.hash = '#/qlist?mode=outline&sem=' + si + '&course=' + ci + '&topic=' + ti + '&st=' + sti + '&ss=' + ssi; } },
                                  h('div', { class: 'grow' }, h('span', { class: 'title', text: ssn.name })),
                                  h('span', { class: 'count', text: String(ssn.qids.length) }), h('span', { class: 'chev', text: '›' })));
                              });
                              return h('div', { class: 'acc-children' }, ssList);
                            }));
                        } else {
                          leafList.appendChild(h('button', { class: 'row-item', onclick: function () { location.hash = '#/qlist?mode=outline&sem=' + si + '&course=' + ci + '&topic=' + ti + '&st=' + sti; } },
                            h('div', { class: 'grow' }, h('span', { class: 'title', text: stn.name })),
                            h('span', { class: 'count', text: String(stAll.length) }), h('span', { class: 'chev', text: '›' })));
                        }
                      });
                      leafWrap.appendChild(leafList);
                      return leafWrap;
                    }));
                });
                return tInner;
              }));
          });
          return inner;
        }));
    });
    main.appendChild(list);
  }

  // Source sheets: groups are collapsible; expanding reveals sheet rows -> #/qlist.
  // Arriving with ?group= (e.g. from a Home card) pre-opens that group.
  function browseSource(params, main, tabs) {
    var group = params.get('group');
    if (group) _exp.source.add('g:' + group); // pre-open so the deep-link target is visible
    QBUI.setTitle(group ? 'Browse · ' + group : 'Browse · Sources');
    main.appendChild(tabs);
    main.appendChild(browseSorter(main, 'Bank order'));
    var list = h('div', { class: 'row-list' });
    browseOrder(St.sourceTree, null, function (x) { return x.group; }).forEach(function (gi) {
      var g = St.sourceTree[gi];
      var gKey = 'g:' + g.group;
      var gHeader = h('div', { class: 'grow' }, h('span', { class: 'title', text: g.group }),
        h('span', { class: 'sub', text: g.sheets.length + ' sheets' }));
      list.appendChild(accordion(_exp.source, gKey,
        [gHeader, h('span', { class: 'count', text: String(g.count) })],
        function () {
          var inner = h('div', { class: 'acc-children' });
          studyButton(inner, QBStore.collectQids(g), null, { srcSel: keysUnder('source', 'g:' + g.group) }, g.group);
          var sheetList = h('div', { class: 'row-list' });
          browseOrder(g.sheets, function (x) { return x.qids.length; }).forEach(function (si2) {
            var s = g.sheets[si2];
            sheetList.appendChild(h('button', { class: 'row-item', onclick: function () { location.hash = '#/qlist?mode=source&group=' + encodeURIComponent(g.group) + '&sheet=' + encodeURIComponent(s.name); } },
              h('div', { class: 'grow' }, h('span', { class: 'title', text: s.name })),
              h('span', { class: 'count', text: String(s.qids.length) }), h('span', { class: 'chev', text: '›' })));
          });
          inner.appendChild(sheetList);
          return inner;
        }));
    });
    main.appendChild(list);
  }

  function badLink(main) { main.appendChild(h('div', { class: 'empty', text: 'This link points nowhere (data changed?).' })); }

  // ================= QLIST =================
  QBUI.route('qlist', function (params, main) {
    var qs = [], title = 'Questions', pref = null, sortKey = 'qlist';
    if (params.get('bookmarked')) {
      qs = St.questions.filter(function (q) { return RT.bookmarks.has(q.id); });
      title = 'Bookmarks'; pref = { bmOnly: true }; sortKey = 'bookmarks';
    } else if (params.get('mistakes')) {
      qs = St.questions.filter(function (q) { var a = RT.attempts.get(q.id); return a && a.lastCorrect === false; });
      title = 'Mistakes'; pref = { mistOnly: true }; sortKey = 'mistakes';
    } else if (params.get('set')) {
      var st0 = setById(params.get('set'));
      if (!st0) return loadSets().then(function () { if (setById(params.get('set'))) QBUI.navigate(); else badLink(main); });
      qs = Array.from(setMembers(st0.filters, st0.scopeQids)).map(function (id) { return St.byId[id]; }).filter(Boolean);
      title = st0.name;
      if (qs.length) listActions(main, qs.map(function (q) { return q.id; }), null, st0.name, true);
      return renderQuestionList(main, qs, title, 'No cards in this set.', 'qlist');
    } else if (params.get('mode') === 'source') {
      var g = St.sourceTree.find(function (x) { return x.group === params.get('group'); });
      var s = g && g.sheets.find(function (x) { return x.name === params.get('sheet'); });
      if (!s) return badLink(main);
      qs = s.qids.map(function (id) { return St.byId[id]; });
      title = s.name;
      pref = { srcSel: keysUnder('source', 'g:' + g.group + '>h:' + s.name) };
    } else {
      var sem = St.outlineTree[+params.get('sem')];
      var course = sem && sem.courses[+params.get('course')];
      var topic = course && course.topics[+params.get('topic')];
      if (!topic) return badLink(main);
      var tkey = 'a:' + course.name + '>t:' + topic.name;
      var st = params.get('st');
      if (st === null) { qs = QBStore.collectQids(topic).map(function (id) { return St.byId[id]; }); title = topic.name; pref = { taxSel: keysUnder('taxonomy', tkey) }; }
      else if (st === 'general') { qs = topic.qids.map(function (id) { return St.byId[id]; }); title = topic.name + ' · general'; pref = { taxSel: [tkey] }; }
      else {
        var stn = topic.subtopics[+st]; if (!stn) return badLink(main);
        var stkey = tkey + '>s:' + stn.name;
        var ss = params.get('ss');
        if (ss === null) {
          qs = QBStore.collectQids(stn).map(function (id) { return St.byId[id]; });
          title = stn.name;
          pref = { taxSel: keysUnder('taxonomy', stkey) };
        } else if (ss === 'general') {
          qs = stn.qids.map(function (id) { return St.byId[id]; });
          title = stn.name + ' · general';
          pref = { taxSel: [stkey] };
        } else {
          var ssn = stn.subsubtopics && stn.subsubtopics[+ss]; if (!ssn) return badLink(main);
          qs = ssn.qids.map(function (id) { return St.byId[id]; });
          title = ssn.name;
          pref = { taxSel: [stkey + '>ss:' + ssn.name] };
        }
      }
    }
    if (qs.length) listActions(main, qs.map(function (q) { return q.id; }), pref, title);
    renderQuestionList(main, qs, title, params.get('bookmarked') ? 'Nothing bookmarked yet. Tap the star on a card to keep it here.'
      : params.get('mistakes') ? 'No mistakes to go over.' : null, sortKey);
  });

  // ================= QUESTION VIEW =================
  QBUI.route('q', function (params, main) {
    var q = St.byId[params.get('id')];
    if (!q) return badLink(main);
    QBUI.setTitle((q.no ? '#' + q.no + ' · ' : '') + q.sheet);
    QBUI.setAction('more', function () { QBCards.cardMenu(q, { from: 'q', onChanged: function () { QBUI.navigate(); } }); });
    var answered = false;

    // meta
    main.appendChild(QBCards.tagRow(q, { onChange: function () { QBUI.navigate(); } }));
    var chipRow = h('p', { class: 'q-chips' }, statusChip(q), kindChip(q), editedChip(q));
    main.appendChild(chipRow);
    main.appendChild(h('div', { class: 'qstem', text: q.q }));

    var solutionBox = h('div', { style: 'display:none' });
    function reveal() {
      if (solutionBox.style.display !== 'none') return;
      solutionBox.style.display = '';
      solutionBox.appendChild(h('div', { class: 'solution' },
        h('strong', { text: answerLine(q) })));
      var ph = printedHint(q); if (ph) solutionBox.appendChild(ph);
      var po = printedOptions(q); if (po) solutionBox.appendChild(po);
      var cb = correctionBlock(q); if (cb) solutionBox.appendChild(cb);
      if (q.myNotes) solutionBox.appendChild(h('div', { class: 'solution' }, h('strong', { text: 'MY NOTES: ' }), q.myNotes));
      solutionBox.appendChild(whyButton(q));
      var fn = flagNote(q); if (fn) solutionBox.appendChild(fn);
    }

    if (q.kind === 'mcq') {
      // `order` holds the SOURCE letters in display order; the button shows the display
      // letter but everything downstream still reasons in source letters, so the workbook,
      // the solutions and the answer key never have to know about the shuffle.
      var order = QBStore.optionOrder(q);
      var btns = {};
      order.forEach(function (L, k) {
        var shown = 'ABCDEFGH'.charAt(k);
        var b = h('button', { class: 'choice', onclick: function () { choose(L); } },
          h('span', { class: 'letter', text: shown }), h('span', { text: q.choices[L] }));
        btns[L] = b; main.appendChild(b);
      });
      var choose = function (L) {
        if (answered) return;
        answered = true;
        if (q.answer) {
          var keys = (q.answers && q.answers.length) ? q.answers : [q.answer];
          var correct = keys.indexOf(L) >= 0;
          btns[L].classList.add(correct ? 'correct' : 'wrong');
          keys.forEach(function (K) { if (btns[K]) btns[K].classList.add('correct'); });
          QBUI.logAttempt(q.id, correct, 'browse');
        } else {
          btns[L].classList.add('wrong');
          toast('No answer key recorded for this item.');
        }
        reveal();
        maybeNextQuiz();
      };
      if (!q.answer) main.appendChild(h('p', { class: 'muted', text: '⚠ No answer key in the bank for this item.' }));
      main.appendChild(h('button', { class: 'btn secondary block', text: 'Show answer without choosing', onclick: function () { answered = true; reveal(); } }));
    } else {
      main.appendChild(h('button', { class: 'btn block', text: 'Show answer', onclick: function () { reveal(); maybeNextQuiz(); } }));
    }
    main.appendChild(solutionBox);

    // quiz-mode auto-next hint
    var isQuiz = params.get('quiz');
    function maybeNextQuiz() { /* prev/next row below covers navigation */ }

    // bookmark + user note
    var bm = h('button', {
      class: 'btn secondary',
      text: RT.bookmarks.has(q.id) ? 'Bookmarked' : 'Bookmark',
      onclick: function () {
        QBUI.toggleBookmark(q.id).then(function (on) { bm.textContent = on ? 'Bookmarked' : 'Bookmark'; toast(on ? 'Bookmarked' : 'Bookmark removed'); });
      }
    });
    main.appendChild(h('div', { class: 'btnrow' }, bm, h('button', {
      class: 'btn secondary', text: 'Edit card',
      onclick: function () { QBUI.go('#/edit?id=' + encodeURIComponent(q.id) + '&from=q'); }
    })));
    var note = h('textarea', { class: 'mynote', placeholder: 'Your note for this question' });
    note.value = RT.usernotes.get(q.id) || '';
    note.addEventListener('blur', function () { QBUI.setUserNote(q.id, note.value.trim()); if (note.value.trim()) toast('Note saved'); });
    main.appendChild(h('label', { class: 'fieldlabel', text: 'My note' }));
    main.appendChild(note);

    main.appendChild(h('p', { class: 'muted src-line' },
      h('span', { class: 'crumb-label', text: 'Source: ' }),
      h('span', { text: [q.group, q.sheet, q.source, q.origQ && ('orig #' + q.origQ)].filter(Boolean).join(' · ') })));

    // prev / next
    if (_currentList && _currentList.length > 1) {
      var idx = _currentList.indexOf(q.id);
      var row = h('div', { class: 'btnrow' },
        h('button', { class: 'btn secondary', text: '‹ Prev', disabled: idx <= 0 ? 'disabled' : null, onclick: function () { QBUI.swap('#/q?id=' + encodeURIComponent(_currentList[idx - 1])); } }),
        h('button', { class: 'btn secondary', text: (idx + 1) + ' / ' + _currentList.length, disabled: 'disabled' }),
        h('button', { class: 'btn secondary', text: 'Next ›', disabled: idx >= _currentList.length - 1 ? 'disabled' : null, onclick: function () { QBUI.swap('#/q?id=' + encodeURIComponent(_currentList[idx + 1])); } }));
      main.appendChild(row);
    }
  });

  // ================= filter picker (taxonomy / source checkbox trees) =================
  // Two independent axes. Nothing ticked on an axis means "everything" on that axis;
  // ticking anything narrows to exactly what is ticked. The axes are ANDed, so
  // "Thermodynamics 1" + "MDSP IBONG" gives the thermo questions from that sheet only.
  // The number on every row is LIVE: it counts only the questions that survive the
  // other filters on the screen (card type, status, bookmarks, Browse scope) and the
  // other axis's picks, so the tree always shows what you would actually get.
  var _pickExp = { taxonomy: new Set(), source: new Set() };

  function intersectSets(a, b) {
    if (!a) return b; if (!b) return a;
    var out = new Set();
    a.forEach(function (id) { if (b.has(id)) out.add(id); });
    return out;
  }

  function makeFilterPicker(pref, onChange, baseFn) {
    var trees = QBStore.selectionTrees();
    function loadSel(axis, keys) { return QBStore.expandSelection(trees[axis], QBStore.pruneSelection(trees[axis], new Set(keys || []))); }
    var sel = { taxonomy: loadSel('taxonomy', pref.taxSel), source: loadSel('source', pref.srcSel) };
    // parent of every key, so unticking a subtopic can untick the topic above it
    var parentOf = {};
    ['taxonomy', 'source'].forEach(function (ax) {
      (function walk(list, par) { list.forEach(function (n) { parentOf[n.key] = par; walk(n.children, n.key); }); })(trees[ax], null);
    });
    var wrap = h('div', { class: 'picker' });

    function axis(id, title, hint, nodes) {
      var set = sel[id];
      var refreshers = [];
      var counts = null;                 // key -> live count (null before the first recount)
      var countLbl = h('span', { class: 'count' });
      var body = h('div', { class: 'pick-body' });
      var clearBtn = h('button', {
        class: 'btn tiny secondary', text: 'Clear',
        onclick: function (e) { e.stopPropagation(); set.clear(); refreshAll(); changed(); }
      });

      function liveCount(n) { return counts ? (counts[n.key] || 0) : n.count; }
      // A ticked key stands for the whole branch under it. Unticking part of a branch
      // therefore unticks the levels above it, leaving only the parts still picked.
      function setSubtree(n, on) {
        (function walk(x) { if (on) set.add(x.key); else set.delete(x.key); x.children.forEach(walk); })(n);
        if (!on) for (var k = parentOf[n.key]; k; k = parentOf[k]) set.delete(k);
      }
      function stateOf(n) {
        if (!n.children.length) return set.has(n.key) ? 'on' : 'off';
        var total = 1, on = set.has(n.key) ? 1 : 0;
        (function walk(list) { list.forEach(function (c) { total++; if (set.has(c.key)) on++; walk(c.children); }); })(n.children);
        if (on === 0) return 'off';
        return on === total ? 'on' : 'mixed';
      }
      function refreshAll() { refreshers.forEach(function (f) { f(); }); refreshHead(); }
      function refreshHead() {
        var picked = 0;
        set.forEach(function () { picked++; });
        var total = nodes.reduce(function (a, n) { return a + liveCount(n); }, 0);
        countLbl.textContent = total + (picked ? ' · ' + picked + ' picked' : '');
        countLbl.classList.toggle('on', !!picked);
      }
      function changed() { if (onChange) onChange(); }

      function renderNode(n, depth) {
        var cb = h('input', { type: 'checkbox', class: 'pick-box' });
        var chev = n.children.length ? h('span', { class: 'chev', text: '›' }) : null;
        var kids = n.children.length ? h('div', { class: 'pick-children' }) : null;
        var cnt = h('span', { class: 'count', text: String(liveCount(n)) });
        var head = h('button', { class: 'pick-head' + (n.children.length ? '' : ' leaf') },
          h('span', { class: 'title', text: n.label }), cnt, chev);
        var row = h('div', { class: 'pick-row' }, h('label', { class: 'pick-check' }, cb), head);
        var node = h('div', { class: 'pick-node d' + depth }, row, kids);

        function toggleBox() { setSubtree(n, cb.checked); refreshAll(); changed(); }
        cb.addEventListener('change', toggleBox);

        function buildKids() {
          if (kids.dataset.built) return;
          n.children.forEach(function (c) { kids.appendChild(renderNode(c, depth + 1)); });
          kids.dataset.built = '1';
        }
        function open(on) {
          if (on) { _pickExp[id].add(n.key); buildKids(); } else { _pickExp[id].delete(n.key); }
          kids.style.display = on ? '' : 'none';
          head.classList.toggle('open', on);
        }
        head.addEventListener('click', function () {
          if (!n.children.length) { cb.checked = !cb.checked; toggleBox(); return; }
          open(!_pickExp[id].has(n.key));
        });

        var paint = function () {
          var st = stateOf(n);
          cb.checked = st === 'on';
          cb.indeterminate = st === 'mixed';
          row.classList.toggle('picked', st !== 'off');
          var c = liveCount(n);
          cnt.textContent = String(c);
          row.classList.toggle('zero', c === 0);
        };
        refreshers.push(paint);
        paint();   // children built after their parent was ticked start out ticked
        if (kids) open(_pickExp[id].has(n.key));
        return node;
      }

      nodes.forEach(function (n) { body.appendChild(renderNode(n, 0)); });
      refreshAll();

      var openBtn = h('button', { class: 'row-item acc-head pick-axis-head' },
        h('div', { class: 'grow' }, h('span', { class: 'title', text: title }), h('span', { class: 'sub', text: hint })),
        countLbl, clearBtn, h('span', { class: 'chev', text: '›' }));
      var axisOpen = false;
      body.style.display = 'none';
      openBtn.addEventListener('click', function () {
        axisOpen = !axisOpen;
        body.style.display = axisOpen ? '' : 'none';
        openBtn.classList.toggle('open', axisOpen);
      });
      return {
        el: h('div', { class: 'acc pick-axis' }, openBtn, body),
        refresh: refreshAll,
        recount: function (elig) { counts = elig ? QBStore.countSelection(nodes, elig) : null; refreshAll(); }
      };
    }

    var axTax = axis('taxonomy', 'Topics', 'Subject area, topic, subtopic, sub-subtopic', trees.taxonomy);
    var axSrc = axis('source', 'Sources', 'Reviewer group and sheet', trees.source);
    wrap.appendChild(axTax.el);
    wrap.appendChild(axSrc.el);

    function qidsOf(id) {
      return sel[id].size ? QBStore.selectionQids(trees[id], sel[id]) : null;
    }
    // Each axis is counted against everything EXCEPT its own picks - counting an axis
    // against itself would just echo the ticks back.
    function recount() {
      var base = baseFn ? baseFn() : null;
      axTax.recount(intersectSets(base, qidsOf('source')));
      axSrc.recount(intersectSets(base, qidsOf('taxonomy')));
    }

    return {
      el: wrap,
      recount: recount,
      // AND of the two axes; an untouched axis contributes no constraint
      sets: function () {
        var out = [];
        var t = qidsOf('taxonomy'); if (t) out.push(t);
        var s = qidsOf('source'); if (s) out.push(s);
        return out;
      },
      pref: function () { return { taxSel: Array.from(sel.taxonomy), srcSel: Array.from(sel.source) }; },
      active: function () { return sel.taxonomy.size + sel.source.size > 0; },
      load: function (p) {
        // refill the same Set objects: each axis holds on to its own Set
        [['taxonomy', p && p.taxSel], ['source', p && p.srcSel]].forEach(function (x) {
          var fresh = loadSel(x[0], x[1]); sel[x[0]].clear(); fresh.forEach(function (k) { sel[x[0]].add(k); });
        });
        axTax.refresh(); axSrc.refresh();
      },
      clear: function () { sel.taxonomy.clear(); sel.source.clear(); axTax.refresh(); axSrc.refresh(); }
    };
  }

  // ================= saved review sets =================
  // A saved set keeps the filters, the dealt queue, the position in it, and how each
  // card was graded in that run. Sets never take cards out of the bank - the same
  // question can sit in any number of sets and still turn up anywhere else.
  var CLEAN_STATUSES = ['confirmed', 'unchecked'];
  var _sets = [];

  function loadSets() {
    return QBDB.get('kv', 'savedSets').then(function (v) { _sets = Array.isArray(v) ? v : []; return _sets; });
  }
  function persistSets() { return QBDB.set('kv', 'savedSets', _sets); }
  function setById(id) { for (var i = 0; i < _sets.length; i++) if (_sets[i].id === id) return _sets[i]; return null; }
  function newSetId() { return 's' + Date.now().toString(36) + Math.random().toString(36).slice(2, 6); }

  function makeSet(kind, name, filters, scopeQids) {
    var st = {
      id: newSetId(), kind: kind, name: name || 'Untitled set',
      filters: filters || {}, scopeQids: (scopeQids && scopeQids.slice()) || null,
      queue: [], idx: 0, done: 0, again: 0, graded: {}, results: {},
      created: Date.now(), updated: Date.now()
    };
    _sets.unshift(st);
    persistSets();
    return st;
  }

  // Rebuild a question scope from stored filters (used by Restart and by resuming a
  // set whose queue has been used up).
  function scopeFromFilters(f, scopeQids) {
    var trees = QBStore.selectionTrees();
    var sc = (scopeQids && scopeQids.length) ? { qids: scopeQids.slice() } : {};
    sc.kinds = [];
    if (f.mcq !== false) sc.kinds.push('mcq');
    if (f.open !== false) sc.kinds.push('open');
    sc.statuses = CLEAN_STATUSES;
    sc.quality = qualityOf(f);
    if (f.bmOnly) sc.bookmarked = new Set(RT.bookmarks.keys());
    var sets = [];
    // picks that no longer exist (a renamed topic) match nothing rather than everything
    if (f.taxSel && f.taxSel.length) sets.push(QBStore.selectionQids(trees.taxonomy, QBStore.pruneSelection(trees.taxonomy, new Set(f.taxSel))));
    if (f.srcSel && f.srcSel.length) sets.push(QBStore.selectionQids(trees.source, QBStore.pruneSelection(trees.source, new Set(f.srcSel))));
    if (sets.length) sc.selectSets = sets;
    return sc;
  }

  // Write the live session back into its set (called after every grade).
  function persistSession() {
    if (!_session || !_session.setId) return;
    var st = setById(_session.setId);
    if (!st) return;
    st.queue = _session.queue.map(function (q) { return q.id; });
    st.idx = _session.idx;
    st.done = _session.done;
    st.again = _session.again;
    st.graded = _session.graded;
    st.results = _session.results;
    st.updated = Date.now();
    persistSets();
  }

  function resumeSet(st) {
    var qs = (st.queue || []).map(function (id) { return St.byId[id]; }).filter(Boolean);
    if (!qs.length || st.idx >= qs.length) return restartSet(st);
    _session = {
      queue: qs, idx: Math.min(st.idx, qs.length), done: st.done || 0, again: st.again || 0,
      graded: st.graded || {}, results: st.results || {},
      setId: st.id, filters: st.filters, scopeQids: st.scopeQids
    };
    QBUI.go('#/cards/session');
  }
  // `replace`: the session takes the place of the current screen (an editor, a summary)
  function restartSet(st, replace) {
    st.queue = []; st.idx = 0; st.done = 0; st.again = 0; st.graded = {}; st.results = {};
    startSession(scopeFromFilters(st.filters, st.scopeQids),
      { maxNew: st.filters.maxNew, maxRev: st.filters.maxRev, mistakesOnly: st.filters.mistOnly, replace: replace },
      { setId: st.id, filters: st.filters, scopeQids: st.scopeQids });
  }
  function setProgress(st) {
    var total = (st.queue || []).length;
    var bits = [];
    if (total) bits.push(st.idx + ' / ' + total + ' reviewed');
    else bits.push('not dealt yet');
    if (st.again) bits.push(st.again + ' relearn');
    var right = 0, n = 0;
    Object.keys(st.results || {}).forEach(function (k) { n++; if (st.results[k]) right++; });
    if (n) bits.push(right + '/' + n + ' right');
    bits.push('saved ' + new Date(st.updated).toLocaleDateString());
    return bits.join(' · ');
  }

  // The list of saved sets shown on the cards / quiz screens. `rerender` redraws the
  // whole screen so counts and progress lines stay honest.
  function savedSetsBox(kind, rerender, onOpen) {
    var mine = _sets.filter(function (s) { return s.kind === kind; });
    var box = h('div', { class: 'row-list setlist' });
    if (!mine.length) return null;
    mine.forEach(function (st) {
      var title = h('span', { class: 'title', text: st.name });
      var sub = h('span', { class: 'sub', text: setProgress(st) });
      var body = h('div', { class: 'grow' }, title, sub);
      var moreStrip = h('div', { class: 'set-more' });
      var actions = h('div', { class: 'set-actions' },
        h('button', { class: 'btn tiny', text: kind === 'quiz' ? 'Deal' : (st.queue && st.queue.length && st.idx < st.queue.length ? 'Resume' : 'Start'), onclick: function () { onOpen(st, false); } }),
        h('button', { class: 'iconbtn more-btn', 'aria-label': 'More', html: QBUI.icon('more'), onclick: function () { row.classList.toggle('show-more'); } }));
      moreStrip.appendChild(h('div', { class: 'set-more-in' },
        kind === 'quiz' ? null : h('button', { class: 'btn tiny secondary', text: 'Restart', onclick: function () { onOpen(st, true); } }),
        h('button', {
          class: 'btn tiny secondary', text: 'Rename',
          onclick: function () {
            var inp = h('input', { type: 'text', class: 'rename-in', value: st.name });
            var save = h('button', {
              class: 'btn tiny', text: 'Save',
              onclick: function () { st.name = inp.value.trim() || st.name; st.updated = Date.now(); persistSets().then(rerender); }
            });
            body.innerHTML = '';
            body.appendChild(inp); body.appendChild(save);
            inp.focus();
          }
        }),
        h('button', {
          class: 'btn tiny danger', text: 'Delete',
          onclick: function () {
            _sets = _sets.filter(function (x) { return x.id !== st.id; });
            if (_session && _session.setId === st.id) _session.setId = null;
            persistSets().then(rerender);
          }
        })));
      var row = h('div', { class: 'row-item set-row' }, h('div', { class: 'set-main' }, body, actions), moreStrip);
      box.appendChild(row);
    });
    return h('div', { class: 'acc' },
      h('div', { class: 'section-label setlist-label', text: kind === 'quiz' ? 'Saved quiz sets' : 'Saved sets' }), box);
  }

  // "Save this set" strip: a name box plus the button that files it away.
  function saveSetRow(kind, defaultName, getFilters, getScopeQids, rerender) {
    var nameIn = h('input', { type: 'text', class: 'setname-in', placeholder: defaultName });
    var btn = h('button', {
      class: 'btn secondary', text: 'Save as a set',
      onclick: function () {
        makeSet(kind, nameIn.value.trim() || defaultName, getFilters(), getScopeQids());
        toast('Saved. It will be waiting at the top of this screen.');
        rerender();
      }
    });
    return h('div', { class: 'saverow' }, nameIn, btn);
  }

  // ================= QUIZ BUILDER =================
  // Same two pickers as the flashcard screen, but it deals a one-off set of
  // answerable MCQs instead of scheduling SRS cards. Saved quiz sets keep the picks
  // and deal a fresh draw each time - handy the morning of a quiz.
  QBUI.route('quiz', function (params, main) {
    QBUI.setTitle('Build a quiz');
    Promise.all([QBDB.get('kv', 'quizFilters'), loadSets()]).then(function (r) { buildQuiz(main, r[0] || {}); });
  });

  function buildQuiz(main, pref) {
    main.innerHTML = '';
    var rerender = function () { buildQuiz(main, currentFilters()); };

    var saved = savedSetsBox('quiz', rerender, function (st) {
      QBDB.set('kv', 'quizFilters', st.filters);
      dealQuiz(quizPool(st.filters), st.filters.n || 20);
    });
    if (saved) main.appendChild(saved);

    main.appendChild(h('p', { class: 'muted', text: 'Random answerable MCQs. Leave a picker untouched to draw from the whole bank.' }));

    var picker = makeFilterPicker(pref, function () { refresh(); }, function () {
      return new Set(basePool().map(function (q) { return q.id; }));
    });
    main.appendChild(picker.el);

    var quality = qualityBoxes(pref, function () { refresh(); });
    main.appendChild(quality.el);
    var bmOnly = check('Bookmarked only', !!pref.bmOnly);
    var mistOnly = check('Mistakes only (last attempt wrong)', !!pref.mistOnly);
    var qg = h('div', { class: 'group' });
    [bmOnly, mistOnly].forEach(function (c) {
      qg.appendChild(c.el);
      c.box.addEventListener('change', function () { refresh(); });
    });
    var nIn = h('input', { type: 'text', inputmode: 'numeric', value: String(pref.n || 20) });
    nIn.addEventListener('input', function () { refresh(); });
    qg.appendChild(h('label', { class: 'group-row input-row' }, h('span', { class: 'grow title', text: 'How many questions' }), nIn));
    main.appendChild(qg);

    function currentFilters() {
      var p = picker.pref();
      var qv = quality.value();
      return { bmOnly: bmOnly.box.checked, mistOnly: mistOnly.box.checked, n: +nIn.value || 20, taxSel: p.taxSel, srcSel: p.srcSel,
               qVer: qv.qVer, qSrc: qv.qSrc, qWarn: qv.qWarn };
    }
    // everything except the picker's own axes - this is what the tree counts against
    function basePool() { return quizPool(currentFilters(), true); }
    function pool() {
      var qs = quizPool(currentFilters(), true);
      var sets = picker.sets();
      if (!sets.length) return qs;
      return qs.filter(function (q) { return sets.every(function (s) { return s.has(q.id); }); });
    }
    function savePrefs() { QBDB.set('kv', 'quizFilters', currentFilters()); }

    main.appendChild(saveSetRow('quiz', 'Quiz set ' + (_sets.filter(function (s) { return s.kind === 'quiz'; }).length + 1),
      currentFilters, function () { return null; }, rerender));

    main.appendChild(h('button', {
      class: 'btn block', text: 'Start quiz',
      onclick: function () { savePrefs(); dealQuiz(pool(), +nIn.value || 20); }
    }));

    var statusBox = h('div', { class: 'deck-status' });
    main.appendChild(statusBox);
    function refresh() {
      savePrefs();
      picker.recount();
      var n = pool().length;
      statusBox.innerHTML = '';
      statusBox.appendChild(h('div', { class: 'deck-line', text: n
        ? 'Quiz pool: ' + n + ' answerable questions match · drawing ' + Math.min(n, +nIn.value || 20)
        : 'Nothing matches these filters. Widen the topic or source picks.' }));
    }
    refresh();
  }

  // Answerable MCQs under a set of quiz filters. `ignoreSelection` leaves the
  // taxonomy/source picks out, which is what the live tree counts need.
  function quizPool(f, ignoreSelection) {
    var sc = defaultScope();
    sc.kinds = ['mcq'];
    sc.quality = qualityOf(f);
    if (f.bmOnly) sc.bookmarked = new Set(RT.bookmarks.keys());
    if (!ignoreSelection) {
      var full = scopeFromFilters({ taxSel: f.taxSel, srcSel: f.srcSel });
      if (full.selectSets) sc.selectSets = full.selectSets;
    }
    var qs = QBStore.filterQuestions(sc).filter(function (q) { return q.answer && Object.keys(q.choices || {}).length; });
    if (f.mistOnly) qs = qs.filter(function (q) { var a = RT.attempts.get(q.id); return a && a.lastCorrect === false; });
    return qs;
  }

  function dealQuiz(pool, n, title) {
    var avail = pool.slice(), pick = [];
    for (var i = 0; i < n && avail.length; i++) pick.push(avail.splice(Math.floor(Math.random() * avail.length), 1)[0]);
    if (!pick.length) { toast('Nothing matches these filters.'); return; }
    startPractice(pick.map(function (q) { return q.id; }), title || 'Quiz');
    _practice.again = function () { dealQuiz(pool, n, title); };
  }

  // ================= REVIEW: sets =================
  // Review starts from a set. A set is a saved group of filters (topics, sources, card
  // type, quality, limits) and nothing else decides what is in it: a card belongs to the
  // set while it matches the filters, so a card edited into another topic leaves the set
  // at once, including a session that is already running. A set also remembers where its
  // last session stopped.
  var _memo = { key: null, ids: null };
  function setMembers(f, scopeQids) {
    f = f || {};
    var key = QBStore.version() + '|' + St.questions.length + '|' + JSON.stringify(f) + '|' + (scopeQids ? scopeQids.length + ':' + scopeQids[0] : '');
    if (_memo.key === key && !f.mistOnly) return _memo.ids;
    var pool = QBStore.filterQuestions(scopeFromFilters(f, scopeQids));
    if (f.mistOnly) pool = pool.filter(function (q) { var a = RT.attempts.get(q.id); return a && a.lastCorrect === false; });
    _memo = { key: key, ids: new Set(pool.map(function (q) { return q.id; })) };
    return _memo.ids;
  }
  function setCounts(f, scopeQids) {
    var ids = setMembers(f, scopeQids), now = Date.now(), due = 0, fresh = 0, n = 0;
    ids.forEach(function (id) {
      n++;
      var s = RT.srs.get(id);
      if (QBSR.isHidden(s, now)) return;
      if (QBSR.isNew(s)) fresh++;
      else if (QBSR.isDue(s, now)) due++;
    });
    return { total: n, due: due, fresh: fresh };
  }
  // "Thermodynamics 1 › Ideal gases, Refrigeration" - the highest picked level of each branch
  function pickSummary(keys) {
    if (!keys || !keys.length) return '';
    var set = new Set(keys), out = [];
    keys.forEach(function (k) {
      var parent = k.lastIndexOf('>') > 0 ? k.slice(0, k.lastIndexOf('>')) : null;
      if (parent && set.has(parent)) return;
      var parts = k.split('>').map(function (p) { return p.replace(/^[a-z]:/, ''); });
      out.push(parts.join(' › '));
    });
    return out.length > 2 ? out.slice(0, 2).join(', ') + ' and ' + (out.length - 2) + ' more' : out.join(', ');
  }
  function filterSummary(f, scopeQids) {
    f = f || {};
    var bits = [];
    var t = pickSummary(f.taxSel), s = pickSummary(f.srcSel);
    if (t) bits.push(t);
    if (s) bits.push(s);
    if (scopeQids && scopeQids.length) bits.push(scopeQids.length + ' cards picked in Browse');
    if (!bits.length) bits.push('All subject areas');
    if (f.mcq === false && f.open !== false) bits.push('problem-solving only');
    if (f.open === false && f.mcq !== false) bits.push('multiple choice only');
    if (f.bmOnly) bits.push('bookmarked');
    if (f.mistOnly) bits.push('mistakes');
    return bits.join(' · ');
  }
  // a set whose picked topics were all renamed or deleted must not quietly become "everything"
  function setIsBroken(st) {
    var f = st.filters || {}, trees = QBStore.selectionTrees();
    if (f.taxSel && f.taxSel.length && !QBStore.pruneSelection(trees.taxonomy, new Set(f.taxSel)).size) return true;
    if (f.srcSel && f.srcSel.length && !QBStore.pruneSelection(trees.source, new Set(f.srcSel)).size) return true;
    return false;
  }
  // Deal the unreviewed part of a set's queue again from its current filters.
  function redealRest(st) {
    var f = st.filters || {}, now = Date.now();
    var done = (st.queue || []).slice(0, st.idx || 0), doneSet = new Set(done);
    var newSeen = done.filter(function (id) { var x = RT.srs.get(id); return x && (x.reps || 0) <= 1; }).length;
    var due = [], fresh = [];
    setMembers(f, st.scopeQids).forEach(function (id) {
      if (doneSet.has(id)) return;
      var x = RT.srs.get(id);
      if (QBSR.isHidden(x, now)) return;
      if (QBSR.isNew(x)) fresh.push(id);
      else if (QBSR.isDue(x, now)) due.push(id);
    });
    due.sort(function (a, b) { return RT.srs.get(a).due - RT.srs.get(b).due; });
    var maxRev = f.maxRev != null ? f.maxRev : 100, maxNew = f.maxNew != null ? f.maxNew : 20;
    st.queue = done.concat(due.slice(0, maxRev), fresh.slice(0, Math.max(0, maxNew - newSeen)));
    st.idx = done.length;
  }
  function inProgress(st) { return !!(st.queue && st.queue.length && st.idx < st.queue.length); }
  function openSet(st) {
    st.used = Date.now(); persistSets();
    QBUI.recent({ kind: 'Review set', title: st.name, hash: '#/cards?open=' + encodeURIComponent(st.id) });
    if (inProgress(st)) resumeSet(st); else restartSet(st);
  }
  function deleteSet(st, after) {
    QBCards.sheet({ title: 'Delete "' + st.name + '"?', message: 'Only the set goes. The cards and their review progress stay.',
      items: [{ label: 'Delete set', danger: true, onclick: function () {
        _sets = _sets.filter(function (x) { return x.id !== st.id; });
        if (_session && _session.setId === st.id) _session.setId = null;
        persistSets().then(after);
      } }] });
  }
  function setMenu(st, after) {
    QBCards.sheet({ title: st.name, message: filterSummary(st.filters, st.scopeQids), items: [
      { label: 'Edit set', onclick: function () { QBUI.go('#/cards/set?id=' + encodeURIComponent(st.id)); } },
      inProgress(st) ? { label: 'Start over', detail: 'deal a fresh session', onclick: function () { restartSet(st); } } : null,
      { label: 'See its cards', onclick: function () { _currentList = Array.from(setMembers(st.filters, st.scopeQids)); QBUI.go('#/qlist?set=' + encodeURIComponent(st.id)); } },
      { label: 'Delete set', danger: true, onclick: function () { deleteSet(st, after); } }
    ] });
  }

  QBUI.route('cards', function (params, main) {
    QBUI.setTitle('Cards');
    if (_pendingScope) { QBUI.swap('#/cards/set?new=1&scope=1'); return; }
    var openId = params.get('open');
    loadSets().then(function () {
      // an address kept in Recents; Today opens the set itself, so this is only a fallback
      if (openId) { QBUI.swap('#/cards'); return; }
      renderSetList(main);
    });
  });

  function renderSetList(main) {
    main.innerHTML = '';
    var mine = _sets.filter(function (s) { return s.kind === 'cards'; });
    var head = h('div', { class: 'section-label set-head' }, h('span', { text: 'Review sets' }));
    var sorter = QBUI.sortControl({ key: 'sets', options: [['used', 'Last used'], ['name', 'Name'], ['due', 'Most due'], ['created', 'Newest']],
      onChange: function () { paint(); } });
    if (mine.length > 1) head.appendChild(sorter.el);
    main.appendChild(head);
    var list = h('div', { class: 'group setlist2' });
    main.appendChild(list);
    main.appendChild(h('button', { class: 'btn block new-set', text: 'New set', onclick: function () { QBUI.go('#/cards/set?new=1'); } }));
    main.appendChild(h('p', { class: 'footnote', text: 'A set keeps your filters. Cards join or leave it as you edit them.' }));

    // the card browser: every card, or the bank laid out by topic or by source
    main.appendChild(sectionLabel('Card browser'));
    var bg = h('div', { class: 'group' });
    var brow = function (title, sub, hash, value) {
      bg.appendChild(h('button', { class: 'group-row nav', onclick: function () { QBUI.go(hash); } },
        h('div', { class: 'grow' }, h('span', { class: 'title', text: title }), h('span', { class: 'sub', text: sub })),
        value ? h('span', { class: 'value', text: value }) : null, h('span', { class: 'chev' })));
    };
    brow('All cards', 'Search, filter, edit and organise', '#/cardbrowser?filter=all', St.questions.length.toLocaleString());
    brow('By subject and topic', 'The course outline', '#/browse?mode=outline');
    brow('By source', 'Reviewer files and their sheets', '#/browse?mode=source');
    if (St.edits.size) brow('Edited cards', 'Cards you changed in the app', '#/cardbrowser?filter=edited', String(St.edits.size));
    main.appendChild(bg);
    // saved searches from the card browser, like Anki's sidebar
    if (window.QBCards && QBCards.loadSaved) QBCards.loadSaved().then(function (saved) {
      saved.map(function (sv, i) { return [sv, i]; }).sort(function (a, b) { return QBUI.cmpText(a[0].name, b[0].name); }).forEach(function (x) {
        brow(x[0].name, 'Saved search', '#/cardbrowser?saved=' + x[1]);
      });
    });

    function row(opts) {
      var c = opts.counts;
      var right = h('div', { class: 'set-nums' },
        c.due ? h('span', { class: 'ak-n rev', text: String(c.due) }) : null,
        c.fresh ? h('span', { class: 'ak-n new', text: String(c.fresh) }) : null,
        !c.due && !c.fresh ? h('span', { class: 'set-done', text: 'Done' }) : null);
      var r = h('div', { class: 'group-row set-row2' + (opts.broken ? ' broken' : '') },
        h('button', { class: 'grow set-open', onclick: opts.open },
          h('span', { class: 'title', text: opts.name }),
          h('span', { class: 'sub', text: opts.sub })),
        right,
        opts.menu ? h('button', { class: 'iconbtn more-btn', 'aria-label': 'Set options', html: QBUI.icon('more'), onclick: opts.menu }) : h('span', { class: 'more-gap' }));
      return r;
    }
    function paint() {
      list.innerHTML = '';
      var all = setCounts({});
      list.appendChild(row({ name: 'All cards', sub: 'Every subject area · ' + all.total.toLocaleString() + ' cards', counts: all,
        open: function () { startSession(scopeFromFilters({}), { maxNew: St.settings.newPerDay || 20, maxRev: 200 }, { filters: {} }); } }));
      var rows = mine.map(function (st) {
        var broken = setIsBroken(st);
        return { st: st, broken: broken, c: broken ? { total: 0, due: 0, fresh: 0 } : setCounts(st.filters, st.scopeQids) };
      });
      var how = sorter.value();
      rows.sort(function (a, b) {
        if (how === 'name') return QBUI.cmpText(a.st.name, b.st.name);
        if (how === 'due') return (b.c.due - a.c.due) || (b.c.fresh - a.c.fresh);
        if (how === 'created') return (b.st.created || 0) - (a.st.created || 0);
        return (b.st.used || b.st.updated || 0) - (a.st.used || a.st.updated || 0);
      });
      rows.forEach(function (x) {
        var st = x.st;
        var sub = x.broken ? 'Its topics were renamed or removed. Edit the set.'
          : filterSummary(st.filters, st.scopeQids) + ' · ' + x.c.total.toLocaleString() + ' cards' + (inProgress(st) ? ' · ' + st.idx + ' of ' + st.queue.length + ' done' : '');
        list.appendChild(row({ name: st.name, sub: sub, counts: x.c, broken: x.broken,
          open: function () { if (x.broken) QBUI.go('#/cards/set?id=' + encodeURIComponent(st.id)); else openSet(st); },
          menu: function (e) { e.stopPropagation(); setMenu(st, function () { renderSetList(main); }); } }));
      });
    }
    paint();
  }

  // ---- create or edit a set ----
  QBUI.route('cards/set', function (params, main) {
    var scope = params.get('scope') ? _pendingScope : null; _pendingScope = null;
    var given = params.get('pref') ? _pendingSetPref : null; _pendingSetPref = null;
    loadSets().then(function () {
      var st = params.get('id') ? setById(params.get('id')) : null;
      if (params.get('id') && !st) return badLink(main);
      var f = st ? Object.assign({}, st.filters) : (given ? Object.assign({}, given.pref) : {});
      var scopeQids = st ? st.scopeQids : (scope ? scope.qids : null);
      buildSetEditor(main, st, f, scopeQids, given && given.name);
    });
  });

  function buildSetEditor(main, st, pref, scopeQids, suggested) {
    main.innerHTML = '';
    QBUI.setTitle(st ? 'Edit set' : 'New set');
    var n = _sets.filter(function (s) { return s.kind === 'cards'; }).length + 1;
    var nameIn = h('input', { type: 'text', class: 'setname-in', value: st ? st.name : (suggested || ''), placeholder: 'Set ' + n });
    main.appendChild(h('div', { class: 'group' }, h('label', { class: 'group-row input-row' }, h('span', { class: 'title', text: 'Name' }), nameIn)));

    if (scopeQids && scopeQids.length) {
      main.appendChild(h('div', { class: 'scope-banner' },
        h('div', { class: 'grow' },
          h('span', { class: 'title', text: 'Limited to ' + scopeQids.length + ' cards picked in Browse' }),
          h('span', { class: 'sub', text: 'The filters below narrow these cards further.' })),
        h('button', { class: 'btn tiny secondary', text: 'Remove limit', onclick: function () { var nm = nameIn.value; scopeQids = null; buildSetEditor(main, st, currentFilters(), null, nm); } })));
    }

    main.appendChild(h('div', { class: 'section-label', text: 'Cards in this set' }));
    var picker = makeFilterPicker(pref, function () { refresh(); }, function () { return basePool(); });
    main.appendChild(picker.el);

    var mcq = check('Multiple-choice cards', pref.mcq !== false), open = check('Problem-solving and open cards', pref.open !== false);
    var types = h('div', { class: 'group' });
    [mcq, open].forEach(function (c) { types.appendChild(c.el); c.box.addEventListener('change', function () { refresh(); }); });
    main.appendChild(types);

    var more = h('details', { class: 'more-opts' }, h('summary', { text: 'More options' }));
    var bmOnly = check('Bookmarked only', !!pref.bmOnly);
    var mistOnly = check('Mistakes only (last attempt wrong)', !!pref.mistOnly);
    var og = h('div', { class: 'group' });
    [bmOnly, mistOnly].forEach(function (c) { og.appendChild(c.el); c.box.addEventListener('change', function () { refresh(); }); });
    var newIn = h('input', { type: 'text', inputmode: 'numeric', value: String(pref.maxNew != null ? pref.maxNew : (St.settings.newPerDay || 20)) });
    var revIn = h('input', { type: 'text', inputmode: 'numeric', value: String(pref.maxRev != null ? pref.maxRev : 100) });
    og.appendChild(h('label', { class: 'group-row input-row' }, h('span', { class: 'grow title', text: 'New cards per session, at most' }), newIn));
    og.appendChild(h('label', { class: 'group-row input-row' }, h('span', { class: 'grow title', text: 'Due reviews per session, at most' }), revIn));
    [newIn, revIn].forEach(function (x) { x.addEventListener('input', function () { refresh(); }); });
    more.appendChild(og);
    var quality = qualityBoxes(pref, function () { refresh(); });
    more.appendChild(quality.el);
    main.appendChild(more);

    function currentFilters() {
      var p = picker.pref(), qv = quality.value();
      return {
        mcq: mcq.box.checked, open: open.box.checked,
        qVer: qv.qVer, qSrc: qv.qSrc, qWarn: qv.qWarn,
        bmOnly: bmOnly.box.checked, mistOnly: mistOnly.box.checked,
        maxNew: +newIn.value || 0, maxRev: +revIn.value || 0,
        taxSel: p.taxSel, srcSel: p.srcSel
      };
    }
    // what the tree rows count against: every filter on this screen except the trees
    function basePool() {
      var f = currentFilters(); f.taxSel = []; f.srcSel = [];
      return setMembers(f, scopeQids);
    }

    var statusBox = h('div', { class: 'deck-status' });
    var saveBtn = h('button', { class: 'btn block', text: st ? 'Save changes' : 'Create set', onclick: function () { save(false); } });
    var startBtn = h('button', { class: 'btn secondary block', text: st ? 'Save and review' : 'Create and review', onclick: function () { save(true); } });
    saveBtn.className = 'btn'; startBtn.className = 'btn secondary';
    main.appendChild(h('div', { class: 'sticky-cta set-cta' }, statusBox, h('div', { class: 'btnrow' }, saveBtn, startBtn)));
    if (st) main.appendChild(h('button', { class: 'link-btn danger', text: 'Delete this set', onclick: function () { deleteSet(st, function () { QBUI.up('#/cards'); }); } }));

    function save(start) {
      var f = currentFilters();
      var name = nameIn.value.trim() || nameIn.placeholder;
      var target = st;
      if (!target) target = makeSet('cards', name, f, scopeQids);
      else {
        target.name = name; target.filters = f; target.scopeQids = scopeQids ? scopeQids.slice() : null;
        target.updated = Date.now();
        // A session in progress follows the new filters at once: what was already reviewed
        // stays behind, and the rest of the queue is dealt again from the new filters.
        if (inProgress(target)) redealRest(target);
        if (_session && _session.setId === target.id) {
          _session.filters = f; _session.scopeQids = target.scopeQids;
          _session.queue = target.queue.map(function (id) { return St.byId[id]; }).filter(Boolean);
          _session.idx = target.idx;
        }
        persistSets();
      }
      toast(st ? 'Set saved' : 'Set created');
      if (start) { target.used = Date.now(); persistSets(); restartSet(target, true); }
      else QBUI.up('#/cards');
    }
    function refresh() {
      picker.recount();
      var f = currentFilters();
      var c = setCounts(f, scopeQids);
      var nTake = Math.min(c.due, f.maxRev) + Math.min(c.fresh, f.maxNew);
      statusBox.innerHTML = '';
      statusBox.appendChild(h('div', { class: 'deck-line', text: c.total
        ? c.total.toLocaleString() + ' cards · ' + c.due + ' due · ' + c.fresh + ' new · next session ' + nTake
        : 'No cards match these filters yet.' }));
      startBtn.disabled = !nTake;
    }
    refresh();
  }

  function check(label, on) {
    var box = h('input', { type: 'checkbox', class: 'switch' });
    box.checked = on;
    return { el: h('label', { class: 'checkrow group-row' }, h('span', { class: 'grow title', text: label }), box), box: box };
  }

  function startSession(scope, opts, meta) {
    var pool = QBStore.filterQuestions(scope);
    if (opts.mistakesOnly) pool = pool.filter(function (q) { var a = RT.attempts.get(q.id); return a && a.lastCorrect === false; });
    var now = Date.now();
    var due = [], fresh = [];
    pool.forEach(function (q) {
      var s = RT.srs.get(q.id);
      if (QBSR.isHidden(s, now)) return;
      if (QBSR.isNew(s)) fresh.push(q);
      else if (QBSR.isDue(s, now)) due.push({ q: q, due: s.due });
    });
    due.sort(function (a, b) { return a.due - b.due; });
    var queue = due.slice(0, opts.maxRev === 0 ? 0 : (opts.maxRev || 100)).map(function (x) { return x.q; })
      .concat(fresh.slice(0, opts.maxNew === 0 ? 0 : (opts.maxNew || 20)));
    if (!queue.length) { toast('Nothing due and no new cards here right now.'); return; }
    _session = {
      queue: queue, idx: 0, done: 0, again: 0, graded: {}, results: {},
      setId: (meta && meta.setId) || null,
      filters: (meta && meta.filters) || null,
      scopeQids: (meta && meta.scopeQids) || null
    };
    persistSession();
    if (opts.replace || QBUI.parseHash().path === 'cards/session') QBUI.swap('#/cards/session');
    else QBUI.go('#/cards/session');
  }

  // The reviewer, laid out like AnkiDroid: the card fills the screen, the counts sit on
  // top (new blue, relearning red, review green), and one bar at the bottom holds
  // "Show answer" and then the four answer buttons with their next intervals.
  // Cards that stopped matching the session's filters (edited into another topic, say)
  // leave the queue. Returns how many left.
  function pruneSession(s) {
    if (!s || !s.filters || s.idx >= s.queue.length) return 0;
    var mem = setMembers(s.filters, s.scopeQids), gone = 0;
    for (var k = s.queue.length - 1; k >= s.idx; k--) {
      if (!mem.has(s.queue[k].id)) { if (s.relearn) delete s.relearn[s.queue[k].id]; s.queue.splice(k, 1); gone++; }
    }
    if (gone) persistSession();
    return gone;
  }
  QBUI.route('cards/session', function (params, main) {
    var gone = pruneSession(_session);
    if (gone) toast(gone === 1 ? 'That card no longer fits this set, so it left the session.' : gone + ' cards no longer fit this set and left the session.');
    if (!_session || _session.idx >= _session.queue.length) return sessionSummary(main);
    var s = _session;
    var q = s.queue[s.idx];
    var inSet = s.setId ? setById(s.setId) : null;
    QBUI.setTitle(inSet ? inSet.name : 'Review');
    QBUI.setAction('edit', function () { QBUI.go('#/edit?id=' + encodeURIComponent(q.id) + '&from=session'); });
    s.relearn = s.relearn || {};
    s.history = s.history || [];
    var nNew = 0, nLearn = 0, nRev = 0;
    for (var i = s.idx; i < s.queue.length; i++) {
      var id = s.queue[i].id;
      if (s.relearn[id]) nLearn++;
      else if (QBSR.isNew(RT.srs.get(id))) nNew++;
      else nRev++;
    }
    var total = s.queue.length;
    var bm = h('button', {
      class: 'iconbtn bm-btn' + (RT.bookmarks.has(q.id) ? ' on' : ''), 'aria-label': 'Bookmark', html: QBUI.icon('star'),
      onclick: function (e) {
        e.stopPropagation();
        QBUI.toggleBookmark(q.id).then(function (on) { bm.classList.toggle('on', on); toast(on ? 'Bookmarked' : 'Bookmark removed'); });
      }
    });
    var saveExit = h('button', {
      class: 'link-btn save-exit', text: s.setId ? 'Save & leave' : 'Leave',
      onclick: function () {
        persistSession();
        if (s.setId) toast('Saved. Tap the set to carry on.');
        QBUI.leave('#/cards');
      }
    });
    var moreBtn = h('button', {
      class: 'iconbtn ak-more', 'aria-label': 'Card menu', html: QBUI.icon('more'),
      onclick: function (e) {
        e.stopPropagation();
        QBCards.cardMenu(q, {
          from: 'session',
          onChanged: function () { QBUI.navigate(); },
          // buried, suspended or rescheduled: take it out of this session
          onRemoved: function () {
            for (var k = s.queue.length - 1; k >= s.idx; k--) if (s.queue[k].id === q.id) s.queue.splice(k, 1);
            delete s.relearn[q.id];
            persistSession();
            QBUI.navigate();
          }
        });
      }
    });
    // back to the card before this one, with its grade taken back (AnkiDroid's Undo)
    var undoBtn = h('button', {
      class: 'iconbtn ak-undo', 'aria-label': 'Previous card', html: QBUI.icon('undo'),
      onclick: function (e) { e.stopPropagation(); undoLast(); }
    });
    if (!s.history.length) undoBtn.disabled = true;
    var tb = document.querySelector('header.topbar');
    if (tb && tb.offsetHeight) document.documentElement.style.setProperty('--topbar-h', tb.offsetHeight + 'px');
    main.appendChild(h('div', { class: 'ak-top' },
      h('div', { class: 'fc-progress' },
        h('span', { class: 'ak-n new', text: String(nNew) }),
        h('span', { class: 'ak-n learn', text: String(nLearn) }),
        h('span', { class: 'ak-n rev', text: String(nRev) }),
        h('span', { class: 'ak-left', text: (total - s.idx) + ' left' })),
      saveExit, undoBtn, bm, moreBtn));
    main.appendChild(h('div', { class: 'meter thin ak-meter' }, h('div', { style: 'width:' + Math.round(100 * s.idx / Math.max(1, total)) + '%' })));

    var card = h('div', { class: 'fc-card ak-card' });
    var cflag = QBCards.flagOf(q.id);
    if (cflag) { card.classList.add('flagged'); card.style.setProperty('--flag', QBCards.FLAGS[cflag].color); }
    var front = h('div', { class: 'ak-front' });
    var back = h('div', { class: 'fc-back ak-back' });
    card.appendChild(front); card.appendChild(back);
    main.appendChild(card);
    var bar = h('div', { class: 'ak-bar' });
    main.appendChild(bar);

    var answerable = q.kind === 'mcq' && !!q.answer && Object.keys(q.choices).length > 0;
    var btns = {}, answered = false;

    function showAnswerBar() {
      bar.innerHTML = '';
      bar.appendChild(h('button', { class: 'ak-show', text: 'Show answer', onclick: function (e) { e.stopPropagation(); flip(); } }));
    }
    function buildFront() {
      front.innerHTML = ''; back.innerHTML = '';
      card.classList.remove('flipped');
      answered = false; btns = {};
      // re-tagging a card here can move it out of the set; the session then drops it
      front.appendChild(window.QBCards && QBCards.tagRow ? QBCards.tagRow(q, { onChange: function () {
        if (s.filters && !setMembers(s.filters, s.scopeQids).has(q.id)) QBUI.navigate();
      } }) : h('div', { class: 'side-label', text: q.subjectArea || q.group || '' }));
      front.appendChild(h('div', { class: 'qstem', text: q.q }));
      if (q.kind === 'mcq') {
        QBStore.optionOrder(q).forEach(function (L, k) {
          var shown = 'ABCDEFGH'.charAt(k);
          var b = h('button', { class: 'choice', onclick: function (e) {
            e.stopPropagation();
            if (answerable) answer(L); else flip();
          } }, h('span', { class: 'letter', text: shown }), h('span', { text: q.choices[L] }));
          btns[L] = b; front.appendChild(b);
        });
      }
      showAnswerBar();
    }
    function markKey() {
      var keys = (q.answers && q.answers.length) ? q.answers : [q.answer];
      keys.forEach(function (K) { if (btns[K]) btns[K].classList.add('correct'); });
      return keys;
    }
    // colour the chosen option green or red, mark the right one, then show the back
    function answer(L) {
      if (answered) return;
      var keys = markKey();
      btns[L].classList.add(keys.indexOf(L) >= 0 ? 'correct' : 'wrong');
      flip();
    }
    function flip() {
      if (answered) return;
      answered = true;
      if (answerable) markKey();
      card.classList.add('flipped');
      var tools = backSide(back, q);
      tools.insertBefore(h('button', { class: 'link-btn flip-btn', text: 'Undo answer', onclick: function (e) { e.stopPropagation(); buildFront(); } }), tools.firstChild);
      var state = RT.srs.get(q.id) || QBSR.newState();
      var prev = QBSR.preview(state);
      var row = h('div', { class: 'grade-row ak-grades' });
      [['Again', 'g0'], ['Hard', 'g1'], ['Good', 'g2'], ['Easy', 'g3']].forEach(function (def, g) {
        row.appendChild(h('button', { class: def[1], onclick: function (e) { e.stopPropagation(); grade(g); } },
          h('small', { text: prev[g] }), def[0]));
      });
      bar.innerHTML = '';
      bar.appendChild(row);
      // bring the answer into view on long cards
      setTimeout(function () { var hr = back.querySelector('.ak-hr'); if (hr && hr.scrollIntoView && card.scrollHeight > window.innerHeight * 0.7) hr.scrollIntoView({ block: 'start', behavior: 'smooth' }); }, 30);
    }
    function grade(g) {
      var had = RT.srs.get(q.id);
      var prevState = had || QBSR.newState();
      var att = RT.attempts.get(q.id);
      var entry = {
        id: q.id, idx: s.idx, srs: had ? Object.assign({}, had) : null,
        attempt: att ? Object.assign({}, att) : null, relearn: !!s.relearn[q.id],
        graded: s.graded[q.id], result: s.results[q.id], inserted: -1, logKey: null
      };
      QBUI.setSrs(q.id, QBSR.grade(prevState, g));
      var lp = QBUI.logAttempt(q.id, g >= 2, 'cards');
      if (lp && lp.then) lp.then(function (k) { entry.logKey = k; });
      s.done++;
      s.graded[q.id] = g;
      s.results[q.id] = g >= 2;
      if (g === 0) { // re-queue a few cards later
        s.again++;
        s.relearn[q.id] = 1;
        var pos = Math.min(s.idx + 5, s.queue.length);
        s.queue.splice(pos, 0, q);
        entry.inserted = pos;
      } else if (s.relearn[q.id]) delete s.relearn[q.id];
      entry.again = g === 0;
      s.history.push(entry);
      if (s.history.length > 50) s.history.shift();
      s.idx++;
      persistSession();
      QBUI.navigate();
    }
    function undoLast() {
      var e = s.history.pop();
      if (!e) return;
      if (e.srs) QBUI.setSrs(e.id, e.srs);
      else { RT.srs.delete(e.id); QBDB.del('srs', e.id); }
      if (e.attempt) RT.attempts.set(e.id, e.attempt); else RT.attempts.delete(e.id);
      if (e.logKey != null) QBDB.del('log', e.logKey);
      if (e.inserted >= 0 && s.queue[e.inserted] && s.queue[e.inserted].id === e.id) s.queue.splice(e.inserted, 1);
      if (e.relearn) s.relearn[e.id] = 1; else delete s.relearn[e.id];
      if (e.graded === undefined) delete s.graded[e.id]; else s.graded[e.id] = e.graded;
      if (e.result === undefined) delete s.results[e.id]; else s.results[e.id] = e.result;
      s.done = Math.max(0, s.done - 1);
      if (e.again) s.again = Math.max(0, s.again - 1);
      s.idx = e.idx;
      persistSession();
      toast('Back to the previous card');
      QBUI.navigate();
    }
    // tapping anywhere on the card shows the answer (as in AnkiDroid); MCQ options answer directly
    card.onclick = function () { if (!answered && !answerable) flip(); };
    buildFront();
  });

  function sessionSummary(main) {
    QBUI.setTitle('Session done');
    var s = _session || { done: 0, again: 0, results: {} };
    var right = 0, n = 0;
    Object.keys(s.results || {}).forEach(function (k) { n++; if (s.results[k]) right++; });
    persistSession();
    var st = s.setId ? setById(s.setId) : null;
    main.appendChild(h('div', { class: 'hero center' },
      h('div', { class: 'big-score', text: n ? right + ' / ' + n : String(s.done) }),
      h('div', { class: 'hero-sub', text: (n ? 'answered right · ' : 'cards reviewed · ') + s.again + ' sent to relearn' })));
    if (st) {
      main.appendChild(h('p', { class: 'muted', text: 'Progress saved to "' + st.name + '".' }));
      main.appendChild(h('button', { class: 'btn block', text: 'Review this set again', onclick: function () { restartSet(st, true); } }));
    }
    main.appendChild(h('button', { class: 'btn ' + (st ? 'secondary ' : '') + 'block', text: 'Back to sets', onclick: function () { _session = null; QBUI.up('#/cards'); } }));
    main.appendChild(h('button', { class: 'btn secondary block', text: 'Today', onclick: function () { _session = null; QBUI.up('#/home'); } }));
  }

  // ================= PRACTICE RUN =================
  // A one-off run through a handful of questions (Quick 10, a built quiz, a list) in the
  // same card layout as Review. It records right and wrong but does not schedule anything.
  var _practice = null;
  function startPractice(ids, title, replace) {
    if (!ids.length) { toast('Nothing to practise here.'); return; }
    _practice = { ids: ids.slice(), idx: 0, picked: {}, title: title || 'Practice' };
    if (replace || QBUI.parseHash().path === 'practice') QBUI.swap('#/practice'); else QBUI.go('#/practice');
  }
  QBUI.route('practice', function (params, main) {
    var P = _practice;
    if (!P) { QBUI.swap('#/home'); return; }
    QBUI.setTitle(P.title);
    if (P.idx >= P.ids.length) return practiceSummary(main, P);
    var q = St.byId[P.ids[P.idx]];
    if (!q) { P.ids.splice(P.idx, 1); QBUI.navigate(); return; }
    QBUI.setAction('edit', function () { QBUI.go('#/edit?id=' + encodeURIComponent(q.id) + '&from=practice'); });
    var right = 0, done = 0;
    Object.keys(P.picked).forEach(function (k) { done++; if (P.picked[k].ok) right++; });
    var prevBtn = h('button', { class: 'iconbtn ak-undo', 'aria-label': 'Previous question', html: QBUI.icon('undo'),
      onclick: function () { P.idx = Math.max(0, P.idx - 1); QBUI.navigate(); } });
    if (!P.idx) prevBtn.disabled = true;
    var bm = h('button', {
      class: 'iconbtn bm-btn' + (RT.bookmarks.has(q.id) ? ' on' : ''), 'aria-label': 'Bookmark', html: QBUI.icon('star'),
      onclick: function () { QBUI.toggleBookmark(q.id).then(function (on) { bm.classList.toggle('on', on); toast(on ? 'Bookmarked' : 'Bookmark removed'); }); }
    });
    var moreBtn = h('button', { class: 'iconbtn ak-more', 'aria-label': 'Card menu', html: QBUI.icon('more'),
      onclick: function () { QBCards.cardMenu(q, { from: 'practice', onChanged: function () { QBUI.navigate(); } }); } });
    main.appendChild(h('div', { class: 'ak-top' },
      h('div', { class: 'fc-progress' },
        h('span', { class: 'ak-left', text: (P.idx + 1) + ' of ' + P.ids.length + (done ? ' · ' + right + ' right' : '') })),
      h('button', { class: 'link-btn save-exit', text: 'End', onclick: function () { P.idx = P.ids.length; QBUI.navigate(); } }),
      prevBtn, bm, moreBtn));
    main.appendChild(h('div', { class: 'meter thin ak-meter' }, h('div', { style: 'width:' + Math.round(100 * P.idx / P.ids.length) + '%' })));
    var card = h('div', { class: 'fc-card ak-card' });
    var front = h('div', { class: 'ak-front' }), back = h('div', { class: 'fc-back ak-back' });
    card.appendChild(front); card.appendChild(back);
    main.appendChild(card);
    var bar = h('div', { class: 'ak-bar' });
    main.appendChild(bar);

    var answerable = q.kind === 'mcq' && !!q.answer;
    var btns = {}, shown = false;
    front.appendChild(QBCards.tagRow(q));
    front.appendChild(h('div', { class: 'qstem', text: q.q }));
    if (q.kind === 'mcq') {
      QBStore.optionOrder(q).forEach(function (L, k) {
        var b = h('button', { class: 'choice', onclick: function (e) { e.stopPropagation(); if (answerable) pick(L); else reveal(); } },
          h('span', { class: 'letter', text: 'ABCDEFGH'.charAt(k) }), h('span', { text: q.choices[L] }));
        btns[L] = b; front.appendChild(b);
      });
    }
    function keys() { return (q.answers && q.answers.length) ? q.answers : [q.answer]; }
    function pick(L) {
      if (shown) return;
      var ok = keys().indexOf(L) >= 0;
      P.picked[q.id] = { L: L, ok: ok };
      QBUI.logAttempt(q.id, ok, 'quiz');
      reveal();
    }
    function reveal() {
      if (shown) return;
      shown = true;
      var had = P.picked[q.id];
      if (answerable) {
        keys().forEach(function (K) { if (btns[K]) btns[K].classList.add('correct'); });
        if (had && !had.ok && btns[had.L]) btns[had.L].classList.add('wrong');
      }
      card.classList.add('flipped');
      backSide(back, q);
      bar.innerHTML = '';
      if (!answerable && !had) {
        // a problem or open card: say how it went
        var row = h('div', { class: 'grade-row ak-grades two' });
        row.appendChild(h('button', { class: 'g0', text: 'I got it wrong', onclick: function () { P.picked[q.id] = { ok: false }; QBUI.logAttempt(q.id, false, 'quiz'); next(); } }));
        row.appendChild(h('button', { class: 'g2', text: 'I got it right', onclick: function () { P.picked[q.id] = { ok: true }; QBUI.logAttempt(q.id, true, 'quiz'); next(); } }));
        bar.appendChild(row);
      } else {
        bar.appendChild(h('button', { class: 'ak-show', text: P.idx + 1 < P.ids.length ? 'Next' : 'See score', onclick: next }));
      }
    }
    function next() { P.idx++; QBUI.navigate(); }
    if (P.picked[q.id]) reveal();
    else {
      bar.appendChild(h('button', { class: 'ak-show', text: 'Show answer', onclick: function () { reveal(); } }));
      card.onclick = function () { if (!answerable) reveal(); };
    }
  });
  // the answer side of a card, shared by Review and practice
  function backSide(back, q) {
    back.innerHTML = '';
    back.appendChild(h('hr', { class: 'ak-hr' }));
    back.appendChild(h('div', { class: 'solution ak-answer' }, h('strong', { text: answerLine(q, 'No key recorded. Grade yourself.') })));
    var ph = printedHint(q); if (ph) back.appendChild(ph);
    var po = printedOptions(q); if (po) back.appendChild(po);
    var cb = correctionBlock(q); if (cb) back.appendChild(cb);
    if (q.myNotes) back.appendChild(h('div', { class: 'solution' }, h('strong', { text: 'MY NOTES: ' }), q.myNotes));
    var un = RT.usernotes.get(q.id);
    if (un) back.appendChild(h('div', { class: 'solution' }, h('strong', { text: 'My note: ' }), un));
    var tools = h('div', { class: 'ak-tools' });
    var wb = whyButton(q); wb.textContent = 'Look up'; tools.appendChild(wb);
    var fn = flagNote(q); if (fn) tools.appendChild(fn);
    back.appendChild(tools);
    return tools;
  }
  function practiceSummary(main, P) {
    QBUI.setTitle('Score');
    var right = 0, n = 0;
    P.ids.forEach(function (id) { var x = P.picked[id]; if (x) { n++; if (x.ok) right++; } });
    main.appendChild(h('div', { class: 'hero center' },
      h('div', { class: 'big-score', text: right + ' / ' + n }),
      h('div', { class: 'hero-sub', text: n < P.ids.length ? (P.ids.length - n) + ' skipped' : 'answered right' })));
    var wrong = P.ids.filter(function (id) { return P.picked[id] && !P.picked[id].ok; });
    if (wrong.length) main.appendChild(h('button', { class: 'btn block', text: 'Go over the ' + wrong.length + ' I missed', onclick: function () { startPractice(wrong, 'Missed ones', true); } }));
    if (P.again) main.appendChild(h('button', { class: 'btn ' + (wrong.length ? 'secondary ' : '') + 'block', text: 'New draw', onclick: function () { P.again(); } }));
    main.appendChild(h('button', { class: 'btn secondary block', text: 'Done', onclick: function () { _practice = null; QBUI.leave('#/home'); } }));
  }

  // ================= LIBRARY bars =================
  // Display names John gave in the Library (kv libNames: key -> name); only the Library uses them.
  var _libNames = null, _libRepaintPins = null, pinsNow = null, _libOpen = {};
  function loadLibNames() {
    if (_libNames) return Promise.resolve(_libNames);
    return QBDB.get('kv', 'libNames').then(function (v) { return (_libNames = v || {}); }, function () { return (_libNames = {}); });
  }
  function libName(key, fallback) { return (key && _libNames && _libNames[key]) || fallback; }
  // a folded block (year level, reviewers), closed by default; its state is kept while the app runs
  function libFold(key, title, count, cls, fill) {
    var det = h('details', { class: 'pick-subject fold-subject ' + cls }, h('summary', {},
      h('span', { class: 'grow', text: title }), h('span', { class: 'count', text: String(count) })));
    var body = h('div', { class: 'fold-body' });
    fill(body);
    det.appendChild(body);
    if (_libOpen[key]) det.open = true;
    det.addEventListener('toggle', function () { _libOpen[key] = det.open; });
    return det;
  }
  function artHash(n, secId) { return '#/article?path=' + encodeURIComponent(n.path) + (secId ? '&sec=' + encodeURIComponent(secId) : ''); }
  // A Library bar. Tapping it opens or closes what is under it; a bar with nothing under it opens its page.
  // Icons at the right end: Open (full page), Pin, Edit (the names of what is under it).
  // o: { key, title, sub, open: hash, pin: {kind, title, hash, path, key}, children: fn -> node, names: fn -> [{key, name, orig}] }
  function libBar(o) {
    var kids = h('div', { class: 'acc-children' });
    var head = h('div', { class: 'row-item acc-head lib-bar' + (o.children ? '' : ' leaf'), role: 'button', tabindex: '0' });
    var tools = h('span', { class: 'bar-tools' });
    function ico(name, label, fn) {
      var b = h('button', { class: 'bar-ico ico-' + label.toLowerCase(), 'aria-label': label, title: label });
      b.innerHTML = QBUI.icon(name);
      b.addEventListener('click', function (ev) { ev.stopPropagation(); fn(b); });
      return b;
    }
    if (o.open) tools.appendChild(ico('open', 'Open', function () { location.hash = o.open; }));
    if (o.pin) {
      var on = QBUI.isPinned(o.pin.hash);
      var pb = ico(on ? 'pinOn' : 'pin', on ? 'Unpin' : 'Pin', function () {
        var now = QBUI.togglePin(o.pin);
        toast(now ? 'Pinned: shown first in the Library and on Today' : 'Unpinned');
        QBUI.loadPins().then(function (p) { pinsNow = p; if (_libRepaintPins) _libRepaintPins(); });
        pb.innerHTML = QBUI.icon(now ? 'pinOn' : 'pin');
        pb.setAttribute('aria-label', now ? 'Unpin' : 'Pin'); pb.title = now ? 'Unpin' : 'Pin';
        pb.classList.toggle('on', now);
      });
      if (on) pb.classList.add('on');
      tools.appendChild(pb);
    }
    if (o.names && o.children) tools.appendChild(ico('edit', 'Edit', function () { editNames(); }));
    head.appendChild(h('div', { class: 'grow' }, h('span', { class: 'title', text: o.title }), o.sub ? h('span', { class: 'sub', text: o.sub }) : null));
    head.appendChild(tools);
    head.appendChild(h('span', { class: 'chev', text: '›' }));
    function show(open) {
      if (open) _exp.primers.add(o.key); else _exp.primers.delete(o.key);
      if (open && !kids.dataset.built) { kids.innerHTML = ''; kids.appendChild(o.children()); kids.dataset.built = '1'; }
      kids.style.display = open ? '' : 'none';
      head.classList.toggle('open', open);
    }
    function toggle() {
      if (!o.children) { if (o.open) location.hash = o.open; return; }
      show(!_exp.primers.has(o.key));
    }
    head.addEventListener('click', toggle);
    head.addEventListener('keydown', function (ev) { if (ev.key === 'Enter' || ev.key === ' ') { ev.preventDefault(); toggle(); } });
    // rename what is under this bar (names only; the pages themselves are not changed)
    function editNames() {
      var items = o.names();
      if (!items.length) { toast('Nothing to rename here'); return; }
      _exp.primers.add(o.key);
      head.classList.add('open');
      kids.innerHTML = ''; delete kids.dataset.built;
      var form = h('div', { class: 'lib-edit' });
      form.appendChild(h('p', { class: 'muted', text: 'Rename the items under ' + o.title + '. Leave a box empty to keep the original name.' }));
      var inputs = items.map(function (it) {
        var inp = h('input', { type: 'text', placeholder: it.orig, 'aria-label': it.orig });
        inp.value = it.name || '';
        form.appendChild(inp);
        return inp;
      });
      form.appendChild(h('div', { class: 'btn-row' },
        h('button', { class: 'btn', text: 'Save', onclick: function () {
          loadLibNames().then(function (names) {
            items.forEach(function (it, i) {
              var v = inputs[i].value.trim();
              if (!v || v === it.orig) delete names[it.key]; else names[it.key] = v;
            });
            return QBDB.set('kv', 'libNames', names);
          }).then(function () { toast('Names saved'); QBUI.navigate(); });
        } }),
        h('button', { class: 'btn secondary', text: 'Cancel', onclick: function () { kids.innerHTML = ''; show(true); } })));
      kids.appendChild(form);
      kids.style.display = '';
      if (inputs[0]) inputs[0].focus();
    }
    var wrap = h('div', { class: 'acc' }, head, kids);
    if (o.children && _exp.primers.has(o.key)) show(true); else kids.style.display = 'none';
    return wrap;
  }
  // H2 sections of a page, each with its H3 subsections
  function sectionTree(n) {
    var out = [];
    articleHeadings(n).forEach(function (hd) {
      if (hd.lvl === 2) out.push({ hd: hd, subs: [] });
      else if (hd.lvl === 3 && out.length) out[out.length - 1].subs.push(hd);
    });
    return out;
  }
  function secKey(n, hd) { return 's|' + n.path + '#' + hd.id; }
  function sectionBars(n, deep) {
    var rl = h('div', { class: 'row-list' });
    sectionTree(n).forEach(function (s) {
      var hd = s.hd, title = libName(secKey(n, hd), hd.text);
      var subs = deep ? s.subs : [];
      rl.appendChild(libBar({ key: 'sec:' + n.path + '#' + hd.id, title: title,
        open: artHash(n, hd.id), pin: { kind: 'Section', title: title, hash: artHash(n, hd.id), path: n.path, key: secKey(n, hd) },
        children: subs.length ? function () {
          var il = h('div', { class: 'row-list' });
          subs.forEach(function (sh) {
            var st = libName(secKey(n, sh), sh.text);
            il.appendChild(libBar({ key: 'sec:' + n.path + '#' + sh.id, title: st, open: artHash(n, sh.id),
              pin: { kind: 'Section', title: st, hash: artHash(n, sh.id), path: n.path, key: secKey(n, sh) } }));
          });
          return il;
        } : null,
        names: function () { return subs.map(function (sh) { return { key: secKey(n, sh), name: libName(secKey(n, sh), ''), orig: sh.text }; }); } }));
    });
    return rl;
  }
  function sectionNames(n) {
    return sectionTree(n).map(function (s) { return { key: secKey(n, s.hd), name: libName(secKey(n, s.hd), ''), orig: s.hd.text }; });
  }
  function packBar(n) {
    var title = libName('pk|' + n.path, n.title);
    return libBar({ key: 'pk:' + n.path, title: title,
      sub: nSecOf(n) + ' sections' + (placeText(n) ? ' · ' + placeText(n) : ''),
      open: QBUI.noteHref(n), pin: { kind: 'Reading pack', title: title, hash: QBUI.noteHref(n), path: n.path, key: 'pk|' + n.path },
      children: function () { return sectionBars(n, false); },
      names: function () { return sectionNames(n); } });
  }
  function shortTitle(x) { return x.title.replace(/\s+-\s+.*$/, ''); }
  function subjectBar(c) {
    // pinned packs go to the top of their subject
    var packs = c.packs.slice().sort(function (a, b) { return (QBUI.isPinned(QBUI.noteHref(b)) ? 1 : 0) - (QBUI.isPinned(QBUI.noteHref(a)) ? 1 : 0); });
    var art = c.art;
    var sub;
    if (packs.length) sub = packs.length + (packs.length === 1 ? ' reading pack' : ' reading packs') + (art ? ' · overview page' : '');
    else if (art) sub = nSecOf(art) + ' sections · ' + (c.elective ? 'elective article' : 'article');
    else sub = 'notes';
    if (c.extra.length) sub += ' · with ' + c.extra.map(shortTitle).join(', ');
    return libBar({ key: 'subj:' + c.name, title: c.name, sub: sub,
      open: art ? artHash(art) : null,
      pin: art ? { kind: 'Subject page', title: c.name, hash: artHash(art), path: art.path, key: '' } : null,
      children: function () {
        var inner = h('div', {});
        var rl = h('div', { class: 'row-list' });
        if (packs.length) {
          packs.forEach(function (n) { rl.appendChild(packBar(n)); });
          if (art) rl.appendChild(libBar({ key: 'ov:' + art.path, title: libName('a|' + art.path, 'Subject overview page'), sub: nSecOf(art) + ' sections',
            open: artHash(art), pin: { kind: 'Subject page', title: c.name, hash: artHash(art), path: art.path, key: '' },
            children: function () { return sectionBars(art, true); }, names: function () { return sectionNames(art); } }));
        } else if (art) {
          inner.appendChild(sectionBars(art, true));
        } else if (c.folder) {
          renderPrimerTree(inner, c.name, function (path) { location.hash = '#/primer?path=' + encodeURIComponent(path); }, null);
        }
        c.extra.forEach(function (x) {
          var t = libName('a|' + x.path, shortTitle(x));
          rl.appendChild(libBar({ key: 'ex:' + x.path, title: t, sub: nSecOf(x) + ' sections · supplementary article',
            open: artHash(x), pin: { kind: 'Subject page', title: t, hash: artHash(x), path: x.path, key: 'a|' + x.path },
            children: function () { return sectionBars(x, true); }, names: function () { return sectionNames(x); } }));
        });
        if (rl.childNodes.length) inner.appendChild(rl);
        return inner;
      },
      names: function () {
        var items = packs.length ? packs.map(function (n) { return { key: 'pk|' + n.path, name: libName('pk|' + n.path, ''), orig: n.title }; })
          : (art ? sectionNames(art) : []);
        if (packs.length && art) items.push({ key: 'a|' + art.path, name: libName('a|' + art.path, ''), orig: 'Subject overview page' });
        c.extra.forEach(function (x) { items.push({ key: 'a|' + x.path, name: libName('a|' + x.path, ''), orig: shortTitle(x) }); });
        return items;
      } });
  }

  // ================= PRIMERS =================
  // The ladder: subject areas in program order. An area with an article page
  // expands to its sections/subsections; areas without fall back to their note folders.
  QBUI.route('primers', function (params, main) {
    QBUI.setTitle('Library');
    if (!St.primers.length) {
      main.appendChild(h('div', { class: 'empty' },
        h('p', { text: 'No primer notes loaded yet.' }),
        h('button', { class: 'btn', text: 'Import notes (.md)', onclick: function () { location.hash = '#/import'; } })));
      return;
    }
    Promise.all([loadMarks(), loadPlaces(), loadLibNames(), QBUI.loadPins()]).then(function (res) {
      var marks = res[0];
      pinsNow = res[3];
      // the page left half-read most recently
      var last = Object.keys(_places).filter(function (k) { return St.primerByPath[k] && !_places[k].done && _places[k].frac > 0.02; })
        .sort(function (a, b) { return _places[b].ts - _places[a].ts; })[0];
      if (last) {
        var ln = St.primerByPath[last];
        main.appendChild(h('button', { class: 'continue-card', onclick: function () { location.hash = QBUI.noteHref(ln); } },
          h('span', { class: 'cc-kicker', text: 'Continue reading' }),
          h('span', { class: 'cc-title', text: ln.title.replace(/\s+-\s+Reviewer$/, '') }),
          h('span', { class: 'cc-bar' }, h('span', { style: 'width:' + Math.round(_places[last].frac * 100) + '%' })),
          h('span', { class: 'cc-sub', text: Math.round(_places[last].frac * 100) + '% read' })));
      }
      // REVIEWERS: the short exam notes, folded away by default so the subjects show first
      var revs = St.primers.filter(function (n) { return n.kind === 'reviewer'; });
      if (revs.length) {
        var bySubj = {};
        revs.forEach(function (n) { (bySubj[n.subject || 'Other'] = bySubj[n.subject || 'Other'] || []).push(n); });
        var revSort = QBUI.sortControl({ key: 'reviewers', options: [['new', 'Newest'], ['lesson', 'Lesson order'], ['az', 'Name A–Z']],
          onChange: function () { paintRevs(); } });
        var revBox = h('div');
        var paintRevs = function () {
          revBox.innerHTML = '';
          var how = revSort.value();
          Object.keys(bySubj).sort(QBUI.cmpText).forEach(function (subj) {
            var g = h('div', { class: 'group' });
            g.appendChild(h('div', { class: 'group-head', text: subj }));
            bySubj[subj].slice().sort(function (a, b) {
              if (how === 'az') return QBUI.cmpText(a.title, b.title);
              if (how === 'lesson') return QBUI.cmpText(a.lesson || a.title, b.lesson || b.title);
              return (b.mtime || 0) - (a.mtime || 0);
            }).forEach(function (n) { g.appendChild(reviewerRow(n, true)); });
            revBox.appendChild(g);
          });
        };
        paintRevs();
        main.appendChild(libFold('::reviewers', 'Reviewers', revs.length, 'lib-reviewers', function (body) {
          body.appendChild(h('div', { class: 'fold-tools' }, revSort.el));
          body.appendChild(revBox);
        }));
      }

      // SUBJECTS: pinned pages first, saved sections, then the subjects grouped by year level
      var subjSort = QBUI.sortControl({ key: 'librarySubjects', options: [['order', 'Program order'], ['az', 'Name A–Z'], ['recent', 'Last read']],
        onChange: function () { paintSubjects(); } });
      main.appendChild(h('div', { class: 'section-label big list-head' }, h('span', { text: 'Subjects' }), subjSort.el));
      var pinBox = h('div');
      main.appendChild(pinBox);
      _libRepaintPins = function () {
        pinBox.innerHTML = '';
        var pins = (pinsNow || []).filter(function (e) { return !e.path || St.primerByPath[e.path]; });
        if (!pins.length) return;
        var pl = h('div', { class: 'row-list lib-pins' });
        pl.appendChild(h('div', { class: 'group-head', text: 'Pinned' }));
        pins.forEach(function (e) {
          pl.appendChild(libBar({ key: 'pin:' + e.hash, title: libName(e.key, e.title), sub: e.kind,
            open: e.hash, pin: e }));
        });
        pinBox.appendChild(pl);
      };
      _libRepaintPins();

      var mkeys = Object.keys(marks);
      if (mkeys.length) {
        var savedHeader = h('div', { class: 'grow' },
          h('span', { class: 'title', text: '★ Saved sections' }),
          h('span', { class: 'sub', text: mkeys.length + ' saved' }));
        main.appendChild(h('div', { class: 'row-list' },
          accordion(_exp.primers, '::saved', [savedHeader], function () {
            var inner = h('div', { class: 'row-list' });
            mkeys.sort(function (a, b) { return marks[a].ts - marks[b].ts; }).forEach(function (k) {
              var mk = marks[k];
              inner.appendChild(h('button', {
                class: 'row-item',
                onclick: function () { location.hash = '#/article?path=' + encodeURIComponent(mk.path) + '&sec=' + encodeURIComponent(mk.id); }
              }, h('div', { class: 'grow' },
                h('span', { class: 'title', text: mk.title }),
                h('span', { class: 'sub', text: mk.area })),
                h('span', { class: 'chev', text: '›' })));
            });
            return inner;
          })));
      }

      var used = { '_articles': 1, '_packs': 1 };
      var shownSubjects = {};
      var ladder = libraryLadder();
      // which subjects have something to read, and when one was last read
      ladder.forEach(function (y) {
        y.subjects = y.subjects.filter(function (c) {
          c.packs = packsFor(c.name);
          c.art = articleFor(c.name);
          c.extra = c.nested.map(articleFor).filter(Boolean);
          c.folder = !c.packs.length && !c.art && St.primers.some(function (n) { return n.path.indexOf(c.name + '/') === 0; });
          var paths = c.packs.concat(c.art ? [c.art] : [], c.extra).map(function (n) { return n.path; });
          c.lastRead = Math.max.apply(null, [0].concat(paths.map(function (p) { return (_places[p] && _places[p].ts) || 0; })));
          if (c.packs.length || c.art || c.folder) { used[c.name] = 1; if (c.packs.length) shownSubjects[c.name] = 1; return true; }
          return false;   // a subject with nothing to read yet is left out rather than listed empty
        });
      });
      var subjBox = h('div');
      main.appendChild(subjBox);
      function paintSubjects() {
        subjBox.innerHTML = '';
        var how = subjSort.value();
        ladder.forEach(function (y) {
          if (!y.subjects.length) return;
          var list = y.subjects.slice().sort(function (a, b) {
            if (how === 'az') return QBUI.cmpText(a.name, b.name);
            if (how === 'recent') return (b.lastRead - a.lastRead) || (a.order - b.order);
            return a.order - b.order;
          });
          subjBox.appendChild(libFold('y:' + y.year, y.year, list.length, 'year-group', function (body) {
            var rl = h('div', { class: 'row-list' });
            list.forEach(function (c) { rl.appendChild(subjectBar(c)); });
            body.appendChild(rl);
          }));
        });
      }
      paintSubjects();

      // packs whose subject is not one of the ladder's subject areas
      var orphan = St.primers.filter(function (n) { return n.kind === 'pack' && !shownSubjects[n.subject]; });
      used['_reviewer'] = 1;
      if (orphan.length) {
        main.appendChild(h('p', { class: 'muted', text: 'Other reading packs' }));
        var ol = h('div', { class: 'row-list' });
        orphan.sort(cmpPacks)
          .forEach(function (n) { ol.appendChild(packBar(n)); });
        main.appendChild(ol);
      }

      var extras = topFolders().filter(function (f) { return !used[f]; }).sort();
      if (extras.length) {
        main.appendChild(h('p', { class: 'muted', text: 'Other notes' }));
        var xl = h('div', { class: 'row-list' });
        extras.forEach(function (f) {
          var cnt = St.primers.filter(function (n) { return n.path.indexOf(f + '/') === 0; }).length;
          var xh = h('div', { class: 'grow' }, h('span', { class: 'title', text: '📁 ' + f }),
            h('span', { class: 'sub', text: cnt + ' notes' }));
          xl.appendChild(accordion(_exp.primers, f, [xh], function () {
            var inner = h('div', {});
            renderPrimerTree(inner, f, function (path) { location.hash = '#/primer?path=' + encodeURIComponent(path); }, null);
            return inner.firstChild || inner;
          }));
        });
        main.appendChild(xl);
      }
    });
  });

  QBUI.route('primer', function (params, main) {
    var n = St.primerByPath[params.get('path')];
    if (!n) return badLink(main);
    _currentPrimerPath = n.path;
    QBUI.setTitle(n.title);
    main.appendChild(h('p', { class: 'crumbs' }, crumbLink('Primers', '#/primers'), ' / ' + n.title));
    main.appendChild(QBUI.renderMarkdown(n.body));
    var drawer = document.getElementById('drawer');
    if (drawer && drawer.classList.contains('open')) {
      renderPrimerTree(drawer, '', function (path, title) {
        location.hash = '#/primer?path=' + encodeURIComponent(path);
        closePrimerDrawer();
      }, _currentPrimerPath);
    }
  });

  // ================= ARTICLE (immersive subject-area page) =================
  QBUI.route('article', function (params, main) {
    var n = St.primerByPath[params.get('path')];
    if (!n) return badLink(main);
    QBUI.setTitle(n.title.replace(/\s+-\s+Reviewer$/, ''));
    _article = { note: n, heads: articleHeadings(n) };
    _curSec = null;
    QBUI.recent({ kind: n.kind === 'reviewer' ? 'Reviewer' : (n.kind === 'pack' ? 'Reading pack' : 'Subject page'),
      title: n.title.replace(/\s+-\s+Reviewer$/, ''), hash: '#/article?path=' + encodeURIComponent(n.path), path: n.path });
    var md = QBUI.renderMarkdown(n.body);
    md.classList.add('reader');
    // the page's own H1 becomes the large title of the header below
    var h1 = md.querySelector('h1');
    if (h1 && h1 === md.firstElementChild) h1.remove();
    var words = (n.body || '').replace(/\$[^$]*\$/g, ' x ').split(/\s+/).length;
    var nSec = _article.heads.filter(function (x) { return x.lvl === 2; }).length;
    var kicker = n.kind === 'reviewer'
      ? [n.subject, (n.lesson || '').match(/^Lesson\s+[\d.]+/) ? (n.lesson.match(/^Lesson\s+[\d.]+/)[0]) : ''].filter(Boolean).join(' \u00b7 ')
      : (n.subject || (n.kind === 'pack' ? 'Reading pack' : 'Subject page'));
    var head = h('header', { class: 'rd-head' },
      kicker ? h('div', { class: 'rd-kicker', text: kicker }) : null,
      h('h1', { class: 'rd-title', text: ((h1 && h1.textContent.trim()) || n.title).replace(/\s+-\s+Reviewer$/, '') }),
      h('div', { class: 'rd-meta', text: (nSec ? nSec + ' section' + (nSec === 1 ? '' : 's') + ' \u00b7 ' : '') + 'about ' + Math.max(1, Math.round(words / 200)) + ' min' }));
    var hs = Array.prototype.filter.call(md.querySelectorAll('h2, h3, h4'), function (el) { return !el.closest('blockquote, details'); });
    // ids follow the parsed heading list (the Contents drawer and the Primers
    // section links use it), falling back to the rendered text if the two disagree
    var hids = hs.length === _article.heads.length
      ? _article.heads.map(function (x) { return x.id; })
      : QBUI.uniqueSlugs(hs.map(function (el) { return el.textContent; }));
    for (var i = 0; i < hs.length; i++) hs[i].id = 'sec-' + hids[i];
    if (n.drill) head.appendChild(h('button', {
      class: 'drill-banner rd-drill', onclick: function () { location.hash = '#/drill?id=' + encodeURIComponent(n.drill); }
    }, h('span', { class: 'db-ic', html: QBUI.icon('bolt') }),
      h('span', { class: 'grow' }, h('span', { class: 'title', text: 'Practise with the drill' }),
        h('span', { class: 'sub', text: 'Problems with a calculator keypad' })),
      h('span', { class: 'chev' })));
    main.appendChild(head);
    main.appendChild(md);
    main.appendChild(h('div', { class: 'rd-end' }, h('span', { text: 'End of ' + ((h1 && h1.textContent.trim()) || n.title) })));
    loadMarks().then(markBtnSync);
    var sec = params.get('sec');
    loadPlaces().then(function (pl) {
      setTimeout(function () {
        if (sec) {
          var el = document.getElementById('sec-' + sec);
          if (el && el.scrollIntoView) el.scrollIntoView();
          _curSec = sec; markBtnSync();
        } else if (pl[n.path] && pl[n.path].y > 200 && !pl[n.path].done) {
          window.scrollTo(0, pl[n.path].y);   // pick up where it was left
        }
        onArticleScroll();
      }, 40);
    });
    setTimeout(fitInlineMath, 0);
  });

  // ================= SEARCH =================
  QBUI.route('search', function (params, main) {
    QBUI.setTitle('Search');
    var input = h('input', { type: 'search', placeholder: 'Search questions & primers…', autofocus: 'autofocus' });
    input.value = _searchQuery || '';
    var histBox = h('div', { class: 'search-hist' });
    var results = h('div');
    main.appendChild(input); main.appendChild(histBox); main.appendChild(results);

    function ensureHist() {
      if (_searchHistory) return Promise.resolve(_searchHistory);
      return QBDB.get('kv', 'searchHistory').then(function (v) { _searchHistory = v || []; return _searchHistory; });
    }
    function renderHist() {
      histBox.innerHTML = '';
      if (!_searchHistory || !_searchHistory.length) return;
      histBox.appendChild(h('span', { class: 'muted hist-label', text: 'Recent:' }));
      _searchHistory.slice(0, 12).forEach(function (term) {
        histBox.appendChild(h('button', { class: 'chip hist-chip', text: term, onclick: function () { input.value = term; run(true); input.focus(); } }));
      });
      histBox.appendChild(h('button', { class: 'chip hist-clear', text: 'clear', onclick: function () { _searchHistory = []; QBDB.set('kv', 'searchHistory', []); renderHist(); } }));
    }
    function pushHist(term) {
      if (!term || term.length < 2) return;
      _searchHistory = (_searchHistory || []).filter(function (x) { return x.toLowerCase() !== term.toLowerCase(); });
      _searchHistory.unshift(term);
      if (_searchHistory.length > 30) _searchHistory = _searchHistory.slice(0, 30);
      QBDB.set('kv', 'searchHistory', _searchHistory);
      renderHist();
    }
    var timer = null;
    input.addEventListener('input', function () { clearTimeout(timer); timer = setTimeout(function () { run(false); }, 220); });
    input.addEventListener('keydown', function (e) { if (e.key === 'Enter') { clearTimeout(timer); run(true); } });
    input.addEventListener('blur', function () { pushHist(input.value.trim()); });
    function run(record) {
      var qtext = input.value.trim();
      _searchQuery = qtext;
      results.innerHTML = '';
      if (qtext.length < 2) return;
      if (record) pushHist(qtext);
      var qs = QBStore.searchQuestions(qtext, 30);
      var ps = QBStore.searchPrimers(qtext, 10);
      if (ps.length) {
        results.appendChild(h('p', { class: 'muted', text: 'Primers' }));
        var pl = h('div', { class: 'row-list' });
        ps.forEach(function (n) {
          pl.appendChild(h('button', { class: 'row-item', onclick: function () { location.hash = QBUI.noteHref(n); } },
            h('div', { class: 'grow' }, h('span', { class: 'title', text: n.title })), h('span', { class: 'chev', text: '›' })));
        });
        results.appendChild(pl);
      }
      if (qs.length) {
        var sorter = QBUI.sortControl({ key: 'search', options: [['bank', 'Best match']].concat(Q_SORTS.slice(1)), onChange: function () { run(false); } });
        results.appendChild(h('div', { class: 'list-head' }, h('span', { class: 'muted', text: 'Questions (' + qs.length + (qs.length === 30 ? '+' : '') + ')' }), sorter.el));
        qs = sortQuestions(qs, sorter.value());
        var ids = qs.map(function (x) { return x.id; });
        var ql = h('div', { class: 'row-list' });
        qs.forEach(function (q) { ql.appendChild(questionRow(q, ids)); });
        results.appendChild(ql);
      }
      if (!qs.length && !ps.length) results.appendChild(h('div', { class: 'empty', text: 'No matches.' }));
    }
    ensureHist().then(function () {
      renderHist();
      if ((_searchQuery || '').length >= 2) run(false); // restore last results on re-entry
    });
    input.focus();
  });

  // ================= IMPORT =================
  QBUI.route('import', function (params, main) {
    QBUI.setTitle('Import data');

    // ---- question banks ----
    var c1 = h('div', { class: 'card' }, h('h3', { text: 'Question banks (.xlsx)' }),
      h('p', { class: 'muted', text: 'Pick one or more updated workbooks (MATH / MD / PIPE Question Bank.xlsx). Column layout must match the project standard. Your study progress is kept — card history is tied to stable question IDs.' }));
    var f1 = h('input', { type: 'file', accept: '.xlsx', multiple: 'multiple' });
    c1.appendChild(f1);
    var st1 = h('p', { class: 'muted' }); c1.appendChild(st1);
    f1.addEventListener('change', function () {
      var files = Array.prototype.slice.call(f1.files);
      if (!files.length) return;
      st1.textContent = 'Parsing…';
      Promise.all(files.map(function (f) {
        return f.arrayBuffer().then(function (buf) { return { res: QBParser.parseWorkbook(buf, f.name), name: f.name }; });
      })).then(function (parsed) {
        // merge: keep current questions for groups NOT re-imported
        var newGroups = {};
        var merged = [];
        var sheets = [];
        parsed.forEach(function (p) { newGroups[p.res.group] = true; });
        St.questions.forEach(function (q) { if (!newGroups[q.group]) merged.push(q); });
        St.sheets.forEach(function (s) { if (!newGroups[s.group]) sheets.push(s); });
        parsed.forEach(function (p) { merged = merged.concat(p.res.questions); sheets = sheets.concat(p.res.sheets); });
        var summary = parsed.map(function (p) { return p.res.group + ': ' + p.res.questions.length; }).join(', ');
        st1.textContent = 'Parsed ' + summary + '. Total after merge: ' + merged.length + '. Applying…';
        return QBDB.set('kv', 'importedBank', {
          questions: merged, sheets: sheets,
          importedAt: Date.now(), files: parsed.map(function (p) { return p.name; })
        });
      }).then(function () { return QBStore.init(); })
        .then(function () { toast('Bank updated ✓'); QBUI.navigate(); })
        .catch(function (e) { st1.textContent = 'Import failed: ' + e.message; });
    });
    if (St.importedBankInfo) {
      c1.appendChild(h('button', {
        class: 'btn secondary block', text: 'Revert to bundled bank',
        onclick: function () { QBDB.del('kv', 'importedBank').then(function () { return QBStore.init(); }).then(function () { toast('Reverted'); QBUI.navigate(); }); }
      }));
    }
    main.appendChild(c1);

    // ---- primers ----
    var c2 = h('div', { class: 'card' }, h('h3', { text: 'Primer notes (.md)' }),
      h('p', { class: 'muted', text: 'Pick your Obsidian vault notes (select all .md files, or a folder if your phone allows it). Wiki-links between them will work in-app.' }));
    var f2 = h('input', { type: 'file', accept: '.md,.markdown,text/markdown', multiple: 'multiple' });
    c2.appendChild(f2);
    var st2 = h('p', { class: 'muted' }); c2.appendChild(st2);
    f2.addEventListener('change', function () {
      var files = Array.prototype.slice.call(f2.files);
      if (!files.length) return;
      st2.textContent = 'Reading ' + files.length + ' notes…';
      Promise.all(files.map(function (f) {
        return f.text().then(function (body) {
          var rel = f.webkitRelativePath || f.name;
          return { path: rel, title: f.name.replace(/\.(md|markdown)$/i, ''), body: body };
        });
      })).then(function (notes) {
        return QBDB.set('kv', 'importedPrimers', { notes: notes, importedAt: Date.now() });
      }).then(function () { return QBStore.init(); })
        .then(function () { toast('Primers updated ✓'); QBUI.navigate(); })
        .catch(function (e) { st2.textContent = 'Import failed: ' + e.message; });
    });
    if (St.importedPrimersInfo) {
      c2.appendChild(h('button', {
        class: 'btn secondary block', text: 'Revert to bundled primers',
        onclick: function () { QBDB.del('kv', 'importedPrimers').then(function () { return QBStore.init(); }).then(function () { toast('Reverted'); QBUI.navigate(); }); }
      }));
    }
    main.appendChild(c2);

    main.appendChild(h('p', { class: 'muted', text: 'Bundled data: ' + (St.meta.questionCount || '?') + ' questions, built ' + (St.meta.built ? new Date(St.meta.built).toLocaleDateString() : '?') + '.' }));
  });

  // ================= SETTINGS =================

  // ================= CARD EDITOR =================
  // Every field of a card, editable in the app. The bundled bank stays read-only: an edit
  // is stored as an override keyed on the card id, laid over the card at load, and exported
  // back to the workbook. That keeps the workbook the source of truth while letting a wrong
  // taxonomy tag or a mangled option be fixed the moment it is spotted.

  // the card editor lives in cards.js

  QBUI.route('settings', function (params, main) {
    QBUI.setTitle('Settings');

    main.appendChild(sectionLabel('Updates and uploads'));
    main.appendChild(QBUpdate.settingsSection());
    if (window.QBSync) main.appendChild(QBSync.settingsSection(true));
    main.appendChild(h('p', { class: 'footnote', text: 'Checking for updates also uploads your edits, marks and notes, so the PC can apply them. One token does both.' }));

    main.appendChild(sectionLabel('Appearance'));
    var themes = [['auto', 'Automatic'], ['light', 'Light'], ['dark', 'Dark']];
    var seg = h('div', { class: 'segmented' });
    themes.forEach(function (t) {
      seg.appendChild(h('button', {
        class: (St.settings.theme || 'auto') === t[0] ? 'on' : '', text: t[1],
        onclick: function () {
          St.settings.theme = t[0];
          QBUI.applyTheme(t[0]);
          QBStore.saveSettings();
          Array.prototype.forEach.call(seg.children, function (b) { b.classList.toggle('on', b.textContent === t[1]); });
        }
      }));
    });
    main.appendChild(h('div', { class: 'group' }, h('div', { class: 'group-row' }, seg)));

    main.appendChild(sectionLabel('Cards'));
    var cg = h('div', { class: 'group' });
    // Several source documents printed the correct option first - one sheet keys A on 193
    // of 320 consecutive cards - so the letter alone can carry you. Shuffling at deal time
    // removes that without touching the data.
    var shufBox = h('input', { type: 'checkbox', class: 'switch' });
    shufBox.checked = St.settings.shuffleOptions !== false;
    shufBox.addEventListener('change', function () {
      St.settings.shuffleOptions = shufBox.checked;
      QBStore.saveSettings();
      toast(shufBox.checked ? 'Options will be shuffled' : 'Options shown in source order');
    });
    cg.appendChild(h('label', { class: 'checkrow group-row' }, h('span', { class: 'grow title', text: 'Shuffle answer options' }), shufBox));
    cg.appendChild(h('button', { class: 'group-row action', text: 'Reshuffle every card', onclick: function () { QBStore.reshuffle(); toast('Reshuffled'); } }));
    var npd = h('input', { type: 'text', inputmode: 'numeric', value: String(St.settings.newPerDay || 20) });
    npd.addEventListener('blur', function () { St.settings.newPerDay = +npd.value || 20; QBStore.saveSettings(); });
    cg.appendChild(h('label', { class: 'group-row input-row' }, h('span', { class: 'grow title', text: 'New cards per session' }), npd));
    main.appendChild(cg);
    main.appendChild(h('p', { class: 'footnote', text: 'A card keeps the same shuffle every time you meet it. Reshuffle deals every card a fresh order.' }));

    // ---- files and backups: rarely needed, so folded away ----
    main.appendChild(sectionLabel('Files and backups'));
    var xg = h('div', { class: 'group' });
    var fold = h('details', { class: 'group-details flush' }, h('summary', { text: 'Import, export and reset' }), xg);
    main.appendChild(h('div', { class: 'group' }, fold));
    function saveText(name, json, done) {
      if (window.QBAndroid && window.QBAndroid.saveFile) { window.QBAndroid.saveFile(name, json); toast(done || 'Saved to Downloads'); }
      else {
        var a = document.createElement('a');
        a.href = URL.createObjectURL(new Blob([json], { type: 'application/json' }));
        a.download = name; a.click();
      }
    }
    xg.appendChild(h('button', { class: 'group-row nav', onclick: function () { QBUI.go('#/import'); } },
      h('span', { class: 'grow title', text: 'Import a workbook or notes' }), h('span', { class: 'chev' })));
    if (St.edits.size) xg.appendChild(h('button', {
      class: 'group-row action', text: 'Export card edits (' + St.edits.size + ')',
      onclick: function () { saveText('qbank-card-edits-' + new Date().toISOString().slice(0, 10) + '.json', JSON.stringify(QBStore.editsExport(), null, 1)); }
    }));

    xg.appendChild(h('button', {
      class: 'group-row action', text: 'Export progress (JSON)',
      onclick: function () {
        Promise.all([QBDB.getAll('srs'), QBDB.getAll('bookmarks'), QBDB.getAll('usernotes'), QBDB.getAll('log')]).then(function (r) {
          var obj = { srs: {}, bookmarks: {}, usernotes: {}, log: [] , exportedAt: new Date().toISOString() };
          r[0].forEach(function (v, k) { obj.srs[k] = v; });
          r[1].forEach(function (v, k) { obj.bookmarks[k] = v; });
          r[2].forEach(function (v, k) { obj.usernotes[k] = v; });
          r[3].forEach(function (v) { obj.log.push(v); });
          var json = JSON.stringify(obj);
          if (window.QBAndroid && window.QBAndroid.saveFile) {
            window.QBAndroid.saveFile('qbank-progress-' + new Date().toISOString().slice(0, 10) + '.json', json);
            toast('Saved to Downloads');
          } else {
            var a = document.createElement('a');
            a.href = URL.createObjectURL(new Blob([json], { type: 'application/json' }));
            a.download = 'qbank-progress.json';
            a.click();
          }
        });
      }
    }));

    xg.appendChild(h('button', {
      class: 'group-row action', text: 'Export my notes for the spreadsheet',
      onclick: function () {
        QBDB.getAll('usernotes').then(function (m) {
          var edits = {};
          m.forEach(function (v, k) { if (v && String(v).trim()) edits[k] = { 'MY NOTES': String(v) }; });
          var n = Object.keys(edits).length;
          if (!n) { toast('No notes to export yet.'); return; }
          var payload = { type: 'qbank-edits', schema: 1, exportedAt: new Date().toISOString(), edits: edits };
          var json = JSON.stringify(payload, null, 2);
          var fname = 'qbank-edits-' + new Date().toISOString().slice(0, 10) + '.json';
          if (window.QBAndroid && window.QBAndroid.saveFile) {
            window.QBAndroid.saveFile(fname, json);
            toast(n + ' note(s) saved to Downloads');
          } else {
            var a = document.createElement('a');
            a.href = URL.createObjectURL(new Blob([json], { type: 'application/json' }));
            a.download = fname;
            a.click();
          }
        });
      }
    }));

    xg.appendChild(h('button', {
      class: 'group-row action danger', text: 'Reset all study progress',
      onclick: function () {
        if (!confirm('Delete all card history, attempts, bookmarks and notes?')) return;
        Promise.all([QBDB.clear('srs'), QBDB.clear('log'), QBDB.clear('bookmarks'), QBDB.clear('usernotes')])
          .then(QBUI.loadRuntime).then(function () { toast('Progress cleared'); });
      }
    }));

    main.appendChild(h('p', { class: 'footnote center', text: 'QBank · ' + (St.meta.questionCount || 0) + ' questions · ' + (St.meta.primerCount || 0) + ' notes · data built ' + (St.meta.built ? new Date(St.meta.built).toLocaleDateString() : 'n/a') }));
  });

  return { openDrawer: openPrimerDrawer, closeDrawer: closePrimerDrawer,
    openArticleContents: openArticleContents, toggleSectionMark: toggleSectionMark,
    onArticleScroll: onArticleScroll, openTextSettings: openTextSettings };
})();
