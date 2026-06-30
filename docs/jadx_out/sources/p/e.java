package p;

import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.BufferUtils;
import f0.t;
import java.util.Iterator;
import n.l;
import n.p;
import x.j;

/* JADX INFO: loaded from: classes.dex */
public class e implements f0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0.a f9982a = new f0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0.a f9983b = new f0.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0.a f9984c = new f0.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0.a f9985d = new f0.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0.a f9986e = new f0.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final f0.a f9987f = new f0.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t f9988g = new t();

    public e(u.b bVar, j jVar) {
        l(bVar, jVar);
    }

    @Override // f0.f
    public void dispose() {
        Iterator it = this.f9987f.iterator();
        while (it.hasNext()) {
            ((f0.f) it.next()).dispose();
        }
    }

    public void e() {
        int i7 = this.f9983b.f7834b;
        for (int i8 = 0; i8 < i7; i8++) {
            ((t.c) this.f9983b.get(i8)).d(true);
        }
        for (int i9 = 0; i9 < i7; i9++) {
            ((t.c) this.f9983b.get(i9)).b(true);
        }
    }

    protected d f(u.c cVar, j jVar) {
        l lVarA;
        d dVar = new d();
        dVar.f9981d = cVar.f12206a;
        if (cVar.f12207b != null) {
            dVar.i(new q.b(q.b.f10204g, cVar.f12207b));
        }
        if (cVar.f12208c != null) {
            dVar.i(new q.b(q.b.f10202e, cVar.f12208c));
        }
        if (cVar.f12209d != null) {
            dVar.i(new q.b(q.b.f10203f, cVar.f12209d));
        }
        if (cVar.f12210e != null) {
            dVar.i(new q.b(q.b.f10205h, cVar.f12210e));
        }
        if (cVar.f12211f != null) {
            dVar.i(new q.b(q.b.f10206i, cVar.f12211f));
        }
        if (cVar.f12212g > 0.0f) {
            dVar.i(new q.d(q.d.f10213e, cVar.f12212g));
        }
        if (cVar.f12213h != 1.0f) {
            dVar.i(new q.a(770, 771, cVar.f12213h));
        }
        t tVar = new t();
        f0.a<u.j> aVar = cVar.f12214i;
        if (aVar != null) {
            for (u.j jVar2 : aVar) {
                if (tVar.a(jVar2.f12239b)) {
                    lVarA = (l) tVar.d(jVar2.f12239b);
                } else {
                    lVarA = jVar.a(jVar2.f12239b);
                    tVar.l(jVar2.f12239b, lVarA);
                    this.f9987f.a(lVarA);
                }
                x.i iVar = new x.i(lVarA);
                iVar.f12782b = lVarA.i();
                iVar.f12783c = lVarA.g();
                iVar.f12784d = lVarA.k();
                iVar.f12785e = lVarA.l();
                a0.h hVar = jVar2.f12240c;
                float f7 = hVar == null ? 0.0f : hVar.f55a;
                float f8 = hVar == null ? 0.0f : hVar.f56b;
                a0.h hVar2 = jVar2.f12241d;
                float f9 = hVar2 == null ? 1.0f : hVar2.f55a;
                float f10 = hVar2 == null ? 1.0f : hVar2.f56b;
                int i7 = jVar2.f12242e;
                if (i7 == 2) {
                    dVar.i(new q.e(q.e.f10216j, iVar, f7, f8, f9, f10));
                } else if (i7 == 3) {
                    dVar.i(new q.e(q.e.f10221o, iVar, f7, f8, f9, f10));
                } else if (i7 == 4) {
                    dVar.i(new q.e(q.e.f10220n, iVar, f7, f8, f9, f10));
                } else if (i7 == 5) {
                    dVar.i(new q.e(q.e.f10217k, iVar, f7, f8, f9, f10));
                } else if (i7 == 7) {
                    dVar.i(new q.e(q.e.f10219m, iVar, f7, f8, f9, f10));
                } else if (i7 == 8) {
                    dVar.i(new q.e(q.e.f10218l, iVar, f7, f8, f9, f10));
                } else if (i7 == 10) {
                    dVar.i(new q.e(q.e.f10222p, iVar, f7, f8, f9, f10));
                }
            }
        }
        return dVar;
    }

    protected void g(u.d dVar) {
        int length = 0;
        for (u.e eVar : dVar.f12218d) {
            length += eVar.f12220b.length;
        }
        boolean z7 = length > 0;
        p pVar = new p(dVar.f12216b);
        int length2 = dVar.f12217c.length / (pVar.f9179b / 4);
        n.h hVar = new n.h(true, length2, length, pVar);
        this.f9985d.a(hVar);
        this.f9987f.a(hVar);
        BufferUtils.a(dVar.f12217c, hVar.m(), dVar.f12217c.length, 0);
        hVar.j().clear();
        int i7 = 0;
        for (u.e eVar2 : dVar.f12218d) {
            t.b bVar = new t.b();
            bVar.f10615a = eVar2.f12219a;
            bVar.f10616b = eVar2.f12221c;
            bVar.f10617c = i7;
            bVar.f10618d = z7 ? eVar2.f12220b.length : length2;
            bVar.f10619e = hVar;
            if (z7) {
                hVar.j().put(eVar2.f12220b);
            }
            i7 += bVar.f10618d;
            this.f9986e.a(bVar);
        }
        hVar.j().position(0);
        Iterator it = this.f9986e.iterator();
        while (it.hasNext()) {
            ((t.b) it.next()).b();
        }
    }

    public Iterable h() {
        return this.f9987f;
    }

    public t.c i(String str) {
        return j(str, true);
    }

    public t.c j(String str, boolean z7) {
        return k(str, z7, false);
    }

    public t.c k(String str, boolean z7, boolean z8) {
        return t.c.f(this.f9983b, str, z7, z8);
    }

    protected void l(u.b bVar, j jVar) {
        o(bVar.f12202c);
        n(bVar.f12203d, jVar);
        q(bVar.f12204e);
        m(bVar.f12205f);
        e();
    }

    protected void m(Iterable iterable) {
        f0.a aVar;
        f0.a aVar2;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            u.a aVar3 = (u.a) it.next();
            t.a aVar4 = new t.a();
            aVar4.f10611a = aVar3.f12198a;
            for (u.g gVar : aVar3.f12199b) {
                t.c cVarI = i(gVar.f12229a);
                if (cVarI != null) {
                    t.d dVar = new t.d();
                    dVar.f10634a = cVarI;
                    if (gVar.f12230b != null) {
                        f0.a aVar5 = new f0.a();
                        dVar.f10635b = aVar5;
                        aVar5.d(gVar.f12230b.f7834b);
                        for (u.h hVar : gVar.f12230b) {
                            float f7 = hVar.f12233a;
                            if (f7 > aVar4.f10612b) {
                                aVar4.f10612b = f7;
                            }
                            f0.a aVar6 = dVar.f10635b;
                            Object obj = hVar.f12234b;
                            aVar6.a(new t.e(f7, new a0.i(obj == null ? cVarI.f10626d : (a0.i) obj)));
                        }
                    }
                    if (gVar.f12231c != null) {
                        f0.a aVar7 = new f0.a();
                        dVar.f10636c = aVar7;
                        aVar7.d(gVar.f12231c.f7834b);
                        for (u.h hVar2 : gVar.f12231c) {
                            float f8 = hVar2.f12233a;
                            if (f8 > aVar4.f10612b) {
                                aVar4.f10612b = f8;
                            }
                            f0.a aVar8 = dVar.f10636c;
                            Object obj2 = hVar2.f12234b;
                            aVar8.a(new t.e(f8, new a0.f(obj2 == null ? cVarI.f10627e : (a0.f) obj2)));
                        }
                    }
                    if (gVar.f12232d != null) {
                        f0.a aVar9 = new f0.a();
                        dVar.f10637d = aVar9;
                        aVar9.d(gVar.f12232d.f7834b);
                        for (u.h hVar3 : gVar.f12232d) {
                            float f9 = hVar3.f12233a;
                            if (f9 > aVar4.f10612b) {
                                aVar4.f10612b = f9;
                            }
                            f0.a aVar10 = dVar.f10637d;
                            Object obj3 = hVar3.f12234b;
                            aVar10.a(new t.e(f9, new a0.i(obj3 == null ? cVarI.f10628f : (a0.i) obj3)));
                        }
                    }
                    f0.a aVar11 = dVar.f10635b;
                    if ((aVar11 != null && aVar11.f7834b > 0) || (((aVar = dVar.f10636c) != null && aVar.f7834b > 0) || ((aVar2 = dVar.f10637d) != null && aVar2.f7834b > 0))) {
                        aVar4.f10613c.a(dVar);
                    }
                }
            }
            if (aVar4.f10613c.f7834b > 0) {
                this.f9984c.a(aVar4);
            }
        }
    }

    protected void n(Iterable iterable, j jVar) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f9982a.a(f((u.c) it.next(), jVar));
        }
    }

    protected void o(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            g((u.d) it.next());
        }
    }

    protected t.c p(u.f fVar) {
        t.c cVar = new t.c();
        cVar.f10623a = fVar.f12222a;
        a0.i iVar = fVar.f12223b;
        if (iVar != null) {
            cVar.f10626d.o(iVar);
        }
        a0.f fVar2 = fVar.f12224c;
        if (fVar2 != null) {
            cVar.f10627e.e(fVar2);
        }
        a0.i iVar2 = fVar.f12225d;
        if (iVar2 != null) {
            cVar.f10628f.o(iVar2);
        }
        u.i[] iVarArr = fVar.f12227f;
        if (iVarArr != null) {
            for (u.i iVar3 : iVarArr) {
                d dVar = null;
                if (iVar3.f12236b != null) {
                    for (t.b bVar : this.f9986e) {
                        if (iVar3.f12236b.equals(bVar.f10615a)) {
                            break;
                        }
                    }
                    bVar = null;
                } else {
                    bVar = null;
                }
                if (iVar3.f12235a != null) {
                    Iterator it = this.f9982a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        d dVar2 = (d) it.next();
                        if (iVar3.f12235a.equals(dVar2.f9981d)) {
                            dVar = dVar2;
                            break;
                        }
                    }
                }
                if (bVar == null || dVar == null) {
                    throw new f0.j("Invalid node: " + cVar.f10623a);
                }
                t.f fVar3 = new t.f();
                fVar3.f10640a = bVar;
                fVar3.f10641b = dVar;
                cVar.f10631i.a(fVar3);
                f0.b bVar2 = iVar3.f12237c;
                if (bVar2 != null) {
                    this.f9988g.l(fVar3, bVar2);
                }
            }
        }
        u.f[] fVarArr = fVar.f12228g;
        if (fVarArr != null) {
            for (u.f fVar4 : fVarArr) {
                cVar.a(p(fVar4));
            }
        }
        return cVar;
    }

    protected void q(Iterable iterable) {
        this.f9988g.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f9983b.a(p((u.f) it.next()));
        }
        t.a it2 = this.f9988g.c().iterator();
        while (it2.hasNext()) {
            t.b bVar = (t.b) it2.next();
            Object obj = bVar.f8020a;
            if (((t.f) obj).f10642c == null) {
                ((t.f) obj).f10642c = new f0.b(t.c.class, Matrix4.class);
            }
            ((t.f) bVar.f8020a).f10642c.clear();
            for (t.b bVar2 : ((f0.b) bVar.f8021b).a()) {
                ((t.f) bVar.f8020a).f10642c.e(i((String) bVar2.f8020a), new Matrix4((Matrix4) bVar2.f8021b).b());
            }
        }
    }
}
