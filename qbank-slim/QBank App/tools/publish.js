/* Publish the web app to GitHub so the phone can download it without a new APK.
 *
 *   node tools/publish.js                 build web/manifest.json and upload changed files
 *   node tools/publish.js --manifest-only only write web/manifest.json (the APK build uses this)
 *   node tools/publish.js --notes "text"  a short line shown on the phone with the update
 *
 * Settings come from update-config.json next to this folder ({"owner", "repo", "branch"}).
 * The token comes from the GITHUB_TOKEN environment variable or from publish-token.txt
 * (a fine-grained token with Contents: Read and write on the repository). Keep that file
 * private; it is never uploaded.
 *
 *   node tools/publish.js --app-only      upload only the app, not bank/ and notes/
 *
 * Repository layout
 *   app/manifest.json, app/www/...   the app the phone downloads
 *   bank/<Subject Area>.json         a readable copy of MASTER Question Bank.xlsx, one file per
 *                                    subject area (written here; the workbook stays the master)
 *   notes/...                        the Obsidian vault (READINGS folder): every .md note and
 *                                    the images the notes use; PDFs and other files stay on the PC
 *   sync/...                         written by the phone (edits, card marks, progress); never
 *                                    touched by this script
 * Only files whose contents changed are uploaded.
 */
'use strict';
const fs = require('fs');
const path = require('path');
const crypto = require('crypto');
const https = require('https');

const APP = path.join(__dirname, '..');
const WEB = path.join(APP, 'web');
const SHELL_MIN = 2;          // oldest Android shell that can run this web app
const args = process.argv.slice(2);
const manifestOnly = args.includes('--manifest-only');
const appOnly = args.includes('--app-only');
const notesIx = args.indexOf('--notes');
const notes = notesIx >= 0 ? (args[notesIx + 1] || '') : '';

// ---------- 1. manifest ----------
function walk(dir, rel, out) {
  for (const e of fs.readdirSync(dir, { withFileTypes: true })) {
    if (e.name.startsWith('.')) continue;
    const p = path.join(dir, e.name), r = rel ? rel + '/' + e.name : e.name;
    if (e.isDirectory()) walk(p, r, out);
    else if (r !== 'manifest.json') out.push(r);
  }
  return out;
}
function stamp(d) {
  const z = n => String(n).padStart(2, '0');
  return d.getFullYear() + z(d.getMonth() + 1) + z(d.getDate()) + '-' + z(d.getHours()) + z(d.getMinutes()) + z(d.getSeconds());
}
const sha1 = buf => crypto.createHash('sha1').update(buf).digest('hex');
const gitSha = buf => crypto.createHash('sha1').update('blob ' + buf.length + '\0').update(buf).digest('hex');

const files = walk(WEB, '', []).sort();
const manifest = { version: stamp(new Date()), built: new Date().toISOString(), minShell: SHELL_MIN, notes: notes, files: {} };
const contents = {};
for (const r of files) {
  const buf = fs.readFileSync(path.join(WEB, r));
  contents[r] = buf;
  manifest.files[r] = { sha: sha1(buf), size: buf.length };
}
const manBuf = Buffer.from(JSON.stringify(manifest, null, 1));
fs.writeFileSync(path.join(WEB, 'manifest.json'), manBuf);
console.log('Manifest ' + manifest.version + ': ' + files.length + ' files, ' +
  (files.reduce((a, r) => a + contents[r].length, 0) / 1048576).toFixed(1) + ' MB');
if (manifestOnly) process.exit(0);

// ---------- 2. bank/ and notes/ ----------
const content = {};   // repo path -> Buffer
function safeName(s) { return (s || '_Unfiled').replace(/[\\/:*?"<>|]/g, '-').trim() || '_Unfiled'; }
function collectBank() {
  const ixp = path.join(WEB, 'data', 'bank', 'index.json');
  if (!fs.existsSync(ixp)) return;
  const ix = JSON.parse(fs.readFileSync(ixp, 'utf8'));
  const all = [];
  ix.parts.forEach(p => JSON.parse(fs.readFileSync(path.join(WEB, 'data', 'bank', p.file), 'utf8')).forEach(q => all.push(q)));
  all.sort((a, b) => a._i - b._i);
  all.forEach(q => { delete q._i; });
  const bank = { questions: all };
  const by = {};
  (bank.questions || []).forEach(q => {
    const c = Object.assign({}, q);
    delete c.kind; delete c._hay;
    (by[safeName(q.subjectArea)] = by[safeName(q.subjectArea)] || []).push(c);
  });
  Object.keys(by).forEach(a => {
    // one card per line keeps GitHub's diffs readable
    const body = '[\n' + by[a].map(c => JSON.stringify(c)).join(',\n') + '\n]\n';
    content['bank/' + a + '.json'] = Buffer.from(body);
  });
  content['bank/README.md'] = Buffer.from('# Question bank (read-only copy)\n\n' +
    'Written by the PC from `MASTER Question Bank.xlsx`, one file per subject area, one card per line.\n' +
    'Do not edit these files: edit a card in the QBank app (it uploads to `sync/`) or in the workbook,\n' +
    'then run SYNC.bat on the PC.\n\n' + Object.keys(by).sort().map(a => '- ' + a + ': ' + by[a].length + ' cards').join('\n') + '\n');
}
const IMG = /\.(png|jpe?g|gif|webp|svg)$/i;
function collectNotes() {
  const vault = process.env.QB_VAULT || path.join(APP, '..', '..', 'READINGS');
  if (!fs.existsSync(vault)) { console.log('No vault at ' + vault + '; notes/ is left as it is.'); return false; }
  const mds = [], imgs = {};
  (function walkV(dir, rel) {
    for (const e of fs.readdirSync(dir, { withFileTypes: true })) {
      if (e.name.startsWith('.')) continue;                 // .obsidian, .trash
      const p = path.join(dir, e.name), r = rel ? rel + '/' + e.name : e.name;
      if (e.isDirectory()) walkV(p, r);
      else if (/\.md$/i.test(e.name)) mds.push(r);
      else if (IMG.test(e.name)) (imgs[e.name.toLowerCase()] = imgs[e.name.toLowerCase()] || []).push(r);
    }
  })(vault, '');
  const used = {};
  mds.forEach(r => {
    const buf = fs.readFileSync(path.join(vault, r));
    content['notes/' + r] = buf;
    const txt = buf.toString('utf8');
    let m;
    const re1 = /!\[\[([^\]|#]+)/g, re2 = /!\[[^\]]*\]\(([^)\s]+)/g;
    while ((m = re1.exec(txt))) used[path.basename(m[1].trim()).toLowerCase()] = 1;
    while ((m = re2.exec(txt))) { try { used[path.basename(decodeURI(m[1])).toLowerCase()] = 1; } catch (e) { /* bad uri */ } }
  });
  let ni = 0;
  Object.keys(used).forEach(n => (imgs[n] || []).forEach(r => { content['notes/' + r] = fs.readFileSync(path.join(vault, r)); ni++; }));
  console.log('Notes: ' + mds.length + ' notes and ' + ni + ' images from ' + vault);
  return true;
}
let notesFound = false;
if (!appOnly) { collectBank(); notesFound = collectNotes(); }
if (args.includes('--dry-run')) {
  const ks = Object.keys(content);
  console.log('Dry run: ' + ks.filter(k => k.startsWith('bank/')).length + ' bank files, ' +
    ks.filter(k => k.startsWith('notes/')).length + ' notes files, ' +
    (ks.reduce((a, k) => a + content[k].length, 0) / 1048576).toFixed(1) + ' MB. Nothing uploaded.');
  process.exit(0);
}

// ---------- 3. GitHub ----------
let cfg = { owner: 'wildampharos9000-create', repo: 'qbank', branch: 'main' };
const cfgPath = path.join(APP, 'update-config.json');
if (fs.existsSync(cfgPath)) cfg = Object.assign(cfg, JSON.parse(fs.readFileSync(cfgPath, 'utf8')));
let token = process.env.GITHUB_TOKEN || '';
const tokPath = path.join(APP, 'publish-token.txt');
if (!token && fs.existsSync(tokPath)) token = fs.readFileSync(tokPath, 'utf8').trim();
if (!token) {
  console.error('\nNo GitHub token. Put a token with "Contents: Read and write" on ' + cfg.owner + '/' + cfg.repo +
    ' into ' + tokPath + ' (one line), then run this again.');
  process.exit(1);
}

function api(method, url, body) {
  return new Promise((resolve, reject) => {
    const data = body ? Buffer.from(JSON.stringify(body)) : null;
    const req = https.request({
      method, hostname: 'api.github.com', path: url,
      headers: {
        'Authorization': 'Bearer ' + token, 'User-Agent': 'qbank-publish',
        'Accept': 'application/vnd.github+json', 'X-GitHub-Api-Version': '2022-11-28',
        ...(data ? { 'Content-Type': 'application/json', 'Content-Length': data.length } : {})
      }
    }, res => {
      const chunks = [];
      res.on('data', c => chunks.push(c));
      res.on('end', () => {
        const txt = Buffer.concat(chunks).toString('utf8');
        let json = null; try { json = txt ? JSON.parse(txt) : null; } catch (e) { /* not json */ }
        resolve({ status: res.statusCode, json, txt });
      });
    });
    req.on('error', reject);
    if (data) req.write(data);
    req.end();
  });
}
// A big upload now and then comes back refused or cut off even though the token is fine
// (it uploaded the file before and after). Try again a few times before giving up.
async function apiRetry(method, url, body, what) {
  const waits = [0, 5000, 20000, 60000];
  let last = null;
  for (let i = 0; i < waits.length; i++) {
    if (waits[i]) { console.log('  ' + what + ': trying again in ' + (waits[i] / 1000) + ' s'); await new Promise(r => setTimeout(r, waits[i])); }
    try {
      last = await api(method, url, body);
      if (last.status < 300 || last.status === 404 || last.status === 422) return last;
      console.log('  ' + what + ': HTTP ' + last.status + ' ' + ((last.json && last.json.message) || ''));
    } catch (e) {
      console.log('  ' + what + ': ' + e.message);
      last = { status: 0, json: null, txt: e.message };
    }
  }
  return last;
}
function must(r, what) {
  if (r.status >= 200 && r.status < 300) return r.json;
  throw new Error(what + ' failed: HTTP ' + r.status + ' ' + ((r.json && r.json.message) || r.txt.slice(0, 200)));
}

(async () => {
  const R = '/repos/' + cfg.owner + '/' + cfg.repo;
  must(await api('GET', R), 'Opening ' + cfg.owner + '/' + cfg.repo);

  // an empty repository has no branch yet: create it with a README first
  let ref = await api('GET', R + '/git/ref/heads/' + cfg.branch);
  if (ref.status !== 200) {
    console.log('Repository is empty; creating the ' + cfg.branch + ' branch.');
    const readme = '# QBank updates\n\nPublished by tools/publish.js. The phone app downloads `app/manifest.json` and the files under `app/www/` that changed.\n';
    must(await api('PUT', R + '/contents/README.md', { message: 'Start the update channel', content: Buffer.from(readme).toString('base64'), branch: cfg.branch }), 'Creating README');
    ref = await api('GET', R + '/git/ref/heads/' + cfg.branch);
  }
  const headSha = must(ref, 'Reading the branch').object.sha;
  const head = must(await api('GET', R + '/git/commits/' + headSha), 'Reading the last commit');
  const tree = must(await api('GET', R + '/git/trees/' + head.tree.sha + '?recursive=1'), 'Reading the file list');
  const remote = {};
  (tree.tree || []).forEach(t => { if (t.type === 'blob') remote[t.path] = t.sha; });

  // order: notes and bank first, then the app, the manifest last of all, so the phone never
  // sees a manifest that points at files GitHub does not have yet
  const local = {};
  Object.assign(local, content);
  files.forEach(r => { local['app/www/' + r] = contents[r]; });
  local['app/manifest.json'] = manBuf;
  // folders this script owns: whatever is no longer here on the PC goes from GitHub too
  const owned = ['app/'];
  if (!appOnly && local['bank/README.md']) owned.push('bank/');
  if (!appOnly && notesFound) owned.push('notes/');

  // Progress is committed every BATCH files, so a dropped connection loses only the last few
  // uploads; the next run carries on from what GitHub already has.
  const BATCH = 80;
  let baseSha = headSha, baseTree = head.tree.sha, pending = [], committed = 0;
  async function commitPending(msg) {
    if (!pending.length) return;
    // build on whatever the branch holds now: the phone may have uploaded its edits meanwhile
    const cur = must(await apiRetry('GET', R + '/git/ref/heads/' + cfg.branch, null, 'branch'), 'Reading the branch');
    if (cur.object.sha !== baseSha) {
      baseSha = cur.object.sha;
      baseTree = must(await apiRetry('GET', R + '/git/commits/' + baseSha, null, 'commit'), 'Reading the last commit').tree.sha;
    }
    const t = must(await apiRetry('POST', R + '/git/trees', { base_tree: baseTree, tree: pending }, 'file list'), 'Building the file list');
    const c = must(await apiRetry('POST', R + '/git/commits', { message: msg, tree: t.sha, parents: [baseSha] }, 'commit'), 'Committing');
    must(await apiRetry('PATCH', R + '/git/refs/heads/' + cfg.branch, { sha: c.sha }, 'branch'), 'Moving the branch');
    baseSha = c.sha; baseTree = t.sha; committed += pending.length; pending = [];
  }

  let up = 0, upBytes = 0, skipped = [];
  const todo = Object.keys(local).filter(p => remote[p] !== gitSha(local[p]));
  const contentTodo = todo.filter(p => !p.startsWith('app/')).length;
  // build-data.js stamps the build time into meta.json on every run. When that stamp is the
  // only difference, nothing real changed: make no new version, or the phone says
  // "update ready" for nothing.
  const META = 'app/www/data/meta.json';
  const removals = Object.keys(remote).some(p => owned.some(o => p.startsWith(o)) && !local[p]);
  const realTodo = todo.filter(p => p !== 'app/manifest.json');
  if (!args.includes('--always') && !removals && realTodo.length === 1 && realTodo[0] === META && remote[META]) {
    const rb = await apiRetry('GET', R + '/git/blobs/' + remote[META], null, 'meta.json');
    if (rb.status === 200 && rb.json && rb.json.content) {
      try {
        const was = JSON.parse(Buffer.from(rb.json.content, 'base64').toString('utf8'));
        const now = JSON.parse(local[META].toString('utf8'));
        delete was.built; delete now.built;
        if (JSON.stringify(was) === JSON.stringify(now)) { console.log('Only the build time changed; nothing uploaded.'); return; }
      } catch (e) { /* unreadable: upload as usual */ }
    }
  }
  if (todo.length > 1) console.log('  ' + todo.length + ' file(s) to upload');
  for (const p of todo) {
    const buf = local[p];
    const isApp = p.startsWith('app/');
    if (isApp && pending.length && !pending[0].path.startsWith('app/')) {
      await commitPending('Notes and bank (' + manifest.version + ')');   // content goes in before the app
    }
    const r = await apiRetry('POST', R + '/git/blobs', { content: buf.toString('base64'), encoding: 'base64' }, p);
    if (!(r.status >= 200 && r.status < 300)) {
      if (isApp) throw new Error('Uploading ' + p + ' failed after several tries (HTTP ' + r.status + '). The app was not updated; the next sync tries again.');
      skipped.push(p);              // a note or bank file: leave it for the next run
      continue;
    }
    pending.push({ path: p, mode: '100644', type: 'blob', sha: r.json.sha });
    up++; upBytes += buf.length;
    if (up <= 20 || up % 50 === 0) process.stdout.write('  uploaded ' + up + '/' + todo.length + ': ' + p + ' (' + (buf.length / 1024).toFixed(0) + ' KB)\n');
    if (!isApp && pending.length >= BATCH) await commitPending('Notes and bank (' + manifest.version + ')');
  }
  let gone = 0;
  Object.keys(remote).forEach(p => {
    if (owned.some(o => p.startsWith(o)) && !local[p]) { pending.push({ path: p, mode: '100644', type: 'blob', sha: null }); gone++; }
  });
  if (gone) console.log('  removed ' + gone + ' file(s) that are no longer on the PC');
  const onlyManifest = pending.length === 1 && pending[0].path === 'app/manifest.json' && committed === 0;
  if (onlyManifest && !args.includes('--always')) { console.log('Nothing changed; nothing uploaded.'); return; }
  if (onlyManifest) console.log('Only the manifest changed (--always).');
  await commitPending('Update ' + manifest.version + (notes ? ': ' + notes : ''));
  if (skipped.length) {
    console.log('\n' + skipped.length + ' note/bank file(s) could not be uploaded this time and will be retried on the next sync:');
    skipped.slice(0, 10).forEach(p => console.log('  ' + p));
    process.exitCode = 1;
  }
  console.log('\nPublished ' + manifest.version + ': ' + up + ' file(s), ' + (upBytes / 1048576).toFixed(1) +
    ' MB uploaded. The phone picks it up the next time QBank opens (or Settings > Check for updates).');
})().catch(e => { console.error('\nPUBLISH FAILED: ' + e.message); process.exit(1); });
