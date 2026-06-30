package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.q;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final q f6897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final t f6898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final WeakReference f6899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f6900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f6901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f6902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f6903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Drawable f6904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final String f6905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Object f6906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f6907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f6908l;

    /* JADX INFO: renamed from: com.squareup.picasso.a$a, reason: collision with other inner class name */
    static class C0051a extends WeakReference {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a f6909a;

        C0051a(a aVar, Object obj, ReferenceQueue referenceQueue) {
            super(obj, referenceQueue);
            this.f6909a = aVar;
        }
    }

    a(q qVar, Object obj, t tVar, int i7, int i8, int i9, Drawable drawable, String str, Object obj2, boolean z7) {
        this.f6897a = qVar;
        this.f6898b = tVar;
        this.f6899c = obj == null ? null : new C0051a(this, obj, qVar.f7018j);
        this.f6901e = i7;
        this.f6902f = i8;
        this.f6900d = z7;
        this.f6903g = i9;
        this.f6904h = drawable;
        this.f6905i = str;
        this.f6906j = obj2 == null ? this : obj2;
    }

    void a() {
        this.f6908l = true;
    }

    abstract void b(Bitmap bitmap, q.e eVar);

    abstract void c(Exception exc);

    String d() {
        return this.f6905i;
    }

    int e() {
        return this.f6901e;
    }

    int f() {
        return this.f6902f;
    }

    q g() {
        return this.f6897a;
    }

    q.f h() {
        return this.f6898b.f7075t;
    }

    t i() {
        return this.f6898b;
    }

    Object j() {
        return this.f6906j;
    }

    Object k() {
        WeakReference weakReference = this.f6899c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    boolean l() {
        return this.f6908l;
    }

    boolean m() {
        return this.f6907k;
    }
}
