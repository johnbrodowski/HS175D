package w0;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class i extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f12554b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(l0.h.f8881a);

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        messageDigest.update(f12554b);
    }

    @Override // w0.f
    protected Bitmap c(p0.d dVar, Bitmap bitmap, int i7, int i8) {
        return q.c(dVar, bitmap, i7, i8);
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        return obj instanceof i;
    }

    @Override // l0.h
    public int hashCode() {
        return -670243078;
    }
}
