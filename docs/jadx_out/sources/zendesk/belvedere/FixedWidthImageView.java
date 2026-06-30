package zendesk.belvedere;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import com.squareup.picasso.q;
import com.squareup.picasso.y;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class FixedWidthImageView extends AppCompatImageView implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Uri f13345e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.squareup.picasso.q f13346f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicBoolean f13347g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f13348h;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FixedWidthImageView.this.requestLayout();
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13352c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f13353d;

        b(int i7, int i8, int i9, int i10) {
            this.f13350a = i7;
            this.f13351b = i8;
            this.f13352c = i9;
            this.f13353d = i10;
        }
    }

    interface c {
        void a(b bVar);
    }

    public FixedWidthImageView(Context context) {
        super(context);
        this.f13341a = -1;
        this.f13342b = -1;
        this.f13345e = null;
        this.f13347g = new AtomicBoolean(false);
        init();
    }

    private void a(com.squareup.picasso.q qVar, int i7, int i8, Uri uri) {
        this.f13342b = i8;
        post(new a());
        c cVar = this.f13348h;
        if (cVar != null) {
            cVar.a(new b(this.f13344d, this.f13343c, this.f13342b, this.f13341a));
            this.f13348h = null;
        }
        qVar.j(uri).k(i7, i8).l(v.e(getContext(), zendesk.belvedere.ui.R$dimen.belvedere_image_stream_item_radius)).f(this);
    }

    private Pair b(int i7, int i8, int i9) {
        return Pair.create(Integer.valueOf(i7), Integer.valueOf((int) (i9 * (i7 / i8))));
    }

    private void e(com.squareup.picasso.q qVar, Uri uri, int i7, int i8, int i9) {
        p.a("FixedWidthImageView", "Start loading image: " + i7 + " " + i8 + " " + i9);
        if (i8 <= 0 || i9 <= 0) {
            qVar.j(uri).h(this);
        } else {
            Pair pairB = b(i7, i8, i9);
            a(qVar, ((Integer) pairB.first).intValue(), ((Integer) pairB.second).intValue(), uri);
        }
    }

    public void c(com.squareup.picasso.q qVar, Uri uri, long j7, long j8, c cVar) {
        if (uri == null || uri.equals(this.f13345e)) {
            p.a("FixedWidthImageView", "Image already loaded. " + uri);
            return;
        }
        com.squareup.picasso.q qVar2 = this.f13346f;
        if (qVar2 != null) {
            qVar2.c(this);
            this.f13346f.b(this);
        }
        this.f13345e = uri;
        this.f13346f = qVar;
        int i7 = (int) j7;
        this.f13343c = i7;
        int i8 = (int) j8;
        this.f13344d = i8;
        this.f13348h = cVar;
        int i9 = this.f13341a;
        if (i9 > 0) {
            e(qVar, uri, i9, i7, i8);
        } else {
            this.f13347g.set(true);
        }
    }

    public void d(com.squareup.picasso.q qVar, Uri uri, b bVar) {
        if (uri == null || uri.equals(this.f13345e)) {
            p.a("FixedWidthImageView", "Image already loaded. " + uri);
            return;
        }
        com.squareup.picasso.q qVar2 = this.f13346f;
        if (qVar2 != null) {
            qVar2.c(this);
            this.f13346f.b(this);
        }
        this.f13345e = uri;
        this.f13346f = qVar;
        this.f13343c = bVar.f13351b;
        this.f13344d = bVar.f13350a;
        this.f13342b = bVar.f13352c;
        int i7 = bVar.f13353d;
        this.f13341a = i7;
        e(qVar, uri, i7, this.f13343c, this.f13344d);
    }

    void init() {
        this.f13342b = getResources().getDimensionPixelOffset(zendesk.belvedere.ui.R$dimen.belvedere_image_stream_image_height);
    }

    @Override // com.squareup.picasso.y
    public void onBitmapFailed(Exception exc, Drawable drawable) {
    }

    @Override // com.squareup.picasso.y
    public void onBitmapLoaded(Bitmap bitmap, q.e eVar) {
        this.f13344d = bitmap.getHeight();
        int width = bitmap.getWidth();
        this.f13343c = width;
        Pair pairB = b(this.f13341a, width, this.f13344d);
        a(this.f13346f, ((Integer) pairB.first).intValue(), ((Integer) pairB.second).intValue(), this.f13345e);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i7);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f13342b, BasicMeasure.EXACTLY);
        if (this.f13341a == -1) {
            this.f13341a = size;
        }
        int i9 = this.f13341a;
        if (i9 > 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(i9, BasicMeasure.EXACTLY);
            if (this.f13347g.compareAndSet(true, false)) {
                e(this.f13346f, this.f13345e, this.f13341a, this.f13343c, this.f13344d);
            }
        }
        super.onMeasure(i7, iMakeMeasureSpec);
    }

    @Override // com.squareup.picasso.y
    public void onPrepareLoad(Drawable drawable) {
    }

    public FixedWidthImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13341a = -1;
        this.f13342b = -1;
        this.f13345e = null;
        this.f13347g = new AtomicBoolean(false);
        init();
    }

    public FixedWidthImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f13341a = -1;
        this.f13342b = -1;
        this.f13345e = null;
        this.f13347g = new AtomicBoolean(false);
        init();
    }
}
