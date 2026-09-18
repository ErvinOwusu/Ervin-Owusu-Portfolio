(() => {
    'use strict';
    const output = document.getElementById('output');
    const input = document.getElementById('input');
    const send = document.getElementById('send');
    const status = document.getElementById('status');
    const form = document.getElementById('input-form');
    let resolveInput = null;
    let transcript = '';
    let queuedOutput = '';
    let renderFrame = null;
    let finished = false;
    let startupTimer;

    function render() {
        if (renderFrame !== null) cancelAnimationFrame(renderFrame);
        renderFrame = null;
        if (!queuedOutput) return;
        const following = output.scrollTop + output.clientHeight >= output.scrollHeight - 40;
        // The desktop program prints many invisible lines to clear its screen.
        // Keep a compact, scrollable transcript without changing any words.
        transcript = (transcript + queuedOutput).replace(/\u200b/g, '').replace(/\n{4,}/g, '\n\n\n');
        if (transcript.length > 100000) transcript = transcript.slice(transcript.indexOf('\n', transcript.length - 90000) + 1);
        queuedOutput = '';
        output.textContent = transcript;
        if (following) output.scrollTop = output.scrollHeight;
    }

    function append(text) {
        queuedOutput += text;
        if (renderFrame === null) renderFrame = requestAnimationFrame(render);
    }

    function end(failed) {
        clearTimeout(startupTimer);
        finished = true;
        resolveInput = null;
        input.disabled = send.disabled = true;
        input.placeholder = 'Use Restart to begin again.';
        render();
        status.textContent = failed
            ? 'The program stopped after an error. Use Restart to try again; follow the requested input format.'
            : 'Program finished. Use Restart to begin again.';
    }

    form.addEventListener('submit', event => {
        event.preventDefault();
        if (!resolveInput || finished) return;
        const value = input.value;
        const resume = resolveInput;
        resolveInput = null;
        input.value = '';
        input.disabled = send.disabled = true;
        status.textContent = 'Running…';
        append('> ' + value + '\n');
        render();
        output.scrollTop = output.scrollHeight;
        resume(value);
    });

    document.addEventListener('keydown', event => {
        if (event.key === 'Escape' && window.parent !== window) {
            window.parent.postMessage({ type: 'woodland-close' }, window.location.origin);
        }
    });

    async function start() {
        if (!['http:', 'https:'].includes(window.location.protocol)) {
            throw new Error('Serve this page over HTTP or HTTPS.');
        }
        startupTimer = setTimeout(() => {
            status.textContent = 'Still loading… If this continues, use Restart or check your connection.';
        }, 30000);
        await new Promise((resolve, reject) => {
            const loader = document.createElement('script');
            const timeout = setTimeout(() => reject(new Error('Runtime download timed out.')), 60000);
            loader.src = 'https://cjrtnc.leaningtech.com/4.3/loader.js';
            loader.onload = () => { clearTimeout(timeout); resolve(); };
            loader.onerror = () => { clearTimeout(timeout); reject(new Error('Runtime download failed.')); };
            document.head.append(loader);
        });
        await cheerpjInit({
            version: 8,
            status: 'none',
            natives: {
                async Java_BrowserTerminal_readLine() {
                    clearTimeout(startupTimer);
                    render();
                    input.disabled = send.disabled = false;
                    input.placeholder = 'Type your answer and press Enter';
                    status.textContent = 'Ready — enter a response below.';
                    input.focus();
                    return new Promise(resolve => { resolveInput = resolve; });
                },
                async Java_BrowserTerminal_writeText(lib, text) { append(text); },
                async Java_BrowserTerminal_finished(lib, failed) { end(failed); }
            }
        });
        const jarPath = '/app' + new URL('woodland.jar', window.location.href).pathname;
        const code = await cheerpjRunMain('BrowserTerminal', jarPath);
        if (!finished) end(code !== 0);
    }

    start().catch(error => {
        end(true);
        status.textContent = 'Unable to start the demo. Check your connection and use Restart, or view the project on GitHub.';
        console.error('Woodland demo:', error);
    });
})();
