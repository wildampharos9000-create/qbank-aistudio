/* UI helpers: element builder, hash router, toast, markdown/wikilinks, runtime progress cache. */
var QBUI = (function () {
  'use strict';

  // ---------- element builder ----------
  function h(tag, attrs) {
    var el = document.createElement(tag);
    if (attrs) Object.keys(attrs).forEach(function (k) {
      if (attrs[k] === null || attrs[k] === undefined || attrs[k] === false) return;
      if (k === 'class') el.className = attrs[k];
      else if (k === 'text') el.textContent = attrs[k];
      else if (k === 'html') el.innerHTML = attrs[k];
      else if (k.slice(0, 2) === 'on') el.addEventListener(k.slice(2), attrs[k]);
      else if (k === 'style') el.style.cssText = attrs[k];
      else el.setAttribute(k, attrs[k]);
    });
    for (var i = 2; i < arguments.length; i++) {
      var c = arguments[i];
      if (c === null || c === undefined || c === false) continue;
      if (Array.isArray(c)) c.forEach(function (x) { if (x) el.appendChild(typeof x === 'string' ? document.createTextNode(x) : x); });
      else el.appendChild(typeof c === 'string' ? document.createTextNode(c) : c);
    }
    return el;
  }

  function esc(s) {
    return String(s == null ? '' : s).replace(/[&<>"']/g, function (c) {
      return { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c];
    });
  }

  // ---------- toast ----------
  var toastTimer = null;
  function toast(msg) {
    var t = document.getElementById('toast');
    t.textContent = msg;
    t.classList.add('show');
    clearTimeout(toastTimer);
    toastTimer = setTimeout(function () { t.classList.remove('show'); }, 2200);
  }

  // ---------- markdown + wikilinks ----------
  // Normalize TeX for KaTeX. The middle-dot U+00B7 used in unit strings breaks
  // inside \text{} (KaTeX has no such text-mode glyph) and, with throwOnError:false,
  // renders as a red literal instead of throwing - so it must be converted, not just
  // detected. Split "\text{kJ/kmol·K}" into "\text{kJ/kmol}\cdot\text{K}".
  function normTex(tex) {
    tex = tex.replace(/\\text\{([^}]*·[^}]*)\}/g, function (m, inner) {
      return inner.split('·').map(function (x) { return '\\text{' + x + '}'; }).join('\\cdot ');
    });
    tex = tex.replace(/·/g, '\\cdot ');       // stray middle-dots outside \text
    tex = tex.replace(/₱/g, '\\text{PHP }');  // peso sign has no KaTeX glyph
    return tex;
  }
  // Pull $...$ / $$...$$ math out before marked mangles the TeX, render with KaTeX after.
  function extractMath(body, store) {
    body = body.replace(/\$\$([\s\S]+?)\$\$/g, function (m, tex) {
      // display blocks written inside callouts wrap onto "> " continuation lines;
      // strip the blockquote markers or KaTeX renders a spurious > mid-equation
      store.push({ tex: normTex(tex.replace(/\n\s*>\s?/g, '\n')), display: true });
      return '\u0001M' + (store.length - 1) + '\u0001';
    });
    body = body.replace(/\$([^$\n]+?)\$/g, function (m, tex) {
      store.push({ tex: normTex(tex), display: false });
      return '\u0001M' + (store.length - 1) + '\u0001';
    });
    return body;
  }
  function renderMathIn(div, store) {
    if (!store.length) return;
    div.innerHTML = div.innerHTML.replace(/\u0001M(\d+)\u0001/g, function (m, i) {
      return '<span class="math-slot" data-mi="' + i + '"></span>';
    });
    var slots = div.querySelectorAll('.math-slot');
    for (var i = 0; i < slots.length; i++) {
      var it = store[+slots[i].getAttribute('data-mi')];
      if (!it) continue;
      if (typeof katex !== 'undefined') {
        try { katex.render(it.tex, slots[i], { displayMode: it.display, throwOnError: false }); }
        catch (e) { slots[i].textContent = it.tex; }
      } else slots[i].textContent = it.tex;
      if (it.display) slots[i].className = 'math-slot math-display';
    }
  }
  // Obsidian-style callouts: > [!type] Title  ->  styled callout box
  var CALLOUTS = { summary: 'Summary', abstract: 'Overview', info: 'Info', tip: 'Tip', question: 'Theory check', warning: 'Warning', important: 'Important', note: 'Note', quote: 'Quote', example: 'Example', success: 'Answer' };
  // "> [!type] Title" opens a callout; "[!type]-" / "[!type]+" make it foldable
  // (folded shut / open), rendered as <details> so self-check answers stay hidden
  // until tapped. As in Obsidian, the title is the rest of the first line.
  function transformCallouts(div) {
    var bqs = div.querySelectorAll('blockquote');
    for (var i = 0; i < bqs.length; i++) {
      var bq = bqs[i];
      var p = bq.firstElementChild;
      if (!p || p.tagName !== 'P') continue;
      var m = p.innerHTML.match(/^\[!(\w+)\]([-+]?)[ \t]*/);
      if (!m) continue;
      var type = m[1].toLowerCase(), fold = m[2];
      var rest = p.innerHTML.slice(m[0].length);
      var br = rest.search(/\n|<br\s*\/?>/);
      var title = br === -1 ? rest : rest.slice(0, br);
      rest = br === -1 ? '' : rest.slice(br).replace(/^(\n|<br\s*\/?>)/, '');
      p.innerHTML = rest;
      if (!p.textContent.trim() && !p.querySelector('img, .math-slot, a')) p.remove();
      var head = document.createElement(fold ? 'summary' : 'div');
      head.className = 'callout-head';
      if (title.replace(/<[^>]*>/g, '').trim() || /math-slot/.test(title)) head.innerHTML = title.trim();
      else head.textContent = CALLOUTS[type] || type;
      var box = bq;
      if (fold) {
        box = document.createElement('details');
        if (fold === '+') box.open = true;
        while (bq.firstChild) box.appendChild(bq.firstChild);
        bq.parentNode.replaceChild(box, bq);
      }
      box.classList.add('callout', 'callout-' + type);
      if (fold) box.classList.add('callout-fold');
      box.insertBefore(head, box.firstChild);
    }
  }

  // Heading ids: "sec-" + slug, made unique within a page (a pack repeats
  // subsection names such as "Worked examples" under several sections).
  function slugify(t) { return (t || '').toLowerCase().replace(/[^a-z0-9]+/g, '-').replace(/^-+|-+$/g, ''); }
  function uniqueSlugs(texts) {
    var seen = {};
    return texts.map(function (t) {
      var s = slugify(t) || 'section';
      if (seen[s]) { seen[s]++; s = s + '-' + seen[s]; } else seen[s] = 1;
      return s;
    });
  }
  // Where a note opens: subject-area articles and reading packs use the
  // immersive reader; anything else uses the plain primer screen.
  function noteHref(note, heading) {
    if (/^_(articles|packs|reviewer)\//.test(note.path)) {
      return '#/article?path=' + encodeURIComponent(note.path) + (heading ? '&sec=' + encodeURIComponent(slugify(heading)) : '');
    }
    return '#/primer?path=' + encodeURIComponent(note.path);
  }

  // Footnotes ("text[^id]" with "[^id]: note" lines, as in the reading packs).
  // marked has no footnote support, so references become numbered superscripts
  // and the definitions are gathered into a Notes list at the end of the page.
  function extractFootnotes(body) {
    var defs = {}, order = [], num = {};
    body = body.replace(/^\[\^([^\]\s]+)\]:[ \t]*(.*(?:\n(?!\n|\[\^)[^\n]*)*)/gm, function (m, id, text) {
      defs[id] = text.replace(/\n/g, ' ');
      return '';
    });
    if (!Object.keys(defs).length) return body;
    body = body.replace(/\[\^([^\]\s]+)\](?!:)/g, function (m, id) {
      if (!defs[id]) return m;
      if (!num[id]) { order.push(id); num[id] = order.length; }
      return '<sup class="fnref"><a class="fn" data-fn="' + esc(id) + '">' + num[id] + '</a></sup>';
    });
    if (!order.length) return body;
    var notes = '\n\n<div class="footnotes-title">Notes</div>\n\n';
    order.forEach(function (id) {
      notes += num[id] + '. <span class="fn-anchor" id="fn-' + esc(id) + '"></span>' + defs[id] + '\n';
    });
    return body.replace(/\s+$/, '') + notes;
  }
  function renderMarkdown(body) {
    var mathStore = [];
    body = body.replace(/^---\n[\s\S]*?\n---\n/, '');   // YAML frontmatter, if any
    body = body.replace(/\\\$/g, '\u0002');              // escaped dollar signs are currency, not math
    body = extractFootnotes(body);
    body = extractMath(body, mathStore);
    mathStore.forEach(function (it) { it.tex = it.tex.replace(/\u0002/g, '\\$'); });
    body = body.replace(/\u0002/g, '&#36;');
    // ![[image.png]] -> <img>, [[Target|Label]] -> anchor placeholders (before marked)
    var pre = body.replace(/(!?)\[\[([^\]]+)\]\]/g, function (m, bang, inner) {
      var parts = inner.split('|');
      var target = parts[0].trim();
      var label = (parts[1] || parts[0].split('#')[0]).trim();
      if (bang) {
        var att = QBStore.resolveAttachment && QBStore.resolveAttachment(target);
        // markdown image syntax, not raw <img>: a raw tag at the start of a line opens
        // an HTML block in marked and the caption line under it would stay unparsed
        if (att) return '![' + (/^\d+(x\d+)?$/.test(label) ? target.replace(/\.[^.]+$/, '') : label).replace(/[\[\]]/g, '') + '](' + encodeURI(att).replace(/\(/g, '%28').replace(/\)/g, '%29') + ')';
      }
      var note = QBStore.resolveWikilink(target);
      var cls = note ? 'wikilink' : 'wikilink missing';
      return '<a class="' + cls + '" data-target="' + esc(target) + '">' + esc(label) + '</a>';
    });
    var html = (typeof marked !== 'undefined')
      ? (marked.parse ? marked.parse(pre) : marked(pre))
      : '<pre>' + esc(pre) + '</pre>';
    var div = h('div', { class: 'md', html: html });
    renderMathIn(div, mathStore);
    transformCallouts(div);
    // a table scrolls sideways inside its own box; the box is what keeps it from widening the page
    var tbls = div.querySelectorAll('table');
    for (var ti = 0; ti < tbls.length; ti++) {
      var wrap = document.createElement('div');
      wrap.className = 'tbl-wrap';
      tbls[ti].parentNode.insertBefore(wrap, tbls[ti]);
      wrap.appendChild(tbls[ti]);
    }
    var imgs = div.querySelectorAll('img');
    for (var ii = 0; ii < imgs.length; ii++) imgs[ii].setAttribute('loading', 'lazy');
    div.addEventListener('click', function (e) {
      var a = e.target.closest('a');
      if (!a) return;
      if (a.classList.contains('fn')) {
        e.preventDefault();
        var fnEl = div.querySelector('#fn-' + (window.CSS && CSS.escape ? CSS.escape(a.getAttribute('data-fn')) : a.getAttribute('data-fn')));
        if (fnEl && fnEl.scrollIntoView) fnEl.scrollIntoView({ block: 'center' });
      } else if (a.classList.contains('wikilink')) {
        e.preventDefault();
        var tgt = a.getAttribute('data-target') || '';
        var note = QBStore.resolveWikilink(tgt);
        var hd = tgt.indexOf('#') !== -1 ? tgt.slice(tgt.indexOf('#') + 1) : '';
        if (note) location.hash = noteHref(note, hd);
        else toast('Not in the app yet: ' + tgt.split('#')[0]);
      } else if (a.getAttribute('href') && a.getAttribute('href')[0] !== '#') {
        // external link: let WebView decide (opens browser via shell)
      }
    });
    return div;
  }

  // ---------- runtime progress cache ----------
  var RT = { srs: new Map(), bookmarks: new Map(), usernotes: new Map(), attempts: new Map() };
  function loadRuntime() {
    return Promise.all([
      QBDB.getAll('srs'), QBDB.getAll('bookmarks'), QBDB.getAll('usernotes'), QBDB.getAll('log'), loadSorts()
    ]).then(function (r) {
      RT.srs = r[0]; RT.bookmarks = r[1]; RT.usernotes = r[2];
      RT.attempts = new Map();
      r[3].forEach(function (v) {
        var a = RT.attempts.get(v.qid) || { n: 0, correct: 0, lastCorrect: null };
        a.n++; if (v.correct) a.correct++;
        a.lastCorrect = v.correct;
        RT.attempts.set(v.qid, a);
      });
    });
  }
  function setSrs(id, state) { RT.srs.set(id, state); return QBDB.set('srs', id, state); }
  function toggleBookmark(id) {
    if (RT.bookmarks.has(id)) { RT.bookmarks.delete(id); return QBDB.del('bookmarks', id).then(function () { return false; }); }
    RT.bookmarks.set(id, 1); return QBDB.set('bookmarks', id, 1).then(function () { return true; });
  }
  function setUserNote(id, text) {
    if (text) { RT.usernotes.set(id, text); return QBDB.set('usernotes', id, text); }
    RT.usernotes.delete(id); return QBDB.del('usernotes', id);
  }
  function logAttempt(qid, correct, mode) {
    var a = RT.attempts.get(qid) || { n: 0, correct: 0, lastCorrect: null };
    a.n++; if (correct) a.correct++;
    a.lastCorrect = correct;
    RT.attempts.set(qid, a);
    return QBDB.add('log', { qid: qid, correct: !!correct, ts: Date.now(), mode: mode || 'browse' });
  }

  // ---------- router ----------
  var routes = {};
  // screens that belong to a tab without sharing its address
  var TAB_OF = { browse: 'cards', cardbrowser: 'cards', drill: 'review' };
  function route(name, fn) { routes[name] = fn; }
  function parseHash() {
    var hRaw = location.hash || '#/home';
    var qi = hRaw.indexOf('?');
    var path = (qi === -1 ? hRaw : hRaw.slice(0, qi)).replace(/^#\//, '');
    var params = new URLSearchParams(qi === -1 ? '' : hRaw.slice(qi + 1));
    return { path: path || 'home', params: params };
  }
  function navigate() {
    var r = parseHash();
    var fn = routes[r.path] || routes.home;
    var main = document.getElementById('screen');
    main.innerHTML = '';
    // nav highlight + back button
    var seg = r.path.split('/')[0];
    seg = TAB_OF[seg] || seg;
    document.querySelectorAll('#bottomNav button').forEach(function (b) {
      b.classList.toggle('active', (b.getAttribute('data-nav') || '').indexOf('#/' + seg) === 0);
    });
    var topLevel = ['home', 'primers', 'review', 'driller', 'cards'].indexOf(r.path) !== -1;
    document.getElementById('backBtn').style.display = topLevel ? 'none' : '';
    var sb = document.getElementById('searchBtn');
    if (sb) sb.hidden = !topLevel;
    // side drawer is only relevant on primer reader screens
    var menuBtn = document.getElementById('menuBtn');
    if (menuBtn) menuBtn.style.display = r.path === 'primer' ? '' : 'none';
    // article pages are immersive: swap the app nav for the article bar
    var artBar = document.getElementById('articleBar');
    var botNav = document.getElementById('bottomNav');
    var isArticle = r.path === 'article';
    if (artBar) artBar.hidden = !isArticle;
    if (botNav) botNav.style.display = isArticle ? 'none' : '';
    closeDrawerIfOpen();
    document.body.setAttribute('data-route', r.path);
    document.body.classList.toggle('top-level', topLevel);
    setAction(null);
    window.scrollTo(0, 0);
    // screen transition: push forward, slide back, cross-fade between tabs,
    // a short card swap when the reviewer moves to the next card
    var hash = location.hash || '#/home', dir = '';
    var p = _pending; _pending = null;
    var last = _stack.length - 1;
    if (p && p.t === 'back') {
      _stack.length = Math.min(_stack.length, p.to + 1);
      if (p.then && p.then !== hash) { _pending = { t: 'replace' }; location.replace(p.then); return; }
      _stack[_stack.length - 1] = hash;
      dir = p.then ? 'fade' : 'back';
    } else if (p && p.t === 'replace') {
      if (_stack.length) _stack[last] = hash; else _stack.push(hash);
      dir = topLevel ? 'fade' : (hash === _lastHash ? '' : 'fade');
    } else if (p && p.t === 'push') {
      _stack.push(hash); dir = topLevel ? 'fade' : 'fwd';
    } else if (hash === _stack[last]) {
      dir = r.path === 'cards/session' ? 'card' : '';      // the same screen drawn again
    } else if (last > 0 && _stack[last - 1] === hash) {
      _stack.pop(); dir = 'back';                         // the phone's Back, or the title-bar Back
    } else {
      _stack.push(hash); dir = topLevel ? 'fade' : 'fwd'; // a plain link
    }
    if (_stack.length > 60) _stack.splice(1, _stack.length - 60);
    _lastHash = hash;
    main.classList.remove('anim-fwd', 'anim-back', 'anim-fade', 'anim-card');
    if (dir) { void main.offsetWidth; main.classList.add('anim-' + dir); }
    fn(r.params, main);
  }

  // ---------- history kept as a stack of screens ----------
  // The phone's Back walks the browser history one entry at a time, so the history must only
  // hold screens worth going back to. Moving sideways (next question, next card, switching a
  // tab) replaces the current entry; returning to a screen that is already in the history
  // steps back to it instead of adding it again. _stack mirrors the history entries made by
  // this app, oldest first.
  var _stack = [], _lastHash = null, _pending = null;
  function cur() { return location.hash || '#/home'; }
  /** Open a screen on top of the current one. */
  function go(hash) {
    if (hash === cur()) { navigate(); return; }
    _pending = { t: 'push' }; location.hash = hash;
  }
  /** Show a screen in place of the current one (Back skips the current one). */
  function swap(hash) {
    if (hash === cur()) { navigate(); return; }
    _pending = { t: 'replace' }; location.replace(hash);
  }
  /** Return to a screen: step back to it if it is in the history, else show it in place. */
  function up(hash) {
    var i = _stack.lastIndexOf(hash), last = _stack.length - 1;
    if (i === last) { navigate(); return; }
    if (i >= 0) { _pending = { t: 'back', to: i }; history.go(i - last); return; }
    swap(hash);
  }
  /** Leave the current screen: one step back, or `fallback` when there is nothing behind. */
  function leave(fallback) {
    if (_stack.length > 1) { _pending = { t: 'back', to: _stack.length - 2 }; history.back(); }
    else swap(fallback || '#/home');
  }
  /** Switch tab. Tabs sit directly above Today, so Back from any tab returns to Today. */
  function tab(hash) {
    if (hash === cur()) return;
    if (hash === '#/home') { up('#/home'); return; }
    var hi = _stack.lastIndexOf('#/home'), last = _stack.length - 1;
    if (hi === last) { go(hash); return; }
    if (hi >= 0) {
      if (hi + 1 === last || _stack[hi + 1] === cur()) { swap(hash); return; }
      _pending = { t: 'back', to: hi + 1, then: hash }; history.go(hi + 1 - last); return;
    }
    swap(hash);
  }
  /** Called once at start: put Today underneath whatever screen the app opened on. */
  function startHistory() {
    var h0 = cur();
    if (h0 !== '#/home' && history.replaceState && history.pushState) {
      history.replaceState(null, '', '#/home');
      history.pushState(null, '', h0);
      _stack = ['#/home', h0];
    } else _stack = [h0];
  }
  function depth() { return _stack.length; }

  // ---------- icons (SF-Symbols-like line icons, 24px grid) ----------
  var ICONS = {
    home: '<path d="M3 10.5 12 3l9 7.5V20a1 1 0 0 1-1 1h-5v-6H9v6H4a1 1 0 0 1-1-1z"/>',
    browse: '<path d="M4 6h16M4 12h16M4 18h10"/>',
    review: '<path d="M6 3h9l4 4v14H6z"/><path d="M14.5 3v4.5H19M9 12.5h6M9 16.5h4"/>',
    cards: '<rect x="3" y="6" width="14" height="14" rx="2.5"/><path d="M7 3h11.5A2.5 2.5 0 0 1 21 5.5V17"/>',
    library: '<path d="M4 19.5V5a2 2 0 0 1 2-2h13v15H6a2 2 0 0 0-2 2zm0 0A2 2 0 0 0 6 21h13"/><path d="M9 7h6"/>',
    sliders: '<path d="M4 7h9M17 7h3M4 17h3M11 17h9"/><circle cx="15" cy="7" r="2"/><circle cx="9" cy="17" r="2"/>',
    search: '<circle cx="11" cy="11" r="7"/><path d="m20 20-3.6-3.6"/>',
    drill: '<rect x="5" y="3" width="14" height="18" rx="2.5"/><path d="M8.5 7.5h7"/><path d="M8.5 12h.01M12 12h.01M15.5 12h.01M8.5 16.5h.01M12 16.5h.01M15.5 16.5h.01" stroke-width="2.4"/>',
    settings: '<circle cx="12" cy="12" r="3"/><path d="M19.4 15a1.7 1.7 0 0 0 .3 1.8l.1.1a2 2 0 1 1-2.8 2.8l-.1-.1a1.7 1.7 0 0 0-1.8-.3 1.7 1.7 0 0 0-1 1.5V21a2 2 0 1 1-4 0v-.1a1.7 1.7 0 0 0-1.1-1.5 1.7 1.7 0 0 0-1.8.3l-.1.1a2 2 0 1 1-2.8-2.8l.1-.1a1.7 1.7 0 0 0 .3-1.8 1.7 1.7 0 0 0-1.5-1H3a2 2 0 1 1 0-4h.1a1.7 1.7 0 0 0 1.5-1.1 1.7 1.7 0 0 0-.3-1.8l-.1-.1a2 2 0 1 1 2.8-2.8l.1.1a1.7 1.7 0 0 0 1.8.3H9a1.7 1.7 0 0 0 1-1.5V3a2 2 0 1 1 4 0v.1a1.7 1.7 0 0 0 1 1.5 1.7 1.7 0 0 0 1.8-.3l.1-.1a2 2 0 1 1 2.8 2.8l-.1.1a1.7 1.7 0 0 0-.3 1.8V9a1.7 1.7 0 0 0 1.5 1H21a2 2 0 1 1 0 4h-.1a1.7 1.7 0 0 0-1.5 1z"/>',
    bolt: '<path d="M13 2 4 14h7l-1 8 9-12h-7z"/>',
    target: '<circle cx="12" cy="12" r="9"/><circle cx="12" cy="12" r="5"/><circle cx="12" cy="12" r="1"/>',
    star: '<path d="m12 3 2.8 5.7 6.2.9-4.5 4.4 1 6.2L12 17.3 6.5 20.2l1-6.2L3 9.6l6.2-.9z"/>',
    redo: '<path d="M3 12a9 9 0 1 0 3-6.7"/><path d="M3 4v5h5"/>',
    more: '<circle cx="5" cy="12" r="1.3"/><circle cx="12" cy="12" r="1.3"/><circle cx="19" cy="12" r="1.3"/>',
    back: '<path d="m15 18-6-6 6-6"/>',
    menu: '<path d="M4 6h16M4 12h16M4 18h16"/>',
    check: '<path d="m5 12.5 4.5 4.5L19 7.5"/>',
    edit: '<path d="M4 20h4L19 9l-4-4L4 16v4z"/><path d="m13.5 6.5 4 4"/>',
    undo: '<path d="M9 14 4 9l5-5"/><path d="M4 9h10.5a5.5 5.5 0 0 1 0 11H11"/>',
    stack: '<rect x="4" y="9" width="16" height="11" rx="2"/><path d="M6.5 6h11M9 3h6"/>',
    toc: '<path d="M9 6h11M9 12h11M9 18h11"/><circle cx="4.5" cy="6" r=".9" fill="currentColor"/><circle cx="4.5" cy="12" r=".9" fill="currentColor"/><circle cx="4.5" cy="18" r=".9" fill="currentColor"/>',
    bookmark: '<path d="M6.5 3.5h11v17l-5.5-4-5.5 4z"/>',
    bookmarkOn: '<path d="M6.5 3.5h11v17l-5.5-4-5.5 4z" fill="currentColor"/>',
    open: '<path d="M14 4h6v6"/><path d="M20 4 11 13"/><path d="M18 14v5a1 1 0 0 1-1 1H5a1 1 0 0 1-1-1V7a1 1 0 0 1 1-1h5"/>',
    pin: '<path d="M9 3.5h6l-1 6 3.5 3.5h-11L10 9.5z"/><path d="M12 13v7.5"/>',
    pinOn: '<path d="M9 3.5h6l-1 6 3.5 3.5h-11L10 9.5z" fill="currentColor"/><path d="M12 13v7.5"/>',
    textsize: '<path d="M3 18 7.5 6 12 18M4.6 14h5.8M14 18l3.25-8.5L20.5 18M15.1 15.3h4.3"/>'
  };
  function icon(name) {
    return '<svg viewBox="0 0 24 24" width="24" height="24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">' + (ICONS[name] || '') + '</svg>';
  }
  // optional button at the right of the title bar (set per screen, cleared on navigate)
  function setAction(name, fn) {
    var b = document.getElementById('actionBtn');
    if (!b) return;
    if (!name) { b.hidden = true; b.onclick = null; b.innerHTML = ''; return; }
    b.innerHTML = icon(name); b.setAttribute('aria-label', name); b.onclick = fn; b.hidden = false;
  }
  // ---------- recents: the last things opened anywhere in the app (shown on Today) ----------
  var _recents = null;
  function migrateList(list) {
    var ren = (typeof QBStore !== 'undefined' && QBStore.state.primerRenames) || {};
    var changed = false;
    list.forEach(function (x) {
      var nw = x && x.path && ren[x.path];
      if (nw && QBStore.state.primerByPath[nw.path]) {
        if (x.hash) x.hash = x.hash.replace(encodeURIComponent(x.path), encodeURIComponent(nw.path));
        x.path = nw.path;
        if (nw.title) x.title = nw.title;
        changed = true;
      }
    });
    return changed;
  }
  function loadRecents() {
    if (_recents) return Promise.resolve(_recents);
    return QBDB.get('kv', 'recents').then(function (v) {
      _recents = Array.isArray(v) ? v : [];
      if (migrateList(_recents)) QBDB.set('kv', 'recents', _recents);
      return _recents;
    }, function () { _recents = []; return _recents; });
  }
  /** e: { kind, title, hash, path? }. The newest entry for a screen replaces its older one. */
  function recent(e) {
    if (!e || !e.hash || !e.title) return;
    loadRecents().then(function () {
      _recents = _recents.filter(function (x) { return x.hash !== e.hash; });
      _recents.unshift({ kind: e.kind || '', title: e.title, hash: e.hash, path: e.path || '', at: Date.now() });
      if (_recents.length > 12) _recents.length = 12;
      QBDB.set('kv', 'recents', _recents);
    });
  }
  function forgetRecent(hash) {
    if (!_recents) return;
    _recents = _recents.filter(function (x) { return x.hash !== hash; });
    QBDB.set('kv', 'recents', _recents);
  }

  // ---------- pins: reading packs and pages pinned in the Library (shown first in Recents on Today) ----------
  var _pins = null;
  function loadPins() {
    if (_pins) return Promise.resolve(_pins);
    return QBDB.get('kv', 'libPins').then(function (v) {
      _pins = Array.isArray(v) ? v : [];
      if (migrateList(_pins)) QBDB.set('kv', 'libPins', _pins);
      return _pins;
    }, function () { _pins = []; return _pins; });
  }
  function isPinned(hash) { return !!(_pins && _pins.some(function (x) { return x.hash === hash; })); }
  /** e: { kind, title, hash, path?, key? }. Pins it, or unpins it when already pinned; returns true when now pinned. */
  function togglePin(e) {
    if (!_pins) _pins = [];
    var was = isPinned(e.hash);
    if (was) _pins = _pins.filter(function (x) { return x.hash !== e.hash; });
    else _pins.unshift({ kind: e.kind || '', title: e.title, hash: e.hash, path: e.path || '', key: e.key || '', at: Date.now() });
    QBDB.set('kv', 'libPins', _pins);
    return !was;
  }

  function applyTheme(t) {
    var dark = t === 'dark' || ((!t || t === 'auto') && window.matchMedia && window.matchMedia('(prefers-color-scheme: dark)').matches);
    document.documentElement.setAttribute('data-theme', dark ? 'dark' : 'light');
    var meta = document.querySelector('meta[name="theme-color"]');
    if (meta) meta.setAttribute('content', dark ? '#000000' : '#f2f2f7');
  }

  // Close the primer drawer (no-op when it's already shut). Lives here so navigate() can call it.
  function closeDrawerIfOpen() {
    var drawer = document.getElementById('drawer');
    var scrim = document.getElementById('drawerScrim');
    if (drawer && drawer.classList.contains('open')) drawer.classList.remove('open');
    if (scrim) scrim.hidden = true;
  }
  // ---------- sort control for lists ----------
  // A small "Sort by" pill over a list. The choice is remembered per list (kv listSorts).
  // opts: {key, options: [[id, label], ...], onChange(id)}; returns {el, value()}.
  var _sorts = null;
  function loadSorts() {
    if (_sorts) return Promise.resolve(_sorts);
    return QBDB.get('kv', 'listSorts').then(function (v) { _sorts = v || {}; return _sorts; }, function () { _sorts = {}; return _sorts; });
  }
  function sortValue(key, fallback) { return (_sorts && _sorts[key]) || fallback; }
  function sortControl(opts) {
    var ids = opts.options.map(function (o) { return o[0]; });
    var v = sortValue(opts.key, opts.options[0][0]);
    if (ids.indexOf(v) < 0) v = opts.options[0][0];
    var sel = h('select', { class: 'sort-select', 'aria-label': 'Sort by' });
    opts.options.forEach(function (o) { sel.appendChild(h('option', { value: o[0], text: o[1] })); });
    sel.value = v;
    sel.addEventListener('change', function () {
      v = sel.value;
      _sorts = _sorts || {}; _sorts[opts.key] = v;
      QBDB.set('kv', 'listSorts', _sorts);
      if (opts.onChange) opts.onChange(v);
    });
    var el = h('label', { class: 'sort-pill' }, h('span', { class: 'sort-lbl', text: 'Sort' }), sel);
    return { el: el, value: function () { return v; } };
  }
  // A plain-text comparison that ignores case and reads numbers as numbers ("Set 2" before "Set 10").
  var _coll = (typeof Intl !== 'undefined' && Intl.Collator) ? new Intl.Collator(undefined, { numeric: true, sensitivity: 'base' }) : null;
  function cmpText(a, b) { a = a || ''; b = b || ''; return _coll ? _coll.compare(a, b) : (a.toLowerCase() < b.toLowerCase() ? -1 : a.toLowerCase() > b.toLowerCase() ? 1 : 0); }

  function setTitle(t) { document.getElementById('screenTitle').textContent = t; }

  return {
    h: h, esc: esc, toast: toast, renderMarkdown: renderMarkdown,
    slugify: slugify, uniqueSlugs: uniqueSlugs, noteHref: noteHref,
    route: route, navigate: navigate, recent: recent, loadRecents: loadRecents, loadPins: loadPins, isPinned: isPinned, togglePin: togglePin, forgetRecent: forgetRecent, go: go, swap: swap, sortControl: sortControl, loadSorts: loadSorts, sortValue: sortValue, cmpText: cmpText, up: up, leave: leave, tab: tab, startHistory: startHistory, depth: depth, setTitle: setTitle, parseHash: parseHash,
    icon: icon, setAction: setAction, applyTheme: applyTheme,
    RT: RT, loadRuntime: loadRuntime,
    setSrs: setSrs, toggleBookmark: toggleBookmark, setUserNote: setUserNote, logAttempt: logAttempt
  };
})();
