# Woodland Java demo

This demo runs Ervin Owusu's original Java program in the browser using CheerpJ 4.3 (Java 8). It is not a JavaScript recreation.

Source: https://github.com/ErvinOwusu/Woodland-End-of-Year-Project

Pinned source commit: `78433ab23c61a8d32d9875877a4d99450ea5773d`

`source/Tester.java`, `Game.java`, `Index.java`, `Classes.java`, and `Subjects.java` are unchanged copies from that commit. `BrowserTerminal.java` connects standard input/output to the web terminal. The bundled JAR was compiled from these sources, rather than using the repository's old `.class` files. The program's existing behavior and input restrictions are preserved. Invalid numeric input can stop the original program; Restart begins a fresh session.

## Hosting

Keep this folder, `woodland-demo.js`, `woodland-demo.css`, and the updated portfolio `index.html` together. The Java runtime is fetched from `https://cjrtnc.leaningtech.com/4.3/loader.js` only after clicking Try it. No Java installation, login, backend, or API key is required for visitors. Inputs stay in the browser's session. Closing or restarting the terminal discards the session.

Serve the site over HTTP or HTTPS, including GitHub Pages or a local web server. Opening the HTML directly through a `file://` URL is not supported by CheerpJ. The first launch requires an internet connection and can be slower while the runtime downloads; subsequent loads can use the browser cache.

CheerpJ community licensing covers personal projects: https://cheerpj.com/docs/licensing. The runtime is loaded from its official CDN, not redistributed in this repository.

## Rebuild

The compiled `woodland.jar` is included, so rebuilding is only needed after Java changes. With a JDK installed, run in PowerShell:

```powershell
./build.ps1 -JdkBin 'C:\Program Files\Java\jdk-21\bin'
```

## Verification

The Java sources compiled with `--release 8` and UTF-8. Local integration checks exercised the production stream adapter with console substitutes for the three browser callbacks: catalog navigation, schedule output, flashcard input, grade average, quadratic calculation, arcade menu, and invalid numeric input. JavaScript checks covered input/output, Unicode, literal text rendering, hosted subdirectory paths, completion, and failed runtime download.

A browser smoke test remains necessary: the available computer-use tool stopped because it could not verify the browser URL. The checks above do not verify CheerpJ execution or the rendered layout. On a hosted preview, click Try it, enter `1`, `a`, then `e` to list English courses; test Restart and Close, including Escape while typing.
