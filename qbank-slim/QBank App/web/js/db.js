/* Tiny promise wrapper around IndexedDB with in-memory fallback.
 * Stores:
 *   kv        key -> value   (imported bank/primers, settings)
 *   srs       cardId -> spaced-repetition state
 *   log       autoinc -> {qid, correct, ts, mode}
 *   usernotes qid -> text
 *   bookmarks qid -> 1
 */
var QBDB = (function () {
  'use strict';
  var DB_NAME = 'qbank', DB_VER = 2;
  // 'edits' (added 2026-08-09) holds per-card field overrides made in the app:
  //   cardId -> { fields: {col: value}, at: iso }
  // The bundled bank stays read-only; edits are laid over it at load and exported
  // back to the workbook, so the app never has to be the source of truth.
  var STORES = ['kv', 'srs', 'log', 'usernotes', 'bookmarks', 'edits'];
  var dbp = null;
  var mem = null; // fallback

  function open() {
    if (dbp) return dbp;
    dbp = new Promise(function (resolve) {
      if (!window.indexedDB) return resolve(null);
      var req = indexedDB.open(DB_NAME, DB_VER);
      req.onupgradeneeded = function (e) {
        var db = e.target.result;
        STORES.forEach(function (s) {
          if (!db.objectStoreNames.contains(s)) {
            db.createObjectStore(s, s === 'log' ? { autoIncrement: true } : undefined);
          }
        });
      };
      req.onsuccess = function () { resolve(req.result); };
      req.onerror = function () { resolve(null); };
    }).then(function (db) {
      if (!db) {
        mem = {}; STORES.forEach(function (s) { mem[s] = new Map(); });
        try { // hydrate small stores from localStorage
          var raw = localStorage.getItem('qbank-fallback');
          if (raw) {
            var obj = JSON.parse(raw);
            ['srs', 'usernotes', 'bookmarks', 'edits', 'kv'].forEach(function (s) {
              if (obj[s]) Object.keys(obj[s]).forEach(function (k) { mem[s].set(k, obj[s][k]); });
            });
          }
        } catch (e) {}
      }
      return db;
    });
    return dbp;
  }

  function persistMem() {
    if (!mem) return;
    try {
      var obj = {};
      ['srs', 'usernotes', 'bookmarks', 'edits'].forEach(function (s) {
        obj[s] = {}; mem[s].forEach(function (v, k) { obj[s][k] = v; });
      });
      // kv holds big imports; only persist small keys
      obj.kv = {}; mem.kv.forEach(function (v, k) { if (k === 'settings' || k === 'cardFilters' || k === 'quizFilters' || k === 'savedSets' || k === 'drillSets' || k === 'tagOverrides' || k === 'searchHistory' || k === 'listSorts' || k === 'recents' || k === 'libPins' || k === 'libNames' || k === 'cbPrefs' || k === 'cbSaved') obj.kv[k] = v; });
      localStorage.setItem('qbank-fallback', JSON.stringify(obj));
    } catch (e) {}
  }

  function tx(store, mode, fn) {
    return open().then(function (db) {
      if (!db) return fn(null);
      return new Promise(function (resolve, reject) {
        var t = db.transaction(store, mode);
        var os = t.objectStore(store);
        var out = fn(os);
        t.oncomplete = function () { resolve(out && out.__result !== undefined ? out.__result : out); };
        t.onerror = function () { reject(t.error); };
      });
    });
  }

  function reqToPromise(req) {
    return new Promise(function (resolve, reject) {
      req.onsuccess = function () { resolve(req.result); };
      req.onerror = function () { reject(req.error); };
    });
  }

  return {
    get: function (store, key) {
      return open().then(function (db) {
        if (!db) return mem[store].get(key);
        return reqToPromise(db.transaction(store).objectStore(store).get(key));
      });
    },
    set: function (store, key, value) {
      return open().then(function (db) {
        if (!db) { mem[store].set(key, value); persistMem(); return; }
        return reqToPromise(db.transaction(store, 'readwrite').objectStore(store).put(value, key));
      });
    },
    del: function (store, key) {
      return open().then(function (db) {
        if (!db) { mem[store].delete(key); persistMem(); return; }
        return reqToPromise(db.transaction(store, 'readwrite').objectStore(store).delete(key));
      });
    },
    add: function (store, value) { // autoincrement stores
      return open().then(function (db) {
        if (!db) { mem[store].set(String(mem[store].size + 1), value); return; }
        return reqToPromise(db.transaction(store, 'readwrite').objectStore(store).add(value));
      });
    },
    getAll: function (store) { // -> Map(key -> value)
      return open().then(function (db) {
        if (!db) return new Map(mem[store]);
        return new Promise(function (resolve, reject) {
          var out = new Map();
          var req = db.transaction(store).objectStore(store).openCursor();
          req.onsuccess = function (e) {
            var cur = e.target.result;
            if (cur) { out.set(cur.key, cur.value); cur.continue(); }
            else resolve(out);
          };
          req.onerror = function () { reject(req.error); };
        });
      });
    },
    clear: function (store) {
      return open().then(function (db) {
        if (!db) { mem[store].clear(); persistMem(); return; }
        return reqToPromise(db.transaction(store, 'readwrite').objectStore(store).clear());
      });
    }
  };
})();
