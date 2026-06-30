package o3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;

/* JADX INFO: loaded from: classes.dex */
public class j extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f9936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f9937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f9938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f9939d;

    public j(Context context, int[] iArr) {
        this.f9939d = context;
        this.f9936a = iArr;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f9936a.length;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i7) {
        this.f9938c = new ImageView(viewGroup.getContext().getApplicationContext());
        this.f9937b = BitmapFactory.decodeResource(this.f9939d.getResources(), this.f9936a[i7]);
        this.f9938c.setScaleType(ImageView.ScaleType.FIT_XY);
        Bitmap bitmap = this.f9937b;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f9938c.setImageBitmap(this.f9937b);
        }
        viewGroup.addView(this.f9938c, -1, -1);
        return this.f9938c;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
