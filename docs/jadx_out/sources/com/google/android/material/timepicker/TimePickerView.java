package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Chip f2890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Chip f2891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ClockHandView f2892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ClockFaceView f2893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MaterialButtonToggleGroup f2894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View.OnClickListener f2895f;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TimePickerView.b(TimePickerView.this);
        }
    }

    class b implements MaterialButtonToggleGroup.e {
        b() {
        }

        @Override // com.google.android.material.button.MaterialButtonToggleGroup.e
        public void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i7, boolean z7) {
            TimePickerView.c(TimePickerView.this);
        }
    }

    class c extends GestureDetector.SimpleOnGestureListener {
        c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            boolean zOnDoubleTap = super.onDoubleTap(motionEvent);
            TimePickerView.d(TimePickerView.this);
            return zOnDoubleTap;
        }
    }

    class d implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ GestureDetector f2899a;

        d(GestureDetector gestureDetector) {
            this.f2899a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.f2899a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    interface e {
    }

    interface f {
    }

    interface g {
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static /* synthetic */ g b(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    static /* synthetic */ f c(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    static /* synthetic */ e d(TimePickerView timePickerView) {
        timePickerView.getClass();
        return null;
    }

    private void e() {
        Chip chip = this.f2890a;
        int i7 = R$id.selection_type;
        chip.setTag(i7, 12);
        this.f2891b.setTag(i7, 10);
        this.f2890a.setOnClickListener(this.f2895f);
        this.f2891b.setOnClickListener(this.f2895f);
    }

    private void f() {
        d dVar = new d(new GestureDetector(getContext(), new c()));
        this.f2890a.setOnTouchListener(dVar);
        this.f2891b.setOnTouchListener(dVar);
    }

    private void g() {
        if (this.f2894e.getVisibility() == 0) {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this);
            constraintSet.clear(R$id.material_clock_display, ViewCompat.getLayoutDirection(this) == 0 ? 2 : 1);
            constraintSet.applyTo(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        g();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (view == this && i7 == 0) {
            g();
        }
    }

    public TimePickerView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f2895f = new a();
        LayoutInflater.from(context).inflate(R$layout.material_timepicker, this);
        this.f2893d = (ClockFaceView) findViewById(R$id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R$id.material_clock_period_toggle);
        this.f2894e = materialButtonToggleGroup;
        materialButtonToggleGroup.g(new b());
        this.f2890a = (Chip) findViewById(R$id.material_minute_tv);
        this.f2891b = (Chip) findViewById(R$id.material_hour_tv);
        this.f2892c = (ClockHandView) findViewById(R$id.material_clock_hand);
        f();
        e();
    }
}
