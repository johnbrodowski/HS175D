package zendesk.belvedere;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class KeyboardHelper extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f13369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f13370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EditText f13371g;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ EditText f13372a;

        a(EditText editText) {
            this.f13372a = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            InputMethodManager inputMethodManager;
            if (!this.f13372a.requestFocus() || (inputMethodManager = (InputMethodManager) this.f13372a.getContext().getSystemService("input_method")) == null) {
                return;
            }
            inputMethodManager.showSoftInput(this.f13372a, 1);
        }
    }

    private class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f13373a;

        /* synthetic */ b(KeyboardHelper keyboardHelper, Activity activity, a aVar) {
            this(activity);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int iJ = KeyboardHelper.this.j(this.f13373a);
            KeyboardHelper.this.f13368d = iJ > 0;
            if (iJ > 0 && KeyboardHelper.this.f13367c != iJ) {
                KeyboardHelper.this.f13367c = iJ;
                if (KeyboardHelper.this.f13370f != null) {
                    KeyboardHelper.this.f13370f.a(iJ);
                }
            }
            if (KeyboardHelper.this.f13369e == null || iJ <= 0) {
                KeyboardHelper.this.m();
            } else {
                KeyboardHelper.this.n();
            }
        }

        private b(Activity activity) {
            this.f13373a = activity;
        }
    }

    public interface c {
        void onKeyboardDismissed();

        void onKeyboardVisible();
    }

    interface d {
        void a(int i7);
    }

    private KeyboardHelper(Activity activity) {
        super(activity);
        this.f13366b = -1;
        this.f13367c = -1;
        this.f13368d = false;
        this.f13369e = new ArrayList();
        this.f13365a = getStatusBarHeight();
        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(zendesk.belvedere.ui.R$dimen.belvedere_dummy_edit_text_size);
        setLayoutParams(new ViewGroup.LayoutParams(dimensionPixelSize, dimensionPixelSize));
        EditText editText = new EditText(activity);
        this.f13371g = editText;
        editText.setFocusable(true);
        this.f13371g.setFocusableInTouchMode(true);
        this.f13371g.setVisibility(0);
        this.f13371g.setImeOptions(268435456);
        this.f13371g.setInputType(16384);
        addView(this.f13371g);
        activity.getWindow().getDecorView().findViewById(R.id.content).getViewTreeObserver().addOnGlobalLayoutListener(new b(this, activity, null));
    }

    private int getCachedInset() {
        if (this.f13366b == -1) {
            this.f13366b = getViewInset();
        }
        return this.f13366b;
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private int getViewInset() {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            if (obj == null) {
                return 0;
            }
            Field declaredField2 = obj.getClass().getDeclaredField("mStableInsets");
            declaredField2.setAccessible(true);
            return ((Rect) declaredField2.get(obj)).bottom;
        } catch (Exception unused) {
            return 0;
        }
    }

    private int getViewPortHeight() {
        return (getRootView().getHeight() - this.f13365a) - getCachedInset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int j(Activity activity) {
        Rect rect = new Rect();
        activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        return getViewPortHeight() - (rect.bottom - rect.top);
    }

    static void k(Activity activity) {
        InputMethodManager inputMethodManager;
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null || (inputMethodManager = (InputMethodManager) currentFocus.getContext().getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public static KeyboardHelper l(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            if (viewGroup.getChildAt(i7) instanceof KeyboardHelper) {
                return (KeyboardHelper) viewGroup.getChildAt(i7);
            }
        }
        KeyboardHelper keyboardHelper = new KeyboardHelper(activity);
        viewGroup.addView(keyboardHelper);
        return keyboardHelper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        for (WeakReference weakReference : this.f13369e) {
            if (weakReference.get() != null) {
                ((c) weakReference.get()).onKeyboardDismissed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        for (WeakReference weakReference : this.f13369e) {
            if (weakReference.get() != null) {
                ((c) weakReference.get()).onKeyboardVisible();
            }
        }
    }

    static void o(EditText editText) {
        editText.post(new a(editText));
    }

    public EditText getInputTrap() {
        return this.f13371g;
    }

    public int getKeyboardHeight() {
        return this.f13367c;
    }

    public void i(c cVar) {
        this.f13369e.add(new WeakReference(cVar));
    }

    void setKeyboardHeightListener(d dVar) {
        this.f13370f = dVar;
    }
}
