package com.hy.syma.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.akexorcist.roundcornerprogressbar.RoundCornerProgressBar;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.model.GalleryInfo;
import com.hy.syma.view.HackyViewPager;
import d4.b1;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ImagePagerActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f3608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HackyViewPager f3609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f3610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f3611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f3612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f3613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RoundCornerProgressBar f3614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f3615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ConstraintLayout f3616i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3617j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3618k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ArrayList f3619l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private g f3620m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b4.a f3621n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r4.c f3622o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f3623p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f3624q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f3625r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f3626s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f3627t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f3628u;

    class a implements ViewPager.OnPageChangeListener {
        a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i7) {
            Log.e("ImagePagerActivity", "hackyViewPager onPageScrollStateChanged:" + i7);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i7, float f7, int i8) {
            Log.e("ImagePagerActivity", "hackyViewPager onPageScrolled:" + i7);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i7) {
            Log.e("ImagePagerActivity", "hackyViewPager onPageSelected:" + i7);
            ImagePagerActivity.this.f3608a.setText(ImagePagerActivity.this.getString(R.string.viewpager_indicator, Integer.valueOf(i7 + 1), Integer.valueOf(ImagePagerActivity.this.f3609b.getAdapter().getCount())));
            ImagePagerActivity.this.f3618k = i7;
            ImagePagerActivity.this.f3611d.setText(((GalleryInfo) ImagePagerActivity.this.f3620m.a().get(i7)).C());
            ImagePagerActivity.this.q0();
        }
    }

    class b implements b1.a {
        b() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                int i8 = ImagePagerActivity.this.f3618k;
                GalleryInfo galleryInfo = (GalleryInfo) ImagePagerActivity.this.f3619l.get(i8);
                ImagePagerActivity.this.r0(galleryInfo.D());
                if (galleryInfo.F()) {
                    t4.f.p(null);
                    ImagePagerActivity.this.r0(t4.f.y(1) + "/" + galleryInfo.C());
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ImagePagerActivity.this.f3619l.get(i8));
                    ImagePagerActivity.this.A0(t3.c.DEL_FILE, 1, arrayList);
                }
                ImagePagerActivity.this.onBackPressed();
            }
            b1Var.dismiss();
        }
    }

    class c implements b1.a {
        c() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            b1Var.dismiss();
        }
    }

    class d extends Handler {
        d() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 3) {
                ImagePagerActivity.this.f3615h.setText(message.arg1 + "%");
                ImagePagerActivity.this.f3614g.setProgress((float) message.arg1);
                if (message.arg1 != 100) {
                    if (ImagePagerActivity.this.f3616i.getVisibility() != 0) {
                        ImagePagerActivity.this.f3616i.setVisibility(0);
                        return;
                    }
                    return;
                }
                ImagePagerActivity.this.f3616i.setVisibility(8);
                t4.f.p(ImagePagerActivity.this);
                ((GalleryInfo) ImagePagerActivity.this.f3619l.get(ImagePagerActivity.this.f3618k)).K(t4.f.w(1) + "/" + ((GalleryInfo) ImagePagerActivity.this.f3619l.get(ImagePagerActivity.this.f3618k)).C());
                t4.q.b(ImagePagerActivity.this, ((File) message.obj).getPath());
                ImagePagerActivity.this.f3613f.setImageResource(R.drawable.src_share);
                ImagePagerActivity.this.f3620m.notifyDataSetChanged();
            }
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f3633a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3634b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f3635c;

        e(boolean z7, String str, String str2) {
            this.f3633a = z7;
            this.f3634b = str;
            this.f3635c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            l4.a aVarH = l4.a.h(ImagePagerActivity.this);
            try {
                if (this.f3633a) {
                    t4.f.p(ImagePagerActivity.this);
                    String strW = t4.f.w(1);
                    aVarH.c(0, this.f3634b, this.f3635c, strW, ImagePagerActivity.this.f3623p, 3);
                    t4.q.b(ImagePagerActivity.this.getApplicationContext(), strW + "/" + this.f3635c);
                } else {
                    t4.f.p(ImagePagerActivity.this);
                    String strW2 = t4.f.w(0);
                    aVarH.c(0, this.f3634b, this.f3635c, strW2, ImagePagerActivity.this.f3623p, 3);
                    t4.q.c(ImagePagerActivity.this.getApplicationContext(), strW2 + "/" + this.f3635c);
                }
                ImagePagerActivity.this.f3623p.sendEmptyMessage(2);
            } catch (Exception e8) {
                e8.printStackTrace();
                ImagePagerActivity.this.f3623p.sendEmptyMessage(2);
            }
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f3637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList f3639c;

        f(t3.c cVar, int i7, ArrayList arrayList) {
            this.f3637a = cVar;
            this.f3638b = i7;
            this.f3639c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImagePagerActivity.this.f3622o.g(t4.m.h(this.f3637a, this.f3638b, this.f3639c));
        }
    }

    private class g extends PagerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayList f3641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f1.d f3642b = new f1.d().c().V(i0.g.HIGH).g(o0.h.f9675b);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Context f3643c;

        public g(ArrayList arrayList, Context context) {
            this.f3641a = arrayList;
            this.f3643c = context;
        }

        public ArrayList a() {
            return this.f3641a;
        }

        public void b(ArrayList arrayList) {
            this.f3641a = arrayList;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
            Log.i("ImagePagerActivity", "destroyItem:  mRecyclerView " + i7);
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            ArrayList arrayList = this.f3641a;
            if (arrayList == null) {
                return 0;
            }
            return arrayList.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i7) {
            Log.i("ImagePagerActivity", "instantiateItem " + i7);
            View viewInflate = LayoutInflater.from(ImagePagerActivity.this).inflate(R.layout.item_image_pager, (ViewGroup) null);
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) viewInflate.findViewById(R.id.recycler_view);
            GalleryInfo galleryInfo = (GalleryInfo) this.f3641a.get(i7);
            viewGroup.addView(viewInflate);
            if (galleryInfo.D() != null) {
                if (galleryInfo.D().contains(t4.f.f10932r)) {
                    t4.f.p(null);
                    String str = t4.f.w(1) + "/" + galleryInfo.C();
                    if (new File(str).exists()) {
                        galleryInfo.L(false);
                        galleryInfo.K(str);
                    }
                }
                subsamplingScaleImageView.setImage(ImageSource.uri(galleryInfo.D()));
            }
            return viewInflate;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(t3.c cVar, int i7, ArrayList arrayList) {
        com.hy.syma.helper.k.a().b(new Thread(new f(cVar, i7, arrayList)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void y0(View view) {
        StringBuilder sb;
        String str;
        switch (view.getId()) {
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.delete_img /* 2131296566 */:
                d4.b1.e(this, R.layout.dialog_choice, new int[]{R.id.cancel_tv, R.id.submit_tv}).f(new b()).h(getString(R.string.delete_file), R.id.content_tv).i();
                break;
            case R.id.info_img /* 2131296861 */:
                int i7 = this.f3618k;
                String strC = ((GalleryInfo) this.f3619l.get(i7)).C();
                String strSubstring = strC.substring(strC.lastIndexOf(".") + 1);
                String strD = ((GalleryInfo) this.f3619l.get(i7)).D();
                String strA = t4.c0.a(((GalleryInfo) this.f3619l.get(i7)).B());
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strD);
                int height = bitmapDecodeFile.getHeight();
                String str2 = bitmapDecodeFile.getWidth() + "*" + height;
                long length = new File(strD).length();
                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                if ((length / 1024) / 1024 > 0) {
                    sb = new StringBuilder();
                    sb.append(decimalFormat.format((length / 1024.0f) / 1024.0f));
                    str = "M";
                } else {
                    sb = new StringBuilder();
                    sb.append(decimalFormat.format(length / 1024.0f));
                    str = "k";
                }
                sb.append(str);
                d4.b1.e(this, R.layout.dialog_file_info, new int[]{R.id.constraint_layout}).f(new c()).h(strA, R.id.date_tv).h(str2, R.id.size_pix_tv).h(sb.toString(), R.id.size_tv).h(strSubstring, R.id.format_tv).i();
                break;
            case R.id.share_img /* 2131297535 */:
                if (!((GalleryInfo) this.f3619l.get(this.f3618k)).D().contains(t4.f.f10932r)) {
                    z0(new Intent(this, (Class<?>) ShareActivity.class), this.f3618k, this.f3619l);
                } else if (((GalleryInfo) this.f3619l.get(this.f3618k)).A().contains("photo")) {
                    s0("/mnt/photo", ((GalleryInfo) this.f3619l.get(this.f3617j)).C(), true);
                }
                break;
        }
    }

    private void p0(View view) {
        this.f3608a = (TextView) view.findViewById(R.id.indicator);
        this.f3609b = (HackyViewPager) view.findViewById(R.id.hacky_view_pager);
        this.f3610c = (ImageView) view.findViewById(R.id.back_img);
        this.f3611d = (TextView) view.findViewById(R.id.title_tv);
        this.f3612e = (ImageView) view.findViewById(R.id.delete_img);
        this.f3613f = (ImageView) view.findViewById(R.id.share_img);
        this.f3614g = (RoundCornerProgressBar) view.findViewById(R.id.download_progress);
        this.f3615h = (TextView) view.findViewById(R.id.download_progress_tv);
        this.f3616i = (ConstraintLayout) view.findViewById(R.id.download_layout);
        this.f3624q = view.findViewById(R.id.back_img);
        this.f3625r = view.findViewById(R.id.delete_img);
        this.f3626s = view.findViewById(R.id.share_img);
        this.f3627t = view.findViewById(R.id.download_layout);
        this.f3628u = view.findViewById(R.id.info_img);
        this.f3624q.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5071a.u0(view2);
            }
        });
        this.f3625r.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5087a.v0(view2);
            }
        });
        this.f3626s.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5103a.w0(view2);
            }
        });
        this.f3627t.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5119a.x0(view2);
            }
        });
        this.f3628u.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5132a.y0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        GalleryInfo galleryInfo = (GalleryInfo) this.f3619l.get(this.f3618k);
        if (!galleryInfo.F()) {
            this.f3613f.setImageResource(R.drawable.src_share);
            return;
        }
        t4.f.p(null);
        String str = t4.f.w(1) + "/" + galleryInfo.C();
        if (!new File(str).exists()) {
            this.f3613f.setImageResource(R$drawable.xiazai);
            return;
        }
        galleryInfo.L(false);
        galleryInfo.K(str);
        this.f3620m.notifyDataSetChanged();
        this.f3613f.setImageResource(R.drawable.src_share);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r0(String str) {
        if (str == null) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    private void s0(String str, String str2, boolean z7) {
        Log.i("ImagePagerActivity", "downloadFile remotePath:" + str + "; ftpName:" + str2);
        new Thread(new e(z7, str, str2)).start();
    }

    private void t0() {
        this.f3617j = getIntent().getIntExtra("image_index", 0);
        ArrayList arrayListA = com.hy.syma.helper.c.c().a();
        this.f3619l = new ArrayList();
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            this.f3619l.add((GalleryInfo) it.next());
        }
        this.f3618k = this.f3617j;
        q0();
    }

    private void z0(Intent intent, int i7, ArrayList arrayList) {
        Log.i("ImagePagerActivity", "startActivityByTag:" + i7 + " " + arrayList.size());
        Bundle bundle = new Bundle();
        bundle.putInt("image_index", i7);
        intent.putExtras(bundle);
        com.hy.syma.helper.c.c().d(arrayList);
        startActivity(intent);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_image_pager);
        p0(getWindow().getDecorView());
        t0();
        this.f3621n = b4.a.n();
        this.f3622o = r4.c.a(this);
        g gVar = new g(this.f3619l, this);
        this.f3620m = gVar;
        this.f3609b.setAdapter(gVar);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        g gVar = this.f3620m;
        if (gVar != null) {
            gVar.b(null);
            this.f3620m.notifyDataSetChanged();
            this.f3620m = null;
        }
        this.f3609b.setAdapter(null);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f3621n.p();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f3621n.s(null);
        this.f3608a.setText(getString(R.string.viewpager_indicator, 1, Integer.valueOf(this.f3609b.getAdapter().getCount())));
        this.f3609b.setOnPageChangeListener(new a());
        this.f3611d.setText(((GalleryInfo) this.f3619l.get(this.f3617j)).C());
        this.f3609b.setCurrentItem(this.f3617j);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("STATE_POSITION", this.f3609b.getCurrentItem());
    }
}
