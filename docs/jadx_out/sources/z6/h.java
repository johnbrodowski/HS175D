package z6;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static void a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final long b(InputStream inputStream, OutputStream outputStream, int i7, long j7, d dVar, boolean z7) throws c {
        long j8;
        byte[] bArr = new byte[i7];
        long j9 = 0;
        while (true) {
            try {
                int i8 = inputStream.read(bArr);
                if (i8 == -1) {
                    break;
                }
                if (i8 == 0) {
                    int i9 = inputStream.read();
                    if (i9 < 0) {
                        break;
                    }
                    outputStream.write(i9);
                    if (z7) {
                        outputStream.flush();
                    }
                    j8 = j9 + 1;
                    if (dVar != null) {
                        try {
                            dVar.a(j8, 1, j7);
                        } catch (IOException e8) {
                            e = e8;
                            j9 = j8;
                            throw new c("IOException caught while copying.", j9, e);
                        }
                    } else {
                        continue;
                    }
                } else {
                    outputStream.write(bArr, 0, i8);
                    if (z7) {
                        outputStream.flush();
                    }
                    j8 = j9 + ((long) i8);
                    if (dVar != null) {
                        dVar.a(j8, i8, j7);
                    }
                }
                j9 = j8;
            } catch (IOException e9) {
                e = e9;
            }
        }
        return j9;
    }
}
