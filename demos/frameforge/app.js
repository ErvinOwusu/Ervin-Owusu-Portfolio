(() => {
  'use strict';
  const $ = id => document.getElementById(id);
  const C = window.FFCore;
  const state = { items: [], active: null, selected: new Set(), selectedPreset: null, folder: null, choosingFolder: false, folderNotice: '', comparing: false, exporting: false, importing: false, copying: false, lastSelected: null, undo: [], redo: [], framingControl: null };
  const builtins = [
    { id: 'edge', name: 'Edge cleanup', detail: '115% · original', t: { zoom: 1.15, panX: 0, panY: 0, mode: 'original' } },
    { id: 'hud', name: 'HUD-free', detail: '135% · original', t: { zoom: 1.35, panX: 0, panY: 0, mode: 'original' } },
    { id: 'npc', name: 'NPC portrait', detail: '420 × 600', t: { zoom: 1, panX: 0, panY: 0, w: 420, h: 600, mode: 'custom' } },
    { id: 'original', name: 'Original', detail: '100% · original', t: { zoom: 1, panX: 0, panY: 0, mode: 'original' } }
  ];
  let savedPresets = [];
  try {
    const raw = JSON.parse(localStorage.getItem('frameforge-presets-v1') || '[]');
    if (Array.isArray(raw)) savedPresets = raw.filter(p => p && typeof p.id === 'string' && typeof p.name === 'string' && p.t && Number.isFinite(p.t.zoom) && p.t.zoom >= 1 && p.t.zoom <= 8 && Number.isFinite(p.t.panX) && Number.isFinite(p.t.panY) && ['original', 'custom'].includes(p.t.mode) && (p.t.mode === 'original' || C.dimensionsValid(p.t.w, p.t.h))).slice(0, 100);
  } catch { /* The workspace also works when browser storage is unavailable. */ }
  const current = () => state.items.find(i => i.id === state.active);
  const selectedItems = () => state.items.filter(i => state.selected.has(i.id));
  const allPresets = () => [...builtins, ...savedPresets];
  function rememberFraming(items, group = null) {
    const changes = items.filter(i => JSON.stringify(i.lastT) !== JSON.stringify(i.t)).map(i => ({ id: i.id, before: { ...i.lastT }, after: { ...i.t } }));
    if (!changes.length) return;
    const last = state.undo.at(-1), now = Date.now();
    if (group && last?.group === group && last.active === state.active && (state.framingControl === group || now - last.at < 450)) {
      for (const change of changes) {
        const existing = last.changes.find(c => c.id === change.id);
        if (existing) existing.after = change.after; else last.changes.push(change);
      }
      last.at = now;
    } else {
      state.undo.push({ changes, group, at: now, active: state.active });
      if (state.undo.length > 100) state.undo.shift();
    }
    state.redo = []; items.forEach(i => i.lastT = { ...i.t });
  }
  function finishFramingGesture() { const last = state.undo.at(-1); if (last) last.group = null; }
  function undoFraming(redo = false) {
    if (state.exporting) return;
    const source = redo ? state.redo : state.undo, destination = redo ? state.undo : state.redo;
    let entry, changes;
    do { entry = source.pop(); changes = entry?.changes.filter(c => state.items.some(i => i.id === c.id)); } while (entry && !changes.length);
    if (!entry) { updateCounts(); return toast(redo ? 'Nothing to redo.' : 'Nothing to undo.'); }
    for (const change of changes) {
      const item = state.items.find(i => i.id === change.id);
      item.t = { ...(redo ? change.after : change.before) }; item.lastT = { ...item.t }; updateThumb(item);
    }
    entry.group = null; destination.push(entry);
    if (state.items.some(i => i.id === entry.active)) state.active = entry.active;
    state.selectedPreset = null; state.comparing = false; render();
    document.querySelector(`[data-id="${state.active}"]`)?.scrollIntoView({ block: 'nearest' });
    toast(`${redo ? 'Redid' : 'Undid'} framing${changes.length > 1 ? ` for ${changes.length} images` : ' change'}.`);
  }
  function toast(message, error = false) {
    $('toast').textContent = message; $('toast').classList.toggle('error', error); $('toast').hidden = false;
    clearTimeout(toast.timer); toast.timer = setTimeout(() => $('toast').hidden = true, error ? 6500 : 3800);
  }
  function showDialog(id) { $(id).showModal(); }
  function persistPresets() {
    try { localStorage.setItem('frameforge-presets-v1', JSON.stringify(savedPresets)); return true; }
    catch { toast('Browser storage is unavailable. This preset will last for this session only.', true); return false; }
  }
  function signature(item) { return JSON.stringify([item.name, item.t, $('export-format').value, $('export-quality').value]); }
  function namesForWiki() {
    const names = C.outputNames(state.items, $('export-format').value);
    for (const i of state.items) if (i.exported?.signature === signature(i)) names.set(i.id, i.exported.name);
    return names;
  }
  function drawTo(ctx, item, width, height, compare = false) {
    const t = compare ? { ...item.t, zoom: 1, panX: 0, panY: 0 } : item.t;
    const g = C.geometry(item.width, item.height, t);
    ctx.clearRect(0, 0, width, height); ctx.imageSmoothingEnabled = true; ctx.imageSmoothingQuality = 'high';
    ctx.save(); ctx.scale(width / t.w, height / t.h); ctx.drawImage(item.img, g.x, g.y, g.w, g.h); ctx.restore();
  }
  function updateThumb(item) {
    const c = document.createElement('canvas'); c.width = 160; c.height = Math.max(1, Math.round(160 * item.t.h / item.t.w));
    // Contain extreme aspect ratios in the small thumbnail, keeping memory bounded.
    if (c.height > 160) { c.width = Math.max(1, Math.round(160 * item.t.w / item.t.h)); c.height = 160; }
    drawTo(c.getContext('2d'), item, c.width, c.height); item.thumb = c.toDataURL('image/jpeg', .72);
    const img = document.querySelector(`[data-id="${item.id}"] .thumbnail`); if (img) img.src = item.thumb;
  }
  function drawPreview() {
    const item = current(); if (!item) return;
    const stage = $('stage'); const availableW = Math.max(40, stage.clientWidth - (innerWidth < 560 ? 28 : 74)); const availableH = Math.max(40, stage.clientHeight - 105);
    const fit = Math.min(availableW / item.t.w, availableH / item.t.h);
    const w = Math.max(1, Math.floor(item.t.w * fit)), h = Math.max(1, Math.floor(item.t.h * fit));
    $('frame-wrap').style.width = w + 'px'; $('canvas-holder').style.height = h + 'px';
    const dpr = Math.min(devicePixelRatio || 1, 2); const canvas = $('preview');
    canvas.width = Math.round(w * dpr); canvas.height = Math.round(h * dpr);
    drawTo(canvas.getContext('2d'), item, canvas.width, canvas.height, state.comparing);
    $('canvas-dimensions').textContent = `${item.t.w} × ${item.t.h}`;
    $('zoom-badge').textContent = `${Math.round(item.t.zoom * 1000) / 10}% ZOOM`;
    $('compare-label').hidden = !state.comparing;
  }
  function renderGallery() {
    const gallery = $('gallery'); gallery.replaceChildren();
    state.items.forEach((item, index) => {
      const card = document.createElement('div'); card.className = 'gallery-card'; card.dataset.id = item.id; card.draggable = true; card.tabIndex = 0; card.setAttribute('role', 'button'); card.setAttribute('aria-label', `Edit ${item.name}`);
      card.classList.toggle('active', item.id === state.active); card.classList.toggle('selected', state.selected.has(item.id));
      const check = document.createElement('input'); check.type = 'checkbox'; check.checked = state.selected.has(item.id); check.setAttribute('aria-label', `Select ${item.name}`);
      check.addEventListener('click', e => { e.stopPropagation(); if (check.checked) state.selected.add(item.id); else state.selected.delete(item.id); state.lastSelected = item.id; renderGallery(); updateCounts(); });
      const img = document.createElement('img'); img.className = 'thumbnail'; img.src = item.thumb; img.alt = ''; img.draggable = false;
      const info = document.createElement('div'); info.className = 'card-info';
      const name = document.createElement('span'); name.className = 'card-name'; name.textContent = item.name; name.title = item.name;
      name.addEventListener('dblclick', e => { e.stopPropagation(); state.active = item.id; render(); renameCurrent(); });
      const meta = document.createElement('span'); meta.className = 'card-meta'; meta.textContent = `${item.t.w} × ${item.t.h} · ${Math.round(item.t.zoom * 100)}%`;
      const role = document.createElement('span'); role.className = 'card-role';
      const parent = state.items.find(i => i.id === item.parent);
      role.textContent = item.role === 'angle' ? `↳ ANGLE · ${parent?.name || 'Unattached'}` : item.role === 'exclude' ? 'NOT IN WIKI CODE' : `${String(index + 1).padStart(2, '0')} / MAIN IMAGE`;
      role.title = role.textContent; info.append(name, meta, role); card.append(check, img, info);
      const order = document.createElement('div'); order.className = 'card-order';
      for (const [label, direction] of [['↑', -1], ['↓', 1]]) {
        const b = document.createElement('button'); b.textContent = label; b.title = direction < 0 ? 'Move up' : 'Move down'; b.setAttribute('aria-label', `${b.title}: ${item.name}`); b.disabled = direction < 0 ? index === 0 : index === state.items.length - 1;
        b.addEventListener('click', e => { e.stopPropagation(); state.items = C.moveBlock(state.items, new Set([item.id]), direction); renderGallery(); updateWiki(); }); order.append(b);
      }
      card.append(order);
      card.addEventListener('click', e => {
        if (e.shiftKey && state.lastSelected) {
          const a = state.items.findIndex(i => i.id === state.lastSelected), b = state.items.indexOf(item);
          state.items.slice(Math.min(a, b), Math.max(a, b) + 1).forEach(i => state.selected.add(i.id));
        } else if (e.ctrlKey || e.metaKey) { state.selected.has(item.id) ? state.selected.delete(item.id) : state.selected.add(item.id); state.lastSelected = item.id; }
        else { state.selected = new Set([item.id]); state.lastSelected = item.id; }
        finishFramingGesture(); state.active = item.id; render();
      });
      card.addEventListener('keydown', e => { if (e.target !== card) return; if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); card.click(); $('preview').focus(); } });
      card.addEventListener('dragstart', e => { e.dataTransfer.setData('application/x-frameforge-id', item.id); e.dataTransfer.effectAllowed = 'move'; });
      card.addEventListener('dragover', e => { if (e.dataTransfer.types.includes('application/x-frameforge-id')) { e.preventDefault(); card.classList.add('drag-over'); } });
      card.addEventListener('dragleave', () => card.classList.remove('drag-over'));
      card.addEventListener('drop', e => {
        const id = e.dataTransfer.getData('application/x-frameforge-id'); if (!id) return; e.preventDefault(); e.stopPropagation();
        const dragged = state.items.find(i => i.id === id); if (!dragged || id === item.id) { card.classList.remove('drag-over'); return; }
        state.items = state.items.filter(i => i.id !== id); state.items.splice(state.items.indexOf(item), 0, dragged); renderGallery(); updateWiki();
      });
      gallery.append(card);
    });
  }
  function updateCounts() {
    const n = state.items.length, s = state.selected.size;
    $('library-count').textContent = n; $('export-count').textContent = n;
    $('export-open').disabled = n === 0 || state.exporting; $('wiki-open').disabled = n === 0;
    $('selection-label').textContent = s ? `${s} selected` : 'Select all'; $('select-all').checked = n > 0 && s === n; $('select-all').indeterminate = s > 0 && s < n;
    $('rename-open').disabled = !s || state.exporting; $('remove').disabled = !s || state.exporting; $('attach-open').disabled = !s || s > 4 || state.exporting;
    $('reverse-order').disabled = (s || n) < 2 || state.exporting || state.importing;
    $('reverse-order-label').textContent = s ? `Reverse selected (${s})` : 'Reverse image order';
    $('reverse-order').title = s ? 'Reverse the selected images in their current slots' : 'Reverse the order of every image in the library';
    $('undo').disabled = !state.undo.length || state.exporting;
    $('copy-image').disabled = !current() || state.copying || state.exporting;
    updatePresetButtons();
    $('library-empty').hidden = n > 0;
    $('source-info').textContent = current() ? `${current().width} × ${current().height} source · ${current().originalName}` : 'PNG, JPEG, WebP, and other browser-supported images';
  }
  function renderInspector() {
    const item = current(); $('edit-controls').disabled = !item || state.exporting; $('reset').disabled = !item || state.exporting; $('compare').disabled = !item;
    if (!item) return;
    const t = item.t;
    $('output-width').value = t.w; $('output-height').value = t.h;
    const known = [...$('canvas-preset').options].find(o => o.value === `${t.w}x${t.h}`);
    $('canvas-preset').value = t.mode === 'original' ? 'original' : known ? known.value : 'custom';
    $('canvas-ratio').textContent = t.mode === 'original' ? 'Original' : `${t.w} × ${t.h}`;
    $('zoom').max = Math.max(300, t.zoom * 100); $('zoom').value = t.zoom * 100; $('zoom-number').value = Math.round(t.zoom * 1000) / 10;
    $('pan-x').value = t.panX * 100; $('pan-y').value = t.panY * 100;
    $('image-name').value = item.name; $('image-role').value = item.role; $('role-badge').textContent = item.role.toUpperCase();
    $('parent-label').hidden = item.role !== 'angle'; $('caption-label').hidden = item.role !== 'main'; $('angle-caption-label').hidden = item.role !== 'main';
    $('image-parent').replaceChildren();
    state.items.filter(i => i.role === 'main' && i.id !== item.id).forEach(i => { const o = new Option(i.name, i.id); $('image-parent').add(o); });
    $('image-parent').value = item.parent || ''; $('image-caption').value = item.caption; $('angle-caption').value = item.angleCaption;
  }
  function renderPresets() {
    $('presets').replaceChildren();
    allPresets().forEach(p => {
      const b = document.createElement('button'); b.className = 'preset-chip'; b.classList.toggle('chosen', p.id === state.selectedPreset); b.title = `Choose ${p.name}; then apply to current, selected, or all images`; b.setAttribute('aria-pressed', String(p.id === state.selectedPreset));
      const name = document.createElement('strong'); name.textContent = p.name;
      const detail = document.createElement('small'); detail.textContent = p.detail || `${Math.round(p.t.zoom * 100)}% · ${p.t.mode === 'original' ? 'original' : p.t.w + ' × ' + p.t.h}`;
      b.append(name, detail);
      if (!builtins.some(v => v.id === p.id)) {
        const remove = document.createElement('span'); remove.textContent = '×'; remove.className = 'delete-preset'; remove.title = 'Delete preset'; remove.setAttribute('role', 'button'); remove.tabIndex = 0; remove.setAttribute('aria-label', 'Delete preset ' + p.name);
        const del = e => { e.stopPropagation(); savedPresets = savedPresets.filter(v => v.id !== p.id); if (state.selectedPreset === p.id) state.selectedPreset = null; persistPresets(); renderPresets(); };
        remove.addEventListener('click', del); remove.addEventListener('keydown', e => { if (e.key === 'Enter' || e.key === ' ') { e.preventDefault(); del(e); } }); b.append(remove);
      }
      b.addEventListener('click', () => { state.selectedPreset = p.id; renderPresets(); });
      $('presets').append(b);
    });
    updatePresetButtons();
  }
  function updatePresetButtons() {
    const ready = !!state.selectedPreset && !state.exporting;
    $('preset-apply-current').disabled = !ready || !current();
    $('preset-apply-selected').disabled = !ready || !state.selected.size;
    $('preset-apply-selected').textContent = `Selected (${state.selected.size})`;
    $('preset-apply').disabled = !ready || !state.items.length;
  }
  function render() {
    const item = current(); $('empty-stage').hidden = !!item; $('frame-wrap').hidden = !item;
    $('active-title').textContent = item ? item.name : 'Your next great shot starts here';
    renderGallery(); renderInspector(); renderPresets(); updateCounts(); drawPreview(); updateWiki();
  }
  function framingChanged(group = null) {
    state.selectedPreset = null; const item = current(); rememberFraming([item], group); updateThumb(item); drawPreview(); renderPresets(); renderInspector(); renderGallery(); updateCounts();
  }
  function applyPreset(item, preset) {
    item.t = { ...preset.t, ...(preset.t.mode === 'original' ? { w: item.width, h: item.height } : {}) }; updateThumb(item);
  }
  async function importFiles(files) {
    if (state.exporting) return toast('Finish exporting before adding more images.', true);
    if (state.importing) return toast('Your previous images are still loading. Please try again in a moment.', true);
    const list = [...files].filter(f => f.type.startsWith('image/') || /\.(png|jpe?g|webp|gif|bmp|avif)$/i.test(f.name));
    if (!list.length) return toast('No supported images found. Paste or choose image files.', true);
    state.importing = true; updateCounts(); const added = []; const errors = [];
    toast(`Loading ${list.length} image${list.length === 1 ? '' : 's'}…`);
    try {
      for (const file of list) {
        let url;
        try {
          url = URL.createObjectURL(file); const img = new Image(); img.src = url; await img.decode();
          if (!img.naturalWidth || img.naturalWidth * img.naturalHeight > 80000000) throw new Error('Image is too large (80 megapixel limit).');
          const w = img.naturalWidth, h = img.naturalHeight;
          if (!C.dimensionsValid(w, h)) throw new Error('Source dimensions exceed the 64 megapixel canvas limit.');
          const originalName = file.name || `Pasted screenshot ${state.items.length + 1}.png`;
          const item = { id: crypto.randomUUID(), name: C.cleanName(originalName), originalName, width: w, height: h, img, url, t: { w, h, zoom: 1, panX: 0, panY: 0, mode: 'original' }, role: 'main', parent: null, caption: '', angleCaption: 'Use the mouse as a guide' };
          item.lastT = { ...item.t };
          updateThumb(item); state.items.push(item); added.push(item);
        } catch (e) { if (url) URL.revokeObjectURL(url); errors.push(file.name + ': ' + (e.message || 'Could not decode this image.')); }
      }
      if (added.length) { state.active = added[0].id; state.selected = new Set(added.map(i => i.id)); state.lastSelected = added[0].id; render(); }
      if (errors.length) toast(`Added ${added.length}; ${errors.length} could not load. ${errors[0]}`, true);
      else toast(`${added.length} image${added.length === 1 ? '' : 's'} added. Ready to frame.`);
    } finally { state.importing = false; updateCounts(); }
  }
  ['import-button', 'import-small', 'import-empty'].forEach(id => $(id).addEventListener('click', () => $('file-input').click()));
  $('file-input').addEventListener('change', async e => { await importFiles(e.target.files); e.target.value = ''; });
  document.addEventListener('paste', e => {
    const target = e.target; if (target.closest('input,textarea,[contenteditable=true]') || document.querySelector('dialog[open]')) return;
    const files = [...(e.clipboardData?.items || [])].filter(i => i.kind === 'file' && i.type.startsWith('image/')).map(i => i.getAsFile()).filter(Boolean);
    if (files.length) { e.preventDefault(); importFiles(files); }
  });
  let dragDepth = 0;
  document.addEventListener('dragenter', e => { if (e.dataTransfer.types.includes('Files')) { e.preventDefault(); dragDepth++; $('drop-overlay').hidden = false; } });
  document.addEventListener('dragover', e => { if (e.dataTransfer.types.includes('Files')) e.preventDefault(); });
  document.addEventListener('dragleave', e => { if (e.dataTransfer.types.includes('Files') && --dragDepth <= 0) { dragDepth = 0; $('drop-overlay').hidden = true; } });
  document.addEventListener('drop', e => { if (!e.dataTransfer.types.includes('Files')) return; e.preventDefault(); dragDepth = 0; $('drop-overlay').hidden = true; importFiles(e.dataTransfer.files); });
  $('select-all').addEventListener('change', e => { state.selected = e.target.checked ? new Set(state.items.map(i => i.id)) : new Set(); renderGallery(); updateCounts(); });
  $('reverse-order').addEventListener('click', () => {
    if ($('reverse-order').disabled) return;

    const selection = selectedItems();
    const selectedCount = selection.length;
    finishFramingGesture();
    if (selectedCount) {
      state.items = state.items.map(item => state.selected.has(item.id) ? selection.pop() : item);
    } else {
      state.items.reverse();
    }
    renderGallery();
    updateWiki();
    document.querySelector(`[data-id="${state.active}"]`)?.scrollIntoView({ block: 'nearest' });
    toast(selectedCount ? `Reversed ${selectedCount} selected images.` : 'Reversed all images.');
  });
  $('remove').addEventListener('click', () => {
    const ids = state.selected; const removed = state.items.filter(i => ids.has(i.id));
    state.items = state.items.filter(i => !ids.has(i.id)); removed.forEach(i => URL.revokeObjectURL(i.url));
    state.items.forEach(i => { if (ids.has(i.parent)) { i.role = 'main'; i.parent = null; } });
    if (ids.has(state.active)) state.active = state.items[0]?.id || null;
    state.selected = new Set(); render(); toast(`${removed.length} image${removed.length === 1 ? '' : 's'} removed from this session.`);
  });
  document.addEventListener('keydown', e => {
    if (e.defaultPrevented || document.querySelector('dialog[open]') || state.exporting) return;
    const command = e.ctrlKey || e.metaKey, key = e.key.toLowerCase();
    const editable = e.target.closest('textarea,input:not([type=range]):not([type=checkbox]):not([type=radio]):not([type=button]),[contenteditable=true]');
    if (command && !e.altKey && (key === 'z' || key === 'y') && (!editable || ['zoom-number', 'output-width', 'output-height'].includes(e.target.id))) {
      e.preventDefault(); undoFraming(key === 'y' || e.shiftKey); return;
    }
    const imageFocused = e.target.id === 'preview' || e.target.id === 'copy-image' || !!e.target.closest('.gallery-card');
    if (command && !e.altKey && !e.shiftKey && key === 'c' && !editable && (imageFocused || !window.getSelection()?.toString())) { if (current()) { e.preventDefault(); copyCurrentImage(); } return; }
    if (e.key === 'F2' && !command && !e.altKey && current()) { e.preventDefault(); e.target.blur?.(); renameCurrent(); return; }
    if (editable || e.target.closest('select')) return;
    if (e.altKey && ['ArrowUp', 'ArrowDown'].includes(e.key)) { e.preventDefault(); state.items = C.moveBlock(state.items, state.selected, e.key === 'ArrowUp' ? -1 : 1); renderGallery(); updateWiki(); return; }
    if (!command && !e.altKey && !e.shiftKey && ['ArrowUp', 'ArrowDown'].includes(e.key) && current()) {
      e.preventDefault(); endDrag(); finishFramingGesture();
      const index = state.items.findIndex(i => i.id === state.active), next = state.items[index + (e.key === 'ArrowUp' ? -1 : 1)];
      if (!next) return;
      const inLibrary = !!e.target.closest('.gallery-card');
      state.active = next.id; state.selected = new Set([next.id]); state.lastSelected = next.id; state.comparing = false; render();
      const card = document.querySelector(`[data-id="${next.id}"]`); card?.scrollIntoView({ block: 'nearest' });
      if (inLibrary) card?.focus({ preventScroll: true });
    }
  });
  $('canvas-preset').addEventListener('change', e => {
    const item = current(); if (!item) return;
    if (e.target.value === 'custom') { $('output-width').focus(); return; }
    if (e.target.value === 'original') Object.assign(item.t, { w: item.width, h: item.height, mode: 'original' });
    else { const [w, h] = e.target.value.split('x').map(Number); Object.assign(item.t, { w, h, mode: 'custom' }); }
    framingChanged();
  });
  function dimensionChange() {
    const item = current(); if (!item) return; const w = Number($('output-width').value), h = Number($('output-height').value);
    if (!C.dimensionsValid(w, h)) { toast('Use whole dimensions from 1–16,384 px, up to 64 megapixels total.', true); renderInspector(); return; }
    Object.assign(item.t, { w, h, mode: 'custom' }); framingChanged();
  }
  ['output-width', 'output-height'].forEach(id => $(id).addEventListener('change', dimensionChange));
  function setZoom(value, group = null) { const item = current(); if (!item || !Number.isFinite(value) || state.exporting) return; item.t.zoom = C.clamp(value / 100, 1, 8); framingChanged(group); }
  $('zoom').addEventListener('input', e => setZoom(Number(e.target.value), 'zoom-slider')); $('zoom-number').addEventListener('change', e => setZoom(Number(e.target.value)));
  ['pan-x', 'pan-y'].forEach((id, index) => $(id).addEventListener('input', e => { const item = current(); if (!item) return; item.t[index ? 'panY' : 'panX'] = Number(e.target.value) / 100; framingChanged(id); }));
  ['zoom', 'pan-x', 'pan-y'].forEach(id => {
    $(id).addEventListener('pointerdown', () => { finishFramingGesture(); state.framingControl = id === 'zoom' ? 'zoom-slider' : id; });
    $(id).addEventListener('change', () => { state.framingControl = null; finishFramingGesture(); });
  });
  ['pointerup', 'pointercancel'].forEach(type => document.addEventListener(type, () => { if (state.framingControl) { state.framingControl = null; finishFramingGesture(); } }));
  $('center').addEventListener('click', () => { const item = current(); if (!item) return; item.t.panX = item.t.panY = 0; framingChanged(); });
  $('reset').addEventListener('click', () => { const item = current(); if (!item) return; Object.assign(item.t, { zoom: 1, panX: 0, panY: 0 }); framingChanged(); });
  $('undo').addEventListener('click', () => undoFraming());
  $('copy-image').addEventListener('click', copyCurrentImage);
  $('grid-toggle').addEventListener('click', () => { const on = $('guides').hidden; $('guides').hidden = !on; $('grid-toggle').setAttribute('aria-pressed', String(on)); });
  $('crosshair-toggle').addEventListener('click', () => { const on = $('center-crosshair').hasAttribute('hidden'); $('center-crosshair').toggleAttribute('hidden', !on); $('crosshair-toggle').setAttribute('aria-pressed', String(on)); });
  let drag = null;
  $('preview').addEventListener('pointerdown', e => { if (!current() || state.exporting || e.button !== 0) return; $('preview').focus(); $('preview').setPointerCapture(e.pointerId); drag = { x: e.clientX, y: e.clientY, panX: current().t.panX, panY: current().t.panY }; });
  $('preview').addEventListener('pointermove', e => {
    if (!drag || !current()) return; const item = current(); const g = C.geometry(item.width, item.height, item.t); const rect = $('preview').getBoundingClientRect();
    item.t.panX = g.excessX > .01 ? C.clamp(drag.panX + (e.clientX - drag.x) * item.t.w / rect.width / g.excessX, -1, 1) : 0;
    item.t.panY = g.excessY > .01 ? C.clamp(drag.panY + (e.clientY - drag.y) * item.t.h / rect.height / g.excessY, -1, 1) : 0;
    drawPreview(); $('pan-x').value = item.t.panX * 100; $('pan-y').value = item.t.panY * 100;
  });
  function endDrag() { if (drag) { drag = null; if (current()) framingChanged(); } }
  $('preview').addEventListener('pointerup', endDrag); $('preview').addEventListener('pointercancel', endDrag); $('preview').addEventListener('lostpointercapture', endDrag);
  $('preview').addEventListener('wheel', e => { if (!current() || state.exporting) return; e.preventDefault(); setZoom(current().t.zoom * 100 + (e.deltaY < 0 ? 2 : -2), 'wheel'); }, { passive: false });
  $('preview').addEventListener('keydown', e => {
    if (!current() || state.exporting || e.altKey || e.ctrlKey || e.metaKey || !['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight'].includes(e.key) || (!e.shiftKey && ['ArrowUp', 'ArrowDown'].includes(e.key))) return; e.preventDefault();
    const item = current(), g = C.geometry(item.width, item.height, item.t), step = e.shiftKey ? 10 : 1;
    if (e.key === 'ArrowLeft' && g.excessX) item.t.panX = C.clamp(item.t.panX - step / g.excessX, -1, 1);
    if (e.key === 'ArrowRight' && g.excessX) item.t.panX = C.clamp(item.t.panX + step / g.excessX, -1, 1);
    if (e.key === 'ArrowUp' && g.excessY) item.t.panY = C.clamp(item.t.panY - step / g.excessY, -1, 1);
    if (e.key === 'ArrowDown' && g.excessY) item.t.panY = C.clamp(item.t.panY + step / g.excessY, -1, 1); framingChanged('nudge');
  });
  const compare = value => { state.comparing = value; drawPreview(); };
  $('compare').addEventListener('pointerdown', e => { $('compare').setPointerCapture(e.pointerId); compare(true); });
  ['pointerup', 'pointercancel', 'lostpointercapture', 'blur'].forEach(event => $('compare').addEventListener(event, () => compare(false)));
  $('compare').addEventListener('keydown', e => { if (e.key === ' ' || e.key === 'Enter') { e.preventDefault(); compare(true); } });
  $('compare').addEventListener('keyup', () => compare(false));
  new ResizeObserver(drawPreview).observe($('stage'));
  function applyChosenPreset(items) {
    const p = allPresets().find(p => p.id === state.selectedPreset); if (!p || !items.length || state.exporting) return;
    items.forEach(i => applyPreset(i, p)); rememberFraming(items); render();
    toast(`Applied “${p.name}” to ${items.length} image${items.length === 1 ? '' : 's'}.`);
  }
  $('preset-apply-current').addEventListener('click', () => applyChosenPreset([current()].filter(Boolean)));
  $('preset-apply-selected').addEventListener('click', () => applyChosenPreset(selectedItems()));
  $('preset-apply').addEventListener('click', () => applyChosenPreset(state.items));
  $('preset-save').addEventListener('click', () => { $('preset-name').value = ''; showDialog('preset-dialog'); $('preset-name').focus(); });
  $('preset-confirm').addEventListener('click', () => {
    const item = current(), name = $('preset-name').value.trim(); if (!item || !name) return toast('Give your preset a name.', true);
    const p = { id: crypto.randomUUID(), name, t: { ...item.t } }; savedPresets.push(p); state.selectedPreset = p.id;
    const durable = persistPresets(); $('preset-dialog').close(); renderPresets(); if (durable) toast('Preset saved for next time.');
  });
  $('image-name').addEventListener('change', e => { const item = current(); if (!item) return; item.name = C.cleanName(e.target.value); e.target.value = item.name; $('active-title').textContent = item.name; renderGallery(); updateWiki(); });
  function renameCurrent() {
    const item = current(); if (!item || state.exporting) return;
    $('rename-current-name').value = item.name; $('rename-current-dialog').dataset.imageId = item.id;
    showDialog('rename-current-dialog'); $('rename-current-name').focus(); $('rename-current-name').select();
  }
  $('rename-current-form').addEventListener('submit', e => {
    e.preventDefault(); const item = state.items.find(i => i.id === $('rename-current-dialog').dataset.imageId);
    if (!item || !$('rename-current-name').value.trim()) return;
    item.name = C.cleanName($('rename-current-name').value); $('rename-current-dialog').close(); render(); $('preview').focus();
  });
  $('image-caption').addEventListener('input', e => { if (current()) { current().caption = e.target.value; updateWiki(); } });
  $('angle-caption').addEventListener('input', e => { if (current()) { current().angleCaption = e.target.value; updateWiki(); } });
  function children(id) { return state.items.filter(i => i.role === 'angle' && i.parent === id); }
  function makeAngle(item, parentId) {
    const parent = state.items.find(i => i.id === parentId && i.role === 'main' && i.id !== item.id);
    if (!parent) { toast('Add another main image to attach this angle to.', true); return false; }
    if (item.role === 'main' && children(item.id).length) { toast('This main image has attached angles. Reassign those angles first.', true); return false; }
    if (children(parentId).filter(i => i.id !== item.id).length >= 4) { toast('This main image already has four angles.', true); return false; }
    item.role = 'angle'; item.parent = parentId; return true;
  }
  $('image-role').addEventListener('change', e => {
    const item = current(); if (!item) return;
    if (e.target.value === 'angle') { const parent = state.items.find(i => i.id !== item.id && i.role === 'main' && children(i.id).length < 4); makeAngle(item, parent?.id); }
    else { if (e.target.value === 'exclude') children(item.id).forEach(i => { i.role = 'main'; i.parent = null; }); item.role = e.target.value; item.parent = null; }
    render();
  });
  $('image-parent').addEventListener('change', e => { if (current()) { makeAngle(current(), e.target.value); render(); } });
  $('attach-open').addEventListener('click', () => {
    const selected = selectedItems(); if (!selected.length || selected.length > 4) return toast('Select one to four images to use as extra angles.', true);
    if (selected.some(i => children(i.id).length)) return toast('A selected main image has attached angles. Reassign those angles first.', true);
    const candidates = state.items.filter(i => i.role === 'main' && !state.selected.has(i.id) && children(i.id).filter(a => !state.selected.has(a.id)).length + selected.length <= 4);
    if (!candidates.length) return toast('You need an unselected main image with enough free angle slots.', true);
    $('attach-parent').replaceChildren(...candidates.map(i => new Option(i.name, i.id))); $('attach-description').textContent = `Attach ${selected.length} selected image${selected.length === 1 ? '' : 's'} beneath a main gallery image.`; showDialog('attach-dialog');
  });
  $('attach-run').addEventListener('click', () => { const selected = selectedItems(); const parentId = $('attach-parent').value; if (!parentId) return; for (const i of selected) makeAngle(i, parentId); $('attach-dialog').close(); render(); toast('Angles attached. Open Wiki code to see your gallery.'); });
  function renamePreview() {
    const items = selectedItems(), start = Math.max(0, Math.floor(Number($('rename-start').value) || 0)), padding = Number($('rename-padding').value);
    const pattern = $('rename-pattern').value; const names = C.rename(items, pattern, start, padding);
    $('rename-preview').textContent = names.slice(0, 8).map((n, i) => `${String(i + 1).padStart(2, '0')}  ${n}`).join('\n') + (names.length > 8 ? `\n… and ${names.length - 8} more` : '');
    $('rename-run').disabled = !pattern.trim(); return names;
  }
  $('rename-open').addEventListener('click', () => { $('rename-description').textContent = `Rename ${state.selected.size} selected images. Original files stay untouched.`; renamePreview(); showDialog('rename-dialog'); });
  ['rename-pattern', 'rename-start', 'rename-padding'].forEach(id => $(id).addEventListener('input', renamePreview));
  $('rename-run').addEventListener('click', () => { if (!$('rename-pattern').value.trim()) return; const names = renamePreview(); selectedItems().forEach((i, n) => i.name = names[n]); $('rename-dialog').close(); render(); toast(`${names.length} image names updated.`); });
  function updateWiki() {
    const mains = state.items.filter(i => i.role === 'main').length, angles = state.items.filter(i => i.role === 'angle').length;
    $('wiki-stats').textContent = `${mains} MAIN IMAGE${mains === 1 ? '' : 'S'} · ${angles} EXTRA ANGLE${angles === 1 ? '' : 'S'}`;
    $('wiki-code').value = C.galleryCode(state.items, namesForWiki(), $('wiki-underscores').checked);
  }
  $('wiki-open').addEventListener('click', () => { updateWiki(); showDialog('wiki-dialog'); }); $('wiki-underscores').addEventListener('change', updateWiki);
  $('copy-wiki').addEventListener('click', async () => {
    try { await navigator.clipboard.writeText($('wiki-code').value); toast('Gallery code copied.'); }
    catch { $('wiki-code').focus(); $('wiki-code').select(); toast('Press Ctrl+C to copy the selected gallery code.'); }
  });
  const exportItems = () => $('export-scope').value === 'current' ? [current()].filter(Boolean) : $('export-scope').value === 'selected' ? selectedItems() : state.items;
  function updateExport() {
    const items = exportItems(), format = $('export-format').value;
    $('quality-label').hidden = format === 'png'; $('quality-value').textContent = $('export-quality').value + '%';
    const sizes = [...new Set(items.map(i => `${i.t.w} × ${i.t.h}`))];
    $('export-summary').textContent = `${items.length} image${items.length === 1 ? '' : 's'} · ${C.extension(format).toUpperCase()}\n${sizes.slice(0, 3).join(' / ')}${sizes.length > 3 ? ' / mixed sizes' : ''}`;
    const pickerAvailable = typeof window.showDirectoryPicker === 'function';
    const busy = state.exporting || state.choosingFolder;
    $('export-run').disabled = !items.length || busy || !pickerAvailable;
    $('choose-folder').disabled = busy || !pickerAvailable;
    $('export-dialog').querySelector('button.close').disabled = busy;
    $('folder-label').replaceChildren(document.createTextNode(state.folder ? state.folder.name : 'Choose an output folder'));
    const sub = document.createElement('span');
    sub.textContent = state.folder ? 'Click to choose a different folder' : 'Select a folder on your computer';
    $('folder-label').append(sub);
    $('folder-support').textContent = state.folderNotice || (pickerAvailable
      ? 'Your browser may ask for permission to save in this folder.'
      : 'Direct folder export needs desktop Chrome or Edge. Open this app there to choose an output folder.');
    updateWiki();
  }
  $('export-open').addEventListener('click', () => { updateExport(); $('export-progress').hidden = true; $('export-status').textContent = 'Original images are always preserved.'; showDialog('export-dialog'); });
  ['export-scope', 'export-format', 'export-quality'].forEach(id => $(id).addEventListener('input', updateExport));
  async function chooseFolder() {
    if (state.choosingFolder || typeof window.showDirectoryPicker !== 'function') return null;

    state.choosingFolder = true;
    state.folder = null;
    state.folderNotice = 'Choose a destination in the folder picker.';
    $('export-progress').hidden = true;
    $('export-status').textContent = '';
    updateExport();

    try {
      // A named picker remembers its last location and overrides the Pictures starting point.
      const folder = await window.showDirectoryPicker({ mode: 'readwrite', startIn: 'pictures' });
      state.folder = folder;
      state.folderNotice = 'Folder selected. Ready to export.';
      return folder;
    } catch (error) {
      if (error.name === 'SecurityError') {
        state.folderNotice = 'Open FrameForge directly in desktop Chrome or Edge to choose an export folder.';
      } else {
        state.folderNotice = 'No folder was confirmed. Open your destination, click Select Folder, and allow access if prompted.';
      }
      return null;
    } finally {
      state.choosingFolder = false;
      updateExport();
    }
  }
  $('choose-folder').addEventListener('click', chooseFolder);
  async function uniqueHandle(folder, requested, reserved) {
    const dot = requested.lastIndexOf('.'), base = requested.slice(0, dot), ext = requested.slice(dot); let name = requested, n = 2;
    while (true) {
      if (!reserved.has(name.toLowerCase().replace(/_/g, ' '))) {
        try { await folder.getFileHandle(name); }
        catch (e) {
          if (e.name !== 'NotFoundError' && e.name !== 'TypeMismatchError') throw e;
          if (e.name === 'NotFoundError') { const handle = await folder.getFileHandle(name, { create: true }); reserved.add(name.toLowerCase().replace(/_/g, ' ')); return { handle, name }; }
        }
      }
      name = `${base} (${n++})${ext}`;
    }
  }
  async function writeHandle(handle, blob) {
    const writer = await handle.createWritable();
    try { await writer.write(blob); await writer.close(); }
    catch (e) { try { await writer.abort(); } catch {} throw e; }
  }
  function imageBlob(item, format, quality) {
    return new Promise((resolve, reject) => {
      try {
        const canvas = document.createElement('canvas'); canvas.width = item.t.w; canvas.height = item.t.h;
        const ctx = canvas.getContext('2d'); if (!ctx) throw new Error('The browser could not allocate this canvas. Try smaller dimensions.');
        if (format === 'jpeg') { ctx.fillStyle = '#fff'; ctx.fillRect(0, 0, canvas.width, canvas.height); }
        // drawTo clears the canvas, so composite the JPEG background after drawing.
        drawTo(ctx, item, canvas.width, canvas.height);
        if (format === 'jpeg') { ctx.globalCompositeOperation = 'destination-over'; ctx.fillStyle = '#fff'; ctx.fillRect(0, 0, canvas.width, canvas.height); }
        canvas.toBlob(blob => {
          canvas.width = canvas.height = 1;
          if (!blob) reject(new Error('The browser could not encode this image. Try smaller dimensions.'));
          else if (blob.type !== `image/${format}`) reject(new Error(`This browser does not support ${format.toUpperCase()} export.`));
          else resolve(blob);
        }, `image/${format}`, quality);
      } catch (e) { reject(e); }
    });
  }
  async function copyCurrentImage() {
    const item = current(); if (!item || state.copying || state.exporting) return;
    if (!navigator.clipboard?.write || !window.ClipboardItem) return toast('Image copying needs desktop Chrome or Edge. You can still export to a folder.', true);
    const snapshot = { ...item, t: { ...item.t } };
    state.copying = true; updateCounts();
    try {
      // Start the clipboard write during the keyboard/click gesture; PNG encoding can finish asynchronously.
      const png = imageBlob(snapshot, 'png', 1);
      await navigator.clipboard.write([new ClipboardItem({ 'image/png': png })]);
      toast(`Copied “${snapshot.name}” at ${snapshot.t.w} × ${snapshot.t.h}.`);
    } catch (e) {
      toast(e.name === 'NotAllowedError' ? 'Clipboard access was blocked. Allow clipboard access, or use the Copy image button.' : 'Could not copy this image. Try again or export it to a folder.', true);
    } finally { state.copying = false; updateCounts(); }
  }
  $('export-run').addEventListener('click', async () => {
    if ($('export-run').disabled) return;
    const items = [...exportItems()]; if (!items.length) return;
    const format = $('export-format').value, quality = Number($('export-quality').value) / 100, names = C.outputNames(state.items, format), reserved = new Set();
    const includeWiki = $('export-wiki').checked; const galleryHasUnexported = includeWiki && state.items.some(i => i.role !== 'exclude' && !items.includes(i) && i.exported?.signature !== signature(i));
    if (galleryHasUnexported) return toast('To save complete gallery code, export all images or export the remaining gallery images first.', true);
    state.exporting = true;
    $('export-status').textContent = 'Preparing export…';
    $('export-progress').hidden = true;
    updateExport(); renderInspector(); updateCounts();
    $('export-dialog').querySelectorAll('select,input').forEach(el => el.disabled = true);
    let completed = 0;
    try {
      let folder = state.folder;
      if (folder) {
        try {
          if (folder.requestPermission && await folder.requestPermission({ mode: 'readwrite' }) !== 'granted') {
            throw new Error('Write access denied');
          }
        } catch {
          state.folder = null;
          state.folderNotice = 'Write access was denied. Choose a folder and allow access when prompted.';
          $('export-status').textContent = '';
          return;
        }
      } else {
        // The read/write picker already requests the permissions needed for a new folder.
        folder = await chooseFolder();
        if (!folder) return;
      }
      $('export-progress').hidden = false;
      $('export-progress').max = items.length;
      $('export-progress').value = 0;
      for (const item of items) {
        $('export-status').textContent = `Saving ${completed + 1} of ${items.length}…`;
        const blob = await imageBlob(item, format, quality);
        const { handle, name } = await uniqueHandle(folder, names.get(item.id), reserved); await writeHandle(handle, blob);
        item.exported = { name, signature: signature(item) }; completed++; $('export-progress').value = completed;
      }
      updateWiki();
      if (includeWiki) { const { handle } = await uniqueHandle(folder, 'gallery.txt', reserved); await writeHandle(handle, new Blob([$('wiki-code').value], { type: 'text/plain;charset=utf-8' })); }
      $('export-status').textContent = `Saved ${completed} images to ${folder.name}.`; toast(`Saved ${completed} new images${includeWiki ? ' and gallery code' : ''} to “${folder.name}”.`);
    } catch (e) {
      const message = e.message || 'The folder could not be written.';
      $('export-status').textContent = `${completed} of ${items.length} saved. ${message}`;
      if (e.name === 'NotAllowedError' || e.name === 'SecurityError') {
        state.folder = null;
        state.folderNotice = 'Write access was lost. Choose an export folder again.';
      }
      toast(`${completed} images saved. Export stopped: ${message}`, true);
    } finally {
      state.exporting = false;
      $('export-dialog').querySelectorAll('select,input').forEach(el => el.disabled = false);
      updateExport(); renderInspector(); updateCounts();
    }
  });
  $('export-dialog').addEventListener('cancel', e => { if (state.exporting || state.choosingFolder) e.preventDefault(); });
  $('shortcuts-open').addEventListener('click', () => showDialog('shortcuts-dialog'));
  document.querySelectorAll('[data-close]').forEach(b => b.addEventListener('click', () => $(b.dataset.close).close()));
  document.querySelectorAll('dialog').forEach(d => d.addEventListener('click', e => { if (e.target === d && !state.exporting && !state.choosingFolder) { const r = d.getBoundingClientRect(); if (e.clientX < r.left || e.clientX > r.right || e.clientY < r.top || e.clientY > r.bottom) d.close(); } }));
  window.addEventListener('beforeunload', e => { if (state.items.length) { e.preventDefault(); e.returnValue = ''; } });
  $('sample').addEventListener('click', async () => {
    const canvas = document.createElement('canvas'); canvas.width = 1920; canvas.height = 1080; const ctx = canvas.getContext('2d');
    const grad = ctx.createLinearGradient(0, 0, 0, 1080); grad.addColorStop(0, '#465e68'); grad.addColorStop(.55, '#acb9a7'); grad.addColorStop(1, '#dcad7a'); ctx.fillStyle = grad; ctx.fillRect(0, 0, 1920, 1080);
    ctx.fillStyle = '#d6e2ca'; ctx.beginPath(); ctx.arc(1420, 230, 76, 0, Math.PI * 2); ctx.fill();
    for (let layer = 0; layer < 3; layer++) {
      for (let j = 0; j < 11; j++) {
        const x = j * 204 - layer * 74, top = 280 + ((j * 97 + layer * 43) % 260) + layer * 120, w = 150 + (j % 3) * 20;
        ctx.fillStyle = ['#647f7b', '#42625e', '#284b48'][layer]; ctx.fillRect(x, top, w, 1080 - top);
        ctx.fillStyle = ['#8fa49a', '#78917d', '#658878'][layer]; ctx.beginPath(); ctx.moveTo(x, top); ctx.lineTo(x + 40, top - 28); ctx.lineTo(x + w + 40, top - 28); ctx.lineTo(x + w, top); ctx.fill();
        ctx.fillStyle = '#1c3b3e'; ctx.beginPath(); ctx.moveTo(x + w, top); ctx.lineTo(x + w + 40, top - 28); ctx.lineTo(x + w + 40, 1080); ctx.lineTo(x + w, 1080); ctx.fill();
        ctx.fillStyle = ['#c3c9a4', '#abc19b', '#92b09a'][layer]; for (let row = 0; row < 8; row++) for (let col = 0; col < 4; col++) ctx.fillRect(x + 15 + col * 32, top + 27 + row * 48, 12, 21);
      }
    }
    ctx.fillStyle = '#db9868'; ctx.beginPath(); ctx.moveTo(550, 1080); ctx.lineTo(940, 730); ctx.lineTo(1220, 730); ctx.lineTo(1540, 1080); ctx.fill();
    ctx.strokeStyle = '#f2c694'; ctx.lineWidth = 7; ctx.beginPath(); ctx.moveTo(590, 1080); ctx.lineTo(955, 754); ctx.lineTo(1200, 754); ctx.lineTo(1490, 1080); ctx.stroke();
    ctx.fillStyle = '#121b20dc'; ctx.fillRect(18, 16, 220, 48); ctx.fillRect(18, 990, 350, 65); ctx.fillRect(1490, 990, 410, 65);
    ctx.font = '20px Segoe UI'; ctx.fillStyle = '#d8e1d6'; ctx.fillText('☰   SAMPLE GAME HUD', 34, 48); ctx.fillText('HEALTH   ━━━━━━━━━', 34, 1030); ctx.fillText('FRAMEFORGE SAMPLE · 1920 × 1080', 1510, 1030);
    canvas.toBlob(blob => importFiles([new File([blob], 'Rooftops - Sample.png', { type: 'image/png' })]), 'image/png');
  });
  render();
})();
