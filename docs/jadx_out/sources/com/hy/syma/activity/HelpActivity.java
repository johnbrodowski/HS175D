package com.hy.syma.activity;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HelpActivity extends Activity implements ViewPager.OnPageChangeListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewPager f3597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f3598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f3599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f3600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f3601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f3602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f3603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f3604j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    SettingHelper f3606l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f3607m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3595a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3596b = "HelpActivity";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int[] f3605k = {R.drawable.shuomingshu_01, R.drawable.shuomingshu_03, R.drawable.shuomingshu_05, R.drawable.shuomingshu_07, R.drawable.shuomingshu_08};

    private void b(View view) {
        this.f3597c = (ViewPager) view.findViewById(R.id.viewPager);
        this.f3598d = (ImageView) view.findViewById(R.id.help_item_1);
        this.f3599e = (ImageView) view.findViewById(R.id.help_item_2);
        this.f3600f = (ImageView) view.findViewById(R.id.help_item_3);
        this.f3601g = (ImageView) view.findViewById(R.id.help_item_4);
        this.f3602h = (ImageView) view.findViewById(R.id.help_item_5);
        this.f3603i = (ImageView) view.findViewById(R.id.help_item_6);
        View viewFindViewById = view.findViewById(R.id.back_img);
        this.f3607m = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5055a.d(view2);
            }
        });
    }

    private void c() {
        this.f3604j = new ArrayList();
        for (int i7 = 0; i7 < this.f3605k.length; i7++) {
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(this.f3605k[i7]);
            this.f3604j.add(imageView);
        }
        this.f3597c.setAdapter(new o3.l(this.f3604j, this.f3597c));
        this.f3597c.setCurrentItem(0);
        this.f3597c.addOnPageChangeListener(this);
        f(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(View view) {
        if (view.getId() != R.id.back_img) {
            return;
        }
        onBackPressed();
    }

    private void f(int i7) {
        if (i7 == 0) {
            this.f3598d.setSelected(true);
            this.f3599e.setSelected(false);
            this.f3600f.setSelected(false);
            this.f3601g.setSelected(false);
            this.f3602h.setSelected(false);
            this.f3603i.setSelected(false);
            return;
        }
        if (i7 == 1) {
            this.f3598d.setSelected(false);
            this.f3599e.setSelected(true);
            this.f3600f.setSelected(false);
            this.f3601g.setSelected(false);
            this.f3602h.setSelected(false);
            this.f3603i.setSelected(false);
            return;
        }
        if (i7 == 2) {
            this.f3598d.setSelected(false);
            this.f3599e.setSelected(false);
            this.f3600f.setSelected(true);
            this.f3601g.setSelected(false);
            this.f3602h.setSelected(false);
            this.f3603i.setSelected(false);
            return;
        }
        if (i7 == 3) {
            this.f3598d.setSelected(false);
            this.f3599e.setSelected(false);
            this.f3600f.setSelected(false);
            this.f3601g.setSelected(true);
            this.f3602h.setSelected(false);
            this.f3603i.setSelected(false);
            return;
        }
        if (i7 == 4) {
            this.f3598d.setSelected(false);
            this.f3599e.setSelected(false);
            this.f3600f.setSelected(false);
            this.f3601g.setSelected(false);
            this.f3602h.setSelected(true);
            this.f3603i.setSelected(false);
            return;
        }
        if (i7 != 5) {
            return;
        }
        this.f3598d.setSelected(false);
        this.f3599e.setSelected(false);
        this.f3600f.setSelected(false);
        this.f3601g.setSelected(false);
        this.f3602h.setSelected(false);
        this.f3603i.setSelected(true);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_help);
        b(getWindow().getDecorView());
        SettingHelper settingHelperO = SettingHelper.O(this);
        this.f3606l = settingHelperO;
        if ("LG".equals(settingHelperO.y())) {
            this.f3602h.setVisibility(8);
            this.f3605k = new int[]{R.drawable.lg_shuoming1, R.drawable.lg_shuoming2, R.drawable.lg_shuoming3, R.drawable.lg_shuoming4};
        }
        c();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i7) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i7, float f7, int i8) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i7) {
        if (this.f3595a) {
            Log.i("HelpActivity", "onPageSelected:" + i7);
        }
        f(i7);
    }
}
