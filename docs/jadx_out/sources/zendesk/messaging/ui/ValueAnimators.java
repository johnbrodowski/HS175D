package zendesk.messaging.ui;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
abstract class ValueAnimators {
    static ValueAnimator topMarginAnimator(@NonNull final View view, int i7, int i8, long j7) {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i8);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: zendesk.messaging.ui.ValueAnimators.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                marginLayoutParams.topMargin = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                view.requestLayout();
            }
        });
        valueAnimatorOfInt.setDuration(j7);
        return valueAnimatorOfInt;
    }

    static ValueAnimator topPaddingAnimator(@NonNull View view, int i7, int i8, long j7) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i7, i8);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(view, valueAnimatorOfInt) { // from class: zendesk.messaging.ui.ValueAnimators.1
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
        valueAnimatorOfInt.setDuration(j7);
        return valueAnimatorOfInt;
    }
}
