package u4;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import com.hy.syma.activity.BaseActivity;

/* JADX INFO: loaded from: classes.dex */
public class a extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected BaseActivity f12310a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f12312c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected String f12314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f12315f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f12311b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f12313d = true;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0156a {
    }

    protected void b() {
        getDialog().getWindow().getDecorView().setSystemUiVisibility(7686);
    }

    protected void d(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        this.f12312c = bundle.getInt("extra_dialog_id");
        this.f12314e = bundle.getString("extra_dialog_title_key");
        this.f12313d = bundle.getBoolean("extra_dialog_cancelable");
        this.f12311b = bundle.getBoolean("extra_dialog_is_custom");
    }

    public void e() {
        getDialog().setCanceledOnTouchOutside(true);
        getDialog().getWindow().setFlags(1024, 1024);
        getDialog().getWindow().requestFeature(1);
        getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getDialog().getWindow().setLayout(-1, -1);
        getDialog().getWindow().getDecorView().setPadding(0, 0, 0, 0);
        getDialog().getWindow().getAttributes().gravity = 119;
        getDialog().getWindow().getAttributes().width = -1;
        getDialog().getWindow().getAttributes().height = -1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (getActivity() instanceof BaseActivity) {
            this.f12310a = (BaseActivity) getActivity();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d(getArguments());
        setCancelable(this.f12313d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (getParentFragment() instanceof d4.a) {
            ((d4.a) getParentFragment()).b();
            return;
        }
        BaseActivity baseActivity = this.f12310a;
        if (baseActivity != null) {
            baseActivity.clearDialogListener();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        InterfaceC0156a dialogListener;
        super.onResume();
        if (this.f12315f) {
            return;
        }
        this.f12315f = true;
        if (getParentFragment() instanceof d4.a) {
            dialogListener = ((d4.a) getParentFragment()).c();
        } else {
            BaseActivity baseActivity = this.f12310a;
            dialogListener = baseActivity != null ? baseActivity.getDialogListener() : null;
        }
        if (dialogListener != null) {
            c(dialogListener);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        b();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.0f;
        window.setAttributes(attributes);
    }

    protected void c(InterfaceC0156a interfaceC0156a) {
    }
}
