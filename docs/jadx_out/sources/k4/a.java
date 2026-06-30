package k4;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.hy.syma.R$drawable;
import f2.c;
import f2.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t4.n;

/* JADX INFO: loaded from: classes.dex */
public class a extends k4.d implements f2.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected i f8753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected MapView f8754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected f2.c f8755i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private LatLng f8758l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private h2.d f8762p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h2.c f8763q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h2.d f8764r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h2.d f8765s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f f8766t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private h2.e f8767u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f8751e = "GMapModule";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f8752f = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f8756j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8757k = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ArrayList f8759m = new ArrayList();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f8760n = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List f8761o = new ArrayList();

    /* JADX INFO: renamed from: k4.a$a, reason: collision with other inner class name */
    class C0082a implements c.b {
        C0082a() {
        }

        @Override // f2.c.b
        public void g(LatLng latLng) {
            a.this.f8766t.c(latLng.f1318a, latLng.f1319b);
        }
    }

    class b implements c.InterfaceC0070c {
        b() {
        }

        @Override // f2.c.InterfaceC0070c
        public boolean a(h2.d dVar) {
            return true;
        }
    }

    class c implements c.a {
        c() {
        }

        @Override // f2.c.a
        public void f() {
            double[] dArrH = a.this.h();
            a.this.f8766t.b(dArrH[0], dArrH[1]);
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ double f8771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ double f8772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ double f8773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ double f8774d;

        d(double d8, double d9, double d10, double d11) {
            this.f8771a = d8;
            this.f8772b = d9;
            this.f8773c = d10;
            this.f8774d = d11;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f8761o.add(a.this.y(new LatLng(this.f8771a, this.f8772b), new LatLng(this.f8773c, this.f8774d), Color.argb(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 255, 0, 0)));
        }
    }

    public a(Context context, int i7, int i8) {
        this.f8802a = context;
        this.f8803b = i7;
        this.f8804c = i8;
    }

    private void A() {
        this.f8755i.i(this.f8756j);
        i iVarG = this.f8755i.g();
        this.f8753g = iVarG;
        iVarG.a(false);
        this.f8755i.k(new C0082a());
        this.f8755i.l(new b());
        this.f8755i.j(new c());
    }

    @Override // f2.e
    public void a(f2.c cVar) {
        this.f8755i = cVar;
        A();
        this.f8766t.a();
    }

    @Override // k4.d
    public double[] b(double d8, double d9) {
        return new double[]{d8, d9};
    }

    @Override // k4.d
    public void c(double d8, double d9, double d10, double d11, int i7) {
        LatLng latLng = new LatLng(d8, d9);
        this.f8759m.add(this.f8755i.b(new MarkerOptions().O(latLng).K(h2.b.a(BitmapFactory.decodeResource(this.f8802a.getResources(), i7)))));
        if (this.f8759m.size() <= 1) {
            this.f8758l = new LatLng(d10, d11);
            this.f8760n.add(y(new LatLng(d10, d11), latLng, Color.argb(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 21, 168, 252)));
        } else {
            this.f8760n.add(y(((h2.d) this.f8759m.get(r4.size() - 2)).a(), latLng, Color.argb(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 21, 168, 252)));
        }
    }

    @Override // k4.d
    public void d(double d8, double d9, double d10, double d11) {
        i().post(new d(d10, d11, d8, d9));
    }

    @Override // k4.d
    public void e() {
        f(true);
        f2.c cVar = this.f8755i;
        if (cVar != null) {
            cVar.d();
        }
        this.f8762p = null;
        this.f8764r = null;
        if (this.f8763q != null) {
            this.f8763q = null;
        }
        this.f8767u = null;
    }

    @Override // k4.d
    public void f(boolean z7) {
        Iterator it = this.f8759m.iterator();
        while (it.hasNext()) {
            ((h2.d) it.next()).b();
        }
        Iterator it2 = this.f8760n.iterator();
        while (it2.hasNext()) {
            ((h2.e) it2.next()).a();
        }
        this.f8759m.clear();
        this.f8760n.clear();
        if (z7) {
            Iterator it3 = this.f8761o.iterator();
            while (it3.hasNext()) {
                ((h2.e) it3.next()).a();
            }
            this.f8761o.clear();
        }
    }

    @Override // k4.d
    public Point g(double d8, double d9) {
        return this.f8755i.f().a(new LatLng(d8, d9));
    }

    @Override // k4.d
    public double[] h() {
        return new double[]{this.f8755i.e().f1282a.f1318a, this.f8755i.e().f1282a.f1319b};
    }

    @Override // k4.d
    public View i() {
        return this.f8754h;
    }

    @Override // k4.d
    public int j() {
        return this.f8759m.size();
    }

    @Override // k4.d
    public View k(f fVar) {
        this.f8766t = fVar;
        MapView mapView = new MapView(this.f8802a);
        this.f8754h = mapView;
        mapView.b(null);
        this.f8754h.a(this);
        return this.f8754h;
    }

    @Override // k4.d
    public void l(int i7) {
        f2.c cVar = this.f8755i;
        if (cVar != null) {
            cVar.i(i7);
        }
        this.f8756j = i7;
    }

    @Override // k4.d
    public void n() {
        f2.c cVar = this.f8755i;
        if (cVar != null) {
            cVar.d();
        }
        MapView mapView = this.f8754h;
        if (mapView != null) {
            try {
                mapView.c();
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
    }

    @Override // k4.d
    public void o() {
        MapView mapView = this.f8754h;
        if (mapView != null) {
            try {
                mapView.d();
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
    }

    @Override // k4.d
    public void p() {
        MapView mapView = this.f8754h;
        if (mapView != null) {
            try {
                mapView.e();
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
    }

    @Override // k4.d
    public void q(Bundle bundle) {
        MapView mapView = this.f8754h;
        if (mapView != null) {
            try {
                mapView.f(bundle);
            } catch (Exception e8) {
                e8.printStackTrace();
            }
        }
    }

    @Override // k4.d
    public void r(double d8, double d9, float f7, boolean z7) {
        if (this.f8755i != null) {
            LatLng latLng = new LatLng(d8, d9);
            h2.d dVar = this.f8764r;
            if (dVar == null) {
                h2.d dVarB = this.f8755i.b(new MarkerOptions().O(latLng).K(h2.b.a(BitmapFactory.decodeResource(this.f8802a.getResources(), R$drawable.icon03))));
                this.f8764r = dVarB;
                dVarB.c(0.5f, 0.5f);
            } else {
                dVar.d(latLng);
            }
            this.f8764r.e(-f7);
            if (z7) {
                t(d8, d9);
            }
        }
    }

    @Override // k4.d
    public void s(double d8, double d9, double d10, double d11, int i7) {
        if (this.f8755i != null) {
            if (d8 > 1.0d || d9 > 1.0d) {
                LatLng latLng = new LatLng(d8, d9);
                h2.d dVar = this.f8765s;
                if (dVar == null) {
                    this.f8765s = this.f8755i.b(new MarkerOptions().O(latLng).K(h2.b.a(BitmapFactory.decodeResource(this.f8802a.getResources(), this.f8804c))));
                } else {
                    dVar.d(latLng);
                }
            } else if (this.f8765s != null) {
                this.f8765s = null;
            }
            if (this.f8805d) {
                LatLng latLng2 = new LatLng(d10, d11);
                h2.d dVar2 = this.f8762p;
                if (dVar2 == null) {
                    this.f8762p = this.f8755i.b(new MarkerOptions().O(latLng2).K(h2.b.a(BitmapFactory.decodeResource(this.f8802a.getResources(), this.f8803b))));
                } else {
                    dVar2.d(latLng2);
                }
                h2.c cVar = this.f8763q;
                if (cVar == null) {
                    this.f8763q = this.f8755i.a(new CircleOptions().A(latLng2).L(i7).B(Color.argb(50, 236, 236, 236)).M(Color.argb(50, 40, 40, 40)).N(15.0f));
                } else {
                    cVar.a(latLng2);
                    this.f8763q.b(i7);
                }
            }
        }
    }

    @Override // k4.d
    public void t(double d8, double d9) {
        LatLng latLng = new LatLng(d8, d9);
        f2.c cVar = this.f8755i;
        if (cVar != null) {
            cVar.h(f2.b.a(latLng, 19.0f));
        }
    }

    @Override // k4.d
    public void u(boolean z7) {
        i iVar = this.f8753g;
        if (iVar != null) {
            iVar.b(false);
            this.f8753g.d(false);
            this.f8753g.c(z7);
        }
    }

    @Override // k4.d
    public void v(double d8, double d9) {
        if (this.f8759m.size() > 0) {
            LatLng latLngA = ((h2.d) this.f8759m.get(0)).a();
            if (n.a(latLngA.f1318a, latLngA.f1319b, d8, d9) < this.f8757k) {
                z(0, d8, d9);
            } else {
                LatLng latLng = this.f8758l;
                if (n.a(latLng.f1318a, latLng.f1319b, d8, d9) > this.f8757k) {
                    h2.e eVar = (h2.e) this.f8760n.get(0);
                    ArrayList arrayList = new ArrayList();
                    LatLng latLng2 = new LatLng(d8, d9);
                    this.f8758l = latLng2;
                    arrayList.add(latLng2);
                    arrayList.add(((h2.d) this.f8759m.get(0)).a());
                    eVar.b(arrayList);
                }
            }
            this.f8754h.invalidate();
        }
    }

    @Override // k4.d
    public void w(double d8, double d9, double d10, double d11) {
        if (d8 == 0.0d && d9 == 0.0d) {
            return;
        }
        if (d10 == 0.0d && d11 == 0.0d) {
            return;
        }
        h2.e eVar = this.f8767u;
        if (eVar == null) {
            this.f8767u = y(new LatLng(d8, d9), new LatLng(d10, d11), Color.argb(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 0, 255, 0));
            return;
        }
        this.f8760n.remove(eVar);
        this.f8767u.a();
        this.f8767u = y(new LatLng(d8, d9), new LatLng(d10, d11), Color.argb(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 0, 255, 0));
    }

    protected h2.e y(LatLng latLng, LatLng latLng2, int i7) {
        return this.f8755i.c(new PolylineOptions().A(latLng).A(latLng2).N(6.0f).B(i7));
    }

    public void z(int i7, double d8, double d9) {
        h2.d dVar = (h2.d) this.f8759m.get(i7);
        this.f8759m.remove(dVar);
        dVar.b();
        h2.e eVar = (h2.e) this.f8760n.get(i7);
        this.f8760n.remove(eVar);
        eVar.a();
        if (this.f8759m.size() > i7) {
            h2.e eVar2 = (h2.e) this.f8760n.get(i7);
            ArrayList arrayList = new ArrayList();
            if (i7 > 0) {
                arrayList.add(((h2.d) this.f8759m.get(i7 - 1)).a());
                arrayList.add(((h2.d) this.f8759m.get(i7)).a());
            } else {
                arrayList.add(new LatLng(d8, d9));
                arrayList.add(((h2.d) this.f8759m.get(i7)).a());
            }
            eVar2.b(arrayList);
        }
    }

    @Override // k4.d
    public void m(Bundle bundle) {
    }
}
