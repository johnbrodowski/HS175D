package q0;

import o0.s;
import q0.h;

/* JADX INFO: loaded from: classes.dex */
public class g extends j1.e implements h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h.a f10245e;

    public g(int i7) {
        super(i7);
    }

    @Override // q0.h
    public void a(int i7) {
        if (i7 >= 40) {
            b();
        } else if (i7 >= 20) {
            m(h() / 2);
        }
    }

    @Override // q0.h
    public /* bridge */ /* synthetic */ s c(l0.h hVar) {
        return (s) super.l(hVar);
    }

    @Override // q0.h
    public void d(h.a aVar) {
        this.f10245e = aVar;
    }

    @Override // q0.h
    public /* bridge */ /* synthetic */ s e(l0.h hVar, s sVar) {
        return (s) super.k(hVar, sVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j1.e
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(s sVar) {
        return sVar.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j1.e
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(l0.h hVar, s sVar) {
        h.a aVar = this.f10245e;
        if (aVar != null) {
            aVar.d(sVar);
        }
    }
}
