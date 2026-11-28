/* Boot */
(function () {
  'use strict';

  // bottom nav + back
  document.querySelectorAll('#bottomNav button').forEach(function (b) {
    var ic = b.querySelector('.ic');
    if (ic && ic.getAttribute('data-icon')) ic.innerHTML = QBUI.icon(ic.getAttribute('data-icon'));
    b.addEventListener('click', function () { QBUI.tab(b.getAttribute('data-nav')); });
  });
  document.querySelectorAll('#articleBar .ic[data-icon]').forEach(function (ic) { ic.innerHTML = QBUI.icon(ic.getAttribute('data-icon')); });
  document.getElementById('backBtn').addEventListener('click', function () { QBUI.leave('#/home'); });
  document.getElementById('backBtn').innerHTML = QBUI.icon('back');
  var mb = document.getElementById('menuBtn'); if (mb) mb.innerHTML = QBUI.icon('menu');
  var sbtn = document.getElementById('searchBtn');
  if (sbtn) { sbtn.innerHTML = QBUI.icon('search'); sbtn.addEventListener('click', function () { QBUI.go('#/search'); }); }

  // Primer drawer: open via topbar menu button, close via scrim tap.
  var menuBtn = document.getElementById('menuBtn');
  var drawerScrim = document.getElementById('drawerScrim');
  if (menuBtn) menuBtn.addEventListener('click', function () { QBViews.openDrawer(); });
  if (drawerScrim) drawerScrim.addEventListener('click', function () { QBViews.closeDrawer(); });

  // Article bar: back exits to the tree, save bookmarks the current section,
  // contents opens the page outline drawer.
  var artBack = document.getElementById('artBackBtn');
  var artMark = document.getElementById('artMarkBtn');
  var artContents = document.getElementById('artContentsBtn');
  if (artBack) artBack.addEventListener('click', function () { QBUI.leave('#/primers'); });
  if (artMark) artMark.addEventListener('click', function () { QBViews.toggleSectionMark(); });
  if (artContents) artContents.addEventListener('click', function () { QBViews.openArticleContents(); });
  var artText = document.getElementById('artTextBtn');
  if (artText) artText.addEventListener('click', function () { QBViews.openTextSettings(); });
  window.addEventListener('scroll', function () {
    if (QBUI.parseHash().path === 'article') QBViews.onArticleScroll();
  }, { passive: true });

  // Edge swipe from the left edge opens the primer drawer (Wikipedia-app style).
  // Only fires on primer reader routes so it doesn't interfere with list scrolling elsewhere.
  var EDGE = 28, DELTA = 45;
  var sx = 0, sy = 0, tracking = false;
  document.addEventListener('touchstart', function (e) {
    var t = e.touches[0];
    if (t.clientX <= EDGE) { sx = t.clientX; sy = t.clientY; tracking = true; }
  }, { passive: true });
  document.addEventListener('touchend', function (e) {
    if (!tracking) return;
    tracking = false;
    var t = e.changedTouches[0];
    if (t.clientX - sx >= DELTA && Math.abs(t.clientY - sy) < 60) {
      var pth = QBUI.parseHash().path;
      if (pth === 'primer') QBViews.openDrawer();
      else if (pth === 'article') QBViews.openArticleContents();
    }
  }, { passive: true });

  var main = document.getElementById('screen');
  main.innerHTML = '<div class="empty">Loading question bank…</div>';

  QBStore.init()
    .then(QBUI.loadRuntime)
    .then(function () {
      QBUI.applyTheme(QBStore.state.settings.theme || 'auto');
      if (window.matchMedia) {
        var mq = window.matchMedia('(prefers-color-scheme: dark)');
        var follow = function () { if ((QBStore.state.settings.theme || 'auto') === 'auto') QBUI.applyTheme('auto'); };
        if (mq.addEventListener) mq.addEventListener('change', follow); else if (mq.addListener) mq.addListener(follow);
      }
      window.addEventListener('hashchange', QBUI.navigate);
      if (!location.hash) history.replaceState ? history.replaceState(null, '', '#/home') : (location.hash = '#/home');
      QBUI.startHistory();
      QBUI.navigate();
      if (window.QBUpdate) QBUpdate.booted();
      if (window.QBDrill) QBDrill.load();
    })
    .catch(function (e) {
      main.innerHTML = '';
      main.appendChild(QBUI.h('div', { class: 'empty' },
        QBUI.h('p', { text: 'Failed to load data: ' + e.message }),
        QBUI.h('p', { class: 'muted', text: 'If you are previewing in a desktop browser, serve the folder over http (e.g. `python -m http.server`) — file:// blocks data loading.' })));
    });
})();
