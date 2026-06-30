package o0;

import java.io.File;
import java.util.List;
import m0.b;
import o0.d;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
class t implements d, b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d.a f9758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f9759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9760c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9761d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private l0.h f9762e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f9763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9764g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile m.a f9765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private File f9766i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private u f9767j;

    public t(e eVar, d.a aVar) {
        this.f9759b = eVar;
        this.f9758a = aVar;
    }

    private boolean a() {
        return this.f9764g < this.f9763f.size();
    }

    @Override // m0.b.a
    public void c(Exception exc) {
        this.f9758a.b(this.f9767j, exc, this.f9765h.f10698c, l0.a.RESOURCE_DISK_CACHE);
    }

    @Override // o0.d
    public void cancel() {
        m.a aVar = this.f9765h;
        if (aVar != null) {
            aVar.f10698c.cancel();
        }
    }

    @Override // m0.b.a
    public void e(Object obj) {
        this.f9758a.d(this.f9762e, obj, this.f9765h.f10698c, l0.a.RESOURCE_DISK_CACHE, this.f9767j);
    }

    @Override // o0.d
    public boolean f() {
        List listB = this.f9759b.b();
        boolean z7 = false;
        if (listB.isEmpty()) {
            return false;
        }
        List listK = this.f9759b.k();
        while (true) {
            if (this.f9763f != null && a()) {
                this.f9765h = null;
                while (!z7 && a()) {
                    List list = this.f9763f;
                    int i7 = this.f9764g;
                    this.f9764g = i7 + 1;
                    this.f9765h = ((t0.m) list.get(i7)).a(this.f9766i, this.f9759b.p(), this.f9759b.e(), this.f9759b.i());
                    if (this.f9765h != null && this.f9759b.q(this.f9765h.f10698c.a())) {
                        this.f9765h.f10698c.d(this.f9759b.j(), this);
                        z7 = true;
                    }
                }
                return z7;
            }
            int i8 = this.f9761d + 1;
            this.f9761d = i8;
            if (i8 >= listK.size()) {
                int i9 = this.f9760c + 1;
                this.f9760c = i9;
                if (i9 >= listB.size()) {
                    return false;
                }
                this.f9761d = 0;
            }
            l0.h hVar = (l0.h) listB.get(this.f9760c);
            Class cls = (Class) listK.get(this.f9761d);
            this.f9767j = new u(hVar, this.f9759b.m(), this.f9759b.p(), this.f9759b.e(), this.f9759b.o(cls), cls, this.f9759b.i());
            File fileB = this.f9759b.c().b(this.f9767j);
            this.f9766i = fileB;
            if (fileB != null) {
                this.f9762e = hVar;
                this.f9763f = this.f9759b.h(fileB);
                this.f9764g = 0;
            }
        }
    }
}
