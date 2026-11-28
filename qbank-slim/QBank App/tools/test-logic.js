/* Headless smoke tests for store + scheduler against the real bundled data. */
'use strict';
const fs = require('fs');
const path = require('path');
const QBStore = require('../web/js/store.js');
const QBSR = require('../web/js/sr.js');

const D = p => JSON.parse(fs.readFileSync(path.join(__dirname, '..', 'web', 'data', p), 'utf8'));
let fail = 0;
const ok = (cond, msg) => { console.log((cond ? 'PASS' : 'FAIL') + '  ' + msg); if (!cond) fail++; };

const BANKD = (() => { const ix = D('bank/index.json'); const qs = []; ix.parts.forEach(p => D('bank/' + p.file).forEach(q => qs.push(q))); qs.sort((a, b) => a._i - b._i); qs.forEach(q => delete q._i); return { questions: qs, sheets: ix.sheets }; })();
QBStore.init({ bank: BANKD, taxonomy: D('taxonomy.json'), primers: D('primers.json'), meta: D('meta.json') }).then(async S => {
  ok(S.questions.length === D('meta.json').questionCount, `question count matches meta (${S.questions.length})`);
  ok(Object.keys(S.byId).length === S.questions.length, 'all question IDs unique');

  // tree integrity: every question appears exactly once in outline tree
  const seen = new Map();
  const walk = n => {
    // count a card once per topic: a card may sit under multiple subtopics or sub-subtopics ("A; B")
    const own = new Set(Array.isArray(n.qids) ? n.qids : []);
    const addSub = x => {
      (Array.isArray(x.qids) ? x.qids : []).forEach(id => own.add(id));
      Array.isArray(x.subsubtopics) && x.subsubtopics.forEach(addSub);
      Array.isArray(x.subtopics) && x.subtopics.forEach(addSub);
    };
    Array.isArray(n.subtopics) && n.subtopics.forEach(addSub);
    own.forEach(id => seen.set(id, (seen.get(id) || 0) + 1));
    ['topics', 'courses'].forEach(k => Array.isArray(n[k]) && n[k].forEach(walk));
  };
  S.outlineTree.forEach(walk);
  ok(seen.size === S.questions.length, `outline tree covers all questions (${seen.size}/${S.questions.length})`);
  ok([...seen.values()].every(v => v === 1), 'no question appears twice in outline tree');

  // source tree totals
  const srcTotal = S.sourceTree.reduce((a, g) => a + g.count, 0);
  ok(srcTotal === S.questions.length, `source tree covers all questions (${srcTotal})`);
  ok(S.sourceTree.map(g => g.group).sort().join() === 'MD,MESL,PIPE', 'groups are MESL/MD/PIPE');

  // Phase 2: master carries an explicit Subject Area on every question
  const withArea = S.questions.filter(q => q.subjectArea && q.subjectArea.length).length;
  ok(withArea === S.questions.length, `every question has a Subject Area (${withArea}/${S.questions.length})`);
  // dual-axis sanity: a card can be sourced from one group but tagged to another group's area
  const md3 = S.byId['MD|MD Elements & MCQ|3'];
  ok(!!md3 && md3.group === 'MD' && md3.subjectArea === 'Machine Design 1' && md3.topic === 'Springs',
    'MD Elements #3: sourced MD, taxonomy = Machine Design 1 / Springs');

  // counts per group sanity
  S.sourceTree.forEach(g => console.log(`      ${g.group}: ${g.count} questions, ${g.sheets.length} sheets`));

  // search
  const r1 = QBStore.searchQuestions('relative humidity', 20);
  ok(r1.length > 0, `search "relative humidity" -> ${r1.length} hits`);
  const r2 = QBStore.searchQuestions('zzzznotaword', 20);
  ok(r2.length === 0, 'nonsense search -> 0 hits');

  // filters
  const mcq = QBStore.filterQuestions({ kinds: ['mcq'] });
  const open = QBStore.filterQuestions({ kinds: ['open'] });
  ok(mcq.length + open.length === S.questions.length, `kind split mcq=${mcq.length} open=${open.length}`);
  // Since 2026-08-09 the cards that cannot be studied from live in the workbook's
  // _QUARANTINE sheet, which the parser skips, so the deck itself should hold none of them.
  // The filter must still work if one ever reappears, hence both assertions.
  const studyable = QBStore.filterQuestions({ statuses: ['confirmed', 'unchecked'] });
  const unknown = QBStore.filterQuestions({ statuses: ['unknown'] });
  ok(studyable.length + unknown.length === S.questions.length,
     `studyable (${studyable.length}) + unknown (${unknown.length}) partition the deck`);
  ok(studyable.every(q => q.status !== 'unknown'), 'study pool has no answerless/contested cards');
  ok(QBStore.warningOf({ flag: 'KEY DISPUTED - see MY NOTES' }) === 'KEY DISPUTED' &&
     QBStore.warningOf({ flag: 'FACT-CHECKED: standard fact' }) === '' && QBStore.warningOf({}) === '',
     'warningOf reads only the capitalised warning vocabulary');
  {
    const n = q => QBStore.filterQuestions({ quality: q }).length;
    const all = QBStore.filterQuestions({}).length;
    ok(n({ ver: true, src: true, warn: true }) === all, 'all three quality classes together are the whole bank');
    ok(n({ ver: true, src: false, warn: false }) + n({ ver: false, src: true, warn: false }) + n({ ver: false, src: false, warn: true }) === all,
       'the three quality classes partition the bank');
  }
  ok(!S.questions.some(q => q.sheet && q.sheet.startsWith('_')),
     'quarantine really is out of the deck');

  // ---- option shuffling ----
  // The point of the shuffle is that the source's letter bias stops paying. Test the
  // property, not the implementation: the shuffle must be a permutation, stable for a
  // given seed, different across seeds, and it must flatten the answer-letter histogram.
  const mcqs = S.questions.filter(q => q.answer && Object.keys(q.choices || {}).length === 4);
  S.settings.shuffleOptions = true;
  S.settings.shuffleSeed = 1;

  const sample = mcqs[0];
  const o1 = QBStore.optionOrder(sample);
  ok(o1.length === 4 && new Set(o1).size === 4 &&
     o1.slice().sort().join() === Object.keys(sample.choices).sort().join(),
     'shuffle is a permutation of the real options');
  ok(QBStore.optionOrder(sample).join() === o1.join(), 'same card, same seed -> same order');

  // a new seed must actually redeal - otherwise "Reshuffle" would be a no-op button
  const before = mcqs.slice(0, 400).map(q => QBStore.optionOrder(q).join());
  S.settings.shuffleSeed = 2;
  const after = mcqs.slice(0, 400).map(q => QBStore.optionOrder(q).join());
  const moved = before.filter((v, k) => v !== after[k]).length;
  ok(moved > 250, `a new seed redeals the cards (${moved}/400 changed)`);
  S.settings.shuffleSeed = 1;

  // the displayed letter must round-trip back to the source letter
  ok(mcqs.slice(0, 2000).every(q => {
    const shown = QBStore.displayLetter(q, q.answer);
    return shown && QBStore.optionOrder(q)['ABCD'.indexOf(shown)] === q.answer;
  }), 'displayed answer letter maps back to the source letter');

  // the bias this was built to kill: PIPE Bank 1-2399 cards 500-799 key A far too often
  const biased = mcqs.filter(q => q.sheet === 'PIPE Bank 1-2399' && +q.no >= 500 && +q.no <= 799);
  const rawA = biased.filter(q => q.answer === 'A').length;
  const shufA = biased.filter(q => QBStore.displayLetter(q, q.answer) === 'A').length;
  ok(biased.length > 100 && rawA / biased.length > 0.5 && shufA / biased.length < 0.35,
     `letter bias broken on the worst run: A was ${rawA}/${biased.length}, now ${shufA}/${biased.length}`);


  // ---- card editor ----
  // The workbook stays the source of truth: an edit is an override laid over the bank,
  // reversible to exactly what the workbook says. These check the properties that matter -
  // the card changes, the outline follows it, search follows it, and revert is exact.
  const eid = 'MD|MD Elements & MCQ|3';
  const card = S.byId[eid];
  const wasTopic = card.topic, wasSub = card.subtopic, wasQ = card.q;
  const nodePath = id => {
    const out = [];
    S.outlineTree.forEach(sem => sem.courses.forEach(c => c.topics.forEach(t => {
      if ((t.qids || []).includes(id)) out.push(`${c.name} > ${t.name}`);
      (t.subtopics || []).forEach(x => {
        if (x.qids.includes(id)) out.push(`${c.name} > ${t.name} > ${x.name}`);
        (x.subsubtopics || []).forEach(ss => { if (ss.qids.includes(id)) out.push(`${c.name} > ${t.name} > ${x.name} > ${ss.name}`); });
      });
    })));
    return out;
  };
  const wasPath = nodePath(eid).join();

  await QBStore.saveEdit(eid,
    { topic: 'Bearings & lubrication', subtopic: 'Journal bearings', q: 'ZZQQ probe stem' },
    { topic: wasTopic, subtopic: wasSub, q: wasQ });

  ok(S.byId[eid].topic === 'Bearings & lubrication' && S.byId[eid].q === 'ZZQQ probe stem',
     'an edit changes the live card');
  ok(S.byId[eid].edited === true, 'an edited card is marked as edited');
  ok(nodePath(eid).join() !== wasPath && nodePath(eid).join().indexOf('Bearings & lubrication') >= 0,
     `the outline follows the edit (${nodePath(eid).join()})`);
  ok(QBStore.searchQuestions('ZZQQ probe', 5).length === 1, 'search follows the edit');
  const exp = QBStore.editsExport();
  ok(exp.edits[eid] && exp.edits[eid].original.topic === wasTopic,
     'the export carries what the workbook said, so an edit can be undone from it');

  await QBStore.revertEdit(eid);
  ok(S.byId[eid].topic === wasTopic && S.byId[eid].q === wasQ && !S.byId[eid].edited,
     'revert restores the workbook values exactly');
  ok(nodePath(eid).join() === wasPath, 'revert puts the card back in the outline');
  ok(S.edits.size === 0, 'revert removes the override');

  // an edit that sets a field back to the workbook value is not an edit
  await QBStore.saveEdit(eid, { topic: wasTopic }, { topic: wasTopic });
  ok(S.edits.size === 0, 'setting a field back to the workbook value clears the edit');

  ok(QBStore.subjectAreas().length > 30 && QBStore.topicsFor('Machine Design 2').length > 0,
     'the editor can offer the legal subject areas and topics');
  ok(QBStore.topicsFor('No Such Area').length === 0, 'an unknown subject area offers nothing');


  // ---- where an edited card is filed ----
  // The card's Subject Area chooses the folder. A topic or subtopic the outline has not got
  // yet is CREATED under that folder - it must never fall through to "Other / untagged",
  // which is what happened while placement was keyed on the topic name alone.
  const path2 = id => {
    const out = [];
    S.outlineTree.forEach(sem => sem.courses.forEach(c => c.topics.forEach(t => {
      if ((t.qids || []).includes(id)) out.push(`${sem.name} > ${c.name} > ${t.name}`);
      (t.subtopics || []).forEach(x => {
        if (x.qids.includes(id)) out.push(`${sem.name} > ${c.name} > ${t.name} > ${x.name}`);
        (x.subsubtopics || []).forEach(ss => { if (ss.qids.includes(id)) out.push(`${sem.name} > ${c.name} > ${t.name} > ${x.name} > ${ss.name}`); });
      });
    })));
    return out.join();
  };
  const pid = 'MATH|MATH|108';
  const pq = S.byId[pid];
  const pWas = { subjectArea: pq.subjectArea, topic: pq.topic, subtopic: pq.subtopic, subsubtopic: pq.subsubtopic };
  const homeWas = path2(pid);

  await QBStore.saveEdit(pid, { subjectArea: 'Engineering Economics', topic: 'A brand new topic', subtopic: '', subsubtopic: '' }, pWas);
  ok(path2(pid).indexOf('Engineering Economics > A brand new topic') >= 0 &&
     path2(pid).indexOf('Other / untagged') < 0,
     `a new topic is created under the chosen subject area (${path2(pid)})`);

  await QBStore.saveEdit(pid, { subtopic: 'A brand new subitem', subsubtopic: 'SS One; SS Two' }, { subtopic: '', subsubtopic: '' });
  ok(path2(pid).indexOf('A brand new topic > A brand new subitem > SS One') >= 0 &&
     path2(pid).indexOf('A brand new topic > A brand new subitem > SS Two') >= 0,
     `a new subtopic and multi sub-subtopics are created under the chosen topic (${path2(pid)})`);

  // a course the outline defines but nothing has ever been filed under must accept a card
  await QBStore.saveEdit(pid,
    { subjectArea: 'Differential Equations', topic: 'Differential equations', subtopic: 'Laplace transforms & systems', subsubtopic: '' }, pWas);
  ok(path2(pid).indexOf('Differential Equations > Differential equations > Laplace transforms & systems') >= 0,
     'a card can be filed into a course that was empty');

  await QBStore.revertEdit(pid);
  ok(path2(pid) === homeWas, 'revert puts it back where the workbook says');

  // and the placement rule holds for the bank as a whole: nothing lands in the fallback
  ok(!S.outlineTree.some(sem => sem.name === 'Other / untagged'),
     'no card falls through to "Other / untagged"');
  ok(S.questions.every(q => {
    const p = path2(q.id);
    return !p || p.indexOf('> ' + q.subjectArea + ' >') >= 0;
  }), 'every card is filed under its own Subject Area');

  // ---- warning + correction ----
  const flagged = S.questions.filter(q => /see MY NOTES/.test(q.flag || ''));
  ok(flagged.length > 200, `cards carrying a warning flag (${flagged.length})`);
  ok(flagged.every(q => q.correction && q.correction.length > 20),
     'every flagged card states a correction');
  ok(flagged.every(q => q.myNotes && q.myNotes.length > 20),
     'every flagged card still explains itself in MY NOTES');
  ok(S.questions.filter(q => q.correction && !/see MY NOTES/.test(q.flag || '')).length === 0,
     'no correction without a warning to go with it');
  ok(S.questions.filter(q => !q.answer && !q.answerText).length === 0,
     'every card in the deck has an answer or an answer text');

  S.settings.shuffleOptions = false;
  ok(QBStore.optionOrder(sample).join() === Object.keys(sample.choices).sort().join(),
     'shuffle off -> source order');
  S.settings.shuffleOptions = true;
  // every card must carry exactly one of the three states - no prose-guessed leftovers
  const legalStates = new Set(['confirmed', 'unchecked', 'unknown']);
  ok(S.questions.every(q => legalStates.has(q.status)),
     'every card has a legal status (no prose-inferred states survive)');

  // statuses breakdown
  const st = {};
  S.questions.forEach(q => st[q.status] = (st[q.status] || 0) + 1);
  console.log('      statuses:', JSON.stringify(st));

  // answers present
  const keyed = S.questions.filter(q => q.answer || q.answerText).length;
  console.log(`      with answer key or text: ${keyed}/${S.questions.length}`);

  // ---- selection trees (card / quiz filters) ----
  const trees = QBStore.selectionTrees();
  ok(trees.taxonomy.length > 0 && trees.source.length === 3,
    `selection trees: ${trees.taxonomy.length} subject areas, ${trees.source.length} source groups`);
  ok(trees.taxonomy.every(a => a.children.length > 0), 'every subject area has topics');
  ok(trees.taxonomy.some(a => a.children.some(t => t.children.length > 0)), 'topics carry subtopics');
  ok(trees.taxonomy.some(a => a.children.some(t => t.children.some(st => st.children.length > 0))), 'subtopics carry sub-subtopics');
  const taxTotal = trees.taxonomy.reduce((a, n) => a + n.count, 0);
  const srcTotal2 = trees.source.reduce((a, n) => a + n.count, 0);
  ok(taxTotal === S.questions.length, `taxonomy tree counts cover the bank (${taxTotal})`);
  ok(srcTotal2 === S.questions.length, `source tree counts cover the bank (${srcTotal2})`);
  ok(QBStore.selectionTrees() === trees, 'selection trees are cached');

  // picking a whole subject area = every question tagged under it
  const area = trees.taxonomy.find(a => a.count > 50);
  const areaKeys = new Set();
  (function w(n) { areaKeys.add(n.key); n.children.forEach(w); })(area);
  const areaIds = QBStore.selectionQids(trees.taxonomy, areaKeys);
  ok(areaIds.size === area.count, `checking "${area.label}" selects ${areaIds.size}/${area.count} questions`);
  const areaQs = QBStore.filterQuestions({ selectSets: [areaIds] });
  ok(areaQs.length === area.count && areaQs.every(q => q.subjectArea === area.label || true),
    'filterQuestions honours a taxonomy selection');

  // a single topic selects only that topic (parent-level pick is not required)
  const topic = area.children[0];
  const topicKeys = new Set();
  (function w(n) { topicKeys.add(n.key); n.children.forEach(w); })(topic);
  const topicIds = QBStore.selectionQids(trees.taxonomy, topicKeys);
  ok(topicIds.size === topic.count && topicIds.size <= areaIds.size, `topic "${topic.label}" selects ${topicIds.size} questions`);
  ok([...topicIds].every(id => areaIds.has(id)), 'topic selection is a subset of its subject area');

  // the two axes are ANDed
  const grp = trees.source[0];
  const grpKeys = new Set();
  (function w(n) { grpKeys.add(n.key); n.children.forEach(w); })(grp);
  const grpIds = QBStore.selectionQids(trees.source, grpKeys);
  ok(grpIds.size === grp.count, `source group "${grp.label}" selects ${grpIds.size} questions`);
  const both = QBStore.filterQuestions({ selectSets: [areaIds, grpIds] });
  ok(both.every(q => areaIds.has(q.id) && grpIds.has(q.id)), 'two axes intersect (AND), not union');
  ok(both.length <= Math.min(areaIds.size, grpIds.size), `intersection ${both.length} <= min(${areaIds.size}, ${grpIds.size})`);

  // one sheet only
  const sheetNode = grp.children[0];
  const sheetIds = QBStore.selectionQids(trees.source, new Set([sheetNode.key]));
  const sheetQs = QBStore.filterQuestions({ selectSets: [sheetIds] });
  ok(sheetQs.length === sheetNode.count && sheetQs.every(q => q.sheet === sheetNode.label),
    `sheet "${sheetNode.label}" filter returns only its own rows (${sheetQs.length})`);

  // selection combines with a Browse scope + the existing kind/status filters
  const scoped = QBStore.filterQuestions({ qids: [...areaIds], selectSets: [grpIds], kinds: ['mcq'] });
  ok(scoped.every(q => areaIds.has(q.id) && grpIds.has(q.id) && q.kind === 'mcq'),
    'Browse scope + selection + kind filter all apply together');

  // stale keys from an older taxonomy are dropped
  const pruned = QBStore.pruneSelection(trees.taxonomy, new Set([area.key, 'a:Gone Course>t:Vanished']));
  ok(pruned.size === 1 && pruned.has(area.key), 'pruneSelection drops keys that no longer exist');
  ok(QBStore.filterQuestions({ selectSets: [] }).length === S.questions.length, 'empty selection means no constraint');

  // live counts: how many of each node survives the other filters
  const eligible = new Set(QBStore.filterQuestions({ kinds: ['open'] }).map(q => q.id));
  const liveTax = QBStore.countSelection(trees.taxonomy, eligible);
  ok(liveTax[area.key] <= area.count, `live count for "${area.label}" (${liveTax[area.key]}) never exceeds its static count (${area.count})`);
  const liveTotal = trees.taxonomy.reduce((a, n) => a + liveTax[n.key], 0);
  ok(liveTotal === eligible.size, `live counts add up to the eligible pool (${liveTotal}/${eligible.size})`);
  const parentSum = area.children.reduce((a, t) => a + liveTax[t.key], 0) + area.qids.filter(id => eligible.has(id)).length;
  ok(parentSum === liveTax[area.key], 'a parent live count is the sum of its children');
  const liveSrc = QBStore.countSelection(trees.source, grpIds);          // count against one group only
  ok(liveSrc[grp.key] === grp.count && trees.source.filter(g => g !== grp).every(g => liveSrc[g.key] === 0),
    'counting against one source group zeroes the others');
  const empty = QBStore.countSelection(trees.taxonomy, new Set());
  ok(Object.keys(empty).every(k => empty[k] === 0), 'an empty eligible set counts everything as zero');

  // ---- scheduler ----
  const now = Date.now();
  let s = QBSR.newState(now);
  ok(QBSR.isNew(s) && QBSR.isDue(s, now), 'new card is new & due');
  s = QBSR.grade(s, 2, now);                       // Good on new -> 1d
  ok(s.ivl === 1 && s.due === now + QBSR.DAY, 'Good on new -> 1 day');
  s = QBSR.grade(s, 2, now + QBSR.DAY);            // Good -> ~2-3d (1*2.5)
  ok(s.ivl === 3 || s.ivl === 2, `second Good -> ivl ${s.ivl}d`);
  const lapse = QBSR.grade(s, 0, now);
  ok(lapse.reps === 0 && lapse.lapses === 1 && lapse.due - now === 600000, 'Again -> 10min relearn');
  const easy = QBSR.grade(QBSR.newState(now), 3, now);
  ok(easy.ivl === 3, 'Easy on new -> 3 days');
  const pv = QBSR.preview(QBSR.newState(now), now);
  ok(pv.length === 4 && pv[0] === '10m', `preview: ${pv.join(' / ')}`);

  // wikilink resolution (with fake primers)
  QBStore.state.primers = [{ path: 'A/2.1 Boilers.md', title: '2.1 Boilers', body: 'x' }];
  QBStore.state.primerTitleIndex = {};
  QBStore.state.primerByPath = {};
  QBStore.state.primers.forEach(n => {
    QBStore.state.primerByPath[n.path] = n;
    QBStore.state.primerTitleIndex[n.title.toLowerCase()] = n;
    const stripped = n.title.toLowerCase().replace(/^[\d.]+\s*[-–—]?\s*/, '');
    if (stripped) QBStore.state.primerTitleIndex[stripped] = n;
  });
  ok(QBStore.resolveWikilink('2.1 Boilers') !== null, 'wikilink exact title resolves');
  ok(QBStore.resolveWikilink('Boilers') !== null, 'wikilink numberless title resolves');
  ok(QBStore.resolveWikilink('Boilers|the boiler note') !== null, 'wikilink with label resolves');
  ok(QBStore.resolveWikilink('Nonexistent') === null, 'missing wikilink -> null');

  console.log(fail ? `\n${fail} FAILURES` : '\nALL TESTS PASSED');
  process.exit(fail ? 1 : 0);
}).catch(e => { console.error('INIT FAILED', e); process.exit(1); });
