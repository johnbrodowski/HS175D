package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import com.google.android.material.circularreveal.b;

/* JADX INFO: loaded from: classes.dex */
public interface c extends b.a {

    public static class b implements TypeEvaluator {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator f1842b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e f1843a = new e();

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e evaluate(float f7, e eVar, e eVar2) {
            this.f1843a.b(q2.a.d(eVar.f1846a, eVar2.f1846a, f7), q2.a.d(eVar.f1847b, eVar2.f1847b, f7), q2.a.d(eVar.f1848c, eVar2.f1848c, f7));
            return this.f1843a;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.c$c, reason: collision with other inner class name */
    public static class C0021c extends Property {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property f1844a = new C0021c("circularReveal");

        private C0021c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e get(c cVar) {
            return cVar.getRevealInfo();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(c cVar, e eVar) {
            cVar.setRevealInfo(eVar);
        }
    }

    public static class d extends Property {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property f1845a = new d("circularRevealScrimColor");

        private d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(c cVar) {
            return Integer.valueOf(cVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(c cVar, Integer num) {
            cVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    void a();

    void c();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i7);

    void setRevealInfo(e eVar);

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f1846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f1847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f1848c;

        private e() {
        }

        public boolean a() {
            return this.f1848c == Float.MAX_VALUE;
        }

        public void b(float f7, float f8, float f9) {
            this.f1846a = f7;
            this.f1847b = f8;
            this.f1848c = f9;
        }

        public void c(e eVar) {
            b(eVar.f1846a, eVar.f1847b, eVar.f1848c);
        }

        public e(float f7, float f8, float f9) {
            this.f1846a = f7;
            this.f1847b = f8;
            this.f1848c = f9;
        }

        public e(e eVar) {
            this(eVar.f1846a, eVar.f1847b, eVar.f1848c);
        }
    }
}
