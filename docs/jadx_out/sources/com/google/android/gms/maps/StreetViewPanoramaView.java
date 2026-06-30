package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import g2.f;
import g2.v;
import g2.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u1.g;
import z1.e;

/* JADX INFO: loaded from: classes.dex */
public class StreetViewPanoramaView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1272a;

    static class a implements z1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f1273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f1274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private View f1275c;

        public a(ViewGroup viewGroup, f fVar) {
            this.f1274b = (f) g.j(fVar);
            this.f1273a = (ViewGroup) g.j(viewGroup);
        }

        @Override // z1.c
        public final void a() {
            try {
                this.f1274b.a();
            } catch (RemoteException e8) {
                throw new h2.f(e8);
            }
        }

        public final void b(f2.f fVar) {
            try {
                this.f1274b.k(new d(this, fVar));
            } catch (RemoteException e8) {
                throw new h2.f(e8);
            }
        }

        @Override // z1.c
        public final void c(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                v.b(bundle, bundle2);
                this.f1274b.c(bundle2);
                v.b(bundle2, bundle);
            } catch (RemoteException e8) {
                throw new h2.f(e8);
            }
        }

        @Override // z1.c
        public final void d(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                v.b(bundle, bundle2);
                this.f1274b.d(bundle2);
                v.b(bundle2, bundle);
                this.f1275c = (View) z1.d.v0(this.f1274b.e());
                this.f1273a.removeAllViews();
                this.f1273a.addView(this.f1275c);
            } catch (RemoteException e8) {
                throw new h2.f(e8);
            }
        }

        @Override // z1.c
        public final void onPause() {
            try {
                this.f1274b.onPause();
            } catch (RemoteException e8) {
                throw new h2.f(e8);
            }
        }

        @Override // z1.c
        public final void onResume() {
            try {
                this.f1274b.onResume();
            } catch (RemoteException e8) {
                throw new h2.f(e8);
            }
        }
    }

    static class b extends z1.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ViewGroup f1276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Context f1277f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e f1278g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final StreetViewPanoramaOptions f1279h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final List f1280i = new ArrayList();

        b(ViewGroup viewGroup, Context context, StreetViewPanoramaOptions streetViewPanoramaOptions) {
            this.f1276e = viewGroup;
            this.f1277f = context;
            this.f1279h = streetViewPanoramaOptions;
        }

        @Override // z1.a
        protected final void a(e eVar) {
            this.f1278g = eVar;
            if (eVar == null || b() != null) {
                return;
            }
            try {
                f2.d.a(this.f1277f);
                this.f1278g.a(new a(this.f1276e, w.a(this.f1277f).Z(z1.d.w0(this.f1277f), this.f1279h)));
                Iterator it = this.f1280i.iterator();
                while (it.hasNext()) {
                    h.c.a(it.next());
                    ((a) b()).b(null);
                }
                this.f1280i.clear();
            } catch (RemoteException e8) {
                throw new h2.f(e8);
            } catch (r1.c unused) {
            }
        }
    }

    public StreetViewPanoramaView(Context context) {
        super(context);
        this.f1272a = new b(this, context, null);
    }

    public StreetViewPanoramaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1272a = new b(this, context, null);
    }

    public StreetViewPanoramaView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1272a = new b(this, context, null);
    }
}
