package g1;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class b extends d {
    public b(ImageView imageView) {
        super(imageView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g1.d
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void n(Bitmap bitmap) {
        ((ImageView) this.f8227b).setImageBitmap(bitmap);
    }
}
