package zendesk.belvedere;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.PopupWindow;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import zendesk.belvedere.BelvedereUi;
import zendesk.belvedere.KeyboardHelper;
import zendesk.belvedere.e;

/* JADX INFO: loaded from: classes2.dex */
class n extends PopupWindow implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f13466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zendesk.belvedere.e f13467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f13468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private KeyboardHelper f13469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f13470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f13471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f13472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f13473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FloatingActionMenu f13474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private RecyclerView f13475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Toolbar f13476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BottomSheetBehavior f13477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Activity f13478m;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f13479a;

        a(boolean z7) {
            this.f13479a = z7;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f13479a) {
                n.this.dismiss();
            } else {
                n.this.f13477l.U(4);
            }
        }
    }

    class b extends BottomSheetBehavior.g {
        b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void a(View view, float f7) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void b(View view, int i7) {
            if (i7 != 5) {
                return;
            }
            n.this.dismiss();
        }
    }

    class c implements KeyboardHelper.d {
        c() {
        }

        @Override // zendesk.belvedere.KeyboardHelper.d
        public void a(int i7) {
            if (i7 != n.this.f13477l.B()) {
                n.this.f13477l.Q(n.this.f13470e.getPaddingTop() + n.this.f13469d.getKeyboardHeight());
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            n.this.f13466a.o();
            n.this.dismiss();
        }
    }

    class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f13484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f13485b;

        e(List list, Activity activity) {
            this.f13484a = list;
            this.f13485b = activity;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            Iterator it = this.f13484a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    n.this.dismiss();
                    break;
                }
                View viewFindViewById = this.f13485b.findViewById(((Integer) it.next()).intValue());
                if (viewFindViewById != null) {
                    Rect rect = new Rect();
                    viewFindViewById.getGlobalVisibleRect(rect);
                    boolean z7 = false;
                    boolean z8 = rawX >= rect.left && rawX <= rect.right;
                    if (rawY >= rect.top && rawY <= rect.bottom) {
                        z7 = true;
                    }
                    if (z8 && z7) {
                        this.f13485b.dispatchTouchEvent(MotionEvent.obtain(motionEvent));
                        break;
                    }
                }
            }
            return true;
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Window f13487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ValueAnimator f13488b;

        f(Window window, ValueAnimator valueAnimator) {
            this.f13487a = window;
            this.f13488b = valueAnimator;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f13487a.setStatusBarColor(((Integer) this.f13488b.getAnimatedValue()).intValue());
        }
    }

    private class g extends CoordinatorLayout.Behavior {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f13490a;

        /* synthetic */ g(n nVar, boolean z7, a aVar) {
            this(z7);
        }

        private void a(int i7, float f7, int i8, View view) {
            float f8 = i7;
            float f9 = f8 - (f7 * f8);
            float f10 = i8;
            if (f9 <= f10) {
                v.g(n.this.getContentView(), true);
                view.setAlpha(1.0f - (f9 / f10));
                view.setY(f9);
            } else {
                v.g(n.this.getContentView(), false);
            }
            n.this.w(f7);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2.getId() == zendesk.belvedere.ui.R$id.bottom_sheet;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            int height = coordinatorLayout.getHeight() - n.this.f13477l.B();
            float height2 = ((coordinatorLayout.getHeight() - view2.getY()) - n.this.f13477l.B()) / height;
            a(height, height2, ViewCompat.getMinimumHeight(n.this.f13476k), view);
            if (!this.f13490a) {
                return true;
            }
            n.this.f13466a.k(coordinatorLayout.getHeight(), height, height2);
            return true;
        }

        private g(boolean z7) {
            this.f13490a = z7;
        }
    }

    private n(Activity activity, View view, zendesk.belvedere.d dVar, BelvedereUi.UiConfig uiConfig) {
        super(view, -1, -1, false);
        setInputMethodMode(2);
        setFocusable(true);
        setTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setOutsideTouchable(true);
        p(view);
        this.f13478m = activity;
        this.f13467b = new zendesk.belvedere.e();
        this.f13469d = dVar.e();
        this.f13468c = uiConfig.D();
        l lVar = new l(new i(view.getContext(), uiConfig), this, dVar);
        this.f13466a = lVar;
        lVar.i();
    }

    private void p(View view) {
        this.f13470e = view.findViewById(zendesk.belvedere.ui.R$id.bottom_sheet);
        this.f13471f = view.findViewById(zendesk.belvedere.ui.R$id.dismiss_area);
        this.f13475j = (RecyclerView) view.findViewById(zendesk.belvedere.ui.R$id.image_list);
        this.f13476k = (Toolbar) view.findViewById(zendesk.belvedere.ui.R$id.image_stream_toolbar);
        this.f13472g = view.findViewById(zendesk.belvedere.ui.R$id.image_stream_toolbar_container);
        this.f13473h = view.findViewById(zendesk.belvedere.ui.R$id.image_stream_compat_shadow);
        this.f13474i = (FloatingActionMenu) view.findViewById(zendesk.belvedere.ui.R$id.floating_action_menu);
    }

    private void q(boolean z7) {
        ViewCompat.setElevation(this.f13475j, this.f13470e.getContext().getResources().getDimensionPixelSize(zendesk.belvedere.ui.R$dimen.belvedere_bottom_sheet_elevation));
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(this.f13470e);
        this.f13477l = bottomSheetBehaviorY;
        bottomSheetBehaviorY.o(new b());
        v.g(getContentView(), false);
        if (z7) {
            this.f13477l.T(true);
            this.f13477l.U(3);
            KeyboardHelper.k(this.f13478m);
        } else {
            this.f13477l.Q(this.f13470e.getPaddingTop() + this.f13469d.getKeyboardHeight());
            this.f13477l.U(4);
            this.f13469d.setKeyboardHeightListener(new c());
        }
        this.f13475j.setClickable(true);
        this.f13470e.setVisibility(0);
    }

    private void r(FloatingActionMenu floatingActionMenu) {
        floatingActionMenu.setOnSendClickListener(new d());
    }

    private void s(Activity activity, List list) {
        this.f13471f.setOnTouchListener(new e(list, activity));
    }

    private void t(zendesk.belvedere.e eVar) {
        this.f13475j.setLayoutManager(new StaggeredGridLayoutManager(this.f13470e.getContext().getResources().getInteger(zendesk.belvedere.ui.R$integer.belvedere_image_stream_column_count), 1));
        this.f13475j.setHasFixedSize(true);
        this.f13475j.setDrawingCacheEnabled(true);
        this.f13475j.setDrawingCacheQuality(1048576);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setSupportsChangeAnimations(false);
        this.f13475j.setItemAnimator(defaultItemAnimator);
        this.f13475j.setAdapter(eVar);
    }

    private void u(boolean z7) {
        this.f13476k.setNavigationIcon(zendesk.belvedere.ui.R$drawable.belvedere_ic_close);
        this.f13476k.setNavigationContentDescription(zendesk.belvedere.ui.R$string.belvedere_toolbar_desc_collapse);
        this.f13476k.setBackgroundColor(-1);
        this.f13476k.setNavigationOnClickListener(new a(z7));
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) this.f13472g.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.setBehavior(new g(this, !z7, null));
        }
    }

    static n v(Activity activity, ViewGroup viewGroup, zendesk.belvedere.d dVar, BelvedereUi.UiConfig uiConfig) {
        n nVar = new n(activity, LayoutInflater.from(activity).inflate(zendesk.belvedere.ui.R$layout.belvedere_image_stream, viewGroup, false), dVar, uiConfig);
        nVar.showAtLocation(viewGroup, 48, 0, 0);
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(float f7) {
        int color = this.f13476k.getResources().getColor(zendesk.belvedere.ui.R$color.belvedere_image_stream_status_bar_color);
        int iA = v.a(this.f13476k.getContext(), zendesk.belvedere.ui.R$attr.colorPrimaryDark);
        boolean z7 = f7 == 1.0f;
        Window window = this.f13478m.getWindow();
        if (!z7) {
            window.setStatusBarColor(iA);
        } else if (window.getStatusBarColor() == iA) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(iA), Integer.valueOf(color));
            valueAnimatorOfObject.setDuration(100L);
            valueAnimatorOfObject.addUpdateListener(new f(window, valueAnimatorOfObject));
            valueAnimatorOfObject.start();
        }
        View decorView = window.getDecorView();
        if (z7) {
            decorView.setSystemUiVisibility(8192);
        } else {
            decorView.setSystemUiVisibility(0);
        }
    }

    @Override // zendesk.belvedere.k
    public void a(MediaIntent mediaIntent, zendesk.belvedere.d dVar) {
        mediaIntent.E(dVar);
    }

    @Override // zendesk.belvedere.k
    public void b(int i7) {
        Toast.makeText(this.f13478m, i7, 0).show();
    }

    @Override // zendesk.belvedere.k
    public boolean c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        if (this.f13478m.isInMultiWindowMode() || this.f13478m.isInPictureInPictureMode() || this.f13478m.getResources().getConfiguration().keyboard != 1) {
            return true;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f13478m.getSystemService("accessibility");
        return (accessibilityManager == null || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(47)) == null || enabledAccessibilityServiceList.size() <= 0) ? false : true;
    }

    @Override // zendesk.belvedere.k
    public void d(boolean z7) {
        t(this.f13467b);
        u(z7);
        q(z7);
        s(this.f13478m, this.f13468c);
        r(this.f13474i);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        super.dismiss();
        w(0.0f);
        this.f13466a.g();
    }

    @Override // zendesk.belvedere.k
    public void e(int i7) {
        if (i7 <= 0) {
            this.f13476k.setTitle(zendesk.belvedere.ui.R$string.belvedere_image_stream_title);
        } else {
            this.f13476k.setTitle(String.format(Locale.getDefault(), "%s (%d)", this.f13478m.getString(zendesk.belvedere.ui.R$string.belvedere_image_stream_title), Integer.valueOf(i7)));
        }
    }

    @Override // zendesk.belvedere.k
    public void f(int i7) {
        if (i7 == 0) {
            this.f13474i.g();
        } else {
            this.f13474i.l();
        }
    }

    @Override // zendesk.belvedere.k
    public void g(List list, List list2, boolean z7, boolean z8, e.b bVar) {
        if (!z7) {
            KeyboardHelper.o(this.f13469d.getInputTrap());
        }
        ViewGroup.LayoutParams layoutParams = this.f13470e.getLayoutParams();
        layoutParams.height = -1;
        this.f13470e.setLayoutParams(layoutParams);
        if (z8) {
            this.f13467b.a(h.a(bVar));
        }
        this.f13467b.b(h.b(list, bVar, this.f13470e.getContext()));
        this.f13467b.c(list2);
        this.f13467b.notifyDataSetChanged();
    }

    @Override // zendesk.belvedere.k
    public void h(View.OnClickListener onClickListener) {
        FloatingActionMenu floatingActionMenu = this.f13474i;
        if (floatingActionMenu != null) {
            floatingActionMenu.c(zendesk.belvedere.ui.R$drawable.belvedere_ic_file, zendesk.belvedere.ui.R$id.belvedere_fam_item_documents, zendesk.belvedere.ui.R$string.belvedere_fam_desc_open_gallery, onClickListener);
        }
    }

    @Override // zendesk.belvedere.k
    public void i(View.OnClickListener onClickListener) {
        FloatingActionMenu floatingActionMenu = this.f13474i;
        if (floatingActionMenu != null) {
            floatingActionMenu.c(zendesk.belvedere.ui.R$drawable.belvedere_ic_collections, zendesk.belvedere.ui.R$id.belvedere_fam_item_google_photos, zendesk.belvedere.ui.R$string.belvedere_fam_desc_open_google_photos, onClickListener);
        }
    }
}
