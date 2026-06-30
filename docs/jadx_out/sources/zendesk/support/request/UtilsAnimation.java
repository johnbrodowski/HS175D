package zendesk.support.request;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
class UtilsAnimation {
    private UtilsAnimation() {
    }

    static ValueAnimator bottomPaddingAnimator(@NonNull View view, int i7, int i8, int i9) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i8);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(view, valueAnimatorOfInt) { // from class: zendesk.support.request.UtilsAnimation.2
            final int paddingLeft;
            final int paddingRight;
            final int paddingTop;
            final /* synthetic */ ValueAnimator val$valueAnimator;
            final /* synthetic */ View val$view;

            {
                this.val$view = view;
                this.val$valueAnimator = valueAnimatorOfInt;
                this.paddingLeft = view.getPaddingLeft();
                this.paddingRight = view.getPaddingRight();
                this.paddingTop = view.getPaddingTop();
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.val$view.setPadding(this.paddingLeft, this.paddingTop, this.paddingRight, ((Integer) this.val$valueAnimator.getAnimatedValue()).intValue());
            }
        });
        valueAnimatorOfInt.setDuration(i9);
        return valueAnimatorOfInt;
    }

    static ValueAnimator minHeightAnimator(@NonNull final View view, int i7, int i8, int i9) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i8);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zendesk.support.request.UtilsAnimation.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                view.setMinimumHeight(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        valueAnimatorOfInt.setDuration(i9);
        return valueAnimatorOfInt;
    }

    static ValueAnimator sideMarginsAnimator(@NonNull final View view, int i7, int i8, int i9) {
        final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i8);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zendesk.support.request.UtilsAnimation.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                layoutParams.leftMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                layoutParams.rightMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                view.requestLayout();
            }
        });
        valueAnimatorOfInt.setDuration(i9);
        return valueAnimatorOfInt;
    }

    static ValueAnimator topPaddingAnimator(@NonNull View view, int i7, int i8, int i9) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i8);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(view, valueAnimatorOfInt) { // from class: zendesk.support.request.UtilsAnimation.1
            final int paddingBottom;
            final int paddingLeft;
            final int paddingRight;
            final /* synthetic */ ValueAnimator val$valueAnimator;
            final /* synthetic */ View val$view;

            {
                this.val$view = view;
                this.val$valueAnimator = valueAnimatorOfInt;
                this.paddingLeft = view.getPaddingLeft();
                this.paddingRight = view.getPaddingRight();
                this.paddingBottom = view.getPaddingBottom();
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.val$view.setPadding(this.paddingLeft, ((Integer) this.val$valueAnimator.getAnimatedValue()).intValue(), this.paddingRight, this.paddingBottom);
            }
        });
        valueAnimatorOfInt.setDuration(i9);
        return valueAnimatorOfInt;
    }
}
