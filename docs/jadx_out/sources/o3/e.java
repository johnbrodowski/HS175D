package o3;

import android.util.Log;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import d4.w;
import d4.x;
import d4.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends FragmentPagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f9841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x f9842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x f9843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y f9844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private y f9845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f9848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InterfaceC0099e f9849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private FragmentManager f9850j;

    /* JADX INFO: renamed from: o3.e$e, reason: collision with other inner class name */
    public interface InterfaceC0099e {
        void a(boolean z7, int i7);

        void b(boolean z7);

        void c(int i7);
    }

    public e(FragmentManager fragmentManager, InterfaceC0099e interfaceC0099e, boolean z7) {
        super(fragmentManager);
        this.f9848h = "FolderPagerAdapter";
        this.f9850j = fragmentManager;
        this.f9847g = z7;
        this.f9849i = interfaceC0099e;
        this.f9842b = new x(false);
        this.f9844d = new y(false);
        this.f9843c = new x(true);
        this.f9845e = new y(true);
        ArrayList arrayList = new ArrayList();
        this.f9841a = arrayList;
        arrayList.add(this.f9842b);
        this.f9841a.add(this.f9844d);
        this.f9841a.add(this.f9843c);
        this.f9841a.add(this.f9845e);
        ((w) this.f9841a.get(0)).m(interfaceC0099e);
        ((w) this.f9841a.get(1)).m(interfaceC0099e);
        ((w) this.f9841a.get(2)).m(interfaceC0099e);
        ((w) this.f9841a.get(3)).m(interfaceC0099e);
        this.f9842b.o(new a());
        this.f9844d.o(new b());
        this.f9843c.o(new c());
        this.f9845e.o(new d());
    }

    public void e() {
        ((w) this.f9841a.get(this.f9846f)).f7582d.g();
    }

    public f f() {
        Log.i("FolderPagerAdapter", "getFolderBaseAdapter: " + this.f9841a.get(this.f9846f) + "; position:" + this.f9846f);
        return ((w) this.f9841a.get(this.f9846f)).f7582d;
    }

    public TextView g() {
        return ((w) this.f9841a.get(this.f9846f)).f7587i;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f9841a.size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i7) {
        return (Fragment) this.f9841a.get(i7);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public long getItemId(int i7) {
        Log.i("FolderPagerAdapter", "getItemId:" + i7);
        return ((w) this.f9841a.get(i7)).hashCode();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        Log.i("FolderPagerAdapter", "getItemPosition");
        return -2;
    }

    public void h(int i7) {
        this.f9846f = i7;
    }

    class a implements w.f {
        a() {
        }

        @Override // d4.w.f
        public void b() {
            e.this.f9842b.n(true);
        }

        @Override // d4.w.f
        public void a() {
        }
    }

    class b implements w.f {
        b() {
        }

        @Override // d4.w.f
        public void a() {
            e.this.f9844d.n(true);
        }

        @Override // d4.w.f
        public void b() {
        }
    }

    class c implements w.f {
        c() {
        }

        @Override // d4.w.f
        public void b() {
            e.this.f9843c.n(true);
        }

        @Override // d4.w.f
        public void a() {
        }
    }

    class d implements w.f {
        d() {
        }

        @Override // d4.w.f
        public void a() {
            e.this.f9845e.n(true);
        }

        @Override // d4.w.f
        public void b() {
        }
    }
}
