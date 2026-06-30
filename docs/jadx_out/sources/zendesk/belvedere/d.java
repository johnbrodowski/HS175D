package zendesk.belvedere;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import zendesk.belvedere.BelvedereUi;
import zendesk.belvedere.r;

/* JADX INFO: loaded from: classes2.dex */
public class d extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f13414a = new WeakReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f13415b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f13416c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f13417d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f13418e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BelvedereUi.UiConfig f13419f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f13420g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private r f13421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private zendesk.belvedere.c f13422i;

    class a extends zendesk.belvedere.c {
        a() {
        }

        @Override // zendesk.belvedere.c
        public void success(List list) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaResult mediaResult = (MediaResult) it.next();
                if (mediaResult.G() <= d.this.f13419f.B() || d.this.f13419f.B() == -1) {
                    arrayList.add(mediaResult);
                }
            }
            if (arrayList.size() != list.size()) {
                Toast.makeText(d.this.getContext(), zendesk.belvedere.ui.R$string.belvedere_image_stream_file_too_large, 0).show();
            }
            d.this.j(arrayList);
        }
    }

    public interface b {
        void onDismissed();

        void onMediaDeselected(List list);

        void onMediaSelected(List list);

        void onVisible();
    }

    public interface c {
        void onScroll(int i7, int i8, float f7);
    }

    public void c(b bVar) {
        this.f13415b.add(new WeakReference(bVar));
    }

    public void d(c cVar) {
        this.f13417d.add(new WeakReference(cVar));
    }

    public void dismiss() {
        if (g()) {
            this.f13418e.dismiss();
        }
    }

    public KeyboardHelper e() {
        return (KeyboardHelper) this.f13414a.get();
    }

    void f(List list, r.d dVar) {
        this.f13421h.i(this, list, dVar);
    }

    public boolean g() {
        return this.f13418e != null;
    }

    void h() {
        this.f13422i = null;
        Iterator it = this.f13415b.iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.onDismissed();
            }
        }
    }

    void i(List list) {
        Iterator it = this.f13415b.iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.onMediaDeselected(list);
            }
        }
    }

    void j(List list) {
        Iterator it = this.f13415b.iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.onMediaSelected(list);
            }
        }
    }

    void k(List list) {
        Iterator it = this.f13416c.iterator();
        while (it.hasNext()) {
            h.c.a(((WeakReference) it.next()).get());
        }
    }

    void l(int i7, int i8, float f7) {
        Iterator it = this.f13417d.iterator();
        while (it.hasNext()) {
            c cVar = (c) ((WeakReference) it.next()).get();
            if (cVar != null) {
                cVar.onScroll(i7, i8, f7);
            }
        }
    }

    void m() {
        Iterator it = this.f13415b.iterator();
        while (it.hasNext()) {
            b bVar = (b) ((WeakReference) it.next()).get();
            if (bVar != null) {
                bVar.onVisible();
            }
        }
    }

    void n(List list, r.c cVar) {
        this.f13421h.d(this, list, cVar);
    }

    void o(n nVar, BelvedereUi.UiConfig uiConfig) {
        this.f13418e = nVar;
        if (uiConfig != null) {
            this.f13419f = uiConfig;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        this.f13422i = new a();
        zendesk.belvedere.a.c(requireContext()).e(i7, i8, intent, this.f13422i, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        this.f13421h = new r();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        n nVar = this.f13418e;
        if (nVar == null) {
            this.f13420g = false;
        } else {
            nVar.dismiss();
            this.f13420g = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        if (this.f13421h.j(i7, strArr, iArr)) {
            return;
        }
        super.onRequestPermissionsResult(i7, strArr, iArr);
    }

    void p(KeyboardHelper keyboardHelper) {
        this.f13414a = new WeakReference(keyboardHelper);
    }

    public boolean q() {
        return this.f13420g;
    }
}
