package com.jaygoo.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public class VerticalRangeSeekBar extends RangeSeekBar {
    private int I;

    public VerticalRangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RangeSeekBar);
        this.I = typedArrayObtainStyledAttributes.getInt(R$styleable.RangeSeekBar_rsb_orientation, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    protected float b(MotionEvent motionEvent) {
        return this.I == -1 ? getHeight() - motionEvent.getY() : motionEvent.getY();
    }

    @Override // com.jaygoo.widget.RangeSeekBar
    protected float c(MotionEvent motionEvent) {
        return this.I == -1 ? motionEvent.getX() : (-motionEvent.getX()) + getWidth();
    }

    @Override // com.jaygoo.widget.RangeSeekBar, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.I == -1) {
            canvas.rotate(-90.0f);
            canvas.translate(-getHeight(), 0.0f);
        } else {
            canvas.rotate(90.0f);
            canvas.translate(0.0f, -getWidth());
        }
        super.onDraw(canvas);
    }

    @Override // com.jaygoo.widget.RangeSeekBar, android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i8, i7, i10, i9);
    }
}
