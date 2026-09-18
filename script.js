document.addEventListener('DOMContentLoaded', () => {
    const header = document.querySelector('.site-header');
    const nav = document.querySelector('.site-nav');
    const navToggle = document.querySelector('.nav-toggle');
    const navLinks = [...document.querySelectorAll('.site-nav a[href^="#"]')];
    const sections = [...document.querySelectorAll('main section[id]')];
    const year = document.querySelector('#year');
    const revealItems = [...document.querySelectorAll(
        '.intro-main, .compact-card, .experience-card, .additional-card, .project-card, .skill-group, .contact-grid'
    )];

    if (year) year.textContent = new Date().getFullYear();

    const closeNav = () => {
        if (!nav || !navToggle) return;
        nav.classList.remove('open');
        navToggle.setAttribute('aria-expanded', 'false');
        document.body.classList.remove('nav-open');
    };

    if (nav && navToggle) {
        navToggle.addEventListener('click', () => {
            const open = nav.classList.toggle('open');
            navToggle.setAttribute('aria-expanded', String(open));
            document.body.classList.toggle('nav-open', open);
        });

        navLinks.forEach(link => link.addEventListener('click', closeNav));

        window.addEventListener('resize', () => {
            if (window.innerWidth > 760) closeNav();
        });
    }

    // Navigation also opens a section that a visitor previously collapsed.
    const openLinkedSection = hash => {
        const section = sections.find(item => `#${item.id}` === hash);
        const disclosure = section?.querySelector(':scope > details');
        if (disclosure) disclosure.open = true;
    };
    navLinks.forEach(link => link.addEventListener('click', () => {
        openLinkedSection(link.getAttribute('href'));
    }));
    window.addEventListener('hashchange', () => openLinkedSection(window.location.hash));
    openLinkedSection(window.location.hash);

    const updateHeader = () => {
        if (header) header.classList.toggle('scrolled', window.scrollY > 8);
    };
    updateHeader();
    window.addEventListener('scroll', updateHeader, { passive: true });

    revealItems.forEach(item => item.classList.add('reveal'));

    if ('IntersectionObserver' in window) {
        const revealObserver = new IntersectionObserver(entries => {
            entries.forEach(entry => {
                if (!entry.isIntersecting) return;
                entry.target.classList.add('visible');
                revealObserver.unobserve(entry.target);
            });
        }, { threshold: 0.08, rootMargin: '0px 0px -24px 0px' });

        revealItems.forEach((item, index) => {
            item.style.transitionDelay = `${Math.min(index % 4, 3) * 35}ms`;
            revealObserver.observe(item);
        });

        const sectionObserver = new IntersectionObserver(entries => {
            entries.forEach(entry => {
                if (!entry.isIntersecting) return;
                navLinks.forEach(link => {
                    link.classList.toggle('active', link.getAttribute('href') === `#${entry.target.id}`);
                });
            });
        }, { rootMargin: '-30% 0px -60% 0px' });

        sections.forEach(section => sectionObserver.observe(section));
    } else {
        revealItems.forEach(item => item.classList.add('visible'));
    }
});
