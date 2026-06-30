package com.hy.syma.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.hy.syma.R$drawable;

/* JADX INFO: loaded from: classes.dex */
public class CompassView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Bitmap f6293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Rect f6294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f6295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f6296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Paint f6297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Paint f6298m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6299n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f6300o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6301p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6302q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6303r;

    public CompassView(Context context) {
        super(context);
        this.f6286a = "CompassView";
        this.f6303r = 0;
        b();
    }

    private void a(Canvas canvas, Paint paint, Bitmap bitmap, float f7, float f8, float f9) {
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth() / 2;
        int height = bitmap.getHeight() / 2;
        matrix.postTranslate(-width, -height);
        matrix.postRotate(f7);
        matrix.postTranslate(f8 + width, f9 + height);
        canvas.drawBitmap(bitmap, matrix, paint);
    }

    private void b() {
        Paint paint = new Paint();
        this.f6297l = paint;
        paint.setColor(-1);
        this.f6297l.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f6298m = paint2;
        paint2.setColor(-1);
        this.f6298m.setAntiAlias(true);
        this.f6293h = BitmapFactory.decodeResource(getResources(), R$drawable.biao2);
        this.f6294i = new Rect(0, 0, this.f6293h.getWidth(), this.f6293h.getHeight());
        this.f6296k = new Rect();
    }

    private void c() {
        double radians = Math.toRadians(this.f6301p - this.f6299n);
        e((float) (Math.cos(radians) * ((double) this.f6302q)), (float) (Math.sin(radians) * ((double) this.f6302q)));
    }

    public void d(float f7, float f8, float f9, float f10) {
        this.f6299n = f7;
        this.f6300o = f8;
        this.f6301p = f9;
        this.f6302q = f10;
        c();
    }

    public void e(float f7, float f8) {
        float f9 = this.f6288c;
        float f10 = this.f6290e;
        this.f6291f = f9 + (f7 * f10);
        float f11 = this.f6289d - (f8 * f10);
        this.f6292g = f11;
        if (f11 > getHeight()) {
            this.f6292g = getHeight();
        }
    }

    public float getAngle() {
        return this.f6301p;
    }

    public float getDistance() {
        return this.f6302q;
    }

    public float getDroneAngle() {
        return this.f6300o;
    }

    public float getPhoneAngle() {
        return this.f6299n;
    }

    public int getStyle() {
        return this.f6303r;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f6295j == null) {
            this.f6295j = new Rect(0, 0, getWidth(), getHeight());
        }
        this.f6296k.left = (int) (this.f6291f - (this.f6294i.width() / 2));
        this.f6296k.top = (int) (this.f6292g - (this.f6294i.height() / 2));
        Paint paint = this.f6297l;
        Bitmap bitmap = this.f6293h;
        float f7 = this.f6300o + this.f6299n;
        Rect rect = this.f6296k;
        a(canvas, paint, bitmap, f7, rect.left, rect.top);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        setMeasuredDimension(View.MeasureSpec.getSize(i7), View.MeasureSpec.getSize(i8));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        int iMin = Math.min(i7, i8);
        int width = getWidth();
        int height = getHeight();
        float f7 = iMin / 10.0f;
        this.f6287b = f7;
        float f8 = width / 2.0f;
        this.f6288c = f8;
        if (this.f6303r == 0) {
            this.f6289d = height * 0.71f;
        } else {
            this.f6289d = height / 2.0f;
        }
        this.f6291f = f8;
        this.f6292g = this.f6289d;
        this.f6290e = f8 - f7;
    }

    public void setAngle(float f7) {
        this.f6301p = f7;
    }

    public void setDistance(float f7) {
        this.f6302q = f7;
    }

    public void setDroneAngle(float f7) {
        this.f6300o = f7;
    }

    public void setDroneRes(int i7) {
        this.f6293h = BitmapFactory.decodeResource(getResources(), i7);
        this.f6294i = new Rect(0, 0, this.f6293h.getWidth(), this.f6293h.getHeight());
    }

    public void setPhoneAngle(float f7) {
        this.f6299n = f7;
    }

    public void setStyle(int i7) {
        this.f6303r = i7;
        this.f6289d = getHeight() / 2.0f;
    }

    public CompassView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6286a = "CompassView";
        this.f6303r = 0;
        b();
    }

    public CompassView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6286a = "CompassView";
        this.f6303r = 0;
        b();
    }
}
