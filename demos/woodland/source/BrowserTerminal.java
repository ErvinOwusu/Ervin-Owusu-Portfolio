import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Browser I/O adapter. The original project classes are compiled unchanged. */
public final class BrowserTerminal {
    private static native String readLine();
    private static native void writeText(String text);
    private static native void finished(boolean failed);

    public static void main(String[] args) throws Exception {
        System.setIn(new InputStream() {
            private byte[] line = new byte[0];
            private int position;

            private boolean fill() {
                if (position < line.length) return true;
                String value = readLine();
                if (value == null) return false;
                line = (value + "\n").getBytes(StandardCharsets.UTF_8);
                position = 0;
                return true;
            }

            @Override public int read() {
                return fill() ? line[position++] & 0xff : -1;
            }

            // Return a submitted line immediately; don't block Scanner waiting
            // to fill its entire buffer with additional user input.
            @Override public int read(byte[] target, int offset, int length) {
                if (length == 0) return 0;
                if (!fill()) return -1;
                int count = Math.min(length, line.length - position);
                System.arraycopy(line, position, target, offset, count);
                position += count;
                return count;
            }
        });
        PrintStream terminal = new PrintStream(new OutputStream() {
            private final ByteArrayOutputStream pending = new ByteArrayOutputStream();
            @Override public void write(int value) {
                pending.write(value);
            }
            @Override public void write(byte[] bytes, int offset, int length) {
                pending.write(bytes, offset, length);
            }
            @Override public void flush() {
                if (pending.size() == 0) return;
                writeText(new String(pending.toByteArray(), StandardCharsets.UTF_8));
                pending.reset();
            }
        }, true, "UTF-8");
        System.setOut(terminal);
        System.setErr(terminal);
        boolean failed = false;
        try {
            Tester.main(args);
        } catch (Throwable error) {
            failed = true;
            // Report an original-program error without exposing a Java stack trace
            // in the portfolio. Restart creates a fresh browser JVM.
            System.err.println("\n" + error.getClass().getSimpleName());
        } finally {
            terminal.flush();
            finished(failed);
        }
    }
}
