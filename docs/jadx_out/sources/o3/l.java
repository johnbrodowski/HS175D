package o3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class l extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f9949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewPager f9950b;

    public l(List list, ViewPager viewPager) {
        this.f9949a = list;
        this.f9950b = viewPager;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i7, Object obj) {
        ViewPager viewPager = this.f9950b;
        List list = this.f9949a;
        viewPager.removeView((View) list.get(i7 % list.size()));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f9949a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i7) {
        List list = this.f9949a;
        ImageView imageView = (ImageView) list.get(i7 % list.size());
        this.f9950b.addView(imageView);
        return imageView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
