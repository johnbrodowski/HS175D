package com.hy.syma.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.ItemTouchHelper;

/* JADX INFO: loaded from: classes.dex */
public class AdjustSizeConstraintLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    a f6250c;

    public interface a {
        void a(int i7);

        void b(int i7);
    }

    public AdjustSizeConstraintLayout(Context context) {
        super(context);
        this.f6248a = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        this.f6249b = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        a aVar;
        int i11;
        int i12;
        super.onSizeChanged(i7, i8, i9, i10);
        if (i9 == 0 || i10 == 0 || (aVar = this.f6250c) == null) {
            return;
        }
        if (i9 != 0 && (i12 = i8 - i10) < (-this.f6248a)) {
            aVar.a(Math.abs(i12));
            this.f6249b = true;
        }
        if (i9 == 0 || (i11 = i8 - i10) <= this.f6248a || !this.f6249b) {
            return;
        }
        this.f6250c.b(Math.abs(i11));
        this.f6249b = false;
    }

    public void setSoftKeyBoardListener(a aVar) {
        this.f6250c = aVar;
    }

    public AdjustSizeConstraintLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6248a = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        this.f6249b = false;
    }

    public AdjustSizeConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6248a = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        this.f6249b = false;
    }
}
