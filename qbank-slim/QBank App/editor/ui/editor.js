/* QBank Editor - client. Talks to server.py, which owns the workbook. */
(function () {
  'use strict';

  // ------------------------------------------------------------------ helpers
  var $ = function (id) { return document.getElementById(id); };
  function el(tag, attrs) {
    var n = document.createElement(tag);
    if (attrs) Object.keys(attrs).forEach(function (k) {
      var v = attrs[k];
      if (v == null || v === false) return;
      if (k === 'text') n.textContent = v;
      else if (k === 'html') n.innerHTML = v;
      else if (k === 'class') n.className = v;
      else if (k.slice(0, 2) === 'on') n.addEventListener(k.slice(2), v);
      else if (k === 'value') n.value = v;
      else n.setAttribute(k, v === true ? '' : v);
    });
    for (var i = 2; i < arguments.length; i++) {
      var c = arguments[i];
      if (c == null || c === false) continue;
      if (Array.isArray(c)) c.forEach(function (x) { if (x != null) n.appendChild(typeof x === 'string' ? document.createTextNode(x) : x); });
      else n.appendChild(typeof c === 'string' ? document.createTextNode(c) : c);
    }
    return n;
  }
  function api(path, body) {
    var opt = body === undefined ? {} : { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify(body) };
    return fetch(path, opt).then(function (r) {
      return r.json().then(function (j) { if (!r.ok) throw new Error(j.error || ('HTTP ' + r.status)); return j; });
    });
  }
  var toastTimer;
  function toast(msg, ms) {
    var t = $('toast'); t.textContent = msg; t.hidden = false;
    clearTimeout(toastTimer); toastTimer = setTimeout(function () { t.hidden = true; }, ms || 2200);
  }
  function fmtTime(iso) {
    if (!iso) return '';
    var d = new Date(iso);
    return d.toLocaleDateString(undefined, { day: 'numeric', month: 'short' }) + ' ' +
      d.toLocaleTimeString(undefined, { hour: '2-digit', minute: '2-digit' });
  }
  function store(k, v) { try { if (v === undefined) return localStorage.getItem(k); localStorage.setItem(k, v); } catch (e) { return null; } }
  function short(t, n) { t = String(t || ''); return t.length > n ? t.slice(0, n - 1) + '…' : t; }

  var WARN_RE = /^\s*([A-Z][A-Z ]{3,}?)\s+-\s+see MY NOTES/;
  function warningOf(flag) { var m = WARN_RE.exec(flag || ''); return m ? m[1] : ''; }
  var STATUS_LABEL = { CONFIRMED: 'Fact verified', UNCHECKED: 'Source only', UNKNOWN: 'Unknown' };
  var STATUS_EXPLAIN = {
    CONFIRMED: 'The answer itself was checked: recomputed, cited, or settled by definition. Say how in Basis.',
    UNCHECKED: 'Copied faithfully from the source, but nobody has checked whether the answer is actually right.',
    UNKNOWN: 'A defect was found and its disposition is not decided yet. Do not leave cards here.'
  };
  var LETTERS = ['A', 'B', 'C', 'D'];

  // ------------------------------------------------------------------ state
  var S = {
    headers: [], cards: [], byId: {}, tax: [], version: -1,
    warnings: [], types: [], statuses: [],
    view: [], cur: null, draft: null, base: null, selected: new Set(), lastClick: null,
    changed: new Set(), rowH: 88
  };

  // ------------------------------------------------------------------ loading
  function loadCards() {
    return api('/api/cards').then(function (j) {
      S.headers = j.headers; S.version = j.version;
      S.warnings = j.warnings; S.types = j.types; S.statuses = j.statuses;
      S.cards = j.rows.map(function (r) {
        var o = {};
        for (var i = 0; i < j.headers.length; i++) o[j.headers[i]] = r[i];
        return indexCard(o);
      });
      S.byId = {};
      S.cards.forEach(function (c) { S.byId[c.CardID] = c; });
    });
  }
  function indexCard(o) {
    o._hay = [o.CardID, o.Question, o.A, o.B, o.C, o.D, o['Answer text'], o['MY NOTES'], o.Correction, o.Source, o.Flag]
      .join(' \u0001 ').toLowerCase();
    o._warn = warningOf(o.Flag);
    o._mcq = LETTERS.some(function (L) { return (o[L] || '').trim(); });
    return o;
  }
  function loadTax() { return api('/api/taxonomy').then(function (t) { S.tax = t; }); }
  function loadChanged() {
    return api('/api/history?limit=1000000').then(function (h) {
      S.changed = new Set(h.map(function (e) { return e.id; }));
    });
  }
  function areaOf(name) { for (var i = 0; i < S.tax.length; i++) if (S.tax[i].name === name) return S.tax[i]; return null; }
  function topicOf(area, name) {
    var a = areaOf(area); if (!a) return null;
    for (var i = 0; i < a.topics.length; i++) if (a.topics[i].name === name) return a.topics[i];
    return null;
  }

  // ------------------------------------------------------------------ filters
  var F = {};
  function opt(v, label) { return el('option', { value: v, text: label }); }
  function fillSelect(sel, items, keep) {
    var prev = keep ? sel.value : '';
    sel.innerHTML = '';
    items.forEach(function (it) { sel.appendChild(opt(it[0], it[1])); });
    if (keep && Array.prototype.some.call(sel.options, function (o) { return o.value === prev; })) sel.value = prev;
  }
  function buildFilters() {
    var areas = [['', 'All subject areas']].concat(S.tax.filter(function (a) { return a.count; })
      .map(function (a) { return [a.name, a.name + '  (' + a.count + ')']; }));
    fillSelect($('fArea'), areas, true);
    fillTopicFilter(); fillSheetFilter();
    var groups = {};
    S.cards.forEach(function (c) { groups[c.Group] = (groups[c.Group] || 0) + 1; });
    fillSelect($('fGroup'), [['', 'All source groups']].concat(Object.keys(groups).sort().map(function (g) { return [g, g + '  (' + groups[g] + ')']; })), true);
    fillSelect($('fWarn'), [['', 'Any'], ['none', 'No warning'], ['any', 'Any warning']].concat(S.warnings.map(function (w) { return [w, w.charAt(0) + w.slice(1).toLowerCase()]; })), true);
    fillSelect($('fType'), [['', 'Any'], ['-', 'Not set']].concat(S.types.map(function (t) { return [t, t]; })), true);
  }
  function fillTopicFilter() {
    var a = areaOf($('fArea').value);
    var tops = a ? a.topics.filter(function (t) { return t.count; }) : [];
    fillSelect($('fTopic'), [['', a ? 'All topics' : '—']].concat(tops.map(function (t) { return [t.name, t.name + '  (' + t.count + ')']; })), true);
    $('fTopic').disabled = !a;
    var t = a && topicOf(a.name, $('fTopic').value);
    var subs = t ? t.subs.filter(function (x) { return x.count; }) : [];
    fillSelect($('fSub'), [['', t ? 'All subtopics' : '—']].concat(subs.map(function (x) { return [x.name, x.name + '  (' + x.count + ')']; })), true);
    $('fSub').disabled = !t;
  }
  function fillSheetFilter() {
    var g = $('fGroup').value, sheets = {};
    S.cards.forEach(function (c) { if (!g || c.Group === g) sheets[c.Sheet] = (sheets[c.Sheet] || 0) + 1; });
    fillSelect($('fSheet'), [['', 'All sheets']].concat(Object.keys(sheets).sort().map(function (x) { return [x, x + '  (' + sheets[x] + ')']; })), true);
  }
  function readFilters() {
    var st = {};
    Array.prototype.forEach.call($('fStatus').children, function (b) { st[b.dataset.v] = b.classList.contains('on'); });
    return {
      q: $('fSearch').value.trim().toLowerCase(), area: $('fArea').value, topic: $('fTopic').value, sub: $('fSub').value,
      group: $('fGroup').value, sheet: $('fSheet').value, status: st, warn: $('fWarn').value,
      type: $('fType').value, format: $('fFormat').value, notes: $('fNotes').checked, changed: $('fChanged').checked
    };
  }
  function applyFilters(keepScroll) {
    var f = readFilters();
    var terms = f.q ? f.q.split(/\s+/) : [];
    S.view = S.cards.filter(function (c) {
      if (f.area && c['Subject Area'] !== f.area) return false;
      if (f.topic && c.Topic !== f.topic) return false;
      if (f.sub && c.Subtopic !== f.sub) return false;
      if (f.group && c.Group !== f.group) return false;
      if (f.sheet && c.Sheet !== f.sheet) return false;
      if (f.status[c.Status || 'UNKNOWN'] === false) return false;
      if (f.warn === 'none' && c._warn) return false;
      if (f.warn === 'any' && !c._warn) return false;
      if (f.warn && f.warn !== 'none' && f.warn !== 'any' && c._warn !== f.warn) return false;
      if (f.type === '-' && c.Type) return false;
      if (f.type && f.type !== '-' && c.Type !== f.type) return false;
      if (f.format === 'mcq' && !c._mcq) return false;
      if (f.format === 'open' && c._mcq) return false;
      if (f.notes && !(c['MY NOTES'] || '').trim()) return false;
      if (f.changed && !S.changed.has(c.CardID)) return false;
      for (var i = 0; i < terms.length; i++) if (c._hay.indexOf(terms[i]) < 0) return false;
      return true;
    });
    $('count').textContent = S.view.length.toLocaleString() + (S.view.length === S.cards.length ? ' cards' : ' of ' + S.cards.length.toLocaleString() + ' cards');
    $('vspace').style.height = (S.view.length * S.rowH) + 'px';
    if (!keepScroll) $('vscroll').scrollTop = 0;
    renderRows(true);
    updateSelInfo();
  }

  // ------------------------------------------------------------------ list
  var rendered = {};
  function renderRows(force) {
    var sc = $('vscroll'), h = sc.clientHeight || 800;
    var first = Math.max(0, Math.floor(sc.scrollTop / S.rowH) - 6);
    var last = Math.min(S.view.length, Math.ceil((sc.scrollTop + h) / S.rowH) + 6);
    if (force) { $('vspace').innerHTML = ''; rendered = {}; }
    var keep = {};
    for (var i = first; i < last; i++) {
      var c = S.view[i];
      keep[i] = true;
      if (rendered[i] && rendered[i].id === c.CardID) continue;
      if (rendered[i]) rendered[i].node.remove();
      var node = rowNode(c, i);
      $('vspace').appendChild(node);
      rendered[i] = { id: c.CardID, node: node };
    }
    Object.keys(rendered).forEach(function (k) { if (!keep[k]) { rendered[k].node.remove(); delete rendered[k]; } });
  }
  function rowNode(c, i) {
    var box = el('input', { type: 'checkbox', class: 'rsel', title: 'Select for a change to several cards' });
    box.checked = S.selected.has(c.CardID);
    box.addEventListener('click', function (e) { e.stopPropagation(); toggleSel(c.CardID, i, e.shiftKey, box.checked); });
    var tags = [];
    if (c._warn) tags.push(el('span', { class: 'tag warn', text: c._warn }));
    if (c.Type) tags.push(el('span', { class: 'tag type', text: c.Type }));
    if (S.changed.has(c.CardID)) tags.push(el('span', { class: 'tag changed', text: 'edited' }));
    var tax = [c['Subject Area'], c.Topic, c.Subtopic].filter(Boolean).join(' › ') || 'no subject area';
    var n = el('div', { class: 'row' + (S.cur === c.CardID ? ' cur' : ''), 'data-id': c.CardID },
      box,
      el('div', { class: 'l1' }, el('span', { class: 'dot ' + (c.Status || 'UNKNOWN'), title: STATUS_LABEL[c.Status] || 'Unknown' }),
        el('span', { class: 'id', text: '#' + c['No.'] + ' · ' + c.Sheet + ' · ' + c.Group }), el('span', { class: 'spacer' }), tags),
      el('div', { class: 'l2', text: c.Question || '(no question text)' }),
      el('div', { class: 'l3', text: tax }));
    n.style.top = (i * S.rowH) + 'px';
    n.addEventListener('click', function (e) {
      if (e.shiftKey || e.ctrlKey) { toggleSel(c.CardID, i, e.shiftKey, !S.selected.has(c.CardID)); return; }
      openCard(c.CardID);
    });
    return n;
  }
  function markCurrent() {
    Object.keys(rendered).forEach(function (k) { rendered[k].node.classList.toggle('cur', rendered[k].id === S.cur); });
  }
  function scrollToCard(id) {
    var i = S.view.findIndex(function (c) { return c.CardID === id; });
    if (i < 0) return;
    var sc = $('vscroll'), top = i * S.rowH;
    if (top < sc.scrollTop || top + S.rowH > sc.scrollTop + sc.clientHeight) sc.scrollTop = top - sc.clientHeight / 3;
    renderRows();
  }

  // ------------------------------------------------------------------ selection (bulk)
  function toggleSel(id, idx, range, on) {
    if (range && S.lastClick != null) {
      var a = Math.min(S.lastClick, idx), b = Math.max(S.lastClick, idx);
      for (var i = a; i <= b; i++) { if (on) S.selected.add(S.view[i].CardID); else S.selected.delete(S.view[i].CardID); }
    } else {
      if (on) S.selected.add(id); else S.selected.delete(id);
    }
    S.lastClick = idx;
    renderRows(true); updateSelInfo(); showPane();
  }
  function updateSelInfo() {
    var n = S.selected.size;
    $('selInfo').textContent = n ? n + ' selected' : '';
    $('selAll').checked = n > 0 && S.view.length > 0 && S.view.every(function (c) { return S.selected.has(c.CardID); });
  }
  function showPane() {
    var bulk = S.selected.size >= 2;
    $('bulk').hidden = !bulk;
    $('form').hidden = bulk || !S.cur;
    $('emptyState').hidden = bulk || !!S.cur;
    if (bulk) renderBulk();
  }

  // ------------------------------------------------------------------ the card form
  var R = {};   // refs into the form
  function isDirty() { return !!(S.draft && Object.keys(diff()).length); }

  function openCard(id, force) {
    if (!force && S.cur && S.cur !== id && isDirty()) {
      return askUnsaved(function () { openCard(id, true); });
    }
    if (S.selected.size >= 2) { S.selected.clear(); renderRows(true); updateSelInfo(); }
    S.cur = id;
    var c = S.byId[id];
    S.base = {}; S.draft = {};
    Object.keys(c).forEach(function (k) { if (k.charAt(0) !== '_') { S.base[k] = c[k]; S.draft[k] = c[k]; } });
    S.draft._format = c._mcq ? 'mcq' : 'open';
    renderForm();
    markCurrent();
    showPane();
    $('editor').scrollTop = 0;
  }

  function diff() {
    var d = S.draft, b = S.base, out = {};
    if (!d) return out;
    var fields = ['Question', 'A', 'B', 'C', 'D', 'Answer', 'Answer text', 'Type', 'Subject Area', 'Topic', 'Subtopic',
                  'Flag', 'MY NOTES', 'Status', 'Basis', 'Correction', 'Source'];
    var vals = {};
    fields.forEach(function (f) { vals[f] = d[f] == null ? '' : String(d[f]); });
    if (d._format === 'open') { LETTERS.forEach(function (L) { vals[L] = ''; }); vals.Answer = ''; }
    fields.forEach(function (f) {
      var nv = f === 'Question' || f === 'MY NOTES' || f === 'Basis' || f === 'Correction' || f === 'Flag' ? vals[f].replace(/\s+$/, '') : vals[f].trim();
      if (nv !== (b[f] || '')) out[f] = nv;
    });
    return out;
  }

  function fieldBox(label, hint, input, key) {
    var lab = el('label', {}, label, hint ? el('span', { class: 'hint', text: hint }) : null);
    if (key) { var m = el('span', { class: 'changed-mark', text: '' }); lab.appendChild(m); R['mark_' + key] = m; }
    return el('div', { class: 'field' }, lab, input);
  }
  function grow(t) { t.style.height = 'auto'; t.style.height = Math.min(t.scrollHeight + 2, 520) + 'px'; }
  function textIn(key, opts) {
    opts = opts || {};
    var n = opts.area ? el('textarea', { class: 'in' + (opts.cls ? ' ' + opts.cls : ''), rows: opts.rows || 2, spellcheck: 'true' })
                      : el('input', { class: 'in', type: 'text' });
    n.value = S.draft[key] || '';
    n.addEventListener('input', function () {
      S.draft[key] = n.value; if (opts.area) grow(n);
      if (opts.onInput) opts.onInput(n.value);
      refreshDirty();
    });
    if (opts.area) setTimeout(function () { grow(n); }, 0);
    R[key] = n;
    return n;
  }
  function seg(values, labels, cur, onPick, cls) {
    var box = el('div', { class: 'seg' + (cls ? ' ' + cls : '') });
    values.forEach(function (v, i) {
      var b = el('button', { type: 'button', 'data-v': v, text: labels[i], class: v === cur ? 'on' : '' });
      b.addEventListener('click', function () {
        Array.prototype.forEach.call(box.children, function (x) { x.classList.toggle('on', x === b); });
        onPick(v);
      });
      box.appendChild(b);
    });
    return box;
  }

  function renderForm() {
    var c = S.byId[S.cur], d = S.draft, f = $('form');
    R = {};
    f.innerHTML = '';
    f.onsubmit = function (e) { e.preventDefault(); save(); };

    // header
    f.appendChild(el('div', { class: 'ehead' },
      el('h2', { text: '#' + c['No.'] + ' · ' + c.Sheet }),
      el('span', { class: 'meta' }, el('code', { text: c.CardID }), '  ·  ', c.Group, c['Orig Q#'] ? '  ·  source item ' + String(c['Orig Q#']).replace(/\.0$/, '') : '')));
    R.conflict = el('div', { class: 'conflict', hidden: true });
    f.appendChild(R.conflict);

    // ---- question and answer
    var qa = el('div', { class: 'sec' }, el('div', { class: 'stitle', text: 'Question and answer' }));
    qa.appendChild(fieldBox('Question', null, textIn('Question', { area: true, cls: 'q', rows: 3 }), 'Question'));
    var fmt = el('div', { class: 'field' }, el('label', {}, 'Format', el('span', { class: 'hint', text: 'Multiple choice has options; an open-ended card has only an answer.' })),
      seg(['mcq', 'open'], ['Multiple choice', 'Open-ended'], d._format, function (v) { d._format = v; renderOptions(); refreshDirty(); }));
    qa.appendChild(fmt);
    R.opts = el('div', {});
    qa.appendChild(R.opts);
    var ansBtn = el('button', { type: 'button', class: 'minibtn', text: 'Copy from the correct option', title: 'Fill the answer text from the option marked correct' });
    ansBtn.addEventListener('click', function () {
      var L = (d.Answer || '').charAt(0);
      if (L && d[L]) { d['Answer text'] = d[L]; R['Answer text'].value = d[L]; refreshDirty(); }
    });
    R.ansBtn = ansBtn;
    qa.appendChild(fieldBox('Answer text', 'what the reader sees as the answer', el('div', { class: 'inline' }, textIn('Answer text'), ansBtn), 'Answer text'));
    f.appendChild(qa);
    renderOptions();

    // ---- classification
    var cl = el('div', { class: 'sec' }, el('div', { class: 'stitle', text: 'Classification' }));
    R.typeBox = el('div', {});
    cl.appendChild(fieldBox('Type', 'what kind of thinking the card asks for; separate from the format', R.typeBox, 'Type'));
    renderTypeField();
    R.taxBox = el('div', {});
    cl.appendChild(R.taxBox);
    f.appendChild(cl);
    renderTaxonomy();

    // ---- trust
    var tr = el('div', { class: 'sec trustbox' }, el('div', { class: 'stitle', text: 'Answer status and warnings' }));
    R.trust = tr;
    R.statusExplain = el('div', { class: 'explain', text: STATUS_EXPLAIN[d.Status] || '' });
    var stv = S.statuses.slice(), stl = stv.map(function (x) { return STATUS_LABEL[x] || x; });
    tr.appendChild(fieldBox('Status', null, el('div', {}, seg(stv, stl, d.Status, function (v) {
      d.Status = v; R.statusExplain.textContent = STATUS_EXPLAIN[v] || ''; refreshDirty();
    }, 'status'), R.statusExplain), 'Status'));
    tr.appendChild(fieldBox('Basis', 'how the answer was established', textIn('Basis', { area: true, rows: 2 }), 'Basis'));

    var wsel = el('select', { class: 'in' });
    wsel.appendChild(opt('', 'No warning'));
    S.warnings.forEach(function (w) { wsel.appendChild(opt(w, w.charAt(0) + w.slice(1).toLowerCase())); });
    var curW = warningOf(d.Flag);
    if (curW && S.warnings.indexOf(curW) < 0) wsel.appendChild(opt(curW, curW));
    wsel.value = curW;
    R.warnSel = wsel;
    R.warnInfo = el('div', { class: 'explain' });
    wsel.addEventListener('change', function () {
      var w = wsel.value, prev = d.Flag || '';
      if (w) {
        d.Flag = w + ' - see MY NOTES';
        R.warnInfo.textContent = prev && !warningOf(prev)
          ? 'The older note in the Flag field ("' + short(prev, 90) + '") is replaced by the warning. Put the reasoning in MY NOTES.'
          : 'A warning keeps the card out of review sessions unless "Cards with a warning" is ticked. Say what is wrong in MY NOTES and what the answer really is in Correction.';
      } else {
        if (warningOf(prev)) d.Flag = '';
        R.warnInfo.textContent = '';
      }
      R.Flag.value = d.Flag; grow(R.Flag);
      refreshDirty();
    });
    tr.appendChild(fieldBox('Warning', 'evidence that the printed key or text is wrong', el('div', {}, wsel, R.warnInfo), null));
    tr.appendChild(fieldBox('Correction', 'the right answer, stated on its own; shown under the answer', textIn('Correction', { area: true, rows: 2 }), 'Correction'));
    tr.appendChild(fieldBox('MY NOTES', 'reasoning, and how the reader can see it', textIn('MY NOTES', { area: true, rows: 3 }), 'MY NOTES'));
    var more = el('details', { class: 'more' }, el('summary', { text: 'Flag and source' }),
      fieldBox('Flag', 'verification note; a warning sits at its start', textIn('Flag', { area: true, rows: 2, onInput: function (v) {
        var w = warningOf(v); if (Array.prototype.some.call(R.warnSel.options, function (o) { return o.value === w; })) R.warnSel.value = w;
      } }), 'Flag'),
      fieldBox('Source', 'file and page the card was taken from', textIn('Source'), 'Source'));
    if (d.Flag && !warningOf(d.Flag)) more.open = true;
    tr.appendChild(more);
    f.appendChild(tr);

    // ---- history
    R.hist = el('div', { class: 'hist' }, el('span', { class: 'muted small', text: 'Loading…' }));
    f.appendChild(el('div', { class: 'sec' }, el('div', { class: 'stitle', text: 'Changes made in this editor' }), R.hist));
    loadCardHistory();

    // ---- actions
    R.saveBtn = el('button', { type: 'submit', class: 'btn primary', text: 'Save to workbook' });
    R.revertBtn = el('button', { type: 'button', class: 'btn', text: 'Discard changes', onclick: function () { openCard(S.cur, true); } });
    R.err = el('span', { class: 'errline' });
    R.dirtyInfo = el('span', { class: 'muted small' });
    f.appendChild(el('div', { class: 'actions' }, R.saveBtn, R.revertBtn, R.dirtyInfo, el('span', { class: 'spacer' }), R.err,
      el('button', { type: 'button', class: 'btn', text: '↑', title: 'Previous card (Alt+↑)', onclick: function () { step(-1); } }),
      el('button', { type: 'button', class: 'btn', text: '↓', title: 'Next card (Alt+↓)', onclick: function () { step(1); } })));
    refreshDirty();
  }

  // Enter in a "new ..." box commits that box instead of submitting the whole form
  function onEnter(input, fn) {
    input.addEventListener('keydown', function (e) {
      if (e.key === 'Enter') { e.preventDefault(); fn(); }
      if (e.key === 'Escape') { e.preventDefault(); input.value = ''; fn(); }
    });
    input.addEventListener('blur', fn);
  }
  function addType(v) {
    if (v && S.types.indexOf(v) < 0) { S.types.push(v); buildFilters(); }
  }

  function renderTypeField() {
    var d = S.draft, box = R.typeBox;
    box.innerHTML = '';
    var types = [''].concat(S.types), labels = ['Not set'].concat(S.types);
    if (d.Type && types.indexOf(d.Type) < 0) { types.push(d.Type); labels.push(d.Type); }
    var row = el('div', { class: 'inline wrap' });
    row.appendChild(seg(types, labels, d.Type || '', function (v) { d.Type = v; refreshDirty(); }));
    var add = el('button', { type: 'button', class: 'minibtn', text: '\uff0b New type\u2026', title: 'Create a type of your own' });
    var inp = el('input', { class: 'in', type: 'text', placeholder: 'Name of the new type, then Enter', hidden: true, style: 'max-width:260px' });
    var done = false;
    add.addEventListener('click', function () { add.hidden = true; inp.hidden = false; done = false; inp.focus(); });
    onEnter(inp, function () {
      if (done) return; done = true;
      var v = inp.value.trim().replace(/\s+/g, ' ');
      if (v) {
        var same = S.types.filter(function (t) { return t.toLowerCase() === v.toLowerCase(); })[0];
        v = same || v;                       // "theory" picks the existing "Theory"
        addType(v); d.Type = v; refreshDirty();
      }
      renderTypeField();
    });
    row.appendChild(add); row.appendChild(inp);
    box.appendChild(row);
    if (d.Type && S.types.indexOf(d.Type) >= 0 && !S.cards.some(function (c) { return c.Type === d.Type; }))
      box.appendChild(el('div', { class: 'explain', text: '"' + d.Type + '" is a new type. Save the card and it appears in the type filter and on the phone.' }));
  }

  function renderOptions() {
    var d = S.draft, box = R.opts;
    box.innerHTML = '';
    if (R.ansBtn) R.ansBtn.hidden = d._format !== 'mcq';
    if (d._format !== 'mcq') {
      var had = LETTERS.some(function (L) { return (S.base[L] || '').trim(); });
      if (had) box.appendChild(el('div', { class: 'warnline', text: 'Saving as open-ended removes the four options and the answer letter. They stay in this card\'s history and can be undone.' }));
      return;
    }
    var wrap = el('div', { class: 'field' }, el('label', {}, 'Options', el('span', { class: 'hint', text: 'click a letter to mark it correct; two may be correct' })));
    var list = el('div', { class: 'opts' });
    LETTERS.forEach(function (L) {
      var on = (d.Answer || '').indexOf(L) >= 0;
      var b = el('button', { type: 'button', class: 'letter' + (on ? ' right' : ''), text: L, title: on ? 'Marked correct' : 'Mark as correct' });
      b.addEventListener('click', function () {
        var set = (d.Answer || '').split('').filter(function (x) { return LETTERS.indexOf(x) >= 0; });
        var prevSingle = set.length === 1 ? set[0] : null;
        if (set.indexOf(L) >= 0) set = set.filter(function (x) { return x !== L; }); else set.push(L);
        set.sort();
        d.Answer = set.join('');
        // keep the answer text in step when it simply mirrored the old option
        if (set.length === 1 && (!d['Answer text'] || (prevSingle && d['Answer text'] === d[prevSingle]) || !prevSingle)) {
          if (d[set[0]]) { d['Answer text'] = d[set[0]]; R['Answer text'].value = d['Answer text']; }
        }
        renderOptions(); refreshDirty();
      });
      var inp = el('input', { class: 'in', type: 'text', value: d[L] || '' });
      inp.addEventListener('input', function () {
        var mirrored = (d.Answer === L && d['Answer text'] === d[L]);
        d[L] = inp.value;
        if (mirrored) { d['Answer text'] = inp.value; R['Answer text'].value = inp.value; }
        refreshDirty();
      });
      R['opt_' + L] = inp;
      list.appendChild(el('div', { class: 'opt' }, b, inp));
    });
    wrap.appendChild(list);
    R.ansWarn = el('div', { class: 'warnline' });
    wrap.appendChild(R.ansWarn);
    box.appendChild(wrap);
  }

  function renderTaxonomy() {
    var d = S.draft, box = R.taxBox;
    box.innerHTML = '';
    var areaSel = el('select', { class: 'in' });
    areaSel.appendChild(opt('', '— choose —'));
    S.tax.forEach(function (a) { areaSel.appendChild(opt(a.name, a.name + (a.count ? '  (' + a.count + ')' : ''))); });
    if (d['Subject Area'] && !areaOf(d['Subject Area'])) areaSel.appendChild(opt(d['Subject Area'], d['Subject Area'] + '  (not in the outline)'));
    areaSel.value = d['Subject Area'] || '';
    areaSel.addEventListener('change', function () {
      d['Subject Area'] = areaSel.value;
      var t = topicOf(d['Subject Area'], d.Topic);
      if (!t) { d.Topic = ''; d.Subtopic = ''; }
      renderTaxonomy(); refreshDirty();
    });

    var a = areaOf(d['Subject Area']);
    var topicSel = el('select', { class: 'in' });
    topicSel.appendChild(opt('', a ? '— choose a topic —' : '— pick a subject area first —'));
    (a ? a.topics : []).forEach(function (t) { topicSel.appendChild(opt(t.name, t.name + (t.count ? '  (' + t.count + ')' : ''))); });
    if (d.Topic && !topicOf(d['Subject Area'], d.Topic)) topicSel.appendChild(opt(d.Topic, d.Topic + '  (new)'));
    topicSel.appendChild(opt('__new', '＋ New topic…'));
    topicSel.value = d.Topic || '';
    topicSel.disabled = !d['Subject Area'];
    var topicNew = el('input', { class: 'in', type: 'text', placeholder: 'Name of the new topic', hidden: true });

    var t = topicOf(d['Subject Area'], d.Topic);
    var subSel = el('select', { class: 'in' });
    subSel.appendChild(opt('', d.Topic ? '(none)' : '— pick a topic first —'));
    (t ? t.subs : []).forEach(function (x) { subSel.appendChild(opt(x.name, x.name + (x.count ? '  (' + x.count + ')' : ''))); });
    if (d.Subtopic && !(t && t.subs.some(function (x) { return x.name === d.Subtopic; }))) subSel.appendChild(opt(d.Subtopic, d.Subtopic + '  (new)'));
    subSel.appendChild(opt('__new', '＋ New subtopic…'));
    subSel.value = d.Subtopic || '';
    subSel.disabled = !d.Topic;
    var subNew = el('input', { class: 'in', type: 'text', placeholder: 'Name of the new subtopic', hidden: true });

    topicSel.addEventListener('change', function () {
      if (topicSel.value === '__new') { topicNew.hidden = false; topicNew.focus(); return; }
      d.Topic = topicSel.value;
      var nt = topicOf(d['Subject Area'], d.Topic);
      if (!(nt && nt.subs.some(function (x) { return x.name === d.Subtopic; }))) d.Subtopic = '';
      renderTaxonomy(); refreshDirty();
    });
    onEnter(topicNew, function () {
      var v = topicNew.value.trim();
      if (v) { d.Topic = v; d.Subtopic = ''; refreshDirty(); }
      renderTaxonomy();
    });
    subSel.addEventListener('change', function () {
      if (subSel.value === '__new') { subNew.hidden = false; subNew.focus(); return; }
      d.Subtopic = subSel.value; refreshDirty();
    });
    onEnter(subNew, function () {
      var v = subNew.value.trim();
      if (v) { d.Subtopic = v; refreshDirty(); }
      renderTaxonomy();
    });

    box.appendChild(el('div', { class: 'row3' },
      fieldBox('Subject area', null, areaSel, 'Subject Area'),
      fieldBox('Topic', null, el('div', {}, topicSel, topicNew), 'Topic'),
      fieldBox('Subtopic', null, el('div', {}, subSel, subNew), 'Subtopic')));
    var notes = [];
    if (d.Topic && d['Subject Area'] && !(t && t.inOutline)) notes.push('"' + d.Topic + '" is not yet a topic of ' + d['Subject Area'] + ' in TOPIC OUTLINE.md. It is added there when you update the phone app.');
    else if (d.Subtopic && t && !t.subs.some(function (x) { return x.name === d.Subtopic && x.inOutline; })) notes.push('"' + d.Subtopic + '" is a new subtopic. It is added to TOPIC OUTLINE.md when you update the phone app.');
    if (!d['Subject Area']) notes.push('Every card needs a subject area.');
    else if (!d.Topic) notes.push('Pick a topic so the card shows up under its subject area in the app.');
    notes.forEach(function (n) { box.appendChild(el('div', { class: 'warnline', text: n })); });
    R.areaSel = areaSel;
  }

  function refreshDirty() {
    if (!R.saveBtn) return;
    var d = diff(), keys = Object.keys(d);
    R.saveBtn.disabled = !keys.length;
    R.revertBtn.disabled = !keys.length;
    R.dirtyInfo.textContent = keys.length ? 'Unsaved: ' + keys.join(', ') : 'No unsaved changes';
    Object.keys(R).forEach(function (k) {
      if (k.indexOf('mark_') === 0) R[k].textContent = (k.slice(5) in d) ? '● changed' : '';
    });
    ['Question', 'Answer text', 'Basis', 'Correction', 'MY NOTES', 'Flag', 'Source'].forEach(function (k) {
      if (R[k]) R[k].classList.toggle('dirty', k in d);
    });
    LETTERS.forEach(function (L) { if (R['opt_' + L]) R['opt_' + L].classList.toggle('dirty', L in d); });
    R.trust.classList.toggle('haswarn', !!warningOf(S.draft.Flag));
    var probs = validate();
    R.err.textContent = probs.length ? probs[0] : '';
    if (R.ansWarn) R.ansWarn.textContent = (S.draft._format === 'mcq' && !(S.draft.Answer || '')) ? 'No option is marked correct.' : '';
  }

  function validate() {
    var d = S.draft, p = [];
    if (!(d.Question || '').trim()) p.push('The question is empty.');
    if (d._format === 'mcq') {
      var ans = (d.Answer || '').split('');
      ans.forEach(function (L) { if (!(d[L] || '').trim()) p.push('Option ' + L + ' is marked correct but is empty.'); });
      if (LETTERS.filter(function (L) { return (d[L] || '').trim(); }).length < 2) p.push('A multiple-choice card needs at least two options.');
    } else if (!(d['Answer text'] || '').trim()) p.push('An open-ended card needs an answer text.');
    if (!d['Subject Area']) p.push('Choose a subject area.');
    return p;
  }

  function save() {
    var changes = diff();
    if (!Object.keys(changes).length) return Promise.resolve(true);
    var probs = validate();
    if (probs.length) { toast(probs[0], 3000); return Promise.resolve(false); }
    var expect = {};
    Object.keys(changes).forEach(function (k) { expect[k] = S.base[k] || ''; });
    return sendSave([{ id: S.cur, changes: changes, expect: expect }]).then(function (res) {
      var r = res[0];
      if (r.error) { toast(r.error, 4000); return false; }
      if (r.conflicts && Object.keys(r.conflicts).length) { showConflict(r.conflicts, changes); return false; }
      R.conflict.hidden = true;
      toast('Saved to the workbook');
      openCard(S.cur, true);
      return true;
    });
  }

  function sendSave(items) {
    return api('/api/save', { items: items }).then(function (j) {
      j.results.forEach(function (r) {
        if (!r.entry) return;
        var c = S.byId[r.id];
        Object.keys(r.entry.changes).forEach(function (h) { c[h] = r.entry.changes[h][1]; });
        indexCard(c);
        S.changed.add(r.id);
      });
      paintStatus(j.status);
      applyFilters(true);
      return j.results;
    });
  }

  function showConflict(conf, changes) {
    var box = R.conflict;
    box.innerHTML = '';
    box.appendChild(el('b', { text: 'Not saved: this card changed in the workbook since you opened it.' }));
    Object.keys(conf).forEach(function (h) {
      box.appendChild(el('div', { text: h + ' is now: ' + short(conf[h] || '(empty)', 200) }));
    });
    box.appendChild(el('div', { class: 'inline', style: 'margin-top:8px' },
      el('button', { type: 'button', class: 'btn', text: 'Load the workbook version', onclick: function () { reloadOne(); } }),
      el('button', { type: 'button', class: 'btn danger', text: 'Save mine over it', onclick: function () {
        sendSave([{ id: S.cur, changes: changes }]).then(function () { toast('Saved over the workbook version'); openCard(S.cur, true); });
      } })));
    box.hidden = false;
    box.scrollIntoView({ block: 'nearest' });
  }
  function reloadOne() { return loadCards().then(function () { applyFilters(true); openCard(S.cur, true); }); }

  function loadCardHistory() {
    var id = S.cur;
    api('/api/history?id=' + encodeURIComponent(id)).then(function (h) {
      if (id !== S.cur || !R.hist) return;
      R.hist.innerHTML = '';
      if (!h.length) { R.hist.appendChild(el('span', { class: 'muted small', text: 'None yet.' })); return; }
      h.slice().reverse().forEach(function (e) { R.hist.appendChild(histRow(e, false)); });
    });
  }
  function histRow(e, showId) {
    var chg = el('div', { class: 'chg' });
    if (showId) chg.appendChild(el('div', {}, el('a', { href: '#', text: e.id, onclick: function (ev) { ev.preventDefault(); closeModal(); jumpTo(e.id); } })));
    if (e.why) chg.appendChild(el('div', { class: 'muted', text: e.why }));
    Object.keys(e.changes).forEach(function (h) {
      var o = e.changes[h][0], n = e.changes[h][1];
      chg.appendChild(el('div', {}, el('b', { text: h + ': ' }),
        o ? el('span', { class: 'old', text: short(o, 140) }) : el('span', { class: 'muted', text: '(empty)' }),
        ' → ', n ? el('span', { class: 'new', text: short(n, 140) }) : el('span', { class: 'muted', text: '(empty)' })));
    });
    var undo = el('button', { type: 'button', class: 'minibtn', text: 'Undo', title: 'Put these cells back the way they were' });
    undo.addEventListener('click', function () {
      api('/api/undo', { seq: e.seq }).then(function (j) {
        if (j.conflicts && Object.keys(j.conflicts).length) { toast('Cannot undo: the card has changed since. Edit it by hand.', 4000); return; }
        var c = S.byId[e.id];
        if (j.entry) Object.keys(j.entry.changes).forEach(function (h) { c[h] = j.entry.changes[h][1]; });
        indexCard(c); applyFilters(true);
        toast('Undone');
        if (S.cur === e.id) openCard(e.id, true);
        if (showId) openHistory();
      }).catch(function (er) { toast(er.message, 4000); });
    });
    return el('div', { class: 'h' }, el('div', { class: 'when', text: fmtTime(e.at) + '  #' + e.seq }), chg, undo);
  }

  function step(dir) {
    var i = S.view.findIndex(function (c) { return c.CardID === S.cur; });
    var j = i < 0 ? 0 : i + dir;
    if (j < 0 || j >= S.view.length) return;
    openCard(S.view[j].CardID);
    scrollToCard(S.view[j].CardID);
  }
  function jumpTo(id) {
    if (!S.view.some(function (c) { return c.CardID === id; })) { $('fSearch').value = id; resetFilters(true); }
    openCard(id); scrollToCard(id);
  }

  // ------------------------------------------------------------------ bulk edit
  function renderBulk() {
    var box = $('bulk'), ids = Array.from(S.selected);
    box.innerHTML = '';
    var pick = { area: null, topic: null, sub: null, type: null, status: null };
    box.appendChild(el('div', { class: 'ehead' }, el('h2', { text: ids.length + ' cards selected' }),
      el('span', { class: 'meta', text: 'Change several cards at once. Anything left as "keep" is not touched.' })));
    var sec = el('div', { class: 'sec' }, el('div', { class: 'stitle', text: 'Set on every selected card' }));
    var areaSel = el('select', { class: 'in' }), topicSel = el('select', { class: 'in' }), subSel = el('select', { class: 'in' });
    var topicNew = el('input', { class: 'in', type: 'text', placeholder: 'or type a new topic' });
    var subNew = el('input', { class: 'in', type: 'text', placeholder: 'or type a new subtopic' });
    function fillArea() {
      areaSel.innerHTML = ''; areaSel.appendChild(opt('', '— keep each card\'s own —'));
      S.tax.forEach(function (a) { areaSel.appendChild(opt(a.name, a.name)); });
    }
    function fillTopic() {
      topicSel.innerHTML = ''; var a = areaOf(areaSel.value);
      topicSel.appendChild(opt('', a ? '— choose —' : '— keep —'));
      (a ? a.topics : []).forEach(function (t) { topicSel.appendChild(opt(t.name, t.name)); });
      topicSel.disabled = !a; topicNew.disabled = !a; fillSub();
    }
    function fillSub() {
      subSel.innerHTML = ''; var t = topicOf(areaSel.value, topicSel.value);
      subSel.appendChild(opt('', '(none)'));
      (t ? t.subs : []).forEach(function (x) { subSel.appendChild(opt(x.name, x.name)); });
      subSel.disabled = !(topicSel.value || topicNew.value.trim()); subNew.disabled = subSel.disabled;
    }
    fillArea(); fillTopic();
    areaSel.addEventListener('change', fillTopic);
    topicSel.addEventListener('change', function () { topicNew.value = ''; fillSub(); });
    topicNew.addEventListener('input', function () { if (topicNew.value) topicSel.value = ''; fillSub(); });
    sec.appendChild(el('div', { class: 'row3' },
      fieldBox('Subject area', null, areaSel), fieldBox('Topic', null, el('div', {}, topicSel, topicNew)),
      fieldBox('Subtopic', null, el('div', {}, subSel, subNew))));
    var typeSel = el('select', { class: 'in' }, opt('__keep', '— keep —'), opt('', 'Not set'));
    S.types.forEach(function (t) { typeSel.appendChild(opt(t, t)); });
    typeSel.appendChild(opt('__new', '\uff0b New type\u2026'));
    var typeNew = el('input', { class: 'in', type: 'text', placeholder: 'Name of the new type', hidden: true });
    typeSel.addEventListener('change', function () { typeNew.hidden = typeSel.value !== '__new'; if (!typeNew.hidden) typeNew.focus(); });
    var stSel = el('select', { class: 'in' }, opt('', '— keep —'));
    S.statuses.forEach(function (x) { stSel.appendChild(opt(x, STATUS_LABEL[x] || x)); });
    sec.appendChild(el('div', { class: 'row2' }, fieldBox('Type', null, el('div', {}, typeSel, typeNew)), fieldBox('Status', null, stSel)));
    box.appendChild(sec);

    var listSec = el('div', { class: 'sec' }, el('div', { class: 'stitle', text: 'Selected cards' }));
    ids.slice(0, 200).forEach(function (id) {
      var c = S.byId[id];
      listSec.appendChild(el('div', { class: 'small', style: 'padding:3px 0;border-top:1px solid var(--line)' },
        el('b', { text: '#' + c['No.'] + ' ' + c.Sheet + ': ' }), short(c.Question, 110),
        el('span', { class: 'muted', text: '  — ' + [c['Subject Area'], c.Topic, c.Subtopic].filter(Boolean).join(' › ') })));
    });
    if (ids.length > 200) listSec.appendChild(el('div', { class: 'muted small', text: '… and ' + (ids.length - 200) + ' more' }));
    box.appendChild(listSec);

    var apply = el('button', { type: 'button', class: 'btn primary', text: 'Apply to ' + ids.length + ' cards' });
    apply.addEventListener('click', function () {
      var ch = {};
      if (areaSel.value) {
        var topic = topicNew.value.trim() || topicSel.value;
        if (!topic) { toast('Choose a topic for the new subject area', 3000); return; }
        ch['Subject Area'] = areaSel.value; ch.Topic = topic; ch.Subtopic = subNew.value.trim() || subSel.value;
      }
      if (typeSel.value === '__new') {
        var tv = typeNew.value.trim().replace(/\s+/g, ' ');
        if (!tv) { toast('Type a name for the new type', 3000); return; }
        ch.Type = S.types.filter(function (t) { return t.toLowerCase() === tv.toLowerCase(); })[0] || tv;
        addType(ch.Type);
      } else if (typeSel.value !== '__keep') ch.Type = typeSel.value;
      if (stSel.value) ch.Status = stSel.value;
      if (!Object.keys(ch).length) { toast('Nothing to change'); return; }
      var items = ids.map(function (id) {
        var c = S.byId[id], ex = {};
        Object.keys(ch).forEach(function (k) { ex[k] = c[k] || ''; });
        return { id: id, changes: ch, expect: ex, why: 'changed together with ' + (ids.length - 1) + ' other card(s)' };
      });
      sendSave(items).then(function (res) {
        var ok = res.filter(function (r) { return r.entry; }).length;
        var bad = res.filter(function (r) { return r.error || (r.conflicts && Object.keys(r.conflicts).length); }).length;
        toast(ok + ' card(s) changed' + (bad ? ', ' + bad + ' skipped because they changed meanwhile' : ''), 3500);
        loadTax().then(function () { buildFilters(); renderBulk(); });
      });
    });
    var clear = el('button', { type: 'button', class: 'btn', text: 'Clear selection', onclick: function () { S.selected.clear(); renderRows(true); updateSelInfo(); showPane(); } });
    box.appendChild(el('div', { class: 'actions' }, apply, clear));
  }

  // ------------------------------------------------------------------ modals
  function modal(title, body, foot) {
    var m = $('modal');
    m.querySelector('h3').textContent = title;
    var b = m.querySelector('.mbody'); b.innerHTML = ''; b.appendChild(body);
    var f = m.querySelector('.mfoot'); f.innerHTML = ''; (foot || []).forEach(function (x) { f.appendChild(x); });
    m.hidden = false;
  }
  function closeModal() { $('modal').hidden = true; }
  $('modal').querySelector('.x').addEventListener('click', closeModal);
  $('modal').addEventListener('click', function (e) { if (e.target === $('modal')) closeModal(); });

  function askUnsaved(then) {
    var c = S.byId[S.cur];
    modal('Unsaved changes', el('p', { text: 'Card #' + c['No.'] + ' (' + c.Sheet + ') has unsaved changes: ' + Object.keys(diff()).join(', ') + '.' }), [
      el('button', { class: 'btn', text: 'Stay here', onclick: closeModal }),
      el('button', { class: 'btn danger', text: 'Discard them', onclick: function () { closeModal(); then(); } }),
      el('button', { class: 'btn primary', text: 'Save, then go', onclick: function () { closeModal(); save().then(function (ok) { if (ok) then(); }); } })
    ]);
  }

  function openHistory() {
    api('/api/history?limit=300').then(function (h) {
      var body = el('div', { class: 'hist' });
      if (!h.length) body.appendChild(el('p', { class: 'muted', text: 'No changes have been made in the editor yet.' }));
      h.slice().reverse().forEach(function (e) { body.appendChild(histRow(e, true)); });
      modal('History — the last ' + h.length + ' changes', body);
    });
  }

  function openImport(payload, name) {
    api('/api/import/preview', payload).then(function (j) {
      var rows = j.changes;
      var body = el('div', {});
      if (!rows.length) {
        body.appendChild(el('p', { text: 'Nothing new in ' + name + ': every note and edit in it is already in the workbook.' }));
        return modal('Import from phone', body);
      }
      body.appendChild(el('p', { class: 'muted small', text: 'Notes exported for the spreadsheet are added to the end of the card\'s MY NOTES; nothing already there is removed. Edits made in the phone\'s card editor replace the cell.' }));
      var tbl = el('table', { class: 'imp' }, el('tr', {}, el('th', {}), el('th', { text: 'Card' }), el('th', { text: 'Column' }), el('th', { text: 'Change' })));
      var boxes = [];
      rows.forEach(function (r) {
        var b = el('input', { type: 'checkbox' }); b.checked = !r.problem; boxes.push(b);
        var change = r.mode === 'append'
          ? el('div', {}, el('span', { class: 'muted', text: 'adds: ' }), el('span', { class: 'added', text: r.added }))
          : el('div', {}, r.current ? el('div', { class: 'muted', text: 'was: ' + short(r.current, 160) }) : null, el('div', { class: 'added', text: short(r.new, 400) || '(empty)' }));
        if (r.problem) change.appendChild(el('div', { class: 'prob', text: r.problem }));
        tbl.appendChild(el('tr', {}, el('td', {}, b), el('td', { class: 'cid' }, el('a', { href: '#', text: r.id, onclick: function (e) { e.preventDefault(); closeModal(); jumpTo(r.id); } })), el('td', { text: r.column }), el('td', {}, change)));
      });
      body.appendChild(tbl);
      var go = el('button', { class: 'btn primary', text: 'Write the ticked changes into the workbook' });
      go.addEventListener('click', function () {
        var items = [];
        rows.forEach(function (r, i) {
          if (!boxes[i].checked || r.current === null) return;
          var it = { id: r.id, changes: {}, why: 'imported from ' + name };
          it.changes[r.column] = r.new;
          if (!r.problem) { it.expect = {}; it.expect[r.column] = r.current; }
          items.push(it);
        });
        if (!items.length) { closeModal(); return; }
        sendSave(items).then(function (res) {
          closeModal();
          toast(res.filter(function (x) { return x.entry; }).length + ' change(s) imported', 3000);
          if (S.cur) openCard(S.cur, true);
        });
      });
      modal('Import from phone — ' + name, body, [el('button', { class: 'btn', text: 'Cancel', onclick: closeModal }), go]);
    }).catch(function (e) { toast(e.message, 4000); });
  }

  var rebuildPoll = null;
  function openRebuild() {
    var log = el('pre', { class: 'log', text: 'This writes any waiting edits into the workbook, registers new topics in TOPIC OUTLINE.md, and rebuilds the data the phone app is made from. The phone gets it the next time the APK is built.' });
    var start = el('button', { class: 'btn primary', text: 'Rebuild the app data' });
    var apk = el('button', { class: 'btn', text: 'Build the APK', hidden: true });
    apk.addEventListener('click', function () {
      api('/api/build-apk', {}).then(function () { toast('The APK build opened in its own window', 3500); closeModal(); })
        .catch(function (e) { toast(e.message, 4000); });
    });
    start.addEventListener('click', function () {
      start.disabled = true;
      api('/api/rebuild', {}).then(function () {
        clearInterval(rebuildPoll);
        rebuildPoll = setInterval(function () {
          api('/api/status').then(function (st) {
            log.textContent = st.rebuild.log.join('\n') || 'Starting…';
            if (!st.rebuild.running && st.rebuild.ok !== null) {
              clearInterval(rebuildPoll); start.disabled = false;
              if (st.rebuild.ok) { apk.hidden = false; loadTax().then(buildFilters); }
            }
          });
        }, 1000);
      });
    });
    modal('Update the phone app', log, [el('button', { class: 'btn', text: 'Close', onclick: closeModal }), apk, start]);
  }

  // ------------------------------------------------------------------ save status
  var lastNoticeShown = '';
  function paintStatus(st) {
    if (!st) return;
    var p = $('savePill');
    p.className = 'pill';
    if (st.error) { p.classList.add('err'); p.textContent = st.error; p.title = st.error; }
    else if (st.pending || st.saving) { p.classList.add('busy'); p.textContent = st.saving ? 'Writing to the workbook…' : st.pending + ' change(s) about to be written…'; p.title = ''; }
    else { p.classList.add('ok'); p.textContent = st.lastSaved ? 'All changes are in the workbook · ' + fmtTime(st.lastSaved) : 'Workbook loaded · no changes yet'; p.title = ''; }
    var n = $('notice');
    if (st.notice && st.notice !== lastNoticeShown) { n.querySelector('span').textContent = st.notice; n.hidden = false; lastNoticeShown = st.notice; }
    if (!st.notice) n.hidden = true;
    if (st.version !== S.version && !st.loading) {
      S.version = st.version;
      Promise.all([loadCards(), loadTax()]).then(function () {
        buildFilters(); applyFilters(true);
        if (S.cur && S.byId[S.cur] && !isDirty()) openCard(S.cur, true);
      });
    }
  }
  function poll() {
    api('/api/status').then(paintStatus).catch(function () {
      var p = $('savePill'); p.className = 'pill err'; p.textContent = 'The editor has stopped. Start it again with EDIT-BANK.bat.';
    });
  }
  $('notice').querySelector('.x').addEventListener('click', function () { $('notice').hidden = true; api('/api/dismiss', {}); });

  // ------------------------------------------------------------------ wiring
  function resetFilters(keepSearch) {
    if (!keepSearch) $('fSearch').value = '';
    ['fArea', 'fGroup', 'fWarn', 'fType', 'fFormat'].forEach(function (k) { $(k).value = ''; });
    fillTopicFilter(); fillSheetFilter();
    Array.prototype.forEach.call($('fStatus').children, function (b) { b.classList.add('on'); });
    $('fNotes').checked = false; $('fChanged').checked = false;
    applyFilters();
  }
  var searchT;
  $('fSearch').addEventListener('input', function () { clearTimeout(searchT); searchT = setTimeout(applyFilters, 130); });
  $('fArea').addEventListener('change', function () { $('fTopic').value = ''; $('fSub').value = ''; fillTopicFilter(); applyFilters(); });
  $('fTopic').addEventListener('change', function () { $('fSub').value = ''; fillTopicFilter(); applyFilters(); });
  $('fSub').addEventListener('change', function () { applyFilters(); });
  $('fGroup').addEventListener('change', function () { fillSheetFilter(); applyFilters(); });
  ['fSheet', 'fWarn', 'fType', 'fFormat', 'fNotes', 'fChanged'].forEach(function (k) { $(k).addEventListener('change', function () { applyFilters(); }); });
  Array.prototype.forEach.call($('fStatus').children, function (b) {
    b.addEventListener('click', function () { b.classList.toggle('on'); applyFilters(); });
  });
  $('fReset').addEventListener('click', function () { resetFilters(); });
  $('selAll').addEventListener('change', function () {
    if ($('selAll').checked) S.view.forEach(function (c) { S.selected.add(c.CardID); }); else S.selected.clear();
    renderRows(true); updateSelInfo(); showPane();
  });
  $('vscroll').addEventListener('scroll', function () { renderRows(); });
  window.addEventListener('resize', function () { renderRows(); });
  $('btnHistory').addEventListener('click', openHistory);
  $('btnImport').addEventListener('click', function () { $('fileIn').value = ''; $('fileIn').click(); });
  $('fileIn').addEventListener('change', function () {
    var f = $('fileIn').files[0]; if (!f) return;
    f.text().then(function (t) {
      var j; try { j = JSON.parse(t); } catch (e) { toast('That file is not JSON', 3000); return; }
      openImport(j, f.name);
    });
  });
  $('btnRebuild').addEventListener('click', function () { openRebuild(); });
  function setTheme(t) { document.documentElement.setAttribute('data-theme', t); store('qbe-theme', t); }
  setTheme(store('qbe-theme') || 'dark');
  $('btnTheme').addEventListener('click', function () { setTheme(document.documentElement.getAttribute('data-theme') === 'dark' ? 'light' : 'dark'); });

  document.addEventListener('keydown', function (e) {
    var typing = /INPUT|TEXTAREA|SELECT/.test((document.activeElement || {}).tagName || '');
    if ((e.ctrlKey || e.metaKey) && e.key.toLowerCase() === 's') { e.preventDefault(); if (S.cur && !$('form').hidden) save(); return; }
    if (e.altKey && (e.key === 'ArrowDown' || e.key === 'ArrowUp')) { e.preventDefault(); step(e.key === 'ArrowDown' ? 1 : -1); return; }
    if (e.key === 'Escape' && !$('modal').hidden) { closeModal(); return; }
    if (!typing && e.key === '/') { e.preventDefault(); $('fSearch').focus(); $('fSearch').select(); return; }
    if (!typing && (e.key === 'ArrowDown' || e.key === 'ArrowUp' || e.key === 'j' || e.key === 'k')) {
      e.preventDefault(); step(e.key === 'ArrowDown' || e.key === 'j' ? 1 : -1);
    }
  });
  window.addEventListener('beforeunload', function (e) { if (isDirty()) { e.preventDefault(); e.returnValue = ''; } });

  // ------------------------------------------------------------------ start
  Promise.all([loadCards(), loadTax(), loadChanged()]).then(function () {
    buildFilters(); applyFilters();
    poll(); setInterval(poll, 2000);
    var want = (location.hash || '').replace(/^#card=/, '');
    if (want && S.byId[decodeURIComponent(want)]) jumpTo(decodeURIComponent(want));
  }).catch(function (e) {
    $('savePill').className = 'pill err'; $('savePill').textContent = 'Could not load the workbook: ' + e.message;
  });

  // for the headless test
  window.QBE = { S: S, openCard: openCard, save: save, diff: diff, applyFilters: applyFilters };
})();
