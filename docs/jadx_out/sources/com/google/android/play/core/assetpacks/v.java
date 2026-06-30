package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class v implements e4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final y2.i0 f3260g = new y2.i0("AssetPackServiceImpl");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Intent f3261h = new Intent("com.google.android.play.core.assetmoduleservice.BIND_ASSET_MODULE_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m1 f3263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w2 f3264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y2.t0 f3265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y2.t0 f3266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f3267f = new AtomicBoolean();

    /* JADX WARN: Type inference failed for: r10v2, types: [com.google.android.play.core.assetpacks.e] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.play.core.assetpacks.e] */
    v(Context context, m1 m1Var, w2 w2Var) {
        this.f3262a = context.getPackageName();
        this.f3263b = m1Var;
        this.f3264c = w2Var;
        if (y2.h.b(context)) {
            Context contextA = y2.f.a(context);
            y2.i0 i0Var = f3260g;
            Intent intent = f3261h;
            this.f3265d = new y2.t0(contextA, i0Var, "AssetPackService", intent, new Object() { // from class: com.google.android.play.core.assetpacks.e
            }, null);
            this.f3266e = new y2.t0(y2.f.a(context), i0Var, "AssetPackService-keepAlive", intent, new Object() { // from class: com.google.android.play.core.assetpacks.e
            }, null);
        }
        f3260g.a("AssetPackService initiated.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 20202);
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(0);
        arrayList.add(1);
        bundle.putIntegerArrayList("supported_compression_formats", arrayList);
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        arrayList2.add(1);
        arrayList2.add(2);
        bundle.putIntegerArrayList("supported_patch_formats", arrayList2);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle h(int i7) {
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", i7);
        return bundle;
    }

    private static i2.g i() {
        f3260g.b("onError(%d)", -11);
        return i2.j.b(new a(-11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(int i7, String str, int i8) {
        if (this.f3265d == null) {
            throw new i1("The Play Store app is not installed or is an unofficial version.", i7);
        }
        f3260g.d("notifyModuleCompleted", new Object[0]);
        i2.h hVar = new i2.h();
        this.f3265d.s(new i(this, hVar, i7, str, hVar, i8), hVar);
    }

    static /* bridge */ /* synthetic */ Bundle k(int i7, String str, String str2, int i8) {
        Bundle bundleX = x(i7, str);
        bundleX.putString("slice_id", str2);
        bundleX.putInt("chunk_number", i8);
        return bundleX;
    }

    static /* bridge */ /* synthetic */ Bundle n(Map map) {
        Bundle bundleG = g();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (Map.Entry entry : map.entrySet()) {
            Bundle bundle = new Bundle();
            bundle.putString("installed_asset_module_name", (String) entry.getKey());
            bundle.putLong("installed_asset_module_version", ((Long) entry.getValue()).longValue());
            arrayList.add(bundle);
        }
        bundleG.putParcelableArrayList("installed_asset_module", arrayList);
        return bundleG;
    }

    static /* bridge */ /* synthetic */ ArrayList t(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    static /* bridge */ /* synthetic */ List u(v vVar, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AssetPackState assetPackState = (AssetPackState) c.a((Bundle) it.next(), vVar.f3263b, vVar.f3264c).c().values().iterator().next();
            if (assetPackState == null) {
                f3260g.b("onGetSessionStates: Bundle contained no pack.", new Object[0]);
            }
            if (g0.a(assetPackState.h())) {
                arrayList.add(assetPackState.g());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle x(int i7, String str) {
        Bundle bundleH = h(i7);
        bundleH.putString("module_name", str);
        return bundleH;
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void a(List list) {
        if (this.f3265d == null) {
            return;
        }
        f3260g.d("cancelDownloads(%s)", list);
        i2.h hVar = new i2.h();
        this.f3265d.s(new f(this, hVar, list, hVar), hVar);
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final i2.g b(Map map) {
        if (this.f3265d == null) {
            return i();
        }
        f3260g.d("syncPacks", new Object[0]);
        i2.h hVar = new i2.h();
        this.f3265d.s(new g(this, hVar, map, hVar), hVar);
        return hVar.a();
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void c(int i7, String str, String str2, int i8) {
        if (this.f3265d == null) {
            throw new i1("The Play Store app is not installed or is an unofficial version.", i7);
        }
        f3260g.d("notifyChunkTransferred", new Object[0]);
        i2.h hVar = new i2.h();
        this.f3265d.s(new h(this, hVar, i7, str, str2, i8, hVar), hVar);
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void d(int i7) {
        if (this.f3265d == null) {
            throw new i1("The Play Store app is not installed or is an unofficial version.", i7);
        }
        f3260g.d("notifySessionFailed", new Object[0]);
        i2.h hVar = new i2.h();
        this.f3265d.s(new j(this, hVar, i7, hVar), hVar);
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final i2.g e(int i7, String str, String str2, int i8) {
        if (this.f3265d == null) {
            return i();
        }
        f3260g.d("getChunkFileDescriptor(%s, %s, %d, session=%d)", str, str2, Integer.valueOf(i8), Integer.valueOf(i7));
        i2.h hVar = new i2.h();
        this.f3265d.s(new l(this, hVar, i7, str, str2, i8, hVar), hVar);
        return hVar.a();
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final synchronized void f() {
        if (this.f3266e == null) {
            f3260g.e("Keep alive connection manager is not initialized.", new Object[0]);
            return;
        }
        y2.i0 i0Var = f3260g;
        i0Var.d("keepAlive", new Object[0]);
        if (!this.f3267f.compareAndSet(false, true)) {
            i0Var.d("Service is already kept alive.", new Object[0]);
        } else {
            i2.h hVar = new i2.h();
            this.f3266e.s(new m(this, hVar, hVar), hVar);
        }
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void f(int i7, String str) {
        j(i7, str, 10);
    }
}
