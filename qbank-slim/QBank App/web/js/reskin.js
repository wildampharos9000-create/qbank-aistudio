/* QBank 2027 Reskin — Material 3 Expressive + Pinterest Fluid + Math & UX Engine */
(function () {
  'use strict';
  if (typeof QBUI === 'undefined') return;

  var docEl = document.documentElement;
  var TAB_ORDER = { home: 0, primers: 1, review: 2, driller: 3, cards: 4 };
  var TOP_LEVEL = ['home', 'primers', 'review', 'driller', 'cards'];
  var TAB_OF = { browse: 'cards', cardbrowser: 'cards', drill: 'review' };
  var REDUCED_MQ = window.matchMedia ? window.matchMedia('(prefers-reduced-motion: reduce)') : null;

  var PALETTE_BG = {
    cobalt: { dark: '#0b0f17', light: '#f4f7fc' },
    sage:   { dark: '#0a120e', light: '#f3f8f4' },
    coral:  { dark: '#150e12', light: '#fdf5f7' },
    iris:   { dark: '#0d0c18', light: '#f6f4fc' }
  };

  // ---------- 1. Studio Preferences & Archive Store ----------
  function lsGet(k, def) {
    try { var v = localStorage.getItem(k); return v || def; } catch (e) { return def; }
  }
  function lsSet(k, v) {
    try { localStorage.setItem(k, v); } catch (e) {}
  }

  var state = {
    palette: lsGet('qb_reskin_palette', 'cobalt'),
    motion:  lsGet('qb_reskin_motion', 'spring'),
    frame:   lsGet('qb_reskin_frame', window.innerWidth >= 720 ? 'phone' : 'wide')
  };

  function getArchived() {
    try { return JSON.parse(localStorage.getItem('qb_reskin_archived') || '{}') || {}; } catch (e) { return {}; }
  }
  function isArchived(key) { return !!getArchived()[key]; }
  function setArchived(key, val, label) {
    var map = getArchived();
    if (val) map[key] = label || key; else delete map[key];
    try { localStorage.setItem('qb_reskin_archived', JSON.stringify(map)); } catch (e) {}
  }

  function syncThemeMeta() {
    var mode = docEl.getAttribute('data-theme') === 'light' ? 'light' : 'dark';
    var meta = document.querySelector('meta[name="theme-color"]');
    var pal = PALETTE_BG[state.palette] || PALETTE_BG.cobalt;
    if (meta) meta.setAttribute('content', pal[mode]);
  }

  function isDesktopFrameAllowed() {
    return !window.QBAndroid && window.innerWidth >= 600;
  }

  function syncTopbarHeight() {
    var tb = document.querySelector('header.topbar');
    if (tb && tb.offsetHeight) {
      docEl.style.setProperty('--topbar-h', tb.offsetHeight + 'px');
    }
  }

  function applyStudioState() {
    docEl.setAttribute('data-palette', state.palette);
    docEl.setAttribute('data-motion', state.motion);
    document.body.classList.toggle('phone-frame', isDesktopFrameAllowed() && state.frame === 'phone');
    syncThemeMeta();
    syncStudioButtons();
    syncTopbarHeight();
    requestAnimationFrame(updateNavIndicator);
  }

  function syncStudioButtons() {
    document.querySelectorAll('[data-set-palette]').forEach(function (b) {
      b.classList.toggle('on', b.getAttribute('data-set-palette') === state.palette);
    });
    document.querySelectorAll('[data-set-motion]').forEach(function (b) {
      b.classList.toggle('on', b.getAttribute('data-set-motion') === state.motion);
    });
    document.querySelectorAll('[data-set-frame]').forEach(function (b) {
      b.classList.toggle('on', b.getAttribute('data-set-frame') === state.frame);
    });
  }

  var origApplyTheme = QBUI.applyTheme;
  QBUI.applyTheme = function (t) {
    origApplyTheme(t);
    syncThemeMeta();
    syncStudioButtons();
  };

  // ---------- 2. Material 3 Rounded Icons ----------
  var M3_ICONS = {
    home: {
      line: '<path d="M4 10.5 12 4l8 6.5V19a2 2 0 0 1-2 2h-4v-6h-4v6H6a2 2 0 0 1-2-2z"/>',
      fill: '<path fill="currentColor" stroke="none" d="M10.75 3.1a2 2 0 0 1 2.5 0l7 5.6A2 2 0 0 1 21 10.26V19a2.5 2.5 0 0 1-2.5 2.5H15a1 1 0 0 1-1-1v-5.5h-4v5.5a1 1 0 0 1-1 1H5.5A2.5 2.5 0 0 1 3 19v-8.74a2 2 0 0 1 .75-1.56l7-5.6Z"/>'
    },
    library: {
      line: '<path d="M5 19V5.5A2.5 2.5 0 0 1 7.5 3H19v15H7.5A2.5 2.5 0 0 0 5 20.5z"/><path d="M5 18.5A2.5 2.5 0 0 0 7.5 21H19"/><path d="M9.5 7.5h5.5"/>',
      fill: '<path fill="currentColor" stroke="none" d="M7.5 2.5H19a1.5 1.5 0 0 1 1.5 1.5v13a1 1 0 0 1-1 1H7.5a3 3 0 0 0-2 .76V5a2.5 2.5 0 0 1 2-2.5Zm2 4.25a.75.75 0 0 0 0 1.5h5.5a.75.75 0 0 0 0-1.5h-5.5ZM5.5 20.2a2 2 0 0 1 2-1.2H19.5a.75.75 0 0 1 0 1.5H7.5a2 2 0 0 1-2-.3Z"/>'
    },
    review: {
      line: '<path d="M6.5 3.5h8l4 4V19a2 2 0 0 1-2 2h-10a2 2 0 0 1-2-2V5.5a2 2 0 0 1 2-2z"/><path d="M14 3.5V8h4.5M8.5 12.5h7M8.5 16h4.5"/>',
      fill: '<path fill="currentColor" stroke="none" d="M6.5 2.5h7.6a1.5 1.5 0 0 1 1.06.44l3.9 3.9a1.5 1.5 0 0 1 .44 1.06V19a2.5 2.5 0 0 1-2.5 2.5H6.5A2.5 2.5 0 0 1 4 19V5a2.5 2.5 0 0 1 2.5-2.5Zm2 9.25a.75.75 0 0 0 0 1.5h7a.75.75 0 0 0 0-1.5h-7Zm0 3.75a.75.75 0 0 0 0 1.5h4.5a.75.75 0 0 0 0-1.5h-4.5Z"/>'
    },
    drill: {
      line: '<rect x="5" y="3" width="14" height="18" rx="3"/><path d="M8.5 7.5h7"/><circle cx="8.8" cy="12.2" r="1" fill="currentColor" stroke="none"/><circle cx="12" cy="12.2" r="1" fill="currentColor" stroke="none"/><circle cx="15.2" cy="12.2" r="1" fill="currentColor" stroke="none"/><circle cx="8.8" cy="16.2" r="1" fill="currentColor" stroke="none"/><circle cx="12" cy="16.2" r="1" fill="currentColor" stroke="none"/><circle cx="15.2" cy="16.2" r="1" fill="currentColor" stroke="none"/>',
      fill: '<path fill="currentColor" stroke="none" d="M7.5 2.5h9A3.5 3.5 0 0 1 20 6v12a3.5 3.5 0 0 1-3.5 3.5h-9A3.5 3.5 0 0 1 4 18V6a3.5 3.5 0 0 1 3.5-3.5ZM8.5 6.8a.9.9 0 0 0 0 1.8h7a.9.9 0 0 0 0-1.8h-7Zm.3 6.5a1.1 1.1 0 1 0 0-2.2 1.1 1.1 0 0 0 0 2.2Zm3.2 0a1.1 1.1 0 1 0 0-2.2 1.1 1.1 0 0 0 0 2.2Zm3.2 0a1.1 1.1 0 1 0 0-2.2 1.1 1.1 0 0 0 0 2.2Zm-6.4 3.9a1.1 1.1 0 1 0 0-2.2 1.1 1.1 0 0 0 0 2.2Zm3.2 0a1.1 1.1 0 1 0 0-2.2 1.1 1.1 0 0 0 0 2.2Zm3.2 0a1.1 1.1 0 1 0 0-2.2 1.1 1.1 0 0 0 0 2.2Z"/>'
    },
    cards: {
      line: '<rect x="3.5" y="6.5" width="13.5" height="14" rx="3"/><path d="M7.5 3.5h10A3 3 0 0 1 20.5 6.5v10"/>',
      fill: '<path fill="currentColor" stroke="none" d="M6.5 5.5h8.5a3 3 0 0 1 3 3V18a3 3 0 0 1-3 3H6.5a3 3 0 0 1-3-3V8.5a3 3 0 0 1 3-3Zm1.5-3h9.5A3.5 3.5 0 0 1 21 6v9.5a1 1 0 0 1-2 0V6a1.5 1.5 0 0 0-1.5-1.5H8a1 1 0 0 1 0-2Z"/>'
    }
  };

  var origIcon = QBUI.icon;
  QBUI.icon = function (name) {
    var m = M3_ICONS[name];
    if (m && m.fill) {
      return '<svg viewBox="0 0 24 24" width="22" height="22" fill="none" stroke="currentColor" stroke-width="1.9" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">' +
        '<g class="ic-line">' + m.line + '</g>' +
        '<g class="ic-fill">' + m.fill + '</g>' +
        '</svg>';
    }
    return origIcon(name);
  };

  // ---------- 3. Global Math Beautifier & Top-Down Zero-Scroll Engine ----------
  function slashToFrac(s) {
    // Replace algebraic a/b with \frac{a}{b} iteratively (outside \text{} placeholders)
    for (var pass = 0; pass < 4; pass++) {
      var next = s.replace(/(\([^()]+\)|\\[A-Za-z]+(?:\{[^{}]*\})*|[A-Za-z0-9_.]+(?:\^[A-Za-z0-9_{}]+)?)\s*\/\s*(\([^()]+\)|\\[A-Za-z]+(?:\{[^{}]*\})*|[A-Za-z0-9_.]+(?:\^[A-Za-z0-9_{}]+)?)/g,
        function (_, a, b) {
          if (a.charAt(0) === '(' && a.charAt(a.length - 1) === ')') a = a.slice(1, -1);
          if (b.charAt(0) === '(' && b.charAt(b.length - 1) === ')') b = b.slice(1, -1);
          return '\\frac{' + a + '}{' + b + '}';
        });
      if (next === s) break;
      s = next;
    }
    return s;
  }

  function beautifyTex(raw) {
    var s = String(raw || '');
    if (!s) return s;

    // Protect \text{...}, \mathrm{...}, \operatorname{...} so units like \text{m/s} stay intact
    var slots = [];
    s = s.replace(/\\(?:text|mathrm|operatorname|textbf)\{[^{}]*\}/g, function (m) {
      slots.push(m);
      return '\u0003T' + (slots.length - 1) + '\u0003';
    });

    if (s.indexOf('/') >= 0 && s.indexOf('\\frac') < 0) {
      s = slashToFrac(s);
    } else if (s.indexOf('/') >= 0) {
      s = slashToFrac(s);
    }

    // Split multi-clause horizontal formulas (comma/semicolon + quad or multiple =) into top-down lines
    if (s.indexOf('\\begin{') < 0) {
      var parts = null;
      if (/[,;]\s*\\q?quad\s*/.test(s)) {
        parts = s.split(/[,;]\s*\\q?quad\s*/);
      } else if (/,/.test(s) && (s.match(/=/g) || []).length >= 2) {
        parts = s.split(/\s*,\s*(?=[^,]*=)/);
      }
      if (parts && parts.length > 1) {
        s = '\\begin{aligned}' + parts.map(function (p) { return p.trim(); }).filter(Boolean).join(' \\\\ ') + '\\end{aligned}';
      }
    }

    s = s.replace(/\u0003T(\d+)\u0003/g, function (_, idx) { return slots[+idx]; });
    return s;
  }

  if (typeof katex !== 'undefined' && katex.render && !katex._reskinWrapped) {
    var origKatexRender = katex.render.bind(katex);
    katex.render = function (src, el, opts) {
      var pretty = beautifyTex(src);
      if (pretty !== src) {
        try {
          var testOpts = Object.assign({}, opts || {}, { throwOnError: true });
          origKatexRender(pretty, el, testOpts);
          return;
        } catch (e) { /* fall back to original TeX */ }
      }
      return origKatexRender(src, el, opts);
    };
    katex._reskinWrapped = true;
  }

  function fitWideMath(root) {
    if (!root) return;
    var els = root.querySelectorAll('.katex-display, .formula-tex .katex');
    for (var i = 0; i < els.length; i++) {
      var el = els[i];
      el.style.fontSize = '';
      var box = el.closest('.formula-tex, .drill-card, .drill-feedback, .card, .md, .group-row') || el.parentElement;
      if (!box) continue;
      var avail = box.clientWidth - 20;
      if (avail > 80 && el.scrollWidth > avail) {
        var ratio = Math.max(0.74, avail / el.scrollWidth);
        el.style.fontSize = (ratio * 100).toFixed(1) + '%';
      }
    }
  }

  var origRenderMd = QBUI.renderMarkdown;
  QBUI.renderMarkdown = function (body) {
    var div = origRenderMd(body);
    // Promote standalone equation paragraphs (only a single .math-slot and whitespace) to display mode
    var ps = div.querySelectorAll('p');
    for (var i = 0; i < ps.length; i++) {
      var p = ps[i];
      var slot = (p.children.length === 1 && p.firstElementChild.classList.contains('math-slot'))
        ? p.firstElementChild : null;
      var onlyMath = !!slot && Array.prototype.every.call(p.childNodes, function (n) {
        return n === slot || (n.nodeType === 3 && !n.nodeValue.trim());
      });
      if (onlyMath) {
        if (!slot.classList.contains('math-display')) {
          var txt = slot.textContent || '';
          if (/[=\/]/.test(txt) || slot.querySelector('.mfrac')) {
            var wrap = document.createElement('div');
            wrap.className = 'math-block-eq';
            slot.classList.add('math-display');
            p.parentNode.insertBefore(wrap, p);
            wrap.appendChild(slot);
            p.remove();
          }
        }
      }
    }
    requestAnimationFrame(function () { fitWideMath(div); });
    return div;
  };

  // ---------- 4. Live KaTeX Expression Box & Drill Workspace ----------
  function findCloseParen(s, openIdx) {
    var d = 0;
    for (var i = openIdx; i < s.length; i++) {
      if (s[i] === '(') d++;
      else if (s[i] === ')') { d--; if (d === 0) return i; }
    }
    return -1;
  }

  function exprToTex(raw, caretPos) {
    var marker = '\u0007';
    var s = raw.slice(0, caretPos) + marker + raw.slice(caretPos);

    // Replace functions
    s = s.replace(/sin\(/g, '\\sin^{\\circ}(')
         .replace(/cos\(/g, '\\cos^{\\circ}(')
         .replace(/tan\(/g, '\\tan^{\\circ}(')
         .replace(/log\(/g, '\\log(')
         .replace(/ln\(/g, '\\ln(');

    // Convert √(...) recursively
    for (var rPass = 0; rPass < 6; rPass++) {
      var ri = s.indexOf('√(');
      if (ri < 0) break;
      var rc = findCloseParen(s, ri + 1);
      if (rc >= 0) {
        s = s.slice(0, ri) + '\\sqrt{' + s.slice(ri + 2, rc) + '}' + s.slice(rc + 1);
      } else {
        s = s.slice(0, ri) + '\\sqrt{' + s.slice(ri + 2) + '}';
        break;
      }
    }
    s = s.replace(/√/g, '\\sqrt{}');

    // Convert ^exponents
    s = s.replace(/\^(\([^()]+\)|[−\-]?[0-9.π\u0007]+)/g, function (_, exp) {
      if (exp.charAt(0) === '(' && exp.charAt(exp.length - 1) === ')') exp = exp.slice(1, -1);
      return '^{' + exp + '}';
    });
    s = s.replace(/\^/g, '^{\\square}');

    // Convert E scientific notation
    s = s.replace(/E([−\-]?[0-9\u0007]+)/g, '\\times 10^{$1}');
    s = s.replace(/E/g, '\\times 10^{\\square}');

    // Convert / into \frac{num}{den} (keep ÷ as inline \div)
    var atomLeft = /(\([^()]+\)|\\(?:sqrt|log|ln)\{[^{}]*\}|\\(?:sin|cos|tan)\^\{\\circ\}\([^()]+\)|\\frac\{[^{}]*\}\{[^{}]*\}|[0-9.π\u0007]+(?:\^\{[^{}]*\})*)$/;
    var atomRight = /^(\([^()]+\)|\\(?:sqrt|log|ln)\{[^{}]*\}|\\(?:sin|cos|tan)\^\{\\circ\}\([^()]+\)|\\frac\{[^{}]*\}\{[^{}]*\}|[−\-]?[0-9.π\u0007]+(?:\^\{[^{}]*\})*)/;
    for (var fPass = 0; fPass < 6; fPass++) {
      var di = s.indexOf('/');
      if (di < 0) break;
      var left = s.slice(0, di), right = s.slice(di + 1);
      var lm = atomLeft.exec(left);
      var rm = atomRight.exec(right);
      var num = lm ? lm[1] : '\\square';
      var den = rm ? rm[1] : '\\square';
      var lCut = lm ? left.slice(0, left.length - num.length) : left;
      var rCut = rm ? right.slice(den.length) : right;
      if (num.charAt(0) === '(' && num.charAt(num.length - 1) === ')') num = num.slice(1, -1);
      if (den.charAt(0) === '(' && den.charAt(den.length - 1) === ')') den = den.slice(1, -1);
      s = lCut + '\\frac{' + num + '}{' + den + '}' + rCut;
    }

    s = s.replace(/÷/g, ' \\div ')
         .replace(/×/g, ' \\times ')
         .replace(/−/g, '-')
         .replace(/π/g, '\\pi ');

    s = s.replace(marker, '\\htmlClass{k-caret}{\\vphantom{0}}');
    return s;
  }

  function syncFieldKatex(box) {
    if (!box || box._syncing || typeof katex === 'undefined') return;
    var disp = box.querySelector('.f-expr');
    if (!disp) return;

    var expr = '', caretPos = 0, seenCaret = false;
    var nodes = disp.childNodes;
    for (var i = 0; i < nodes.length; i++) {
      var n = nodes[i];
      if (n.nodeType !== 1) continue;
      if (n.classList.contains('caret')) { caretPos = expr.length; seenCaret = true; }
      else if (n.classList.contains('ch')) {
        if (n.classList.contains('e10')) expr += 'E';
        else expr += n.textContent || '';
        if (!seenCaret) caretPos = expr.length;
      }
    }

    var isFocused = box.classList.contains('focus');
    var key = (isFocused ? '1:' : '0:') + expr + ':' + caretPos;
    if (box.dataset.katexKey === key) return;
    box.dataset.katexKey = key;
    box._syncing = true;

    try {
      var kWrap = box.querySelector('.f-katex');
      if (!kWrap) {
        kWrap = document.createElement('div');
        kWrap.className = 'f-katex';
        box.appendChild(kWrap);
      }

      if (!expr && !isFocused) {
        kWrap.innerHTML = '<span class="f-placeholder">Tap to enter value or formula</span>';
        box.classList.add('has-katex');
        return;
      }

      try {
        var texStr = exprToTex(expr, isFocused ? caretPos : expr.length);
        katex.render(texStr, kWrap, {
          throwOnError: true,
          displayMode: false,
          trust: function (ctx) { return ctx.command === '\\htmlClass'; },
          strict: false
        });
        box.classList.add('has-katex');
      } catch (e) {
        box.classList.remove('has-katex');
      }
    } finally {
      box._syncing = false;
    }
  }

  function enhanceDrillRun(screen) {
    // 1. Collapsible stem bar for long problems
    var stem = screen.querySelector('.drill-stem');
    if (stem && !stem.dataset.reskinStem && (stem.textContent || '').trim().length > 160) {
      stem.dataset.reskinStem = '1';
      var bar = document.createElement('div');
      bar.className = 'drill-stem-bar';
      bar.innerHTML = '<span class="drill-stem-lbl">Problem</span>';
      var tgl = document.createElement('button');
      tgl.type = 'button';
      tgl.className = 'drill-stem-toggle';
      tgl.textContent = 'Hide problem';
      tgl.addEventListener('click', function () {
        var c = stem.classList.toggle('collapsed');
        tgl.textContent = c ? 'Show problem' : 'Hide problem';
      });
      bar.appendChild(tgl);
      stem.parentNode.insertBefore(bar, stem);
    }

    // 2. Live KaTeX expression boxes
    screen.querySelectorAll('.f-box').forEach(function (box) {
      syncFieldKatex(box);
      if (!box.dataset.reskinObs) {
        box.dataset.reskinObs = '1';
        var fObs = new MutationObserver(function () { syncFieldKatex(box); });
        fObs.observe(box, { attributes: true, attributeFilter: ['class'] });
        var disp = box.querySelector('.f-expr');
        if (disp) fObs.observe(disp, { childList: true, subtree: true });
      }
    });

    // 3. Smart auto-shift when keypad opens or focus changes
    var pad = screen.querySelector('.keypad');
    if (pad && !pad.dataset.reskinObs) {
      pad.dataset.reskinObs = '1';
      var shiftIntoView = function () {
        var spacer = screen.querySelector('.pad-spacer');
        var isOpen = pad.classList.contains('open');
        if (spacer) spacer.style.height = (isOpen ? (pad.offsetHeight || 340) + 120 : 120) + 'px';
        if (!isOpen) return;
        var fbox = screen.querySelector('.f-box.focus');
        if (!fbox) return;
        var row = fbox.closest('.f-row') || fbox;
        setTimeout(function () {
          var rect = row.getBoundingClientRect();
          var padH = pad.offsetHeight || 320;
          var topSafe = 66;
          var availBottom = window.innerHeight - padH - 18;
          if (rect.bottom > availBottom || rect.top < topSafe) {
            var targetY = window.scrollY + rect.top - (topSafe + Math.max(20, (availBottom - topSafe - rect.height) * 0.45));
            window.scrollTo({ top: Math.max(0, targetY), behavior: 'smooth' });
          }
        }, 60);
      };
      var pObs = new MutationObserver(shiftIntoView);
      pObs.observe(pad, { attributes: true, attributeFilter: ['class'] });
      screen.addEventListener('click', function (e) {
        if (e.target && e.target.closest && e.target.closest('.f-box, .scratch-chip, [data-k="next"]')) {
          setTimeout(shiftIntoView, 40);
        }
      });
      shiftIntoView();
    }

    // 4. Promote math inside drill-hint / drill-reveal / drill-work
    screen.querySelectorAll('.drill-hint, .drill-reveal, .drill-work').forEach(function (blk) {
      if (blk.dataset.reskinMath) return;
      blk.dataset.reskinMath = '1';
      fitWideMath(blk);
    });
  }

  // ---------- 5. Library "Lesson Reviewers" vs Review Tab + Uniform Archiving ----------
  function makeArchiveBtn(key, label, onDone) {
    var b = document.createElement('button');
    b.type = 'button';
    b.className = 'archive-btn';
    b.textContent = 'Archive';
    b.setAttribute('aria-label', 'Archive ' + label);
    b.addEventListener('click', function (e) {
      e.preventDefault();
      e.stopPropagation();
      setArchived(key, true, label);
      QBUI.toast('Archived “' + label + '”');
      if (onDone) onDone();
    });
    return b;
  }

  function renderArchivedDrawer(container, items, onRestore) {
    if (!items.length) return;
    var old = container.querySelector('.archived-fold');
    if (old) old.remove();
    var det = document.createElement('details');
    det.className = 'pick-subject fold-subject archived-fold';
    det.innerHTML = '<summary><span class="grow">Archived</span><span class="count">' + items.length + '</span></summary>';
    var g = document.createElement('div');
    g.className = 'group';
    items.forEach(function (it) {
      var row = document.createElement('div');
      row.className = 'group-row';
      row.innerHTML = '<div class="grow"><span class="title">' + QBUI.esc(it.label) + '</span></div>';
      var rb = document.createElement('button');
      rb.type = 'button';
      rb.className = 'capsule';
      rb.textContent = 'Restore';
      rb.addEventListener('click', function () {
        setArchived(it.key, false);
        QBUI.toast('Restored');
        onRestore();
      });
      row.appendChild(rb);
      g.appendChild(row);
    });
    det.appendChild(g);
    container.appendChild(det);
  }

  function findPackHeadingId(note, needles) {
    var lines = String(note.body || '').split('\n');
    var seen = {};
    for (var i = 0; i < lines.length; i++) {
      var m = /^#{2,3}\s+(.+?)\s*$/.exec(lines[i]);
      if (!m) continue;
      var txt = m[1].replace(/\$([^$]+)\$/g, '$1');
      var slug = QBUI.slugify(txt) || 'section';
      if (seen[slug]) { seen[slug]++; slug += '-' + seen[slug]; } else seen[slug] = 1;
      var low = txt.toLowerCase();
      for (var k = 0; k < needles.length; k++) {
        if (low.indexOf(needles[k]) >= 0) return slug;
      }
    }
    return '';
  }

  var _libRevOpen = {};
  function libRevYearOf(semName) {
    var m = /^(\d+\s*(?:st|nd|rd|th)\s+Year)/i.exec(semName || '');
    return m ? m[1] : (semName || 'Other');
  }

  function enhanceLibraryScreen(screen) {
    if (screen.querySelector('.lib-reviewers-section')) return;
    var revBlock = screen.querySelector('.lib-reviewers');
    if (!revBlock || typeof QBStore === 'undefined' || !QBStore.state) return;

    var packs = (QBStore.state.primers || []).filter(function (n) { return n.kind === 'pack'; });
    var bySubj = {};
    packs.forEach(function (n) {
      var s = n.subject || 'Other';
      (bySubj[s] = bySubj[s] || []).push(n);
    });

    // Map subjects into Year-level buckets matching Subjects below
    var sems = (QBStore.state._taxonomy && QBStore.state._taxonomy.semesters && QBStore.state._taxonomy.semesters.length)
      ? QBStore.state._taxonomy.semesters
      : (QBStore.state.outlineTree || []);
    var years = [], byYear = {}, seenSubj = {}, order = 0;
    sems.forEach(function (sem) {
      var yName = libRevYearOf(sem.name);
      if (!byYear[yName]) { byYear[yName] = { year: yName, subjects: [] }; years.push(byYear[yName]); }
      (sem.courses || []).forEach(function (c) {
        if (seenSubj[c.name] || !bySubj[c.name]) return;
        seenSubj[c.name] = 1;
        byYear[yName].subjects.push({ name: c.name, order: order++, packs: bySubj[c.name] });
      });
    });
    Object.keys(bySubj).sort(QBUI.cmpText).forEach(function (sName) {
      if (seenSubj[sName]) return;
      if (!byYear['Other']) { byYear['Other'] = { year: 'Other', subjects: [] }; years.push(byYear['Other']); }
      byYear['Other'].subjects.push({ name: sName, order: order++, packs: bySubj[sName] });
    });

    var section = document.createElement('div');
    section.className = 'lib-reviewers-section';

    var head = document.createElement('div');
    head.className = 'section-label big list-head lib-rev-heading';
    var hSpan = document.createElement('span');
    hSpan.textContent = 'Lesson Reviewers';
    head.appendChild(hSpan);

    var bodyWrap = document.createElement('div');
    var revSort = QBUI.sortControl({
      key: 'libReviewers',
      options: [['order', 'Program order'], ['az', 'Name A–Z'], ['packs', 'Most packs']],
      onChange: function () { paintRevYears(); }
    });
    head.appendChild(revSort.el);
    section.appendChild(head);
    section.appendChild(bodyWrap);

    function buildSubjectAcc(subjName, rawItems) {
      var items = rawItems.slice().sort(function (a, b) {
        var ao = typeof a.order === 'number', bo = typeof b.order === 'number';
        if (ao && bo && a.order !== b.order) return a.order - b.order;
        if (ao !== bo) return ao ? -1 : 1;
        return QBUI.cmpText(a.lesson || a.num || a.title, b.lesson || b.num || b.title);
      });
      var acc = document.createElement('div');
      acc.className = 'acc';
      var hBtn = document.createElement('button');
      hBtn.type = 'button';
      hBtn.className = 'row-item acc-head';
      hBtn.innerHTML = '<div class="grow"><span class="title">' + QBUI.esc(subjName) + '</span>' +
        '<span class="sub">' + items.length + (items.length === 1 ? ' pack' : ' packs') + '</span></div>' +
        '<span class="chev">›</span>';
      var kids = document.createElement('div');
      kids.className = 'acc-children';
      kids.style.display = 'none';

      hBtn.addEventListener('click', function () {
        var open = !hBtn.classList.contains('open');
        hBtn.classList.toggle('open', open);
        kids.style.display = open ? '' : 'none';
        if (open && !kids.dataset.built) {
          kids.dataset.built = '1';
          var rl = document.createElement('div');
          rl.className = 'row-list';
          items.forEach(function (n) {
            var row = document.createElement('div');
            row.className = 'row-item rev-row';
            var openBtn = document.createElement('button');
            openBtn.type = 'button';
            openBtn.className = 'grow rev-open';
            openBtn.innerHTML = '<span class="title">' + QBUI.esc(n.title) + '</span>' +
              (n.lesson ? '<span class="sub">' + QBUI.esc(n.lesson) + '</span>' : '');
            openBtn.addEventListener('click', function () { QBUI.go(QBUI.noteHref(n)); });
            row.appendChild(openBtn);

            var fSlug = findPackHeadingId(n, ['appendix a', 'formula sheet', 'formulas']);
            if (fSlug) {
              var fBtn = document.createElement('button');
              fBtn.type = 'button';
              fBtn.className = 'capsule';
              fBtn.textContent = 'Formulas';
              fBtn.addEventListener('click', function () {
                QBUI.go('#/article?path=' + encodeURIComponent(n.path) + '&sec=' + encodeURIComponent(fSlug));
              });
              row.appendChild(fBtn);
            } else {
              var ch = document.createElement('span');
              ch.className = 'chev';
              row.appendChild(ch);
            }
            rl.appendChild(row);
          });
          kids.appendChild(rl);
        }
      });

      acc.appendChild(hBtn);
      acc.appendChild(kids);
      return acc;
    }

    function paintRevYears() {
      bodyWrap.innerHTML = '';
      if (!packs.length) {
        var emp = document.createElement('div');
        emp.className = 'group';
        emp.innerHTML = '<div class="group-row"><div class="grow"><span class="title">No library packs yet</span></div></div>';
        bodyWrap.appendChild(emp);
        return;
      }
      var how = revSort.value();
      years.forEach(function (y) {
        if (!y.subjects.length) return;
        var list = y.subjects.slice().sort(function (a, b) {
          if (how === 'az') return QBUI.cmpText(a.name, b.name);
          if (how === 'packs') return (b.packs.length - a.packs.length) || (a.order - b.order);
          return a.order - b.order;
        });
        var det = document.createElement('details');
        det.className = 'pick-subject fold-subject year-group lib-rev-year';
        det.innerHTML = '<summary><span class="grow">' + QBUI.esc(y.year) + '</span>' +
          '<span class="count">' + list.length + '</span></summary>';
        if (_libRevOpen[y.year]) det.open = true;
        det.addEventListener('toggle', function () { _libRevOpen[y.year] = det.open; });

        var foldBody = document.createElement('div');
        foldBody.className = 'fold-body';
        var rl = document.createElement('div');
        rl.className = 'row-list';
        list.forEach(function (s) { rl.appendChild(buildSubjectAcc(s.name, s.packs)); });
        foldBody.appendChild(rl);
        det.appendChild(foldBody);
        bodyWrap.appendChild(det);
      });
    }

    paintRevYears();
    revBlock.parentNode.replaceChild(section, revBlock);
  }

  function enhanceReviewScreen(screen) {
    if (screen.querySelector('.empty-semester-card')) return;
    var labels = screen.querySelectorAll('.section-label');
    if (labels.length < 2) return;

    // 1. Out-of-semester handling for Reviewers section (first section)
    var revLabel = labels[0];
    var revBox = revLabel.nextElementSibling;
    if (revLabel && revBox) {
      var revSpan = revLabel.querySelector('span');
      if (revSpan) revSpan.textContent = 'Current Semester Lessons';
      var sortEl = revLabel.querySelector('.sort-pill');
      if (sortEl) sortEl.style.display = 'none';

      // Change any "Drill" buttons inside past reviewers to "Review"
      revBox.querySelectorAll('.rev-row .capsule').forEach(function (b) {
        if (b.textContent === 'Drill') b.textContent = 'Review';
      });

      var pastCount = revBox.querySelectorAll('.rev-row').length;
      var oldChildren = Array.prototype.slice.call(revBox.children);
      revBox.innerHTML = '';

      var card = document.createElement('div');
      card.className = 'empty-semester-card';
      card.innerHTML = '<div class="empty-semester-title">Out of semester</div>' +
        '<div class="empty-semester-sub">Active class lessons and quick reviews will appear here when the semester resumes.</div>';
      revBox.appendChild(card);

      if (pastCount > 0) {
        var pastDet = document.createElement('details');
        pastDet.className = 'pick-subject fold-subject archived-fold';
        pastDet.style.marginTop = '8px';
        pastDet.innerHTML = '<summary><span class="grow">Past semester reviewers</span><span class="count">' + pastCount + '</span></summary>';
        var pWrap = document.createElement('div');
        pWrap.style.padding = '0 10px 10px';
        oldChildren.forEach(function (c) {
          if (c && c.tagName === 'DETAILS') c.open = false;
          pWrap.appendChild(c);
        });
        pastDet.appendChild(pWrap);
        revBox.appendChild(pastDet);
      }
    }

    // 2. Lesson Practice Sets (second section) + Archive support
    var drLabel = labels[1];
    var drBox = drLabel && drLabel.nextElementSibling;
    if (drLabel && drBox) {
      var drSpan = drLabel.querySelector('span');
      if (drSpan) drSpan.textContent = 'Lesson Practice Sets';
      var archivedList = [];
      drBox.querySelectorAll(':scope > .fold-subject').forEach(function (det) {
        var titleEl = det.querySelector('summary .grow');
        var name = titleEl ? titleEl.textContent : '';
        var key = 'rev:' + name;
        if (isArchived(key)) {
          det.style.display = 'none';
          archivedList.push({ key: key, label: name });
        } else {
          var sum = det.querySelector('summary');
          if (sum && !sum.querySelector('.archive-btn')) {
            sum.insertBefore(makeArchiveBtn(key, name, function () {
              var emp = screen.querySelector('.empty-semester-card');
              if (emp) emp.remove();
              QBUI.navigate();
            }), sum.querySelector('.count'));
          }
        }
      });
      renderArchivedDrawer(drBox, archivedList, function () {
        QBUI.navigate();
      });
    }
  }

  function enhanceSetListArchive(screen, prefix, listSelector) {
    var list = screen.querySelector(listSelector);
    if (!list || list.dataset.reskinArch) return;
    var rows = list.querySelectorAll(':scope > .set-row2');
    if (!rows.length) return;
    list.dataset.reskinArch = '1';

    var archivedList = [];
    rows.forEach(function (row, idx) {
      var titleEl = row.querySelector('.title');
      var name = titleEl ? titleEl.textContent.trim() : '';
      if (!name || (prefix === 'cards:' && idx === 0 && name === 'All cards')) return;
      var key = prefix + name;
      if (isArchived(key)) {
        row.style.display = 'none';
        archivedList.push({ key: key, label: name });
      } else {
        var btn = makeArchiveBtn(key, name, function () {
          list.dataset.reskinArch = '';
          enhanceSetListArchive(screen, prefix, listSelector);
        });
        var more = row.querySelector('.more-btn, .more-gap');
        if (more) row.insertBefore(btn, more);
        else row.appendChild(btn);
      }
    });
    renderArchivedDrawer(screen, archivedList, function () { QBUI.navigate(); });
  }

  // ---------- 6. Settings: Embedded 2027 Studio inside Appearance ----------
  function enhanceSettingsScreen(screen) {
    if (screen.querySelector('.studio-settings')) return;
    var labels = screen.querySelectorAll('.section-label');
    var appLabel = null;
    for (var i = 0; i < labels.length; i++) {
      if (labels[i].textContent.trim().toLowerCase() === 'appearance') { appLabel = labels[i]; break; }
    }
    var insertAfter = appLabel && appLabel.nextElementSibling ? appLabel.nextElementSibling : screen.firstElementChild;

    var box = document.createElement('div');
    box.className = 'studio-settings';
    box.innerHTML =
      '<div class="studio-section" style="margin-top:0;">' +
        '<div class="studio-lbl">Color Palette</div>' +
        '<div class="studio-swatches" role="group" aria-label="Color palette">' +
          '<button type="button" class="swatch-btn" data-set-palette="cobalt"><span class="swatch-orb" style="background:linear-gradient(135deg,#8ab4f8,#4285f4)"></span><span>Cobalt</span></button>' +
          '<button type="button" class="swatch-btn" data-set-palette="sage"><span class="swatch-orb" style="background:linear-gradient(135deg,#78dc9d,#22a06b)"></span><span>Sage</span></button>' +
          '<button type="button" class="swatch-btn" data-set-palette="coral"><span class="swatch-orb" style="background:linear-gradient(135deg,#ff8fa3,#e60023)"></span><span>Coral</span></button>' +
          '<button type="button" class="swatch-btn" data-set-palette="iris"><span class="swatch-orb" style="background:linear-gradient(135deg,#c7a7ff,#7c4dff)"></span><span>Iris</span></button>' +
        '</div>' +
      '</div>' +
      '<div class="studio-section" style="margin-top:12px;">' +
        '<div class="studio-lbl">Motion Feel</div>' +
        '<div class="studio-pills" role="group" aria-label="Motion feel">' +
          '<button type="button" class="studio-pill" data-set-motion="spring">Jumpy Spring</button>' +
          '<button type="button" class="studio-pill" data-set-motion="fluid">Smooth Fluid</button>' +
        '</div>' +
      '</div>' +
      (isDesktopFrameAllowed() ? '<div class="studio-section studio-frame-row" style="margin-top:12px;">' +
        '<div class="studio-lbl">Desktop Viewport</div>' +
        '<div class="studio-pills" role="group" aria-label="Viewport layout">' +
          '<button type="button" class="studio-pill" data-set-frame="phone">Phone Frame</button>' +
          '<button type="button" class="studio-pill" data-set-frame="wide">Full Width</button>' +
        '</div>' +
      '</div>' : '');

    box.addEventListener('click', function (e) {
      var p = e.target.closest('[data-set-palette]');
      if (p) { state.palette = p.getAttribute('data-set-palette'); lsSet('qb_reskin_palette', state.palette); applyStudioState(); return; }
      var mt = e.target.closest('[data-set-motion]');
      if (mt) { state.motion = mt.getAttribute('data-set-motion'); lsSet('qb_reskin_motion', state.motion); applyStudioState(); return; }
      var fr = e.target.closest('[data-set-frame]');
      if (fr) { state.frame = fr.getAttribute('data-set-frame'); lsSet('qb_reskin_frame', state.frame); applyStudioState(); }
    });

    if (insertAfter && insertAfter.parentNode) {
      insertAfter.parentNode.insertBefore(box, insertAfter.nextSibling);
    } else {
      screen.appendChild(box);
    }
    syncStudioButtons();
  }

  // ---------- 6b. Card Session / Question View: Bottom Tags + Google Look-up FAB ----------
  function enhanceCardScreen(screen) {
    // Move .tagrow to the bottom of .ak-card / .fc-card (or card container)
    var tagRow = screen.querySelector('.tagrow');
    if (tagRow && !tagRow.dataset.reskinBottom) {
      var cardHost = tagRow.closest('.ak-card, .fc-card') || screen;
      tagRow.dataset.reskinBottom = '1';
      cardHost.appendChild(tagRow);
    }
    // Transform .why-btn into floating Google/magnifying-glass FAB bubble
    var why = screen.querySelector('.why-btn');
    if (why && !why.classList.contains('why-fab')) {
      why.classList.add('why-fab');
      why.setAttribute('aria-label', 'Look up why this is the answer');
      why.setAttribute('title', 'Look up why this is the answer');
      why.innerHTML =
        '<svg viewBox="0 0 24 24" width="24" height="24" aria-hidden="true">' +
          '<path fill="#4285F4" d="M21.8 12.2c0-.7-.1-1.4-.2-2H12v3.8h5.5c-.2 1.2-1 2.3-2.1 3v2.5h3.4c2-1.8 3-4.5 3-7.3z"/>' +
          '<path fill="#34A853" d="M12 22c2.8 0 5.1-.9 6.8-2.5l-3.4-2.5c-.9.6-2.1 1-3.4 1-2.6 0-4.8-1.8-5.6-4.1H2.9v2.6C4.6 19.8 8 22 12 22z"/>' +
          '<path fill="#FBBC05" d="M6.4 13.9c-.2-.6-.3-1.2-.3-1.9s.1-1.3.3-1.9V7.5H2.9C2.3 8.8 2 10.4 2 12s.3 3.2.9 4.5l3.5-2.6z"/>' +
          '<path fill="#EA4335" d="M12 6c1.5 0 2.9.5 3.9 1.5l2.9-2.9C17.1 2.9 14.8 2 12 2 8 2 4.6 4.2 2.9 7.5l3.5 2.6C7.2 7.8 9.4 6 12 6z"/>' +
        '</svg>';
    }
  }

  // ---------- 7. Floating Bottom Dock Indicator ----------
  function updateNavIndicator() {
    var nav = document.getElementById('bottomNav');
    if (!nav || nav.style.display === 'none') return;
    var ind = nav.querySelector('.nav-indicator');
    var active = nav.querySelector('button.active');
    if (!ind) return;
    if (!active) { ind.style.opacity = '0'; return; }
    var navRect = nav.getBoundingClientRect();
    var btnRect = active.getBoundingClientRect();
    if (!btnRect.width) return;
    ind.style.width = btnRect.width + 'px';
    ind.style.transform = 'translateX(' + (btnRect.left - navRect.left) + 'px)';
    ind.style.opacity = '1';
  }

  // ---------- 8. View Transitions + Universal Back Scroll Memory ----------
  var supportsVT = typeof document.startViewTransition === 'function';
  if (supportsVT) docEl.classList.add('vt-ready');

  var _navHint = null;
  var _prevRoute = null;
  var _prevHash = null;
  var _booted = false;
  var _scrollMap = {};
  var _restoreObs = null;

  function saveCurrentScroll() {
    if (_prevHash) _scrollMap[_prevHash] = window.scrollY || window.pageYOffset || 0;
  }

  var origGo = QBUI.go, origLeave = QBUI.leave, origUp = QBUI.up, origTab = QBUI.tab, origSwap = QBUI.swap;
  QBUI.go = function (h) { saveCurrentScroll(); _navHint = 'forward'; return origGo(h); };
  QBUI.leave = function (fb) { saveCurrentScroll(); _navHint = 'backward'; return origLeave(fb); };
  QBUI.up = function (h) { saveCurrentScroll(); _navHint = 'backward'; return origUp(h); };
  QBUI.tab = function (h) { saveCurrentScroll(); _navHint = 'tab'; return origTab(h); };
  QBUI.swap = function (h) { saveCurrentScroll(); _navHint = 'swap'; return origSwap(h); };

  function clearMorphClasses() {
    document.querySelectorAll('.vt-morph').forEach(function (el) {
      el.classList.remove('vt-morph');
    });
  }

  function restoreScrollPosition(targetY) {
    if (!targetY || targetY <= 0) return;
    if (_restoreObs) { _restoreObs.disconnect(); _restoreObs = null; }
    var cancelled = false;
    var cancel = function () { cancelled = true; if (_restoreObs) { _restoreObs.disconnect(); _restoreObs = null; } };
    window.addEventListener('wheel', cancel, { once: true, passive: true });
    window.addEventListener('touchstart', cancel, { once: true, passive: true });

    var apply = function () {
      if (cancelled) return;
      if (document.documentElement.scrollHeight >= targetY + window.innerHeight * 0.4) {
        window.scrollTo(0, targetY);
      }
    };
    apply();
    requestAnimationFrame(apply);
    var screen = document.getElementById('screen');
    if (screen) {
      _restoreObs = new MutationObserver(apply);
      _restoreObs.observe(screen, { childList: true, subtree: true });
      setTimeout(function () { if (_restoreObs) { _restoreObs.disconnect(); _restoreObs = null; } }, 450);
    }
  }

  function applyStagger() {
    var screen = document.getElementById('screen');
    if (!screen) return;
    var items = screen.querySelectorAll(
      '.hero, .tile, .continue-card, .fold-subject, .pick-subject, .group > .group-row, .row-list > .row-item, .card'
    );
    var idx = 0;
    for (var i = 0; i < items.length && idx < 10; i++) {
      var el = items[i];
      if (el.closest && el.closest('details:not([open])')) continue;
      el.style.setProperty('--stagger-i', String(idx++));
      el.classList.add('spring-in');
    }
  }

  function routeFocusIfSafe() {
    var screen = document.getElementById('screen');
    if (screen && screen.querySelector('input[type="search"], input[autofocus]')) return;
    var title = document.getElementById('screenTitle');
    if (title && title.focus) {
      try { title.focus({ preventScroll: true }); } catch (e) { title.focus(); }
    }
  }

  function computeTransitionType(nextPath, nextHash) {
    var hint = _navHint;
    _navHint = null;

    if (!_booted) return null;
    if (nextHash === _prevHash && nextPath === 'cards/session') return 'card';

    var prevBase = _prevRoute ? (TAB_OF[_prevRoute.split('/')[0]] || _prevRoute.split('/')[0]) : null;
    var nextBase = TAB_OF[nextPath.split('/')[0]] || nextPath.split('/')[0];
    var prevTop = _prevRoute && TOP_LEVEL.indexOf(_prevRoute) !== -1;
    var nextTop = TOP_LEVEL.indexOf(nextPath) !== -1;

    if (prevTop && nextTop && prevBase !== nextBase) {
      return (TAB_ORDER[nextBase] || 0) > (TAB_ORDER[prevBase] || 0) ? 'tab-right' : 'tab-left';
    }
    if (hint === 'backward') return 'backward';
    if (hint === 'forward') return 'forward';
    if (prevTop && !nextTop) return 'forward';
    if (!prevTop && nextTop) return 'backward';
    if (nextPath === 'cards/session' || nextPath === 'practice' || nextPath === 'drill/run' || nextPath === 'driller/run') {
      return hint === 'swap' ? 'card' : 'forward';
    }
    return 'fade';
  }

  var _inPostRender = false;
  function runPostRender(path) {
    if (_inPostRender) return;
    var screen = document.getElementById('screen');
    if (!screen) return;
    _inPostRender = true;
    try {
      syncTopbarHeight();
      if (path === 'settings') enhanceSettingsScreen(screen);
      if (path === 'primers') enhanceLibraryScreen(screen);
      if (path === 'review') enhanceReviewScreen(screen);
      if (path === 'cards') enhanceSetListArchive(screen, 'cards:', '.setlist2');
      if (path === 'driller') enhanceSetListArchive(screen, 'driller:', '.group');
      if (path === 'drill/run' || path === 'driller/run') enhanceDrillRun(screen);
      if (path === 'cards/session' || path === 'practice' || path === 'q') enhanceCardScreen(screen);
      fitWideMath(screen);
    } finally {
      _inPostRender = false;
    }
  }

  // Observe async screen renders (primers, review, driller, cards, drill/run, cards/session)
  var _screenObs = null;
  function attachScreenObserver() {
    var screen = document.getElementById('screen');
    if (!screen || _screenObs) return;
    var pending = false;
    _screenObs = new MutationObserver(function (muts) {
      if (_inPostRender || pending) return;
      var relevant = false;
      for (var i = 0; i < muts.length; i++) {
        var t = muts[i].target;
        if (t && t.closest && (t.closest('.f-katex') || t.closest('.ink-ripple'))) continue;
        relevant = true;
        break;
      }
      if (!relevant) return;
      pending = true;
      requestAnimationFrame(function () {
        pending = false;
        runPostRender(QBUI.parseHash().path);
      });
    });
    _screenObs.observe(screen, { childList: true, subtree: true });
  }

  var _activeVT = null;
  var origNavigate = QBUI.navigate;
  QBUI.navigate = function () {
    saveCurrentScroll();
    var parsed = QBUI.parseHash();
    var nextPath = parsed.path;
    var nextHash = location.hash || '#/home';
    var tType = computeTransitionType(nextPath, nextHash);
    var skipStagger = (nextPath === 'cards/session' && nextHash === _prevHash);
    var savedScrollY = (tType === 'backward') ? (_scrollMap[nextHash] || 0) : 0;

    _prevRoute = nextPath;
    _prevHash = nextHash;
    _booted = true;

    if (_activeVT) {
      try { _activeVT.skipTransition(); } catch (e) {}
      _activeVT = null;
    }

    function runUpdate() {
      origNavigate();
      var screen = document.getElementById('screen');
      if ((location.hash || '#/home') !== nextHash || (screen && screen.childNodes.length === 0)) {
        if (_activeVT) {
          try { _activeVT.skipTransition(); } catch (e) {}
        }
        return;
      }
      if (!skipStagger) applyStagger();
      runPostRender(nextPath);
      attachScreenObserver();
      if (savedScrollY > 0) restoreScrollPosition(savedScrollY);
      requestAnimationFrame(updateNavIndicator);
    }

    var reduced = REDUCED_MQ && REDUCED_MQ.matches;
    if (!supportsVT || reduced || !tType) {
      clearMorphClasses();
      runUpdate();
      routeFocusIfSafe();
      return;
    }

    var vt;
    try {
      vt = document.startViewTransition({ update: runUpdate, types: [tType] });
    } catch (e) {
      vt = document.startViewTransition(runUpdate);
    }
    _activeVT = vt || null;
    if (vt && vt.finished) {
      vt.finished.finally(function () {
        if (_activeVT === vt) _activeVT = null;
        clearMorphClasses();
        if (savedScrollY > 0) restoreScrollPosition(savedScrollY);
        routeFocusIfSafe();
      });
    } else {
      _activeVT = null;
      clearMorphClasses();
    }
  };

  // ---------- 9. Tactile Ink Ripple ----------
  var RIPPLE_SEL = '.btn, .tile, .group-row, .row-item, .choice, .capsule, .continue-card, .drill-banner, .cb-chip, .key, .ak-show, .ak-grades button, .iconbtn, nav.bottom button, .sh-item, .studio-pill, .archive-btn';

  document.addEventListener('pointerdown', function (e) {
    if (e.button && e.button !== 0) return;
    if (REDUCED_MQ && REDUCED_MQ.matches) return;
    var target = e.target && e.target.closest ? e.target.closest(RIPPLE_SEL) : null;
    if (!target || target.disabled) return;

    var rect = target.getBoundingClientRect();
    if (!rect.width || !rect.height) return;
    var size = Math.max(rect.width, rect.height) * 1.15;
    var rip = document.createElement('span');
    rip.className = 'ink-ripple';
    rip.style.width = size + 'px';
    rip.style.height = size + 'px';
    rip.style.left = (e.clientX - rect.left) + 'px';
    rip.style.top = (e.clientY - rect.top) + 'px';
    target.appendChild(rip);

    var cleaned = false;
    function cleanup() {
      if (cleaned) return;
      cleaned = true;
      if (rip.parentNode) rip.parentNode.removeChild(rip);
    }
    rip.addEventListener('animationend', cleanup, { once: true });
    setTimeout(cleanup, 600);
  }, { passive: true });

  // ---------- 10. Scroll Tracking & Condensing Header Fallback ----------
  var supportsScrollTimeline = window.CSS && CSS.supports &&
    CSS.supports('(animation-timeline: scroll()) and (animation-range: 0% 100%)');

  window.addEventListener('scroll', function () {
    saveCurrentScroll();
    if (!supportsScrollTimeline) {
      document.body.classList.toggle('header-condensed', (window.scrollY || window.pageYOffset || 0) > 28);
    }
  }, { passive: true });

  window.addEventListener('resize', function () {
    requestAnimationFrame(function () {
      document.body.classList.toggle('phone-frame', isDesktopFrameAllowed() && state.frame === 'phone');
      syncTopbarHeight();
      updateNavIndicator();
      fitWideMath(document.getElementById('screen'));
    });
  }, { passive: true });

  if (document.fonts && document.fonts.ready) {
    document.fonts.ready.then(function () { requestAnimationFrame(updateNavIndicator); });
  }

  if (document.readyState === 'loading') {
    document.addEventListener('DOMContentLoaded', applyStudioState);
  } else {
    applyStudioState();
  }
})();
