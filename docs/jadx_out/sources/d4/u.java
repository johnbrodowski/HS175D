package d4;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.view.AdjustSizeConstraintLayout;
import u4.a;

/* JADX INFO: loaded from: classes.dex */
public class u extends u4.a {
    private com.hy.syma.helper.i G;
    private f H;
    private int I;
    private float J;
    private float K;
    private View N;
    private View O;
    private View P;
    private View Q;
    private View R;
    private View S;
    private View T;
    private View U;
    private View V;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EditText f7544g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private EditText f7545h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SeekBar f7546i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private SeekBar f7547j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f7548k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ImageView f7549l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ImageView f7550m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageView f7551n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f7552o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f7553p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f7554q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private AdjustSizeConstraintLayout f7555r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f7556s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f7557t;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f7562y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f7563z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f7558u = 100;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f7559v = 350;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f7560w = 30;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f7561x = 30;
    private boolean A = false;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;
    private boolean E = true;
    private boolean F = false;
    private TextWatcher L = new d();
    private TextWatcher M = new e();

    class a implements AdjustSizeConstraintLayout.a {
        a() {
        }

        @Override // com.hy.syma.view.AdjustSizeConstraintLayout.a
        public void a(int i7) {
            u.this.H();
            u.this.I();
        }

        @Override // com.hy.syma.view.AdjustSizeConstraintLayout.a
        public void b(int i7) {
            u.this.H();
            u.this.I();
        }
    }

    class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i7, KeyEvent keyEvent) {
            StringBuilder sb = new StringBuilder();
            sb.append("event ");
            sb.append(i7);
            sb.append(" ");
            sb.append(keyEvent != null ? keyEvent.toString() : "");
            Log.w("onCreateView", sb.toString());
            u.this.H();
            return false;
        }
    }

    class c implements TextView.OnEditorActionListener {
        c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i7, KeyEvent keyEvent) {
            StringBuilder sb = new StringBuilder();
            sb.append("onEditorAction ");
            sb.append(i7);
            sb.append(" ");
            sb.append(keyEvent != null ? keyEvent.toString() : "");
            Log.w("onCreateView", sb.toString());
            u.this.I();
            return false;
        }
    }

    public interface f {
        void a(double d8, double d9);

        void b(int i7, int i8, boolean z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H() {
        if (this.f7544g.getText().toString().isEmpty()) {
            this.f7544g.setText(this.f7560w + "");
            return;
        }
        int i7 = Integer.parseInt(this.f7544g.getText().toString());
        if (i7 > this.f7558u) {
            this.f7544g.setText(this.f7558u + "");
            this.f7546i.setProgress(this.f7558u);
            return;
        }
        if (i7 >= this.f7560w) {
            this.f7546i.setProgress(i7);
            return;
        }
        this.f7544g.setText(this.f7560w + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        if (this.f7545h.getText().toString().isEmpty()) {
            this.f7545h.setText(this.f7561x + "");
            return;
        }
        int i7 = Integer.parseInt(this.f7545h.getText().toString());
        if (i7 > this.f7559v) {
            this.f7545h.setText(this.f7559v + "");
            return;
        }
        if (i7 >= this.f7561x) {
            this.f7547j.setProgress(i7);
            return;
        }
        this.f7545h.setText(this.f7561x + "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void z(View view) {
        StringBuilder sb;
        StringBuilder sb2;
        StringBuilder sb3;
        StringBuilder sb4;
        switch (view.getId()) {
            case R.id.find_btn /* 2131296667 */:
                com.hy.syma.helper.i iVar = this.G;
                iVar.k(iVar.f5837c);
                dismiss();
                f fVar = this.H;
                if (fVar != null) {
                    fVar.a(this.J, this.K);
                }
                break;
            case R.id.iv_height_plus /* 2131296902 */:
                if (!this.f7544g.getText().toString().isEmpty()) {
                    int i7 = Integer.parseInt(this.f7544g.getText().toString());
                    this.I = i7;
                    EditText editText = this.f7544g;
                    if (i7 + 1 <= this.f7558u) {
                        sb = new StringBuilder();
                        sb.append(this.I + 1);
                    } else {
                        sb = new StringBuilder();
                        sb.append(this.f7558u);
                    }
                    sb.append("");
                    editText.setText(sb.toString());
                    com.hy.syma.helper.i iVar2 = this.G;
                    iVar2.k(iVar2.f5837c);
                }
                break;
            case R.id.iv_height_sub /* 2131296903 */:
                if (!this.f7544g.getText().toString().isEmpty()) {
                    int i8 = Integer.parseInt(this.f7544g.getText().toString());
                    this.I = i8;
                    EditText editText2 = this.f7544g;
                    if (i8 - 1 >= this.f7561x) {
                        sb2 = new StringBuilder();
                        sb2.append(this.I - 1);
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(this.f7561x);
                    }
                    sb2.append("");
                    editText2.setText(sb2.toString());
                    com.hy.syma.helper.i iVar3 = this.G;
                    iVar3.k(iVar3.f5837c);
                }
                break;
            case R.id.iv_radius_plus /* 2131296916 */:
                if (!this.f7545h.getText().toString().isEmpty()) {
                    int i9 = Integer.parseInt(this.f7545h.getText().toString());
                    this.I = i9;
                    EditText editText3 = this.f7545h;
                    if (i9 + 1 <= this.f7559v) {
                        sb3 = new StringBuilder();
                        sb3.append(this.I + 1);
                    } else {
                        sb3 = new StringBuilder();
                        sb3.append(this.f7559v);
                    }
                    sb3.append("");
                    editText3.setText(sb3.toString());
                    com.hy.syma.helper.i iVar4 = this.G;
                    iVar4.k(iVar4.f5837c);
                }
                break;
            case R.id.iv_radius_sub /* 2131296917 */:
                if (!this.f7545h.getText().toString().isEmpty()) {
                    int i10 = Integer.parseInt(this.f7545h.getText().toString());
                    this.I = i10;
                    EditText editText4 = this.f7545h;
                    if (i10 - 1 >= this.f7561x) {
                        sb4 = new StringBuilder();
                        sb4.append(this.I - 1);
                    } else {
                        sb4 = new StringBuilder();
                        sb4.append(this.f7561x);
                    }
                    sb4.append("");
                    editText4.setText(sb4.toString());
                    com.hy.syma.helper.i iVar5 = this.G;
                    iVar5.k(iVar5.f5837c);
                }
                break;
            case R.id.novice_mode_iv /* 2131297242 */:
                boolean z7 = !this.E;
                this.E = z7;
                L(z7, true);
                break;
            case R.id.tips_closs_btn /* 2131297694 */:
                com.hy.syma.helper.i iVar6 = this.G;
                iVar6.k(iVar6.f5837c);
                dismiss();
                if (this.H != null) {
                    H();
                    I();
                    this.H.b(!this.f7544g.getText().toString().isEmpty() ? Integer.parseInt(this.f7544g.getText().toString()) : this.f7561x, !this.f7545h.getText().toString().isEmpty() ? Integer.parseInt(this.f7545h.getText().toString()) : this.f7561x, this.E);
                }
                break;
        }
    }

    private void L(boolean z7, boolean z8) {
        if (z7) {
            this.f7548k.setImageResource(R$drawable.btn_switch);
            this.f7544g.setText(this.f7560w + "");
            this.f7545h.setText(this.f7561x + "");
            this.f7544g.setEnabled(false);
            this.f7545h.setEnabled(false);
            this.f7546i.setEnabled(false);
            this.f7547j.setEnabled(false);
            this.f7549l.setEnabled(false);
            this.f7551n.setEnabled(false);
            this.f7550m.setEnabled(false);
            this.f7552o.setEnabled(false);
            return;
        }
        this.f7548k.setImageResource(R$drawable.btn_btn_switch_pre);
        if (z8) {
            this.f7544g.setText(this.f7558u + "");
            this.f7545h.setText(this.f7559v + "");
        }
        this.f7544g.setEnabled(true);
        this.f7545h.setEnabled(true);
        this.f7546i.setEnabled(true);
        this.f7547j.setEnabled(true);
        this.f7549l.setEnabled(true);
        this.f7551n.setEnabled(true);
        this.f7550m.setEnabled(true);
        this.f7552o.setEnabled(true);
    }

    private void s(View view) {
        this.f7544g = (EditText) view.findViewById(R.id.max_hight_edit);
        this.f7545h = (EditText) view.findViewById(R.id.max_radius_edit);
        this.f7546i = (SeekBar) view.findViewById(R.id.max_hight_seekber);
        this.f7547j = (SeekBar) view.findViewById(R.id.max_radius_seekber);
        this.f7548k = (ImageView) view.findViewById(R.id.novice_mode_iv);
        this.f7549l = (ImageView) view.findViewById(R.id.iv_height_sub);
        this.f7550m = (ImageView) view.findViewById(R.id.iv_height_plus);
        this.f7551n = (ImageView) view.findViewById(R.id.iv_radius_sub);
        this.f7552o = (ImageView) view.findViewById(R.id.iv_radius_plus);
        this.f7553p = (TextView) view.findViewById(R.id.lon_lat_context);
        this.f7554q = (TextView) view.findViewById(R.id.find_btn);
        this.f7555r = (AdjustSizeConstraintLayout) view.findViewById(R.id.constraint_layout);
        this.f7556s = (TextView) view.findViewById(R.id.max_radius_scope_tv);
        this.f7557t = (TextView) view.findViewById(R.id.max_height_scope_tv);
        this.N = view.findViewById(R.id.tips_closs_btn);
        this.O = view.findViewById(R.id.constraint_layout);
        this.P = view.findViewById(R.id.novice_mode_iv);
        this.Q = view.findViewById(R.id.iv_height_sub);
        this.R = view.findViewById(R.id.iv_radius_sub);
        this.S = view.findViewById(R.id.iv_height_plus);
        this.T = view.findViewById(R.id.iv_radius_plus);
        this.U = view.findViewById(R.id.find_btn);
        this.V = view.findViewById(R.id.def_point_bg);
        this.N.setOnClickListener(new View.OnClickListener() { // from class: d4.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7446a.w(view2);
            }
        });
        this.O.setOnClickListener(new View.OnClickListener() { // from class: d4.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7448a.x(view2);
            }
        });
        this.P.setOnClickListener(new View.OnClickListener() { // from class: d4.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7450a.y(view2);
            }
        });
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: d4.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7452a.z(view2);
            }
        });
        this.R.setOnClickListener(new View.OnClickListener() { // from class: d4.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7454a.A(view2);
            }
        });
        this.S.setOnClickListener(new View.OnClickListener() { // from class: d4.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7456a.B(view2);
            }
        });
        this.T.setOnClickListener(new View.OnClickListener() { // from class: d4.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7458a.D(view2);
            }
        });
        this.U.setOnClickListener(new View.OnClickListener() { // from class: d4.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7460a.E(view2);
            }
        });
        this.V.setOnClickListener(new View.OnClickListener() { // from class: d4.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f7534a.G(view2);
            }
        });
    }

    private void v() {
        int i7 = this.F ? R.string.scope_ft : R.string.scope_m;
        this.f7557t.setText(String.format(getString(i7), Integer.valueOf(this.f7560w), Integer.valueOf(this.f7558u)));
        this.f7556s.setText(String.format(getString(i7), Integer.valueOf(this.f7561x), Integer.valueOf(this.f7559v)));
        this.f7553p.setText("(" + this.K + "," + this.J + ")");
        this.f7544g.setText(String.valueOf(this.f7562y));
        EditText editText = this.f7545h;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7563z);
        sb.append("");
        editText.setText(sb.toString());
        this.f7555r.setSoftKeyBoardListener(new a());
        this.f7544g.addTextChangedListener(this.L);
        this.f7544g.setOnEditorActionListener(new b());
        this.f7545h.addTextChangedListener(this.M);
        this.f7545h.setOnEditorActionListener(new c());
    }

    public void K(f fVar) {
        this.H = fVar;
    }

    public void M(boolean z7) {
        this.F = z7;
    }

    @Override // u4.a
    protected void c(a.InterfaceC0156a interfaceC0156a) {
        super.c(interfaceC0156a);
    }

    @Override // u4.a, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G = com.hy.syma.helper.i.e(getContext());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_fly_setting, viewGroup, false);
        s(viewInflate);
        this.f7562y = getArguments().getInt("def_height");
        this.f7563z = getArguments().getInt("def_radius");
        this.E = getArguments().getBoolean("isNoviceMode");
        this.J = getArguments().getFloat("lat");
        this.K = getArguments().getFloat("lon");
        if (this.F) {
            this.f7560w = (int) (((double) this.f7560w) * 3.2808399200439453d);
            this.f7561x = (int) (((double) this.f7561x) * 3.2808399200439453d);
        }
        Log.d("FlySetFragment", "initData:" + this.f7562y + "; " + this.f7563z);
        e();
        v();
        L(this.E, false);
        this.f7544g.setImeOptions(268435456);
        this.f7545h.setImeOptions(268435456);
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    public void t(int i7, int i8, boolean z7, double d8, double d9) {
        Log.i("FlySetFragment", "initData:" + i7 + "; " + i8);
        Bundle bundle = new Bundle();
        bundle.putInt("def_height", i7);
        bundle.putInt("def_radius", i8);
        bundle.putBoolean("isNoviceMode", z7);
        bundle.putFloat("lat", (float) d8);
        bundle.putFloat("lon", (float) d9);
        setArguments(bundle);
    }

    public void u(int i7, int i8) {
        if (this.F) {
            this.f7558u = (int) (((double) i7) * 3.2808399200439453d);
            this.f7559v = (int) (((double) i8) * 3.2808399200439453d);
        } else {
            this.f7558u = i7;
            this.f7559v = i8;
        }
    }

    class d implements TextWatcher {
        d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() > 6) {
                editable.delete(6, editable.length());
                return;
            }
            if (editable.length() <= 1 || Integer.parseInt(editable.toString()) <= u.this.f7558u) {
                return;
            }
            editable.clear();
            editable.append((CharSequence) (u.this.f7558u + ""));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }
    }

    class e implements TextWatcher {
        e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() > 6) {
                editable.delete(6, editable.length());
                return;
            }
            if (editable.length() <= 1 || Integer.parseInt(editable.toString()) <= u.this.f7559v) {
                return;
            }
            editable.clear();
            editable.append((CharSequence) (u.this.f7559v + ""));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        }
    }
}
