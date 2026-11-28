#!/usr/bin/env node
/* Check a lesson drill file (.drill.json) with the app's own drill engine.
 *
 *   node drill_check.js <file.drill.json> [more files] [--draws 300]
 *
 * Loads QBank App/web/js/drill.js (the code the phone runs), then for every
 * numeric item draws fresh numbers N times through QBDrill.instantiate and
 * fails if a value is not a finite number, an "ensure" rule can never be met,
 * or a {{placeholder}} is left in the text. Also checks the file's shape:
 * id, title, subject, sections, unique item ids, recall items with ask/reveal.
 * Exit 1 on any error.
 */
'use strict';
const fs = require('fs'), path = require('path'), vm = require('vm');

const args = process.argv.slice(2);
let draws = 300;
const files = [];
for (let i = 0; i < args.length; i++) {
  if (args[i] === '--draws') draws = parseInt(args[++i], 10);
  else files.push(args[i]);
}
if (!files.length) { console.log('usage: node drill_check.js <file.drill.json> [--draws 300]'); process.exit(2); }

// skills/reviewer-builder/scripts -> QBank App/web/js/drill.js
const DRILL_JS = path.join(__dirname, '..', '..', '..', 'web', 'js', 'drill.js');
const noop = () => {};
const ctx = {
  console, Math, JSON, Date, isFinite, isNaN, parseFloat, parseInt,
  QBUI: new Proxy({}, { get: () => noop }),   // screen code is never run here
  document: { body: { contains: () => false } }, window: {},
  setTimeout: noop, clearTimeout: noop, setInterval: noop, clearInterval: noop,
};
vm.createContext(ctx);
vm.runInContext(fs.readFileSync(DRILL_JS, 'utf8') + '\n;this.QBDrill = QBDrill;', ctx);
const QB = ctx.QBDrill;

let bad = 0;
function err(f, m) { console.log('  ERROR ' + m); bad++; }

for (const f of files) {
  console.log('== ' + path.basename(f));
  let d;
  try { d = JSON.parse(fs.readFileSync(f, 'utf8')); } catch (e) { err(f, 'not valid JSON: ' + e.message); continue; }
  for (const k of ['id', 'title', 'subject', 'sections']) if (!d[k]) err(f, 'missing "' + k + '"');
  if (path.basename(f) !== d.id + '.drill.json') err(f, 'file name should be ' + d.id + '.drill.json');
  const seen = new Set();
  let nItems = 0, nNum = 0;
  for (const s of d.sections || []) {
    if (!s.title || !Array.isArray(s.items)) { err(f, 'section without title or items'); continue; }
    for (const it of s.items) {
      nItems++;
      if (!it.id) { err(f, 'item without id in "' + s.title + '"'); continue; }
      if (seen.has(it.id)) err(f, 'duplicate item id ' + it.id);
      seen.add(it.id);
      if (it.type === 'recall') {
        if (!it.ask || !it.reveal) err(f, it.id + ': recall item needs ask and reveal');
        continue;
      }
      if (it.type !== 'numeric') { err(f, it.id + ': unknown type ' + it.type); continue; }
      nNum++;
      if (!Array.isArray(it.parts) || !it.parts.length) { err(f, it.id + ': numeric item without parts'); continue; }
      const n = it.vars ? draws : 1;
      for (let k = 0; k < n; k++) {
        let x;
        try { x = QB.instantiate(it); } catch (e) { err(f, it.id + ': instantiate failed: ' + e.message); break; }
        if (!x) { err(f, it.id + ': formulas give no number, or the "ensure" rules are never met in 200 tries'); break; }
        const text = JSON.stringify([x.stem, x.given, x.parts.map(p => [p.ask, p.hint, p.work])]);
        if (/\{\{/.test(text)) { err(f, it.id + ': unresolved {{placeholder}} after drawing numbers'); break; }
        let broke = false;
        for (const p of x.parts) for (const a of p.answers || []) {
          const v = typeof a.value === 'number' ? a.value : parseFloat(a.value);
          if (!isFinite(v)) { err(f, it.id + ': answer ' + a.label + ' is not a finite number (' + a.value + ')'); broke = true; }
        }
        if (broke) break;
      }
    }
  }
  console.log('  ' + nItems + ' items (' + nNum + ' numeric), ' + draws + ' draws each for items with fresh numbers');
}
console.log(bad ? bad + ' error(s)' : 'all good');
process.exit(bad ? 1 : 0);
