package com.google.android.gms.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import f2.e;
import g2.v;
import g2.w;
import h2.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u1.g;

/* JADX INFO: loaded from: classes.dex */
public class MapView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1253a;

    static class a implements z1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewGroup f1254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g2.c f1255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private View f1256c;

        public a(ViewGroup viewGroup, g2.c cVar) {
            this.f1255b = (g2.c) g.j(cVar);
            this.f1254a = (ViewGroup) g.j(viewGroup);
        }

        @Override // z1.c
        public final void a() {
            try {
                this.f1255b.a();
            } catch (RemoteException e8) {
                throw new f(e8);
            }
        }

        public final void b(e eVar) {
            try {
                this.f1255b.j0(new com.google.android.gms.maps.b(this, eVar));
            } catch (RemoteException e8) {
                throw new f(e8);
            }
        }

        @Override // z1.c
        public final void c(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                v.b(bundle, bundle2);
                this.f1255b.c(bundle2);
                v.b(bundle2, bundle);
            } catch (RemoteException e8) {
                throw new f(e8);
            }
        }

        @Override // z1.c
        public final void d(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                v.b(bundle, bundle2);
                this.f1255b.d(bundle2);
                v.b(bundle2, bundle);
                this.f1256c = (View) z1.d.v0(this.f1255b.e());
                this.f1254a.removeAllViews();
                this.f1254a.addView(this.f1256c);
            } catch (RemoteException e8) {
                throw new f(e8);
            }
        }

        @Override // z1.c
        public final void onPause() {
            try {
                this.f1255b.onPause();
            } catch (RemoteException e8) {
                throw new f(e8);
            }
        }

        @Override // z1.c
        public final void onResume() {
            try {
                this.f1255b.onResume();
            } catch (RemoteException e8) {
                throw new f(e8);
            }
        }
    }

    static class b extends z1.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ViewGroup f1257e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Context f1258f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private z1.e f1259g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final GoogleMapOptions f1260h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final List f1261i = new ArrayList();

        b(ViewGroup viewGroup, Context context, GoogleMapOptions googleMapOptions) {
            this.f1257e = viewGroup;
            this.f1258f = context;
            this.f1260h = googleMapOptions;
        }

        @Override // z1.a
        protected final void a(z1.e eVar) {
            this.f1259g = eVar;
            if (eVar == null || b() != null) {
                return;
            }
            try {
                f2.d.a(this.f1258f);
                g2.c cVarT = w.a(this.f1258f).t(z1.d.w0(this.f1258f), this.f1260h);
                if (cVarT == null) {
                    return;
                }
                this.f1259g.a(new a(this.f1257e, cVarT));
                Iterator it = this.f1261i.iterator();
                while (it.hasNext()) {
                    ((a) b()).b((e) it.next());
                }
                this.f1261i.clear();
            } catch (RemoteException e8) {
                throw new f(e8);
            } catch (r1.c unused) {
            }
        }

        public final void o(e eVar) {
            if (b() != null) {
                ((a) b()).b(eVar);
            } else {
                this.f1261i.add(eVar);
            }
        }
    }

    public MapView(Context context) {
        super(context);
        this.f1253a = new b(this, context, null);
        setClickable(true);
    }

    public void a(e eVar) {
        g.d("getMapAsync() must be called on the main thread");
        this.f1253a.o(eVar);
    }

    public final void b(Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            this.f1253a.c(bundle);
            if (this.f1253a.b() == null) {
                z1.a.h(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void c() {
        this.f1253a.d();
    }

    public final void d() {
        this.f1253a.e();
    }

    public final void e() {
        this.f1253a.f();
    }

    public final void f(Bundle bundle) {
        this.f1253a.g(bundle);
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1253a = new b(this, context, GoogleMapOptions.D(context, attributeSet));
        setClickable(true);
    }

    public MapView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1253a = new b(this, context, GoogleMapOptions.D(context, attributeSet));
        setClickable(true);
    }
}
