package com.hy.syma.activity;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.arBase.ARApplication;
import d4.e0;
import d4.s0;

/* JADX INFO: loaded from: classes.dex */
public class TMPActivity1 extends ARApplication {
    private ConstraintLayout A0;
    private d4.e0 B0;
    boolean C0;
    private ImageView D0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private View f4949w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private ImageView f4950x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private ImageView f4951y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ConstraintLayout f4952z0;

    class a implements e0.e {
        a() {
        }

        @Override // d4.e0.e
        public boolean a(int i7, int i8) {
            return true;
        }
    }

    class b implements s0.x {
        b() {
        }

        @Override // d4.s0.x
        public boolean a() {
            return false;
        }

        @Override // d4.s0.x
        public boolean b() {
            return true;
        }

        @Override // d4.s0.x
        public boolean c(int i7, String str) {
            return true;
        }

        @Override // d4.s0.x
        public void d() {
        }

        @Override // d4.s0.x
        public boolean e() {
            return true;
        }

        @Override // d4.s0.x
        public boolean f(int i7, String str) {
            return true;
        }
    }

    class c implements e0.f {
        c() {
        }

        @Override // d4.e0.f
        public void a() {
        }

        @Override // d4.e0.f
        public void onClose() {
        }
    }

    private void g1(View view) {
        this.S = (TextView) findViewById(R.id.find_btn);
        this.f5903e = (ConstraintLayout) findViewById(R.id.map_parent_layout);
        this.f5904f = (ConstraintLayout) findViewById(R.id.video_layout);
        this.f5907i = (ConstraintLayout) findViewById(R.id.main_control_layout);
        this.f5908j = (FrameLayout) findViewById(R.id.main_layout);
        this.A = (ConstraintLayout.LayoutParams) this.f5903e.getLayoutParams();
        this.B = (ConstraintLayout.LayoutParams) this.f5904f.getLayoutParams();
        this.f5906h = (ConstraintLayout) findViewById(R.id.sd_info_layout);
        this.T = (ImageView) findViewById(R.id.show_radar_iv);
        this.f5905g = (ConstraintLayout) view.findViewById(R.id.main_set_layout);
        this.f4950x0 = (ImageView) view.findViewById(R.id.take_photos_img);
        this.f4949w0 = view.findViewById(R.id.main_set_img);
        this.f4951y0 = (ImageView) view.findViewById(R.id.menu_iv);
        this.D0 = (ImageView) view.findViewById(R.id.video_img);
        this.f4952z0 = (ConstraintLayout) view.findViewById(R.id.menu_layout);
        this.A0 = (ConstraintLayout) view.findViewById(R.id.remote_id_info_layout);
        this.f4950x0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ke
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5145a.i1(view2);
            }
        });
        this.f4951y0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.le
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5160a.j1(view2);
            }
        });
        this.f4949w0.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.me
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5176a.k1(view2);
            }
        });
        view.findViewById(R.id.remote_id_layout).setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ne
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5192a.l1(view2);
            }
        });
        this.f5905g.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.oe
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5208a.m1(view2);
            }
        });
        G0();
    }

    private void h1() {
        if (this.B0 == null) {
            d4.e0 e0Var = new d4.e0(this);
            this.B0 = e0Var;
            e0Var.i(this.f5905g);
            this.B0.l(new a());
            this.B0.p(new b());
            this.B0.o(new c());
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_new_main_70);
        g1(getWindow().getDecorView());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        this.f5910l = displayMetrics.widthPixels;
        this.f5911m = displayMetrics.heightPixels;
    }

    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void m1(View view) {
        switch (view.getId()) {
            case R.id.main_layout /* 2131297053 */:
                C0();
                return;
            case R.id.main_set_img /* 2131297058 */:
                h1();
                this.B0.q();
                return;
            case R.id.menu_iv /* 2131297129 */:
                if (this.f4952z0.getVisibility() == 0) {
                    this.f4952z0.setVisibility(4);
                    return;
                } else {
                    this.f4952z0.setVisibility(0);
                    return;
                }
            case R.id.remote_id_layout /* 2131297366 */:
                if (this.A0.getVisibility() == 0) {
                    this.A0.setVisibility(4);
                } else {
                    this.A0.setVisibility(0);
                }
                break;
            case R.id.take_photos_img /* 2131297652 */:
                break;
            default:
                return;
        }
        boolean z7 = !this.C0;
        this.C0 = z7;
        if (z7) {
            this.f4950x0.setSelected(false);
            this.D0.setImageResource(R$drawable.wf31_takephoto);
        } else {
            this.f4950x0.setSelected(true);
            this.D0.setImageResource(R.drawable.src_camera790);
        }
    }
}
