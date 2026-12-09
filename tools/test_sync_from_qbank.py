#!/usr/bin/env python3
"""Checks for the pack-ordering helpers of sync_from_qbank.py.  Run: python3 tools/test_sync_from_qbank.py"""
import os
import sys
import unittest

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import sync_from_qbank as s


class NeedsTests(unittest.TestCase):
    def test_reads_wikilinks_under_needs(self):
        text = '---\r\ntype: reading-pack\r\nneeds:\r\n  - "[[Fluid Statics]]"\r\n  - "[[Pipes|Pipe flow]]"\r\n---\r\nbody'
        self.assertEqual(s.needs_of(text), ['Fluid Statics', 'Pipes'])

    def test_no_needs_or_no_frontmatter(self):
        self.assertEqual(s.needs_of('---\ntype: reading-pack\n---\nx'), [])
        self.assertEqual(s.needs_of('no header'), [])


class OrderTests(unittest.TestCase):
    def test_prerequisites_come_first(self):
        order = s.reading_order(['C', 'B', 'A'], {'A': ['B'], 'B': ['C'], 'C': []})
        self.assertEqual(sorted(order, key=order.get), ['C', 'B', 'A'])

    def test_unknown_needs_ignored_and_ties_alphabetical(self):
        order = s.reading_order(['b', 'a'], {'a': ['Other course'], 'b': []})
        self.assertEqual(sorted(order, key=order.get), ['a', 'b'])

    def test_cycle_does_not_loop(self):
        order = s.reading_order(['A', 'B'], {'A': ['B'], 'B': ['A']})
        self.assertEqual(set(order), {'A', 'B'})


if __name__ == '__main__':
    unittest.main()
