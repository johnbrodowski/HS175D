package kotlin.jvm.internal;

import t6.f;
import t6.g;
import t6.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends n implements t6.f {
    public l(Object obj, Class cls, String str, String str2, int i7) {
        super(obj, cls, str, str2, i7);
    }

    @Override // kotlin.jvm.internal.c
    protected t6.b computeReflected() {
        return t.c(this);
    }

    @Override // t6.h
    public Object getDelegate() {
        return ((t6.f) getReflected()).getDelegate();
    }

    public /* bridge */ /* synthetic */ g.a getGetter() {
        mo7getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ t6.e getSetter() {
        mo8getSetter();
        return null;
    }

    @Override // q6.a
    public Object invoke() {
        return get();
    }

    @Override // t6.h
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public h.a mo7getGetter() {
        ((t6.f) getReflected()).mo7getGetter();
        return null;
    }

    @Override // t6.f
    /* JADX INFO: renamed from: getSetter, reason: collision with other method in class */
    public f.a mo8getSetter() {
        ((t6.f) getReflected()).mo8getSetter();
        return null;
    }
}
