(() => {
    const trigger = document.querySelector('[data-woodland-demo]');
    const dialog = document.getElementById('woodland-demo');
    const host = document.getElementById('woodland-frame');
    if (!trigger || !dialog || !host) return;

    function launch() {
        const frame = document.createElement('iframe');
        frame.title = 'Course Catalog & Tools Suite interactive terminal';
        frame.src = new URL('demos/woodland/index.html', document.baseURI).href;
        host.replaceChildren(frame);
    }

    trigger.addEventListener('click', event => {
        event.preventDefault();
        dialog.showModal();
        document.body.classList.add('demo-open');
        launch();
    });
    dialog.querySelector('[data-demo-restart]').addEventListener('click', launch);
    dialog.querySelector('[data-demo-close]').addEventListener('click', () => dialog.close());
    dialog.addEventListener('close', () => {
        host.replaceChildren(); // Unload the JVM and discard the session.
        document.body.classList.remove('demo-open');
        trigger.focus();
    });
    window.addEventListener('message', event => {
        const frame = host.querySelector('iframe');
        if (event.origin === window.location.origin && event.source === frame?.contentWindow && event.data?.type === 'woodland-close') dialog.close();
    });
})();
