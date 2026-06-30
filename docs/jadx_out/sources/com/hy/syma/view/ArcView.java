package com.hy.syma.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class ArcView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f6251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f6252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private RectF f6257g;

    public ArcView(Context context) {
        super(context);
        a();
    }

    private void a() {
        Paint paint = new Paint();
        this.f6251a = paint;
        paint.setColor(Color.parseColor("#88000000"));
        Paint paint2 = this.f6251a;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f6251a.setTextSize(30.0f);
        this.f6257g = new RectF();
        Paint paint3 = new Paint();
        this.f6252b = paint3;
        paint3.setColor(-1);
        this.f6252b.setStyle(style);
        this.f6252b.setTextSize(45.0f);
    }

    public int getProgress() {
        return this.f6253c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(this.f6254d / 2, this.f6255e / 2);
        RectF rectF = this.f6257g;
        int i7 = this.f6256f;
        rectF.set(-i7, -i7, i7, i7);
        canvas.drawArc(this.f6257g, -90.0f, (100 - this.f6253c) * (-3.6f), true, this.f6251a);
        String str = getContext().getString(R.string.in_download_file) + "..." + this.f6253c + "%";
        canvas.drawText(str, (-this.f6252b.measureText(str)) / 2.0f, 0.0f, this.f6252b);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6254d = i7;
        this.f6255e = i8;
        this.f6256f = (int) (Math.sqrt((i7 * i7) + (i8 * i8)) / 2.0d);
    }

    public void setProgress(int i7) {
        this.f6253c = i7;
        invalidate();
    }

    public ArcView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public ArcView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a();
    }
}
