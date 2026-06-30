package d4;

import android.app.Activity;
import android.app.DialogFragment;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class b1 extends DialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f7325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f7326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f7327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7328e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f7329f = null;

    public interface a {
        void a(View view, int i7, b1 b1Var);
    }

    public interface b {
        void a(b1 b1Var);
    }

    private void a(int[] iArr) {
        this.f7325b = iArr;
        for (int i7 : iArr) {
            View view = this.f7327d;
            if (view != null && view.findViewById(i7) != null) {
                this.f7327d.findViewById(i7).setOnClickListener(this);
            }
        }
    }

    private void d() {
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setGravity(17);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.windowAnimations = R.style.UniversalDialong;
            window.setAttributes(attributes);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        getDialog().requestWindowFeature(1);
        int[] iArr = this.f7325b;
        if (iArr == null || iArr.length <= 0) {
            return;
        }
        a(iArr);
    }

    public static b1 e(Context context, int i7, int[] iArr) {
        b1 b1Var = new b1();
        b1Var.setStyle(0, R.style.Translucent_Origin);
        Bundle bundle = new Bundle();
        bundle.putIntArray("ids", iArr);
        b1Var.setArguments(bundle);
        b1Var.f7327d = View.inflate(context, i7, null);
        b1Var.f7324a = context;
        return b1Var;
    }

    public View b(int i7) {
        View view = this.f7327d;
        if (view != null) {
            return view.findViewById(i7);
        }
        return null;
    }

    protected void c() {
        getDialog().getWindow().getDecorView().setSystemUiVisibility(7686);
    }

    public b1 f(a aVar) {
        this.f7326c = aVar;
        return this;
    }

    public b1 g(b bVar) {
        this.f7329f = bVar;
        return this;
    }

    public b1 h(CharSequence charSequence, int i7) {
        View view = this.f7327d;
        if (view != null && (view.findViewById(i7) instanceof TextView)) {
            ((TextView) this.f7327d.findViewById(i7)).setText(charSequence);
        }
        return this;
    }

    public void i() {
        show(((Activity) this.f7324a).getFragmentManager(), "fix_type");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f7326c != null) {
            this.f7326c.a(view, view.getId(), this);
        }
        if (this.f7328e) {
            dismiss();
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f7325b = arguments.getIntArray("ids");
        }
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        d();
        b bVar = this.f7329f;
        if (bVar != null) {
            bVar.a(this);
        }
        return this.f7327d;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onStart() {
        super.onStart();
        c();
    }
}
