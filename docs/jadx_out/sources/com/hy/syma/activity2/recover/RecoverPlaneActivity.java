package com.hy.syma.activity2.recover;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.map.MapActivity;
import t4.a0;
import t4.d0;

/* JADX INFO: loaded from: classes.dex */
public class RecoverPlaneActivity extends MapActivity {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final String f5519d0 = "RecoverPlaneActivity";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final int f5520e0 = 1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private ImageView f5521f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ImageView f5522g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private ImageView f5523h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private ImageView f5524i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private ImageView f5525j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f5526k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private Guideline f5527l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private Guideline f5528m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private ConstraintLayout f5529n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CardView f5530o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private SettingHelper f5531p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private View f5532q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private View f5533r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private View f5534s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private View f5535t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private View f5536u0;

    private void M0(View view) {
        this.f5521f0 = (ImageView) view.findViewById(R.id.search_cancel_img);
        this.f5522g0 = (ImageView) view.findViewById(R.id.find_by_map);
        this.f5523h0 = (ImageView) view.findViewById(R.id.search_invalidate_img);
        this.f5524i0 = (ImageView) view.findViewById(R.id.search_phone_img);
        this.f5525j0 = (ImageView) view.findViewById(R.id.search_plane_img);
        this.f5526k0 = (TextView) view.findViewById(R.id.search_position_tv);
        this.f5527l0 = (Guideline) view.findViewById(R.id.line_search_7);
        this.f5528m0 = (Guideline) view.findViewById(R.id.line_search_3);
        this.f5529n0 = (ConstraintLayout) view.findViewById(R.id.search_plane_layout);
        this.f5530o0 = (CardView) view.findViewById(R.id.card_view);
        this.f5532q0 = view.findViewById(R.id.search_cancel_img);
        this.f5533r0 = view.findViewById(R.id.find_by_map);
        this.f5534s0 = view.findViewById(R.id.search_invalidate_img);
        this.f5535t0 = view.findViewById(R.id.search_phone_img);
        this.f5536u0 = view.findViewById(R.id.search_plane_img);
        this.f5532q0.setOnClickListener(new View.OnClickListener() { // from class: m3.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8968a.O0(view2);
            }
        });
        this.f5533r0.setOnClickListener(new View.OnClickListener() { // from class: m3.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8969a.P0(view2);
            }
        });
        this.f5534s0.setOnClickListener(new View.OnClickListener() { // from class: m3.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8970a.Q0(view2);
            }
        });
        this.f5535t0.setOnClickListener(new View.OnClickListener() { // from class: m3.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8971a.R0(view2);
            }
        });
        this.f5536u0.setOnClickListener(new View.OnClickListener() { // from class: m3.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f8972a.S0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onClick, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void S0(View view) {
        switch (view.getId()) {
            case R.id.find_by_map /* 2131296668 */:
                N0();
                break;
            case R.id.search_cancel_img /* 2131297489 */:
                onBackPressed();
                break;
            case R.id.search_phone_img /* 2131297503 */:
                e0();
                break;
            case R.id.search_plane_img /* 2131297504 */:
                d0();
                break;
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void D0() {
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void F0(double d8, double d9) {
    }

    public void N0() {
        Intent intent = new Intent("android.intent.action.VIEW");
        double d8 = this.K;
        double d9 = this.L;
        if (a0.e(this, "com.autonavi.minimap")) {
            intent.setPackage("com.autonavi.minimap");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setData(Uri.parse("androidamap://route?sourceApplication=2131820587&sname=我的位置&dlat=" + d8 + "&dlon=" + d9 + "&dname=飞机位置&dev=0&m=0&t=2"));
        } else if (a0.e(this, "com.baidu.BaiduMap")) {
            intent.setData(Uri.parse("baidumap://map/direction?origin=我的位置&destination=name:飞机位置|latlng:" + d8 + "," + d9 + "&mode=walking&sy=0&index=0&target=1"));
        } else {
            if (!a0.e(this, "com.google.android.apps.maps")) {
                d0.e(this, R.string.not_installed_map_app);
                return;
            }
            intent.setData(Uri.parse("google.navigation:q=" + d8 + "," + d9 + ", + Sydney +Australia"));
            intent.setPackage("com.google.android.apps.maps");
        }
        startActivity(intent);
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void X(boolean z7) {
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_recover_plane);
        M0(getWindow().getDecorView());
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        this.f5910l = displayMetrics.widthPixels;
        this.f5911m = displayMetrics.heightPixels;
        this.f5531p0 = SettingHelper.O(this);
        G0();
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        r0(this.f5531p0.D(), this.f5531p0.E(), true, true);
        this.f5526k0.setText(getString(R.string.last_position, "N/A", Float.valueOf(this.f5531p0.E()), Float.valueOf(this.f5531p0.D())));
    }

    @Override // com.hy.syma.map.MapBaseActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }
}
