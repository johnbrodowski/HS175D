package n;

import f0.e0;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.util.zip.InflaterInputStream;
import n.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final byte[] f9146a = new byte[32000];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final byte[] f9147b = new byte[32000];

        /* JADX WARN: Not initialized variable reg: 1, insn: 0x0059: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:90), block:B:16:0x0059 */
        public static j a(m.a aVar) throws Throwable {
            Exception e8;
            Closeable closeable;
            Closeable closeable2 = null;
            try {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new InflaterInputStream(new BufferedInputStream(aVar.m())));
                    try {
                        j jVar = new j(dataInputStream.readInt(), dataInputStream.readInt(), j.c.b(dataInputStream.readInt()));
                        ByteBuffer byteBufferM = jVar.m();
                        byteBufferM.position(0);
                        byteBufferM.limit(byteBufferM.capacity());
                        synchronized (f9147b) {
                            while (true) {
                                try {
                                    byte[] bArr = f9147b;
                                    int i7 = dataInputStream.read(bArr);
                                    if (i7 > 0) {
                                        byteBufferM.put(bArr, 0, i7);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        byteBufferM.position(0);
                        byteBufferM.limit(byteBufferM.capacity());
                        e0.a(dataInputStream);
                        return jVar;
                    } catch (Exception e9) {
                        e8 = e9;
                        throw new f0.j("Couldn't read Pixmap from file '" + aVar + "'", e8);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable2 = closeable;
                    e0.a(closeable2);
                    throw th;
                }
            } catch (Exception e10) {
                e8 = e10;
            } catch (Throwable th3) {
                th = th3;
                e0.a(closeable2);
                throw th;
            }
        }
    }

    public static j a(m.a aVar) {
        return a.a(aVar);
    }
}
