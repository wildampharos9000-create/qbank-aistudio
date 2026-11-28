/* Drills: step-by-step numeric practice with an on-screen calculator keypad.
 *
 * Data: data/drills.json  { drills: [ { id, title, lesson, subject, reviewer,
 *   sections: [ { title, items: [ item ] } ] } ] }
 *   numeric item: { id, type:'numeric', title?, stem, given?, parts: [ { ask, hint, work,
 *                   answers: [ { label (TeX), value, unit, tol (relative) | int:true, dp } ] } ] }
 *   recall item:  { id, type:'recall', ask, reveal }
 *   numeric item with fresh numbers every time it is shown (no fixed values to memorise):
 *     vars:   { rp: { min: 6, max: 14, step: 2 }, Pr1: { pick: [1.386, 1.2311] } }
 *     calc:   { Pr2: "rp*Pr1", eta: "1 - 1/rp^0.2857" }      worked out in this order
 *     ensure: [ "Pr2 > 5" ]                                    optional; numbers are redrawn until all hold
 *     In stem, given, ask, hint and work write {{rp}} or {{Pr2:2}} (2 decimal places) to show a value.
 *     An answer's value is then a name or a formula: { label, value: "Pr2", unit, dp }.
 *     Formulas: + - * / ^ ( ), sqrt ln log exp abs min max round(x, dp), sin cos tan (radians),
 *     sind cosd tand (degrees), asin acos atan, pi.
 * Progress: kv 'drillProgress' = { drillId: { itemId: { ok, tries, at } } }
 */
var QBDrill = (function () {
  'use strict';
  var h = QBUI.h, toast = QBUI.toast;
  var _drills = null;           // id -> drill
  var _prog = null;             // drillProgress
  var _run = null;              // active run

  // ---------- data ----------
  function load() {
    if (_drills) return Promise.resolve(_drills);
    var pData = fetch('data/drills.json').then(function (r) { if (!r.ok) throw new Error('HTTP ' + r.status); return r.json(); })
      .catch(function () { return { drills: [] }; });
    var pProg = QBDB.get('kv', 'drillProgress').then(function (v) { return v || {}; });
    return Promise.all([pData, pProg]).then(function (r) {
      _drills = {};
      (r[0].drills || []).forEach(function (d) { _drills[d.id] = d; });
      _prog = r[1];
      return _drills;
    });
  }
  function list() { return _drills ? Object.keys(_drills).map(function (k) { return _drills[k]; }) : []; }
  function saveProg() { return QBDB.set('kv', 'drillProgress', _prog); }
  function progOf(id) { return (_prog[id] = _prog[id] || {}); }
  function allItems(d) {
    var out = [];
    d.sections.forEach(function (s, si) { s.items.forEach(function (it) { out.push({ sec: si, item: it }); }); });
    return out;
  }
  function stats(d, items) {
    var p = progOf(d.id), done = 0, right = 0;
    (items || allItems(d)).forEach(function (x) {
      var r = p[x.item.id];
      if (r) { done++; if (r.ok) right++; }
    });
    return { done: done, right: right, total: (items || allItems(d)).length };
  }

  // ---------- math ----------
  // Expressions as typed on the keypad: + − × ÷ ^ ( ) √ ln log sin cos tan (degrees) π E (×10^n), implicit ×.
  function evaluate(src) {
    var s = String(src || '').replace(/\s+/g, '');
    if (!s) return NaN;
    var toks = [], i = 0, m;
    while (i < s.length) {
      var rest = s.slice(i);
      if ((m = /^(\d+\.?\d*|\.\d+)(E[−\-+]?\d+)?/.exec(rest))) {
        toks.push({ t: 'n', v: parseFloat(m[0].replace('−', '-')) }); i += m[0].length; continue;
      }
      if ((m = /^(ln|log|√|sin|cos|tan)/.exec(rest))) { toks.push({ t: 'f', v: m[0] }); i += m[0].length; continue; }
      var c = s[i];
      if (c === 'π') { toks.push({ t: 'n', v: Math.PI }); i++; continue; }
      if ('+−-×*÷/^()'.indexOf(c) >= 0) {
        toks.push({ t: 'o', v: c === '−' ? '-' : c === '×' ? '*' : c === '÷' ? '/' : c }); i++; continue;
      }
      return NaN;
    }
    var p = 0;
    function peek() { return toks[p]; }
    function isStart(t) { return t && (t.t === 'n' || t.t === 'f' || (t.t === 'o' && t.v === '(')); }
    function expr() {
      var v = term();
      while (peek() && peek().t === 'o' && (peek().v === '+' || peek().v === '-')) {
        var o = toks[p++].v, r = term();
        v = o === '+' ? v + r : v - r;
      }
      return v;
    }
    function term() {
      var v = unary();
      for (;;) {
        var t = peek();
        if (t && t.t === 'o' && (t.v === '*' || t.v === '/')) { p++; var r = unary(); v = t.v === '*' ? v * r : v / r; }
        else if (isStart(t)) v = v * unary();           // implicit multiplication: 2(3), 2π, 3√(2)
        else return v;
      }
    }
    function unary() {
      var t = peek();
      if (t && t.t === 'o' && (t.v === '-' || t.v === '+')) { p++; var v = unary(); return t.v === '-' ? -v : v; }
      return power();
    }
    function power() {
      var b = primary();
      var t = peek();
      if (t && t.t === 'o' && t.v === '^') { p++; return Math.pow(b, unary()); }
      return b;
    }
    function primary() {
      var t = toks[p++];
      if (!t) throw 0;
      if (t.t === 'n') return t.v;
      if (t.t === 'f') {
        var arg;
        if (peek() && peek().v === '(') { p++; arg = expr(); if (peek() && peek().v === ')') p++; }
        else arg = power();
        if (t.v === '√') return Math.sqrt(arg);
        if (t.v === 'ln') return Math.log(arg);
        if (t.v === 'sin') return Math.sin(arg * Math.PI / 180);     // degrees, as on a board-exam calculator
        if (t.v === 'cos') return Math.cos(arg * Math.PI / 180);
        if (t.v === 'tan') return Math.tan(arg * Math.PI / 180);
        return Math.log(arg) / Math.LN10;
      }
      if (t.v === '(') { var v = expr(); if (peek() && peek().v === ')') p++; return v; }   // missing ")" at the end is forgiven
      throw 0;
    }
    try {
      var v = expr();
      if (p < toks.length) return NaN;
      return isFinite(v) ? v : NaN;
    } catch (e) { return NaN; }
  }
  // How each typed character is drawn in an answer box: a power is raised (the ^ itself is hidden
  // once something follows it), √( … ) sits under a bar without its brackets, and E shows as ×10
  // with a raised exponent. Every character stays its own span, so the caret can still be put
  // between any two of them. Returns [{ text, cls }] in the order typed.
  var FN_OPEN = /^(ln\(|log\(|√\(|sin\(|cos\(|tan\()/;
  function mathMarks(ex) {
    ex = String(ex || '');
    var n = ex.length, out = [], i, j;
    for (i = 0; i < n; i++) out.push({ text: ex.charAt(i), cls: [], lvl: 0, rad: 0 });
    function close(from) {           // the ")" matching the "(" at from, or n when not typed yet
      var d = 0;
      for (var k = from; k < n; k++) { if (ex[k] === '(') d++; else if (ex[k] === ')') { d--; if (d === 0) return k; } }
      return n;
    }
    function atomEnd(k) {            // end (exclusive) of the exponent that starts at k
      if (ex[k] === '−' || ex[k] === '-') k++;
      if (k >= n) return k;
      if (ex[k] === '(') return Math.min(n, close(k) + 1);
      var m = FN_OPEN.exec(ex.slice(k));
      if (m) return Math.min(n, close(k + m[0].length - 1) + 1);
      if (ex[k] === 'π') return k + 1;
      var e = k; while (e < n && /[0-9.]/.test(ex[e])) e++;
      return e;
    }
    for (i = 0; i < n; i++) {
      var c = ex[i];
      if (c === '^' || c === 'E') {
        var end = atomEnd(i + 1);
        if (c === 'E') { out[i].text = '×10'; out[i].cls.push('e10'); }
        else out[i].cls.push(end > i + 1 ? 'ghost' : 'pw');
        for (j = i + 1; j < end; j++) out[j].lvl++;
      } else if (c === '√' && ex[i + 1] === '(') {
        var cl = close(i + 1);
        out[i + 1].cls.push('ghost');
        if (cl < n) out[cl].cls.push('ghost');
        for (j = i + 2; j < cl; j++) out[j].rad++;
      }
    }
    return out.map(function (o) {
      if (o.lvl) o.cls.push(o.lvl > 1 ? 'sup2' : 'sup');
      if (o.rad) o.cls.push('rad');
      return { text: o.text, cls: o.cls.join(' ') };
    });
  }
  function fmtNum(v, dp) {
    if (!isFinite(v)) return '';
    if (dp != null) return Number(v).toLocaleString('en-US', { minimumFractionDigits: dp, maximumFractionDigits: dp });
    var a = Math.abs(v);
    if (a >= 1000) return Number(v).toLocaleString('en-US', { maximumFractionDigits: 1 });
    if (a >= 1) return String(+v.toFixed(3));
    if (a === 0) return '0';
    return String(+v.toPrecision(4));
  }
  // 'ok' | 'unit' (right number, wrong unit) | 'no'
  function grade(v, a) {
    if (!isFinite(v)) return 'no';
    var x = a.value;
    function near(y) {
      if (a.int) return Math.abs(y - x) < 1e-9;
      if (Math.abs(y - Math.round(x * 100) / 100) < 1e-9 || Math.abs(y - Math.round(x * 1000) / 1000) < 1e-9) return true;  // typed to 2 or 3 decimals
      return Math.abs(y - x) <= (a.tol != null ? a.tol : 0.01) * Math.abs(x) + 1e-9;
    }
    if (near(v)) return 'ok';
    if (a.unit === '%' && near(v * 100)) return 'ok';            // typed 0.1184 for 11.84 %
    if (near(v * 1000) || near(v / 1000)) return 'unit';         // kW vs MW, kPa vs MPa
    return 'no';
  }
  // ---------- items with fresh numbers ----------
  var FN = {
    sqrt: Math.sqrt, ln: Math.log, log: function (x) { return Math.log(x) / Math.LN10; }, exp: Math.exp, abs: Math.abs,
    sin: Math.sin, cos: Math.cos, tan: Math.tan, asin: Math.asin, acos: Math.acos, atan: Math.atan,
    sind: function (x) { return Math.sin(x * Math.PI / 180); }, cosd: function (x) { return Math.cos(x * Math.PI / 180); },
    tand: function (x) { return Math.tan(x * Math.PI / 180); },
    min: Math.min, max: Math.max,
    round: function (x, dp) { var k = Math.pow(10, dp || 0); return Math.round(x * k) / k; }
  };
  // A formula with names: calc('rp*Pr1', { rp: 10, Pr1: 1.386 }) -> 13.86. NaN when it cannot be worked out.
  function calc(src, env) {
    var s = String(src), toks = [], i = 0, m;
    while (i < s.length) {
      var rest = s.slice(i);
      if ((m = /^\s+/.exec(rest))) { i += m[0].length; continue; }
      if ((m = /^(\d+\.?\d*|\.\d+)([eE][-+]?\d+)?/.exec(rest))) { toks.push({ t: 'n', v: parseFloat(m[0]) }); i += m[0].length; continue; }
      if ((m = /^[A-Za-z_][A-Za-z0-9_]*/.exec(rest))) { toks.push({ t: 'id', v: m[0] }); i += m[0].length; continue; }
      if ((m = /^(<=|>=|[-+*\/^(),<>])/.exec(rest))) { toks.push({ t: 'o', v: m[0] }); i += m[0].length; continue; }
      return NaN;
    }
    var p = 0;
    function is(v) { return toks[p] && toks[p].t === 'o' && toks[p].v === v; }
    function cmp() {
      var v = sum();
      while (is('<') || is('>') || is('<=') || is('>=')) {
        var o = toks[p++].v, r = sum();
        v = (o === '<' ? v < r : o === '>' ? v > r : o === '<=' ? v <= r : v >= r) ? 1 : 0;
      }
      return v;
    }
    function sum() {
      var v = prod();
      while (is('+') || is('-')) { var o = toks[p++].v, r = prod(); v = o === '+' ? v + r : v - r; }
      return v;
    }
    function prod() {
      var v = unary();
      while (is('*') || is('/')) { var o = toks[p++].v, r = unary(); v = o === '*' ? v * r : v / r; }
      return v;
    }
    function unary() {
      if (is('-')) { p++; return -unary(); }
      if (is('+')) { p++; return unary(); }
      return power();
    }
    function power() {
      var b = atom();
      if (is('^')) { p++; return Math.pow(b, unary()); }
      return b;
    }
    function atom() {
      var t = toks[p++];
      if (!t) throw new Error('ended early');
      if (t.t === 'n') return t.v;
      if (t.t === 'o' && t.v === '(') { var v = cmp(); if (!is(')')) throw new Error('missing )'); p++; return v; }
      if (t.t === 'id') {
        if (is('(')) {
          var f = FN[t.v]; if (!f) throw new Error('unknown function ' + t.v);
          p++;
          var args = [];
          if (!is(')')) { args.push(cmp()); while (is(',')) { p++; args.push(cmp()); } }
          if (!is(')')) throw new Error('missing )'); p++;
          return f.apply(null, args);
        }
        if (t.v === 'pi') return Math.PI;
        if (env && Object.prototype.hasOwnProperty.call(env, t.v)) return env[t.v];
        throw new Error('unknown name ' + t.v);
      }
      throw new Error('unexpected ' + t.v);
    }
    try {
      var out = cmp();
      if (p < toks.length) return NaN;
      return typeof out === 'number' && isFinite(out) ? out : NaN;
    } catch (e) { return NaN; }
  }
  // More variety without leaving the author's range: a range with fewer than 12 values gets a
  // finer step that divides the old one (so every old value can still come up), never with more
  // decimals than the range itself was written with (whole-number ranges stay whole: teeth,
  // bolts, rpm). { exact: true } on a range keeps it as written.
  function decimals(x) { var s = String(x), i = s.indexOf('.'); return i < 0 ? 0 : s.length - i - 1; }
  function fineStep(spec) {
    if (spec._fine != null) return spec._fine;
    var step = spec.step || 1, span = spec.max - spec.min, out = step;
    if (!spec.exact && span > 0 && Math.floor(span / step + 1e-9) + 1 < 12) {
      var dec = Math.max(decimals(spec.min), decimals(spec.max), decimals(step));
      [2, 4, 5, 10].some(function (div) {
        var s = +(step / div).toPrecision(12);
        if (decimals(s) > dec) return false;
        out = s;
        return Math.floor(span / s + 1e-9) + 1 >= 12;
      });
    }
    try { Object.defineProperty(spec, '_fine', { value: out, enumerable: false }); } catch (e) { /* frozen */ }
    return out;
  }
  function draw(spec, rnd) {
    if (typeof spec === 'number') return spec;
    if (spec && spec.pick && spec.pick.length) return spec.pick[Math.floor(rnd() * spec.pick.length)];
    var step = fineStep(spec), n = Math.floor((spec.max - spec.min) / step + 1e-9);
    return +(spec.min + step * Math.floor(rnd() * (n + 1))).toPrecision(12);
  }
  var _lastDraw = {};      // item id -> the numbers drawn last time, so the next showing differs
  // A copy of the item with numbers drawn, formulas worked out and {{name}} filled in.
  // Items without "vars" are returned unchanged. Returns null when the item's formulas do not work.
  function instantiate(it, rnd) {
    if (!it || !it.vars) return it;
    rnd = rnd || Math.random;
    var env = null, tries = 0, k, ok, sig = '', key = (it.topic || '') + '|' + it.id;
    for (; tries < 200; tries++) {
      env = {}; ok = true;
      for (k in it.vars) env[k] = draw(it.vars[k], rnd);
      sig = JSON.stringify(env);
      if (tries < 30 && sig === _lastDraw[key]) { ok = false; continue; }     // same numbers as last time: draw again
      for (k in (it.calc || {})) { env[k] = calc(it.calc[k], env); if (isNaN(env[k])) ok = false; }
      (it.ensure || []).forEach(function (c) { if (!(calc(c, env) > 0)) ok = false; });
      if (ok) break;
    }
    if (!ok) return null;
    _lastDraw[key] = sig;
    function fill(txt) {
      if (typeof txt !== 'string') return txt;
      return txt.replace(/\{\{\s*([A-Za-z_][A-Za-z0-9_]*)\s*(?::\s*(\d+))?\s*\}\}/g, function (all, name, dp) {
        if (!Object.prototype.hasOwnProperty.call(env, name)) return all;
        var v = env[name];
        return dp != null ? fmtNum(v, +dp) : String(+v.toPrecision(10));
      });
    }
    var bad = false;
    var out = { id: it.id, type: 'numeric', title: it.title, stem: fill(it.stem), given: fill(it.given), fresh: true };
    out.parts = (it.parts || []).map(function (pt) {
      return {
        ask: fill(pt.ask), hint: fill(pt.hint), work: fill(pt.work),
        answers: (pt.answers || []).map(function (a) {
          var b = {}, key;
          for (key in a) b[key] = a[key];
          if (typeof a.value === 'string') { b.value = calc(a.value, env); if (isNaN(b.value)) bad = true; }
          if (a.dp != null && !a.int) {                                      // graded against the value as shown,
            // but never to fewer than 4 significant figures (0.0916 must not shrink to 0.09)
            var dpx = a.dp;
            if (b.value) dpx = Math.min(8, Math.max(a.dp, 3 - Math.floor(Math.log(Math.abs(b.value)) / Math.LN10)));
            b.value = +b.value.toFixed(dpx); b.dp = dpx;
          }
          return b;
        })
      };
    });
    return bad ? null : out;
  }

  function tex(src, display) {
    var span = h('span', { class: 'tex' });
    // KaTeX has no middle dot in text mode: \text{lbf·ft} -> \text{lbf}\cdot\text{ft}
    src = String(src || '').replace(/\\text\{([^{}]*)\}/g, function (m, body) {
      return body.indexOf('·') < 0 ? m : body.split('·').map(function (p) { return '\\text{' + p + '}'; }).join('\\cdot ');
    });
    if (typeof katex !== 'undefined') {
      try { katex.render(src, span, { throwOnError: false, displayMode: !!display }); return span; } catch (e) { /* fall through */ }
    }
    span.textContent = src;
    return span;
  }
  function md(src) { return QBUI.renderMarkdown(src || ''); }

  // ---------- "Read more on this topic" ----------
  // Where to read up on a problem: the reviewer for its topic, else the reading pack, else the
  // matching section of the subject page. o = { reviewer (wikilink), subject, title, topic }.
  var STOPW = { and: 1, of: 1, the: 1, a: 1, an: 1, in: 1, to: 1, for: 1, with: 1, on: 1, plant: 1, plants: 1, reviewer: 1 };
  function words(s) {
    return String(s || '').toLowerCase().replace(/&/g, ' ').split(/[^a-z0-9]+/)
      .filter(function (w) { return w.length > 1 && !STOPW[w]; }).map(function (w) { return w.replace(/s$/, ''); });
  }
  function overlap(q, t) {
    var a = words(q), b = words(t);
    if (!a.length || !b.length) return 0;
    return a.filter(function (w) { return b.indexOf(w) >= 0; }).length / a.length;
  }
  function readMoreFor(o) {
    var St = QBStore.state;
    if (!St || !St.primers) return null;
    if (o.reviewer) { var r = QBStore.resolveWikilink(o.reviewer); if (r) return QBUI.noteHref(r); }
    var qs = [o.title, o.topic].filter(Boolean);
    if (!qs.length) return null;
    function score(n) {
      var tops = String(n.topic || '').toLowerCase().split(/\s*;\s*/), best = 0;
      qs.forEach(function (q) {
        if (tops.indexOf(String(q).toLowerCase()) >= 0) best = Math.max(best, 0.9);
        best = Math.max(best, overlap(q, String(n.title || '').replace(/\s+-\s+[^-]*$/, '')));
      });
      return o.subject && n.subject !== o.subject ? best * 0.8 : best;
    }
    var kinds = ['reviewer', 'pack'];
    for (var k = 0; k < kinds.length; k++) {
      var top = null, ts = 0;
      St.primers.forEach(function (n) { if (n.kind !== kinds[k]) return; var s = score(n); if (s > ts) { ts = s; top = n; } });
      if (top && ts >= 0.6) return QBUI.noteHref(top);
    }
    var art = o.subject && (St.primerByPath['_articles/' + o.subject + '.md'] ||
      St.primerByPath['_articles/' + o.subject.replace(/[\/:*?"<>|]/g, '-') + '.md']);
    if (!art) return null;
    var re = /^#{2,3}\s+(.+?)\s*$/gm, m, hd = null, hs = 0, body = String(art.body || '').replace(/```[\s\S]*?```/g, '');
    while ((m = re.exec(body))) {
      var s2 = Math.max.apply(null, qs.map(function (q) { return overlap(q, m[1]); }));
      if (s2 > hs) { hs = s2; hd = m[1]; }
    }
    return QBUI.noteHref(art, hs >= 0.6 ? hd.replace(/\$([^$]+)\$/g, '$1') : null);
  }
  function readMoreBtn(href) {
    if (!href) return null;
    return h('button', { class: 'readmore-btn', 'aria-label': 'Read more on this topic',
      html: QBUI.icon('library') + '<span>Read more</span>', onclick: function () { QBUI.go(href); } });
  }
  // what a problem in a set run is about: its bank card's filing, or its drill topic
  function aboutRef(ref) {
    var q = ref.card && QBStore.state.byId[ref.item.card];
    if (q) return { subject: q.subjectArea, topic: q.topic, title: q.subtopic || q.topic };
    var t = ref.topic || {};
    if (t.parent) t = bankOnlyTopics()[t.parent] || t;
    return { reviewer: t.reviewer, subject: homeSubject(t), title: t.title, topic: (t.bank || [])[0] && t.bank[0].topic };
  }
  // bank cards are plain text (their symbols must not be read as markdown or TeX)
  function rich(src, plain) { return plain ? h('div', { class: 'plain', text: src || '' }) : md(src); }

  // ---------- drill home ----------
  function renderHome(params, main) {
    load().then(function () {
      var d = _drills[params.get('id')];
      if (!d) { main.appendChild(h('div', { class: 'empty', text: 'This drill is not in the app.' })); return; }
      QBUI.setTitle(d.title);
      QBUI.recent({ kind: 'Lesson drill', title: d.title, hash: '#/drill?id=' + encodeURIComponent(d.id) });
      var st = stats(d);
      var pending = allItems(d).filter(function (x) { var r = progOf(d.id)[x.item.id]; return !r || !r.ok; });
      var missed = allItems(d).filter(function (x) { var r = progOf(d.id)[x.item.id]; return r && !r.ok; });

      main.appendChild(h('div', { class: 'hero' },
        h('div', { class: 'hero-kicker', text: [d.subject, d.lesson].filter(Boolean).join(' · ') }),
        h('div', { class: 'hero-title', text: d.title + ' drill' }),
        h('div', { class: 'hero-sub', text: st.total + ' questions · ' + st.done + ' done · ' + st.right + ' right' }),
        h('div', { class: 'meter' }, h('div', { style: 'width:' + (st.total ? Math.round(100 * st.right / st.total) : 0) + '%' }))));

      main.appendChild(h('button', {
        class: 'btn block', text: st.done === 0 ? 'Start' : (pending.length ? 'Continue · ' + pending.length + ' to go' : 'Go through it again'),
        onclick: function () { go(d.id, pending.length ? 'pending' : 'all'); }
      }));
      if (missed.length) main.appendChild(h('button', {
        class: 'btn secondary block', text: 'Practise the ' + missed.length + ' you missed',
        onclick: function () { go(d.id, 'missed'); }
      }));

      main.appendChild(h('div', { class: 'section-label', text: 'Sections' }));
      var g = h('div', { class: 'group' });
      d.sections.forEach(function (s, si) {
        var items = allItems(d).filter(function (x) { return x.sec === si; });
        var ss = stats(d, items);
        g.appendChild(h('button', { class: 'group-row nav', onclick: function () { go(d.id, 's' + si); } },
          h('div', { class: 'grow' },
            h('span', { class: 'title', text: s.title }),
            h('span', { class: 'sub', text: ss.total + ' · ' + (ss.done ? ss.right + ' right of ' + ss.done + ' done' : 'not started') })),
          ss.done === ss.total && ss.right === ss.total ? h('span', { class: 'tick', text: '✓' }) : null,
          h('span', { class: 'chev' })));
      });
      main.appendChild(g);

      var note = d.reviewer && QBStore.resolveWikilink(d.reviewer);
      if (note) {
        var g2 = h('div', { class: 'group' });
        g2.appendChild(h('button', { class: 'group-row nav', onclick: function () { location.hash = QBUI.noteHref(note); } },
          h('div', { class: 'grow' }, h('span', { class: 'title', text: 'Read the reviewer' }), h('span', { class: 'sub', text: note.title })),
          h('span', { class: 'chev' })));
        main.appendChild(g2);
      }
      if (st.done) main.appendChild(h('button', {
        class: 'link-btn danger', text: 'Clear my answers for this drill',
        onclick: function () {
          if (!confirm('Clear your answers for this drill?')) return;
          _prog[d.id] = {}; saveProg().then(function () { QBUI.navigate(); });
        }
      }));
    });
  }
  function go(id, mode) { location.hash = '#/drill/run?id=' + encodeURIComponent(id) + '&mode=' + mode; }

  // ---------- runner ----------
  function renderRun(params, main) {
    load().then(function () {
      var d = _drills[params.get('id')];
      if (!d) { main.appendChild(h('div', { class: 'empty', text: 'This drill is not in the app.' })); return; }
      var mode = params.get('mode') || 'all';
      var key = d.id + '|' + mode;
      if (!_run || _run.key !== key) {
        var items = allItems(d), p = progOf(d.id);
        if (mode === 'pending') items = items.filter(function (x) { var r = p[x.item.id]; return !r || !r.ok; });
        else if (mode === 'missed') items = items.filter(function (x) { var r = p[x.item.id]; return r && !r.ok; });
        else if (/^s\d+$/.test(mode)) items = items.filter(function (x) { return x.sec === +mode.slice(1); });
        if (!items.length) items = allItems(d);
        _run = { key: key, drill: d, items: items, idx: 0, firstTry: 0, missed: [] };
      }
      QBUI.setTitle(d.title);
      showItem(main);
    });
  }

  function showItem(main) {
    var r = _run;
    main.innerHTML = '';
    if (r.idx >= r.items.length) return summary(main);
    var ref = r.items[r.idx], it = ref.item, d = r.drill;
    if (it.vars) {
      // drawn once per showing: coming back from "Read more" finds the same numbers
      it = ref._inst || (ref._inst = instantiate(it));
      if (!it) { toast('This drill item has a formula that does not work; skipped.'); r.idx++; return showItem(main); }
    }
    window.scrollTo(0, 0);

    if (r.custom) r.custom.top(main, ref);
    else main.appendChild(h('div', { class: 'drill-top' },
      h('div', { class: 'drill-count' },
        h('span', { class: 'grow', text: d.sections[ref.sec].title + ' · ' + (r.idx + 1) + ' of ' + r.items.length }),
        readMoreBtn(readMoreFor({ reviewer: d.reviewer, subject: d.subject, title: d.title }))),
      h('div', { class: 'meter thin' }, h('div', { style: 'width:' + Math.round(100 * r.idx / r.items.length) + '%' }))));

    var card = h('div', { class: 'drill-card' });
    main.appendChild(card);
    if (it.title) card.appendChild(h('div', { class: 'drill-title', text: it.title }));

    if (it.type === 'recall') return recallItem(main, card, it);
    numericItem(main, card, it);
  }

  function record(it, ok, tries, info) {
    if (_run.custom) { _run.custom.record(_run.items[_run.idx], it, !!ok, tries || 0, info || {}); return; }
    var p = progOf(_run.drill.id);
    p[it.id] = { ok: !!ok, tries: tries || 0, at: Date.now() };
    if (ok) _run.firstTry++; else _run.missed.push(it.id);
    saveProg();
  }
  function next(main) { _run.idx++; showItem(main); }

  function recallItem(main, card, it) {
    card.classList.add('recall');
    card.appendChild(h('div', { class: 'drill-ask' }, rich(it.ask, it.plain)));
    var ans = h('div', { class: 'drill-reveal', hidden: 'hidden' }, rich(it.reveal, it.plain));
    card.appendChild(ans);
    var bar = h('div', { class: 'drill-actions' });
    var show = h('button', { class: 'btn block', text: 'Show answer', onclick: function () {
      ans.hidden = false; bar.innerHTML = '';
      bar.appendChild(h('div', { class: 'btnrow' },
        h('button', { class: 'btn secondary', text: 'Not yet', onclick: function () { record(it, false, 1); next(main); } }),
        h('button', { class: 'btn', text: 'I knew it', onclick: function () { record(it, true, 0); next(main); } })));
    } });
    bar.appendChild(show);
    main.appendChild(bar);
  }

  function numericItem(main, card, it) {
    card.appendChild(h('div', { class: 'drill-stem' }, rich(it.stem, it.plain)));
    if (it.given) {
      // one state per line: the given strings separate states with "; " and ". "
      var givenMd = it.given.replace(/;\s+/g, '\n\n').replace(/\.\s+(?=[A-Z0-9$])/g, '.\n\n');
      var gv = h('details', { class: 'drill-given', open: 'open' }, h('summary', { text: 'Given values' }), md(givenMd));
      card.appendChild(gv);
    }
    var done = h('div', { class: 'drill-done' });
    card.appendChild(done);
    // scratch pads stay for every step of the problem, above the answer boxes
    var scratchBox = h('div', { class: 'f-list scratch-list' });
    card.appendChild(scratchBox);
    var area = h('div', { class: 'drill-part' });
    card.appendChild(area);

    var pi = 0, wrongTotal = 0, revealed = false, peeked = false;
    var partWord = (_run.custom && _run.custom.partWord) || 'Step';
    var fields = [], pads = [], focus = null, ans = null;
    function every() { return pads.concat(fields); }
    var feedback = h('div', { class: 'drill-feedback' });
    var actions = h('div', { class: 'drill-actions' });
    main.appendChild(feedback);
    var pad = keypad(function (k) { press(k); });
    pad.insertBefore(actions, pad.firstChild);   // Check stays in reach above the keys
    main.appendChild(pad);
    var spacer = h('div', { class: 'pad-spacer' });
    main.appendChild(spacer);

    function setFocus(f, quiet) {
      every().forEach(function (x) { x.box.classList.toggle('focus', x === f); });
      focus = f;
      pad.classList.toggle('open', !!f);
      sizeSpacer();
      if (f && !quiet && f.row.scrollIntoView) setTimeout(function () { f.row.scrollIntoView({ block: 'center', behavior: 'smooth' }); }, 30);
    }
    function sizeSpacer() { spacer.style.height = ((pad.offsetHeight || 0) + padCfg().lift + 24) + 'px'; }
    var relayT = null;
    pad._onLayout = function () {
      if (typeof spacer !== 'undefined' && spacer) sizeSpacer();
      // keep the box being typed into visible above the moved keypad
      clearTimeout(relayT);
      relayT = setTimeout(function () { if (focus && focus.row.scrollIntoView) focus.row.scrollIntoView({ block: 'center', behavior: 'smooth' }); }, 250);
    };
    function paintField(f) {
      // one span per character so a tap can put the caret between any two of them
      var ex = f.expr || '';
      if (f.pos == null || f.pos > ex.length) f.pos = ex.length;
      f.disp.innerHTML = '';
      var marks = mathMarks(ex);
      for (var c = 0; c <= ex.length; c++) {
        if (c === f.pos) f.disp.appendChild(f.caret);
        if (c < ex.length) f.disp.appendChild(h('span', { class: 'ch' + (marks[c].cls ? ' ' + marks[c].cls : ''), 'data-i': String(c), text: marks[c].text }));
      }
      f.box.classList.toggle('empty', !f.expr);
      var v = evaluate(f.expr);
      var showPrev = f.expr && /[+−\-×÷^√lnogπ()E]/.test(f.expr.replace(/^−/, ''));
      f.prev.textContent = showPrev ? (isFinite(v) ? '= ' + fmtNum(v) : '…') : '';
    }
    function makeField(a, scratch) {
      var disp = h('span', { class: 'f-expr' });
      var prev = h('span', { class: 'f-prev' });
      var caret = h('span', { class: 'caret' });
      var box = h('div', { class: 'f-box empty', role: 'textbox', tabindex: '0' }, disp);
      var lbl = scratch ? h('span', { text: 'Scratch' }) : null;
      var unit = h('div', { class: 'f-unit', text: scratch ? '' : (a.unit || '') });
      var row = h('div', { class: 'f-row' + (scratch ? ' scratch' : '') },
        h('div', { class: 'f-label' }, scratch ? lbl : tex(a.label)),
        h('div', { class: 'f-main' }, box, prev),
        unit);
      var f = { a: a, box: box, disp: disp, prev: prev, row: row, lbl: lbl, expr: '', pos: 0, caret: caret, scratch: !!scratch, state: null };
      if (scratch) unit.appendChild(h('button', { class: 'pad-x', 'aria-label': 'Remove this scratch pad', text: '×',
        onclick: function (e) { e.stopPropagation(); removePad(f); } }));
      box.addEventListener('click', function (e) {
        if (f.locked) return;
        var t = e.target;
        if (t && t.classList && t.classList.contains('ch')) {
          var i = +t.getAttribute('data-i');
          var r = t.getBoundingClientRect ? t.getBoundingClientRect() : null;
          f.pos = (r && r.width && e.clientX > r.left + r.width / 2) ? i + 1 : i;
        } else if (focus === f) {
          f.pos = (f.expr || '').length;   // tap on empty space: caret to the end
        }
        setFocus(f, true);
        paintField(f);
      });
      return f;
    }
    function showPart() {
      var part = it.parts[pi];
      area.innerHTML = ''; feedback.innerHTML = ''; feedback.className = 'drill-feedback';
      fields = [];
      if (it.parts.length > 1) area.appendChild(h('div', { class: 'part-n', text: partWord + ' ' + (pi + 1) + ' of ' + it.parts.length }));
      if (part.ask) area.appendChild(h('div', { class: 'drill-ask' }, md(part.ask)));
      var fl = h('div', { class: 'f-list' });
      part.answers.forEach(function (a) { var f = makeField(a); fields.push(f); fl.appendChild(f.row); });
      area.appendChild(fl);
      part._tries = 0;
      // short questions open the keypad straight away; long ones let you read first
      var long = (it.given || '').length + (it.stem || '').length > 260;
      if (long && pi === 0) setFocus(null); else setFocus(fields[0], pi === 0);
      fields.forEach(paintField);
      actionsFor('answer');
    }
    // up to four scratch pads; each works out its own value, and Ans takes the last one worked out
    var MAX_PADS = 4;
    function addScratch() {
      if (pads.length >= MAX_PADS) { toast('Four scratch pads at most. Clear one with AC, or remove one with ×.'); return; }
      var f = makeField({}, true);
      pads.push(f); scratchBox.appendChild(f.row);
      relabelPads();
      setFocus(f); paintField(f);
    }
    function removePad(f) {
      var i = pads.indexOf(f);
      if (i < 0) return;
      pads.splice(i, 1); f.row.remove(); relabelPads();
      if (focus === f) setFocus(fields.filter(function (x) { return !x.locked; })[0] || null, true);
    }
    function relabelPads() {
      pads.forEach(function (f, i) { f.lbl.textContent = pads.length > 1 ? 'Pad ' + (i + 1) : 'Scratch'; });
    }
    function actionsFor(state) {
      actions.innerHTML = '';
      var part = it.parts[pi];
      if (state === 'answer') {
        var row = h('div', { class: 'btnrow' });
        row.appendChild(h('button', { class: 'btn secondary', text: 'Formula', onclick: function () { showHint(); } }));
        if (part._tries >= 2) row.appendChild(h('button', { class: 'btn secondary', text: 'Show answer', onclick: function () { reveal(); } }));
        row.appendChild(h('button', { class: 'btn', text: 'Check', onclick: function () { check(); } }));
        actions.appendChild(row);
      } else {
        var last = pi >= it.parts.length - 1;
        actions.appendChild(h('button', { class: 'btn block', text: last ? (_run.custom ? 'Next' : (_run.idx + 1 >= _run.items.length ? 'Finish' : 'Next question')) : 'Next ' + partWord.toLowerCase(),
          onclick: function () {
            if (!last) { lockDone(); pi++; showPart(); return; }
            record(it, !revealed && wrongTotal < 2, wrongTotal, { peeked: peeked, revealed: revealed });
            next(main);
          } }));
      }
    }
    function showHint() {
      var part = it.parts[pi];
      if (!part.hint) { toast('No formula hint for this one.'); return; }
      var old = area.querySelector('.drill-hint'); if (old) { old.remove(); return; }
      peeked = true;
      area.insertBefore(h('div', { class: 'drill-hint' }, md(part.hint)), area.querySelector('.f-list'));
    }
    function workBlock(part, open) {
      if (!part.work) return null;
      var det = h('details', { class: 'drill-work' }, h('summary', { text: 'Working' }), rich(part.work, it.plain));
      if (open) det.open = true;
      return det;
    }
    function check() {
      var part = it.parts[pi];
      var graded = fields.filter(function (f) { return !f.scratch; });
      if (graded.some(function (f) { return !f.expr; })) { toast('Fill in every box first.'); return; }
      var results = graded.map(function (f) {
        var v = evaluate(f.expr);
        if (isFinite(v)) ans = v;
        f.state = grade(v, f.a);
        f.box.classList.remove('ok', 'no');
        f.box.classList.add(f.state === 'ok' ? 'ok' : 'no');
        return f.state;
      });
      if (results.every(function (x) { return x === 'ok'; })) {
        graded.forEach(function (f) { f.locked = true; });
        setFocus(null);
        feedback.className = 'drill-feedback good';
        feedback.innerHTML = '';
        feedback.appendChild(h('div', { class: 'fb-title', text: 'Correct' }));
        var wb = workBlock(part, false); if (wb) feedback.appendChild(wb);
        pad.classList.add('dim');
        actionsFor('done');
      } else {
        part._tries++; wrongTotal++;
        feedback.className = 'drill-feedback bad';
        feedback.innerHTML = '';
        var unit = results.indexOf('unit') >= 0;
        feedback.appendChild(h('div', { class: 'fb-title', text: unit ? 'Right number, wrong unit' : (part._tries >= 2 ? 'Still not it' : 'Not quite') }));
        feedback.appendChild(h('div', { class: 'fb-sub', text: unit
          ? 'Give the answer in ' + graded[results.indexOf('unit')].a.unit + '.'
          : (part._tries >= 2 ? 'Check the formula, or show the answer and its working.' : 'Fix the red box and check again.') }));
        var bad = graded.filter(function (f) { return f.state !== 'ok'; })[0];
        if (bad) setFocus(bad);
        actionsFor('answer');
      }
    }
    function reveal() {
      var part = it.parts[pi];
      revealed = true;
      fields.filter(function (f) { return !f.scratch; }).forEach(function (f) {
        f.expr = fmtNum(f.a.value, f.a.dp).replace(/,/g, ''); f.pos = f.expr.length;
        paintField(f); f.prev.textContent = '';
        f.box.classList.remove('no'); f.box.classList.add('shown'); f.locked = true;
      });
      setFocus(null);
      feedback.className = 'drill-feedback shown';
      feedback.innerHTML = '';
      feedback.appendChild(h('div', { class: 'fb-title', text: 'Here is the working' }));
      var wb = workBlock(part, true); if (wb) feedback.appendChild(wb);
      pad.classList.add('dim');
      actionsFor('done');
    }
    function lockDone() {
      var part = it.parts[pi];
      var line = h('div', { class: 'done-row' }, h('span', { class: 'tick', text: revealed ? '•' : '✓' }),
        h('div', { class: 'grow' }, md(part.ask),
          h('div', { class: 'done-vals' }, part.answers.map(function (a) {
            return h('span', { class: 'done-val' }, tex(a.label), ' = ' + fmtNum(a.value, a.dp) + (a.unit ? ' ' + a.unit : ''));
          }))));
      done.appendChild(line);
      pad.classList.remove('dim');
    }
    function press(k) {
      if (k === 'scratch') return addScratch();
      if (k === 'hide') return setFocus(null);
      if (k === 'check') return actions.querySelector('.btn:last-child') && actions.querySelector('.btn:last-child').click();
      var f = focus;
      if (!f || f.locked) return;
      var ex = f.expr || '', p0 = f.pos == null ? ex.length : f.pos;
      var ins = function (txt) { f.expr = ex.slice(0, p0) + txt + ex.slice(p0); f.pos = p0 + txt.length; };
      if (k === 'del') {
        var m = /(ln\(|log\(|√\(|sin\(|cos\(|tan\()$/.exec(ex.slice(0, p0));
        var n = m ? m[0].length : (p0 > 0 ? 1 : 0);
        f.expr = ex.slice(0, p0 - n) + ex.slice(p0); f.pos = p0 - n;
      } else if (k === 'clear') { f.expr = ''; f.pos = 0; }
      else if (k === 'left') { f.pos = Math.max(0, p0 - 1); }
      else if (k === 'right') { f.pos = Math.min(ex.length, p0 + 1); }
      else if (k === 'ans') { if (ans != null) ins(fmtNum(ans).replace(/,/g, '')); }
      else if (k === 'next') {
        var all = every(), i = all.indexOf(f);
        var nx = all.slice(i + 1).concat(all.slice(0, i)).filter(function (x) { return !x.locked; })[0];
        if (nx) setFocus(nx);
        return;
      } else ins(k);
      if (f.box.classList.contains('no')) f.box.classList.remove('no');
      paintField(f);
      if (f.scratch) { var v = evaluate(f.expr); if (isFinite(v)) ans = v; }
    }
    // desktop keyboard
    var onKey = function (e) {
      if (!document.body.contains(pad)) { document.removeEventListener('keydown', onKey); return; }
      var map = { '*': '×', '-': '−', 'Backspace': 'del', 'Enter': 'check', 'Tab': 'next', 'e': 'E', 'E': 'E', 'ArrowLeft': 'left', 'ArrowRight': 'right' };
      var k = map[e.key] || e.key;
      if (/^[0-9.+^()×÷\/−E]$/.test(k) || ['del', 'check', 'next', 'left', 'right'].indexOf(k) >= 0) { e.preventDefault(); press(k); }
    };
    document.addEventListener('keydown', onKey);
    showPart();
  }

  function keypad(onKey) {
    // Laid out like a scientific calculator: functions on a short top row, digits in the
    // middle, the four operations down the right edge, editing keys in the last column.
    var rows = [
      [['sin°', 'sin(', 'fx'], ['cos°', 'cos(', 'fx'], ['tan°', 'tan(', 'fx'], ['log', 'log(', 'fx'], ['ln', 'ln(', 'fx']],
      [['(', '(', 'fn'], [')', ')', 'fn'], ['a/b', '/', 'fn'], ['x²', '^2', 'fn'], ['xʸ', '^', 'fn'], ['√', '√(', 'fn']],
      [['7', '7'], ['8', '8'], ['9', '9'], ['÷', '÷', 'op'], ['⌫', 'del', 'fn']],
      [['4', '4'], ['5', '5'], ['6', '6'], ['×', '×', 'op'], ['AC', 'clear', 'fn']],
      [['1', '1'], ['2', '2'], ['3', '3'], ['−', '−', 'op'], ['Ans', 'ans', 'fn']],
      [['0', '0'], ['.', '.'], ['×10ⁿ', 'E', 'fn'], ['+', '+', 'op'], ['π', 'π', 'fn']]
    ];
    var pad = h('div', { class: 'keypad' });
    // Gboard-style placement: drag the bar to raise or lower the keypad; the Adjust
    // chip sets key size, width and side. Saved with the app settings.
    var grip = h('div', { class: 'pad-grip', 'aria-label': 'Drag to move the keypad' }, h('span'));
    pad.appendChild(grip);
    var adjust = adjustPanel(pad);
    var strip = h('div', { class: 'pad-strip' },
      h('button', { class: 'pad-chip scratch-chip', text: '+ Scratch', onclick: function () { onKey('scratch'); } }),
      h('button', { class: 'pad-chip arrow', 'aria-label': 'Move left', text: '‹', onclick: function () { onKey('left'); } }),
      h('button', { class: 'pad-chip arrow', 'aria-label': 'Move right', text: '›', onclick: function () { onKey('right'); } }),
      h('button', { class: 'pad-chip', text: 'Next box', onclick: function () { onKey('next'); } }),
      h('button', { class: 'pad-chip', text: 'Adjust', onclick: function () { adjust.hidden = !adjust.hidden; } }),
      h('button', { class: 'pad-chip hide-chip', 'aria-label': 'Hide keypad', text: 'Hide', onclick: function () { onKey('hide'); } }));
    pad.appendChild(adjust);
    pad.appendChild(strip);
    rows.forEach(function (r, ri) {
      var row = h('div', { class: 'pad-row' + (ri === 0 ? ' fx-row' : ri === 1 ? ' fn-row' : '') });
      r.forEach(function (k) {
        var label = k[0];
        row.appendChild(h('button', {
          class: 'key' + (k[2] ? ' ' + k[2] : ''), text: label, 'data-k': k[1],
          onpointerdown: function (e) { e.preventDefault(); },
          onclick: function () { onKey(k[1]); if (navigator.vibrate) try { navigator.vibrate(6); } catch (x) { /* none */ } }
        }));
      });
      pad.appendChild(row);
    });
    applyLayout(pad);
    // drag the grip bar up or down
    var startY = 0, startLift = 0, dragging = false;
    grip.addEventListener('pointerdown', function (e) {
      dragging = true; startY = e.clientY; startLift = padCfg().lift;
      try { grip.setPointerCapture(e.pointerId); } catch (x) { /* jsdom */ }
      e.preventDefault();
    });
    grip.addEventListener('pointermove', function (e) {
      if (!dragging) return;
      var max = Math.max(0, (window.innerHeight || 800) - (pad.offsetHeight || 300) - 60);
      padCfg().lift = Math.round(Math.min(max, Math.max(0, startLift + (startY - e.clientY))));
      applyLayout(pad);
    });
    var end = function () { if (dragging) { dragging = false; QBStore.saveSettings(); } };
    grip.addEventListener('pointerup', end);
    grip.addEventListener('pointercancel', end);
    return pad;
  }

  var PAD_DEFAULT = { key: 42, lift: 0, width: 100, side: 'center' };
  function padCfg() {
    var st = QBStore.state.settings;
    if (!st.keypad) st.keypad = {};
    Object.keys(PAD_DEFAULT).forEach(function (k) { if (st.keypad[k] == null) st.keypad[k] = PAD_DEFAULT[k]; });
    return st.keypad;
  }
  function applyLayout(pad) {
    var c = padCfg();
    pad.style.setProperty('--key-h', c.key + 'px');
    pad.style.bottom = c.lift + 'px';
    pad.style.maxHeight = 'calc(100vh - ' + (c.lift + 16) + 'px)';
    pad.classList.toggle('lifted', c.lift > 0 || c.width < 100);
    if (c.width >= 100) { pad.style.width = ''; pad.style.left = '0'; pad.style.right = '0'; pad.style.transform = ''; }
    else {
      pad.style.width = c.width + '%';
      pad.style.transform = '';
      if (c.side === 'left') { pad.style.left = '0'; pad.style.right = 'auto'; }
      else if (c.side === 'right') { pad.style.left = 'auto'; pad.style.right = '0'; }
      else { pad.style.left = '50%'; pad.style.right = 'auto'; pad.style.transform = 'translateX(-50%)'; }
    }
    if (pad._onLayout) pad._onLayout();
  }
  function adjustPanel(pad) {
    var c = padCfg();
    var box = h('div', { class: 'pad-adjust', hidden: 'hidden' });
    function slider(label, key, min, max, unit) {
      var val = h('span', { class: 'pa-val', text: c[key] + unit });
      var r = h('input', { type: 'range', min: String(min), max: String(max), value: String(c[key]) });
      r.addEventListener('input', function () { c[key] = +r.value; val.textContent = r.value + unit; applyLayout(pad); });
      r.addEventListener('change', function () { QBStore.saveSettings(); });
      box.appendChild(h('label', { class: 'pa-row' }, h('span', { class: 'pa-lbl', text: label }), r, val));
      return r;
    }
    var sKey = slider('Key size', 'key', 34, 64, ' px');
    var sLift = slider('Height', 'lift', 0, 320, ' px');
    var sW = slider('Width', 'width', 60, 100, ' %');
    var seg = h('div', { class: 'segmented' });
    [['left', 'Left'], ['center', 'Centre'], ['right', 'Right']].forEach(function (o) {
      seg.appendChild(h('button', { class: c.side === o[0] ? 'on' : '', text: o[1], onclick: function () {
        c.side = o[0]; QBStore.saveSettings(); applyLayout(pad);
        Array.prototype.forEach.call(seg.children, function (b) { b.classList.toggle('on', b.textContent === o[1]); });
      } }));
    });
    box.appendChild(h('div', { class: 'pa-row' }, h('span', { class: 'pa-lbl', text: 'Side' }), seg));
    box.appendChild(h('div', { class: 'pa-row end' },
      h('button', { class: 'link-btn', text: 'Reset', onclick: function () {
        Object.keys(PAD_DEFAULT).forEach(function (k) { c[k] = PAD_DEFAULT[k]; });
        sKey.value = c.key; sLift.value = c.lift; sW.value = c.width;
        box.querySelectorAll('.pa-val')[0].textContent = c.key + ' px';
        box.querySelectorAll('.pa-val')[1].textContent = c.lift + ' px';
        box.querySelectorAll('.pa-val')[2].textContent = c.width + ' %';
        QBStore.saveSettings(); applyLayout(pad);
      } }),
      h('button', { class: 'btn tiny', text: 'Done', onclick: function () { box.hidden = true; } })));
    return box;
  }

  function summary(main) {
    if (_run.custom) return _run.custom.summary(main);
    var r = _run, d = r.drill;
    QBUI.setTitle(d.title);
    var n = r.items.length;
    main.appendChild(h('div', { class: 'hero center' },
      h('div', { class: 'big-score', text: r.firstTry + ' / ' + n }),
      h('div', { class: 'hero-sub', text: 'right without showing the answer' })));
    if (r.missed.length) main.appendChild(h('button', {
      class: 'btn block', text: 'Practise the ' + r.missed.length + ' missed',
      onclick: function () { _run = null; go(d.id, 'missed'); }
    }));
    main.appendChild(h('button', { class: 'btn secondary block', text: 'Back to the drill', onclick: function () { _run = null; location.hash = '#/drill?id=' + encodeURIComponent(d.id); } }));
    _run = null;
  }

  // ---------- library tile ----------
  // A row for the Library's Reviewer section.
  function drillRowStats(id) {
    var d = _drills && _drills[id];
    if (!d) return null;
    var st = stats(d);
    return st;
  }

  QBUI.route('drill', renderHome);
  QBUI.route('drill/run', renderRun);

  // =====================================================================================
  // The driller: problems by topic and level, kept in sets (like review sets).
  //
  // Data: data/drillbank.json { topics: [ topic ] }, built from QBank App\drillbank\*.json.
  //   topic: { id, subject, title, lesson?, order?,
  //            bank: [ { area, topic?, match?, not? } ]   bank cards used at the Difficult level
  //            formulas: [ { id, name, tex | md, note? } ]  the topic's formula list
  //            solvingGuide?: [ { title, spot?, steps: [...], traps?, check? } ] | string
  //            items: [ item ] }
  //   item: a numeric item as above, plus tier: 'easy' | 'average' | 'difficult' | 'exam' and
  //         f: [formula ids]. A one-answer item may give ask / ans / work / hint instead of parts.
  //         Without a hint, the Formula button shows the formulas named in f.
  // A new lesson under a topic = more formulas and items in that topic's file. Sets name
  // topics and a level, never single items, so they pick the additions up by themselves.
  // Saved: kv 'drillSets' = [ { id, name, topics: [ids], tier, count (1-500, typed), created, used, last } ]
  //        a topic id may be a written topic, 'bank:<area>><topic>' or a bank subtopic 'bank:<area>><topic>>><subtopic>'
  //        kv 'drillStats' = { itemId: { seen, right, ok, at } }
  // =====================================================================================
  var TIERS = [
    ['easy', 'Easy', 'One formula. Substitute, often after rearranging it or fixing the units.'],
    ['average', 'Average', 'Two or three formulas chained before the answer comes out.'],
    ['difficult', 'Difficult', 'Board-exam problems. Two to three minutes each.'],
    ['exam', 'Exam', 'Long problems in several parts, the kind set in a university exam.']
  ];
  function tierName(id) { var t = TIERS.filter(function (x) { return x[0] === id; })[0]; return t ? t[1] : id; }
  var _bank = null, _sets = [], _dstats = {}, _btopics = null, _bver = -1, _adhoc = null;

  function normItem(t, raw) {
    var it = {}, k;
    for (k in raw) it[k] = raw[k];
    it.topic = t.id;
    if (!it.type) it.type = 'numeric';
    if (it.type === 'numeric' && !it.parts) it.parts = [{ ask: raw.ask || '', hint: raw.hint, work: raw.work, answers: [raw.ans] }];
    var ftex = (raw.f || []).map(function (id) { return t._f[id]; }).filter(Boolean)
      .map(function (f) { return '**' + f.name + '**\n\n' + (f.tex ? '$$' + f.tex + '$$' : (f.md || '')) + (f.note ? '\n\n' + f.note : ''); }).join('\n\n');
    if (ftex) (it.parts || []).forEach(function (p) { if (!p.hint) p.hint = ftex; });
    return it;
  }
  function loadBank() {
    if (_bank) return Promise.resolve(_bank);
    return Promise.all([
      load(),
      fetch('data/drillbank.json').then(function (r) { if (!r.ok) throw new Error('HTTP ' + r.status); return r.json(); }).catch(function () { return { topics: [] }; }),
      QBDB.get('kv', 'drillSets'), QBDB.get('kv', 'drillStats')
    ]).then(function (r) {
      var b = {};
      (r[1].topics || []).forEach(function (t) {
        t._f = {};
        (t.formulas || []).forEach(function (f) { t._f[f.id] = f; });
        t.items = (t.items || []).map(function (it) { return normItem(t, it); });
        b[t.id] = t;
      });
      _bank = b; _sets = r[2] || []; _dstats = r[3] || {};
      return _bank;
    });
  }
  function saveSets() { return QBDB.set('kv', 'drillSets', _sets); }
  function saveStats() { return QBDB.set('kv', 'drillStats', _dstats); }
  function setById(id) { return id === 'adhoc' ? _adhoc : _sets.filter(function (s) { return s.id === id; })[0]; }

  // ---------- topics ----------
  function bankUsable(q) { return QBStore.isProblemType(q.type) && q.status === 'confirmed' && q.q && q.answerText; }
  // every Subject Area > Topic of the bank that has problem-solving cards (Difficult level only)
  function bankOnlyTopics() {
    var v = QBStore.version();
    if (_btopics && _bver === v) return _btopics;
    var m = {};
    // a topic's subtopics are pickable on their own: id 'bank:<area>><topic>>><subtopic>'
    QBStore.state.questions.forEach(function (q) {
      if (!bankUsable(q) || !q.subjectArea || !q.topic) return;
      var id = 'bank:' + q.subjectArea + '>' + q.topic;
      var t = m[id] || (m[id] = { id: id, subject: q.subjectArea, title: q.topic, bankOnly: true, qids: [], subs: [] });
      t.qids.push(q.id);
      if (q.subtopic) {
        var sid = id + '>>' + q.subtopic, s = m[sid];
        if (!s) { s = m[sid] = { id: sid, subject: q.subjectArea, title: q.subtopic, bankOnly: true, parent: id, qids: [] }; t.subs.push(s); }
        s.qids.push(q.id);
      }
    });
    Object.keys(m).forEach(function (k) { if (m[k].subs) m[k].subs.sort(function (a, b) { return QBUI.cmpText(a.title, b.title); }); });
    _btopics = m; _bver = v;
    return m;
  }
  function fileTopics() {
    return Object.keys(_bank || {}).map(function (k) { return _bank[k]; }).sort(function (a, b) {
      return QBUI.cmpText(a.subject, b.subject) || ((a.order || 0) - (b.order || 0)) || QBUI.cmpText(a.title, b.title);
    });
  }
  function allTopics() {
    var bo = bankOnlyTopics();
    return fileTopics().concat(Object.keys(bo).map(function (k) { return bo[k]; }).filter(function (t) { return !t.parent; }));
  }
  // Written topics are listed under the bank subject their problems belong to, so there is one
  // subject list (no separate Machine Design / Power Plant / Units and Dimensions block on top).
  // The subject is the area of the topic's first bank entry, or of a topic with the same
  // "subject" line that has one (Units and Dimensions -> Physics for Engineers).
  function homeSubject(t) {
    if (!t || t.bankOnly) return t ? t.subject : '';
    if (t._home) return t._home;
    var home = (t.bank || [])[0] && t.bank[0].area;
    if (!home) fileTopics().some(function (o) { var b = o.subject === t.subject && (o.bank || [])[0]; if (b) home = b.area; return !!b; });
    return (t._home = home || t.subject);
  }
  // bank topics that written topics already cover (their problems come up there at Difficult)
  function coveredBank() {
    var c = {};
    fileTopics().forEach(function (t) { (t.bank || []).forEach(function (b) { if (b.topic) c['bank:' + b.area + '>' + b.topic] = 1; }); });
    return c;
  }
  // [{ name, topics }] by subject name; inside a subject the written topics first (lesson order), then the bank's
  function subjectTree(withBank, keepIds) {
    var subs = {}, cov = coveredBank(), bo = withBank ? bankOnlyTopics() : {};
    fileTopics().forEach(function (t) { var s = homeSubject(t); (subs[s] = subs[s] || []).push(t); });
    Object.keys(bo).sort(function (a, b) { return QBUI.cmpText(bo[a].title, bo[b].title); }).forEach(function (k) {
      var t = bo[k];
      if (t.parent) return;
      if (cov[t.id] && !(keepIds && (keepIds[t.id] || (t.subs || []).some(function (x) { return keepIds[x.id]; })))) return;
      (subs[t.subject] = subs[t.subject] || []).push(t);
    });
    return Object.keys(subs).sort(QBUI.cmpText).map(function (s) { return { name: s, topics: subs[s] }; });
  }
  function topicById(id) { return (_bank && _bank[id]) || bankOnlyTopics()[id] || null; }
  function bankCardsFor(t) {
    var byId = QBStore.state.byId;
    if (t.bankOnly) return t.qids.map(function (id) { return byId[id]; }).filter(function (q) { return q && bankUsable(q); });
    var v = QBStore.version();
    if (t._bq && t._bqv === v) return t._bq;
    var out = [], seen = {};
    (t.bank || []).forEach(function (s) {
      var re = s.match ? new RegExp(s.match, 'i') : null, no = s.not ? new RegExp(s.not, 'i') : null;
      QBStore.state.questions.forEach(function (q) {
        if (seen[q.id] || q.subjectArea !== s.area || (s.topic && q.topic !== s.topic) || !bankUsable(q)) return;
        var hay = q.q + ' ' + (q.subtopic || '') + ' ' + (q.subsubtopic || '');
        if ((re && !re.test(hay)) || (no && no.test(hay))) return;
        seen[q.id] = 1; out.push(q);
      });
    });
    t._bq = out; t._bqv = v;
    return out;
  }
  // A bank card as a drill item: one typed number when the answer is one number, else show-and-judge.
  var NUM_ANS = /^\s*([-−]?)\s*\$?\s*([\d,]*\.?\d+)(?:\s*[x×]\s*10\s*\^?\s*([-−]?\d+))?\s*([^\d;,]{0,24})$/;
  function cardItem(q) {
    var notes = [q.correction, q.myNotes].filter(Boolean).join('\n\n');
    if (!notes && q.basis) notes = String(q.basis).replace(/^[^:\]]*\]\s*:?\s*/, '').replace(/\s*Solutions?:.*$/i, '');
    var work = 'Answer: ' + q.answerText + (notes ? '\n\n' + notes : '');
    var m = NUM_ANS.exec(q.answerText || '');
    if (m) {
      var v = parseFloat(m[2].replace(/,/g, ''));
      if (m[3]) v *= Math.pow(10, parseInt(m[3].replace('−', '-'), 10));
      if (m[1]) v = -v;
      if (isFinite(v)) return {
        id: 'q:' + q.id, type: 'numeric', plain: true, card: q.id, stem: q.q,
        parts: [{ ask: '', work: work, answers: [{ label: '\\text{Answer}', value: v, unit: (m[4] || '').trim(), tol: 0.015 }] }]
      };
    }
    return { id: 'q:' + q.id, type: 'recall', plain: true, card: q.id, ask: q.q, reveal: work };
  }
  function statKey(x) { return x.card ? x.item.id : x.topic.id + '|' + x.item.id; }
  function pool(topicIds, tier) {
    var out = [], seen = {};
    function add(x) { var k = statKey(x); if (!seen[k]) { seen[k] = 1; out.push(x); } }   // a topic and its own subtopic: each card once
    (topicIds || []).forEach(function (id) {
      var t = topicById(id);
      if (!t) return;
      (t.items || []).forEach(function (it) { if (it.tier === tier) add({ topic: t, item: it }); });
      if (tier === 'difficult') bankCardsFor(t).forEach(function (q) { add({ topic: t, item: cardItem(q), card: true }); });
    });
    return out;
  }
  function tierCount(t, tier) {
    var n = (t.items || []).filter(function (it) { return it.tier === tier; }).length;
    if (tier === 'difficult') n += bankCardsFor(t).length;
    return n;
  }

  // ---------- a run ----------
  function shuffle(a) {
    for (var i = a.length - 1; i > 0; i--) { var j = Math.floor(Math.random() * (i + 1)), x = a[i]; a[i] = a[j]; a[j] = x; }
    return a;
  }
  // Missed ones first, then ones never seen, then the rest; written problems ahead of bank cards.
  function buildQueue(set) {
    var p = pool(set.topics, set.tier), n = set.count || 10;
    p.forEach(function (x) {
      var s = _dstats[statKey(x)];
      x._w = (s ? (s.ok ? 2 + Math.min(s.right || 0, 5) * 0.2 : 0) : 1) + (x.card ? 0.4 : 0) + Math.random() * 0.9;
    });
    p.sort(function (a, b) { return a._w - b._w; });
    var q = p.slice(0, n);
    // a small pool of fresh-number problems is gone round again with new numbers
    var fresh = p.filter(function (x) { return x.item.vars; });
    while (q.length < n && fresh.length && (set.tier === 'easy' || set.tier === 'average')) {
      shuffle(fresh).slice(0, n - q.length).forEach(function (x) { q.push(x); });
    }
    return shuffle(q).map(function (x) { return { sec: 0, item: x.item, topic: x.topic, card: !!x.card, rep: 0 }; });
  }
  function fmtTime(s) { s = Math.max(0, Math.round(s)); return Math.floor(s / 60) + ':' + ('0' + (s % 60)).slice(-2); }
  function newRun(set) {
    var q = buildQueue(set);
    if (!q.length) return false;
    _run = { key: 'set|' + set.id, setId: set.id, items: q, idx: 0, firstTry: 0, missed: [], planned: q.length,
      results: [], weak: {}, started: Date.now(), custom: makeCustom(set) };
    return true;
  }
  function startSet(set) {
    if (!newRun(set)) { toast('No problems at this level for these topics yet.'); return; }
    if (set.id !== 'adhoc') { set.used = Date.now(); saveSets(); QBUI.recent({ kind: 'Drill set', title: set.name, hash: '#/driller/run?set=' + encodeURIComponent(set.id) }); }
    var hash = '#/driller/run?set=' + encodeURIComponent(set.id);
    if (location.hash === hash) QBUI.navigate(); else QBUI.go(hash);
  }
  function hasGuide(t) {
    return !!(t && ((Array.isArray(t.solvingGuide) && t.solvingGuide.length) ||
      (typeof t.solvingGuide === 'string' && t.solvingGuide.trim())));
  }
  function guideBody(t) {
    if (typeof t.solvingGuide === 'string') return md(t.solvingGuide);
    var list = h('div', { class: 'sg-list' });
    (t.solvingGuide || []).forEach(function (g) {
      var card = h('div', { class: 'sg-card' });
      if (g.title) card.appendChild(h('div', { class: 'sg-title', text: g.title }));
      if (g.spot) card.appendChild(h('div', { class: 'sg-block' }, h('div', { class: 'sg-lbl', text: 'Spot it' }), md(g.spot)));
      if (Array.isArray(g.steps) && g.steps.length) {
        var ol = h('ol', { class: 'sg-steps' });
        g.steps.forEach(function (st) { ol.appendChild(h('li', {}, md(st))); });
        card.appendChild(h('div', { class: 'sg-block' }, h('div', { class: 'sg-lbl', text: '3-Minute Steps' }), ol));
      }
      if (g.traps) card.appendChild(h('div', { class: 'sg-block sg-trap' }, h('div', { class: 'sg-lbl', text: 'Traps & conventions' }), md(g.traps)));
      if (g.check) card.appendChild(h('div', { class: 'sg-block sg-check' }, h('div', { class: 'sg-lbl', text: 'Sanity check' }), md(g.check)));
      list.appendChild(card);
    });
    return list;
  }
  function openGuide(t) {
    if (!hasGuide(t)) return;
    QBCards.sheet({
      title: 'Solving Guide · ' + t.title,
      message: 'Board-exam patterns (under 3 min)',
      content: guideBody(t),
      cancelText: 'Close'
    });
  }
  function guideBtn(t) {
    if (!hasGuide(t)) return null;
    return h('button', { class: 'guide-btn', 'aria-label': 'Open solving guide', text: 'Guide',
      onclick: function () { openGuide(t); } });
  }
  function makeCustom(set) {
    var memor = set.tier === 'easy' || set.tier === 'average';
    var itemStart = 0, shownIdx = -1;
    return {
      partWord: set.tier === 'exam' ? 'Part' : 'Step',
      top: function (main, ref) {
        var r = _run;
        if (shownIdx !== r.idx) { shownIdx = r.idx; itemStart = Date.now(); }
        var clock = h('span', { class: 'drill-clock' });
        main.appendChild(h('div', { class: 'drill-top' },
          h('div', { class: 'drill-count' },
            h('span', { class: 'grow', text: ref.topic.title + ' · ' + (r.idx + 1) + ' of ' + r.items.length + (ref.rep ? ' · again' : '') }),
            clock, guideBtn(ref.topic), readMoreBtn(readMoreFor(aboutRef(ref)))),
          h('div', { class: 'meter thin' }, h('div', { style: 'width:' + Math.round(100 * r.idx / r.items.length) + '%' }))));
        if (!memor) {
          var tick = function () {
            if (!document.body.contains(clock)) { clearInterval(iv); return; }
            clock.textContent = fmtTime((Date.now() - itemStart) / 1000);
          };
          var iv = setInterval(tick, 1000); tick();
        }
      },
      record: function (ref, it, ok, tries, info) {
        var r = _run, clean = ok && !(memor && info.peeked);
        var sk = statKey(ref);
        var s = _dstats[sk] || (_dstats[sk] = { seen: 0, right: 0 });
        s.seen++; if (clean) s.right++; s.ok = clean; s.at = Date.now();
        saveStats();
        if (!ref.rep) { r.results.push({ ref: ref, ok: clean, secs: (Date.now() - itemStart) / 1000 }); if (clean) r.firstTry++; }
        if (!clean) (ref.item.f || []).forEach(function (id) { var f = ref.topic._f && ref.topic._f[id]; if (f) r.weak[ref.topic.id + '|' + id] = f; });
        // Easy and Average are for memorising: a problem that needed the formula or the answer comes back
        if (memor && !clean && ref.rep < 2) {
          r.items.splice(Math.min(r.items.length, r.idx + 3), 0, { sec: 0, item: ref.item, topic: ref.topic, card: ref.card, rep: ref.rep + 1 });
        }
      },
      summary: function (main) {
        var r = _run, secs = (Date.now() - r.started) / 1000;
        QBUI.setTitle(set.name);
        var right = r.firstTry, n = r.planned;
        if (set.id !== 'adhoc') { set.last = { right: right, total: n, at: Date.now(), secs: Math.round(secs) }; saveSets(); }
        main.appendChild(h('div', { class: 'hero center' },
          h('div', { class: 'big-score', text: right + ' / ' + n }),
          h('div', { class: 'hero-sub', text: memor ? 'right the first time, from memory' : 'right without showing the answer' }),
          h('div', { class: 'hero-sub', text: tierName(set.tier) + ' · ' + fmtTime(secs) + ' in all' +
            (!memor && r.results.length ? ' · ' + fmtTime(secs / r.results.length) + ' a problem' : '') })));
        var weak = Object.keys(r.weak).map(function (k) { return r.weak[k]; });
        if (weak.length) {
          main.appendChild(h('div', { class: 'section-label', text: memor ? 'Formulas to go over' : 'Formulas behind the ones you missed' }));
          var g = h('div', { class: 'group' });
          weak.forEach(function (f) { g.appendChild(formulaRow(f)); });
          main.appendChild(g);
        }
        main.appendChild(h('button', { class: 'btn block', text: 'Another round', onclick: function () { _run = null; startSet(set); } }));
        main.appendChild(h('button', { class: 'btn secondary block', text: 'Done', onclick: function () { _run = null; QBUI.leave('#/driller'); } }));
        _run = { key: 'done', setId: null, items: [], idx: 0 };
      }
    };
  }
  function formulaRow(f) {
    return h('div', { class: 'group-row formula-row' },
      h('div', { class: 'grow' }, h('span', { class: 'sub', text: f.name }), h('div', { class: 'formula-tex' }, f.tex ? tex(f.tex, true) : md(f.md)),
        f.note ? h('div', { class: 'sub' }, md(f.note)) : null));
  }

  // ---------- Drill tab ----------
  function setSummary(s) {
    var names = (s.topics || []).map(function (id) { var t = topicById(id); return t ? t.title : null; }).filter(Boolean);
    var txt = names.length > 2 ? names.slice(0, 2).join(', ') + ' and ' + (names.length - 2) + ' more' : names.join(', ');
    var auto = s.name.indexOf(names[0] || '\u0000') === 0;      // named after its topics: do not list them twice
    return tierName(s.tier) + ' · ' + (auto ? names.length + (names.length === 1 ? ' topic' : ' topics') : (txt || 'no topics')) + ' · ' + (s.count || 10) + ' a round';
  }
  function setMenu(s, redraw) {
    QBCards.sheet({ title: s.name, items: [
      { label: 'Edit', onclick: function () { QBUI.go('#/driller/set?id=' + encodeURIComponent(s.id)); } },
      { label: 'Delete', danger: true, onclick: function () {
        if (!confirm('Delete the set "' + s.name + '"? Your record on its problems stays.')) return;
        _sets = _sets.filter(function (x) { return x !== s; }); saveSets().then(redraw);
      } }
    ] });
  }
  // a folded subject block (closed by default); its open state is kept while the app runs
  var _folds = {};
  function foldBlock(key, title, countEl, fill, openDefault) {
    var det = h('details', { class: 'pick-subject fold-subject' }, h('summary', {}, h('span', { class: 'grow', text: title }), countEl));
    det.open = _folds[key] != null ? _folds[key] : !!openDefault;
    det.addEventListener('toggle', function () { _folds[key] = det.open; });
    var g = h('div', { class: 'group' });
    fill(g);
    det.appendChild(g);
    return det;
  }
  function renderTab(params, main) {
    QBUI.setTitle('Drill');
    loadBank().then(function () {
      main.innerHTML = '';
      // ---- sets: Sort and New set sit in the heading, so nothing trails below the list ----
      var head = h('div', { class: 'section-label set-head' }, h('span', { class: 'grow', text: 'Sets' }));
      var sorter = QBUI.sortControl({ key: 'drillSets', options: [['used', 'Last used'], ['name', 'Name'], ['tier', 'Level'], ['created', 'Newest']],
        onChange: function () { paint(); } });
      if (_sets.length > 1) head.appendChild(sorter.el);
      head.appendChild(h('button', { class: 'capsule new-set', text: '+ New set', onclick: function () { QBUI.go('#/driller/set?new=1'); } }));
      main.appendChild(head);
      var list = h('div', { class: 'group setlist2' });
      main.appendChild(list);
      function paint() {
        list.innerHTML = '';
        if (!_sets.length) { list.appendChild(h('div', { class: 'group-row' }, h('div', { class: 'grow' },
          h('span', { class: 'title', text: 'No sets yet' }),
          h('span', { class: 'sub', text: 'A set is a choice of topics and a level. The problems are drawn fresh every round.' })))); return; }
        var how = sorter.value(), order = TIERS.map(function (t) { return t[0]; });
        _sets.slice().sort(function (a, b) {
          if (how === 'name') return QBUI.cmpText(a.name, b.name);
          if (how === 'tier') return (order.indexOf(a.tier) - order.indexOf(b.tier)) || QBUI.cmpText(a.name, b.name);
          if (how === 'created') return (b.created || 0) - (a.created || 0);
          return (b.used || b.created || 0) - (a.used || a.created || 0);
        }).forEach(function (s) {
          list.appendChild(h('div', { class: 'group-row set-row2' },
            h('button', { class: 'grow set-open', onclick: function () { startSet(s); } },
              h('span', { class: 'title', text: s.name }),
              h('span', { class: 'sub', text: setSummary(s) })),
            s.last ? h('span', { class: 'value', text: s.last.right + '/' + s.last.total }) : null,
            h('button', { class: 'iconbtn more-btn', 'aria-label': 'Set options', html: QBUI.icon('more'),
              onclick: function (e) { e.stopPropagation(); setMenu(s, function () { renderTab(params, main); }); } })));
        });
      }
      paint();

      // ---- practise one topic: one subject list, every subject folded ----
      var tree = subjectTree(false);
      if (!tree.length) return;
      var th = h('div', { class: 'section-label set-head' }, h('span', { class: 'grow', text: 'Practise a topic' }));
      var tsort = QBUI.sortControl({ key: 'drillTopics', options: [['subject', 'Subject'], ['name', 'Name'], ['size', 'Most problems']],
        onChange: function () { paintTopics(); } });
      th.appendChild(tsort.el);
      main.appendChild(th);
      var tbox = h('div', { class: 'drill-topics' });
      main.appendChild(tbox);
      function topicNav(t, showSubject) {
        return h('button', { class: 'group-row nav', onclick: function () { QBUI.go('#/driller/topic?id=' + encodeURIComponent(t.id)); } },
          h('div', { class: 'grow' }, h('span', { class: 'title', text: t.title }),
            h('span', { class: 'sub', text: (showSubject ? homeSubject(t) + ' · ' : '') + (t.formulas || []).length + ' formulas · ' + t.items.length + ' problems' })),
          h('span', { class: 'chev' }));
      }
      function paintTopics() {
        tbox.innerHTML = '';
        var how = tsort.value();
        if (how === 'subject') {
          tree.forEach(function (s) {
            tbox.appendChild(foldBlock('tab:' + s.name, s.name, h('span', { class: 'count', text: String(s.topics.length) }),
              function (g) { s.topics.forEach(function (t) { g.appendChild(topicNav(t, false)); }); }, false));
          });
          return;
        }
        var all = [];
        tree.forEach(function (s) { all = all.concat(s.topics); });
        if (how === 'name') all.sort(function (a, b) { return QBUI.cmpText(a.title, b.title); });
        else all.sort(function (a, b) { return b.items.length - a.items.length; });
        var g = h('div', { class: 'group' });
        all.forEach(function (t) { g.appendChild(topicNav(t, true)); });
        tbox.appendChild(g);
      }
      paintTopics();
    });
  }
  function list_() { return list(); }

  // one topic: start a round at any level, and its formula list
  function renderTopic(params, main) {
    loadBank().then(function () {
      var t = topicById(params.get('id'));
      if (!t) { main.appendChild(h('div', { class: 'empty', text: 'This topic is not in the app.' })); return; }
      QBUI.setTitle(t.title);
      main.appendChild(h('div', { class: 'hero' },
        h('div', { class: 'hero-kicker', text: [homeSubject(t), t.lesson].filter(Boolean).join(' · ') }),
        h('div', { class: 'hero-title', text: t.title })));
      main.appendChild(h('div', { class: 'section-label', text: 'Start a round of 10' }));
      var g = h('div', { class: 'group' });
      TIERS.forEach(function (tr) {
        var n = tierCount(t, tr[0]);
        g.appendChild(h('button', { class: 'group-row nav' + (n ? '' : ' dim'), onclick: function () {
          if (!n) { toast('Nothing at this level yet.'); return; }
          _adhoc = { id: 'adhoc', name: t.title, topics: [t.id], tier: tr[0], count: 10 };
          startSet(_adhoc);
        } },
          h('div', { class: 'grow' }, h('span', { class: 'title', text: tr[1] }), h('span', { class: 'sub', text: tr[2] })),
          h('span', { class: 'value', text: String(n) }), h('span', { class: 'chev' })));
      });
      main.appendChild(g);
      var more = readMoreFor(aboutRef({ topic: t }));
      if (more) main.appendChild(h('div', { class: 'group' }, h('button', { class: 'group-row nav topic-read', onclick: function () { QBUI.go(more); } },
        h('div', { class: 'grow' }, h('span', { class: 'title', text: 'Read more on this topic' }), h('span', { class: 'sub', text: 'The reviewer, or the reading pack when there is no reviewer' })),
        h('span', { class: 'chev' }))));
      if (hasGuide(t)) main.appendChild(h('div', { class: 'group' }, h('button', { class: 'group-row nav topic-guide', onclick: function () { openGuide(t); } },
        h('div', { class: 'grow' }, h('span', { class: 'title', text: 'Solving Guide (Under 3 min)' }),
          h('span', { class: 'sub', text: (Array.isArray(t.solvingGuide) ? t.solvingGuide.length + ' problem patterns · ' : '') + 'step-by-step board methodology' })),
        h('span', { class: 'chev' }))));
      if ((t.formulas || []).length) {
        main.appendChild(h('div', { class: 'section-label', text: 'Formulas (' + t.formulas.length + ')' }));
        var g2 = h('div', { class: 'group' });
        t.formulas.forEach(function (f) { g2.appendChild(formulaRow(f)); });
        main.appendChild(g2);
      }
    });
  }

  // create or edit a set: name, level and size in one short block; topics folded by subject;
  // Save stays at the bottom of the screen however far the topic list runs.
  var MAX_COUNT = 500;
  function renderSetEditor(params, main) {
    loadBank().then(function () {
      var st = params.get('id') ? setById(params.get('id')) : null;
      if (params.get('id') && !st) { main.appendChild(h('div', { class: 'empty', text: 'This set is no longer there.' })); return; }
      QBUI.setTitle(st ? 'Edit set' : 'New set');
      var picked = {}, tier = st ? st.tier : 'easy', count = st ? (st.count || 10) : 10;
      (st ? st.topics : []).forEach(function (id) { picked[id] = 1; });
      var openSub = {}, openTopic = {};
      function lc(s) { return String(s || '').toLowerCase(); }

      var nameIn = h('input', { type: 'text', class: 'setname-in', value: st ? st.name : '', placeholder: 'Named after its topics' });
      var lvlSeg = h('div', { class: 'segmented level-seg' });
      var lvlNote = h('div', { class: 'level-note' });
      var countIn = h('input', { type: 'number', class: 'count-in', min: '1', max: String(MAX_COUNT), step: '1', inputmode: 'numeric',
        value: String(count), 'aria-label': 'Problems a round' });
      function setCount(n, quiet) {
        n = Math.round(+n);
        if (!isFinite(n) || n < 1) n = 1;
        if (n > MAX_COUNT) n = MAX_COUNT;
        count = n;
        if (!quiet) countIn.value = String(n);
        paintStatus();
      }
      countIn.addEventListener('input', function () { if (+countIn.value >= 1) setCount(countIn.value, true); });
      countIn.addEventListener('change', function () { setCount(countIn.value); });
      var stepper = h('div', { class: 'stepper' },
        h('button', { class: 'step-btn', 'aria-label': 'Fewer', text: '−', onclick: function () { setCount(count - (count > 20 ? 5 : 1)); } }),
        countIn,
        h('button', { class: 'step-btn', 'aria-label': 'More', text: '+', onclick: function () { setCount(count + (count >= 20 ? 5 : 1)); } }));
      main.appendChild(h('div', { class: 'group set-form' },
        h('label', { class: 'group-row input-row' }, h('span', { class: 'title', text: 'Name' }), nameIn),
        h('div', { class: 'group-row level-row' }, lvlSeg, lvlNote),
        h('div', { class: 'group-row count-row' }, h('span', { class: 'title grow', text: 'Problems a round' }), stepper)));

      var th = h('div', { class: 'section-label set-head' }, h('span', { class: 'grow', text: 'Topics' }));
      var tsort = QBUI.sortControl({ key: 'drillPick', options: [['subject', 'Subject'], ['name', 'Name'], ['size', 'Most problems']], onChange: function () { paintTopics(); } });
      th.appendChild(tsort.el);
      main.appendChild(th);
      var findIn = h('input', { type: 'search', class: 'topic-find', placeholder: 'Find a topic or subtopic' });
      var findT = null;
      findIn.addEventListener('input', function () { clearTimeout(findT); findT = setTimeout(paintTopics, 150); });
      main.appendChild(findIn);
      var tbox = h('div', { class: 'pick-topics' });
      main.appendChild(tbox);
      var hiddenNote = h('p', { class: 'footnote' });
      main.appendChild(hiddenNote);
      var status = h('div', { class: 'set-status' });
      var save = h('button', { class: 'btn', text: 'Save', onclick: function () { commit(false); } });
      var saveGo = h('button', { class: 'btn secondary', text: 'Save and start', onclick: function () { commit(true); } });
      main.appendChild(h('div', { class: 'sticky-cta set-save' }, status, h('div', { class: 'btnrow' }, saveGo, save)));

      function paintLevels() {
        lvlSeg.innerHTML = '';
        TIERS.forEach(function (tr) {
          lvlSeg.appendChild(h('button', { class: tier === tr[0] ? 'on' : '', text: tr[1], 'data-tier': tr[0],
            onclick: function () { tier = tr[0]; paintLevels(); paintTopics(); } }));
        });
        lvlNote.textContent = TIERS.filter(function (x) { return x[0] === tier; })[0][2];
      }
      // a subtopic whose topic is picked as well is covered by the topic
      function cleanIds() {
        return Object.keys(picked).filter(function (id) { var t = topicById(id); return t && !(t.parent && picked[t.parent]); });
      }
      function paintStatus() {
        var ids = cleanIds(), total = pool(ids, tier).length, txt;
        if (!ids.length) txt = 'Pick at least one topic.';
        else {
          txt = ids.length + (ids.length === 1 ? ' topic' : ' topics') + ' · ' + total + (total === 1 ? ' problem' : ' problems') + ' at the ' + tierName(tier) + ' level';
          if (total && (tier === 'easy' || tier === 'average')) txt += '; numbers change every time';
          else if (total && total < count) txt += '; a round will have ' + total;
        }
        status.textContent = txt;
        save.disabled = saveGo.disabled = !ids.length || !total;
      }
      function toggleTopic(t) {
        if (picked[t.id]) delete picked[t.id];
        else { picked[t.id] = 1; (t.subs || []).forEach(function (s) { delete picked[s.id]; }); }
        paintTopics();
      }
      function toggleSub(t, s) {
        var subs = t.subs || [];
        if (picked[t.id]) { delete picked[t.id]; subs.forEach(function (x) { if (x !== s) picked[x.id] = 1; }); }
        else if (picked[s.id]) delete picked[s.id];
        else {
          picked[s.id] = 1;
          if (subs.every(function (x) { return picked[x.id]; })) { subs.forEach(function (x) { delete picked[x.id]; }); picked[t.id] = 1; }
        }
        paintTopics();
      }
      function topicRows(t, g, showSubject, q) {
        var n = tierCount(t, tier), on = !!picked[t.id];
        var subs = (t.subs || []).filter(function (s) { return picked[s.id] || tierCount(s, tier); });
        var part = on ? 0 : subs.filter(function (s) { return picked[s.id]; }).length;
        var bits = [];
        if (showSubject) bits.push(homeSubject(t));
        if (!t.bankOnly) bits.push((t.formulas || []).length + ' formulas');
        bits.push(n ? n + (n === 1 ? ' problem' : ' problems') : 'nothing at this level');
        if (part) bits.push(part + ' of ' + subs.length + ' subtopics');
        var open = subs.length > 1 && (!!openTopic[t.id] ||
          (!!q && lc(t.title).indexOf(q) < 0 && subs.some(function (s) { return lc(s.title).indexOf(q) >= 0; })));
        g.appendChild(h('div', { class: 'group-row pick-topic' + (n ? '' : ' dim') + (on ? ' picked' : part ? ' part' : '') },
          h('button', { class: 'grow pick-main', onclick: function () { toggleTopic(t); } },
            h('span', { class: 'title', text: t.title }), h('span', { class: 'sub', text: bits.join(' · ') })),
          on || part ? h('span', { class: 'tick', text: on ? '✓' : '–' }) : null,
          subs.length > 1 ? h('button', { class: 'iconbtn sub-toggle' + (open ? ' open' : ''), 'aria-label': (open ? 'Hide' : 'Show') + ' the subtopics',
            text: '›', onclick: function () { openTopic[t.id] = !open; paintTopics(); } }) : null));
        if (open) subs.forEach(function (s) {
          var sn = tierCount(s, tier), son = on || !!picked[s.id];
          g.appendChild(h('button', { class: 'group-row pick-sub' + (son ? ' picked' : ''), onclick: function () { toggleSub(t, s); } },
            h('div', { class: 'grow' }, h('span', { class: 'title', text: s.title }), h('span', { class: 'sub', text: sn + (sn === 1 ? ' problem' : ' problems') })),
            son ? h('span', { class: 'tick', text: '✓' }) : null));
        });
      }
      function paintTopics() {
        var y = window.scrollY;
        tbox.innerHTML = '';
        var how = tsort.value(), q = lc(findIn.value).trim(), hidden = 0;
        function hasPick(t) { return picked[t.id] || (t.subs || []).some(function (s) { return picked[s.id]; }); }
        function keep(t, subj) {
          if (q && lc(t.title).indexOf(q) < 0 && lc(subj).indexOf(q) < 0 &&
            !(t.subs || []).some(function (s) { return lc(s.title).indexOf(q) >= 0; })) return false;
          if (hasPick(t)) return true;
          if (!tierCount(t, tier)) { hidden++; return false; }
          return true;
        }
        var tree = subjectTree(true, picked);
        if (how === 'subject') {
          tree.forEach(function (s) {
            var rows = s.topics.filter(function (t) { return keep(t, s.name); });
            if (!rows.length) return;
            var n = rows.filter(hasPick).length;
            var det = h('details', { class: 'pick-subject fold-subject' }, h('summary', {},
              h('span', { class: 'grow', text: s.name }),
              n ? h('span', { class: 'count on', text: n + ' picked' }) : h('span', { class: 'count', text: String(rows.length) })));
            det.open = q ? true : (openSub[s.name] != null ? openSub[s.name] : !!n);
            det.addEventListener('toggle', function () { if (!q) openSub[s.name] = det.open; });
            var g = h('div', { class: 'group' });
            rows.forEach(function (t) { topicRows(t, g, false, q); });
            det.appendChild(g);
            tbox.appendChild(det);
          });
        } else {
          var all = [];
          tree.forEach(function (s) { s.topics.forEach(function (t) { if (keep(t, s.name)) all.push(t); }); });
          if (how === 'name') all.sort(function (a, b) { return QBUI.cmpText(a.title, b.title); });
          else all.sort(function (a, b) { return tierCount(b, tier) - tierCount(a, tier); });
          if (all.length) { var g2 = h('div', { class: 'group' }); all.forEach(function (t) { topicRows(t, g2, true, q); }); tbox.appendChild(g2); }
        }
        if (!tbox.children.length) tbox.appendChild(h('div', { class: 'empty', text: q ? 'No topic matches “' + findIn.value.trim() + '”.' : 'Nothing at this level yet.' }));
        hiddenNote.textContent = hidden ? hidden + (hidden === 1 ? ' topic has' : ' topics have') + ' nothing at the ' + tierName(tier) + ' level, so ' +
          (hidden === 1 ? 'it is' : 'they are') + ' not listed' + (tier !== 'difficult' ? ' (problems from the question bank are at the Difficult level)' : '') + '.' : '';
        paintStatus();
        window.scrollTo(0, y);
      }
      function commit(start) {
        setCount(countIn.value);
        var ids = cleanIds();
        if (!ids.length) return;
        var auto = ids.map(function (id) { return topicById(id).title; });
        var name = nameIn.value.trim() || ((auto.length > 2 ? auto.slice(0, 2).join(', ') + ' +' + (auto.length - 2) : auto.join(', ')) + ' · ' + tierName(tier));
        var s = st;
        if (!s) { s = { id: 'ds' + Date.now().toString(36), created: Date.now() }; _sets.push(s); }
        s.name = name; s.topics = ids; s.tier = tier; s.count = count;
        saveSets().then(function () {
          if (start && newRun(s)) { s.used = Date.now(); saveSets(); QBUI.swap('#/driller/run?set=' + encodeURIComponent(s.id)); }
          else QBUI.leave('#/driller');
        });
      }
      paintLevels(); paintTopics();
    });
  }
  function renderSetRun(params, main) {
    loadBank().then(function () {
      var set = setById(params.get('set'));
      if (!set) { main.appendChild(h('div', { class: 'empty', text: 'This set is no longer there.' }));
        main.appendChild(h('button', { class: 'btn block', text: 'Back to Drill', onclick: function () { QBUI.leave('#/driller'); } })); return; }
      if (!_run || _run.setId !== set.id) {
        if (!newRun(set)) { main.appendChild(h('div', { class: 'empty', text: 'No problems at this level for these topics yet.' })); return; }
      }
      QBUI.setTitle(set.name);
      showItem(main);
    });
  }
  QBUI.route('driller', renderTab);
  QBUI.route('driller/set', renderSetEditor);
  QBUI.route('driller/topic', renderTopic);
  QBUI.route('driller/run', renderSetRun);

  return { load: load, list: list, loadBank: loadBank, pool: pool, topics: allTopics, tiers: TIERS, cardItem: cardItem, evaluate: evaluate, grade: grade, stats: drillRowStats, _fmt: fmtNum,
    calc: calc, instantiate: instantiate };
})();
