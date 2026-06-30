package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2284c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private s2.d f2287f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f2282a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s2.f f2283b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2285d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference f2286e = new WeakReference(null);

    class a extends s2.f {
        a() {
        }

        @Override // s2.f
        public void a(int i7) {
            j.this.f2285d = true;
            b bVar = (b) j.this.f2286e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // s2.f
        public void b(Typeface typeface, boolean z7) {
            if (z7) {
                return;
            }
            j.this.f2285d = true;
            b bVar = (b) j.this.f2286e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public j(b bVar) {
        g(bVar);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f2282a.measureText(charSequence, 0, charSequence.length());
    }

    public s2.d d() {
        return this.f2287f;
    }

    public TextPaint e() {
        return this.f2282a;
    }

    public float f(String str) {
        if (!this.f2285d) {
            return this.f2284c;
        }
        float fC = c(str);
        this.f2284c = fC;
        this.f2285d = false;
        return fC;
    }

    public void g(b bVar) {
        this.f2286e = new WeakReference(bVar);
    }

    public void h(s2.d dVar, Context context) {
        if (this.f2287f != dVar) {
            this.f2287f = dVar;
            if (dVar != null) {
                dVar.k(context, this.f2282a, this.f2283b);
                b bVar = (b) this.f2286e.get();
                if (bVar != null) {
                    this.f2282a.drawableState = bVar.getState();
                }
                dVar.j(context, this.f2282a, this.f2283b);
                this.f2285d = true;
            }
            b bVar2 = (b) this.f2286e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z7) {
        this.f2285d = z7;
    }

    public void j(Context context) {
        this.f2287f.j(context, this.f2282a, this.f2283b);
    }
}
