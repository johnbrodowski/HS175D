package com.hy.syma.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.hy.hs_fly2.R;

/* JADX INFO: loaded from: classes.dex */
public class SNTextView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f6466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f6467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f6468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f6469d;

    public SNTextView(Context context) {
        super(context);
        this.f6469d = "SN:1865C000001004208208";
    }

    private void a() {
        Paint paint = new Paint();
        this.f6466a = paint;
        paint.setAntiAlias(true);
        this.f6466a.setTextSize(getResources().getDimension(R.dimen.s60));
        this.f6466a.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f6467b = new Rect();
        this.f6468c = new Rect();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawColor(-1);
        Paint.FontMetricsInt fontMetricsInt = this.f6466a.getFontMetricsInt();
        int i7 = fontMetricsInt.bottom - fontMetricsInt.top;
        Paint paint = this.f6466a;
        String str = this.f6469d;
        paint.getTextBounds(str, 0, str.length(), this.f6467b);
        Rect rect = this.f6467b;
        int i8 = rect.right - rect.left;
        int width = (getWidth() - i8) / 2;
        int height = (getHeight() - i7) / 2;
        int i9 = height - fontMetricsInt.top;
        this.f6466a.setColor(-1);
        Rect rect2 = this.f6468c;
        rect2.left = width;
        rect2.right = i8 + width;
        rect2.top = height;
        rect2.bottom = height + i7;
        this.f6466a.setColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawText(this.f6469d, width, i9, this.f6466a);
    }

    public void setSn(String str) {
        this.f6469d = str;
    }

    public SNTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6469d = "SN:1865C000001004208208";
        a();
    }

    public SNTextView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6469d = "SN:1865C000001004208208";
        a();
    }
}
