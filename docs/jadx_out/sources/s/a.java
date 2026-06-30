package s;

import a0.f;
import a0.i;
import com.badlogic.gdx.math.Matrix4;
import f0.j;
import f0.o;
import h.h;
import java.util.Iterator;
import u.d;
import u.e;
import u.g;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final f0.c f10466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final f f10467e;

    public a(f0.c cVar, h.f fVar) {
        super(fVar);
        this.f10467e = new f();
        this.f10466d = cVar;
    }

    @Override // h.h
    public u.b g(m.a aVar, h.a aVar2) {
        return n(aVar);
    }

    protected void i(u.b bVar, o oVar) {
        u.b bVar2 = bVar;
        o oVarL = oVar.l("animations");
        if (oVarL == null) {
            return;
        }
        bVar2.f12205f.d(oVarL.f7956j);
        o oVar2 = oVarL.f7952f;
        while (oVar2 != null) {
            o oVarL2 = oVar2.l("bones");
            if (oVarL2 != null) {
                u.a aVar = new u.a();
                bVar2.f12205f.a(aVar);
                aVar.f12199b.d(oVarL2.f7956j);
                aVar.f12198a = oVar2.q("id");
                for (o oVar3 = oVarL2.f7952f; oVar3 != null; oVar3 = oVar3.f7954h) {
                    g gVar = new g();
                    aVar.f12199b.a(gVar);
                    gVar.f12229a = oVar3.q("boneId");
                    o oVarL3 = oVar3.l("keyframes");
                    float f7 = 1000.0f;
                    float f8 = 0.0f;
                    int i7 = 2;
                    int i8 = 1;
                    int i9 = 0;
                    int i10 = 3;
                    if (oVarL3 == null || !oVarL3.u()) {
                        o oVarL4 = oVar3.l("translation");
                        if (oVarL4 != null && oVarL4.u()) {
                            f0.a aVar2 = new f0.a();
                            gVar.f12230b = aVar2;
                            aVar2.d(oVarL4.f7956j);
                            for (o oVar4 = oVarL4.f7952f; oVar4 != null; oVar4 = oVar4.f7954h) {
                                u.h hVar = new u.h();
                                gVar.f12230b.a(hVar);
                                hVar.f12233a = oVar4.o("keytime", 0.0f) / 1000.0f;
                                o oVarL5 = oVar4.l("value");
                                if (oVarL5 != null && oVarL5.f7956j >= 3) {
                                    hVar.f12234b = new i(oVarL5.n(0), oVarL5.n(1), oVarL5.n(2));
                                }
                            }
                        }
                        o oVarL6 = oVar3.l("rotation");
                        if (oVarL6 != null && oVarL6.u()) {
                            f0.a aVar3 = new f0.a();
                            gVar.f12231c = aVar3;
                            aVar3.d(oVarL6.f7956j);
                            for (o oVar5 = oVarL6.f7952f; oVar5 != null; oVar5 = oVar5.f7954h) {
                                u.h hVar2 = new u.h();
                                gVar.f12231c.a(hVar2);
                                hVar2.f12233a = oVar5.o("keytime", 0.0f) / 1000.0f;
                                o oVarL7 = oVar5.l("value");
                                if (oVarL7 != null && oVarL7.f7956j >= 4) {
                                    hVar2.f12234b = new f(oVarL7.n(0), oVarL7.n(1), oVarL7.n(2), oVarL7.n(3));
                                }
                            }
                        }
                        o oVarL8 = oVar3.l("scaling");
                        if (oVarL8 != null && oVarL8.u()) {
                            f0.a aVar4 = new f0.a();
                            gVar.f12232d = aVar4;
                            aVar4.d(oVarL8.f7956j);
                            for (o oVar6 = oVarL8.f7952f; oVar6 != null; oVar6 = oVar6.f7954h) {
                                u.h hVar3 = new u.h();
                                gVar.f12232d.a(hVar3);
                                hVar3.f12233a = oVar6.o("keytime", 0.0f) / 1000.0f;
                                o oVarL9 = oVar6.l("value");
                                if (oVarL9 != null && oVarL9.f7956j >= 3) {
                                    hVar3.f12234b = new i(oVarL9.n(0), oVarL9.n(1), oVarL9.n(2));
                                }
                            }
                        }
                    } else {
                        o oVar7 = oVarL3.f7952f;
                        while (oVar7 != null) {
                            float fO = oVar7.o("keytime", f8) / f7;
                            o oVarL10 = oVar7.l("translation");
                            if (oVarL10 != null && oVarL10.f7956j == i10) {
                                if (gVar.f12230b == null) {
                                    gVar.f12230b = new f0.a();
                                }
                                u.h hVar4 = new u.h();
                                hVar4.f12233a = fO;
                                hVar4.f12234b = new i(oVarL10.n(i9), oVarL10.n(i8), oVarL10.n(i7));
                                gVar.f12230b.a(hVar4);
                            }
                            o oVarL11 = oVar7.l("rotation");
                            if (oVarL11 != null && oVarL11.f7956j == 4) {
                                if (gVar.f12231c == null) {
                                    gVar.f12231c = new f0.a();
                                }
                                u.h hVar5 = new u.h();
                                hVar5.f12233a = fO;
                                hVar5.f12234b = new f(oVarL11.n(0), oVarL11.n(i8), oVarL11.n(i7), oVarL11.n(3));
                                gVar.f12231c.a(hVar5);
                            }
                            o oVarL12 = oVar7.l("scale");
                            if (oVarL12 != null && oVarL12.f7956j == 3) {
                                if (gVar.f12232d == null) {
                                    gVar.f12232d = new f0.a();
                                }
                                u.h hVar6 = new u.h();
                                hVar6.f12233a = fO;
                                hVar6.f12234b = new i(oVarL12.n(0), oVarL12.n(1), oVarL12.n(2));
                                gVar.f12232d.a(hVar6);
                            }
                            oVar7 = oVar7.f7954h;
                            f7 = 1000.0f;
                            f8 = 0.0f;
                            i7 = 2;
                            i8 = 1;
                            i9 = 0;
                            i10 = 3;
                        }
                    }
                }
            }
            oVar2 = oVar2.f7954h;
            bVar2 = bVar;
        }
    }

    protected n.o[] j(o oVar) {
        f0.a aVar = new f0.a();
        int i7 = 0;
        int i8 = 0;
        for (o oVar2 = oVar.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
            String strJ = oVar2.j();
            if (strJ.equals("POSITION")) {
                aVar.a(n.o.f());
            } else if (strJ.equals("NORMAL")) {
                aVar.a(n.o.e());
            } else if (strJ.equals("COLOR")) {
                aVar.a(n.o.d());
            } else if (strJ.equals("COLORPACKED")) {
                aVar.a(n.o.c());
            } else if (strJ.equals("TANGENT")) {
                aVar.a(n.o.g());
            } else if (strJ.equals("BINORMAL")) {
                aVar.a(n.o.a());
            } else if (strJ.startsWith("TEXCOORD")) {
                aVar.a(n.o.h(i7));
                i7++;
            } else {
                if (!strJ.startsWith("BLENDWEIGHT")) {
                    throw new j("Unknown vertex attribute '" + strJ + "', should be one of position, normal, uv, tangent or binormal");
                }
                aVar.a(n.o.b(i8));
                i8++;
            }
        }
        return (n.o[]) aVar.l(n.o.class);
    }

    protected n.b k(o oVar) {
        if (oVar.f7956j >= 3) {
            return new n.b(oVar.n(0), oVar.n(1), oVar.n(2), 1.0f);
        }
        throw new j("Expected Color values <> than three.");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void l(u.b r12, f0.o r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.a.l(u.b, f0.o, java.lang.String):void");
    }

    protected void m(u.b bVar, o oVar) {
        o oVarL = oVar.l("meshes");
        if (oVarL != null) {
            bVar.f12202c.d(oVarL.f7956j);
            for (o oVar2 = oVarL.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
                d dVar = new d();
                dVar.f12215a = oVar2.r("id", "");
                dVar.f12216b = j(oVar2.K("attributes"));
                dVar.f12217c = oVar2.K("vertices").e();
                o oVarK = oVar2.K("parts");
                f0.a aVar = new f0.a();
                for (o oVar3 = oVarK.f7952f; oVar3 != null; oVar3 = oVar3.f7954h) {
                    e eVar = new e();
                    String strR = oVar3.r("id", null);
                    if (strR == null) {
                        throw new j("Not id given for mesh part");
                    }
                    Iterator it = aVar.iterator();
                    while (it.hasNext()) {
                        if (((e) it.next()).f12219a.equals(strR)) {
                            throw new j("Mesh part with id '" + strR + "' already in defined");
                        }
                    }
                    eVar.f12219a = strR;
                    String strR2 = oVar3.r("type", null);
                    if (strR2 == null) {
                        throw new j("No primitive type given for mesh part '" + strR + "'");
                    }
                    eVar.f12221c = r(strR2);
                    eVar.f12220b = oVar3.K("indices").i();
                    aVar.a(eVar);
                }
                dVar.f12218d = (e[]) aVar.l(e.class);
                bVar.f12202c.a(dVar);
            }
        }
    }

    public u.b n(m.a aVar) {
        o oVarA = this.f10466d.a(aVar);
        u.b bVar = new u.b();
        o oVarK = oVarA.K("version");
        bVar.f12201b[0] = oVarK.p(0);
        bVar.f12201b[1] = oVarK.p(1);
        short[] sArr = bVar.f12201b;
        if (sArr[0] != 0 || sArr[1] != 1) {
            throw new j("Model version not supported");
        }
        bVar.f12200a = oVarA.r("id", "");
        m(bVar, oVarA);
        l(bVar, oVarA, aVar.i().j());
        o(bVar, oVarA);
        i(bVar, oVarA);
        return bVar;
    }

    protected f0.a o(u.b bVar, o oVar) {
        o oVarL = oVar.l("nodes");
        if (oVarL != null) {
            bVar.f12204e.d(oVarL.f7956j);
            for (o oVar2 = oVarL.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
                bVar.f12204e.a(p(oVar2));
            }
        }
        return bVar.f12204e;
    }

    protected u.f p(o oVar) {
        String str;
        String str2;
        char c8;
        int i7;
        String str3;
        String str4;
        int i8;
        a aVar = this;
        u.f fVar = new u.f();
        String str5 = null;
        String strR = oVar.r("id", null);
        if (strR == null) {
            throw new j("Node id missing.");
        }
        fVar.f12222a = strR;
        String str6 = "translation";
        o oVarL = oVar.l("translation");
        char c9 = 3;
        if (oVarL != null && oVarL.f7956j != 3) {
            throw new j("Node translation incomplete");
        }
        int i9 = 0;
        boolean z7 = true;
        fVar.f12223b = oVarL == null ? null : new i(oVarL.n(0), oVarL.n(1), oVarL.n(2));
        String str7 = "rotation";
        o oVarL2 = oVar.l("rotation");
        if (oVarL2 != null && oVarL2.f7956j != 4) {
            throw new j("Node rotation incomplete");
        }
        fVar.f12224c = oVarL2 == null ? null : new f(oVarL2.n(0), oVarL2.n(1), oVarL2.n(2), oVarL2.n(3));
        o oVarL3 = oVar.l("scale");
        if (oVarL3 != null && oVarL3.f7956j != 3) {
            throw new j("Node scale incomplete");
        }
        fVar.f12225d = oVarL3 == null ? null : new i(oVarL3.n(0), oVarL3.n(1), oVarL3.n(2));
        String strR2 = oVar.r("mesh", null);
        if (strR2 != null) {
            fVar.f12226e = strR2;
        }
        o oVarL4 = oVar.l("parts");
        if (oVarL4 != null) {
            fVar.f12227f = new u.i[oVarL4.f7956j];
            o oVar2 = oVarL4.f7952f;
            int i10 = 0;
            while (oVar2 != null) {
                u.i iVar = new u.i();
                String strR3 = oVar2.r("meshpartid", str5);
                String strR4 = oVar2.r("materialid", str5);
                if (strR3 == null || strR4 == null) {
                    throw new j("Node " + strR + " part is missing meshPartId or materialId");
                }
                iVar.f12235a = strR4;
                iVar.f12236b = strR3;
                o oVarL5 = oVar2.l("bones");
                if (oVarL5 != null) {
                    iVar.f12237c = new f0.b(z7, oVarL5.f7956j, String.class, Matrix4.class);
                    o oVar3 = oVarL5.f7952f;
                    while (oVar3 != null) {
                        String strR5 = oVar3.r("node", null);
                        if (strR5 == null) {
                            throw new j("Bone node ID missing");
                        }
                        Matrix4 matrix4 = new Matrix4();
                        o oVarL6 = oVar3.l(str6);
                        if (oVarL6 == null || oVarL6.f7956j < 3) {
                            str3 = str6;
                        } else {
                            str3 = str6;
                            matrix4.r(oVarL6.n(0), oVarL6.n(1), oVarL6.n(2));
                        }
                        o oVarL7 = oVar3.l(str7);
                        if (oVarL7 == null || oVarL7.f7956j < 4) {
                            str4 = str7;
                            i8 = 3;
                        } else {
                            str4 = str7;
                            i8 = 3;
                            matrix4.d(aVar.f10467e.d(oVarL7.n(0), oVarL7.n(1), oVarL7.n(2), oVarL7.n(3)));
                        }
                        o oVarL8 = oVar3.l("scale");
                        if (oVarL8 != null && oVarL8.f7956j >= i8) {
                            matrix4.e(oVarL8.n(0), oVarL8.n(1), oVarL8.n(2));
                        }
                        iVar.f12237c.e(strR5, matrix4);
                        oVar3 = oVar3.f7954h;
                        aVar = this;
                        str6 = str3;
                        str7 = str4;
                    }
                    str = str6;
                    str2 = str7;
                    i7 = 0;
                    c8 = 3;
                } else {
                    str = str6;
                    str2 = str7;
                    c8 = c9;
                    i7 = i9;
                }
                fVar.f12227f[i10] = iVar;
                oVar2 = oVar2.f7954h;
                i10++;
                z7 = true;
                i9 = i7;
                c9 = c8;
                str6 = str;
                str7 = str2;
                str5 = null;
                aVar = this;
            }
        }
        int i11 = i9;
        o oVarL9 = oVar.l("children");
        if (oVarL9 != null) {
            fVar.f12228g = new u.f[oVarL9.f7956j];
            o oVar4 = oVarL9.f7952f;
            int i12 = i11;
            while (oVar4 != null) {
                fVar.f12228g[i12] = p(oVar4);
                oVar4 = oVar4.f7954h;
                i12++;
            }
        }
        return fVar;
    }

    protected int q(String str) {
        if (str.equalsIgnoreCase("AMBIENT")) {
            return 4;
        }
        if (str.equalsIgnoreCase("BUMP")) {
            return 8;
        }
        if (str.equalsIgnoreCase("DIFFUSE")) {
            return 2;
        }
        if (str.equalsIgnoreCase("EMISSIVE")) {
            return 3;
        }
        if (str.equalsIgnoreCase("NONE")) {
            return 1;
        }
        if (str.equalsIgnoreCase("NORMAL")) {
            return 7;
        }
        if (str.equalsIgnoreCase("REFLECTION")) {
            return 10;
        }
        if (str.equalsIgnoreCase("SHININESS")) {
            return 6;
        }
        if (str.equalsIgnoreCase("SPECULAR")) {
            return 5;
        }
        return str.equalsIgnoreCase("TRANSPARENCY") ? 9 : 0;
    }

    protected int r(String str) {
        if (str.equals("TRIANGLES")) {
            return 4;
        }
        if (str.equals("LINES")) {
            return 1;
        }
        if (str.equals("POINTS")) {
            return 0;
        }
        if (str.equals("TRIANGLE_STRIP")) {
            return 5;
        }
        if (str.equals("LINE_STRIP")) {
            return 3;
        }
        throw new j("Unknown primitive type '" + str + "', should be one of triangle, trianglestrip, line, linestrip, lineloop or point");
    }

    protected a0.h s(o oVar, float f7, float f8) {
        if (oVar == null) {
            return new a0.h(f7, f8);
        }
        if (oVar.f7956j == 2) {
            return new a0.h(oVar.n(0), oVar.n(1));
        }
        throw new j("Expected Vector2 values <> than two.");
    }
}
