(() => {
    let theme = 'dark';
    try { if (localStorage.getItem('ervin-portfolio-theme') === 'light') theme = 'light'; } catch {}
    document.documentElement.dataset.theme = theme;
    document.querySelector('meta[name="theme-color"]')?.setAttribute('content', theme === 'light' ? '#eef1f5' : '#171717');
})();
