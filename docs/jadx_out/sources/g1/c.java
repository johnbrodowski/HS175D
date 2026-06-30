package g1;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class c extends d {
    public c(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g1.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void n(Drawable drawable) {
        ((ImageView) this.f8227b).setImageDrawable(drawable);
    }
}
