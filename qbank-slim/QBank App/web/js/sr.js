/* SM-2 style spaced-repetition scheduler.
 * Card state: { ef, ivl (days), reps, lapses, due (ms epoch), last }
 * Grades: 0=Again 1=Hard 2=Good 3=Easy
 */
(function (root, factory) {
  if (typeof module === 'object' && module.exports) module.exports = factory();
  else root.QBSR = factory();
}(typeof self !== 'undefined' ? self : this, function () {
  'use strict';
  var DAY = 24 * 60 * 60 * 1000;
  var AGAIN_DELAY = 10 * 60 * 1000; // 10 min relearn step

  function newState(now) {
    return { ef: 2.5, ivl: 0, reps: 0, lapses: 0, due: now || Date.now(), last: 0 };
  }

  function clamp(v, lo, hi) { return Math.max(lo, Math.min(hi, v)); }

  function grade(state, g, now) {
    now = now || Date.now();
    var s = {
      ef: state.ef, ivl: state.ivl, reps: state.reps,
      lapses: state.lapses, due: state.due, last: now
    };
    // card-management marks ride along: a flag stays, a bury ends once the card is answered
    if (state.cf) s.cf = state.cf;
    if (state.susp) s.susp = true;
    if (g === 0) {                      // Again
      s.reps = 0; s.lapses++; s.ivl = 0;
      s.ef = clamp(s.ef - 0.20, 1.3, 2.8);
      s.due = now + AGAIN_DELAY;
    } else if (g === 1) {               // Hard
      s.ivl = s.reps === 0 ? 1 : Math.max(1, Math.round(s.ivl * 1.2));
      s.ef = clamp(s.ef - 0.15, 1.3, 2.8);
      s.reps++; s.due = now + s.ivl * DAY;
    } else if (g === 2) {               // Good
      s.ivl = s.reps === 0 ? 1 : Math.max(1, Math.round(s.ivl * s.ef));
      s.reps++; s.due = now + s.ivl * DAY;
    } else {                            // Easy
      s.ivl = s.reps === 0 ? 3 : Math.max(2, Math.round(s.ivl * s.ef * 1.3));
      s.ef = clamp(s.ef + 0.15, 1.3, 2.8);
      s.reps++; s.due = now + s.ivl * DAY;
    }
    return s;
  }

  // Human-readable preview of next interval for each grade button.
  function preview(state, now) {
    now = now || Date.now();
    return [0, 1, 2, 3].map(function (g) {
      var s = grade(state, g, now);
      var ms = s.due - now;
      if (ms < 60 * 60 * 1000) return Math.round(ms / 60000) + 'm';
      if (ms < DAY) return Math.round(ms / 3600000) + 'h';
      var d = Math.round(ms / DAY);
      if (d < 30) return d + 'd';
      if (d < 365) return (d / 30).toFixed(1).replace(/\.0$/, '') + 'mo';
      return (d / 365).toFixed(1).replace(/\.0$/, '') + 'y';
    });
  }

  // A suspended card never comes up; a buried one waits until its bury runs out.
  function isHidden(state, now) {
    return !!state && (!!state.susp || (!!state.bury && state.bury > (now || Date.now())));
  }
  // Anki's day rolls over at 4 am, so a card buried tonight is back tomorrow morning.
  function nextDayStart(now) {
    var d = new Date(now || Date.now());
    if (d.getHours() >= 4) d.setDate(d.getDate() + 1);
    d.setHours(4, 0, 0, 0);
    return d.getTime();
  }
  function isDue(state, now) { return state.due <= (now || Date.now()); }
  function isNew(state) { return !state || (state.reps === 0 && state.lapses === 0 && !state.last); }

  return { newState: newState, grade: grade, preview: preview, isDue: isDue, isNew: isNew, isHidden: isHidden, nextDayStart: nextDayStart, DAY: DAY };
}));
