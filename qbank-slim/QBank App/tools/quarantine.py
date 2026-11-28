# -*- coding: utf-8 -*-
"""Move the cards that cannot be studied from out of the deck and into a quarantine sheet.

They are not deleted. A card whose source is itself broken is still evidence - it records
which page of which reviewer failed, and what was tried. Deleting it would lose that and
invite someone to re-extract it a third time.

The sheet is named with a leading underscore. Both the app parser and the audit skip sheets
named that way, so a quarantined card cannot be dealt and cannot be counted as debt against
the deck.

Run from ME FILES V2/.
"""
import shutil
import sys

import openpyxl
from openpyxl.styles import Alignment, Font

XLSX = 'MASTER Question Bank.xlsx'
SHEET = '_QUARANTINE'
WRAP = Alignment(wrap_text=True, vertical='top')

HEADER_NOTE = (
    'Cards taken out of the study deck on 9 August 2026. Each one was re-extracted from its own '
    'source, column-aware, and where the text layer failed the page was read as an image; none '
    'could be repaired. They are kept here rather than deleted because the row records which '
    'source page failed and what was tried. Sheets whose name begins with an underscore are '
    'skipped by the app build and by the audit, so nothing here is dealt or counted.')


def main(dry=False):
    shutil.copy(XLSX, 'QBank App/verification/_work/bak_before_quarantine.xlsx')
    wb = openpyxl.load_workbook(XLSX)
    ws = wb.active
    header = [c.value for c in ws[1]]
    i = {n: k + 1 for k, n in enumerate(header)}

    move = [r for r in range(2, ws.max_row + 1)
            if ws.cell(r, i['Status']).value == 'UNKNOWN']
    print('moving %d rows' % len(move))
    if dry:
        for r in move:
            print('  ', ws.cell(r, i['CardID']).value)
        return

    if SHEET in wb.sheetnames:
        del wb[SHEET]
    q = wb.create_sheet(SHEET)
    q.cell(1, 1).value = HEADER_NOTE
    q.cell(1, 1).alignment = Alignment(wrap_text=True, vertical='top')
    q.merge_cells(start_row=1, start_column=1, end_row=1, end_column=len(header))
    q.row_dimensions[1].height = 60
    for c, name in enumerate(header, 1):
        cell = q.cell(2, c)
        cell.value = name
        cell.font = Font(bold=True)
        cell.alignment = WRAP

    out = 3
    for r in move:
        for c in range(1, len(header) + 1):
            cell = q.cell(out, c)
            cell.value = ws.cell(r, c).value
            cell.alignment = WRAP
        out += 1
    q.freeze_panes = 'A3'
    q.auto_filter.ref = 'A2:%s%d' % (openpyxl.utils.get_column_letter(len(header)), out - 1)
    for c, name in enumerate(header, 1):
        q.column_dimensions[openpyxl.utils.get_column_letter(c)].width = \
            ws.column_dimensions[openpyxl.utils.get_column_letter(c)].width or 18

    for r in reversed(move):
        ws.delete_rows(r, 1)

    ws.freeze_panes = 'A2'
    ws.auto_filter.ref = ws.dimensions
    wb.save(XLSX)
    print('deck now %d rows, quarantine %d rows' % (ws.max_row - 1, out - 3))


if __name__ == '__main__':
    main(dry='--dry' in sys.argv)
