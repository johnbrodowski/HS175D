package a1;

import o0.p;

/* JADX INFO: loaded from: classes.dex */
public class e extends y0.a implements p {
    public e(c cVar) {
        super(cVar);
    }

    @Override // o0.p
    public void a() {
        ((c) this.f13133a).d().prepareToDraw();
    }

    @Override // o0.s
    public int b() {
        return ((c) this.f13133a).h();
    }

    @Override // o0.s
    public Class c() {
        return c.class;
    }

    @Override // o0.s
    public void recycle() {
        ((c) this.f13133a).stop();
        ((c) this.f13133a).i();
    }
}
