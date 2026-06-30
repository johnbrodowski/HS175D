package a1;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;
import l0.m;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class f implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f94b;

    public f(m mVar) {
        this.f94b = (m) j1.h.d(mVar);
    }

    @Override // l0.m
    public s a(Context context, s sVar, int i7, int i8) {
        c cVar = (c) sVar.get();
        s eVar = new w0.e(cVar.d(), i0.c.b(context).e());
        s sVarA = this.f94b.a(context, eVar, i7, i8);
        if (!eVar.equals(sVarA)) {
            eVar.recycle();
        }
        cVar.k(this.f94b, (Bitmap) sVarA.get());
        return sVar;
    }

    @Override // l0.h
    public void b(MessageDigest messageDigest) {
        this.f94b.b(messageDigest);
    }

    @Override // l0.h
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f94b.equals(((f) obj).f94b);
        }
        return false;
    }

    @Override // l0.h
    public int hashCode() {
        return this.f94b.hashCode();
    }
}
