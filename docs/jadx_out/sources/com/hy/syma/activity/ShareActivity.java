package com.hy.syma.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.hy.hs_fly2.R;
import com.hy.syma.model.GalleryInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShareActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f4436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageView f4437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f4438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4439d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f4441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f4442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b4.a f4443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r4.c f4444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f4445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f4446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f4447l;

    class a implements f1.c {
        a() {
        }

        @Override // f1.c
        public boolean a(o0.o oVar, Object obj, g1.h hVar, boolean z7) {
            return false;
        }

        @Override // f1.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public boolean b(Drawable drawable, Object obj, g1.h hVar, l0.a aVar, boolean z7) {
            return false;
        }
    }

    private void X(View view) {
        this.f4436a = (ImageView) view.findViewById(R.id.share_img);
        this.f4437b = (ImageView) view.findViewById(R.id.delete_img);
        this.f4438c = (ImageView) view.findViewById(R.id.gallery_img);
        this.f4445j = view.findViewById(R.id.back_img);
        this.f4446k = view.findViewById(R.id.delete_img);
        this.f4447l = view.findViewById(R.id.share_img);
        this.f4445j.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5079a.Z(view2);
            }
        });
        this.f4446k.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5095a.a0(view2);
            }
        });
        this.f4447l.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5111a.b0(view2);
            }
        });
    }

    private void Y() {
        this.f4440e = getIntent().getIntExtra("image_index", 0);
        ArrayList arrayListA = com.hy.syma.helper.c.c().a();
        this.f4441f = arrayListA;
        int i7 = this.f4440e;
        if (i7 != -1) {
            this.f4442g = ((GalleryInfo) arrayListA.get(i7)).D();
        }
    }

    private void c0() {
        i0.c.r(this).o(this.f4442g).i(new a()).g(this.f4438c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void b0(View view) {
        int id = view.getId();
        if (id == R.id.back_img) {
            onBackPressed();
        } else {
            if (id != R.id.share_img) {
                return;
            }
            if (this.f4440e != -1) {
                d0("share", "", this.f4442g);
            } else {
                e0("share", "", this.f4441f);
            }
        }
    }

    public void d0(String str, String str2, String str3) {
        File file = new File(str3);
        if (str3.contains(".mp4") || str3.contains(".MP4")) {
            t4.l.f(this, file, str2);
            return;
        }
        if (str3.contains(".jpg") || str3.contains(".JPG") || str3.contains(".jpeg") || str3.contains(".JPEG")) {
            t4.l.d(this, file, str2);
            return;
        }
        if (str3.contains(".txt") || str3.contains(".db") || str3.contains(".Log") || str3.contains(".logbin") || str3.contains(".zip")) {
            t4.l.a(this, file, str2);
        }
    }

    public void e0(String str, String str2, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new File(((GalleryInfo) it.next()).D()));
        }
        if (((GalleryInfo) list.get(0)).D().contains(".mp4") || ((GalleryInfo) list.get(0)).D().contains(".MP4")) {
            t4.l.g(this, arrayList, str2);
        } else {
            t4.l.e(this, arrayList, str2);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.i("ShareActivity", "onCreate");
        setContentView(R.layout.activity_share);
        X(getWindow().getDecorView());
        Y();
        this.f4443h = b4.a.n();
        this.f4444i = r4.c.a(this);
        this.f4436a.performClick();
        this.f4437b.setVisibility(8);
        c0();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.i("ShareActivity", "onResume");
        if (this.f4439d) {
            finish();
        } else {
            this.f4439d = true;
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
    }
}
