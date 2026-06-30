package j1;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReference f8577a = new AtomicReference();

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f8580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f8581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final byte[] f8582c;

        public b(byte[] bArr, int i7, int i8) {
            this.f8582c = bArr;
            this.f8580a = i7;
            this.f8581b = i8;
        }
    }

    public static ByteBuffer a(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                channel = randomAccessFile.getChannel();
                MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, file.length()).load();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return mappedByteBufferLoad;
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    private static b b(ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new b(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    public static byte[] c(ByteBuffer byteBuffer) {
        b bVarB = b(byteBuffer);
        if (bVarB != null && bVarB.f8580a == 0 && bVarB.f8581b == bVarB.f8582c.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        byteBufferAsReadOnlyBuffer.position(0);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    public static void d(ByteBuffer byteBuffer, File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                channel.write(byteBuffer);
                channel.force(false);
                channel.close();
                randomAccessFile.close();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    public static InputStream e(ByteBuffer byteBuffer) {
        return new C0077a(byteBuffer);
    }

    /* JADX INFO: renamed from: j1.a$a, reason: collision with other inner class name */
    private static class C0077a extends InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f8578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8579b = -1;

        public C0077a(ByteBuffer byteBuffer) {
            this.f8578a = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f8578a.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i7) {
            this.f8579b = this.f8578a.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f8578a.hasRemaining()) {
                return this.f8578a.get();
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            int i7 = this.f8579b;
            if (i7 == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.f8578a.position(i7);
        }

        @Override // java.io.InputStream
        public long skip(long j7) {
            if (!this.f8578a.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j7, available());
            ByteBuffer byteBuffer = this.f8578a;
            byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
            return jMin;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i7, int i8) {
            if (!this.f8578a.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i8, available());
            this.f8578a.get(bArr, i7, iMin);
            return iMin;
        }
    }
}
