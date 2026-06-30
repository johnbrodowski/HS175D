package zendesk.belvedere;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import zendesk.belvedere.e;
import zendesk.belvedere.h;
import zendesk.belvedere.r;

/* JADX INFO: loaded from: classes2.dex */
class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f13455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f13456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zendesk.belvedere.d f13457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e.b f13458d = new e();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            l.this.f13456b.a(l.this.f13455a.a(), l.this.f13457c);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Build.VERSION.SDK_INT >= 33) {
                l.this.m();
            } else {
                l.this.f13456b.a(l.this.f13455a.i(), l.this.f13457c);
            }
        }
    }

    class c implements r.c {
        c() {
        }

        @Override // zendesk.belvedere.r.c
        public void a(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                if (Objects.equals(entry.getKey(), "android.permission.READ_MEDIA_AUDIO") && ((Boolean) entry.getValue()).booleanValue()) {
                    l.this.f13456b.a(l.this.f13455a.i(), l.this.f13457c);
                } else {
                    l.this.h();
                }
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            v.d(new WeakReference(l.this.f13457c.getActivity()));
        }
    }

    class e implements e.b {
        e() {
        }

        @Override // zendesk.belvedere.e.b
        public void a() {
            if (l.this.f13455a.d()) {
                l.this.f13456b.a(l.this.f13455a.b(), l.this.f13457c);
            }
        }

        @Override // zendesk.belvedere.e.b
        public boolean b(h.b bVar) {
            MediaResult mediaResultD = bVar.d();
            long jC = l.this.f13455a.c();
            if ((mediaResultD == null || mediaResultD.G() > jC) && jC != -1) {
                l.this.f13456b.b(zendesk.belvedere.ui.R$string.belvedere_image_stream_file_too_large);
                return false;
            }
            bVar.f(!bVar.e());
            List listP = l.this.p(mediaResultD, bVar.e());
            l.this.f13456b.e(listP.size());
            l.this.f13456b.f(listP.size());
            ArrayList arrayList = new ArrayList();
            arrayList.add(mediaResultD);
            if (bVar.e()) {
                l.this.f13457c.j(arrayList);
                return true;
            }
            l.this.f13457c.i(arrayList);
            return true;
        }
    }

    l(j jVar, k kVar, zendesk.belvedere.d dVar) {
        this.f13455a = jVar;
        this.f13456b = kVar;
        this.f13457c = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        v.f((ViewGroup) this.f13457c.getActivity().findViewById(R.id.content), this.f13457c.getString(zendesk.belvedere.ui.R$string.belvedere_permissions_rationale), BelvedereUi.f13317a.longValue(), this.f13457c.getString(zendesk.belvedere.ui.R$string.belvedere_navigate_to_settings), new d());
    }

    private void j() {
        if (this.f13455a.j()) {
            this.f13456b.i(new a());
        }
        if (this.f13455a.h()) {
            l();
        }
    }

    private void l() {
        this.f13456b.h(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.f13457c.n(Arrays.asList("android.permission.READ_MEDIA_AUDIO"), new c());
    }

    private void n() {
        boolean z7 = this.f13455a.k() || this.f13456b.c();
        this.f13456b.d(z7);
        this.f13456b.g(this.f13455a.l(), this.f13455a.g(), z7, this.f13455a.d(), this.f13458d);
        this.f13457c.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List p(MediaResult mediaResult, boolean z7) {
        return z7 ? this.f13455a.e(mediaResult) : this.f13455a.f(mediaResult);
    }

    public void g() {
        this.f13457c.o(null, null);
        this.f13457c.l(0, 0, 0.0f);
        this.f13457c.h();
    }

    public void i() {
        n();
        j();
        this.f13456b.e(this.f13455a.g().size());
        this.f13456b.f(this.f13455a.g().size());
    }

    public void k(int i7, int i8, float f7) {
        if (f7 >= 0.0f) {
            this.f13457c.l(i7, i8, f7);
        }
    }

    public void o() {
        this.f13457c.k(this.f13455a.g());
    }
}
