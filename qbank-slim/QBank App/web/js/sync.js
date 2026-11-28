/* Uploads what was changed on the phone to the GitHub repo, so the PC can pick it up:
 *   sync/phone-edits.json     card edits (fields + what the bank said before), flags,
 *                             suspended / buried cards, stars and "my note" text
 *   sync/phone-progress.json  the review schedule of every card studied (a backup)
 * It runs when the app opens (the shell checks for updates then), when "Check for
 * updates" is tapped, and from "Upload now". A file is only sent when it changed.
 * The token needs Contents: read and write on the repo. It is kept on this device only.
 */
var QBSync = (function () {
  'use strict';
  var API = 'https://api.github.com';
  var busy = false;
  var listeners = [];
  var status = null;   // { at, ok, msg }

  function cfg() { return QBDB.get('kv', 'ghSync').then(function (c) { return c || null; }); }
  function setConfig(owner, repo, token) {
    return cfg().then(function (c) {
      c = c || {};
      if (owner) c.owner = owner.trim();
      if (repo) c.repo = repo.trim();
      if (token) c.token = token.trim();
      return QBDB.set('kv', 'ghSync', c);
    });
  }
  function forget() { return QBDB.del('kv', 'ghSync'); }

  function hash32(str) {
    var h = 2166136261;
    for (var i = 0; i < str.length; i++) { h ^= str.charCodeAt(i); h = Math.imul(h, 16777619); }
    return (h >>> 0).toString(16);
  }
  function b64(str) {
    var bytes = new TextEncoder().encode(str), bin = '';
    for (var i = 0; i < bytes.length; i += 0x8000) bin += String.fromCharCode.apply(null, bytes.subarray(i, i + 0x8000));
    return btoa(bin);
  }

  // A copy with every object's keys in sorted order (arrays keep their order). Maps keep the
  // order entries were added in, which changes from session to session, so without this the
  // same edits serialized differently and were uploaded again although nothing had changed.
  function canon(v) {
    if (Array.isArray(v)) return v.map(canon);
    if (!v || typeof v !== 'object') return v;
    var out = {};
    Object.keys(v).sort().forEach(function (k) { out[k] = canon(v[k]); });
    return out;
  }

  // ---------- what gets uploaded ----------
  function payloads() {
    var RT = QBUI.RT, St = QBStore.state;
    var edits = {}, cards = {}, notes = {}, progress = {};
    St.edits.forEach(function (rec, id) { edits[id] = rec; });
    RT.srs.forEach(function (s, id) {
      var m = {};
      if (s.cf) m.flag = s.cf;
      if (s.susp) m.suspended = true;
      if (s.bury && s.bury > Date.now()) m.buriedUntil = new Date(s.bury).toISOString();
      if (Object.keys(m).length) cards[id] = m;
      if (s.reps || s.lapses || s.last) progress[id] = s;
    });
    RT.usernotes.forEach(function (t, id) { notes[id] = t; });
    var starred = Array.from(RT.bookmarks.keys()).sort();
    return [
      { path: 'sync/phone-edits.json', body: {
        format: 'qbank-phone-edits/1',
        note: 'Written by the QBank phone app. "edits" holds changed card fields and, under "original", what the bank said before.',
        edits: canon(edits), cards: canon(cards), notes: canon(notes), starred: starred, tagChanges: canon(St.tagOverrides || []) } },
      { path: 'sync/phone-progress.json', body: { format: 'qbank-phone-progress/1', srs: canon(progress) } }
    ];
  }

  function api(c, method, path, body) {
    return fetch(API + '/repos/' + encodeURIComponent(c.owner) + '/' + encodeURIComponent(c.repo) + '/contents/' + path, {
      method: method, cache: 'no-store',
      headers: {
        'Authorization': 'Bearer ' + c.token,
        'Accept': 'application/vnd.github+json',
        'X-GitHub-Api-Version': '2022-11-28',
        'Content-Type': 'application/json'
      },
      body: body ? JSON.stringify(body) : undefined
    });
  }

  function putFile(c, path, text, message) {
    return api(c, 'GET', path + '?ref=main').then(function (r) {
      if (r.status === 404) return null;
      if (r.status === 401 || r.status === 403) throw new Error('The token was refused (' + r.status + ').');
      if (!r.ok) throw new Error('GitHub answered ' + r.status + '.');
      return r.json().then(function (j) { return j.sha; });
    }).then(function (sha) {
      var body = { message: message, content: b64(text), branch: 'main' };
      if (sha) body.sha = sha;
      return api(c, 'PUT', path, body);
    }).then(function (r) {
      if (r.status === 403 || r.status === 404) throw new Error('The token cannot write to the repo. It needs Contents: read and write.');
      if (!r.ok) throw new Error('Upload failed (' + r.status + ').');
    });
  }

  function setStatus(s) {
    status = s;
    QBDB.set('kv', 'syncStatus', s);
    listeners.forEach(function (fn) { try { fn(s); } catch (e) { /* ignore */ } });
  }

  /** Upload whatever changed. opts.quiet: no toast. Resolves to the number of files sent. */
  function upload(opts) {
    opts = opts || {};
    if (busy) return Promise.resolve(0);
    if (typeof fetch === 'undefined') return Promise.resolve(0);
    return cfg().then(function (c) {
      if (!c || !c.token) return 0;
      if (!c.owner || !c.repo) {
        var i = window.QBUpdate && QBUpdate.info();
        c.owner = c.owner || (i && i.owner) || 'wildampharos9000-create';
        c.repo = c.repo || (i && i.repo) || 'qbank';
      }
      busy = true;
      setStatus({ at: Date.now(), ok: true, busy: true, msg: 'Uploading…' });
      return QBDB.get('kv', 'syncHashes').then(function (hashes) {
        hashes = hashes || {};
        var sent = 0;
        var chain = Promise.resolve();
        payloads().forEach(function (p) {
          var text = JSON.stringify(p.body, null, 1);
          var hsh = hash32(text);
          if (hashes[p.path] === hsh && !opts.force) return;
          chain = chain.then(function () {
            return putFile(c, p.path, text, 'Phone: ' + p.path.replace('sync/', '').replace('.json', '') + ' ' + new Date().toISOString().slice(0, 16).replace('T', ' '));
          }).then(function () { hashes[p.path] = hsh; sent++; });
        });
        return chain.then(function () {
          return QBDB.set('kv', 'syncHashes', hashes);
        }).then(function () {
          busy = false;
          setStatus({ at: Date.now(), ok: true, msg: sent ? 'Uploaded just now.' : 'Up to date.' });
          if (!opts.quiet && sent) QBUI.toast('Edits uploaded');
          return sent;
        });
      });
    }).catch(function (e) {
      busy = false;
      var msg = (e && e.message) || 'Upload failed.';
      if (/Failed to fetch|NetworkError|Load failed/i.test(msg)) msg = 'No connection. It will try again next time.';
      setStatus({ at: Date.now(), ok: false, msg: msg });
      if (!opts.quiet) QBUI.toast(msg);
      return 0;
    });
  }

  function changed() { /* edits upload with the next update check; nothing to do now */ }

  function ago(t) {
    if (!t) return '';
    var m = Math.round((Date.now() - t) / 60000);
    if (m < 1) return 'just now';
    if (m < 60) return m + ' min ago';
    if (m < 1440) return Math.round(m / 60) + ' h ago';
    return new Date(t).toLocaleDateString();
  }

  // ---------- Settings ----------
  // bare: no heading and no footnote of its own (Settings shows it under "Updates and uploads")
  function settingsSection(bare) {
    var h = QBUI.h;
    var wrap = h('div');
    if (!bare) wrap.appendChild(h('div', { class: 'section-label', text: 'Sync to GitHub' }));
    var g = h('div', { class: 'group' });
    var line = h('span', { class: 'sub', text: 'Checking…' });
    var up = h('button', { class: 'group-row action', text: 'Upload now', disabled: 'disabled' });
    g.appendChild(h('div', { class: 'group-row' }, h('div', { class: 'grow' },
      h('span', { class: 'title', text: 'Your edits and card marks' }), line)));
    g.appendChild(up);
    var det = h('details', { class: 'group-details' });
    det.appendChild(h('summary', { text: 'Upload token' }));
    var tok = h('input', { type: 'password', placeholder: 'github_pat_…', autocapitalize: 'off', spellcheck: 'false' });
    det.appendChild(h('p', { class: 'footnote', text: 'A fine-grained token for the qbank repo with Contents: read and write. Paste the same token under Update source too, so one token does both.' }));
    det.appendChild(tok);
    det.appendChild(h('button', { class: 'btn block', text: 'Save token', onclick: function () {
      if (!tok.value.trim()) { QBUI.toast('Paste a token first'); return; }
      setConfig(null, null, tok.value).then(function () { tok.value = ''; QBUI.toast('Saved'); paint(); upload({ force: true }); });
    } }));
    det.appendChild(h('button', { class: 'btn secondary block', text: 'Remove token', onclick: function () {
      forget().then(function () { QBUI.toast('Token removed'); paint(); });
    } }));
    g.appendChild(det);
    wrap.appendChild(g);
    if (!bare) wrap.appendChild(h('p', { class: 'footnote', text: 'Edits, flags, suspended cards, stars and notes upload to sync/ in the repo whenever QBank checks for updates, so the PC can apply them.' }));

    function paint() {
      Promise.all([cfg(), QBDB.get('kv', 'syncStatus')]).then(function (r) {
        var c = r[0], st = status || r[1];
        up.disabled = !(c && c.token) || busy;
        det.open = !(c && c.token);
        if (!c || !c.token) line.textContent = 'Off. Add a token with write access below.';
        else if (busy) line.textContent = 'Uploading…';
        else if (st) line.textContent = (st.ok ? 'Last upload ' + ago(st.at) + '. ' : '') + (st.ok ? '' : st.msg);
        else line.textContent = 'On. Nothing uploaded yet.';
      });
    }
    up.onclick = function () { up.disabled = true; line.textContent = 'Uploading…'; upload({ force: true }).then(paint); };
    listeners.push(paint);
    setTimeout(function watch() { if (!document.body.contains(wrap)) listeners = listeners.filter(function (x) { return x !== paint; }); else setTimeout(watch, 2000); }, 2000);
    paint();
    return wrap;
  }

  return { upload: upload, changed: changed, setConfig: setConfig, settingsSection: settingsSection, payloads: payloads, _b64: b64 };
})();
