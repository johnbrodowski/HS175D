package b1;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f219b;

    public a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // b1.d
    public s a(s sVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) sVar.get()).compress(this.f218a, this.f219b, byteArrayOutputStream);
        sVar.recycle();
        return new x0.b(byteArrayOutputStream.toByteArray());
    }

    public a(Bitmap.CompressFormat compressFormat, int i7) {
        this.f218a = compressFormat;
        this.f219b = i7;
    }
}
