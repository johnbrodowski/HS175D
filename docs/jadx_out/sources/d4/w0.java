package d4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.view.SlideUnlockView;
import java.text.DecimalFormat;
import u4.a;

/* JADX INFO: loaded from: classes.dex */
public class w0 extends u4.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f7605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f7606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SlideUnlockView f7607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f7608j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f7609k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7610l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7611m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f7612n = 1.5f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b f7613o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f7614p;

    class a implements SlideUnlockView.b {
        a() {
        }

        @Override // com.hy.syma.view.SlideUnlockView.b
        public void a(int i7) {
            if (i7 == 1) {
                if (w0.this.f7613o != null) {
                    w0.this.f7613o.a();
                }
                w0.this.dismiss();
            }
        }
    }

    public interface b {
        void a();
    }

    private void h(View view) {
        this.f7605g = (TextView) view.findViewById(R.id.tv_slide_title);
        this.f7606h = (TextView) view.findViewById(R.id.tv_slide_context);
        this.f7607i = (SlideUnlockView) view.findViewById(R.id.view_dialog_slideunlock);
        View viewFindViewById = view.findViewById(R.id.fl_dialog);
        this.f7614p = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: d4.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7578a.j(view2);
            }
        });
    }

    private void i() {
        String str;
        if (this.f7611m) {
            this.f7607i.setTextString(getString(R.string.dialog_slideUnlock_text2));
            q(getString(R.string.dialog_slideUnlock_title2));
            l(getString(R.string.dialog_slideUnlock_content2));
        } else if (this.f7610l) {
            this.f7607i.setTextString(getString(R.string.dialog_slideUnlock_text1));
            q(getString(R.string.dialog_slideUnlock_title1));
            l(getString(R.string.dialog_slideUnlock_content1));
        } else {
            int iP0 = SettingHelper.O(getContext()).p0();
            DecimalFormat decimalFormat = new DecimalFormat("0");
            if (iP0 == 0) {
                str = decimalFormat.format(((double) this.f7612n) * 3.2808399200439453d) + "ft";
            } else {
                str = this.f7612n + "m";
            }
            l(String.format(getResources().getString(R.string.dialog_slideUnlock_content), str));
        }
        String str2 = this.f7608j;
        if (str2 != null) {
            this.f7605g.setText(str2);
        }
        String str3 = this.f7609k;
        if (str3 != null) {
            this.f7606h.setText(str3);
        }
        this.f7607i.setStateChangeListenter(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void j(View view) {
        if (view.getId() != R.id.fl_dialog) {
            return;
        }
        dismiss();
    }

    @Override // u4.a
    protected void c(a.InterfaceC0156a interfaceC0156a) {
        super.c(interfaceC0156a);
    }

    public void l(String str) {
        this.f7609k = str;
    }

    public void m(boolean z7) {
        this.f7611m = z7;
    }

    public void n(float f7) {
        this.f7612n = f7;
    }

    public void o(boolean z7) {
        this.f7610l = z7;
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_sildeunlock, viewGroup, false);
        h(viewInflate);
        i();
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public void p(b bVar) {
        this.f7613o = bVar;
    }

    public void q(String str) {
        this.f7608j = str;
    }
}
