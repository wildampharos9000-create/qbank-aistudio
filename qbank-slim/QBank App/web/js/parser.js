/* QBank shared workbook parser.
 * Runs in Node (build pipeline) and in the WebView (in-app xlsx import).
 * Depends on SheetJS (global XLSX in browser, require('xlsx') in Node).
 * Per-workbook layout:
 *   No. | Question | A | B | C | D | Answer | Answer text | Type | Flag | MY NOTES | Source | Orig Q# | Topic | Subtopic
 * Master layout (Phase 2) adds: CardID | Group | Sheet | Subject Area  (id/group/sheet
 * are then taken from those columns instead of the file name + worksheet name).
 */
(function (root, factory) {
  if (typeof module === 'object' && module.exports) {
    module.exports = factory(require('xlsx'));
  } else {
    root.QBParser = factory(root.XLSX);
  }
}(typeof self !== 'undefined' ? self : this, function (XLSX) {
  'use strict';

  var HEADER_ALIASES = {
    'no.': 'no', 'no': 'no', '#': 'no',
    'question': 'q',
    'a': 'A', 'b': 'B', 'c': 'C', 'd': 'D',
    'answer': 'answer',
    'answer text': 'answerText',
    'type': 'type',
    'flag': 'flag',
    'my notes': 'myNotes',
    'source': 'source',
    'orig q#': 'origQ',
    'topic': 'topic',
    'subtopic': 'subtopic',
    'sub-subtopic': 'subsubtopic', 'subsubtopic': 'subsubtopic',
    // master-workbook columns (Phase 2): stable id + explicit taxonomy/source
    'cardid': 'cardId', 'card id': 'cardId',
    'group': 'grp', 'sheet': 'sht',
    'subject area': 'subjectArea', 'area': 'subjectArea',
    // trust state (2026-07-28): an explicit field, no longer inferred from Flag prose
    'status': 'status', 'basis': 'basis',
    // the corrected answer on a card whose printed key is wrong (2026-08-09). The card keeps
    // the source's key; this is what the reader is shown alongside the warning.
    'correction': 'correction'
  };

  function clean(v) {
    if (v === null || v === undefined) return '';
    var s = String(v).trim();
    return s === 'None' ? '' : s;
  }

  // Detect group label (MATH / MD / PIPE) from a workbook file name.
  function groupFromFilename(name) {
    var n = (name || '').toUpperCase();
    if (n.indexOf('MATH') !== -1) return 'MATH';
    if (n.indexOf('PIPE') !== -1) return 'PIPE';
    if (n.indexOf('MD') !== -1) return 'MD';
    return 'OTHER';
  }

  /* Trust state.
   *
   * The Status column is authoritative and holds exactly one of:
   *   CONFIRMED  - a receipt is on file (page cite, URL, or a recomputation)
   *   UNCHECKED  - the answer is as extracted from the source; nobody has checked it
   *   UNKNOWN    - no answer recorded, or the item is openly contested
   *
   * Before 2026-07-28 this was guessed by substring-matching English prose in the
   * Flag column, which silently misfiled rows: a flag reading
   * "dupe conflict RESOLVED - verified" contains "dupe", so the card was classed a
   * duplicate and dropped from the default deck. Prose is an audit trail, not a field.
   */
  var STATUSES = { CONFIRMED: 'confirmed', UNCHECKED: 'unchecked', UNKNOWN: 'unknown' };

  function readStatus(obj) {
    var s = (obj.status || '').trim().toUpperCase();
    if (STATUSES[s]) return STATUSES[s];
    return legacyStatusFromFlag(obj.flag);   // old per-group workbooks only
  }

  // Fallback for workbooks predating the Status column. Resolution markers are
  // checked FIRST so a resolved row is never demoted by a stale keyword.
  function legacyStatusFromFlag(flag) {
    var f = (flag || '').toLowerCase();
    if (!f) return 'unknown';
    if (/resolved|not broken|cleared/.test(f)) return 'unchecked';
    if (/needs review|conflicting key|uncertain|could not be verified|no key/.test(f)) return 'unknown';
    if (/recomputed|source-confirmed|https?:\/\/|\bp\.?\s?\d|\bslide\s*\d|\.pdf|\.pptx/.test(f)) return 'confirmed';
    return 'unchecked';
  }

  /**
   * Parse one workbook.
   * @param data  ArrayBuffer|Buffer|Uint8Array of the .xlsx
   * @param fileName  original file name (group detection)
   * @returns {questions: [...], sheets: [...], group: 'MATH'|'MD'|'PIPE'}
   */
  function parseWorkbook(data, fileName) {
    var wb = XLSX.read(data, { type: (typeof Buffer !== 'undefined' && Buffer.isBuffer && Buffer.isBuffer(data)) ? 'buffer' : 'array' });
    var group = groupFromFilename(fileName);
    var questions = [];
    var sheets = [];

    wb.SheetNames.forEach(function (sheetName) {
      // A sheet whose name starts with '_' is workbook-only and never reaches the app.
      // Used for the quarantine sheet, which holds cards that cannot be studied from.
      if (/^_/.test(sheetName)) return;
      var ws = wb.Sheets[sheetName];
      var rows = XLSX.utils.sheet_to_json(ws, { header: 1, raw: false, defval: '' });
      if (!rows.length) return;

      // Map header row -> field names
      var head = rows[0].map(function (h) { return HEADER_ALIASES[clean(h).toLowerCase()] || null; });
      var count = 0;

      for (var i = 1; i < rows.length; i++) {
        var r = rows[i];
        var obj = {};
        for (var c = 0; c < head.length; c++) {
          if (head[c]) obj[head[c]] = clean(r[c]);
        }
        if (!obj.q) continue; // skip blank rows

        var choices = {};
        ['A', 'B', 'C', 'D'].forEach(function (L) { if (obj[L]) choices[L] = obj[L]; });
        var hasChoices = Object.keys(choices).length > 0;

        var grp = obj.grp || group;                 // master carries the real group per row
        var sht = obj.sht || sheetName;             // ...and the real source sheet
        questions.push({
          id: obj.cardId || (grp + '|' + sht + '|' + (obj.no || ('r' + i))),
          group: grp,
          sheet: sht,
          no: obj.no || '',
          subjectArea: obj.subjectArea || '',
          q: obj.q,
          choices: choices,
          answer: (obj.answer || '').toUpperCase().replace(/[^A-D]/g, '').slice(0, 1),
          // An item with more than one acceptable option keys them all, e.g. "A,B".
          // `answer` stays the first letter so every single-key consumer keeps working.
          answers: (obj.answer || '').toUpperCase().replace(/[^A-D]/g, '').split('')
            .filter(function (L, i, a) { return a.indexOf(L) === i; }),
          answerText: obj.answerText || '',
          type: obj.type || '',
          flag: obj.flag || '',
          myNotes: obj.myNotes || '',
          correction: obj.correction || '',
          source: obj.source || '',
          origQ: obj.origQ || '',
          topic: obj.topic || '',
          subtopic: obj.subtopic || '',
          subsubtopic: obj.subsubtopic || '',
          kind: (hasChoices && !/problem|solv|comput/i.test(obj.type || '')) ? 'mcq' : 'open',
          status: readStatus(obj),
          basis: obj.basis || ''
        });
        count++;
      }
      sheets.push({ name: sheetName, group: group, count: count });
    });

    return { questions: questions, sheets: sheets, group: group };
  }

  return {
    parseWorkbook: parseWorkbook,
    readStatus: readStatus,
    groupFromFilename: groupFromFilename,
    statusFromFlag: legacyStatusFromFlag
  };
}));
