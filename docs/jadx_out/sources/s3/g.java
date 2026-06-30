package s3;

import android.graphics.Bitmap;
import c3.a;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static Vector a(Bitmap bitmap, int i7, int i8) {
        c3.a aVar = new c3.a();
        aVar.j("\r\n");
        aVar.g(i7, i8);
        aVar.d(1);
        aVar.c(a.b.FORWARD, a.c.NORMAL);
        aVar.f(0, 0);
        aVar.b(a.EnumC0008a.DNESITY10);
        aVar.i(a.d.ON);
        aVar.a();
        aVar.k(0, 2, bitmap.getWidth(), bitmap);
        aVar.e(1, 1);
        return aVar.l();
    }
}
