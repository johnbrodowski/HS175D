package com.hy.syma.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes.dex */
public class GalleryItemView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rect f6319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f6320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f6321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f6322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f6323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LinearGradient f6326h;

    public GalleryItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f6321c = new int[2];
        this.f6322d = new int[2];
        this.f6323e = new float[2];
        init();
    }

    private void init() {
        Paint paint = new Paint();
        this.f6320b = paint;
        paint.setColor(-7829368);
        this.f6320b.setStyle(Paint.Style.STROKE);
        int[] iArr = this.f6321c;
        iArr[0] = 809876;
        float[] fArr = this.f6323e;
        fArr[0] = 0.0f;
        iArr[1] = 955861;
        fArr[1] = 1.0f;
    }

    Rect a(Canvas canvas) {
        return canvas.getClipBounds();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f6319a == null) {
            this.f6319a = a(canvas);
        }
        if (this.f6326h == null) {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.f6325g, this.f6321c, this.f6323e, Shader.TileMode.MIRROR);
            this.f6326h = linearGradient;
            this.f6320b.setShader(linearGradient);
        }
        canvas.drawLine(0.0f, 0.0f, 2.0f, this.f6325g, this.f6320b);
        Rect rect = this.f6319a;
        float f7 = rect.left + 2;
        int i7 = rect.bottom;
        canvas.drawLine(f7, i7 + 1, rect.right + 2, i7 + 1, this.f6320b);
        int i8 = this.f6319a.right;
        canvas.drawLine(i8 + 2, r0.top + 3, i8 + 2, r0.bottom + 3, this.f6320b);
        Rect rect2 = this.f6319a;
        float f8 = rect2.left + 3;
        int i9 = rect2.bottom;
        canvas.drawLine(f8, i9 + 2, rect2.right + 3, i9 + 2, this.f6320b);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6324f = getWidth();
        this.f6325g = getHeight();
    }

    public GalleryItemView(Context context) {
        super(context);
        this.f6321c = new int[2];
        this.f6322d = new int[2];
        this.f6323e = new float[2];
        init();
    }
}
