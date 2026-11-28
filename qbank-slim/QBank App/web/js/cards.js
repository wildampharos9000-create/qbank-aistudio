/* Card management in the AnkiDroid manner: the card menu (edit, flag, bury, suspend,
 * reset, set due date, card info), the card editor with proper "Filed under" pickers,
 * and the card browser with search, filters and bulk actions.
 *
 * Scheduling marks live on the spaced-repetition state of the card (RT.srs):
 *   cf   flag colour 1-7      susp  suspended      bury  ms epoch the bury ends
 * Content changes (question, options, subject area, topic ...) are edits (QBStore.saveEdit)
 * laid over the bundled bank and uploaded to GitHub by QBSync.
 */
var QBCards = (function () {
  'use strict';
  var h = QBUI.h, toast = QBUI.toast, RT = QBUI.RT;
  var St = QBStore.state;
  var DAY = 24 * 60 * 60 * 1000;

  var FLAGS = [
    null,
    { name: 'Red', color: '#ff3b30' },
    { name: 'Orange', color: '#ff9500' },
    { name: 'Green', color: '#34c759' },
    { name: 'Blue', color: '#007aff' },
    { name: 'Pink', color: '#ff2d55' },
    { name: 'Turquoise', color: '#30b0c7' },
    { name: 'Purple', color: '#af52de' }
  ];

  // ---------- action sheet ----------
  // A bottom sheet in the iOS manner: a title, a column of actions, Cancel apart.
  var _open = null;
  function closeSheet() { if (_open) _open(); }
  function sheet(opts) {
    closeSheet();
    var scrim = h('div', { class: 'sh-scrim' });
    var box = h('div', { class: 'sh', role: 'dialog' });
    var panel = h('div', { class: 'sh-panel' });
    if (opts.title || opts.message) {
      panel.appendChild(h('div', { class: 'sh-head' },
        opts.title ? h('div', { class: 'sh-title', text: opts.title }) : null,
        opts.message ? h('div', { class: 'sh-msg', text: opts.message }) : null));
    }
    if (opts.content) panel.appendChild(h('div', { class: 'sh-content' }, opts.content));
    (opts.items || []).forEach(function (it) {
      if (!it) return;
      var b = h('button', {
        class: 'sh-item' + (it.danger ? ' danger' : '') + (it.on ? ' on' : ''),
        onclick: function () { if (!it.keepOpen) close(); if (it.onclick) it.onclick(); }
      },
        it.swatch ? h('span', { class: 'sh-swatch', style: 'background:' + it.swatch }) : null,
        h('span', { class: 'sh-label', text: it.label }),
        it.detail ? h('span', { class: 'sh-detail', text: it.detail }) : null,
        it.on ? h('span', { class: 'sh-check', text: '✓' }) : null);
      panel.appendChild(b);
    });
    box.appendChild(panel);
    if (opts.cancel !== false) box.appendChild(h('button', { class: 'sh-cancel', text: opts.cancelText || 'Cancel', onclick: function () { close(); } }));
    document.body.appendChild(scrim);
    document.body.appendChild(box);
    void box.offsetWidth;
    scrim.classList.add('open'); box.classList.add('open');
    scrim.onclick = function () { close(); };
    function onHash() { close(); }
    window.addEventListener('hashchange', onHash);
    var done = false;
    function close() {
      if (done) return; done = true;
      _open = null;
      window.removeEventListener('hashchange', onHash);
      scrim.classList.remove('open'); box.classList.remove('open');
      setTimeout(function () { scrim.remove(); box.remove(); }, 260);
      if (opts.onclose) opts.onclose();
    }
    _open = close;
    return close;
  }

  // ---------- card state ----------
  function stateOf(id) { return RT.srs.get(id) || null; }
  function patch(id, fn) {
    var s = Object.assign({}, RT.srs.get(id) || QBSR.newState());
    fn(s);
    return QBUI.setSrs(id, s);
  }
  function patchMany(ids, fn) { return Promise.all(ids.map(function (id) { return patch(id, fn); })); }

  function isSusp(id) { var s = stateOf(id); return !!(s && s.susp); }
  function isBuried(id, now) { var s = stateOf(id); return !!(s && s.bury && s.bury > (now || Date.now())); }
  function flagOf(id) { var s = stateOf(id); return (s && s.cf) || 0; }

  function setFlag(ids, n) { return patchMany(ids, function (s) { if (n) s.cf = n; else delete s.cf; }); }
  function setSuspended(ids, on) { return patchMany(ids, function (s) { if (on) s.susp = true; else delete s.susp; }); }
  function setBuried(ids, on) { return patchMany(ids, function (s) { if (on) s.bury = QBSR.nextDayStart(); else delete s.bury; }); }
  function forget(ids) {
    return patchMany(ids, function (s) {
      var keep = { cf: s.cf, susp: s.susp };
      Object.keys(s).forEach(function (k) { delete s[k]; });
      Object.assign(s, QBSR.newState());
      if (keep.cf) s.cf = keep.cf;
      if (keep.susp) s.susp = true;
    });
  }
  // "3" = due in 3 days, "0" = today, "1-7" = spread at random over that range
  function parseDays(txt) {
    var m = /^\s*(\d+)\s*(?:-\s*(\d+))?\s*$/.exec(txt || '');
    if (!m) return null;
    var a = +m[1], b = m[2] != null ? +m[2] : a;
    if (b < a) { var t = a; a = b; b = t; }
    return { lo: a, hi: b };
  }
  function setDue(ids, range) {
    var now = Date.now();
    return patchMany(ids, function (s) {
      var d = range.lo + Math.floor(Math.random() * (range.hi - range.lo + 1));
      s.due = d === 0 ? now : now + d * DAY;
      if (!s.reps) { s.reps = 1; s.last = now; }
      s.ivl = Math.max(1, d);
      delete s.bury;
    });
  }

  function dueLabel(id, now) {
    var s = stateOf(id);
    if (s && s.susp) return { text: 'Suspended', cls: 'susp' };
    if (s && s.bury && s.bury > now) return { text: 'Buried', cls: 'susp' };
    if (QBSR.isNew(s)) return { text: 'New', cls: 'new' };
    if (s.due <= now) return { text: 'Due', cls: 'due' };
    return { text: rel(s.due - now), cls: '' };
  }
  function rel(ms) {
    if (ms < 3600000) return Math.max(1, Math.round(ms / 60000)) + 'm';
    if (ms < DAY) return Math.round(ms / 3600000) + 'h';
    var d = Math.round(ms / DAY);
    if (d < 30) return d + 'd';
    if (d < 365) return (d / 30).toFixed(1).replace(/\.0$/, '') + 'mo';
    return (d / 365).toFixed(1).replace(/\.0$/, '') + 'y';
  }
  function fmtDate(ms) {
    return ms ? new Date(ms).toLocaleDateString(undefined, { month: 'short', day: 'numeric', year: 'numeric' }) : 'never';
  }
  function filedPath(q) {
    return [q.subjectArea, q.topic, q.subtopic && q.subtopic !== q.topic ? q.subtopic : null,
      q.subsubtopic || null].filter(Boolean).join(' › ');
  }

  // ---------- flag / due / info sheets ----------
  function flagSheet(ids, done) {
    var cur = ids.length === 1 ? flagOf(ids[0]) : -1;
    var items = FLAGS.slice(1).map(function (f, i) {
      return { label: f.name, swatch: f.color, on: cur === i + 1, onclick: function () { setFlag(ids, i + 1).then(function () { toast(f.name + ' flag'); if (done) done(); }); } };
    });
    items.push({ label: 'No flag', on: cur === 0, onclick: function () { setFlag(ids, 0).then(function () { toast('Flag removed'); if (done) done(); }); } });
    sheet({ title: ids.length > 1 ? 'Flag ' + ids.length + ' cards' : 'Flag card', items: items });
  }

  function dueSheet(ids, done) {
    var inp = h('input', { type: 'text', inputmode: 'numeric', class: 'sh-input', placeholder: 'Days from today, e.g. 3 or 1-7' });
    function apply(txt) {
      var r = parseDays(txt);
      if (!r) { toast('Type a number of days, like 3 or 1-7'); return false; }
      setDue(ids, r).then(function () { toast(r.lo === 0 && r.hi === 0 ? 'Due today' : 'Due date set'); if (done) done(); });
      return true;
    }
    var content = h('div', null, inp,
      h('div', { class: 'sh-quick' },
        [['Today', '0'], ['Tomorrow', '1'], ['3 days', '3'], ['1 week', '7'], ['1 month', '30']].map(function (p) {
          return h('button', { class: 'capsule', text: p[0], onclick: function () { if (apply(p[1])) closeSheet(); } });
        })));
    sheet({
      title: ids.length > 1 ? 'Set due date for ' + ids.length + ' cards' : 'Set due date',
      message: 'A range like 1-7 spreads the cards over those days.',
      content: content,
      items: [{ label: 'Set', keepOpen: true, onclick: function () { if (apply(inp.value)) closeSheet(); } }]
    });
    setTimeout(function () { inp.focus(); }, 300);
  }

  function infoSheet(q) {
    var s = stateOf(q.id), now = Date.now();
    var a = RT.attempts.get(q.id);
    var rec = St.edits.get(q.id);
    var rows = [
      ['Filed under', filedPath(q) || 'not filed'],
      ['Source', [q.group, q.sheet, q.no ? '#' + q.no : ''].filter(Boolean).join(' · ')],
      ['Card type', typeName(q)],
      ['Answer status', q.status || 'unknown'],
      ['Due', s && s.susp ? 'Suspended' : (s && s.bury > now ? 'Buried until ' + fmtDate(s.bury) : (QBSR.isNew(s) ? 'New' : fmtDate(s.due)))],
      ['Interval', s && s.ivl ? s.ivl + ' day' + (s.ivl === 1 ? '' : 's') : '—'],
      ['Ease', s && s.reps ? Math.round(s.ef * 100) + '%' : '—'],
      ['Reviews', s ? String(s.reps || 0) : '0'],
      ['Lapses', s ? String(s.lapses || 0) : '0'],
      ['Last review', s && s.last ? fmtDate(s.last) : 'never'],
      ['Answered right', a ? a.correct + ' of ' + a.n : 'not tried yet'],
      ['Flag', flagOf(q.id) ? FLAGS[flagOf(q.id)].name : 'none'],
      ['Edited', rec ? Object.keys(rec.fields).join(', ') + ' (' + fmtDate(Date.parse(rec.at)) + ')' : 'no'],
      ['Card ID', q.id]
    ];
    var g = h('div', { class: 'sh-info' });
    rows.forEach(function (r) { g.appendChild(h('div', { class: 'sh-info-row' }, h('span', { class: 'k', text: r[0] }), h('span', { class: 'v', text: r[1] }))); });
    sheet({ title: 'Card info', content: g, cancelText: 'Done' });
  }

  // ---------- card type ----------
  // The Type field decides how a card is reviewed: a problem-solving card is worked out and
  // then checked, without its options, whatever the source printed under it.
  // "Theory" is the workbook's name for a multiple-choice card; John calls it MCQ.
  var TYPES = [['Theory', 'MCQ'], ['Problem solving', 'Problem solving'], ['Direct answer', 'Direct answer'], ['', 'Not set']];
  function typeShort(q) {
    var t = q.type || '';
    if (QBStore.isProblemType(t)) return 'Problem solving';
    if (/theory|mcq|multiple/i.test(t)) return 'MCQ';
    return t;
  }
  function typeName(q) {
    var how = q.kind === 'mcq' ? 'multiple choice' : (QBStore.hasChoices(q) ? 'options hidden' : 'open');
    return (typeShort(q) || 'Not set') + ' · ' + how;
  }
  function typeSheet(q, done) {
    sheet({ title: 'Card type', message: 'Problem-solving cards are reviewed without their options. Other cards show options when they have them.',
      items: TYPES.map(function (t) {
        return { label: t[1], on: (q.type || '') === t[0], onclick: function () {
          if ((q.type || '') === t[0]) return;
          QBStore.saveEdit(q.id, { type: t[0] }, originalOf(q)).then(function () {
            if (window.QBSync) QBSync.changed();
            toast('Card type: ' + t[1]);
            if (done) done();
          });
        } };
      }) });
  }

  // ---------- the card menu ----------
  // ctx: { from: 'session'|'browser'|'q', onRemoved(), onChanged() }
  function cardMenu(q, ctx) {
    ctx = ctx || {};
    var id = q.id, susp = isSusp(id), buried = isBuried(id);
    var changed = function () { if (ctx.onChanged) ctx.onChanged(); };
    var removed = function () { if (ctx.onRemoved) ctx.onRemoved(); else changed(); };
    sheet({
      title: (q.q || '').replace(/\s+/g, ' ').slice(0, 90) + ((q.q || '').length > 90 ? '…' : ''),
      message: filedPath(q),
      items: [
        ctx.from === 'browser' ? { label: 'Preview card', onclick: function () { QBUI.go('#/q?id=' + encodeURIComponent(id)); } } : null,
        { label: 'Edit card', onclick: function () { QBUI.go('#/edit?id=' + encodeURIComponent(id) + '&from=' + (ctx.from || 'q')); } },
        { label: 'Card type', detail: typeName(q), onclick: function () { typeSheet(q, changed); } },
        { label: 'Flag card', detail: flagOf(id) ? FLAGS[flagOf(id)].name : '', onclick: function () { flagSheet([id], changed); } },
        { label: buried ? 'Unbury card' : 'Bury card', detail: buried ? '' : 'until tomorrow', onclick: function () {
          setBuried([id], !buried).then(function () { toast(buried ? 'Unburied' : 'Buried until tomorrow'); if (buried) changed(); else removed(); });
        } },
        { label: susp ? 'Unsuspend card' : 'Suspend card', onclick: function () {
          setSuspended([id], !susp).then(function () { toast(susp ? 'Unsuspended' : 'Suspended'); if (susp) changed(); else removed(); });
        } },
        { label: 'Set due date…', onclick: function () { dueSheet([id], removed); } },
        { label: 'Reset card…', danger: true, onclick: function () {
          sheet({ title: 'Reset this card?', message: 'It becomes a new card again. Its review history is forgotten; the flag stays.',
            items: [{ label: 'Reset card', danger: true, onclick: function () { forget([id]).then(function () { toast('Card reset'); changed(); }); } }] });
        } },
        { label: 'Card info', onclick: function () { infoSheet(q); } }
      ]
    });
  }

  // ---------- "Filed under" pickers ----------
  var OTHER = '\u0000other';
  function semesterAreas() {
    var out = [];
    ((St._taxonomy || {}).semesters || []).forEach(function (sem) {
      out.push({ label: sem.name, areas: (sem.courses || []).map(function (c) { return c.name; }) });
    });
    var own = QBStore.extraAreas();
    if (own.length) out.push({ label: 'Not in the outline', areas: own });
    return out;
  }
  function pickerRow(label, onChange) {
    var sel = h('select', { class: 'fu-select' });
    var txt = h('input', { type: 'text', class: 'fu-text', placeholder: 'Type a name', hidden: 'hidden' });
    var row = h('label', { class: 'group-row fu-row' }, h('span', { class: 'fu-label', text: label }), sel, txt);
    var api = {
      row: row, sel: sel,
      value: function () { return sel.value === OTHER ? txt.value.trim() : sel.value; },
      fill: function (groups, current) {
        sel.innerHTML = '';
        var all = [];
        sel.appendChild(h('option', { value: '', text: 'None' }));
        groups.forEach(function (g) {
          var parent = sel;
          if (g.label) { parent = h('optgroup', { label: g.label }); sel.appendChild(parent); }
          g.items.forEach(function (n) { all.push(n); parent.appendChild(h('option', { value: n, text: n })); });
        });
        if (current && all.indexOf(current) < 0) sel.insertBefore(h('option', { value: current, text: current + ' (not in the outline)' }), sel.children[1] || null);
        sel.appendChild(h('option', { value: OTHER, text: 'Other…' }));
        sel.value = current || '';
        txt.hidden = true;
      }
    };
    sel.addEventListener('change', function () {
      txt.hidden = sel.value !== OTHER;
      if (!txt.hidden) setTimeout(function () { txt.focus(); }, 50);
      onChange();
    });
    txt.addEventListener('input', onChange);
    return api;
  }
  // returns { el, value() -> {subjectArea, topic, subtopic, subsubtopic} }
  function filedUnder(init) {
    var g = h('div', { class: 'group fu' });
    var area, topic, sub, subsub;
    function topicsNow() { return QBStore.topicsFor(area.value()); }
    function fillTopics(cur) {
      topic.fill([{ items: topicsNow().map(function (t) { return t.name; }) }], cur);
    }
    function fillSubs(cur) {
      var t = topicsNow().filter(function (x) { return x.name.toLowerCase() === (topic.value() || '').toLowerCase(); })[0];
      sub.fill([{ items: t ? t.subtopics : [] }], cur);
    }
    function fillSubsubs(cur) {
      subsub.fill(cur);
    }
    area = pickerRow('Subject area', function () {
      var keepT = topic.value();
      fillTopics(topicsNow().some(function (t) { return t.name === keepT; }) ? keepT : '');
      fillSubs('');
      fillSubsubs('');
    });
    topic = pickerRow('Topic', function () { fillSubs(''); fillSubsubs(''); });
    sub = pickerRow('Subtopic', function () { fillSubsubs(''); });
    subsub = (function () {
      var cur = [];
      var val = h('span', { class: 'fu-multi-val' });
      var row = h('button', { class: 'group-row fu-row fu-multi', type: 'button', onclick: function () {
        pickSubsubtopics(area.value(), topic.value(), sub.value(), cur, function (list) { cur = list; show(); });
      } }, h('span', { class: 'fu-label', text: 'Sub-subtopics' }), val, h('span', { class: 'tag-caret', text: '\u25BE' }));
      function show() { val.textContent = cur.length ? cur.join('; ') : 'None'; val.classList.toggle('none', !cur.length); }
      return { row: row, value: function () { return cur.join('; '); },
        fill: function (current) { cur = QBStore.subsubtopicsOf({ subsubtopic: current || '' }); show(); } };
    })();
    area.fill(semesterAreas().map(function (s) { return { label: s.label, items: s.areas }; }), init.subjectArea);
    fillTopics(init.topic);
    fillSubs(init.subtopic);
    fillSubsubs(init.subsubtopic);
    g.appendChild(area.row); g.appendChild(topic.row); g.appendChild(sub.row); g.appendChild(subsub.row);
    return {
      el: g,
      value: function () { return { subjectArea: area.value(), topic: topic.value(), subtopic: sub.value(), subsubtopic: subsub.value() }; }
    };
  }

  // ---------- quick tags: subject area, topic, subtopic and sub-subtopics, changed from a list ----------
  var MAX_SUBSUBTOPICS = 5;
  function originalOf(q) {
    var rec = St.edits.get(q.id), o = {};
    QBStore.EDITABLE.forEach(function (f) { o[f] = (rec && rec.original && f in rec.original) ? rec.original[f] : fieldValue(q, f); });
    return o;
  }
  // A list to pick from, in a sheet. opts: { title, groups: [{label, items}], current: [names],
  // multi, max, allowNone, onDone(names) }. A new name can be typed at the bottom.
  function pickSheet(opts) {
    var picked = (opts.current || []).slice();
    var has = function (n) { return picked.some(function (x) { return x.toLowerCase() === n.toLowerCase(); }); };
    var list = h('div', { class: 'pk-list' });
    var count = h('div', { class: 'pk-count' });
    var rows = [];
    function paint() {
      rows.forEach(function (r) { r.el.classList.toggle('on', has(r.name)); });
      if (opts.multi) count.textContent = picked.length ? picked.length + ' chosen' + (opts.max ? ' (up to ' + opts.max + ')' : '') : 'None chosen';
    }
    function choose(name) {
      if (!opts.multi) { closeSheet(); opts.onDone(name ? [name] : []); return; }
      if (has(name)) picked = picked.filter(function (x) { return x.toLowerCase() !== name.toLowerCase(); });
      else if (opts.max && picked.length >= opts.max) { toast('Up to ' + opts.max + ' sub-subtopics on one card'); return; }
      else picked.push(name);
      paint();
    }
    // Edit mode: tapping a name opens a small editor under it to rename it, or delete it
    // from every card that carries it.
    var editing = false, openEd = null;
    function closeEd() { if (openEd) { openEd.remove(); openEd = null; } }
    function openEditor(r) {
      var was = openEd && openEd._row === r;
      closeEd();
      if (was) return;
      var n = QBStore.tagCards(opts.edit.level, opts.edit.area, opts.edit.topic, r.name).length;
      var inp = h('input', { type: 'text', class: 'pk-new', value: r.name });
      var del = h('button', { class: 'pk-del', text: 'Delete' });
      var save = h('button', { class: 'pk-add', text: 'Save' });
      var ed = h('div', { class: 'pk-ed' },
        h('div', { class: 'pk-ed-row' }, inp, save),
        h('div', { class: 'pk-ed-foot' },
          h('span', { class: 'pk-ed-n', text: n === 1 ? 'On 1 card' : 'On ' + n + ' cards' }), del));
      ed._row = r;
      function apply(to) {
        save.disabled = del.disabled = true;
        QBStore.renameTag(opts.edit.level, opts.edit.area, opts.edit.topic, r.name, to, opts.edit.subtopic).then(function (k) {
          var from = r.name;
          picked = picked.map(function (x) { return x.toLowerCase() === from.toLowerCase() ? to : x; }).filter(Boolean);
          var dup = to && rows.some(function (o) { return o !== r && o.name.toLowerCase() === to.toLowerCase(); });
          if (!to || dup) { r.el.remove(); rows = rows.filter(function (o) { return o !== r; }); }
          else { r.name = to; r.el.querySelector('.pk-name').textContent = to; }
          delete known[from.toLowerCase()]; if (to) known[to.toLowerCase()] = 1;
          picked = picked.filter(function (x, i) { return picked.findIndex(function (y) { return y.toLowerCase() === x.toLowerCase(); }) === i; });
          closeEd(); paint();
          if (window.QBSync) QBSync.changed();
          toast((to ? 'Renamed' : 'Deleted') + (k ? ' on ' + k + ' card' + (k === 1 ? '' : 's') : ''));
          if (opts.onEdited) opts.onEdited();
        });
      }
      save.onclick = function (e) {
        e.stopPropagation();
        var to = inp.value.replace(/;/g, ',').trim();
        if (!to) { del.click(); return; }
        if (to === r.name) { closeEd(); return; }
        apply(to);
      };
      inp.addEventListener('keydown', function (e) { if (e.key === 'Enter') { e.preventDefault(); save.click(); } });
      var armed = false;
      del.onclick = function (e) {
        e.stopPropagation();
        if (!armed) { armed = true; del.textContent = n ? 'Remove from ' + n + ' card' + (n === 1 ? '' : 's') + '?' : 'Delete?'; del.classList.add('armed'); return; }
        apply('');
      };
      r.el.parentNode.insertBefore(ed, r.el.nextSibling);
      openEd = ed;
      setTimeout(function () { inp.focus(); if (ed.scrollIntoView) ed.scrollIntoView({ block: 'nearest' }); }, 30);
    }
    function addRow(name, parent) {
      var r = { name: name };
      var el = h('button', { class: 'pk-row', onclick: function (e) { e.stopPropagation(); if (editing) openEditor(r); else choose(r.name); } },
        h('span', { class: 'pk-name', text: name }), h('span', { class: 'pk-check', text: '✓' }), h('span', { class: 'pk-pen', text: 'Edit' }));
      r.el = el;
      rows.push(r);
      parent.appendChild(el);
      if (origOrder) origOrder.push(el);
    }
    var known = {};
    (opts.groups || []).forEach(function (g) {
      if (!g.items.length) return;
      if (g.label) list.appendChild(h('div', { class: 'pk-group', text: g.label }));
      g.items.forEach(function (n) { if (!known[n.toLowerCase()]) { known[n.toLowerCase()] = 1; addRow(n, list); } });
    });
    // values the card already has that the list does not offer stay visible and removable
    picked.forEach(function (n) { if (!known[n.toLowerCase()]) { known[n.toLowerCase()] = 1; addRow(n, list); } });
    if (!rows.length) list.appendChild(h('div', { class: 'pk-empty', text: 'Nothing listed yet. Type a name below.' }));
    var txt = h('input', { type: 'text', class: 'pk-new', placeholder: 'New name' });
    var add = h('button', { class: 'pk-add', text: 'Add', onclick: function (e) {
      e.stopPropagation();
      var n = txt.value.replace(/;/g, ',').trim();
      if (!n) return;
      if (!known[n.toLowerCase()]) { known[n.toLowerCase()] = 1; addRow(n, list); var em = list.querySelector('.pk-empty'); if (em) em.remove(); }
      txt.value = '';
      if (!opts.multi || !has(n)) choose(n);
    } });
    txt.addEventListener('keydown', function (e) { if (e.key === 'Enter') { e.preventDefault(); add.click(); } });
    var editBtn = opts.edit ? h('button', { class: 'pk-editbtn', text: 'Edit names', onclick: function (e) {
      e.stopPropagation();
      editing = !editing; closeEd();
      editBtn.textContent = editing ? 'Finish editing' : 'Edit names';
      content.classList.toggle('editing', editing);
    } }) : null;
    // sort the names: the outline's own order, by name, or by how many cards carry them
    var origOrder = Array.prototype.slice.call(list.childNodes);
    var nCache = {};
    function nCards(name) {
      if (!opts.edit) return 0;
      if (!(name in nCache)) nCache[name] = QBStore.tagCards(opts.edit.level, opts.edit.area, opts.edit.topic, name, opts.edit.subtopic).length;
      return nCache[name];
    }
    function applySort(how) {
      list.innerHTML = '';
      if (how === 'order') { origOrder.forEach(function (el) { list.appendChild(el); }); return; }
      var rs = rows.slice().sort(function (x, y) {
        return how === 'count' ? (nCards(y.name) - nCards(x.name)) || QBUI.cmpText(x.name, y.name) : QBUI.cmpText(x.name, y.name);
      });
      rs.forEach(function (r) { list.appendChild(r.el); });
    }
    var sortOpts = [['order', 'Outline order'], ['az', 'Name A–Z']];
    if (opts.edit) sortOpts.push(['count', 'Most cards']);
    var pkSort = rows.length > 5 ? QBUI.sortControl({ key: 'tagpick', options: sortOpts, onChange: applySort }) : null;
    if (pkSort && pkSort.value() !== 'order') applySort(pkSort.value());
    var content = h('div', { class: 'pk' }, h('div', { class: 'pk-top' }, opts.multi ? count : h('span'), pkSort ? pkSort.el : null, editBtn),
      list, h('div', { class: 'pk-newrow' }, txt, add));
    var items = [];
    if (opts.multi) items.push({ label: 'Done', onclick: function () { opts.onDone(picked); } });
    else if (opts.allowNone !== false && picked.length) items.push({ label: 'Remove', danger: true, onclick: function () { opts.onDone([]); } });
    sheet({ title: opts.title, content: content, items: items });
    paint();
    var cur = list.querySelector('.pk-row.on');
    if (cur && cur.scrollIntoView) setTimeout(function () { cur.scrollIntoView({ block: 'center' }); }, 60);
  }
  function pickArea(current, onDone, onEdited) {
    pickSheet({ title: 'Subject area', current: current ? [current] : [], edit: { level: 'area' }, onEdited: onEdited,
      groups: semesterAreas().map(function (s) { return { label: s.label, items: s.areas }; }), onDone: function (v) { onDone(v[0] || ''); } });
  }
  function pickTopic(area, current, onDone, onEdited) {
    pickSheet({ title: 'Topic' + (area ? ' in ' + area : ''), current: current ? [current] : [], onEdited: onEdited,
      edit: area ? { level: 'topic', area: area } : null,
      groups: [{ items: QBStore.topicsFor(area).map(function (t) { return t.name; }) }], onDone: function (v) { onDone(v[0] || ''); } });
  }
  function pickSubtopic(area, topic, current, onDone, onEdited) {
    var t = QBStore.topicsFor(area).filter(function (x) { return x.name.toLowerCase() === (topic || '').toLowerCase(); })[0];
    pickSheet({ title: 'Subtopic' + (topic ? ' of ' + topic : ''), current: current ? [current] : [], onEdited: onEdited,
      edit: area && topic ? { level: 'subtopic', area: area, topic: topic } : null,
      groups: [{ items: t ? t.subtopics : [] }], onDone: function (v) { onDone(v[0] || ''); } });
  }
  function pickSubsubtopics(area, topic, subtopic, current, onDone, onEdited) {
    var items = QBStore.subsubtopicsFor(area, topic, subtopic);
    pickSheet({ title: 'Sub-subtopics' + (subtopic ? ' of ' + subtopic : ''), current: current, multi: true, max: MAX_SUBSUBTOPICS,
      edit: area && topic && subtopic ? { level: 'subsubtopic', area: area, topic: topic, subtopic: subtopic } : null, onEdited: onEdited,
      groups: [{ items: items }], onDone: onDone });
  }
  // The row of tags on a card. Each tag opens a list; a choice is saved at once.
  // opts: { onChange() } called after a save.
  function tagRow(q, opts) {
    opts = opts || {};
    var row = h('div', { class: 'side-label tagrow' });
    function save(fields) {
      var changed = {};
      Object.keys(fields).forEach(function (f) { if (String(fields[f]) !== fieldValue(q, f)) changed[f] = fields[f]; });
      if (!Object.keys(changed).length) return;
      QBStore.saveEdit(q.id, changed, originalOf(q)).then(function () {
        if (window.QBSync) QBSync.changed();
        paint();
        if (opts.onChange) opts.onChange();
      });
    }
    function tag(text, placeholder, onclick) {
      return h('button', { class: 'tag' + (text ? '' : ' empty'), onclick: function (e) { e.stopPropagation(); onclick(); } },
        h('span', { class: 'tag-text', text: text || placeholder }), h('span', { class: 'tag-caret', text: '▾' }));
    }
    function edited() { paint(); if (opts.onChange) opts.onChange(); }
    function paint() {
      row.innerHTML = '';
      var sss = QBStore.subsubtopicsOf(q);
      // the card type, first: MCQ or problem solving decides how the card is reviewed
      var tt = tag(typeShort(q), 'Card type', function () { typeSheet(q, edited); });
      tt.classList.add('tag-type');
      row.appendChild(tt);
      row.appendChild(tag(q.subjectArea, 'Subject area', function () {
        pickArea(q.subjectArea, function (a) {
          // a topic that the new area does not own would file the card nowhere useful
          var keep = !a || QBStore.topicsFor(a).some(function (t) { return t.name.toLowerCase() === (q.topic || '').toLowerCase(); });
          save(keep ? { subjectArea: a } : { subjectArea: a, topic: '', subtopic: '', subsubtopic: '' });
          if (!keep && q.topic) toast('Topic cleared: it belongs to another subject area');
        }, edited);
      }));
      row.appendChild(tag(q.topic, 'Topic', function () {
        pickTopic(q.subjectArea, q.topic, function (t) {
          save(t.toLowerCase() === (q.topic || '').toLowerCase() ? { topic: t } : { topic: t, subtopic: '', subsubtopic: '' });
        }, edited);
      }));
      row.appendChild(tag(q.subtopic, 'Subtopic', function () {
        pickSubtopic(q.subjectArea, q.topic, q.subtopic, function (st) {
          save(st.toLowerCase() === (q.subtopic || '').toLowerCase() ? { subtopic: st } : { subtopic: st, subsubtopic: '' });
        }, edited);
      }));
      row.appendChild(tag(sss.length > 1 ? sss[0] + ' +' + (sss.length - 1) : sss[0], 'Sub-subtopic', function () {
        pickSubsubtopics(q.subjectArea, q.topic, q.subtopic, sss, function (list) { save({ subsubtopic: list.join('; ') }); }, edited);
      }));
    }
    paint();
    return row;
  }

  // ---------- the editor ----------
  function fieldValue(q, f) {
    if (/^[A-D]$/.test(f)) return (q.choices && q.choices[f]) || '';
    return q[f] == null ? '' : String(q[f]);
  }
  function label(text) { return h('div', { class: 'section-label', text: text }); }
  function autosize(t) {
    var fit = function () { t.style.height = 'auto'; t.style.height = Math.max(22, t.scrollHeight) + 'px'; };
    t.addEventListener('input', fit);
    setTimeout(fit, 0);
    return t;
  }
  function textRow(name, value, multi, placeholder) {
    var el = multi ? autosize(h('textarea', { class: 'ed-area', rows: '1', placeholder: placeholder || '' }))
                   : h('input', { type: 'text', class: 'ed-line', placeholder: placeholder || '' });
    el.value = value;
    return { row: h('label', { class: 'group-row ed-row' }, h('span', { class: 'ed-label', text: name }), el), el: el };
  }
  function segmented(options, value) {
    var wrap = h('div', { class: 'segmented ed-seg' }), cur = value;
    var btns = options.map(function (o) {
      var b = h('button', { type: 'button', class: o[0] === value ? 'on' : '', text: o[1], onclick: function () {
        cur = o[0]; btns.forEach(function (x) { x.classList.toggle('on', x === b); });
      } });
      wrap.appendChild(b);
      return b;
    });
    return { el: wrap, value: function () { return cur; } };
  }

  // Leave the editor by stepping back, so the editor does not stay behind in the history and
  // Back from the card returns to where you were before, not into the editor again.
  function backTo(params, id) {
    var from = params.get('from');
    var fall = from === 'session' ? '#/cards/session' : from === 'practice' ? '#/practice' : from === 'browser' ? '#/cardbrowser' : '#/q?id=' + encodeURIComponent(id);
    QBUI.leave(fall);
  }

  QBUI.route('edit', function (params, main) {
    var id = params.get('id');
    var q = St.byId[id];
    if (!q) { main.appendChild(h('p', { class: 'muted', text: 'That card is not in the bank.' })); return; }
    QBUI.setTitle('Edit card');
    var rec = St.edits.get(id);
    var original = {};
    QBStore.EDITABLE.forEach(function (f) { original[f] = (rec && f in rec.original) ? rec.original[f] : fieldValue(q, f); });

    // ---- filed under (what this request is about: moving a card) ----
    main.appendChild(label('Filed under'));
    var fu = filedUnder({ subjectArea: q.subjectArea, topic: q.topic, subtopic: q.subtopic, subsubtopic: q.subsubtopic });
    main.appendChild(fu.el);
    if (rec && ('subjectArea' in rec.fields || 'topic' in rec.fields || 'subtopic' in rec.fields || 'subsubtopic' in rec.fields)) {
      main.appendChild(h('p', { class: 'footnote', text: 'Was: ' + [original.subjectArea, original.topic, original.subtopic, original.subsubtopic].filter(Boolean).join(' › ') }));
    }

    // ---- front ----
    main.appendChild(label('Front'));
    var fg = h('div', { class: 'group' });
    var fq = textRow('Question', fieldValue(q, 'q'), true);
    fg.appendChild(fq.row);
    var opts = {};
    ['A', 'B', 'C', 'D'].forEach(function (L) { opts[L] = textRow(L, fieldValue(q, L), true, 'Option ' + L); fg.appendChild(opts[L].row); });
    main.appendChild(fg);

    // ---- back ----
    main.appendChild(label('Back'));
    var bg = h('div', { class: 'group' });
    var ans = segmented([['A', 'A'], ['B', 'B'], ['C', 'C'], ['D', 'D'], ['', 'None']], (fieldValue(q, 'answer') || '').toUpperCase());
    bg.appendChild(h('div', { class: 'group-row ed-row' }, h('span', { class: 'ed-label', text: 'Answer' }), ans.el));
    var fat = textRow('Answer text', fieldValue(q, 'answerText'), true);
    var fcor = textRow('Correction', fieldValue(q, 'correction'), true, 'Shown as a warning under the answer');
    var fmy = textRow('My notes', fieldValue(q, 'myNotes'), true);
    [fat, fcor, fmy].forEach(function (x) { bg.appendChild(x.row); });
    main.appendChild(bg);

    // ---- details ----
    main.appendChild(label('Details'));
    var dg = h('div', { class: 'group' });
    var types = ['', 'Theory', 'Problem solving', 'Direct answer'];
    (St.questions || []).forEach(function (x) { if (x.type && types.indexOf(x.type) < 0) types.push(x.type); });
    if (types.indexOf(fieldValue(q, 'type')) < 0) types.push(fieldValue(q, 'type'));
    var ftype = h('select', { class: 'fu-select' });
    types.forEach(function (t) { ftype.appendChild(h('option', { value: t, text: t === 'Theory' ? 'MCQ (Theory)' : (t || 'Not set') })); });
    ftype.value = fieldValue(q, 'type');
    dg.appendChild(h('label', { class: 'group-row fu-row' }, h('span', { class: 'fu-label', text: 'Type' }), ftype));
    dg.appendChild(h('div', { class: 'group-row ed-hint', text: 'Problem solving: reviewed without the options, as a problem to work out.' }));
    var stat = segmented([['confirmed', 'Confirmed'], ['unchecked', 'Unchecked'], ['unknown', 'Unknown']], (fieldValue(q, 'status') || 'unknown').toLowerCase());
    dg.appendChild(h('div', { class: 'group-row ed-row' }, h('span', { class: 'ed-label', text: 'Status' }), stat.el));
    var fbasis = textRow('Basis', fieldValue(q, 'basis'), true);
    var fflag = textRow('Problem note', fieldValue(q, 'flag'), true, 'What is wrong with the source, if anything');
    var fsrc = textRow('Source', fieldValue(q, 'source'), false);
    [fbasis, fflag, fsrc].forEach(function (x) { dg.appendChild(x.row); });
    main.appendChild(dg);

    function collect() {
      var v = fu.value();
      var out = {
        subjectArea: v.subjectArea, topic: v.topic, subtopic: v.subtopic, subsubtopic: v.subsubtopic,
        q: fq.el.value, A: opts.A.el.value, B: opts.B.el.value, C: opts.C.el.value, D: opts.D.el.value,
        answer: ans.value(), answerText: fat.el.value, correction: fcor.el.value, myNotes: fmy.el.value,
        type: ftype.value, status: stat.value(), basis: fbasis.el.value, flag: fflag.el.value, source: fsrc.el.value
      };
      var fields = {};
      Object.keys(out).forEach(function (f) { if (String(out[f]) !== fieldValue(q, f)) fields[f] = out[f]; });
      return fields;
    }
    function save() {
      var fields = collect();
      if (!Object.keys(fields).length) { toast('Nothing changed'); backTo(params, id); return; }
      if (!fq.el.value.trim()) { toast('The question cannot be empty'); return; }
      QBStore.saveEdit(id, fields, original).then(function () {
        toast('Saved');
        if (window.QBSync) QBSync.changed();
        backTo(params, id);
      });
    }
    QBUI.setAction('check', save);
    main.appendChild(h('button', { class: 'btn block', text: 'Save', onclick: save }));
    if (rec) {
      main.appendChild(h('button', {
        class: 'link-btn danger', text: 'Undo all my edits to this card',
        onclick: function () {
          sheet({ title: 'Undo all edits?', message: 'The card goes back to what the question bank says.',
            items: [{ label: 'Undo edits', danger: true, onclick: function () {
              QBStore.revertEdit(id).then(function () { toast('Edits undone'); if (window.QBSync) QBSync.changed(); backTo(params, id); });
            } }] });
        }
      }));
    }
    main.appendChild(h('button', { class: 'link-btn', text: 'Cancel', onclick: function () { backTo(params, id); } }));
  });

  // ---------- the card browser ----------
  // Modelled on Anki's browser: a search line that understands field terms (area:, topic:,
  // is:due, flag:2, prop:ivl>10, -word, "a phrase"), narrowing filters kept behind one
  // Options button beside the search box, a chosen column on each row, sort in either
  // direction, saved searches, duplicate finding, and bulk actions on a selection.
  var B = { query: '', filter: 'all', area: '', topic: '', type: '', status: '', flag: '', source: '', dupes: false, shown: 60, selected: null };
  var CHIPS = [
    ['all', 'All'], ['rotation', 'In rotation'], ['due', 'Due'], ['new', 'New'], ['flagged', 'Flagged'], ['suspended', 'Suspended'],
    ['buried', 'Buried'], ['edited', 'Edited'], ['starred', 'Starred'], ['missed', 'Missed last time'],
    ['problem', 'Problem solving']
  ];
  var CB_SORTS = [['auto', 'Default'], ['bank', 'Bank order'], ['due', 'Due date'], ['az', 'Question A–Z'], ['area', 'Subject area'],
                  ['source', 'Source'], ['type', 'Card type'], ['ivl', 'Interval'], ['ease', 'Ease'], ['reps', 'Reviews'],
                  ['lapses', 'Lapses'], ['edited', 'Recently edited']];
  // what the right end of each row shows (Anki's columns, one at a time on a phone)
  var CB_COLS = [['due', 'Due'], ['ivl', 'Interval'], ['ease', 'Ease'], ['reps', 'Reviews'], ['lapses', 'Lapses'],
                 ['right', 'Answered right'], ['type', 'Card type'], ['status', 'Answer status']];
  var CB_TYPES = [['', 'Any type'], ['mcq', 'MCQ'], ['problem', 'Problem solving'], ['direct', 'Direct answer'], ['none', 'Not set']];
  var CB_STATUS = [['', 'Any status'], ['confirmed', 'Confirmed'], ['unchecked', 'Unchecked'], ['unknown', 'Unknown']];
  function lc(s) { return (s || '').toLowerCase(); }
  var _cbPrefs = { col: 'due', desc: false };
  var _saved = null;
  function loadCbPrefs() {
    return Promise.all([
      QBDB.get('kv', 'cbPrefs').then(function (v) { if (v) _cbPrefs = Object.assign(_cbPrefs, v); }, function () {}),
      loadSaved()
    ]);
  }
  function saveCbPrefs() { return QBDB.set('kv', 'cbPrefs', _cbPrefs); }
  function loadSaved() {
    if (_saved) return Promise.resolve(_saved);
    return QBDB.get('kv', 'cbSaved').then(function (v) { _saved = Array.isArray(v) ? v : []; return _saved; },
      function () { _saved = []; return _saved; });
  }
  function storeSaved() { return QBDB.set('kv', 'cbSaved', _saved || []); }

  // ---- search terms ----
  function typeKey(q) {
    if (QBStore.isProblemType(q.type)) return 'problem';
    if (/direct/i.test(q.type || '')) return 'direct';
    if (/theory|mcq|multiple/i.test(q.type || '')) return 'mcq';
    return 'none';
  }
  var FLAG_NAMES = { red: 1, orange: 2, green: 3, blue: 4, pink: 5, turquoise: 6, purple: 7, none: 0 };
  function isState(word, q, s, now) {
    switch (word) {
      case 'due': return !!s && !QBSR.isNew(s) && !QBSR.isHidden(s, now) && s.due <= now;
      case 'review': case 'rotation': return !!s && !QBSR.isNew(s);
      case 'new': return QBSR.isNew(s) && !QBSR.isHidden(s, now);
      case 'flagged': return !!(s && s.cf);
      case 'suspended': return !!(s && s.susp);
      case 'buried': return !!(s && s.bury > now);
      case 'edited': return St.edits.has(q.id);
      case 'starred': case 'marked': return RT.bookmarks.has(q.id);
      case 'missed': var a = RT.attempts.get(q.id); return !!(a && a.lastCorrect === false);
      case 'problem': return QBStore.isProblemType(q.type);
      case 'mcq': return q.kind === 'mcq';
      default: return false;
    }
  }
  function propOf(name, s, now) {
    var fresh = QBSR.isNew(s);
    switch (name) {
      case 'ivl': return fresh ? 0 : (s.ivl || 0);
      case 'reps': return (s && s.reps) || 0;
      case 'lapses': return (s && s.lapses) || 0;
      case 'ease': return fresh ? 0 : (s.ef || 2.5);
      case 'due': return fresh ? Infinity : (s.due - now) / DAY;
      default: return NaN;
    }
  }
  function cmpNum(a, op, b) {
    return op === '>' ? a > b : op === '<' ? a < b : op === '>=' ? a >= b : op === '<=' ? a <= b : op === '!=' ? a !== b : a === b;
  }
  function hayOf(q) {
    return lc(q.q + ' ' + Object.keys(q.choices || {}).map(function (k) { return q.choices[k]; }).join(' ') + ' ' +
      q.answerText + ' ' + q.subjectArea + ' ' + q.topic + ' ' + q.subtopic + ' ' + (q.subsubtopic || '') + ' ' + q.id);
  }
  /** Read a search line into a test. Returns { test(q, now), words, errors }. */
  function parseQuery(str) {
    var re = /(-)?(?:([a-z]+):)?(?:"([^"]*)"?|([^\s"]+))/gi, m, terms = [], errors = [];
    str = str || '';
    while ((m = re.exec(str))) {
      if (!m[0]) { re.lastIndex++; continue; }
      var neg = !!m[1], key = lc(m[2]), val = m[3] != null ? m[3] : (m[4] || ''), lv = lc(val).trim();
      var t = null;
      if (key === 'area' || key === 'subject') t = function (q) { return lv === 'none' ? !q.subjectArea : lc(q.subjectArea).indexOf(lv) >= 0; };
      else if (key === 'topic') t = function (q) { return lv === 'none' ? !q.topic : lc(q.topic).indexOf(lv) >= 0; };
      else if (key === 'sub' || key === 'subtopic') t = function (q) { return lv === 'none' ? !q.subtopic : lc(q.subtopic).indexOf(lv) >= 0; };
      else if (key === 'ss' || key === 'subsub' || key === 'subsubtopic') t = function (q) { return lv === 'none' ? !q.subsubtopic : lc(q.subsubtopic).indexOf(lv) >= 0; };
      else if (key === 'source' || key === 'sheet' || key === 'deck') t = function (q) { return lc((q.group || '') + ' ' + (q.sheet || '') + ' ' + (q.source || '')).indexOf(lv) >= 0; };
      else if (key === 'id') t = function (q) { return lc(q.id).indexOf(lv) >= 0; };
      else if (key === 'type') {
        var tk = /^(mcq|theory|multiple)/.test(lv) ? 'mcq' : /^(problem|solv|ps)/.test(lv) ? 'problem' : /^direct/.test(lv) ? 'direct' : /^(none|blank|notset)/.test(lv) ? 'none' : null;
        if (!tk) errors.push(val);
        else t = function (q) { return typeKey(q) === tk; };
      } else if (key === 'status') t = function (q) { return lc(q.status || 'unknown').indexOf(lv) === 0; };
      else if (key === 'is') {
        if (['due', 'review', 'rotation', 'new', 'flagged', 'suspended', 'buried', 'edited', 'starred', 'marked', 'missed', 'problem', 'mcq'].indexOf(lv) < 0) errors.push(val);
        else t = function (q, s, now) { return isState(lv, q, s, now); };
      } else if (key === 'flag') {
        var fn = /^\d$/.test(lv) ? +lv : FLAG_NAMES[lv];
        if (fn == null || fn > 7) errors.push(val);
        else t = function (q, s) { return ((s && s.cf) || 0) === fn; };
      } else if (key === 'has') {
        var hf = { notes: 'myNotes', note: 'myNotes', correction: 'correction', basis: 'basis', problem: 'flag', answer: 'answerText', source: 'source' }[lv];
        if (!hf) errors.push(val);
        else t = function (q) { return !!String(q[hf] || '').trim(); };
      } else if (key === 'prop') {
        var pm = /^(ivl|reps|lapses|ease|due)(>=|<=|!=|>|<|=)(-?\d+(?:\.\d+)?)$/.exec(lv);
        if (!pm) errors.push(val);
        else t = function (q, s, now) { return cmpNum(propOf(pm[1], s, now), pm[2], +pm[3]); };
      } else {
        var word = key ? key + ':' + lv : lv;
        if (!word) continue;
        t = function (q) { return hayOf(q).indexOf(word) >= 0; };
        t.text = true;
      }
      if (!t) continue;
      terms.push(neg ? (function (f) { return function (q, s, now) { return !f(q, s, now); }; })(t) : t);
    }
    return {
      words: terms.length, errors: errors,
      test: function (q, now) {
        var s = RT.srs.get(q.id);
        for (var i = 0; i < terms.length; i++) if (!terms[i](q, s, now)) return false;
        return true;
      }
    };
  }
  // question text reduced to letters and digits, for finding the same card twice
  function dupKey(q) { return lc(q.q).replace(/<[^>]+>/g, ' ').replace(/[^a-z0-9]+/g, ' ').trim(); }

  function activeFilters() {
    var out = [];
    if (B.area) out.push({ k: 'area', label: B.area });
    if (B.topic) out.push({ k: 'topic', label: B.topic });
    if (B.type) out.push({ k: 'type', label: optLabel(CB_TYPES, B.type) });
    if (B.status) out.push({ k: 'status', label: optLabel(CB_STATUS, B.status) });
    if (B.flag !== '') out.push({ k: 'flag', label: B.flag === 0 ? 'No flag' : FLAGS[B.flag].name + ' flag' });
    if (B.source) out.push({ k: 'source', label: B.source });
    if (B.dupes) out.push({ k: 'dupes', label: 'Duplicates' });
    return out;
  }
  function clearFilter(k) {
    if (k === 'area') { B.area = ''; B.topic = ''; }
    else if (k === 'flag') B.flag = '';
    else if (k === 'dupes') B.dupes = false;
    else B[k] = '';
  }
  function describeSaved(sv) {
    var f = sv.f || {}, bits = [];
    if (sv.query) bits.push('"' + sv.query + '"');
    if (f.filter && f.filter !== 'all') bits.push(optLabel(CHIPS, f.filter));
    ['area', 'topic', 'source'].forEach(function (k) { if (f[k]) bits.push(f[k]); });
    if (f.type) bits.push(optLabel(CB_TYPES, f.type));
    if (f.status) bits.push(optLabel(CB_STATUS, f.status));
    if (f.flag === 0 || f.flag) bits.push(f.flag ? FLAGS[f.flag].name + ' flag' : 'No flag');
    if (f.dupes) bits.push('Duplicates');
    return bits.join(' · ');
  }
  function optLabel(list, v) { var o = list.filter(function (x) { return x[0] === v; })[0]; return o ? o[1] : v; }

  function results() {
    var now = Date.now();
    var pq = parseQuery(B.query);
    var out = [];
    var qs = St.questions || [];
    var dupCount = null;
    if (B.dupes) {
      dupCount = {};
      qs.forEach(function (q) { var k = dupKey(q); if (k) dupCount[k] = (dupCount[k] || 0) + 1; });
    }
    for (var i = 0; i < qs.length; i++) {
      var q = qs[i];
      if (B.area && q.subjectArea !== B.area) continue;
      if (B.topic && q.topic !== B.topic) continue;
      if (B.type && typeKey(q) !== B.type) continue;
      if (B.status && lc(q.status || 'unknown') !== B.status) continue;
      if (B.source && q.group + ' · ' + q.sheet !== B.source) continue;
      var s = RT.srs.get(q.id);
      if (B.flag !== '' && ((s && s.cf) || 0) !== B.flag) continue;
      if (B.filter !== 'all' && !isState(B.filter, q, s, now)) continue;
      if (dupCount && !(dupCount[dupKey(q)] > 1)) continue;
      if (pq.words && !pq.test(q, now)) continue;
      out.push(q);
    }
    var how = QBUI.sortValue('cardbrowser', 'auto');
    if (how === 'auto') how = B.dupes ? 'dup' : (B.filter === 'due' || B.filter === 'rotation') ? 'due' : 'bank';
    function st(q) { return RT.srs.get(q.id); }
    function editedAt(q) { var r = St.edits.get(q.id); return r && r.at ? Date.parse(r.at) : 0; }
    var key = {
      due: function (q) { return propOf('due', st(q), now); },
      ivl: function (q) { return propOf('ivl', st(q), now); },
      ease: function (q) { return propOf('ease', st(q), now); },
      reps: function (q) { return propOf('reps', st(q), now); },
      lapses: function (q) { return propOf('lapses', st(q), now); },
      edited: function (q) { return -editedAt(q); }
    }[how];
    var cmp = key ? function (a, b) { var x = key(a), y = key(b); return x < y ? -1 : x > y ? 1 : 0; } : {
      az: function (a, b) { return QBUI.cmpText(a.q, b.q); },
      area: function (a, b) { return QBUI.cmpText(a.subjectArea, b.subjectArea) || QBUI.cmpText(a.topic, b.topic); },
      source: function (a, b) { return QBUI.cmpText(a.group, b.group) || QBUI.cmpText(a.sheet, b.sheet) || ((+a.no || 0) - (+b.no || 0)); },
      type: function (a, b) { return QBUI.cmpText(typeKey(a), typeKey(b)); },
      dup: function (a, b) { var x = dupKey(a), y = dupKey(b); return x < y ? -1 : x > y ? 1 : 0; }
    }[how];
    if (cmp) out = out.map(function (q, i) { return [q, i]; }).sort(function (x, y) { return cmp(x[0], y[0]) || x[1] - y[1]; }).map(function (x) { return x[0]; });
    if (_cbPrefs.desc) out.reverse();
    return out;
  }

  function colText(q, now) {
    var s = stateOf(q.id), fresh = QBSR.isNew(s);
    switch (_cbPrefs.col) {
      case 'ivl': return { text: fresh ? '—' : rel((s.ivl || 0) * DAY || 60000), cls: '' };
      case 'ease': return { text: fresh ? '—' : Math.round((s.ef || 2.5) * 100) + '%', cls: '' };
      case 'reps': return { text: String((s && s.reps) || 0), cls: '' };
      case 'lapses': return { text: String((s && s.lapses) || 0), cls: s && s.lapses ? 'due' : '' };
      case 'right': var a = RT.attempts.get(q.id); return { text: a ? a.correct + '/' + a.n : '—', cls: '' };
      case 'type': return { text: { mcq: 'MCQ', problem: 'Problem', direct: 'Direct', none: '—' }[typeKey(q)], cls: '' };
      case 'status': return { text: q.status ? q.status.charAt(0).toUpperCase() + q.status.slice(1) : '—', cls: q.status === 'unchecked' ? 'susp' : '' };
      default: return dueLabel(q.id, now);
    }
  }

  // A list to choose one value from, with Find and Sort when it is long.
  // opts: { title, items: [{ value, label, count, order }], current, onPick(value), sortKey }
  function chooseSheet(opts) {
    var list = h('div', { class: 'pk-list cb-pick' });
    var rows = opts.items.map(function (it, i) {
      var el = h('button', { class: 'pk-row' + (it.value === opts.current ? ' on' : ''), onclick: function () { closeSheet(); opts.onPick(it.value); } },
        h('span', { class: 'pk-name', text: it.label }),
        it.count != null ? h('span', { class: 'cb-pick-n', text: it.count.toLocaleString() }) : null,
        h('span', { class: 'pk-check', text: '✓' }));
      return { it: it, el: el, i: i };
    });
    var find = rows.length > 12 ? h('input', { type: 'search', class: 'pk-new cb-find', placeholder: 'Find' }) : null;
    var sorter = rows.length > 6 && opts.sortKey ? QBUI.sortControl({ key: opts.sortKey, options: [['order', 'List order'], ['az', 'Name A–Z'], ['count', 'Most cards']], onChange: paint }) : null;
    function paint() {
      var how = sorter ? sorter.value() : 'order', f = find ? lc(find.value) : '';
      list.innerHTML = '';
      rows.slice().sort(function (x, y) {
        if (x.it.fixed || y.it.fixed) return (y.it.fixed ? 1 : 0) - (x.it.fixed ? 1 : 0) || x.i - y.i;
        if (how === 'az') return QBUI.cmpText(x.it.label, y.it.label);
        if (how === 'count') return (y.it.count || 0) - (x.it.count || 0) || x.i - y.i;
        return x.i - y.i;
      }).forEach(function (r) { if (!f || r.it.fixed || lc(r.it.label).indexOf(f) >= 0) list.appendChild(r.el); });
    }
    if (find) find.addEventListener('input', paint);
    paint();
    var top = find || sorter ? h('div', { class: 'pk-top' }, find, sorter ? sorter.el : null) : null;
    sheet({ title: opts.title, content: h('div', { class: 'pk' }, top, list) });
    var cur = list.querySelector('.pk-row.on');
    if (cur && cur.scrollIntoView) setTimeout(function () { cur.scrollIntoView({ block: 'center' }); }, 60);
  }
  function countBy(fn) {
    var c = {};
    (St.questions || []).forEach(function (q) { var k = fn(q); if (k) c[k] = (c[k] || 0) + 1; });
    return c;
  }

  QBUI.route('cardbrowser', function (params, main) {
    QBUI.setTitle('Card browser');
    var startFilter = params.get('filter'), startSaved = params.get('saved');
    loadCbPrefs().then(function () {
      if (startFilter) { B.filter = startFilter; B.selected = null; }
      if (startSaved != null && _saved[+startSaved]) applySaved(_saved[+startSaved]);
      if (!CHIPS.some(function (c) { return c[0] === B.filter; })) B.filter = 'all';
      browserScreen(main);
    });
  });
  function applySaved(sv) {
    B.query = sv.query || '';
    var f = sv.f || {};
    B.filter = f.filter || 'all'; B.area = f.area || ''; B.topic = f.topic || ''; B.type = f.type || ''; B.status = f.status || '';
    B.flag = f.flag === 0 || f.flag ? f.flag : ''; B.source = f.source || ''; B.dupes = !!f.dupes;
    B.shown = 60; B.selected = null;
  }

  function browserScreen(main) {
    var list = h('div', { class: 'group cb-list' });
    var countEl = h('span', { class: 'cb-count' });
    var selBtn = h('button', { class: 'link-btn cb-selbtn' });
    var bar = h('div', { class: 'cb-bar', hidden: 'hidden' });
    var current = [];

    // search line with the Options button beside it
    var search = h('input', { type: 'search', placeholder: 'Search cards', value: B.query, autocapitalize: 'off', class: 'cb-search' });
    var timer = null;
    search.addEventListener('input', function () {
      clearTimeout(timer);
      timer = setTimeout(function () { B.query = search.value; B.shown = 60; paint(); }, 180);
    });
    var badge = h('span', { class: 'cb-optn' });
    var optBtn = h('button', { class: 'iconbtn cb-optbtn', 'aria-label': 'Browse options', html: QBUI.icon('sliders'), onclick: function () { optionsSheet(); } }, badge);
    main.appendChild(h('div', { class: 'cb-searchrow' }, search, optBtn));
    var hint = h('div', { class: 'cb-hint', hidden: 'hidden' });
    main.appendChild(hint);

    var chips = h('div', { class: 'cb-chips' });
    CHIPS.forEach(function (c) {
      chips.appendChild(h('button', { class: 'cb-chip' + (B.filter === c[0] ? ' on' : ''), 'data-f': c[0], text: c[1], onclick: function () {
        B.filter = c[0]; B.shown = 60; paint();
      } }));
    });
    main.appendChild(chips);
    var pills = h('div', { class: 'cb-pills' });
    main.appendChild(pills);

    var overview = h('div', { class: 'cb-overview' });
    main.appendChild(overview);
    var cbSort = QBUI.sortControl({ key: 'cardbrowser', options: CB_SORTS, onChange: function () { B.shown = 60; paint(); } });
    var dirBtn = h('button', { class: 'cb-dir', 'aria-label': 'Sort direction', onclick: function () {
      _cbPrefs.desc = !_cbPrefs.desc; saveCbPrefs(); B.shown = 60; paint();
    } });
    main.appendChild(h('div', { class: 'cb-tools' }, countEl, cbSort.el, dirBtn, selBtn));
    main.appendChild(list);
    var more = h('button', { class: 'link-btn', text: 'Show more', onclick: function () { B.shown += 120; paint(true); } });
    main.appendChild(more);
    document.body.appendChild(bar);
    // the bar lives outside the screen; take it away when the screen goes
    var watch = function () { if (!document.body.contains(list)) { bar.remove(); document.body.classList.remove('cb-selecting'); window.removeEventListener('hashchange', watch); } };
    window.addEventListener('hashchange', watch);

    function selecting() { return !!B.selected; }
    function setSelecting(on, firstId) {
      B.selected = on ? new Set(firstId ? [firstId] : []) : null;
      paint(true);
    }
    selBtn.onclick = function () { setSelecting(!selecting()); };

    function row(q, now) {
      var f = flagOf(q.id);
      var d = colText(q, now);
      var on = selecting() && B.selected.has(q.id);
      var r = h('div', { class: 'cb-row' + (on ? ' sel' : '') + (isSusp(q.id) ? ' susp' : ''), 'data-id': q.id },
        selecting() ? h('span', { class: 'cb-tick' + (on ? ' on' : '') }) : null,
        h('span', { class: 'cb-flag', style: f ? 'background:' + FLAGS[f].color : '' }),
        h('div', { class: 'grow' },
          h('div', { class: 'cb-q', text: (q.q || '').replace(/\s+/g, ' ') }),
          h('div', { class: 'cb-sub', text: [q.subjectArea, q.topic].filter(Boolean).join(' · ') + (St.edits.has(q.id) ? '  · edited' : '') })),
        h('span', { class: 'cb-due ' + d.cls, text: d.text }));
      var pressTimer = null, longPressed = false;
      r.addEventListener('touchstart', function () {
        longPressed = false;
        pressTimer = setTimeout(function () {
          longPressed = true;
          if (navigator.vibrate) try { navigator.vibrate(12); } catch (e) { /* ignore */ }
          if (!selecting()) setSelecting(true, q.id);
          else { toggle(q.id); }
        }, 450);
      }, { passive: true });
      ['touchend', 'touchmove', 'touchcancel'].forEach(function (ev) { r.addEventListener(ev, function () { clearTimeout(pressTimer); }, { passive: true }); });
      r.addEventListener('contextmenu', function (e) { e.preventDefault(); if (!selecting()) setSelecting(true, q.id); });
      r.addEventListener('click', function () {
        if (longPressed) { longPressed = false; return; }
        if (selecting()) toggle(q.id);
        else cardMenu(q, { from: 'browser', onChanged: function () { paint(true); }, onRemoved: function () { paint(true); } });
      });
      return r;
    }
    function toggle(id) {
      if (B.selected.has(id)) B.selected.delete(id); else B.selected.add(id);
      paint(true);
    }

    function paint(keepScroll) {
      var y = window.scrollY;
      current = results();
      var now = Date.now();
      list.innerHTML = '';
      var n = Math.min(B.shown, current.length);
      for (var i = 0; i < n; i++) list.appendChild(row(current[i], now));
      if (!current.length) list.appendChild(h('div', { class: 'group-row' }, h('span', { class: 'sub', text: 'No cards match.' })));
      more.hidden = current.length <= n;
      var total = current.length.toLocaleString();
      countEl.textContent = selecting() ? B.selected.size + ' selected of ' + total : total + ' card' + (current.length === 1 ? '' : 's');
      selBtn.textContent = selecting() ? 'Done' : 'Select';
      dirBtn.textContent = _cbPrefs.desc ? '↓' : '↑';
      dirBtn.title = _cbPrefs.desc ? 'Descending' : 'Ascending';
      chips.querySelectorAll('.cb-chip').forEach(function (x) { x.classList.toggle('on', x.getAttribute('data-f') === B.filter); });
      var pq = parseQuery(B.query);
      hint.hidden = !pq.errors.length;
      hint.textContent = pq.errors.length ? 'Not understood: ' + pq.errors.join(', ') + '. Options › Search tips lists the terms.' : '';
      paintPills();
      document.body.classList.toggle('cb-selecting', selecting());
      paintOverview(now);
      paintBar();
      if (keepScroll) window.scrollTo(0, y);
    }
    function paintPills() {
      var act = activeFilters();
      pills.innerHTML = '';
      pills.hidden = !act.length;
      badge.textContent = act.length ? String(act.length) : '';
      badge.hidden = !act.length;
      act.forEach(function (a) {
        pills.appendChild(h('button', { class: 'cb-pill', 'data-k': a.k, 'aria-label': 'Remove ' + a.label, onclick: function () { clearFilter(a.k); B.shown = 60; paint(); } },
          h('span', { class: 'cb-pill-t', text: a.label }), h('span', { class: 'cb-pill-x', text: '×' })));
      });
      if (act.length > 1) pills.appendChild(h('button', { class: 'link-btn cb-clear', text: 'Clear all', onclick: function () { act.forEach(function (a) { clearFilter(a.k); }); B.shown = 60; paint(); } }));
    }

    // ---- the Options menu ----
    function optionsSheet() {
      var nAct = activeFilters().length;
      sheet({ title: 'Browse options', items: [
        { label: 'Saved searches', detail: _saved.length ? String(_saved.length) : '', onclick: savedSheet },
        { label: 'Subject area', detail: B.area || 'Any', onclick: function () {
          var c = countBy(function (q) { return q.subjectArea; });
          var order = QBStore.subjectAreas().filter(function (a) { return c[a]; });
          Object.keys(c).sort().forEach(function (a) { if (order.indexOf(a) < 0) order.push(a); });
          chooseSheet({ title: 'Subject area', current: B.area, sortKey: 'cbpick',
            items: [{ value: '', label: 'Any subject area', fixed: true }].concat(order.map(function (a) { return { value: a, label: a, count: c[a] }; })),
            onPick: function (v) { if (v !== B.area) { B.area = v; B.topic = ''; } B.shown = 60; paint(); } });
        } },
        B.area ? { label: 'Topic', detail: B.topic || 'Any', onclick: function () {
          var c = {};
          (St.questions || []).forEach(function (q) { if (q.subjectArea === B.area && q.topic) c[q.topic] = (c[q.topic] || 0) + 1; });
          var order = QBStore.topicsFor(B.area).map(function (t) { return t.name; }).filter(function (t) { return c[t]; });
          Object.keys(c).sort().forEach(function (t) { if (order.indexOf(t) < 0) order.push(t); });
          chooseSheet({ title: 'Topic in ' + B.area, current: B.topic, sortKey: 'cbpick',
            items: [{ value: '', label: 'Any topic', fixed: true }].concat(order.map(function (t) { return { value: t, label: t, count: c[t] }; })),
            onPick: function (v) { B.topic = v; B.shown = 60; paint(); } });
        } } : null,
        { label: 'Card type', detail: optLabel(CB_TYPES, B.type), onclick: function () {
          var c = countBy(typeKey);
          chooseSheet({ title: 'Card type', current: B.type,
            items: CB_TYPES.map(function (t) { return { value: t[0], label: t[1], count: t[0] ? c[t[0]] || 0 : null }; }),
            onPick: function (v) { B.type = v; B.shown = 60; paint(); } });
        } },
        { label: 'Answer status', detail: optLabel(CB_STATUS, B.status), onclick: function () {
          var c = countBy(function (q) { return lc(q.status || 'unknown'); });
          chooseSheet({ title: 'Answer status', current: B.status,
            items: CB_STATUS.map(function (t) { return { value: t[0], label: t[1], count: t[0] ? c[t[0]] || 0 : null }; }),
            onPick: function (v) { B.status = v; B.shown = 60; paint(); } });
        } },
        { label: 'Flag colour', detail: B.flag === '' ? 'Any' : B.flag === 0 ? 'No flag' : FLAGS[B.flag].name, onclick: function () {
          var its = [{ label: 'Any', on: B.flag === '', onclick: function () { B.flag = ''; paint(); } }];
          FLAGS.forEach(function (f, i) { if (f) its.push({ label: f.name, swatch: f.color, on: B.flag === i, onclick: function () { B.flag = i; B.shown = 60; paint(); } }); });
          its.push({ label: 'No flag', on: B.flag === 0, onclick: function () { B.flag = 0; B.shown = 60; paint(); } });
          sheet({ title: 'Flag colour', items: its });
        } },
        { label: 'Source file', detail: B.source || 'Any', onclick: function () {
          var c = countBy(function (q) { return q.group || q.sheet ? q.group + ' · ' + q.sheet : ''; });
          var order = Object.keys(c).sort(QBUI.cmpText);
          chooseSheet({ title: 'Source file', current: B.source, sortKey: 'cbpick',
            items: [{ value: '', label: 'Any source', fixed: true }].concat(order.map(function (a) { return { value: a, label: a, count: c[a] }; })),
            onPick: function (v) { B.source = v; B.shown = 60; paint(); } });
        } },
        { label: B.dupes ? 'Show all cards, not only duplicates' : 'Find duplicates', detail: B.dupes ? '' : 'same question text', onclick: function () {
          B.dupes = !B.dupes; B.shown = 60; paint();
        } },
        { label: 'Row shows', detail: optLabel(CB_COLS, _cbPrefs.col), onclick: function () {
          sheet({ title: 'Each row shows', items: CB_COLS.map(function (c) {
            return { label: c[1], on: _cbPrefs.col === c[0], onclick: function () { _cbPrefs.col = c[0]; saveCbPrefs(); paint(true); } };
          }) });
        } },
        { label: 'Search tips', onclick: tipsSheet },
        nAct ? { label: 'Clear all filters', danger: true, onclick: function () { activeFilters().forEach(function (a) { clearFilter(a.k); }); B.shown = 60; paint(); } } : null
      ] });
    }
    function tipsSheet() {
      var rows = [
        ['flywheel rim', 'both words, anywhere on the card'],
        ['"belt drive"', 'the exact phrase'],
        ['-spring', 'cards without the word'],
        ['area:machine', 'subject area contains "machine"'],
        ['topic:"gear trains"', 'topic (sub: subtopic, ss: sub-subtopic)'],
        ['source:refresher', 'source file or sheet'],
        ['type:mcq  type:problem', 'card type (direct, none)'],
        ['status:unchecked', 'answer status'],
        ['is:due  is:new  is:suspended', 'also buried, flagged, edited, starred, missed'],
        ['flag:1  flag:red', 'flag colour; flag:0 has none'],
        ['prop:ivl>10', 'interval in days; also reps, lapses, ease, due'],
        ['has:notes', 'also correction, basis, problem'],
        ['area:none', 'not filed under a subject area']
      ];
      var g = h('div', { class: 'sh-info cb-tips' });
      rows.forEach(function (r) {
        g.appendChild(h('button', { class: 'sh-info-row cb-tip', onclick: function () {
          closeSheet();
          var add = r[0].split('  ')[0];
          search.value = (search.value ? search.value.trim() + ' ' : '') + add;
          B.query = search.value; B.shown = 60; paint();
        } }, h('span', { class: 'k', text: r[0] }), h('span', { class: 'v', text: r[1] })));
      });
      sheet({ title: 'Search tips', message: 'Terms can be combined. Tap one to add it to the search.', content: g, cancelText: 'Done' });
    }
    function savedSheet() {
      var g = h('div', { class: 'pk-list' });
      var sorter = _saved.length > 3 ? QBUI.sortControl({ key: 'cbsaved', options: [['new', 'Newest'], ['az', 'Name A–Z']], onChange: function () { fill(); } }) : null;
      function fill() {
        g.innerHTML = '';
        var how = sorter ? sorter.value() : 'new';
        var idx = _saved.map(function (_, i) { return i; }).sort(function (a, b) {
          return how === 'az' ? QBUI.cmpText(_saved[a].name, _saved[b].name) : (_saved[b].at || 0) - (_saved[a].at || 0);
        });
        if (!idx.length) g.appendChild(h('div', { class: 'pk-empty', text: 'Nothing saved yet. A saved search keeps the search line and every filter.' }));
        idx.forEach(function (i) {
          var sv = _saved[i];
          g.appendChild(h('div', { class: 'pk-row cb-saved' },
            h('button', { class: 'grow cb-saved-open', onclick: function () { closeSheet(); applySaved(sv); search.value = B.query; paint(); } },
              h('span', { class: 'pk-name', text: sv.name }), h('span', { class: 'cb-saved-q', text: describeSaved(sv) })),
            h('button', { class: 'cb-saved-x', 'aria-label': 'Delete ' + sv.name, text: '×', onclick: function (e) {
              e.stopPropagation(); _saved.splice(_saved.indexOf(sv), 1); storeSaved(); fill(); toast('Deleted');
            } })));
        });
      }
      fill();
      var name = h('input', { type: 'text', class: 'pk-new', placeholder: 'Name this search' });
      var add = h('button', { class: 'pk-add', text: 'Save', onclick: function () {
        var n = name.value.trim();
        if (!n) { toast('Type a name first'); return; }
        if (!B.query.trim() && !activeFilters().length && B.filter === 'all') { toast('Search or filter first, then save it'); return; }
        _saved = _saved.filter(function (x) { return lc(x.name) !== lc(n); });
        _saved.push({ name: n, at: Date.now(), query: B.query, f: { filter: B.filter, area: B.area, topic: B.topic, type: B.type, status: B.status, flag: B.flag, source: B.source, dupes: B.dupes } });
        storeSaved(); name.value = ''; fill(); toast('Saved: ' + n);
      } });
      name.addEventListener('keydown', function (e) { if (e.key === 'Enter') { e.preventDefault(); add.click(); } });
      sheet({ title: 'Saved searches', content: h('div', { class: 'pk' }, sorter ? h('div', { class: 'pk-top' }, h('span'), sorter.el) : null, g,
        h('div', { class: 'pk-newrow' }, name, add)), cancelText: 'Done' });
    }

    // the cards being studied, by when they come back
    function paintOverview(now) {
      overview.innerHTML = '';
      if (B.filter !== 'rotation' && B.filter !== 'due') { overview.hidden = true; return; }
      overview.hidden = false;
      var end = QBSR.nextDayStart(now), buckets = [0, 0, 0, 0], held = 0;
      current.forEach(function (q) {
        var st = RT.srs.get(q.id);
        if (!st) return;
        if (QBSR.isHidden(st, now)) { held++; return; }
        if (st.due < end) buckets[0]++;
        else if (st.due < end + DAY) buckets[1]++;
        else if (st.due < end + 7 * DAY) buckets[2]++;
        else buckets[3]++;
      });
      [['Due today', buckets[0]], ['Tomorrow', buckets[1]], ['This week', buckets[2]], ['Later', buckets[3]]].forEach(function (b) {
        overview.appendChild(h('div', { class: 'cb-ov' }, h('div', { class: 'n', text: String(b[1]) }), h('div', { class: 'l', text: b[0] })));
      });
      if (held) overview.appendChild(h('div', { class: 'cb-ov-note', text: held + ' suspended or buried' }));
    }
    function ids() { return Array.from(B.selected || []); }
    function afterBulk(msg) { toast(msg); paint(true); }
    function plural(n) { return n + ' card' + (n === 1 ? '' : 's'); }
    function paintBar() {
      bar.hidden = !selecting();
      if (!selecting()) return;
      bar.innerHTML = '';
      var none = !B.selected.size;
      var allSusp = !none && ids().every(isSusp);
      [
        ['Move', function () { moveSheet(ids(), function (n) { afterBulk('Moved ' + plural(n)); }); }],
        ['Flag', function () { flagSheet(ids(), function () { paint(true); }); }],
        [allSusp ? 'Unsuspend' : 'Suspend', function () {
          var list2 = ids();
          setSuspended(list2, !allSusp).then(function () { afterBulk((allSusp ? 'Unsuspended ' : 'Suspended ') + list2.length); });
        }],
        ['More', function () {
          var list3 = ids();
          sheet({ title: plural(list3.length) + ' selected', items: [
            { label: 'Select all ' + current.length.toLocaleString(), onclick: function () { B.selected = new Set(current.map(function (q) { return q.id; })); paint(true); } },
            { label: 'Clear selection', onclick: function () { B.selected = new Set(); paint(true); } },
            list3.length ? { label: 'Card type…', onclick: function () { bulkTypeSheet(list3, function (n) { afterBulk(n ? 'Card type changed on ' + plural(n) : 'Nothing to change'); }); } } : null,
            list3.length ? { label: 'Find and replace…', onclick: function () { replaceSheet(list3, function (n) { afterBulk(n ? 'Changed ' + plural(n) : 'Nothing matched'); }); } } : null,
            list3.length ? { label: 'Bury until tomorrow', onclick: function () { setBuried(list3, true).then(function () { afterBulk('Buried ' + list3.length); }); } } : null,
            list3.length ? { label: 'Unbury', onclick: function () { setBuried(list3, false).then(function () { afterBulk('Unburied ' + list3.length); }); } } : null,
            list3.length ? { label: 'Set due date…', onclick: function () { dueSheet(list3, function () { paint(true); }); } } : null,
            list3.length ? { label: 'Star', onclick: function () {
              Promise.all(list3.filter(function (id) { return !RT.bookmarks.has(id); }).map(QBUI.toggleBookmark)).then(function () { afterBulk('Starred ' + list3.length); });
            } } : null,
            list3.length ? { label: 'Remove star', onclick: function () {
              Promise.all(list3.filter(function (id) { return RT.bookmarks.has(id); }).map(QBUI.toggleBookmark)).then(function () { afterBulk('Star removed from ' + list3.length); });
            } } : null,
            list3.length ? { label: 'Reset cards…', danger: true, onclick: function () {
              sheet({ title: 'Reset ' + plural(list3.length) + '?', message: 'They become new cards again and their review history is forgotten.',
                items: [{ label: 'Reset', danger: true, onclick: function () { forget(list3).then(function () { afterBulk('Reset ' + list3.length); }); } }] });
            } } : null
          ] });
        }]
      ].forEach(function (b) {
        var btn = h('button', { class: 'cb-bar-btn', text: b[0], onclick: b[1] });
        if (none && b[0] !== 'More') btn.disabled = true;
        bar.appendChild(btn);
      });
    }

    paint();
  }

  // Set the card type on several cards; done(number changed).
  function bulkTypeSheet(idList, done) {
    sheet({ title: 'Card type for ' + idList.length + ' card' + (idList.length === 1 ? '' : 's'),
      message: 'Problem-solving cards are reviewed without their options.',
      items: TYPES.map(function (t) {
        return { label: t[1], onclick: function () {
          var edits = idList.map(function (id) { return St.byId[id]; }).filter(function (q) { return q && (q.type || '') !== t[0]; })
            .map(function (q) { return { id: q.id, fields: { type: t[0] }, original: originalOf(q) }; });
          if (!edits.length) { done(0); return; }
          QBStore.saveEdits(edits).then(function (n) { if (window.QBSync) QBSync.changed(); done(n); });
        } };
      }) });
  }

  // Find and replace text on the selected cards, in the manner of Anki's.
  var FR_FIELDS = [['all', 'All text'], ['q', 'Question'], ['opts', 'Options'], ['answerText', 'Answer text'], ['myNotes', 'My notes']];
  function replacePlan(idList, find, repl, where, matchCase) {
    if (!find) return [];
    var rx = new RegExp(find.replace(/[.*+?^${}()|[\]\\]/g, '\\$&'), matchCase ? 'g' : 'gi');
    var fields = where === 'all' ? ['q', 'A', 'B', 'C', 'D', 'answerText', 'myNotes'] : where === 'opts' ? ['A', 'B', 'C', 'D'] : [where];
    var out = [];
    idList.forEach(function (id) {
      var q = St.byId[id];
      if (!q) return;
      var ch = {};
      fields.forEach(function (f) {
        var v = fieldValue(q, f);
        if (!v) return;
        var nv = v.replace(rx, repl);
        if (nv !== v) ch[f] = nv;
      });
      if (Object.keys(ch).length) out.push({ id: id, fields: ch, original: originalOf(q) });
    });
    return out;
  }
  function replaceSheet(idList, done) {
    var fIn = h('input', { type: 'text', class: 'pk-new', placeholder: 'Find', autocapitalize: 'off' });
    var rIn = h('input', { type: 'text', class: 'pk-new', placeholder: 'Replace with (empty removes it)', autocapitalize: 'off' });
    var where = segmented(FR_FIELDS, 'all');
    var mc = h('input', { type: 'checkbox' });
    var note = h('div', { class: 'pk-count cb-fr-n' });
    function count() {
      var n = replacePlan(idList, fIn.value, rIn.value, where.value(), mc.checked).length;
      note.textContent = fIn.value ? 'Changes ' + n + ' of ' + idList.length + ' selected card' + (idList.length === 1 ? '' : 's') : idList.length + ' card' + (idList.length === 1 ? '' : 's') + ' selected';
    }
    [fIn, rIn].forEach(function (x) { x.addEventListener('input', count); });
    mc.addEventListener('change', count);
    where.el.addEventListener('click', function () { setTimeout(count, 0); });
    var content = h('div', { class: 'cb-fr' }, fIn, rIn, where.el,
      h('label', { class: 'cb-fr-case' }, mc, h('span', { text: 'Match capitals' })), note);
    sheet({ title: 'Find and replace', content: content, items: [{ label: 'Replace', keepOpen: true, onclick: function () {
      if (!fIn.value) { toast('Type what to find'); return; }
      var plan = replacePlan(idList, fIn.value, rIn.value, where.value(), mc.checked);
      closeSheet();
      if (!plan.length) { done(0); return; }
      QBStore.saveEdits(plan).then(function (n) { if (window.QBSync) QBSync.changed(); done(n); });
    } }] });
    count();
    setTimeout(function () { fIn.focus(); }, 300);
  }

  // Move several cards to one place in the outline.
  function moveSheet(idList, done) {
    var first = St.byId[idList[0]] || {};
    var fu = filedUnder({ subjectArea: first.subjectArea, topic: first.topic, subtopic: first.subtopic, subsubtopic: first.subsubtopic });
    sheet({
      title: 'Move ' + idList.length + ' card' + (idList.length === 1 ? '' : 's'),
      message: 'Choose where they belong.',
      content: fu.el,
      items: [{ label: 'Move', keepOpen: true, onclick: function () {
        var v = fu.value();
        if (!v.subjectArea) { toast('Choose a subject area'); return; }
        var edits = idList.map(function (id) { return { id: id, fields: v }; });
        QBStore.saveEdits(edits).then(function () {
          if (window.QBSync) QBSync.changed();
          closeSheet();
          done(idList.length);
        });
      } }]
    });
  }

  return {
    sheet: sheet, closeSheet: closeSheet, cardMenu: cardMenu, flagOf: flagOf, FLAGS: FLAGS,
    isSusp: isSusp, isBuried: isBuried, parseDays: parseDays, filedUnder: filedUnder,
    tagRow: tagRow, pickSheet: pickSheet, parseQuery: parseQuery, replacePlan: replacePlan,
    loadSaved: loadSaved, typeShort: typeShort
  };
})();
