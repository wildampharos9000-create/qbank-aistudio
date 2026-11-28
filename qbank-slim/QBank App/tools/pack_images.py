#!/usr/bin/env python3
"""Shrink the figures embedded in the reading packs for the app bundle.

usage: pack_images.py MANIFEST.json OUT_DIR

MANIFEST is a JSON list of {"src": <absolute path>, "out": <file name>}.
Each image is resized to at most MAX_W pixels wide and saved as WebP.
A file already in OUT_DIR that is newer than its source is left alone,
so only new or edited figures are converted on a rebuild.
"""
import json, os, sys
from PIL import Image

MAX_W = 1100
QUALITY = 80


def main():
    items = json.load(open(sys.argv[1], encoding='utf-8'))
    out_dir = sys.argv[2]
    os.makedirs(out_dir, exist_ok=True)
    done = skipped = failed = 0
    for it in items:
        dst = os.path.join(out_dir, it['out'])
        src = it['src']
        if os.path.exists(dst) and os.path.getmtime(dst) >= os.path.getmtime(src):
            skipped += 1
            continue
        try:
            im = Image.open(src)
            if im.mode in ('P', 'LA', 'RGBA'):
                im = im.convert('RGBA')
                bg = Image.new('RGBA', im.size, (255, 255, 255, 255))
                bg.alpha_composite(im)
                im = bg.convert('RGB')
            elif im.mode != 'RGB':
                im = im.convert('RGB')
            if im.width > MAX_W:
                im = im.resize((MAX_W, round(im.height * MAX_W / im.width)), Image.LANCZOS)
            im.save(dst, 'WEBP', quality=QUALITY, method=6)
            done += 1
        except Exception as e:  # keep going; build-data falls back to the original file
            print('FAILED', src, e)
            failed += 1
    print('pack images: %d converted, %d up to date, %d failed' % (done, skipped, failed))


if __name__ == '__main__':
    main()
