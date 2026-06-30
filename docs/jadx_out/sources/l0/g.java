package l0;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import l0.f;
import w0.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static int a(List list, InputStream inputStream, p0.b bVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new o(inputStream, bVar);
        }
        inputStream.mark(5242880);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                int iB = ((f) it.next()).b(inputStream, bVar);
                if (iB != -1) {
                    return iB;
                }
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    public static f.a b(List list, InputStream inputStream, p0.b bVar) throws IOException {
        if (inputStream == null) {
            return f.a.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new o(inputStream, bVar);
        }
        inputStream.mark(5242880);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                f.a aVarC = ((f) it.next()).c(inputStream);
                if (aVarC != f.a.UNKNOWN) {
                    return aVarC;
                }
            } finally {
                inputStream.reset();
            }
        }
        return f.a.UNKNOWN;
    }

    public static f.a c(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return f.a.UNKNOWN;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f.a aVarA = ((f) it.next()).a(byteBuffer);
            if (aVarA != f.a.UNKNOWN) {
                return aVarA;
            }
        }
        return f.a.UNKNOWN;
    }
}
