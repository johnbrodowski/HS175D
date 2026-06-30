package com.hy.syma.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class HelperGridsView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6330d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f6331e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f6332f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f6333g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f6334h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6335i;

    public HelperGridsView(Context context) {
        super(context);
        this.f6328b = false;
        this.f6329c = false;
        this.f6330d = false;
    }

    private void a() {
        this.f6331e = new Paint();
        float dimension = getResources().getDimension(R.dimen.f3353x1) / 2.0f;
        this.f6335i = dimension;
        this.f6331e.setStrokeWidth(dimension);
        this.f6331e.setAntiAlias(true);
        this.f6331e.setColor(-1);
        this.f6331e.setAlpha(125);
        Paint paint = new Paint();
        this.f6332f = paint;
        paint.setStrokeWidth(getResources().getDimension(R.dimen.f3353x1));
        this.f6332f.setAntiAlias(true);
        this.f6332f.setColor(-1);
        this.f6332f.setAlpha(125);
    }

    public boolean b() {
        return this.f6328b || this.f6329c || this.f6330d;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f6328b) {
            float f7 = this.f6333g[0];
            float f8 = this.f6335i;
            canvas.drawRect(f7 - f8, 0.0f, f7 + f8, getHeight(), this.f6331e);
            float f9 = this.f6333g[1];
            float f10 = this.f6335i;
            canvas.drawRect(f9 - f10, 0.0f, f9 + f10, getHeight(), this.f6331e);
            canvas.drawRect(0.0f, this.f6334h[0] - this.f6335i, getWidth(), this.f6334h[0] + this.f6335i, this.f6331e);
            canvas.drawRect(0.0f, this.f6334h[1] - this.f6335i, getWidth(), this.f6334h[1] + this.f6335i, this.f6331e);
        }
        if (this.f6329c) {
            canvas.drawLine(0.0f, 0.0f, getWidth(), getHeight(), this.f6332f);
            canvas.drawLine(0.0f, getHeight(), getWidth(), 0.0f, this.f6332f);
        }
        if (this.f6330d) {
            canvas.drawLine(getWidth() / 2, (getHeight() / 2) - (this.f6327a / 2.0f), getWidth() / 2, (getHeight() / 2) + (this.f6327a / 2.0f), this.f6332f);
            canvas.drawLine((getWidth() / 2) - (this.f6327a / 2.0f), getHeight() / 2, (getWidth() / 2) + (this.f6327a / 2.0f), getHeight() / 2, this.f6332f);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        if (this.f6334h == null) {
            float f7 = i7;
            this.f6333g = new float[]{(f7 * 1.0f) / 3.0f, (f7 * 2.0f) / 3.0f};
            float f8 = i8;
            this.f6334h = new float[]{(1.0f * f8) / 3.0f, (f8 * 2.0f) / 3.0f};
        }
        this.f6327a = (i8 / 3) * 0.8f;
    }

    public void setShowGrids(boolean z7) {
        this.f6328b = z7;
        invalidate();
    }

    public void setShowStar(boolean z7) {
        this.f6330d = z7;
        invalidate();
    }

    public void setShowX(boolean z7) {
        this.f6329c = z7;
        invalidate();
    }

    public HelperGridsView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6328b = false;
        this.f6329c = false;
        this.f6330d = false;
        a();
    }

    public HelperGridsView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6328b = false;
        this.f6329c = false;
        this.f6330d = false;
        a();
    }
}
