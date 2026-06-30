package s;

import a0.i;
import androidx.recyclerview.widget.ItemTouchHelper;
import f0.g;
import h.f;
import h.h;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import n.o;
import p.d;
import u.e;

/* JADX INFO: loaded from: classes.dex */
public class c extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f10469h = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final g f10470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final g f10471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final g f10472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final f0.a f10473g;

    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f10474a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f10478e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f10479f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        f0.a f10476c = new f0.a(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10477d = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        d f10480g = new d("");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f10475b = "default";

        a(String str) {
            this.f10474a = str;
        }
    }

    public static class b extends h.a {
    }

    public c(f fVar) {
        super(fVar);
        this.f10470d = new g(300);
        this.f10471e = new g(300);
        this.f10472f = new g(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION);
        this.f10473g = new f0.a(10);
    }

    private int i(String str, int i7) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        int i8 = Integer.parseInt(str);
        return i8 < 0 ? i7 + i8 : i8 - 1;
    }

    private a l(String str) {
        for (a aVar : this.f10473g) {
            if (aVar.f10474a.equals(str)) {
                return aVar;
            }
        }
        a aVar2 = new a(str);
        this.f10473g.a(aVar2);
        return aVar2;
    }

    @Override // h.h
    public /* bridge */ /* synthetic */ u.b g(m.a aVar, h.a aVar2) {
        h.c.a(aVar2);
        return j(aVar, null);
    }

    public u.b j(m.a aVar, b bVar) {
        return k(aVar, false);
    }

    protected u.b k(m.a aVar, boolean z7) {
        int i7;
        int i8;
        int i9;
        int i10;
        char cCharAt;
        if (f10469h) {
            f.f.f7817a.f("ObjLoader", "Wavefront (OBJ) is not fully supported, consult the documentation for more information");
        }
        s.b bVar = new s.b();
        a aVar2 = new a("default");
        this.f10473g.a(aVar2);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(aVar.m()), 4096);
        while (true) {
            try {
                String line = bufferedReader.readLine();
                i7 = 3;
                i8 = 2;
                if (line == null) {
                    break;
                }
                String[] strArrSplit = line.split("\\s+");
                if (strArrSplit.length < 1) {
                    break;
                }
                if (strArrSplit[0].length() != 0 && (cCharAt = strArrSplit[0].toLowerCase().charAt(0)) != '#') {
                    if (cCharAt == 'v') {
                        if (strArrSplit[0].length() == 1) {
                            this.f10470d.a(Float.parseFloat(strArrSplit[1]));
                            this.f10470d.a(Float.parseFloat(strArrSplit[2]));
                            this.f10470d.a(Float.parseFloat(strArrSplit[3]));
                        } else if (strArrSplit[0].charAt(1) == 'n') {
                            this.f10471e.a(Float.parseFloat(strArrSplit[1]));
                            this.f10471e.a(Float.parseFloat(strArrSplit[2]));
                            this.f10471e.a(Float.parseFloat(strArrSplit[3]));
                        } else if (strArrSplit[0].charAt(1) == 't') {
                            this.f10472f.a(Float.parseFloat(strArrSplit[1]));
                            this.f10472f.a(z7 ? 1.0f - Float.parseFloat(strArrSplit[2]) : Float.parseFloat(strArrSplit[2]));
                        }
                    } else if (cCharAt == 'f') {
                        f0.a aVar3 = aVar2.f10476c;
                        for (int i11 = 1; i11 < strArrSplit.length - 2; i11++) {
                            String[] strArrSplit2 = strArrSplit[1].split("/");
                            aVar3.a(Integer.valueOf(i(strArrSplit2[0], this.f10470d.f7887b)));
                            if (strArrSplit2.length > 2) {
                                if (i11 == 1) {
                                    aVar2.f10478e = true;
                                }
                                aVar3.a(Integer.valueOf(i(strArrSplit2[2], this.f10471e.f7887b)));
                            }
                            if (strArrSplit2.length > 1 && strArrSplit2[1].length() > 0) {
                                if (i11 == 1) {
                                    aVar2.f10479f = true;
                                }
                                aVar3.a(Integer.valueOf(i(strArrSplit2[1], this.f10472f.f7887b)));
                            }
                            String[] strArrSplit3 = strArrSplit[i11 + 1].split("/");
                            aVar3.a(Integer.valueOf(i(strArrSplit3[0], this.f10470d.f7887b)));
                            if (strArrSplit3.length > 2) {
                                aVar3.a(Integer.valueOf(i(strArrSplit3[2], this.f10471e.f7887b)));
                            }
                            if (strArrSplit3.length > 1 && strArrSplit3[1].length() > 0) {
                                aVar3.a(Integer.valueOf(i(strArrSplit3[1], this.f10472f.f7887b)));
                            }
                            String[] strArrSplit4 = strArrSplit[i11 + 2].split("/");
                            aVar3.a(Integer.valueOf(i(strArrSplit4[0], this.f10470d.f7887b)));
                            if (strArrSplit4.length > 2) {
                                aVar3.a(Integer.valueOf(i(strArrSplit4[2], this.f10471e.f7887b)));
                            }
                            if (strArrSplit4.length > 1 && strArrSplit4[1].length() > 0) {
                                aVar3.a(Integer.valueOf(i(strArrSplit4[1], this.f10472f.f7887b)));
                            }
                            aVar2.f10477d++;
                        }
                    } else if (cCharAt == 'o' || cCharAt == 'g') {
                        aVar2 = strArrSplit.length > 1 ? l(strArrSplit[1]) : l("default");
                    } else if (strArrSplit[0].equals("mtllib")) {
                        bVar.b(aVar.i().a(strArrSplit[1]));
                    } else if (strArrSplit[0].equals("usemtl")) {
                        if (strArrSplit.length == 1) {
                            aVar2.f10475b = "default";
                        } else {
                            aVar2.f10475b = strArrSplit[1].replace('.', '_');
                        }
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        bufferedReader.close();
        int i12 = 0;
        while (true) {
            f0.a aVar4 = this.f10473g;
            i9 = aVar4.f7834b;
            if (i12 >= i9) {
                break;
            }
            if (((a) aVar4.get(i12)).f10477d < 1) {
                this.f10473g.g(i12);
                i12--;
            }
            i12++;
        }
        if (i9 < 1) {
            return null;
        }
        u.b bVar2 = new u.b();
        int i13 = 0;
        int i14 = 0;
        while (i13 < i9) {
            a aVar5 = (a) this.f10473g.get(i13);
            f0.a aVar6 = aVar5.f10476c;
            int i15 = aVar6.f7834b;
            int i16 = aVar5.f10477d;
            boolean z8 = aVar5.f10478e;
            boolean z9 = aVar5.f10479f;
            int i17 = i16 * i7;
            float[] fArr = new float[i17 * ((z8 ? i7 : 0) + 3 + (z9 ? i8 : 0))];
            int i18 = 0;
            int i19 = 0;
            while (i18 < i15) {
                int i20 = i18 + 1;
                int i21 = i9;
                int iIntValue = ((Integer) aVar6.get(i18)).intValue() * 3;
                int i22 = i15;
                int i23 = i13;
                fArr[i19] = this.f10470d.c(iIntValue);
                s.b bVar3 = bVar;
                fArr[i19 + 1] = this.f10470d.c(iIntValue + 1);
                int i24 = i19 + 3;
                fArr[i19 + 2] = this.f10470d.c(iIntValue + 2);
                if (z8) {
                    int iIntValue2 = ((Integer) aVar6.get(i20)).intValue() * 3;
                    fArr[i24] = this.f10471e.c(iIntValue2);
                    fArr[i19 + 4] = this.f10471e.c(iIntValue2 + 1);
                    fArr[i19 + 5] = this.f10471e.c(iIntValue2 + 2);
                    i24 = i19 + 6;
                    i20 = i18 + 2;
                }
                if (z9) {
                    int iIntValue3 = ((Integer) aVar6.get(i20)).intValue() * 2;
                    fArr[i24] = this.f10472f.c(iIntValue3);
                    fArr[i24 + 1] = this.f10472f.c(iIntValue3 + 1);
                    i19 = i24 + 2;
                    i18 = i20 + 1;
                } else {
                    i19 = i24;
                    i18 = i20;
                }
                i9 = i21;
                i15 = i22;
                i13 = i23;
                bVar = bVar3;
            }
            s.b bVar4 = bVar;
            int i25 = i13;
            int i26 = i9;
            if (i17 >= 32767) {
                i17 = 0;
            }
            short[] sArr = new short[i17];
            if (i17 > 0) {
                for (int i27 = 0; i27 < i17; i27++) {
                    sArr[i27] = (short) i27;
                }
            }
            f0.a aVar7 = new f0.a();
            aVar7.a(new o(1, 3, "a_position"));
            if (z8) {
                aVar7.a(new o(8, 3, "a_normal"));
            }
            if (z9) {
                i10 = 2;
                aVar7.a(new o(16, 2, "a_texCoord0"));
            } else {
                i10 = 2;
            }
            i14++;
            String string = Integer.toString(i14);
            String str = "default".equals(aVar5.f10474a) ? "node" + string : aVar5.f10474a;
            String str2 = "default".equals(aVar5.f10474a) ? "mesh" + string : aVar5.f10474a;
            String str3 = "default".equals(aVar5.f10474a) ? "part" + string : aVar5.f10474a;
            u.f fVar = new u.f();
            fVar.f12222a = str;
            fVar.f12226e = str2;
            fVar.f12225d = new i(1.0f, 1.0f, 1.0f);
            fVar.f12223b = new i();
            fVar.f12224c = new a0.f();
            u.i iVar = new u.i();
            iVar.f12236b = str3;
            iVar.f12235a = aVar5.f10475b;
            fVar.f12227f = new u.i[]{iVar};
            e eVar = new e();
            eVar.f12219a = str3;
            eVar.f12220b = sArr;
            eVar.f12221c = 4;
            u.d dVar = new u.d();
            dVar.f12215a = str2;
            dVar.f12216b = (o[]) aVar7.l(o.class);
            dVar.f12217c = fArr;
            dVar.f12218d = new e[]{eVar};
            bVar2.f12204e.a(fVar);
            bVar2.f12202c.a(dVar);
            bVar2.f12203d.a(bVar4.a(aVar5.f10475b));
            i9 = i26;
            i7 = 3;
            i8 = i10;
            i13 = i25 + 1;
            bVar = bVar4;
        }
        g gVar = this.f10470d;
        if (gVar.f7887b > 0) {
            gVar.b();
        }
        g gVar2 = this.f10471e;
        if (gVar2.f7887b > 0) {
            gVar2.b();
        }
        g gVar3 = this.f10472f;
        if (gVar3.f7887b > 0) {
            gVar3.b();
        }
        f0.a aVar8 = this.f10473g;
        if (aVar8.f7834b > 0) {
            aVar8.clear();
        }
        return bVar2;
    }
}
