package i0;

import android.content.Context;
import c1.l;
import q0.a;
import q0.i;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o0.i f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p0.d f8384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p0.b f8385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q0.h f8386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r0.a f8387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private r0.a f8388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a.InterfaceC0103a f8389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private q0.i f8390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c1.d f8391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8392j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f1.d f8393k = new f1.d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private l.b f8394l;

    public c a(Context context) {
        if (this.f8387e == null) {
            this.f8387e = r0.a.e();
        }
        if (this.f8388f == null) {
            this.f8388f = r0.a.c();
        }
        if (this.f8390h == null) {
            this.f8390h = new i.a(context).a();
        }
        if (this.f8391i == null) {
            this.f8391i = new c1.f();
        }
        if (this.f8384b == null) {
            this.f8384b = new p0.i(this.f8390h.b());
        }
        if (this.f8385c == null) {
            this.f8385c = new p0.h(this.f8390h.a());
        }
        if (this.f8386d == null) {
            this.f8386d = new q0.g(this.f8390h.d());
        }
        if (this.f8389g == null) {
            this.f8389g = new q0.f(context);
        }
        if (this.f8383a == null) {
            this.f8383a = new o0.i(this.f8386d, this.f8389g, this.f8388f, this.f8387e, r0.a.g());
        }
        return new c(context, this.f8383a, this.f8386d, this.f8384b, this.f8385c, new l(this.f8394l), this.f8391i, this.f8392j, this.f8393k.M());
    }

    d b(l.b bVar) {
        this.f8394l = bVar;
        return this;
    }
}
