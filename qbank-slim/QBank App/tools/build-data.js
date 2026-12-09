/* Build pipeline: workbooks + TOPIC OUTLINE.md + vault notes -> web/data/*.json
 * Run with:  node tools/build-data.js "<path to ME FILES V2>"
 * (In Cowork sessions Claude runs this; it also documents the data contract.)
 */
'use strict';
const fs = require('fs');
const path = require('path');
const parser = require('../web/js/parser.js');

const SRC = process.argv[2] || path.join(__dirname, '..', '..');
const OUT = path.join(__dirname, '..', 'web', 'data');
fs.mkdirSync(OUT, { recursive: true });

const MASTER = 'MASTER Question Bank.xlsx';
const WORKBOOKS = ['MATH Question Bank.xlsx', 'MD Question Bank.xlsx', 'PIPE Question Bank.xlsx'];

// ---------- 1. Questions ----------
// Prefer the consolidated master (Phase 2); the 3 originals are frozen backups.
// Fall back to the 3 workbooks if the master hasn't been built yet.
let allQ = [], allSheets = [];
const masterPath = path.join(SRC, MASTER);
if (fs.existsSync(masterPath)) {
  const res = parser.parseWorkbook(fs.readFileSync(masterPath), MASTER);
  allQ = res.questions;
  console.log(MASTER + ': ' + res.questions.length + ' questions (consolidated source of truth)');
} else {
  for (const wbName of WORKBOOKS) {
    const p = path.join(SRC, wbName);
    if (!fs.existsSync(p)) { console.error('MISSING WORKBOOK: ' + p); continue; }
    const res = parser.parseWorkbook(fs.readFileSync(p), wbName);
    allQ = allQ.concat(res.questions);
    console.log(wbName + ': ' + res.questions.length + ' questions in ' + res.sheets.length + ' sheets');
  }
}

// ---------- 2. Taxonomy from TOPIC OUTLINE.md ----------
// Format: ## semester / ### Course (n) / - **Topic** (n) /     - Subtopic (n) /         - Sub-subtopic (n)
function parseOutline(md) {
  const semesters = [];
  let sem = null, course = null, topic = null, sub = null;
  for (const line of md.split(/\r?\n/)) {
    // outline_sync marks entries it added with an HTML comment; it is not part of the name
    const raw = line.replace(/<!--.*?-->/g, '').replace(/\s+$/, '');
    let m;
    if ((m = raw.match(/^##\s+(?!#)(.+?)\s*$/))) {
      sem = { name: m[1], courses: [] }; semesters.push(sem); course = topic = sub = null;
    } else if ((m = raw.match(/^###\s+(.+?)\s*(?:\((\d+)\))?\s*$/))) {
      course = { name: m[1].trim(), count: +(m[2] || 0), topics: [] };
      if (sem) sem.courses.push(course); topic = sub = null;
    } else if ((m = raw.match(/^>\s*Group:\s*(MESL|PIPE|MDSP)\s*$/i))) {
      if (course) course.explicitGroup = m[1].toUpperCase();
    } else if ((m = raw.match(/^-\s+\*\*(.+?)\*\*\s*(?:\((\d+)\))?\s*$/))) {
      topic = { name: m[1].trim(), count: +(m[2] || 0), subtopics: [] };
      if (course) course.topics.push(topic); sub = null;
    } else if ((m = raw.match(/^ {2,6}-\s+(.+?)\s*(?:\((\d+)\))?\s*$/))) {
      sub = { name: m[1].trim(), count: +(m[2] || 0), subsubtopics: [] };
      if (topic) topic.subtopics.push(sub);
    } else if ((m = raw.match(/^ {7,}-\s+(.+?)\s*(?:\((\d+)\))?\s*$/))) {
      if (sub) sub.subsubtopics.push({ name: m[1].trim(), count: +(m[2] || 0) });
    }
  }
  return semesters;
}

let taxonomy = [];
const outlinePath = path.join(SRC, 'TOPIC OUTLINE.md');
if (fs.existsSync(outlinePath)) {
  taxonomy = parseOutline(fs.readFileSync(outlinePath, 'utf8'));
  const nCourses = taxonomy.reduce((a, s) => a + s.courses.length, 0);
  const nTopics = taxonomy.reduce((a, s) => a + s.courses.reduce((b, c) => b + c.topics.length, 0), 0);
  const nSubs = taxonomy.reduce((a, s) => a + s.courses.reduce((b, c) => b + c.topics.reduce((d, t) => d + t.subtopics.length, 0), 0), 0);
  const nSubSubs = taxonomy.reduce((a, s) => a + s.courses.reduce((b, c) => b + c.topics.reduce((d, t) => d + t.subtopics.reduce((e, st) => e + st.subsubtopics.length, 0), 0), 0), 0);
  console.log('Taxonomy: ' + taxonomy.length + ' semesters, ' + nCourses + ' courses, ' + nTopics + ' topics, ' + nSubs + ' subtopics, ' + nSubSubs + ' sub-subtopics');
} else console.error('MISSING: TOPIC OUTLINE.md');

// Assign each course a group (MATH/MD/PIPE) by majority vote of its topics' questions.
const topicGroup = {};
for (const q of allQ) {
  const k = q.topic.toLowerCase();
  (topicGroup[k] = topicGroup[k] || {})[q.group] = (topicGroup[k][q.group] || 0) + 1;
}
for (const s of taxonomy) for (const c of s.courses) {
  const votes = {};
  for (const t of c.topics) {
    const v = topicGroup[t.name.toLowerCase()];
    if (v) for (const g in v) votes[g] = (votes[g] || 0) + v[g];
  }
  c.group = c.explicitGroup || Object.keys(votes).sort((a, b) => votes[b] - votes[a])[0] || 'OTHER';
  delete c.explicitGroup;
}

// ---------- 2b. Subject Area per question + sheet list ----------
// Master rows already carry Subject Area; fill any gaps from the outline map so
// bank.json always has it (also covers the 3-file fallback path).
const topicArea = {};
for (const s of taxonomy) for (const c of s.courses) for (const t of c.topics) {
  const k = t.name.toLowerCase(); if (!(k in topicArea)) topicArea[k] = c.name;
}
for (const q of allQ) { if (!q.subjectArea) q.subjectArea = topicArea[(q.topic || '').toLowerCase()] || ''; }

// recompute the source sheet list from the questions (works for master + 3-file modes)
const sheetMap = {};
for (const q of allQ) {
  const key = q.group + '|' + q.sheet;
  (sheetMap[key] = sheetMap[key] || { name: q.sheet, group: q.group, count: 0 }).count++;
}
allSheets = Object.values(sheetMap);

// ---------- 3. Primers (wiki: QBank App/wiki/<Area>/<Topic>.md) ----------
// The in-app primer hub is the taxonomy-driven wiki. John's Obsidian vault is
// source material for writing articles but is NOT bundled (his decision 2026-07-17).
function collectMd(dir, base, out) {
  for (const e of fs.readdirSync(dir, { withFileTypes: true })) {
    const p = path.join(dir, e.name);
    if (e.isFile() && e.name.endsWith('.md')) {
      out.push({
        path: path.relative(base, p).split(path.sep).join('/'),
        title: e.name.replace(/\.md$/, ''),
        body: fs.readFileSync(p, 'utf8')
      });
    } else if (e.isDirectory() && !e.name.startsWith('.')) collectMd(p, base, out);
  }
}

let primers = [];
let attachments = [];
const wikiDir = path.join(__dirname, '..', 'wiki');
if (fs.existsSync(wikiDir)) {
  collectMd(wikiDir, wikiDir, primers);
  console.log('Wiki: ' + primers.length + ' articles');
  // bundle wiki images if an _attachments folder exists
  const attSrc = path.join(wikiDir, '_attachments');
  const attDir = path.join(OUT, 'attachments');
  fs.mkdirSync(attDir, { recursive: true });
  if (fs.existsSync(attSrc)) {
    for (const e of fs.readdirSync(attSrc)) {
      if (/\.(png|jpe?g|gif|webp|svg)$/i.test(e)) {
        fs.copyFileSync(path.join(attSrc, e), path.join(attDir, e));
        attachments.push(e);
      }
    }
  }
  // exclude the _attachments pseudo-folder from articles
  primers = primers.filter(n => !n.path.startsWith('_attachments/'));
} else {
  console.log('No wiki folder found; primers.json will be empty.');
}

// ---------- 3b. Reading packs (the primer format from 2026-10-07 on) ----------
// Every continuous reading pack in the Obsidian subject folders is bundled as a
// primer. A reading pack is a note whose frontmatter says "type: reading-pack";
// day-partitioned packs ("... Day ...", "... Night ...") and anything inside a
// folder whose name starts with "_" (e.g. _Superseded) are left out.
// Packs are filed under _packs/<subject>/ and listed under their subject area,
// which is the frontmatter "subject" field and must match a course name.
const PACK_ROOT = process.env.QB_PACKS || path.join(SRC, '..', 'READINGS');
// Reviewers written in the PIPE TUTOR project land in this folder (its delivery inbox).
// Every note in it is listed on the app's Review screen, next to the reviewers in the vault.
const TUTOR_ROOT = process.env.QB_TUTOR || path.join(SRC, '..', 'TUTORS', 'PIPE TUTOR');
// Reviewers, lesson drills (.drill.json) and their Markdown copies live outside the vault since
// 2026-11-24, in QBank App\study\<course>\, so the vault holds only reading material.
const STUDY_ROOT = process.env.QB_STUDY || path.join(__dirname, '..', 'study');
const IMG_RE = /\.(png|jpe?g|gif|webp|svg)$/i;
function parseFrontmatter(text) {
  if (!text.startsWith('---')) return { fm: {}, body: text };
  const end = text.indexOf('\n---', 3);
  if (end === -1) return { fm: {}, body: text };
  const fm = {};
  text.slice(3, end).split(/\r?\n/).forEach(line => {
    const m = line.match(/^([A-Za-z][\w-]*):\s*(.*)$/);
    if (m) fm[m[1]] = m[2].trim().replace(/^["']|["']$/g, '');
  });
  return { fm, body: text.slice(text.indexOf('\n', end + 1) + 1).replace(/^\s+/, '') };
}
function walkVault(dir, mdOut, imgOut) {
  for (const e of fs.readdirSync(dir, { withFileTypes: true })) {
    if (e.name.startsWith('.')) continue;
    const p = path.join(dir, e.name);
    if (e.isDirectory()) { if (!e.name.startsWith('_')) walkVault(p, mdOut, imgOut); }
    else if (e.name.endsWith('.md')) mdOut.push(p);
    else if (e.name.endsWith('.drill.json')) drillFiles.push(p);
    else if (IMG_RE.test(e.name)) { const k = e.name.toLowerCase(); if (!imgOut[k]) imgOut[k] = p; }
  }
}
let packCount = 0, reviewerCount = 0;
const drillFiles = [], drills = [];
const twDir = path.join(__dirname, '..', 'topic-web');
const orderMap = {};
try {
  const o = JSON.parse(fs.readFileSync(path.join(twDir, 'order.json'), 'utf8'));
  (o.order || []).forEach((name, idx) => { orderMap[name] = idx; });
} catch (e) { /* no topic-web order yet */ }
const primerRenames = [];
try {
  const rn = JSON.parse(fs.readFileSync(path.join(twDir, 'renames.json'), 'utf8'));
  (rn.renames || []).forEach(r => {
    const safe = (r.course || '').replace(/[\/:*?"<>|]/g, '-');
    if (safe && r.old && r.new) {
      primerRenames.push({ old: '_packs/' + safe + '/' + r.old + '.md',
                           new: '_packs/' + safe + '/' + r.new + '.md', title: r.new });
    }
  });
} catch (e) { /* no topic-web renames yet */ }
if (fs.existsSync(PACK_ROOT)) {
  const mds = [], vaultImgs = {}, wantImgs = {};
  walkVault(PACK_ROOT, mds, vaultImgs);
  if (fs.existsSync(STUDY_ROOT)) walkVault(STUDY_ROOT, mds, vaultImgs);
  const tutorSet = new Set();
  if (fs.existsSync(TUTOR_ROOT)) {
    const tmds = [];
    walkVault(TUTOR_ROOT, tmds, vaultImgs);
    tmds.forEach(p => { tutorSet.add(p); mds.push(p); });
  }
  const reviewerTitles = new Set();
  let tutorCount = 0;
  for (const p of mds) {
    const base = path.basename(p, '.md');
    const raw = fs.readFileSync(p, 'utf8').replace(/\r\n/g, '\n');
    const { fm, body } = parseFrontmatter(raw);
    const fromTutor = tutorSet.has(p);
    // tutor notes carry `area:`; instructions for the tutor itself are not study material
    if (fromTutor && (/Tutor Context/i.test(base) || fm.type === 'index')) continue;
    const subject = fm.subject || (fromTutor ? (fm.area || 'PIPE Tutor') : path.basename(path.dirname(p)));
    // Markdown copies of drills are for reading on the PC only
    if (!fromTutor && fm.type === 'drill-set') continue;
    const safeSubject = subject.replace(/[\/:*?"<>|]/g, '-');
    // REVIEWER: the short exam-focused notes. Anything typed "reviewer" or "formula-sheet".
    // Since 2026-11-24 reading packs sit straight in their course folder (no "Reading Packs"
    // subfolder) and reviewers in QBank App\study. Reviewers are listed at the top of the Library,
    // and may name a drill to go with them.
    if (fromTutor || fm.type === 'reviewer' || fm.type === 'formula-sheet') {
      // a tutor note already filed in the vault under the same name is listed once (the vault copy)
      if (reviewerTitles.has(base.toLowerCase())) continue;
      reviewerTitles.add(base.toLowerCase());
      if (fromTutor) tutorCount++;
      primers.push({
        path: '_reviewer/' + safeSubject + '/' + base + '.md',
        title: base, body: body, kind: 'reviewer', subject: subject, topic: fm.topic || '',
        lesson: fm.lesson || '', drill: fm.drill || '', mtime: Math.round(fs.statSync(p).mtimeMs)
      });
      reviewerCount++;
    } else {
      if (/\b(Day|Night)\b/i.test(base)) continue;
      if (fm.type !== 'reading-pack') continue;
      const num = (base.match(/^([MPD]\d+[A-Z]?(?:\.\d+)*)\s/) || base.match(/^(\d+(?:\.\d+)*)\s/) || [])[1] || '';
      const entry = {
        path: '_packs/' + safeSubject + '/' + base + '.md',
        title: base, body: body, kind: 'pack', subject: subject, topic: fm.topic || '', num: num
      };
      if (Object.prototype.hasOwnProperty.call(orderMap, base)) entry.order = orderMap[base];
      primers.push(entry);
      packCount++;
    }
    const re = /!\[\[([^\]|#]+)/g; let m;
    while ((m = re.exec(body))) {
      const k = m[1].trim().replace(/\\+$/, '').toLowerCase();
      if (vaultImgs[k]) wantImgs[k] = vaultImgs[k];
      else console.warn('  pack image not found in vault: ' + m[1] + ' (' + base + ')');
    }
  }
  // Figures: shrink to WebP into a cache (tools/pack_images.py, needs Python + Pillow);
  // if that is unavailable, the original files are bundled as they are.
  const cache = path.join(__dirname, '..', 'wiki', '_packimg');
  const attDir = path.join(OUT, 'attachments');
  fs.mkdirSync(attDir, { recursive: true });
  const names = Object.keys(wantImgs);
  const items = names.map(k => ({ src: wantImgs[k], out: k.replace(/\.[^.]+$/, '') + '.webp' }));
  let converted = false;
  if (items.length) {
    const man = path.join(cache, '_manifest.json');
    fs.mkdirSync(cache, { recursive: true });
    fs.writeFileSync(man, JSON.stringify(items));
    const cp = require('child_process');
    for (const py of ['python', 'python3', 'py']) {
      const r = cp.spawnSync(py, [path.join(__dirname, 'pack_images.py'), man, cache], { encoding: 'utf8' });
      if (r.status === 0) { process.stdout.write(r.stdout); converted = true; break; }
    }
  }
  names.forEach((k, i) => {
    const webp = path.join(cache, items[i].out);
    // a cached WebP that is at least as new as its source is used even when
    // Python/Pillow is missing on this machine
    if (fs.existsSync(webp) && fs.statSync(webp).mtimeMs >= fs.statSync(wantImgs[k]).mtimeMs) {
      fs.copyFileSync(webp, path.join(attDir, items[i].out));
      attachments.push({ name: path.basename(wantImgs[k]), file: items[i].out });
    } else {
      const b = path.basename(wantImgs[k]);
      fs.copyFileSync(wantImgs[k], path.join(attDir, b));
      attachments.push(b);
    }
  });
  const nWebp = attachments.filter(a => typeof a === 'object').length;
  // DRILLS: "<name>.drill.json" files next to the notes (interactive numeric practice)
  for (const p of drillFiles) {
    try {
      const d = JSON.parse(fs.readFileSync(p, 'utf8'));
      if (!d.id || !Array.isArray(d.sections)) throw new Error('needs "id" and "sections"');
      d.mtime = Math.round(fs.statSync(p).mtimeMs);
      drills.push(d);
    } catch (e) { console.warn('  skipped drill ' + p + ': ' + e.message); }
  }
  console.log('Reviewer notes: ' + reviewerCount + ' (' + tutorCount + ' from ' + TUTOR_ROOT + '); drills: ' + drills.length +
    ' (' + drills.reduce((a, d) => a + d.sections.reduce((b, s) => b + s.items.length, 0), 0) + ' items)');
  console.log('Reading packs: ' + packCount + ' from ' + PACK_ROOT + ', ' + names.length + ' figures (' + nWebp + ' as WebP)' + (converted ? '' : '; Python/Pillow not found, new figures copied as originals'));
} else {
  console.log('Reading pack folder not found (' + PACK_ROOT + '); no packs bundled.');
}

// ---------- 4. Write ----------
// The bank is written as one file per subject area plus a small index, so a single card
// edit re-uploads (and the phone re-downloads) only that subject's file, not all 16 MB.
// Each card keeps its place in the bank as "_i" so the app can restore the original order.
{
  const dir = path.join(OUT, 'bank');
  fs.rmSync(dir, { recursive: true, force: true });
  fs.mkdirSync(dir, { recursive: true });
  const by = {}, used = {};
  allQ.forEach((q, i) => {
    const key = q.subjectArea || '_Unfiled';
    if (!by[key]) {
      let slug = key.replace(/[^A-Za-z0-9]+/g, '-').replace(/^-|-$/g, '') || 'unfiled';
      while (used[slug.toLowerCase()]) slug += '-2';
      used[slug.toLowerCase()] = 1;
      by[key] = { file: slug + '.json', qs: [] };
    }
    by[key].qs.push(Object.assign({ _i: i }, q));
  });
  const parts = Object.keys(by).sort().map(k => {
    fs.writeFileSync(path.join(dir, by[k].file), JSON.stringify(by[k].qs));
    return { area: k, file: by[k].file, n: by[k].qs.length };
  });
  fs.writeFileSync(path.join(dir, 'index.json'), JSON.stringify({ count: allQ.length, parts: parts, sheets: allSheets }));
  try { fs.unlinkSync(path.join(OUT, 'bank.json')); } catch (e) { /* not there */ }
}
fs.writeFileSync(path.join(OUT, 'taxonomy.json'), JSON.stringify({ semesters: taxonomy }));
fs.writeFileSync(path.join(OUT, 'primers.json'), JSON.stringify({ notes: primers, attachments: attachments, renames: primerRenames }));
fs.writeFileSync(path.join(OUT, 'drills.json'), JSON.stringify({ drills: drills }));
// DRILL BANK: one file per topic in "QBank App\drillbank" (formula list and levelled problems
// for the Drill tab). A missing folder leaves the last drillbank.json alone.
{
  const dir = path.join(__dirname, '..', 'drillbank');
  if (fs.existsSync(dir)) {
    const topics = [];
    for (const f of fs.readdirSync(dir).filter(n => n.endsWith('.json')).sort()) {
      try {
        const t = JSON.parse(fs.readFileSync(path.join(dir, f), 'utf8'));
        if (!t.id || !Array.isArray(t.items)) throw new Error('needs "id" and "items"');
        topics.push(t);
      } catch (e) { console.warn('  skipped drill topic ' + f + ': ' + e.message); }
    }
    fs.writeFileSync(path.join(OUT, 'drillbank.json'), JSON.stringify({ topics: topics }));
    console.log('Drill topics: ' + topics.length + ' (' + topics.reduce((a, t) => a + t.items.length, 0) + ' problems)');
  }
}
fs.writeFileSync(path.join(OUT, 'meta.json'), JSON.stringify({
  built: new Date().toISOString(),
  questionCount: allQ.length,
  primerCount: primers.length,
  packCount: packCount,
  reviewerCount: reviewerCount,
  drillCount: drills.length,
  version: 1
}));
console.log('WROTE ' + allQ.length + ' questions, ' + primers.length + ' primers -> web/data/');
