document.addEventListener('DOMContentLoaded', () => {
    const year = document.getElementById('year');
    if (year) year.textContent = new Date().getFullYear();

    const themeButtons = [...document.querySelectorAll('[data-theme-choice]')];
    function setTheme(theme, save = true) {
        theme = theme === 'light' ? 'light' : 'dark';
        document.documentElement.dataset.theme = theme;
        document.querySelector('meta[name="theme-color"]')?.setAttribute('content', theme === 'light' ? '#eef1f5' : '#171717');
        for (const button of themeButtons) button.setAttribute('aria-pressed', String(button.dataset.themeChoice === theme));
        if (save) { try { localStorage.setItem('ervin-portfolio-theme', theme); } catch {} }
    }
    for (const button of themeButtons) button.addEventListener('click', () => setTheme(button.dataset.themeChoice));
    setTheme(document.documentElement.dataset.theme, false);
    window.addEventListener('storage', event => {
        if (event.key === 'ervin-portfolio-theme') setTheme(event.newValue, false);
    });

    const email = 'ejowusu486@gmail.com';
    async function copyEmail() {
        let copied = false;
        try { await navigator.clipboard.writeText(email); copied = true; } catch {
            const previous = document.activeElement, field = document.createElement('textarea');
            field.value = email; field.setAttribute('readonly', '');
            field.style.cssText = 'position:fixed;left:-9999px;top:0';
            document.body.append(field); field.select();
            try { copied = document.execCommand('copy'); } catch {}
            field.remove(); previous?.focus();
        }
        for (const status of document.querySelectorAll('.copy-status')) status.textContent = copied ? 'Email address copied.' : 'Copy this address: ' + email;
    }
    for (const button of document.querySelectorAll('[data-copy-email]')) button.addEventListener('click', copyEmail);

    const links = [...document.querySelectorAll('.site-nav a')];
    const sections = links.map(link => document.querySelector(link.getAttribute('href'))).filter(Boolean);
    let scheduled = false;
    const updateNavigation = () => {
        const atBottom = window.scrollY + window.innerHeight >= document.documentElement.scrollHeight - 8;
        const active = atBottom ? sections.at(-1) : sections.reduce((current, section) => section.getBoundingClientRect().top <= 120 ? section : current, sections[0]);
        for (const link of links) {
            if (link.getAttribute('href') === `#${active?.id}`) link.setAttribute('aria-current', 'location');
            else link.removeAttribute('aria-current');
        }
        scheduled = false;
    };
    window.addEventListener('scroll', () => {
        if (!scheduled) { scheduled = true; requestAnimationFrame(updateNavigation); }
    }, {passive: true});
    window.addEventListener('resize', updateNavigation);
    updateNavigation();

    const viewer = document.getElementById('screenshot-viewer');
    if (viewer) {
        const image = document.getElementById('screenshot-image');
        const title = document.getElementById('screenshot-title');
        const original = document.getElementById('screenshot-original');
        const count = document.getElementById('screenshot-count');
        const stage = viewer.querySelector('.screenshot-stage');
        const previous = viewer.querySelector('[data-image-prev]');
        const next = viewer.querySelector('[data-image-next]');
        const zoom = viewer.querySelector('[data-image-zoom]');
        let gallery = [], index = 0, opener;
        function showImage(position) {
            index = Math.max(0, Math.min(position, gallery.length - 1));
            const selected = gallery[index];
            image.src = selected.dataset.screenshot;
            image.alt = selected.dataset.caption;
            title.textContent = selected.dataset.caption;
            original.href = selected.dataset.screenshot;
            count.textContent = `${index + 1} of ${gallery.length}`;
            previous.disabled = index === 0;
            next.disabled = index === gallery.length - 1;
            stage.classList.remove('is-zoomed');
            stage.scrollTop = stage.scrollLeft = 0;
            zoom.textContent = 'View at 100%';
            zoom.setAttribute('aria-pressed', 'false');
        }
        for (const button of document.querySelectorAll('[data-screenshot]')) {
            button.addEventListener('click', () => {
                opener = button;
                gallery = [...button.closest('[data-gallery]').querySelectorAll('[data-screenshot]')];
                showImage(gallery.indexOf(button));
                viewer.showModal();
                document.body.classList.add('screenshot-open');
                viewer.querySelector('[data-image-close]').focus();
            });
        }
        previous.addEventListener('click', () => showImage(index - 1));
        next.addEventListener('click', () => showImage(index + 1));
        zoom.addEventListener('click', () => {
            const zoomed = stage.classList.toggle('is-zoomed');
            zoom.textContent = zoomed ? 'Fit image' : 'View at 100%';
            zoom.setAttribute('aria-pressed', String(zoomed));
            stage.scrollTop = stage.scrollLeft = 0;
        });
        viewer.querySelector('[data-image-close]').addEventListener('click', () => viewer.close());
        viewer.addEventListener('keydown', event => {
            if (stage.classList.contains('is-zoomed')) return;
            if (event.key === 'ArrowLeft') { event.preventDefault(); showImage(index - 1); }
            if (event.key === 'ArrowRight') { event.preventDefault(); showImage(index + 1); }
        });
        viewer.addEventListener('click', event => {
            if (event.target !== viewer) return;
            const bounds = viewer.getBoundingClientRect();
            if (event.clientX < bounds.left || event.clientX > bounds.right || event.clientY < bounds.top || event.clientY > bounds.bottom) viewer.close();
        });
        viewer.addEventListener('close', () => {
            document.body.classList.remove('screenshot-open');
            image.removeAttribute('src');
            opener?.focus();
        });
    }
});
