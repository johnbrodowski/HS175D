package b0;

import a0.i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class a implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final i f210e = new i();
    private static final long serialVersionUID = -1286036817192127343L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f211a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f212b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f213c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f214d = new i();

    public a() {
        a();
    }

    static final float f(float f7, float f8) {
        return f7 > f8 ? f8 : f7;
    }

    public a a() {
        return g(this.f211a.n(0.0f, 0.0f, 0.0f), this.f212b.n(0.0f, 0.0f, 0.0f));
    }

    public a b(i iVar) {
        i iVar2 = this.f211a;
        i iVarN = iVar2.n(f(iVar2.f62a, iVar.f62a), f(this.f211a.f63b, iVar.f63b), f(this.f211a.f64c, iVar.f64c));
        i iVar3 = this.f212b;
        return g(iVarN, iVar3.n(Math.max(iVar3.f62a, iVar.f62a), Math.max(this.f212b.f63b, iVar.f63b), Math.max(this.f212b.f64c, iVar.f64c)));
    }

    public i c(i iVar) {
        return iVar.o(this.f213c);
    }

    public i d(i iVar) {
        return iVar.o(this.f214d);
    }

    public a e() {
        this.f211a.n(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
        this.f212b.n(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);
        this.f213c.n(0.0f, 0.0f, 0.0f);
        this.f214d.n(0.0f, 0.0f, 0.0f);
        return this;
    }

    public a g(i iVar, i iVar2) {
        i iVar3 = this.f211a;
        float f7 = iVar.f62a;
        float f8 = iVar2.f62a;
        if (f7 >= f8) {
            f7 = f8;
        }
        float f9 = iVar.f63b;
        float f10 = iVar2.f63b;
        if (f9 >= f10) {
            f9 = f10;
        }
        float f11 = iVar.f64c;
        float f12 = iVar2.f64c;
        if (f11 >= f12) {
            f11 = f12;
        }
        iVar3.n(f7, f9, f11);
        i iVar4 = this.f212b;
        float f13 = iVar.f62a;
        float f14 = iVar2.f62a;
        if (f13 <= f14) {
            f13 = f14;
        }
        float f15 = iVar.f63b;
        float f16 = iVar2.f63b;
        if (f15 <= f16) {
            f15 = f16;
        }
        float f17 = iVar.f64c;
        float f18 = iVar2.f64c;
        if (f17 <= f18) {
            f17 = f18;
        }
        iVar4.n(f13, f15, f17);
        this.f213c.o(this.f211a).b(this.f212b).m(0.5f);
        this.f214d.o(this.f212b).q(this.f211a);
        return this;
    }

    public String toString() {
        return "[" + this.f211a + "|" + this.f212b + "]";
    }
}
