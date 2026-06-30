package z1;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f13247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bundle f13248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedList f13249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f13250d = new g(this);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z1.a$a, reason: collision with other inner class name */
    interface InterfaceC0169a {
        void a(c cVar);

        int getState();
    }

    public static void h(FrameLayout frameLayout) {
        com.google.android.gms.common.a aVarK = com.google.android.gms.common.a.k();
        Context context = frameLayout.getContext();
        int iF = aVarK.f(context);
        String strD = u1.b.d(context, iF);
        String strC = u1.b.c(context, iF);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout);
        TextView textView = new TextView(frameLayout.getContext());
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        textView.setText(strD);
        linearLayout.addView(textView);
        Intent intentA = aVarK.a(context, iF, null);
        if (intentA != null) {
            Button button = new Button(context);
            button.setId(R.id.button1);
            button.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            button.setText(strC);
            linearLayout.addView(button);
            button.setOnClickListener(new i(context, intentA));
        }
    }

    static /* synthetic */ Bundle i(a aVar, Bundle bundle) {
        aVar.f13248b = null;
        return null;
    }

    private final void l(Bundle bundle, InterfaceC0169a interfaceC0169a) {
        c cVar = this.f13247a;
        if (cVar != null) {
            interfaceC0169a.a(cVar);
            return;
        }
        if (this.f13249c == null) {
            this.f13249c = new LinkedList();
        }
        this.f13249c.add(interfaceC0169a);
        if (bundle != null) {
            Bundle bundle2 = this.f13248b;
            if (bundle2 == null) {
                this.f13248b = (Bundle) bundle.clone();
            } else {
                bundle2.putAll(bundle);
            }
        }
        a(this.f13250d);
    }

    private final void n(int i7) {
        while (!this.f13249c.isEmpty() && ((InterfaceC0169a) this.f13249c.getLast()).getState() >= i7) {
            this.f13249c.removeLast();
        }
    }

    protected abstract void a(e eVar);

    public c b() {
        return this.f13247a;
    }

    public void c(Bundle bundle) {
        l(bundle, new h(this, bundle));
    }

    public void d() {
        c cVar = this.f13247a;
        if (cVar != null) {
            cVar.a();
        } else {
            n(1);
        }
    }

    public void e() {
        c cVar = this.f13247a;
        if (cVar != null) {
            cVar.onPause();
        } else {
            n(5);
        }
    }

    public void f() {
        l(null, new j(this));
    }

    public void g(Bundle bundle) {
        c cVar = this.f13247a;
        if (cVar != null) {
            cVar.c(bundle);
            return;
        }
        Bundle bundle2 = this.f13248b;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
    }
}
