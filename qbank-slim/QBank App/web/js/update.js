/* Over-the-air updates: talks to the Android shell (window.QBAndroid), shows the
 * "update ready" banner, and renders the Updates section of Settings.
 * In a desktop browser there is no shell, and the section says so.
 */
var QBUpdate = (function () {
  'use strict';
  var A = function () { return window.QBAndroid && window.QBAndroid.updateInfo ? window.QBAndroid : null; };
  var listeners = [];
  var last = null;

  function info() {
    var a = A();
    if (!a) return null;
    try { return JSON.parse(a.updateInfo()); } catch (e) { return null; }
  }

  // Called by the shell (MainActivity.notifyPage) with a JSON string.
  function onStatus(json) {
    try { last = typeof json === 'string' ? JSON.parse(json) : json; } catch (e) { return; }
    if (last.state === 'ready' || last.restartNeeded) showBanner(last);
    listeners.forEach(function (fn) { try { fn(last); } catch (e) { /* ignore */ } });
  }
  function subscribe(fn) { listeners.push(fn); return function () { listeners = listeners.filter(function (x) { return x !== fn; }); }; }

  function showBanner(st) {
    var b = document.getElementById('updateBanner');
    if (!b) return;
    b.innerHTML = '';
    var h = QBUI.h;
    b.appendChild(h('span', { class: 'ub-text', text: 'An update is ready.' }));
    b.appendChild(h('button', { class: 'ub-btn', text: 'Restart', onclick: function () { restart(); } }));
    b.appendChild(h('button', { class: 'ub-x', 'aria-label': 'Dismiss', text: '×', onclick: function () { b.hidden = true; } }));
    b.hidden = false;
  }

  function restart() { var a = A(); if (a) a.restartApp(); else location.reload(); }

  // After the data has loaded: tell the shell the page started (clears its watchdog)
  // and show the banner if an update was installed while the app was closed.
  function booted() {
    var a = A();
    if (!a) return;
    try { if (a.bootOk) a.bootOk(); } catch (e) { /* older shell */ }
    var i = info();
    if (i && i.restartNeeded) showBanner(i);
    // the shell checks for updates as the app opens; send the phone's edits up at the same time
    if (window.QBSync) setTimeout(function () { QBSync.upload({ quiet: true }); }, 4000);
  }

  function fmtVersion(v) {
    var m = /^(\d{4})(\d{2})(\d{2})-(\d{2})(\d{2})/.exec(v || '');
    if (!m) return v || 'none';
    var d = new Date(+m[1], +m[2] - 1, +m[3], +m[4], +m[5]);
    return d.toLocaleDateString(undefined, { month: 'short', day: 'numeric', year: 'numeric' }) + ', ' +
      d.toLocaleTimeString(undefined, { hour: 'numeric', minute: '2-digit' });
  }

  // ---------- Settings section ----------
  function settingsSection() {
    var h = QBUI.h;
    var wrap = h('div', { class: 'group' });
    var a = A();
    if (!a) {
      wrap.appendChild(h('div', { class: 'group-row' },
        h('div', { class: 'grow' },
          h('span', { class: 'title', text: 'Updates' }),
          h('span', { class: 'sub', text: 'Updates download inside the phone app. This browser preview always shows the files on the PC.' }))));
      return wrap;
    }
    var i = info() || {};
    var statusLine = h('span', { class: 'sub' });
    var versionLine = h('span', { class: 'value' });
    var checkBtn = h('button', { class: 'group-row action', text: 'Check for updates' });
    var restartRow = h('button', { class: 'group-row action', text: 'Restart to finish updating', hidden: 'hidden' });

    function paint(st) {
      st = st || info() || {};
      versionLine.textContent = fmtVersion(st.installedVersion && st.installedVersion > (st.bundledVersion || '') ? st.installedVersion : st.bundledVersion);
      var msg = st.message || st.lastResult || (st.hasToken ? 'Checks automatically when QBank opens.' : 'Add an access token below to turn updates on.');
      if (st.state === 'downloading' && st.total) msg = 'Downloading ' + st.done + ' of ' + st.total + ' files…';
      statusLine.textContent = msg;
      checkBtn.disabled = !!st.busy || st.state === 'checking' || st.state === 'downloading';
      restartRow.hidden = !(st.state === 'ready' || st.restartNeeded);
    }
    checkBtn.onclick = function () { statusLine.textContent = 'Checking…'; checkBtn.disabled = true; a.checkForUpdate(); if (window.QBSync) QBSync.upload(); };
    restartRow.onclick = restart;
    var unsub = subscribe(paint);
    // stop listening once the screen is gone
    setTimeout(function watch() { if (!document.body.contains(wrap)) unsub(); else setTimeout(watch, 2000); }, 2000);

    wrap.appendChild(h('div', { class: 'group-row' },
      h('div', { class: 'grow' }, h('span', { class: 'title', text: 'Content version' }), statusLine), versionLine));
    wrap.appendChild(checkBtn);
    wrap.appendChild(restartRow);

    // connection details, folded away once set up
    var det = h('details', { class: 'group-details' });
    det.appendChild(h('summary', { text: i.hasToken ? 'Update source' : 'Set up updates' }));
    var owner = h('input', { type: 'text', value: i.owner || '', autocapitalize: 'off', spellcheck: 'false' });
    var repo = h('input', { type: 'text', value: i.repo || 'qbank', autocapitalize: 'off', spellcheck: 'false' });
    var tok = h('input', { type: 'password', placeholder: i.hasToken ? 'Saved (paste a new one to replace it)' : 'github_pat_…', autocapitalize: 'off', spellcheck: 'false' });
    det.appendChild(h('label', { class: 'fieldlabel', text: 'GitHub account' })); det.appendChild(owner);
    det.appendChild(h('label', { class: 'fieldlabel', text: 'Repository' })); det.appendChild(repo);
    det.appendChild(h('label', { class: 'fieldlabel', text: 'Access token (read and write also uploads your edits)' })); det.appendChild(tok);
    det.appendChild(h('button', {
      class: 'btn block', text: 'Save and check',
      onclick: function () {
        a.setUpdateConfig(owner.value, repo.value, 'main', tok.value ? tok.value : null);
        // the same token uploads edits when it can write to the repo
        var t = tok.value;
        if (window.QBSync) QBSync.setConfig(owner.value, repo.value, t || null).then(function () { if (t) QBSync.upload({ quiet: true }); });
        tok.value = '';
        QBUI.toast('Saved');
        a.checkForUpdate();
      }
    }));
    det.appendChild(h('button', {
      class: 'btn secondary block', text: 'Go back to the built-in version',
      onclick: function () { if (confirm('Remove the downloaded update and use the version inside the APK? Your study progress is kept.')) a.resetToBuiltIn(); }
    }));
    if (!i.hasToken) det.open = true;
    wrap.appendChild(det);
    paint(last || i);
    return wrap;
  }

  return { onStatus: onStatus, booted: booted, settingsSection: settingsSection, info: info, restart: restart, fmtVersion: fmtVersion };
})();
