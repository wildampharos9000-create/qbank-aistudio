/* Download what the phone uploaded to GitHub into "QBank App/sync/":
 *   phone-edits.json     card edits, flags, suspended cards, stars, notes
 *   phone-progress.json  the phone's review schedule (a backup; nothing on the PC reads it)
 * Uses update-config.json and publish-token.txt like publish.js.
 * Exit code 0 = downloaded, 3 = the phone has not uploaded anything yet.
 */
'use strict';
const fs = require('fs');
const path = require('path');
const https = require('https');

const APP = path.join(__dirname, '..');
const OUT = path.join(APP, 'sync');
let cfg = { owner: 'wildampharos9000-create', repo: 'qbank', branch: 'main' };
const cfgPath = path.join(APP, 'update-config.json');
if (fs.existsSync(cfgPath)) cfg = Object.assign(cfg, JSON.parse(fs.readFileSync(cfgPath, 'utf8')));
let token = process.env.GITHUB_TOKEN || '';
const tokPath = path.join(APP, 'publish-token.txt');
if (!token && fs.existsSync(tokPath)) token = fs.readFileSync(tokPath, 'utf8').trim();
if (!token) { console.error('No GitHub token in ' + tokPath); process.exit(1); }

function getRaw(p) {
  return new Promise((resolve, reject) => {
    https.get({
      hostname: 'api.github.com',
      path: '/repos/' + cfg.owner + '/' + cfg.repo + '/contents/' + p + '?ref=' + cfg.branch,
      headers: { 'Authorization': 'Bearer ' + token, 'User-Agent': 'qbank-sync', 'Accept': 'application/vnd.github.raw', 'X-GitHub-Api-Version': '2022-11-28' }
    }, res => {
      const chunks = [];
      res.on('data', c => chunks.push(c));
      res.on('end', () => resolve({ status: res.statusCode, body: Buffer.concat(chunks) }));
    }).on('error', reject);
  });
}

(async () => {
  fs.mkdirSync(OUT, { recursive: true });
  let got = 0;
  for (const f of ['phone-edits.json', 'phone-progress.json']) {
    const r = await getRaw('sync/' + f);
    if (r.status === 404) continue;
    if (r.status !== 200) throw new Error('Downloading sync/' + f + ' failed: HTTP ' + r.status);
    fs.writeFileSync(path.join(OUT, f), r.body);
    got++;
  }
  if (!got) { console.log('The phone has not uploaded anything yet.'); process.exit(3); }
  const e = JSON.parse(fs.readFileSync(path.join(OUT, 'phone-edits.json'), 'utf8'));
  const n = Object.keys(e.edits || {}).length;
  console.log('Phone: ' + n + ' edited card' + (n === 1 ? '' : 's') + ', ' + Object.keys(e.cards || {}).length +
    ' flagged/suspended, ' + (e.starred || []).length + ' starred.');
  process.exit(n ? 0 : 3);
})().catch(err => { console.error('SYNC FAILED: ' + err.message); process.exit(1); });
