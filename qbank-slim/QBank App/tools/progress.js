/* Runs one program and keeps the window alive while it works.
 *   node tools/progress.js --every 15 -- <program> [arguments...]
 * Everything the program prints is passed straight through. Whenever it has printed nothing for
 * --every seconds, one line is added:   ... still working (1 min 20 s)
 * The exit code is the program's own. */
'use strict';
const cp = require('child_process');
const args = process.argv.slice(2);
const cut = args.indexOf('--');
const opts = cut >= 0 ? args.slice(0, cut) : [];
const cmd = cut >= 0 ? args.slice(cut + 1) : args;
const ei = opts.indexOf('--every');
const every = Math.max(3, ei >= 0 ? Number(opts[ei + 1]) || 15 : 15) * 1000;
if (!cmd.length) { console.error('progress.js: nothing to run'); process.exit(2); }

const started = Date.now();
let last = Date.now(), atLineStart = true;
function took(ms) {
  const s = Math.floor(ms / 1000);
  return s >= 60 ? Math.floor(s / 60) + ' min ' + String(s % 60).padStart(2, '0') + ' s' : s + ' s';
}
function pass(chunk) {
  last = Date.now();
  if (chunk.length) atLineStart = chunk[chunk.length - 1] === 10;
  process.stdout.write(chunk);
}
const child = cp.spawn(cmd[0], cmd.slice(1), { stdio: ['inherit', 'pipe', 'pipe'], windowsHide: true });
child.stdout.on('data', pass);
child.stderr.on('data', pass);
const timer = setInterval(() => {
  if (Date.now() - last < every) return;
  last = Date.now();
  process.stdout.write((atLineStart ? '' : '\n') + '      ... still working (' + took(Date.now() - started) + ')\n');
  atLineStart = true;
}, 1000);
child.on('error', e => { clearInterval(timer); console.error('Could not start ' + cmd[0] + ': ' + e.message); process.exit(127); });
child.on('close', code => { clearInterval(timer); process.exit(code == null ? 1 : code); });
