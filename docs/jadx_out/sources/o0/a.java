package o0;

import java.io.File;
import java.util.List;
import m0.b;
import o0.d;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
class a implements d, b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f9591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f9592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d.a f9593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l0.h f9595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f9596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile m.a f9598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f9599i;

    a(e eVar, d.a aVar) {
        this(eVar.b(), eVar, aVar);
    }

    private boolean a() {
        return this.f9597g < this.f9596f.size();
    }

    @Override // m0.b.a
    public void c(Exception exc) {
        this.f9593c.b(this.f9595e, exc, this.f9598h.f10698c, l0.a.DATA_DISK_CACHE);
    }

    @Override // o0.d
    public void cancel() {
        m.a aVar = this.f9598h;
        if (aVar != null) {
            aVar.f10698c.cancel();
        }
    }

    @Override // m0.b.a
    public void e(Object obj) {
        this.f9593c.d(this.f9595e, obj, this.f9598h.f10698c, l0.a.DATA_DISK_CACHE, this.f9595e);
    }

    @Override // o0.d
    public boolean f() {
        while (true) {
            boolean z7 = false;
            if (this.f9596f != null && a()) {
                this.f9598h = null;
                while (!z7 && a()) {
                    List list = this.f9596f;
                    int i7 = this.f9597g;
                    this.f9597g = i7 + 1;
                    this.f9598h = ((t0.m) list.get(i7)).a(this.f9599i, this.f9592b.p(), this.f9592b.e(), this.f9592b.i());
                    if (this.f9598h != null && this.f9592b.q(this.f9598h.f10698c.a())) {
                        this.f9598h.f10698c.d(this.f9592b.j(), this);
                        z7 = true;
                    }
                }
                return z7;
            }
            int i8 = this.f9594d + 1;
            this.f9594d = i8;
            if (i8 >= this.f9591a.size()) {
                return false;
            }
            l0.h hVar = (l0.h) this.f9591a.get(this.f9594d);
            File fileB = this.f9592b.c().b(new b(hVar, this.f9592b.m()));
            this.f9599i = fileB;
            if (fileB != null) {
                this.f9595e = hVar;
                this.f9596f = this.f9592b.h(fileB);
                this.f9597g = 0;
            }
        }
    }

    a(List list, e eVar, d.a aVar) {
        this.f9594d = -1;
        this.f9591a = list;
        this.f9592b = eVar;
        this.f9593c = aVar;
    }
}
