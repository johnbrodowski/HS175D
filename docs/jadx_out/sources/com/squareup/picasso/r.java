package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import com.squareup.picasso.q;

/* JADX INFO: loaded from: classes.dex */
final class r extends BitmapDrawable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Paint f7046h = new Paint();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f7048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q.e f7049c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Drawable f7050d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f7051e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f7052f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f7053g;

    r(Context context, Bitmap bitmap, Drawable drawable, q.e eVar, boolean z7, boolean z8) {
        super(context.getResources(), bitmap);
        this.f7053g = 255;
        this.f7047a = z8;
        this.f7048b = context.getResources().getDisplayMetrics().density;
        this.f7049c = eVar;
        if (eVar == q.e.MEMORY || z7) {
            return;
        }
        this.f7050d = drawable;
        this.f7052f = true;
        this.f7051e = SystemClock.uptimeMillis();
    }

    private void a(Canvas canvas) {
        Paint paint = f7046h;
        paint.setColor(-1);
        canvas.drawPath(b(0, 0, (int) (this.f7048b * 16.0f)), paint);
        paint.setColor(this.f7049c.f7040a);
        canvas.drawPath(b(0, 0, (int) (this.f7048b * 15.0f)), paint);
    }

    private static Path b(int i7, int i8, int i9) {
        Path path = new Path();
        float f7 = i7;
        float f8 = i8;
        path.moveTo(f7, f8);
        path.lineTo(i7 + i9, f8);
        path.lineTo(f7, i8 + i9);
        return path;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void c(ImageView imageView, Context context, Bitmap bitmap, q.e eVar, boolean z7, boolean z8) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        imageView.setImageDrawable(new r(context, bitmap, drawable, eVar, z7, z8));
    }

    static void d(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof Animatable) {
            ((Animatable) imageView.getDrawable()).start();
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f7052f) {
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.f7051e) / 200.0f;
            if (fUptimeMillis >= 1.0f) {
                this.f7052f = false;
                this.f7050d = null;
                super.draw(canvas);
            } else {
                Drawable drawable = this.f7050d;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                super.setAlpha((int) (this.f7053g * fUptimeMillis));
                super.draw(canvas);
                super.setAlpha(this.f7053g);
            }
        } else {
            super.draw(canvas);
        }
        if (this.f7047a) {
            a(canvas);
        }
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f7050d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f7053g = i7;
        Drawable drawable = this.f7050d;
        if (drawable != null) {
            drawable.setAlpha(i7);
        }
        super.setAlpha(i7);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f7050d;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }
}
