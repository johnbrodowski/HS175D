package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class g<S> extends DialogFragment {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final Object f1959r = "CONFIRM_BUTTON_TAG";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final Object f1960s = "CANCEL_BUTTON_TAG";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final Object f1961t = "TOGGLE_BUTTON_TAG";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashSet f1962a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f1963b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedHashSet f1964c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f1965d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DateSelector f1967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l f1968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CalendarConstraints f1969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f f1970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f1972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f1973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f1974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f1975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CheckableImageButton f1976o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private v2.h f1977p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Button f1978q;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = g.this.f1962a.iterator();
            if (!it.hasNext()) {
                g.this.dismiss();
            } else {
                h.c.a(it.next());
                g.this.n();
                throw null;
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = g.this.f1963b.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            g.this.dismiss();
        }
    }

    class c extends k {
        c() {
        }

        @Override // com.google.android.material.datepicker.k
        public void a() {
            g.this.f1978q.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.k
        public void b(Object obj) {
            g.this.u();
            g.this.f1978q.setEnabled(g.this.f1967f.l());
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.f1978q.setEnabled(g.this.f1967f.l());
            g.this.f1976o.toggle();
            g gVar = g.this;
            gVar.v(gVar.f1976o);
            g.this.t();
        }
    }

    private static Drawable j(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AppCompatResources.getDrawable(context, R$drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], AppCompatResources.getDrawable(context, R$drawable.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    private static int k(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.mtrl_calendar_days_of_week_height);
        int i7 = i.f1987f;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_height) * i7) + ((i7 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_bottom_padding);
    }

    private static int m(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_content_padding);
        int i7 = Month.C().f1875d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(R$dimen.mtrl_calendar_day_width) * i7) + ((i7 - 1) * resources.getDimensionPixelOffset(R$dimen.mtrl_calendar_month_horizontal_padding));
    }

    private int o(Context context) {
        int i7 = this.f1966e;
        return i7 != 0 ? i7 : this.f1967f.h(context);
    }

    private void p(Context context) {
        this.f1976o.setTag(f1961t);
        this.f1976o.setImageDrawable(j(context));
        this.f1976o.setChecked(this.f1974m != 0);
        ViewCompat.setAccessibilityDelegate(this.f1976o, null);
        v(this.f1976o);
        this.f1976o.setOnClickListener(new d());
    }

    static boolean q(Context context) {
        return s(context, R.attr.windowFullscreen);
    }

    static boolean r(Context context) {
        return s(context, R$attr.nestedScrollable);
    }

    static boolean s(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(s2.b.c(context, R$attr.materialCalendarStyle, f.class.getCanonicalName()), new int[]{i7});
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        int iO = o(requireContext());
        this.f1970i = f.s(this.f1967f, iO, this.f1969h);
        this.f1968g = this.f1976o.isChecked() ? h.d(this.f1967f, iO, this.f1969h) : this.f1970i;
        u();
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R$id.mtrl_calendar_frame, this.f1968g);
        fragmentTransactionBeginTransaction.commitNow();
        this.f1968g.b(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        String strL = l();
        this.f1975n.setContentDescription(String.format(getString(R$string.mtrl_picker_announce_current_selection), strL));
        this.f1975n.setText(strL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(CheckableImageButton checkableImageButton) {
        this.f1976o.setContentDescription(this.f1976o.isChecked() ? checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R$string.mtrl_picker_toggle_to_text_input_mode));
    }

    public String l() {
        return this.f1967f.g(getContext());
    }

    public final Object n() {
        return this.f1967f.q();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f1964c.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f1966e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f1967f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f1969h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f1971j = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f1972k = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f1974m = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), o(requireContext()));
        Context context = dialog.getContext();
        this.f1973l = q(context);
        int iC = s2.b.c(context, R$attr.colorSurface, g.class.getCanonicalName());
        v2.h hVar = new v2.h(context, null, R$attr.materialCalendarStyle, R$style.Widget_MaterialComponents_MaterialCalendar);
        this.f1977p = hVar;
        hVar.P(context);
        this.f1977p.a0(ColorStateList.valueOf(iC));
        this.f1977p.Z(ViewCompat.getElevation(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f1973l ? R$layout.mtrl_picker_fullscreen : R$layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f1973l) {
            viewInflate.findViewById(R$id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(R$id.mtrl_calendar_main_pane);
            View viewFindViewById2 = viewInflate.findViewById(R$id.mtrl_calendar_frame);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(m(context), -1));
            viewFindViewById2.setMinimumHeight(k(requireContext()));
        }
        TextView textView = (TextView) viewInflate.findViewById(R$id.mtrl_picker_header_selection_text);
        this.f1975n = textView;
        ViewCompat.setAccessibilityLiveRegion(textView, 1);
        this.f1976o = (CheckableImageButton) viewInflate.findViewById(R$id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.mtrl_picker_title_text);
        CharSequence charSequence = this.f1972k;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f1971j);
        }
        p(context);
        this.f1978q = (Button) viewInflate.findViewById(R$id.confirm_button);
        if (this.f1967f.l()) {
            this.f1978q.setEnabled(true);
        } else {
            this.f1978q.setEnabled(false);
        }
        this.f1978q.setTag(f1959r);
        this.f1978q.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(R$id.cancel_button);
        button.setTag(f1960s);
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f1965d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f1966e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f1967f);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.f1969h);
        if (this.f1970i.o() != null) {
            bVar.b(this.f1970i.o().f1877f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f1971j);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f1972k);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f1973l) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f1977p);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f1977p, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new m2.a(requireDialog(), rect));
        }
        t();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        this.f1968g.c();
        super.onStop();
    }
}
