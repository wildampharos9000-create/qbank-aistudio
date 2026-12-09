/* Integration test: boots the full app in jsdom and walks every screen.
 * Run: NODE_PATH=<node_modules with jsdom+xlsx+marked> node tools/test-ui.js
 */
'use strict';
const fs = require('fs');
const path = require('path');
const { JSDOM } = require('jsdom');

const ROOT = path.join(__dirname, '..', 'web');
const html = fs.readFileSync(path.join(ROOT, 'index.html'), 'utf8')
  .replace(/<script[^>]*src=[^>]*><\/script>/g, ''); // scripts injected manually

const dom = new JSDOM(html, {
  url: 'https://appassets.androidplatform.net/assets/www/index.html',
  runScripts: 'outside-only', pretendToBeVisual: true
});
const w = dom.window;

// shims
w.fetch = p => new Promise((res, rej) => {
  const fp = path.join(ROOT, p);
  fs.readFile(fp, 'utf8', (e, d) => e ? rej(new Error(p + ' not found')) : res({ ok: true, json: () => Promise.resolve(JSON.parse(d)) }));
});
w.confirm = () => true;
w.scrollTo = () => {};
w.matchMedia = w.matchMedia || (() => ({ matches: false, addListener() {}, removeListener() {} }));

// load scripts in order
for (const f of ['lib/marked.min.js', 'lib/katex/katex.min.js', 'js/parser.js', 'js/db.js', 'js/sr.js', 'js/store.js', 'js/ui.js', 'js/reskin.js', 'js/views.js', 'js/drill.js', 'js/cards.js', 'js/sync.js', 'js/update.js', 'js/app.js']) {
  // parser.js needs XLSX global; skip heavy xlsx lib, stub it (import UI not exercised here)
  if (f === 'js/parser.js') { w.eval('window.XLSX = {};'); }
  w.eval(fs.readFileSync(path.join(ROOT, f), 'utf8'));
}

const sleep = ms => new Promise(r => setTimeout(r, ms));
let fail = 0;
const ok = (c, m) => { console.log((c ? 'PASS' : 'FAIL') + '  ' + m); if (!c) fail++; };
const $ = sel => w.document.querySelector(sel);
const $$ = sel => Array.from(w.document.querySelectorAll(sel));
const go = async h => { w.location.hash = h; await sleep(30); };
const screenText = () => $('#screen').textContent;
// Read the deck size from the data instead of hard-coding it. It was hard-coded as 8563
// and went stale the moment 17 cards moved to the quarantine sheet, failing three tests
// that were describing the old world rather than checking anything.
const DECK = JSON.parse(fs.readFileSync(path.join(ROOT, 'data', 'meta.json'), 'utf8')).questionCount;
// Counts used below are derived from the data, never typed in. The subject-area totals moved
// the first time a card was re-filed from the app, and three tests failed for describing the
// old world rather than checking anything.
const BANK = (() => { const dir = path.join(ROOT, 'data', 'bank'); const ix = JSON.parse(fs.readFileSync(path.join(dir, 'index.json'), 'utf8')); const qs = []; ix.parts.forEach(p => JSON.parse(fs.readFileSync(path.join(dir, p.file), 'utf8')).forEach(q => qs.push(q))); qs.sort((a, b) => a._i - b._i); qs.forEach(q => delete q._i); return qs; })();
const STUDYABLE = BANK.filter(q => q.status !== 'unknown');
const STUDY_DECK = STUDYABLE.length;
const GM = STUDYABLE.filter(q => q.subjectArea === 'General Mathematics').length;
const GM_MATH = STUDYABLE.filter(q => q.subjectArea === 'General Mathematics' && q.group === 'MESL').length;

(async () => {
  // boot
  for (let i = 0; i < 100 && !$('#screen .tiles'); i++) await sleep(50);
  ok(!!$('#screen .tiles'), 'app boots to home');
  ok(screenText().includes(String(DECK)), `home shows the deck size (${DECK})`);

  // browse outline: inline accordion (folders expand in place, leaves open the list)
  const leafRows = () => $$('#screen .row-item').filter(b => !b.classList.contains('acc-head'));
  const findAllLeaf = () => leafRows().find(b => b.textContent.includes('All questions in this topic'));
  // first child folder header inside a given folder header's own children container
  const childHead = (head) => { const acc = head.parentNode; const kids = acc.children[1]; return kids ? kids.querySelector('.acc-head') : null; };
  await go('#/browse?mode=outline');
  const semHeads = $$('#screen .acc-head');
  ok(semHeads.length >= 8, `browse shows ${semHeads.length} semester folders`);
  const beforeExpand = $$('#screen .row-item').length;
  semHeads[0].click(); await sleep(30);                   // expand semester inline
  ok($$('#screen .row-item').length > beforeExpand, 'expanding a semester reveals courses inline (no new screen)');
  const courseHead = childHead(semHeads[0]);
  ok(!!courseHead, 'semester expands to course folders');
  courseHead.click(); await sleep(30);                    // expand course inline
  const topicHead = childHead(courseHead);
  ok(!!topicHead, 'course expands to topic folders inline');
  topicHead.click(); await sleep(30);                     // expand topic inline
  const allLeaf = findAllLeaf();
  ok(!!allLeaf, 'expanded topic lists question-list leaves');
  allLeaf.click(); await sleep(30);                       // leaf opens question list screen
  ok(leafRows().length > 0, 'leaf opens question list');
  // open-state remembered while app is open
  await go('#/home'); await go('#/browse?mode=outline'); await sleep(30);
  ok(!!childHead($$('#screen .acc-head')[0]), 'expanded folders stay open after navigating away and back');
  // topic is still open from memory, so its leaves are visible — re-open a list
  findAllLeaf().click(); await sleep(30);
  ok(leafRows().length > 0, 'question list re-opened for question-view checks');

  // question view: answer an MCQ (problem-solving cards hide their options)
  const qRows = leafRows();
  const mcqIdx = qRows.findIndex(b => b.textContent.includes('Multiple choice'));
  ok(mcqIdx >= 0, 'the list has a multiple-choice card');
  const firstQ = qRows[mcqIdx];
  const depthList = w.QBUI.depth();
  firstQ.click(); await sleep(30);
  ok(!!$('#screen .qstem'), 'question stem renders');
  const choices = $$('#screen .choice');
  ok(choices.length > 0, `MCQ shows ${choices.length} choices`);
  choices[0].click(); await sleep(30);
  ok($$('#screen .choice.correct').length === 1, 'correct choice highlighted after answering');
  ok(screenText().includes('Answer:'), 'solution box revealed');
  ok(!!$('#screen .why-btn'), 'search-why button appears on reveal');
  ok($$('#screen .flagnote').length === 0 || $('#screen .flagnote').tagName === 'DETAILS', 'verification flag, if any, is demoted to a details note (not a solution block)');
  ok(w.QBUI.RT.attempts.size === 1, 'attempt logged');
  const noteEl = $('#screen .mynote');
  noteEl.value = 'test note';
  noteEl.dispatchEvent(new w.Event('blur')); await sleep(20);
  ok(w.QBUI.RT.usernotes.size === 1, 'user note saved');

  // bookmark
  const bmBtn = $$('#screen .btn').find(b => b.textContent.includes('Bookmark'));
  bmBtn.click(); await sleep(30);
  ok(w.QBUI.RT.bookmarks.size === 1, 'bookmark toggles on');

  // prev/next pager: first item -> Prev disabled, Next enabled and clickable
  const prevBtn = $$('#screen .btn').find(b => b.textContent.includes('Prev'));
  const nextBtn = $$('#screen .btn').find(b => b.textContent.includes('Next'));
  ok(!!prevBtn && prevBtn.disabled === (mcqIdx === 0), 'Prev is disabled only on the first question');
  ok(!!nextBtn && !nextBtn.disabled, 'Next enabled on first question');
  const hashBefore = w.location.hash;
  nextBtn.click(); await sleep(30);
  ok(w.location.hash !== hashBefore, 'Next navigates to the next question');
  const prev2 = $$('#screen .btn').find(b => b.textContent.includes('Prev'));
  ok(!!prev2 && !prev2.disabled, 'Prev enabled on second question');
  prev2.click(); await sleep(30);
  ok(w.location.hash === hashBefore, 'Prev navigates back to the first question');
  ok(w.QBUI.depth() === depthList + 1, 'Next and Prev replace the question instead of piling up Back steps');
  $('#backBtn').click(); await sleep(60);
  ok(w.location.hash.startsWith('#/qlist'), 'Back from a question returns to the list in one step');

  // browse by source
  await go('#/browse?mode=source');
  ok($$('#screen .row-item').length === 3, 'source mode shows 3 groups');

  // ================= review: sets =================
  await go('#/cards'); await sleep(60);
  ok(!!$('#screen .setlist2') && screenText().includes('All cards'), 'Review opens on the list of sets, with All cards first');
  const newSetBtn = $$('#screen .btn').find(b => b.textContent === 'New set');
  ok(!!newSetBtn, 'Review offers New set');
  newSetBtn.click(); await sleep(60);
  ok(w.location.hash.startsWith('#/cards/set?new=1'), 'New set opens the set editor');
  ok(!!$('#screen .deck-status') && /cards ·/.test(screenText()), 'set editor shows how many cards match');
  const poolCount = () => { const m = screenText().match(/([\d,]+) cards · \d+ due/); return m ? +m[1].replace(/,/g, '') : (/No cards match/.test(screenText()) ? 0 : -1); };
  const axisHeads = () => $$('#screen .pick-axis-head');
  ok(!!$('#screen .picker') && axisHeads().length === 2, 'set editor offers taxonomy + source pickers');
  ok(axisHeads()[0].textContent.includes('Topics') && axisHeads()[1].textContent.includes('Sources'), 'the two picker axes are taxonomy and source');
  for (const lbl of ['Fact-verified cards', 'Source-only cards', 'Cards with a warning']) {
    const b = $$('#screen .checkrow').find(l => l.textContent.includes(lbl)).querySelector('input');
    if (!b.checked) { b.click(); await sleep(30); }
  }
  const wholeBank = poolCount();
  ok(wholeBank === STUDY_DECK, `a new set starts with the whole bank (${wholeBank})`);
  axisHeads()[0].click(); await sleep(30);
  const areaNodes = $$('#screen .pick-node.d0');
  ok(areaNodes.length > 30, `taxonomy axis lists ${areaNodes.length} subject areas`);
  const areaHead = areaNodes[0].querySelector('.pick-head');
  const areaCount = +areaHead.querySelector('.count').textContent;
  areaNodes[0].querySelector('.pick-box').click(); await sleep(30);
  ok(poolCount() === areaCount, `ticking one subject area narrows the set to its ${areaCount} cards`);
  areaHead.click(); await sleep(30);
  const topicNodes = areaNodes[0].querySelectorAll('.pick-node.d1');
  ok(topicNodes.length > 0 && Array.from(topicNodes).every(n => n.querySelector('.pick-box').checked), 'checking a parent checks its topics too');
  topicNodes[0].querySelector('.pick-box').click(); await sleep(30);
  ok(poolCount() < areaCount, 'unticking one topic narrows further');
  ok(areaNodes[0].querySelector('.pick-box').indeterminate, 'parent goes indeterminate when a child is unticked');
  const narrowed = poolCount();
  axisHeads()[1].click(); await sleep(30);
  const grpNodes = $$('#screen .pick-axis')[1].querySelectorAll('.pick-node.d0');
  ok(grpNodes.length === 3, 'source axis lists the 3 groups');
  grpNodes[0].querySelector('.pick-box').click(); await sleep(30);
  ok(poolCount() <= narrowed, `adding a source pick intersects rather than widens (${poolCount()} <= ${narrowed})`);
  axisHeads()[1].querySelector('.btn.tiny').click(); await sleep(30);
  ok(poolCount() === narrowed, 'Clear on the source axis restores the taxonomy-only pool');
  axisHeads()[0].querySelector('.btn.tiny').click(); await sleep(30);
  ok(poolCount() === wholeBank, 'clearing both axes returns the whole bank');

  // a set for one topic: create it and review from it
  topicNodes[0].querySelector('.pick-box').click(); await sleep(30);
  const topicKey = (() => { const s = w.QBStore.selectionTrees().taxonomy[0].children[0]; return s; })();
  const oneTopic = poolCount();
  ok(oneTopic > 0 && oneTopic < areaCount, `one topic picked (${oneTopic} cards)`);
  $('#screen .setname-in').value = 'Topic one';
  const depthBefore = w.QBUI.depth();
  $$('#screen .btn').find(b => b.textContent === 'Create and review').click(); await sleep(80);
  ok(w.location.hash.includes('cards/session'), 'Create and review starts a session');
  ok($('#screenTitle').textContent === 'Topic one', 'the session names the set it belongs to');
  ok(w.QBUI.depth() === depthBefore, 'the session takes the place of the editor, so Back does not reopen the editor');
  const setsKv0 = await new Promise(r => w.QBDB.get('kv', 'savedSets').then(r));
  const topicSet = setsKv0.find(s => s.name === 'Topic one');
  ok(!!topicSet && topicSet.filters.taxSel.length > 0, 'the set is stored with its topic picks');
  ok(Array.from(w.document.querySelectorAll('#screen .qstem')).length === 1, 'a card is on screen');

  // move the current card to another topic: it must leave the session
  {
    const sessId = () => { const t = $('#screen .qstem').textContent; return w.QBStore.state.questions.find(q => q.q === t).id; };
    const id0 = sessId();
    const left0 = $('#screen .ak-left').textContent;
    const area0 = w.QBStore.state.byId[id0].subjectArea;
    const other = w.QBStore.topicsFor(area0).map(t => t.name).find(n => n !== w.QBStore.state.byId[id0].topic);
    await w.QBStore.saveEdit(id0, { topic: other, subtopic: '' });
    w.QBUI.navigate(); await sleep(60);
    ok(!$('#screen .qstem') || sessId() !== id0, 'a card edited into another topic leaves the running session');
    ok($('#screen .ak-left') ? $('#screen .ak-left').textContent !== left0 : true, 'the count of cards left drops');
    await w.QBStore.revertEdit(id0);
    // a problem-solving Type takes the card out of multiple choice
    const mcqCard = w.QBStore.state.questions.find(q => q.kind === 'mcq' && q.answer);
    await w.QBStore.saveEdit(mcqCard.id, { type: 'Problem solving' });
    ok(w.QBStore.state.byId[mcqCard.id].kind === 'open', 'setting Type to Problem solving makes a card a problem card');
    ok(!w.QBStore.filterQuestions({ kinds: ['mcq'] }).some(q => q.id === mcqCard.id), 'and it no longer counts as multiple choice');
    await w.QBStore.revertEdit(mcqCard.id);
    ok(w.QBStore.state.byId[mcqCard.id].kind === 'mcq', 'undoing the edit makes it multiple choice again');
  }
  // a ticked topic keeps every card under it, whatever its subtopic
  {
    const S = w.QBStore;
    const tax = () => S.selectionTrees().taxonomy;
    const area = tax().find(a => a.children.some(t => t.children.length >= 2));
    const topic = area.children.find(t => t.children.length >= 2);
    const card = S.state.questions.find(q => q.subjectArea === area.label && q.topic === topic.label && S.subtopicsOf(q)[0] === topic.children[0].label);
    const pick = new Set(S.expandSelection(tax(), new Set([topic.key])));
    const inTopic = () => S.selectionQids(tax(), new Set([topic.key])).has(card.id);
    await S.saveEdit(card.id, { subtopic: 'A subtopic made just now' });
    ok(inTopic(), 'a card moved to a brand-new subtopic stays in a set picked by its topic');
    ok(S.selectionQids(tax(), new Set(pick)).has(card.id), 'also when the set stored every subtopic key of the time');
    const otherTopic = area.children.find(t => t.key !== topic.key);
    await S.saveEdit(card.id, { topic: otherTopic.label, subtopic: '' });
    ok(!inTopic(), 'moving the card to another topic takes it out');
    ok(S.selectionQids(tax(), new Set([area.key])).has(card.id), 'a set picked by subject area still holds it');
    const otherArea = tax().find(a => a.key !== area.key && a.children.length);
    await S.saveEdit(card.id, { subjectArea: otherArea.label, topic: otherArea.children[0].label, subtopic: '' });
    ok(!S.selectionQids(tax(), new Set([area.key])).has(card.id), 'moving it to another subject area takes it out of that area');
    await S.revertEdit(card.id);
    ok(inTopic(), 'undoing the edits puts it back');
  }
  if (!$('#screen .fc-card')) { await go('#/cards'); await sleep(40); }

  // --- review mechanics on an All cards session ---
  await go('#/cards'); await sleep(60);
  $$('#screen .set-open').find(b => b.textContent.includes('All cards')).click(); await sleep(80);
  ok(w.location.hash.includes('cards/session'), 'session starts');
  ok(!!$('#screen .bm-btn'), 'session card has a mid-session bookmark button');
  ok(!!$('#screen .fc-card'), 'flashcard renders');
  const revealCard = () => { const ch = $$('#screen .fc-card .choice'); if (ch.length) ch[0].click(); else $('#screen .fc-card').click(); };
  const nChoices = $$('#screen .fc-card .choice').length;
  revealCard(); await sleep(20);
  ok($$('#screen .grade-row button').length === 4, 'answering reveals the 4-button grade row');
  ok(nChoices === 0 || $$('#screen .fc-card .choice').length === nChoices, 'choices stay visible after answering (card not wiped)');
  const flip = $('#screen .flip-btn');
  ok(!!flip, 'flip-back (undo) button appears after answering');
  flip.click(); await sleep(20);
  ok($$('#screen .grade-row').length === 0, 'flip back hides the answer + grade row');
  ok($$('#screen .fc-card .choice.correct, #screen .fc-card .choice.wrong').length === 0, 'flip back clears the green/red answer');
  revealCard(); await sleep(20);
  const gradeBtns = $$('#screen .grade-row button');
  ok(gradeBtns.length === 4, 'grade row has 4 buttons with previews');
  const srs0 = w.QBUI.RT.srs.size;
  gradeBtns[2].click(); await sleep(30);
  ok(w.QBUI.RT.srs.size === srs0 + 1, 'SRS state persisted after grading');
  ok(!!$('#screen .fc-card'), 'next card appears');
  const depthInSession = w.QBUI.depth();
  revealCard(); await sleep(20);
  $$('#screen .grade-row button')[0].click(); await sleep(30);
  ok(w.QBUI.depth() === depthInSession, 'moving through cards adds nothing to the Back history');
  {
    const leftBefore = $('#screen .fc-progress').textContent;
    const undo = $('#screen .ak-undo');
    ok(!!undo && !undo.disabled, 'previous-card button is enabled after grading');
    undo.click(); await sleep(40);
    ok($('#screen .fc-progress').textContent !== leftBefore, 'previous card comes back');
    ok(!$('#screen .grade-row'), 'the previous card shows unanswered again');
    ok(!!$('#actionBtn') && !$('#actionBtn').hidden, 'edit button sits in the title bar during review');
    $('#actionBtn').click(); await sleep(30);
    ok(w.location.hash.indexOf('#/edit?id=') === 0 && w.location.hash.includes('from=session'), 'edit button opens this card in the editor');
    $$('#screen .link-btn').find(b => b.textContent === 'Cancel').click(); await sleep(80);
    ok(w.location.hash.startsWith('#/cards/session'), 'Cancel in the editor returns to the session');
    revealCard(); await sleep(20);
    $$('#screen .grade-row button')[0].click(); await sleep(30);   // Again, for the mistakes pile
  }
  $('#screen .save-exit').click(); await sleep(80);
  ok(w.location.hash === '#/cards', 'Leave returns to the list of sets');

  // --- a Browse list hands its sheet to a new set ---
  await go('#/browse?mode=source'); await sleep(30);
  const grpHead = $$('#screen .acc-head')[0];
  if (!grpHead.parentNode.children[1] || grpHead.parentNode.children[1].style.display === 'none') { grpHead.click(); await sleep(30); }
  const sheetRow = grpHead.parentNode.children[1].querySelector('.row-list .row-item');
  sheetRow.click(); await sleep(40);
  ok(!!$('#screen .sort-select'), 'a question list has a Sort control');
  const mkSet = $$('#screen .btn').find(b => b.textContent.includes('Make a review set'));
  ok(!!mkSet && !!$$('#screen .btn').find(b => b.textContent.includes('Practise these')), 'a source sheet offers Practise and Make a review set');
  const sheetTitle = $('#screenTitle').textContent;
  mkSet.click(); await sleep(80);
  ok(w.location.hash.startsWith('#/cards/set?new=1'), 'Make a review set opens the set editor');
  ok($('#screen .setname-in').value === sheetTitle, 'the new set is named after the sheet');
  const scoped = poolCount();
  ok(scoped > 0 && scoped < wholeBank, `the new set starts with only that sheet (${scoped})`);
  ok($$('#screen .pick-axis-head')[1].textContent.includes('picked'), 'the sheet is ticked in the Sources picker');

  // --- quiz builder deals a practice run in the review card layout ---
  await go('#/quiz'); await sleep(40);
  ok(!!$('#screen .picker') && $$('#screen .pick-axis-head').length === 2, 'quiz builder offers the same two pickers');
  const quizPool = () => { const m = screenText().match(/(\d+) answerable questions match/); return m ? +m[1] : -1; };
  ok(quizPool() > 0, `quiz pool counts answerable MCQs (${quizPool()})`);
  $$('#screen .btn').find(b => b.textContent.includes('Start quiz')).click(); await sleep(60);
  ok(w.location.hash === '#/practice' && !!$('#screen .ak-card'), 'a quiz opens as a practice run in the card layout');
  const pDepth = w.QBUI.depth();
  $$('#screen .ak-card .choice')[0].click(); await sleep(30);
  ok($$('#screen .ak-card .choice.correct').length >= 1 && screenText().includes('Answer:'), 'answering shows the right option and the answer');
  $('#screen .ak-show').click(); await sleep(40);
  ok(/2 of \d+/.test($('#screen .ak-left').textContent) && w.QBUI.depth() === pDepth, 'Next moves on without adding to the Back history');
  $$('#screen .link-btn').find(b => b.textContent === 'End').click(); await sleep(40);
  ok(!!$('#screen .big-score'), 'End shows the score');

  // search
  await go('#/search');
  const inp = $('#screen input[type="search"]');
  inp.value = 'relative humidity';
  inp.dispatchEvent(new w.Event('input'));
  await sleep(350);
  ok($$('#screen .row-item').length > 0, 'search returns question rows');
  inp.dispatchEvent(new w.Event('blur')); await sleep(20);
  const sh = await new Promise(r => w.QBDB.get('kv', 'searchHistory').then(r));
  ok(Array.isArray(sh) && sh.indexOf('relative humidity') === 0, 'search history remembers the last query');
  await go('#/browse'); await go('#/search'); await sleep(30);
  ok($('#screen input[type="search"]').value === 'relative humidity', 'last search query restored on re-entry');
  ok($$('#screen .hist-chip').length > 0, 'recent-search chips render');

  // primers: program-order ladder of subject areas
  await go('#/primers'); await sleep(60);
  const St = w.QBStore.state;
  if (St.primers.length > 2) {
    ok(screenText().includes('General Mathematics'), 'ladder lists General Mathematics');
    ok(screenText().includes('Numerical Methods') && screenText().includes('Mechatronics Engineering'), 'ladder lists supplementary & promoted areas');
    // batch B: subjects grouped by year level, folded by default; reviewers folded too
    const years = $$('#screen details.year-group:not(.lib-rev-year)');
    ok(years.length >= 4 && years.every(d => !d.open) && years[0].textContent.includes('1st Year'), `subjects are grouped by year level, folded (${years.length})`);
    const revFold = $('#screen details.lib-reviewers');
    ok(!revFold || !revFold.open, 'the reviewer block starts folded');
    const barTitle = b => (b.querySelector('.title') || {}).textContent;
    const advHead = $$('#screen details.year-group:not(.lib-rev-year) .acc-head').find(b => barTitle(b) === 'Advanced Mathematics for ME');
    ok(!!advHead && advHead.textContent.includes('Numerical Methods'), 'Numerical Methods sits under Advanced Mathematics');
    ok(!$$('#screen details.year-group:not(.lib-rev-year) > .fold-body > .row-list > .acc > .acc-head').some(b => barTitle(b) === 'Numerical Methods'), 'Numerical Methods is no longer its own subject');
    advHead.click(); await sleep(30);
    const nmHead = $$('#screen details.year-group:not(.lib-rev-year) .acc-head').find(b => barTitle(b) === 'Numerical Methods');
    ok(!!nmHead && nmHead.textContent.includes('supplementary'), 'supplementary rows are labeled');
    const mechHead = $$('#screen details.year-group:not(.lib-rev-year) .acc-head').find(b => barTitle(b) === 'Mechatronics Engineering');
    ok(!!mechHead && mechHead.closest('details.year-group').textContent.includes('Control Engineering'), 'Mechatronics Engineering is its own subject beside Control Engineering');
    ok(screenText().includes('Physics for Engineers') && !screenText().includes('Physics for Engineers 1'), 'Physics is unified as Physics for Engineers');
    ok(screenText().includes('Calculus 1'), 'ladder lists Calculus 1');
    const calc2Head = $$('#screen details.year-group:not(.lib-rev-year) .acc-head').find(b => barTitle(b) === 'Calculus 2');
    ok(!!calc2Head && calc2Head.textContent.includes('6 reading packs'), 'Calculus 2 row is marked as 6 reading packs');
    const calcHead = $$('#screen details.year-group:not(.lib-rev-year) .acc-head').find(b => barTitle(b) === 'Calculus 1');
    ok(['Open', 'Pin', 'Edit'].every(l => calcHead.querySelector('.bar-ico[aria-label="' + l + '"]')), 'a subject bar carries Open, Pin and Edit icons');
    ok(!$$('#screen .btn').some(b => b.textContent.includes('Open the full page')), 'the old blue Open button is gone');
    calc2Head.click(); await sleep(30);
    ok(calc2Head.classList.contains('open'), 'tapping a subject bar expands it');
    const secBars = Array.from(calc2Head.parentNode.children[1].querySelectorAll('.lib-bar'));
    ok(secBars.length > 2, 'expanded area lists its topics as bars');
    const withSubs = secBars.find(b => !b.classList.contains('leaf'));
    if (withSubs) {
      withSubs.click(); await sleep(20);
      ok(withSubs.classList.contains('open') && withSubs.parentNode.children[1].querySelectorAll('.lib-bar').length > 0, 'a topic bar expands to its subtopics');
      withSubs.click(); await sleep(20);
      ok(!withSubs.classList.contains('open'), 'tapping it again folds it');
    }
    calc2Head.click(); await sleep(20);
    ok(!calc2Head.classList.contains('open'), 'tapping the subject bar again folds it');
    calc2Head.click(); await sleep(20);
    const secRow = secBars[0];
    ok(!!secRow, 'expanded area lists sections/subsections');
    secRow.querySelector('.ico-open').click(); await sleep(80);   // deep-link into the article
    ok(w.location.hash.startsWith('#/article'), 'section tap opens the article route');
    ok(!!$('#screen .md'), 'article page renders');
    ok(!$('#articleBar').hidden, 'article bar replaces the bottom nav');
    ok($('#bottomNav').style.display === 'none', 'app bottom nav hidden on article page');
    ok($$('#screen h2[id^="sec-"]').length > 0, 'headings carry anchor ids');
    // math + callouts on the article page
    ok($$('#screen .md .katex').length > 0, 'KaTeX renders LaTeX math on the article page');
    ok($$('#screen .md .math-slot.math-display').length > 0, 'display math blocks render');
    ok($$('#screen .md .callout').length > 0, 'Obsidian callouts render as styled boxes');
    ok(!!$('#screen .md .callout-example'), 'worked-example callout present');
    ok(!$('#screen .md').textContent.includes('[!'), 'no raw callout markers left in the text');
    // math hygiene across all article pages: no KaTeX errors, no blockquote markers leaked into TeX
    for (const ap of St.primers.filter(n => n.path.indexOf('_articles/') === 0)) {
      await go('#/article?path=' + encodeURIComponent(ap.path)); await sleep(100);
      const kerr = $$('#screen .katex-error').length;
      // KaTeX with throwOnError:false prints bad tokens in red (color:#cc0000) WITHOUT
      // the .katex-error class - the failure mode that once slipped through. Catch it.
      const red = $$('#screen .md .katex span[style]').filter(el => /#cc0000/.test(el.getAttribute('style') || '')).length;
      const leaked = $$('#screen annotation').filter(a => /(^|\n)\s*>/.test(a.textContent)).length;
      ok(kerr === 0 && red === 0 && leaked === 0, `math clean on ${ap.title} (errors ${kerr}, red ${red}, leaked > ${leaked})`);
    }
    // contents drawer from the article bar
    w.QBViews.openArticleContents(); await sleep(20);
    ok($('#drawer').classList.contains('open'), 'contents drawer opens');
    ok($$('#drawer .toc').length > 5, 'contents drawer lists the page headings');
    w.QBViews.closeDrawer(); await sleep(20);
    // save a section
    $('#artMarkBtn').click(); await sleep(60);
    await go('#/primers'); await sleep(60);
    ok(screenText().includes('Saved sections'), 'saved section appears on the primers screen');
    ok(!$('#articleBar').hidden === false, 'article bar hidden again off the article route');
    // fallback: an area without an article still expands to its note folders
    const chemHead = $$('#screen .acc-head').find(b => b.textContent.includes('Chemistry for Engineers'));
    if (chemHead) {
      chemHead.click(); await sleep(30);
      ok($$('#screen .row-item').length > 0, 'article-less area falls back to its notes');
    }
    // old reader still works
    const real = St.primers.find(n => n.body.length > 200 && n.path.indexOf('_articles') !== 0) || St.primers[0];
    await go('#/primer?path=' + encodeURIComponent(real.path));
    ok(!!$('#screen .md'), 'old note reader renders: ' + real.title);
    ok($('#menuBtn').style.display !== 'none', 'old reader keeps the tree (menu) button');

    // reading packs are the primer format: listed per subject area in note order
    const packs = St.primers.filter(n => n.kind === 'pack');
    if (packs.length) {
      await go('#/primers?r=packs'); await sleep(60);
      const ppHead = $$('#screen details.year-group:not(.lib-rev-year) .acc-head').find(b => b.textContent.includes('Power Plant Design with Renewable Energy'));
      ok(!!ppHead && /reading packs?/.test(ppHead.textContent), 'a subject area with packs is labelled with its reading packs');
      ppHead.click(); await sleep(40);
      const titles = $$('#screen details.year-group:not(.lib-rev-year) .acc-head .title').map(t => t.textContent);
      ok(titles.indexOf('Introduction to Power Plants') !== -1 &&
        titles.indexOf('Introduction to Power Plants') < titles.indexOf('Steam Power Plant Layout, Circuits and Components') &&
        titles.indexOf('Steam Power Plant Layout, Circuits and Components') < titles.indexOf('Steam Generators (Boilers)'),
        'packs are listed in topic-web order (Introduction before Layout before Boilers)');
      const pkHead = $$('#screen details.year-group:not(.lib-rev-year) .acc-head').find(b => b.textContent.startsWith('Diesel Power Plants'));
      pkHead.click(); await sleep(40);
      ok(!!pkHead.querySelector('.ico-open'), 'a pack bar offers to open it');
      const pkBody = pkHead.parentNode.children[1];   // this pack's own rows (other areas may still be open)
      const pkSecs = Array.from(pkBody.querySelectorAll('.lib-bar'));
      // Pin: the pack goes to the top of the subject section and into Recents on Today
      pkHead.querySelector('.ico-pin').click(); await sleep(60);
      const pins = await new Promise(r => w.QBDB.get('kv', 'libPins').then(r));
      ok(Array.isArray(pins) && pins.length === 1 && pins[0].path.includes('_packs') && pins[0].title === 'Diesel Power Plants', 'Pin stores the reading pack');
      ok(!!$('#screen .lib-pins') && $('#screen .lib-pins').textContent.includes('Diesel Power Plants'), 'a pinned pack shows at the top of the subject section');
      // Edit: rename the sections under a pack (names only)
      pkHead.querySelector('.ico-edit').click(); await sleep(30);
      const inputs = $$('#screen .lib-edit input');
      ok(inputs.length === pkSecs.length && inputs.length > 3, 'Edit lists the names under the bar');
      inputs[0].value = 'My renamed section';
      $$('#screen .lib-edit .btn').find(b => b.textContent === 'Save').click(); await sleep(150);
      ok(screenText().includes('My renamed section'), 'a renamed item shows its new name');
      await go('#/home'); await sleep(80);
      const rec = $$('#screen .group-row.nav').find(r => r.textContent.includes('Diesel Power Plants'));
      ok(!!rec && rec.textContent.includes('Pinned'), 'the pinned pack is in Recents on Today');
      await go('#/primers?r=packs2'); await sleep(80);
      const pkHead2 = $$('#screen details.year-group .acc-head').find(b => b.textContent.startsWith('Diesel Power Plants') && !b.closest('.lib-pins'));
      ok(!!pkHead2 && pkHead2.classList.contains('open'), 'an open pack stays open after a repaint');
      pkHead2.querySelector('.ico-edit').click(); await sleep(30);
      $$('#screen .lib-edit input')[0].value = '';
      $$('#screen .lib-edit .btn').find(b => b.textContent === 'Save').click(); await sleep(150);
      ok(!screenText().includes('My renamed section'), 'an empty box brings back the original name');
      $('#screen .lib-pins .ico-unpin').click(); await sleep(60);
      ok(!$('#screen .lib-pins'), 'Unpin removes it from the pinned list');
      ok(pkSecs.length > 3, 'an expanded pack lists its sections');
      pkSecs[2].click(); await sleep(120);
      ok(w.location.hash.startsWith('#/article') && w.location.hash.includes('_packs'), 'a pack section opens in the reader');
      const md = $('#screen .md');
      ok(!md.textContent.includes('type: reading-pack'), 'frontmatter is not shown');
      ok(!md.textContent.includes('[!') && !md.textContent.includes('[^'), 'no raw callout or footnote markers');
      ok($$('#screen sup.fnref a.fn').length > 3 && !!$('#screen .footnotes-title'), 'footnotes render as numbered notes');
      const fold = $('#screen details.callout-question');
      ok(!!fold && !fold.open, 'self-checks render folded');
      ok(!!$('#screen details.callout-question .callout-success'), 'self-check answers sit inside the fold');
      ok(!!$('#screen .callout-abstract') && !!$('#screen .callout-example'), 'overview and worked-example callouts render');
      const imgs = $$('#screen .md img');
      ok(imgs.length > 3 && imgs.every(i => /^data\/attachments\/.+\.webp$/.test(decodeURI(i.getAttribute('src')))), 'pack figures resolve to the bundled WebP files');
      const before = w.location.hash;
      $('#screen sup.fnref a.fn').click(); await sleep(20);
      ok(w.location.hash === before, 'a footnote tap stays on the page');
      for (const pk of packs) {
        await go('#/article?path=' + encodeURIComponent(pk.path)); await sleep(120);
        const kerr = $$('#screen .katex-error').length;
        const red = $$('#screen .md .katex span[style]').filter(el => /#cc0000/.test(el.getAttribute('style') || '')).length;
        const missingImg = $$('#screen .md a.wikilink.missing').filter(a => /\.(png|jpe?g|webp|gif)$/i.test(a.getAttribute('data-target') || '')).length;
        const raw = /\[!\w+\]|\[\^[\w-]+\]|\u0002/.test($('#screen .md').textContent);
        ok(kerr === 0 && red === 0 && missingImg === 0 && !raw, `pack clean: ${pk.title} (math errors ${kerr}, red ${red}, missing figures ${missingImg}, raw markers ${raw})`);
      }
      const ec = packs.find(p => p.title.startsWith('9.14'));
      if (ec) {
        await go('#/article?path=' + encodeURIComponent(ec.path)); await sleep(120);
        ok($('#screen .md').textContent.includes('$15,000'), 'escaped dollar signs show as currency');
      }
    }
  } else {
    ok(screenText().includes('No primer notes'), 'primer empty state (no vault bundled)');
  }
  const n1 = { path: 'Thermo/1 Boilers.md', title: '1 Boilers', body: '# Boilers\nSee [[2 Turbines]].' };
  const n2 = { path: 'Thermo/2 Turbines.md', title: '2 Turbines', body: '# Turbines\nBack to [[1 Boilers|boilers]].' };
  St.primers.push(n1, n2);
  [n1, n2].forEach(n => { St.primerByPath[n.path] = n; St.primerTitleIndex[n.title.toLowerCase()] = n; });
  await go('#/primers?x=1'); // force re-render
  ok(screenText().includes('Thermo'), 'primer folder tree renders');
  await go('#/primer?path=' + encodeURIComponent(n1.path));
  ok(!!$('#screen .md h1'), 'markdown renders');
  const wl = $('#screen a.wikilink');
  ok(!!wl && !wl.classList.contains('missing'), 'wikilink resolves');
  wl.click(); await sleep(30);
  ok(w.location.hash.includes('2%20Turbines') && screenText().includes('Turbines'), 'wikilink navigates to target note');

  // qlist special piles
  await go('#/qlist?bookmarked=1');
  ok($$('#screen .row-item').length === 1, 'bookmarks pile shows 1');
  ok(!!$('#screen .sort-select'), 'bookmarks can be sorted');
  await go('#/qlist?mistakes=1');
  ok($('#screenTitle').textContent.includes('Mistakes'), 'mistakes screen title set');
  ok($$('#screen .row-item').length >= 1, 'mistakes pile lists the card graded Again');

  // settings
  await go('#/settings');
  ok(screenText().includes('Updates') && screenText().includes('Shuffle answer options'), 'settings renders');

  // ================= live tree counts (set editor) =================
  await go('#/cards/set?new=1'); await sleep(60);
  const poolCount2 = () => { const m = screenText().match(/([\d,]+) cards · \d+ due/); return m ? +m[1].replace(/,/g, '') : (/No cards match/.test(screenText()) ? 0 : -1); };
  const axHeads = () => $$('#screen .pick-axis-head');
  const rowByName = (axis, name) => Array.from($$('#screen .pick-axis')[axis].querySelectorAll('.pick-node.d0'))
    .find(n => n.querySelector('.title').textContent === name);
  const rowCount = (axis, name) => +rowByName(axis, name).querySelector('.count').textContent;
  const boxFor = label => $$('#screen .checkrow').find(l => l.textContent.includes(label)).querySelector('input');
  const setBox = async (label, want) => { const b = boxFor(label); if (b.checked !== want) { b.click(); await sleep(40); } };

  await setBox('Cards with a warning', true);
  await setBox('Fact-verified cards', true); await setBox('Source-only cards', true);
  await setBox('Multiple-choice cards', true); await setBox('Problem-solving', true);
  await setBox('Bookmarked only', false); await setBox('Mistakes only', false);
  axHeads()[0].click(); axHeads()[1].click(); await sleep(30);
  ok(rowCount(0, 'General Mathematics') === GM, `tree row shows the full count with no other filters (${GM})`);
  ok(axHeads()[0].textContent.includes(String(STUDY_DECK)), 'axis header shows the live total');
  await setBox('Multiple-choice cards', false);
  const openOnly = rowCount(0, 'General Mathematics');
  ok(openOnly < GM, `unticking multiple-choice cards drops the subject-area count (${openOnly})`);
  ok(axHeads()[0].textContent.includes(String(poolCount2())), 'axis total matches the set status');
  await setBox('Multiple-choice cards', true);
  ok(rowCount(0, 'General Mathematics') === GM, 're-ticking multiple-choice cards restores the counts');
  rowByName(1, 'MESL').querySelector('.pick-box').click(); await sleep(40);
  ok(rowCount(0, 'General Mathematics') === GM_MATH, `taxonomy counts respect the source pick (${GM} -> ${GM_MATH})`);
  const d0rows = Array.from($$('#screen .pick-axis')[0].querySelectorAll('.pick-node.d0'));
  const zeroRows = d0rows.filter(n => +n.querySelector('.count').textContent === 0);
  ok(zeroRows.length > 0 && d0rows.every(n => (+n.querySelector('.count').textContent === 0) === n.querySelector('.pick-row').classList.contains('zero')),
    `rows with nothing left under the current filters are dimmed (${zeroRows.length} dimmed)`);
  axHeads()[1].querySelector('.btn.tiny').click(); await sleep(40);
  ok(rowCount(0, 'General Mathematics') === GM, 'clearing the source pick restores the taxonomy counts');
  {
    const all = w.QBStore.filterQuestions({ statuses: ['confirmed', 'unchecked'] });
    const nWarn = all.filter(q => w.QBStore.warningOf(q)).length;
    const nSrc = all.filter(q => !w.QBStore.warningOf(q) && q.status !== 'confirmed').length;
    ok(nWarn > 0 && nSrc > 0, `the bank has warned (${nWarn}) and source-only (${nSrc}) cards to filter`);
    const before = poolCount2();
    await setBox('Cards with a warning', false);
    ok(poolCount2() === before - nWarn, `unticking warned cards removes exactly ${nWarn} from the set`);
    await setBox('Source-only cards', true);
  }
  await setBox('Cards with a warning', false);

  // ================= sets: create, sort, edit, start over, delete =================
  rowByName(0, 'Vibration Engineering').querySelector('.pick-box').click(); await sleep(40);
  const vibPool = poolCount2();
  ok(vibPool > 0 && vibPool < 60, `a tiny subject area is picked (${vibPool} cards)`);
  $('#screen .setname-in').value = 'Quiz day: vibration';
  $$('#screen .btn').find(b => b.textContent === 'Create set').click(); await sleep(80);
  ok(w.location.hash === '#/cards', 'Create set returns to the list of sets');
  const setRows = () => $$('#screen .set-row2');
  const setNamed = n => setRows().find(r => r.querySelector('.title').textContent === n);
  ok(!!setNamed('Quiz day: vibration'), 'the new set is listed');
  ok(setNamed('Quiz day: vibration').textContent.includes('Vibration Engineering'), 'the row says what the set covers');
  ok(!!$('#screen .set-head .sort-select'), 'the list of sets can be sorted');
  const sortSel = $('#screen .set-head .sort-select');
  sortSel.value = 'name'; sortSel.dispatchEvent(new w.Event('change')); await sleep(30);
  const names = setRows().slice(1).map(r => r.querySelector('.title').textContent);
  ok(names.join('|') === names.slice().sort((a, b) => a.localeCompare(b, undefined, { numeric: true, sensitivity: 'base' })).join('|'), 'sorting by name orders the sets A to Z');
  const sorts = await new Promise(r => w.QBDB.get('kv', 'listSorts').then(r));
  ok(sorts && sorts.sets === 'name', 'the chosen sort is remembered');

  setNamed('Quiz day: vibration').querySelector('.set-open').click(); await sleep(80);
  ok(w.location.hash.includes('cards/session'), 'tapping a set starts its session');
  const reveal2 = () => { const ch = $$('#screen .fc-card .choice'); if (ch.length) ch[0].click(); else $('#screen .fc-card').click(); };
  reveal2(); await sleep(30);
  $$('#screen .grade-row button')[2].click(); await sleep(50);
  $('#screen .save-exit').click(); await sleep(80);
  ok(w.location.hash === '#/cards', 'Save & leave returns to the list of sets');
  ok(/1 of \d+ done/.test(setNamed('Quiz day: vibration').textContent), 'the set remembers where the session stopped');
  const setsKv = await new Promise(r => w.QBDB.get('kv', 'savedSets').then(r));
  const vib = setsKv.find(s => s.name === 'Quiz day: vibration');
  ok(vib && vib.queue.length > 0 && vib.idx === 1, 'set stored with its queue and position');
  setNamed('Quiz day: vibration').querySelector('.set-open').click(); await sleep(80);
  ok(w.location.hash.includes('cards/session') && /\d+ left/.test($('#screen .fc-progress').textContent), 'tapping it again carries on');
  await go('#/cards'); await sleep(60);

  // edit the set: rename it and narrow it
  setNamed('Quiz day: vibration').querySelector('.more-btn').click(); await sleep(30);
  $$('.sh-item').find(b => b.textContent.includes('Edit set')).click(); await sleep(80);
  ok(w.location.hash.startsWith('#/cards/set?id='), 'Edit set opens the editor for that set');
  ok($('#screen .setname-in').value === 'Quiz day: vibration' && poolCount2() === vibPool, 'the editor shows the set as saved');
  $('#screen .setname-in').value = 'Friday quiz';
  await setBox('Multiple-choice cards', false);
  $$('#screen .btn').find(b => b.textContent === 'Save changes').click(); await sleep(80);
  ok(!!setNamed('Friday quiz') && !setNamed('Quiz day: vibration'), 'a set can be renamed from its editor');
  const setsKv2 = await new Promise(r => w.QBDB.get('kv', 'savedSets').then(r));
  const fri = setsKv2.find(s => s.name === 'Friday quiz');
  ok(fri.filters.mcq === false && fri.queue.slice(fri.idx).every(id => w.QBStore.state.byId[id].kind !== 'mcq') && fri.idx === 1, 'editing a set re-deals the rest of its session from the new filters, keeping what was reviewed');
  setNamed('Friday quiz').querySelector('.more-btn').click(); await sleep(30);
  $$('.sh-item').find(b => b.textContent.includes('Delete set')).click(); await sleep(320);
  $$('.sh-item').find(b => b.textContent.includes('Delete set')).click(); await sleep(80);
  ok(!setNamed('Friday quiz'), 'a set can be deleted');

  // saved quiz picks still work and deal a practice run
  await go('#/quiz'); await sleep(60);
  $$('#screen .pick-axis-head')[0].click(); await sleep(30);
  $$('#screen .pick-node.d0')[0].querySelector('.pick-box').click(); await sleep(40);
  $('#screen .setname-in').value = 'Board drill';
  $$('#screen .saverow .btn')[0].click(); await sleep(60);
  const qsetNamed = n => $$('#screen .set-row').find(r => r.textContent.includes(n));
  ok(!!qsetNamed('Board drill'), 'quiz picks can be saved as a set');
  Array.from(qsetNamed('Board drill').querySelectorAll('.btn')).find(b => b.textContent === 'Deal').click();
  await sleep(60);
  ok(w.location.hash === '#/practice', 'a saved quiz set deals a fresh practice run');

  // Back from a tab goes to Today
  await go('#/home'); await sleep(40);
  $$('#bottomNav button').find(b => b.textContent.includes('Library')).click(); await sleep(60);
  $$('#bottomNav button').find(b => b.textContent.includes('Cards')).click(); await sleep(60);
  ok(w.location.hash === '#/cards', 'tab switch shows the Cards tab');
  w.history.back(); await sleep(80);
  ok(w.location.hash === '#/home', 'Back from a tab goes to Today, not to the tab before it');

  // ---- screen layout of 2026-11-14 ----
  ok($$('#bottomNav button').map(b => b.textContent.trim()).join(',') === 'Today,Library,Review,Drill,Cards', 'bottom bar reads Today, Library, Review, Drill, Cards');
  // Cards tab: review sets and the card browser
  await go('#/cards'); await sleep(80);
  ok($('#screenTitle').textContent === 'Cards' && screenText().includes('Review sets') && screenText().includes('Card browser'), 'Cards tab holds the review sets and the card browser');
  ok($$('#bottomNav button').find(b => b.classList.contains('active')).textContent.trim() === 'Cards', 'Cards tab is lit on its own screen');
  $$('#screen .group-row').find(b => b.textContent.includes('By subject and topic')).click(); await sleep(60);
  ok(w.location.hash.indexOf('#/browse') === 0 && $$('#screen .acc-head').length >= 8, 'the card browser opens the outline');
  ok($('#backBtn').style.display !== 'none' && $$('#bottomNav button').find(b => b.classList.contains('active')).textContent.trim() === 'Cards', 'the outline has Back and keeps the Cards tab lit');
  w.history.back(); await sleep(80);
  ok(w.location.hash === '#/cards', 'Back from the outline returns to Cards');
  $$('#screen .group-row').find(b => b.textContent.includes('All cards') && b.textContent.includes('Search')).click(); await sleep(80);
  ok(w.location.hash.indexOf('#/cardbrowser') === 0, 'All cards opens the card browser');
  w.history.back(); await sleep(80);
  // Review tab: reviewers and lesson drills only
  await go('#/home'); await sleep(40);
  $$('#bottomNav button').find(b => b.textContent.includes('Review')).click(); await sleep(120);
  ok(w.location.hash === '#/review' && $('#screenTitle').textContent === 'Review', 'Review tab opens its own screen');
  const labels = $$('#screen .section-label').map(e => e.firstChild.textContent);
  ok(labels.join(',') === 'Current Semester Lessons,Lesson Practice Sets', 'Review holds Current Semester Lessons and Lesson Practice Sets (' + labels.join(',') + ')');
  const folds = $$('#screen details.fold-subject');
  ok(folds.length >= 2 && folds.filter(d => d.open).length === 1, 'subjects fold; one drill subject starts open (' + folds.length + ' blocks)');
  ok($$('#screen .rev-row').length >= 9, 'every reviewer is listed (' + $$('#screen .rev-row').length + ')');
  const NDR = JSON.parse(fs.readFileSync(path.join(ROOT, 'data', 'drills.json'), 'utf8')).drills.length;
  const drRows = $$('#screen details.fold-subject .group-row.nav');
  ok(drRows.length === NDR, 'every lesson drill is listed (' + drRows.length + ' of ' + NDR + ')');
  drRows[0].click(); await sleep(120);
  ok(w.location.hash.indexOf('#/drill?id=') === 0 && $$('#bottomNav button').find(b => b.classList.contains('active')).textContent.trim() === 'Review', 'a lesson drill opens with the Review tab lit');
  w.history.back(); await sleep(80);
  ok(w.location.hash === '#/review', 'Back from a lesson drill returns to Review');
  $$('#screen .rev-open')[0].click(); await sleep(150);
  ok(w.location.hash.indexOf('#/article') === 0, 'a reviewer opens from the Review tab');
  const openedTitle = $('#screenTitle').textContent;
  w.history.back(); await sleep(80);
  // Drill tab no longer lists the lesson drills
  await go('#/driller'); await sleep(150);
  ok(!screenText().includes('Lesson drills'), 'the Drill tab no longer lists the lesson drills');
  // Today: Recents
  await go('#/home'); await sleep(120);
  ok(screenText().includes('Recents') && !$$('#screen .section-label').some(e => e.textContent.indexOf('Reviewers') === 0), 'Today shows Recents (the reviewer list moved to Review)');
  const rec = $$('#screen .group').find(g => g.previousSibling && /Recents/.test(g.previousSibling.textContent));
  const recRows = Array.from(rec.querySelectorAll('.group-row'));
  ok(recRows[0].textContent.includes(openedTitle) && recRows[0].textContent.includes('Reviewer'), 'the newest entry in Recents is the reviewer just read');
  ok(recRows.some(r => r.textContent.includes('Lesson drill')), 'Recents also holds the lesson drill opened before it');
  recRows[0].click(); await sleep(150);
  ok(w.location.hash.indexOf('#/article') === 0, 'a Recents entry opens what it names');
  w.history.back(); await sleep(80);
  ok(w.location.hash === '#/home', 'Back from a Recents entry returns to Today');
  // a review set opened from Recents goes straight into the set
  await go('#/cards'); await sleep(80);
  const setBtn = $$('#screen .setlist2 .set-row2 .set-open')[1];
  if (setBtn) {
    const setName = setBtn.querySelector('.title').textContent;
    setBtn.click(); await sleep(150);
    const inSession = w.location.hash.indexOf('#/cards/session') === 0;
    await go('#/home'); await sleep(120);
    const r0 = $$('#screen .group-row').find(r => r.textContent.includes('Review set') && r.textContent.includes(setName));
    ok(!!r0, 'a review set that was opened shows in Recents');
    if (r0 && inSession) { r0.click(); await sleep(200); ok(w.location.hash.indexOf('#/cards/session') === 0, 'the Recents entry of a review set opens its session (' + w.location.hash + ')');
      w.history.back(); await sleep(150);
      ok(w.location.hash === '#/home', 'Back from that session returns to Today (' + w.location.hash + ')'); }
  }
  await go('#/cards?open=no-such-set'); await sleep(150);
  ok(w.location.hash === '#/cards' && screenText().includes('Review sets'), 'a Recents entry of a deleted set falls back to the Cards tab');
  await go('#/home'); await sleep(60);
  // Settings: one section for updates and uploads, exports folded away
  await go('#/settings'); await sleep(80);
  const sl = $$('#screen .section-label').map(e => e.textContent);
  ok(sl.join('|') === 'Updates and uploads|Appearance|Cards|Files and backups', 'Settings has four sections (' + sl.join('|') + ')');
  ok(screenText().includes('Your edits and card marks') && !screenText().includes('Sync to GitHub'), 'uploads sit under the same heading as updates');
  const fold = $('#screen details.flush');
  ok(fold && !fold.open && fold.textContent.includes('Export progress') && fold.textContent.includes('Reset all study progress'), 'import, exports and reset are folded away');
  await go('#/home'); await sleep(40);

  // ================= reviewer section, drills and the calculator =================
  const E = w.QBDrill.evaluate;
  ok(Math.abs(E('(1200−800)÷2000') - 0.2) < 1e-12, 'keypad expression evaluates (x2 = 0.2)');
  ok(Math.abs(E('300×10^0.2857') - 579.2) < 0.1, 'powers evaluate (T2s)');
  ok(Math.abs(E('2(3+4)') - 14) < 1e-12 && Math.abs(E('−2^2') + 4) < 1e-12, 'implicit multiplication and unary minus');
  ok(Math.abs(E('1.5E3÷√(9)') - 500) < 1e-9 && Math.abs(E('ln(1)')) < 1e-12, 'E-notation, square root and ln');
  ok(isNaN(E('3++')) && isNaN(E('')), 'a broken expression is not a number');
  ok(Math.abs(E('(2+3') - 5) < 1e-12, 'a missing closing bracket at the end is forgiven');
  const G = w.QBDrill.grade;
  ok(G(0.2033, { value: 0.2, tol: 0.02 }) === 'ok' && G(0.25, { value: 0.2, tol: 0.01 }) === 'no', 'grading uses a relative tolerance');
  ok(G(0.1184, { value: 11.84, unit: '%', tol: 0.01 }) === 'ok', 'a percentage typed as a fraction is accepted');
  ok(G(71.94, { value: 71944.9, unit: 'kW', tol: 0.01 }) === 'unit', 'MW typed for kW is flagged as a unit slip');
  ok(G(4, { value: 4, int: true }) === 'ok' && G(3.99, { value: 4, int: true }) === 'no', 'counts (wells) must be whole');

  await go('#/primers'); await sleep(80);
  ok(screenText().includes('Lesson Reviewers'), 'the Library opens with the Lesson Reviewers section');
  const revYears = $$('#screen .lib-rev-year');
  ok(revYears.length >= 2, `lesson reviewer year dropdowns are listed (${revYears.length})`);
  revYears.forEach(d => { d.open = true; });
  const revAccs = $$('#screen .lib-reviewers-section .acc-head');
  ok(revAccs.length >= 2, `lesson reviewer subject dropdowns are listed (${revAccs.length})`);
  revAccs.forEach(a => a.click()); await sleep(40);
  const revRows = $$('#screen .rev-row');
  ok(revRows.length >= 3, `library pack rows are listed (${revRows.length})`);
  const geoRow = revRows.find(r => r.textContent.includes('Geothermal Power Plants') && r.querySelector('.capsule'));
  ok(!!geoRow, 'the geothermal pack has a Formulas button');
  geoRow.querySelector('.rev-open').click(); await sleep(80);
  ok(w.location.hash.includes('#/article'), 'a library pack opens in the reader');
  ok($$('#screen .katex-error').length === 0, 'reviewer maths renders cleanly');

  // Regression: renderMarkdown keeps prose paragraphs with inline math intact, only promoting standalone math paragraphs
  {
    const proseEl = w.QBUI.renderMarkdown('A penstock with $f_D = 0.02$. Find the velocity.');
    ok(proseEl.textContent.includes('A penstock with') && proseEl.textContent.includes('Find the velocity.'), 'renderMarkdown preserves prose around inline math');
    const eqEl = w.QBUI.renderMarkdown('$v = Q/A$');
    ok(!!eqEl.querySelector('.math-block-eq'), 'renderMarkdown promotes standalone equation paragraphs');
  }

  // Regression: tab unwind from deep #/q back to #/cards renders #/cards cleanly (not blank)
  {
    const firstQ = w.QBStore.state.questions[0];
    if (firstQ) {
      await go('#/home'); await sleep(40);
      await go('#/cards'); await sleep(60);
      await go('#/q?id=' + encodeURIComponent(firstQ.id)); await sleep(60);
      w.QBUI.tab('#/cards'); await sleep(120);
      ok(w.location.hash === '#/cards' && $('#screenTitle').textContent === 'Cards' && $('#screen').children.length > 0,
        'switching back to Cards tab from a deep question view renders Cards cleanly');
    }
  }
  // the standalone formula sheet was folded into the 9.11 pack's Appendix A (2026-11-25)
  for (const t of ['Combined Cycle Power Plant - Reviewer', 'Geothermal Power Plants']) {
    const n = w.QBStore.state.primers.find(x => x.title === t);
    await go(w.QBUI.noteHref(n)); await sleep(80);
    ok(!!n && $$('#screen .katex-error').length === 0 && $$('#screen span[style*="#cc0000"]').length === 0, t + ' renders without maths errors');
  }

  await go('#/drill?id=geothermal'); await sleep(150);
  ok(screenText().includes('Geothermal Power Plant drill') && $$('#screen .group-row.nav').length >= 7, 'drill home lists its sections');
  $$('#screen .group-row.nav')[1].click(); await sleep(150);      // Flash, turbine and power
  ok(w.location.hash.includes('drill/run') && !!$('.keypad'), 'a section opens with the keypad');
  ok(!!$$('.keypad .key').find(x => x.getAttribute('data-k') === '/') && !!$$('.keypad .key').find(x => x.getAttribute('data-k') === '÷'), 'keypad has separate fraction (/) and division (÷) keys');
  ok(Math.abs(E('9/2') - 4.5) < 1e-12 && Math.abs(E('9÷2') - 4.5) < 1e-12, 'both fraction (/) and division (÷) evaluate accurately');
  ok(w.document.body.getAttribute('data-route') === 'drill/run', 'the runner route is flagged so the tab bar steps aside for the keypad');
  const key = k => { const b = $$('.keypad .key').find(x => x.getAttribute('data-k') === k); b.click(); };
  const typeExpr = str => { for (const ch of str) key(ch); };
  const btn = t => $$('.keypad .btn').find(b => b.textContent === t);
  typeExpr('(1200−800)÷2000');
  ok($('.f-prev').textContent.includes('0.2'), 'the field previews the value as you type');
  btn('Check').click(); await sleep(30);
  ok($('.drill-feedback').classList.contains('good'), 'a right answer is marked correct');
  btn('Next question').click(); await sleep(30);
  typeExpr('99'); btn('Check').click(); await sleep(30);
  ok($('.drill-feedback').classList.contains('bad') && $('.f-box').classList.contains('no'), 'a wrong answer is marked and can be fixed');
  btn('Check').click(); await sleep(30);
  ok(!!btn('Show answer'), 'after two misses the answer can be shown');
  btn('Show answer').click(); await sleep(30);
  ok($('.f-box').classList.contains('shown') && !!$('.drill-work'), 'showing the answer fills it in with the working');
  const prog = await new Promise(r => w.QBDB.get('kv', 'drillProgress').then(r));
  ok(prog && prog.geothermal && prog.geothermal.G1 && prog.geothermal.G1.ok === true, 'progress is stored per question');

  // a multi-step lesson problem
  await go('#/drill?id=combined-cycle'); await sleep(150);
  const secRows = $$('#screen .group-row.nav');
  secRows.find(r => r.textContent.includes('Lesson problems')).click(); await sleep(150);
  ok(screenText().includes('Step 1 of'), 'lesson problems run step by step');
  ok(!!$('.drill-given'), 'the given table values are shown with the problem');
  // recall cards
  await go('#/drill?id=combined-cycle'); await sleep(150);
  $$('#screen .group-row.nav')[0].click(); await sleep(150);
  ok(screenText().includes('Show answer') && !$('.keypad'), 'formula recall cards reveal instead of using the keypad');

  // every drill answer is a finite number or a non-empty expression (evaluated by drill.js), with a label
  const D = JSON.parse(fs.readFileSync(path.join(ROOT, 'data', 'drills.json'), 'utf8')).drills;
  let nAns = 0, bad = 0;
  D.forEach(d => d.sections.forEach(s => s.items.forEach(it => (it.parts || []).forEach(p => p.answers.forEach(a => { nAns++; if (!((typeof a.value === 'number' && isFinite(a.value)) || (typeof a.value === 'string' && a.value.trim())) || !a.label) bad++; })))));
  ok(nAns > 100 && bad === 0, `all ${nAns} drill answers are well-formed`);
  await go('#/review'); await sleep(120);
  ok($$('#screen .rev-row').length > 0, 'the Review tab shows the reviewers');

  // ================= Drill screen (edit list batch C, 2026-11-15) =================
  ok(Math.abs(E('sin(30)') - 0.5) < 1e-12 && Math.abs(E('2cos(60)') - 1) < 1e-12, 'sin and cos work in degrees');
  {
    const spec = { id: 'v1', vars: { a: { min: 10, max: 20, step: 5 } }, stem: '{{a}}', parts: [{ ask: '', answers: [{ label: 'a', value: 'a' }] }] };
    const vals = new Set(); for (let i = 0; i < 300; i++) vals.add(+w.QBDrill.instantiate(spec).stem);
    ok(vals.size > 3 && [...vals].every(v => Number.isInteger(v) && v >= 10 && v <= 20), 'a short range gets more values, whole and inside the range (' + [...vals].sort((a, b) => a - b).join(',') + ')');
    const ex = JSON.parse(JSON.stringify(spec)); ex.id = 'v2'; ex.vars.a.exact = true;
    const v2 = new Set(); for (let i = 0; i < 300; i++) v2.add(+w.QBDrill.instantiate(ex).stem);
    ok(v2.size === 3, 'a range marked exact keeps its own values');
    const two = { id: 'v3', vars: { a: { pick: [1, 2] } }, stem: '{{a}}', parts: [{ ask: '', answers: [{ label: 'a', value: 'a' }] }] };
    let same = 0, last = null; for (let i = 0; i < 50; i++) { const s = w.QBDrill.instantiate(two).stem; if (s === last) same++; last = s; }
    ok(same === 0, 'the same numbers never come up twice in a row');
  }
  await go('#/driller'); await sleep(250);
  ok(!!$('#screen .set-head .new-set'), 'New set sits in the Sets heading');
  const tabSubj = $$('#screen .drill-topics details.fold-subject');
  const subjNames = tabSubj.map(d => d.querySelector('summary .grow').textContent);
  ok(tabSubj.length > 0 && tabSubj.every(d => !d.open), 'topic subjects fold and start closed (' + tabSubj.length + ')');
  ok(!subjNames.some(n => ['Machine Design', 'Power Plant Engineering', 'Units and Dimensions'].includes(n)) && subjNames.includes('Machine Design 1'),
    'no separate Machine Design / Power Plant / Units block: written topics sit under their subjects (' + subjNames.join(', ') + ')');
  $('#screen .new-set').click(); await sleep(250);
  ok(w.location.hash.includes('driller/set') && !!$('#screen .sticky-cta.set-save'), 'the set editor keeps Save in a bar at the bottom of the screen');
  ok($$('#screen .level-seg button').length === 4, 'the four levels are one segmented control');
  const cntIn = $('#screen .count-in');
  cntIn.value = '45'; cntIn.dispatchEvent(new w.Event('change')); await sleep(20);
  ok(cntIn.value === '45', 'any number of problems a round can be typed (45, no cap at 20)');
  const easyRows = $$('#screen .pick-topics .pick-topic');
  ok(easyRows.length > 0 && easyRows.every(r => !r.classList.contains('dim')), 'at Easy only topics with Easy problems are listed (' + easyRows.length + ')');
  ok(/not listed/.test($('#screen .footnote').textContent), 'a note says how many topics are left out at this level');
  easyRows[0].querySelector('.pick-main').click(); await sleep(40);
  ok(/^1 topic/.test($('#screen .set-status').textContent) && !$$('#screen .set-save .btn').some(b => b.disabled), 'picking a topic enables Save (' + $('#screen .set-status').textContent + ')');
  $$('#screen .level-seg button').find(b => b.textContent === 'Difficult').click(); await sleep(80);
  let tg = $('#screen .pick-topics .sub-toggle');
  ok(!!tg, 'at Difficult, bank topics with subtopics can be opened');
  if (tg) {
    tg.click(); await sleep(60);
    const subRow = $('#screen .pick-sub');
    ok(!!subRow, 'the subtopics are listed under their topic');
    if (subRow) { subRow.click(); await sleep(60); ok(/^2 topics/.test($('#screen .set-status').textContent), 'a single subtopic can be picked (' + $('#screen .set-status').textContent + ')'); }
  }
  const findIn = $('#screen .topic-find');
  findIn.value = 'spring'; findIn.dispatchEvent(new w.Event('input')); await sleep(250);
  const fRows = $$('#screen .pick-topics .pick-topic');
  ok(fRows.length > 0 && fRows.every(r => /spring/i.test(r.textContent + r.closest('details').querySelector('summary').textContent) || r.classList.contains('picked') || r.classList.contains('part')),
    'Find narrows the topics to the ones that match (' + fRows.length + ')');
  findIn.value = ''; findIn.dispatchEvent(new w.Event('input')); await sleep(250);
  $$('#screen .level-seg button').find(b => b.textContent === 'Easy').click(); await sleep(80);
  $$('#screen .set-save .btn').find(b => b.textContent === 'Save and start').click(); await sleep(300);
  const savedSets = await new Promise(r => w.QBDB.get('kv', 'drillSets').then(r));
  ok(savedSets && savedSets.some(s => s.count === 45), 'the set is saved with 45 problems a round');
  ok(w.location.hash.includes('driller/run') && !!$('.keypad'), 'Save and start opens the round with the keypad');
  ok($$('.keypad .pad-row.fx-row .key').map(b => b.getAttribute('data-k')).join(' ') === 'sin( cos( tan( log( ln(', 'the keypad has a function row (sin, cos, tan, log, ln)');
  ok(!!$$('.keypad .key').find(b => b.getAttribute('data-k') === '^2') && !!$$('.keypad .key').find(b => b.getAttribute('data-k') === 'E' && b.textContent === '×10ⁿ'), 'x² and ×10ⁿ keys are on the keypad');
  $('#screen .f-list:not(.scratch-list) .f-box').click(); await sleep(20);
  key('clear'); key('2'); key('^'); key('3');
  ok(!!$('.f-box.focus .ch.sup') && !!$('.f-box.focus .ch.ghost') && /= 8/.test($('.f-row .f-box.focus').parentNode.querySelector('.f-prev').textContent), 'a power shows raised in the answer box (2^3 = 8)');
  key('clear'); key('√('); key('9');
  ok(!!$('.f-box.focus .ch.rad'), 'a square root shows under a bar');
  key('clear');
  const chip = t => $$('.keypad .pad-chip').find(b => b.textContent === t);
  chip('+ Scratch').click(); await sleep(20); chip('+ Scratch').click(); await sleep(20);
  const padLabels = () => $$('.scratch-list .f-row .f-label').map(e => e.textContent);
  ok(padLabels().join(',') === 'Pad 1,Pad 2', 'more than one scratch pad (' + padLabels().join(',') + ')');
  $('.scratch-list .pad-x').click(); await sleep(20);
  ok(padLabels().join(',') === 'Scratch', 'a scratch pad can be removed');
  const stemBefore = $('#screen .drill-stem').textContent;
  const rm = $('#screen .readmore-btn');
  ok(!!rm, 'the solving screen has a Read more button');
  if (rm) {
    rm.click(); await sleep(200);
    ok(w.location.hash.indexOf('#/article') === 0 || w.location.hash.indexOf('#/primer') === 0, 'Read more opens the reviewer or reading pack (' + w.location.hash.slice(0, 60) + ')');
    w.history.back(); await sleep(250);
    ok(w.location.hash.includes('driller/run') && $('#screen .drill-stem') && $('#screen .drill-stem').textContent === stemBefore, 'Back returns to the same problem with the same numbers');
  }
  // solving guide on Drill topic screen
  await go('#/driller/topic?id=md1-keys'); await sleep(150);
  const gBtn = $('#screen .topic-guide');
  ok(!!gBtn, 'topic screen shows Solving Guide button for md1-keys');
  if (gBtn) {
    gBtn.click(); await sleep(100);
    const sh = $('.sh.open');
    const sgCards = $$('.sh.open .sg-card');
    ok(!!sh && sgCards.length === 3 && $$('.sh.open .katex').length > 0, 'Solving Guide sheet opens with 3 pattern cards and KaTeX math');
    const cancelBtn = $('.sh.open .sh-cancel');
    if (cancelBtn) { cancelBtn.click(); await sleep(100); }
  }
  await go('#/driller'); await sleep(150);

  // ---------- card management ----------
  const FW = BANK.find(q => /flywheel/i.test(q.q) && q.subjectArea !== 'Machine Elements');
  await go('#/cardbrowser'); await sleep(40);
  await go('#/edit?id=' + encodeURIComponent(FW.id) + '&from=browser'); await sleep(40);
  const fuSel = $$('#screen .fu .fu-row select');
  ok(fuSel.length === 3 && $$('#screen .fu .fu-multi').length === 1 && fuSel[0].value === FW.subjectArea, 'editor shows Filed under pickers (3 selects + Sub-subtopics multi) with the current subject area');
  fuSel[0].value = 'Machine Elements'; fuSel[0].dispatchEvent(new w.Event('change')); await sleep(10);
  const tOpts = Array.from(fuSel[1].options).map(o => o.value).filter(v => v && v[0] !== '\u0000');
  ok(tOpts.length > 0 && tOpts.every(t => w.QBStore.topicsFor('Machine Elements').some(x => x.name === t)), 'topic picker offers the new area\'s topics only');
  fuSel[1].value = tOpts[0]; fuSel[1].dispatchEvent(new w.Event('change')); await sleep(10);
  $$('#screen .btn').find(b => b.textContent === 'Save').click();
  for (let i = 0; i < 20 && w.location.hash.indexOf('#/cardbrowser') !== 0; i++) await sleep(50);
  ok(w.QBStore.state.byId[FW.id].subjectArea === 'Machine Elements' && w.QBStore.state.byId[FW.id].topic === tOpts[0], 'saving moves the card to Machine Elements');
  ok(w.location.hash.indexOf('#/cardbrowser') === 0, 'editor returns to where it was opened from');
  ok(w.QBStore.state.edits.get(FW.id).original.subjectArea === FW.subjectArea, 'the edit remembers where the card was before');

  // browser: search, select, suspend
  const sIn = $('#screen input[type=search]');
  sIn.value = 'flywheel'; sIn.dispatchEvent(new w.Event('input')); await sleep(260);
  const nRows = $$('#screen .cb-row').length;
  ok(nRows > 3 && $$('#screen .cb-row .cb-q').some(e => /flywheel/i.test(e.textContent)), `browser search finds ${nRows} flywheel cards`);
  $('#screen .cb-selbtn').click(); await sleep(20);
  $$('#screen .cb-row')[0].click(); await sleep(20);
  $$('#screen .cb-row')[1].click(); await sleep(20);
  const picked = $$('#screen .cb-row.sel').map(r => r.getAttribute('data-id'));
  ok(picked.length === 2, 'two cards selected');
  $$('.cb-bar .cb-bar-btn').find(b => b.textContent === 'Suspend').click(); await sleep(60);
  ok(picked.every(id => w.QBUI.RT.srs.get(id) && w.QBUI.RT.srs.get(id).susp), 'bulk suspend marks both cards');
  ok(picked.every(id => w.QBSR.isHidden(w.QBUI.RT.srs.get(id))), 'suspended cards are kept out of review');
  // bulk move through the sheet
  $$('.cb-bar .cb-bar-btn').find(b => b.textContent === 'Move').click(); await sleep(30);
  const mvSel = $$('.sh .fu-row select');
  mvSel[0].value = 'Machine Elements'; mvSel[0].dispatchEvent(new w.Event('change')); await sleep(10);
  $$('.sh .sh-item').find(b => b.textContent.includes('Move')).click(); await sleep(80);
  ok(picked.every(id => w.QBStore.state.byId[id].subjectArea === 'Machine Elements'), 'bulk move refiles the selected cards');
  $('#screen .cb-selbtn').click(); await sleep(20);
  ok(!w.document.body.classList.contains('cb-selecting'), 'Done leaves selection mode');
  // flag filter
  await new Promise(r => w.QBCards.cardMenu(w.QBStore.state.byId[FW.id], {}) || r());
  $$('.sh .sh-item').find(b => b.textContent.includes('Flag card')).click(); await sleep(20);
  $$('.sh .sh-item').find(b => b.textContent.includes('Purple')).click(); await sleep(40);
  ok(w.QBCards.flagOf(FW.id) === 7, 'flag set from the card menu');
  await go('#/cardbrowser?filter=flagged'); await sleep(40);
  ok($$('#screen .cb-row').some(r => r.getAttribute('data-id') === FW.id), 'Flagged filter lists the flagged card');
  await w.QBStore.saveEdit(FW.id, { topic: 'My own topic', subtopic: 'My own sub', subsubtopic: 'Alpha; Beta' }, {});
  ok(w.QBStore.topicsFor('Machine Elements').some(t => t.name === 'My own topic' && t.subtopics.includes('My own sub')), 'a topic typed in with Other is offered in the pickers straight away');
  ok(w.QBStore.subsubtopicsFor('Machine Elements', 'My own topic', 'My own sub').includes('Alpha') &&
     w.QBStore.subsubtopicsFor('Machine Elements', 'My own topic', 'My own sub').includes('Beta'),
     'multi sub-subtopics typed on a card are offered in subsubtopicsFor straight away');
  ok(w.QBCards.parseQuery('ss:alpha').test(w.QBStore.state.byId[FW.id], Date.now()), 'ss: search term matches sub-subtopic');
  await w.QBStore.renameTag('subsubtopic', 'Machine Elements', 'My own topic', 'Alpha', 'Alpha2', 'My own sub');
  ok(w.QBStore.subsubtopicsOf(w.QBStore.state.byId[FW.id]).join('; ') === 'Alpha2; Beta', 'renaming one sub-subtopic preserves sibling sub-subtopics');
  await go('#/cardbrowser?filter=rotation'); await sleep(40);
  ok($$('#screen .cb-ov').length === 4, 'In rotation shows the due overview');
    ok(w.QBCards.parseDays('1-7').hi === 7 && w.QBCards.parseDays('x') === null, 'due-date input parses ranges');

  // ---------- batch D: card browser like Anki's ----------
  {
    const Q = w.QBStore.state.questions, now = Date.now();
    const cnt = s => { const p = w.QBCards.parseQuery(s); return Q.filter(q => p.test(q, now)).length; };
    const meN = Q.filter(q => q.subjectArea === 'Machine Elements').length;
    const meFw = Q.filter(q => q.subjectArea === 'Machine Elements' && /flywheel/i.test(q.q + ' ' + Object.values(q.choices || {}).join(' ') + ' ' + q.answerText + ' ' + q.topic + ' ' + q.subtopic)).length;
    ok(cnt('area:"machine elements"') >= meN && cnt('area:"machine elements" -flywheel') < cnt('area:"machine elements"'), 'search terms: area:"…" and -word narrow the list');
    ok(cnt('is:flagged') >= 1 && w.QBCards.parseQuery('flag:purple').test(w.QBStore.state.byId[FW.id], now) && w.QBCards.parseQuery('flag:7').test(w.QBStore.state.byId[FW.id], now), 'search terms: is:flagged, flag:purple and flag:7 find the flagged card');
    ok(cnt('type:problem') === Q.filter(q => w.QBStore.isProblemType(q.type)).length && cnt('type:mcq') > 0, 'search terms: type:problem and type:mcq');
    ok(cnt('prop:lapses>=0') === Q.length && cnt('prop:ivl>100000') === 0 && cnt('is:suspended') >= 2, 'search terms: prop: and is:suspended');
    ok(w.QBCards.parseQuery('is:banana prop:x').errors.length === 2, 'search terms that are not understood are reported');
    ok(cnt('"belt drive"') <= cnt('belt drive') && cnt('status:unchecked') === Q.filter(q => q.status === 'unchecked').length, 'quoted phrase and status: terms');
    void meFw;

    await go('#/cardbrowser?filter=all'); await sleep(60);
    const sIn2 = $('#screen input[type=search]');
    sIn2.value = ''; sIn2.dispatchEvent(new w.Event('input')); await sleep(260);
    ok(!!$('#screen .cb-searchrow .cb-optbtn'), 'an Options button sits beside the search box');
    ok(!$('#screen .cb-select'), 'the subject and topic boxes moved into Options (less on the screen)');
    const openItem = async t => { const b = $$('.sh.open .sh-item').find(x => x.querySelector('.sh-label') && x.querySelector('.sh-label').textContent === t); if (b) b.click(); await sleep(40); return !!b; };
    $('#screen .cb-optbtn').click(); await sleep(40);
    const optLabels = $$('.sh.open .sh-item .sh-label').map(e => e.textContent);
    ok(['Saved searches', 'Subject area', 'Card type', 'Answer status', 'Flag colour', 'Source file', 'Find duplicates', 'Row shows', 'Search tips'].every(t => optLabels.includes(t)), 'Options lists the filters, columns, saved searches and tips (' + optLabels.length + ' items)');
    await openItem('Card type');
    $$('.sh.open .pk-row').find(r => r.querySelector('.pk-name').textContent === 'Problem solving').click(); await sleep(80);
    const pillT = $$('#screen .cb-pill .cb-pill-t').map(e => e.textContent);
    const rowsPS = $$('#screen .cb-row').map(r => w.QBStore.state.byId[r.getAttribute('data-id')]);
    ok(pillT.includes('Problem solving') && rowsPS.length > 0 && rowsPS.every(q => w.QBStore.isProblemType(q.type)), 'Card type filter shows only problem-solving cards, with a pill');
    ok($('#screen .cb-optn').textContent === '1', 'the Options button counts the filters in use');
    $('#screen .cb-pill[data-k=type]').click(); await sleep(80);
    ok(!$('#screen .cb-pill') && $('#screen .cb-optn').hidden, 'tapping a pill removes that filter');
    // subject area through Options, with counts and Find
    $('#screen .cb-optbtn').click(); await sleep(40);
    await openItem('Subject area');
    ok(!!$('.sh.open .cb-find') && $$('.sh.open .cb-pick-n').length > 5, 'subject area list has Find and card counts');
    const fi = $('.sh.open .cb-find'); fi.value = 'machine elem'; fi.dispatchEvent(new w.Event('input')); await sleep(10);
    $$('.sh.open .pk-row').find(r => r.querySelector('.pk-name').textContent === 'Machine Elements').click(); await sleep(100);
    ok($$('#screen .cb-row').length > 0 && $$('#screen .cb-row').every(r => w.QBStore.state.byId[r.getAttribute('data-id')].subjectArea === 'Machine Elements'), 'subject area filter from Options');
    // sort with direction
    const sortSel = $('#screen .cb-tools .sort-select');
    sortSel.value = 'az'; sortSel.dispatchEvent(new w.Event('change')); await sleep(100);
    const firstAsc = $$('#screen .cb-row .cb-q').slice(0, 2).map(e => e.textContent);
    $('#screen .cb-dir').click(); await sleep(100);
    const firstDesc = $$('#screen .cb-row .cb-q').slice(0, 2).map(e => e.textContent);
    ok(w.QBUI.cmpText(firstAsc[0], firstAsc[1]) <= 0 && w.QBUI.cmpText(firstDesc[0], firstDesc[1]) >= 0 && firstAsc[0] !== firstDesc[0], 'sort runs either way with the direction button');
    $('#screen .cb-dir').click(); await sleep(60);
    ok(Array.from(sortSel.options).map(o => o.value).join() .includes('ivl,ease,reps,lapses'), 'sort offers interval, ease, reviews and lapses');
    sortSel.value = 'auto'; sortSel.dispatchEvent(new w.Event('change')); await sleep(60);
    // row column
    $('#screen .cb-optbtn').click(); await sleep(40);
    await openItem('Row shows');
    await openItem('Card type');
    ok($$('#screen .cb-row .cb-due').every(e => ['MCQ', 'Problem', 'Direct', '—'].includes(e.textContent)), 'each row can show the card type instead of the due date');
    $('#screen .cb-optbtn').click(); await sleep(40);
    await openItem('Row shows'); await openItem('Due');
    // saved search
    sIn2.value = 'flywheel'; sIn2.dispatchEvent(new w.Event('input')); await sleep(260);
    $('#screen .cb-optbtn').click(); await sleep(40);
    await openItem('Saved searches');
    const nm = $('.sh.open .pk-newrow input'); nm.value = 'Flywheels in ME';
    $('.sh.open .pk-newrow .pk-add').click(); await sleep(60);
    const savedKv = await w.QBDB.get('kv', 'cbSaved');
    ok(Array.isArray(savedKv) && savedKv.some(s => s.name === 'Flywheels in ME' && s.query === 'flywheel' && s.f.area === 'Machine Elements'), 'a search is saved with its filters');
    w.QBCards.closeSheet(); await sleep(30);
    await go('#/cards'); await sleep(120);
    const savedRow = $$('#screen .group-row.nav').find(r => r.textContent.includes('Flywheels in ME'));
    ok(!!savedRow, 'saved searches are listed on the Cards screen');
    $('#screen .cb-optbtn') ; // no-op
    // reset the browser state, then open the saved search
    await go('#/cardbrowser?filter=all'); await sleep(60);
    $('#screen .cb-optbtn').click(); await sleep(40);
    if (!(await openItem('Clear all filters'))) w.QBCards.closeSheet();
    await go('#/cards'); await sleep(120);
    if (savedRow) { $$('#screen .group-row.nav').find(r => r.textContent.includes('Flywheels in ME')).click(); await sleep(150); }
    ok($('#screen input[type=search]').value === 'flywheel' && $$('#screen .cb-pill-t').some(e => e.textContent === 'Machine Elements'), 'opening a saved search brings back its search line and filters');
    // duplicates
    $('#screen .cb-pill[data-k=area]').click(); await sleep(60);
    const sIn3 = $('#screen input[type=search]'); sIn3.value = ''; sIn3.dispatchEvent(new w.Event('input')); await sleep(260);
    $('#screen .cb-optbtn').click(); await sleep(40);
    await openItem('Find duplicates'); await sleep(200);
    const dk = id => (w.QBStore.state.byId[id].q || '').toLowerCase().replace(/<[^>]+>/g, ' ').replace(/[^a-z0-9]+/g, ' ').trim();
    const dRows = $$('#screen .cb-row').map(r => r.getAttribute('data-id'));
    ok(dRows.length >= 2 && dk(dRows[0]) === dk(dRows[1]), 'Find duplicates lists cards with the same question side by side (' + $('#screen .cb-count').textContent + ')');
    $('#screen .cb-pill[data-k=dupes]').click(); await sleep(200);
    // bulk card type and find and replace
    sIn3.value = 'flywheel'; sIn3.dispatchEvent(new w.Event('input')); await sleep(260);
    $('#screen .cb-selbtn').click(); await sleep(20);
    const tgt = $$('#screen .cb-row').map(r => r.getAttribute('data-id')).find(id => id !== FW.id && !picked.includes(id) && /flywheel/i.test(w.QBStore.state.byId[id].q) && !w.QBStore.isProblemType(w.QBStore.state.byId[id].type));
    $$('#screen .cb-row').find(r => r.getAttribute('data-id') === tgt).click(); await sleep(20);
    $$('.cb-bar .cb-bar-btn').find(b => b.textContent === 'More').click(); await sleep(40);
    await openItem('Card type…'); await openItem('Problem solving'); await sleep(100);
    ok(w.QBStore.state.byId[tgt].type === 'Problem solving' && w.QBStore.state.edits.get(tgt).fields.type === 'Problem solving', 'bulk Card type changes the selected card and records an edit for the workbook');
    const plan = w.QBCards.replacePlan([tgt], 'flywheel', 'FLYWHEELX', 'q', false);
    ok(plan.length === 1 && /FLYWHEELX/.test(plan[0].fields.q) && !/flywheel/i.test(plan[0].fields.q.replace(/FLYWHEELX/g, '')), 'find and replace plans the change, ignoring capitals');
    $$('.cb-bar .cb-bar-btn').find(b => b.textContent === 'More').click(); await sleep(40);
    await openItem('Find and replace…');
    const frIns = $$('.sh.open .cb-fr input[type=text]');
    frIns[0].value = 'flywheel'; frIns[0].dispatchEvent(new w.Event('input'));
    frIns[1].value = 'FLYWHEELX'; frIns[1].dispatchEvent(new w.Event('input')); await sleep(10);
    ok(/Changes 1 of 1/.test($('.sh.open .cb-fr-n').textContent), 'find and replace says how many cards it will change');
    await openItem('Replace'); await sleep(120);
    ok(/FLYWHEELX/.test(w.QBStore.state.byId[tgt].q) && 'q' in w.QBStore.state.edits.get(tgt).fields, 'find and replace edits the question and records it for the workbook');
    $('#screen .cb-selbtn').click(); await sleep(20);
    await w.QBStore.revertEdit(tgt);
    // card menu from the browser offers Preview
    $$('#screen .cb-row')[0].click(); await sleep(40);
    ok($$('.sh.open .sh-item .sh-label').some(e => e.textContent === 'Preview card'), 'the card menu in the browser offers Preview card');
    w.QBCards.closeSheet(); await sleep(30);
    sIn3.value = ''; sIn3.dispatchEvent(new w.Event('input')); await sleep(260);
    // card type dropdown on the front of the card
    const tc = Q.find(q => q.type === 'Theory' && q.kind === 'mcq' && !w.QBStore.state.edits.has(q.id));
    await go('#/q?id=' + encodeURIComponent(tc.id)); await sleep(80);
    const tt = $('#screen .tagrow .tag-type');
    ok(!!tt && tt.textContent.includes('MCQ'), 'the front of the card shows its type (MCQ) as a dropdown');
    tt.click(); await sleep(40);
    await openItem('Problem solving'); await sleep(150);
    ok(w.QBStore.state.byId[tc.id].type === 'Problem solving' && $('#screen .tagrow .tag-type').textContent.includes('Problem solving'), 'choosing Problem solving on the card front changes the card type');
    await w.QBStore.revertEdit(tc.id);
  }

  // sync payload and upload (GitHub mocked)
  const pl = w.QBSync.payloads();
  const ed = pl.find(p => p.path === 'sync/phone-edits.json').body;
  ok(ed.edits[FW.id] && ed.cards[picked[0]].suspended && ed.cards[FW.id].flag === 7, 'sync payload carries edits, suspensions and flags');
  const calls = [];
  w.fetch = (url, o) => { calls.push([o.method, url, o.body ? JSON.parse(o.body) : null]);
    return Promise.resolve(o.method === 'GET' ? { ok: false, status: 404 } : { ok: true, status: 201 }); };
  await w.QBSync.setConfig('me', 'qbank', 'tok');
  const sent = await w.QBSync.upload({ quiet: true });
  ok(sent === 2 && calls.filter(c => c[0] === 'PUT').length === 2, 'upload sends both sync files');
  const putEd = calls.find(c => c[0] === 'PUT' && c[1].includes('phone-edits'));
  ok(JSON.parse(Buffer.from(putEd[2].content, 'base64').toString('utf8')).edits[FW.id], 'uploaded file decodes to the edits');
  calls.length = 0;
  ok(await w.QBSync.upload({ quiet: true }) === 0 && calls.length === 0, 'nothing is sent when nothing changed');

  console.log(fail ? `\n${fail} FAILURES` : '\nALL UI TESTS PASSED');
  process.exit(fail ? 1 : 0);
})().catch(e => { console.error('TEST CRASH:', e); process.exit(1); });
