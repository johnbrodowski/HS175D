package w0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.security.MessageDigest;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class c implements l0.m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l0.m f12547b;

    public c(l0.m mVar) {
        this.f12547b = (l0.m) j1.h.d(mVar);
    }

    @Override // l0.m
    public s a(Context context, s sVar, int i7, int i8) {
        e eVarE = e.e(((BitmapDrawable) sVar.get()).getBitmap(), i0.c.b(context).e());
        s sVarA = this.f12547b.a(context, eVarE, i7, i8);
        return sVarA.equals(eVarE) ? sVar : n.e(context, (Bitmap) sVarA.get());
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        this.f12547b.b(messageDigest);
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f12547b.equals(((c) obj).f12547b);
        }
        return false;
    }

    @Override // l0.h
    public int hashCode() {
        return this.f12547b.hashCode();
    }
}
