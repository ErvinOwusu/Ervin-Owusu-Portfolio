/* Shared, dependency-free framing and wiki helpers. */
(function (root) {
  'use strict';
  const clamp = (v, min, max) => Math.min(max, Math.max(min, v));
  function dimensionsValid(w, h) { return Number.isInteger(w) && Number.isInteger(h) && w > 0 && h > 0 && w <= 16384 && h <= 16384 && w * h <= 64000000; }
  function geometry(sw, sh, t) {
    const scale = Math.max(t.w / sw, t.h / sh) * t.zoom;
    const w = sw * scale, h = sh * scale;
    const excessX = Math.max(0, (w - t.w) / 2), excessY = Math.max(0, (h - t.h) / 2);
    return { x: (t.w - w) / 2 + clamp(t.panX, -1, 1) * excessX, y: (t.h - h) / 2 + clamp(t.panY, -1, 1) * excessY, w, h, excessX, excessY };
  }
  function cleanName(value) {
    let name = String(value).replace(/\.(png|jpe?g|webp|gif|bmp|avif|tiff?|heic)$/i, '').normalize('NFC');
    name = name.replace(/[<>:"/\\|?*\x00-\x1f\x7f\[\]{}#%]/g, '-').replace(/\s+/g, ' ').trim().replace(/[. ]+$/g, '').slice(0, 160).trim();
    if (!name) name = 'Screenshot';
    if (/^(CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9])(?:\.|$)/i.test(name)) name = '_' + name;
    return name;
  }
  const extension = format => format === 'jpeg' ? 'jpg' : format;
  function outputNames(items, format) {
    const used = new Set(); const map = new Map();
    for (const item of items) {
      const base = cleanName(item.name); const ext = extension(format); let name = `${base}.${ext}`, n = 2;
      while (used.has(name.toLowerCase().replace(/_/g, ' '))) name = `${base} (${n++}).${ext}`;
      used.add(name.toLowerCase().replace(/_/g, ' ')); map.set(item.id, name);
    }
    return map;
  }
  function galleryCode(items, names, underscore = true) {
    const lines = items.filter(i => i.role === 'main').map(main => {
      const angles = items.filter(i => i.role === 'angle' && i.parent === main.id).slice(0, 4);
      let line = names.get(main.id) + '|' + (main.caption || '').replace(/[\r\n]+/g, ' ');
      if (angles.length) {
        const files = angles.map(i => underscore ? names.get(i.id).replace(/ /g, '_') : names.get(i.id));
        const caption = (main.angleCaption || '').replace(/[\r\n]+/g, ' ');
        line += (main.caption ? ' ' : '') + '{{Angle|' + files.join('|') + (caption ? '|caption=' + caption : '') + '}}';
      }
      return line;
    });
    return '<gallery>\n' + lines.join('\n\n') + '\n</gallery>';
  }
  function rename(items, pattern, start, padding) {
    return items.map((item, i) => cleanName(pattern.replace(/\{n\}/g, String(start + i).padStart(padding, '0')).replace(/\{name\}/g, item.name)));
  }
  function moveBlock(items, ids, direction) {
    const result = [...items];
    if (direction < 0) {
      for (let i = 1; i < result.length; i++) if (ids.has(result[i].id) && !ids.has(result[i - 1].id)) [result[i - 1], result[i]] = [result[i], result[i - 1]];
    } else {
      for (let i = result.length - 2; i >= 0; i--) if (ids.has(result[i].id) && !ids.has(result[i + 1].id)) [result[i + 1], result[i]] = [result[i], result[i + 1]];
    }
    return result;
  }
  root.FFCore = { clamp, dimensionsValid, geometry, cleanName, outputNames, galleryCode, rename, moveBlock, extension };
})(typeof window !== 'undefined' ? window : globalThis);
