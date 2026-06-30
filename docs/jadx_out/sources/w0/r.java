package w0;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import l0.i;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class r implements l0.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0.i f12600c = l0.i.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.TargetFrame", -1L, new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0.i f12601d = l0.i.a("com.bumptech.glide.load.resource.bitmap.VideoBitmapDecode.FrameOption", null, new b());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f12602e = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0.d f12603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f12604b;

    static class a implements i.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f12605a = ByteBuffer.allocate(8);

        a() {
        }

        @Override // l0.i.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Long l7, MessageDigest messageDigest) {
            messageDigest.update(bArr);
            synchronized (this.f12605a) {
                this.f12605a.position(0);
                messageDigest.update(this.f12605a.putLong(l7.longValue()).array());
            }
        }
    }

    static class b implements i.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f12606a = ByteBuffer.allocate(4);

        b() {
        }

        @Override // l0.i.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr, Integer num, MessageDigest messageDigest) {
            if (num == null) {
                return;
            }
            messageDigest.update(bArr);
            synchronized (this.f12606a) {
                this.f12606a.position(0);
                messageDigest.update(this.f12606a.putInt(num.intValue()).array());
            }
        }
    }

    static class c {
        c() {
        }

        public MediaMetadataRetriever a() {
            return new MediaMetadataRetriever();
        }
    }

    public r(p0.d dVar) {
        this(dVar, f12602e);
    }

    @Override // l0.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s a(ParcelFileDescriptor parcelFileDescriptor, int i7, int i8, l0.j jVar) throws IOException {
        long jLongValue = ((Long) jVar.c(f12600c)).longValue();
        if (jLongValue < 0 && jLongValue != -1) {
            throw new IllegalArgumentException("Requested frame must be non-negative, or DEFAULT_FRAME, given: " + jLongValue);
        }
        Integer num = (Integer) jVar.c(f12601d);
        MediaMetadataRetriever mediaMetadataRetrieverA = this.f12604b.a();
        try {
            mediaMetadataRetrieverA.setDataSource(parcelFileDescriptor.getFileDescriptor());
            Bitmap frameAtTime = jLongValue == -1 ? mediaMetadataRetrieverA.getFrameAtTime() : num == null ? mediaMetadataRetrieverA.getFrameAtTime(jLongValue) : mediaMetadataRetrieverA.getFrameAtTime(jLongValue, num.intValue());
            mediaMetadataRetrieverA.release();
            parcelFileDescriptor.close();
            return e.e(frameAtTime, this.f12603a);
        } catch (Throwable th) {
            mediaMetadataRetrieverA.release();
            throw th;
        }
    }

    @Override // l0.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ParcelFileDescriptor parcelFileDescriptor, l0.j jVar) throws IOException {
        MediaMetadataRetriever mediaMetadataRetrieverA = this.f12604b.a();
        try {
            mediaMetadataRetrieverA.setDataSource(parcelFileDescriptor.getFileDescriptor());
            mediaMetadataRetrieverA.release();
            return true;
        } catch (RuntimeException unused) {
            mediaMetadataRetrieverA.release();
            return false;
        } catch (Throwable th) {
            mediaMetadataRetrieverA.release();
            throw th;
        }
    }

    r(p0.d dVar, c cVar) {
        this.f12603a = dVar;
        this.f12604b = cVar;
    }
}
