package y6;

import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends m implements x6.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f13216d;

    public b(String str) {
        super(str);
        this.f13216d = new f();
    }

    @Override // x6.a
    public void a(x6.d dVar) {
        if (this.f13216d instanceof x6.a) {
            x6.d dVarH = h();
            if (dVar == null) {
                ((x6.a) this.f13216d).a(dVarH);
                return;
            }
            if (dVar.b() == null) {
                dVar.j(dVarH.b());
            }
            if (dVar.c() == null) {
                dVar.k(dVarH.c());
            }
            ((x6.a) this.f13216d).a(dVar);
        }
    }

    protected abstract x6.d h();

    public Calendar i(String str) {
        return this.f13216d.b(str);
    }
}
