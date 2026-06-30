package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
final class b2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final y2.i0 f2959g = new y2.i0("ExtractorSessionStoreView");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f2960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m1 f2961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f2962c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReentrantLock f2963d = new ReentrantLock();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y2.o f2964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y2.o f2965f;

    b2(h0 h0Var, y2.o oVar, m1 m1Var, y2.o oVar2) {
        this.f2960a = h0Var;
        this.f2964e = oVar;
        this.f2961b = m1Var;
        this.f2965f = oVar2;
    }

    private final y1 o(int i7) {
        Map map = this.f2962c;
        Integer numValueOf = Integer.valueOf(i7);
        y1 y1Var = (y1) map.get(numValueOf);
        if (y1Var != null) {
            return y1Var;
        }
        throw new i1(String.format("Could not find session %d while trying to get it", numValueOf), i7);
    }

    private final Object p(a2 a2Var) {
        try {
            this.f2963d.lock();
            return a2Var.a();
        } finally {
            this.f2963d.unlock();
        }
    }

    private static String q(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            throw new i1("Session without pack received.");
        }
        return stringArrayList.get(0);
    }

    private static List r(List list) {
        return list == null ? Collections.emptyList() : list;
    }

    private final Map s(final List list) {
        return (Map) p(new a2() { // from class: com.google.android.play.core.assetpacks.s1
            @Override // com.google.android.play.core.assetpacks.a2
            public final Object a() {
                return this.f3221a.g(list);
            }
        });
    }

    final /* synthetic */ Boolean a(Bundle bundle) {
        int i7 = bundle.getInt("session_id");
        if (i7 == 0) {
            return Boolean.TRUE;
        }
        Map map = this.f2962c;
        Integer numValueOf = Integer.valueOf(i7);
        if (!map.containsKey(numValueOf)) {
            return Boolean.TRUE;
        }
        if (((y1) this.f2962c.get(numValueOf)).f3299c.f3289d == 6) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!g0.c(r0.f3299c.f3289d, bundle.getInt(z2.b.a(NotificationCompat.CATEGORY_STATUS, q(bundle)))));
    }

    final /* synthetic */ Boolean b(Bundle bundle) {
        int i7 = bundle.getInt("session_id");
        if (i7 == 0) {
            return Boolean.FALSE;
        }
        Map map = this.f2962c;
        Integer numValueOf = Integer.valueOf(i7);
        boolean z7 = true;
        if (map.containsKey(numValueOf)) {
            y1 y1VarO = o(i7);
            int i8 = bundle.getInt(z2.b.a(NotificationCompat.CATEGORY_STATUS, y1VarO.f3299c.f3286a));
            x1 x1Var = y1VarO.f3299c;
            int i9 = x1Var.f3289d;
            if (g0.c(i9, i8)) {
                f2959g.a("Found stale update for session %s with status %d.", numValueOf, Integer.valueOf(i9));
                x1 x1Var2 = y1VarO.f3299c;
                int i10 = x1Var2.f3289d;
                String str = x1Var2.f3286a;
                if (i10 == 4) {
                    ((e4) this.f2964e.a()).f(i7, str);
                } else if (i10 == 5) {
                    ((e4) this.f2964e.a()).d(i7);
                } else if (i10 == 6) {
                    ((e4) this.f2964e.a()).a(Arrays.asList(str));
                }
            } else {
                x1Var.f3289d = i8;
                if (g0.d(i8)) {
                    l(i7);
                    this.f2961b.c(y1VarO.f3299c.f3286a);
                } else {
                    for (z1 z1Var : x1Var.f3291f) {
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList(z2.b.b("chunk_intents", y1VarO.f3299c.f3286a, z1Var.f3337a));
                        if (parcelableArrayList != null) {
                            for (int i11 = 0; i11 < parcelableArrayList.size(); i11++) {
                                if (parcelableArrayList.get(i11) != null && ((Intent) parcelableArrayList.get(i11)).getData() != null) {
                                    ((v1) z1Var.f3340d.get(i11)).f3269a = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            String strQ = q(bundle);
            long j7 = bundle.getLong(z2.b.a("pack_version", strQ));
            String string = bundle.getString(z2.b.a("pack_version_tag", strQ), "");
            int i12 = bundle.getInt(z2.b.a(NotificationCompat.CATEGORY_STATUS, strQ));
            long j8 = bundle.getLong(z2.b.a("total_bytes_to_download", strQ));
            ArrayList<String> stringArrayList = bundle.getStringArrayList(z2.b.a("slice_ids", strQ));
            ArrayList arrayList = new ArrayList();
            for (String str2 : r(stringArrayList)) {
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(z2.b.b("chunk_intents", strQ, str2));
                ArrayList arrayList2 = new ArrayList();
                Iterator it = r(parcelableArrayList2).iterator();
                while (it.hasNext()) {
                    if (((Intent) it.next()) == null) {
                        z7 = false;
                    }
                    arrayList2.add(new v1(z7));
                    z7 = true;
                }
                String string2 = bundle.getString(z2.b.b("uncompressed_hash_sha256", strQ, str2));
                long j9 = bundle.getLong(z2.b.b("uncompressed_size", strQ, str2));
                int i13 = bundle.getInt(z2.b.b("patch_format", strQ, str2), 0);
                arrayList.add(i13 != 0 ? new z1(str2, string2, j9, arrayList2, 0, i13) : new z1(str2, string2, j9, arrayList2, bundle.getInt(z2.b.b("compression_format", strQ, str2), 0), 0));
                z7 = true;
            }
            this.f2962c.put(Integer.valueOf(i7), new y1(i7, bundle.getInt("app_version_code"), new x1(strQ, j7, i12, j8, arrayList, string)));
        }
        return Boolean.TRUE;
    }

    final /* synthetic */ Object c(String str, int i7, long j7) {
        y1 y1Var = (y1) s(Arrays.asList(str)).get(str);
        if (y1Var == null || g0.d(y1Var.f3299c.f3289d)) {
            f2959g.b(String.format("Could not find pack %s while trying to complete it", str), new Object[0]);
        }
        this.f2960a.d(str, i7, j7);
        y1Var.f3299c.f3289d = 4;
        return null;
    }

    final /* synthetic */ Object d(int i7, int i8) {
        o(i7).f3299c.f3289d = 5;
        return null;
    }

    final /* synthetic */ Object e(int i7) {
        y1 y1VarO = o(i7);
        x1 x1Var = y1VarO.f3299c;
        if (!g0.d(x1Var.f3289d)) {
            throw new i1(String.format("Could not safely delete session %d because it is not in a terminal state.", Integer.valueOf(i7)), i7);
        }
        this.f2960a.d(x1Var.f3286a, y1VarO.f3298b, x1Var.f3287b);
        x1 x1Var2 = y1VarO.f3299c;
        int i8 = x1Var2.f3289d;
        if (i8 != 5 && i8 != 6) {
            return null;
        }
        this.f2960a.e(x1Var2.f3286a, y1VarO.f3298b, x1Var2.f3287b);
        return null;
    }

    final Map f() {
        return this.f2962c;
    }

    final /* synthetic */ Map g(List list) {
        HashMap map = new HashMap();
        for (y1 y1Var : this.f2962c.values()) {
            String str = y1Var.f3299c.f3286a;
            if (list.contains(str)) {
                y1 y1Var2 = (y1) map.get(str);
                if ((y1Var2 == null ? -1 : y1Var2.f3297a) < y1Var.f3297a) {
                    map.put(str, y1Var);
                }
            }
        }
        return map;
    }

    final void h() {
        this.f2963d.lock();
    }

    final void i(final String str, final int i7, final long j7) {
        p(new a2() { // from class: com.google.android.play.core.assetpacks.q1
            @Override // com.google.android.play.core.assetpacks.a2
            public final Object a() {
                this.f3197a.c(str, i7, j7);
                return null;
            }
        });
    }

    final void j() {
        this.f2963d.unlock();
    }

    final void k(final int i7, int i8) {
        final int i9 = 5;
        p(new a2(i7, i9) { // from class: com.google.android.play.core.assetpacks.r1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f3205b;

            @Override // com.google.android.play.core.assetpacks.a2
            public final Object a() {
                this.f3204a.d(this.f3205b, 5);
                return null;
            }
        });
    }

    final void l(final int i7) {
        p(new a2() { // from class: com.google.android.play.core.assetpacks.p1
            @Override // com.google.android.play.core.assetpacks.a2
            public final Object a() {
                this.f3191a.e(i7);
                return null;
            }
        });
    }

    final boolean m(final Bundle bundle) {
        return ((Boolean) p(new a2() { // from class: com.google.android.play.core.assetpacks.u1
            @Override // com.google.android.play.core.assetpacks.a2
            public final Object a() {
                return this.f3252a.a(bundle);
            }
        })).booleanValue();
    }

    final boolean n(final Bundle bundle) {
        return ((Boolean) p(new a2() { // from class: com.google.android.play.core.assetpacks.t1
            @Override // com.google.android.play.core.assetpacks.a2
            public final Object a() {
                return this.f3243a.b(bundle);
            }
        })).booleanValue();
    }
}
