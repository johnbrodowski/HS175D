package d7;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public class i implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7697a = 1179403647;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FileChannel f7698b;

    public i(File file) {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("File is null or does not exist");
        }
        this.f7698b = new FileInputStream(file).getChannel();
    }

    private long a(d dVar, long j7, long j8) {
        for (long j9 = 0; j9 < j7; j9++) {
            e eVarB = dVar.b(j9);
            if (eVarB.f7690a == 1) {
                long j10 = eVarB.f7692c;
                if (j10 <= j8 && j8 <= eVarB.f7693d + j10) {
                    return (j8 - j10) + eVarB.f7691b;
                }
            }
        }
        throw new IllegalStateException("Could not map vma to file offset!");
    }

    public d b() throws IOException {
        this.f7698b.position(0L);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        if (i(byteBufferAllocate, 0L) != 1179403647) {
            throw new IllegalArgumentException("Invalid ELF Magic!");
        }
        short sE = e(byteBufferAllocate, 4L);
        boolean z7 = e(byteBufferAllocate, 5L) == 2;
        if (sE == 1) {
            return new g(z7, this);
        }
        if (sE == 2) {
            return new h(z7, this);
        }
        throw new IllegalStateException("Invalid class type!");
    }

    public List c() throws IOException {
        long j7;
        c cVarA;
        this.f7698b.position(0L);
        ArrayList arrayList = new ArrayList();
        d dVarB = b();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(dVarB.f7681a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j8 = dVarB.f7686f;
        int i7 = 0;
        if (j8 == WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            j8 = dVarB.c(0).f7694a;
        }
        long j9 = 0;
        while (true) {
            if (j9 >= j8) {
                j7 = 0;
                break;
            }
            e eVarB = dVarB.b(j9);
            if (eVarB.f7690a == 2) {
                j7 = eVarB.f7691b;
                break;
            }
            j9++;
        }
        if (j7 == 0) {
            return Collections.unmodifiableList(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        long j10 = 0;
        do {
            cVarA = dVarB.a(j7, i7);
            long j11 = cVarA.f7679a;
            if (j11 == 1) {
                arrayList2.add(Long.valueOf(cVarA.f7680b));
            } else if (j11 == 5) {
                j10 = cVarA.f7680b;
            }
            i7++;
        } while (cVarA.f7679a != 0);
        if (j10 == 0) {
            throw new IllegalStateException("String table offset not found!");
        }
        long jA = a(dVarB, j8, j10);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(h(byteBufferAllocate, ((Long) it.next()).longValue() + jA));
        }
        return arrayList;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7698b.close();
    }

    protected void d(ByteBuffer byteBuffer, long j7, int i7) throws IOException {
        byteBuffer.position(0);
        byteBuffer.limit(i7);
        long j8 = 0;
        while (j8 < i7) {
            int i8 = this.f7698b.read(byteBuffer, j7 + j8);
            if (i8 == -1) {
                throw new EOFException();
            }
            j8 += (long) i8;
        }
        byteBuffer.position(0);
    }

    protected short e(ByteBuffer byteBuffer, long j7) throws IOException {
        d(byteBuffer, j7, 1);
        return (short) (byteBuffer.get() & 255);
    }

    protected int f(ByteBuffer byteBuffer, long j7) throws IOException {
        d(byteBuffer, j7, 2);
        return byteBuffer.getShort() & 65535;
    }

    protected long g(ByteBuffer byteBuffer, long j7) throws IOException {
        d(byteBuffer, j7, 8);
        return byteBuffer.getLong();
    }

    protected String h(ByteBuffer byteBuffer, long j7) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j8 = 1 + j7;
            short sE = e(byteBuffer, j7);
            if (sE == 0) {
                return sb.toString();
            }
            sb.append((char) sE);
            j7 = j8;
        }
    }

    protected long i(ByteBuffer byteBuffer, long j7) throws IOException {
        d(byteBuffer, j7, 4);
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }
}
