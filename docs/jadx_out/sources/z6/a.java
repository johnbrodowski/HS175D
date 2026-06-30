package z6;

import java.io.BufferedReader;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class a extends BufferedReader {
    public a(Reader reader) {
        super(reader);
    }

    @Override // java.io.BufferedReader
    public String readLine() {
        StringBuilder sb = new StringBuilder();
        synchronized (((BufferedReader) this).lock) {
            boolean z7 = false;
            while (true) {
                try {
                    int i7 = read();
                    if (i7 == -1) {
                        String string = sb.toString();
                        if (string.length() == 0) {
                            return null;
                        }
                        return string;
                    }
                    if (z7 && i7 == 10) {
                        return sb.substring(0, sb.length() - 1);
                    }
                    z7 = i7 == 13;
                    sb.append((char) i7);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
