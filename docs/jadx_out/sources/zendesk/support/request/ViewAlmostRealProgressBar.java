package zendesk.support.request;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import e5.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ViewAlmostRealProgressBar extends ProgressBar {
    public static final long ALPHA_FADE_DURATION = 100;
    public static final long START_DEBOUNCE_TIME = 100;
    public static final long STOP_ANIMATION_DURATION = 300;
    public static final long STOP_DEBOUNCE_TIME = 200;
    private StateAwareAnimator finishAnimator;
    private Handler handler;
    private StateAwareAnimator progressAnimator;
    private Runnable startDebounceRunnable;
    private List<Step> steps;
    private Runnable stopDebounceRunnable;
    public static final List<Step> SIMPLE_PROGRESSBAR = Collections.singletonList(new Step(60, 4000));
    public static final List<Step> DONT_STOP_MOVING = Arrays.asList(new Step(60, 4000), new Step(90, 15000));

    static class State extends View.BaseSavedState {
        public static final Parcelable.Creator<State> CREATOR = new Parcelable.Creator<State>() { // from class: zendesk.support.request.ViewAlmostRealProgressBar.State.1
            @Override // android.os.Parcelable.Creator
            public State createFromParcel(Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public State[] newArray(int i7) {
                return new State[i7];
            }
        };
        private final int progress;
        private final List<Step> steps;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.progress);
            parcel.writeTypedList(this.steps);
        }

        public State(Parcelable parcelable, int i7, List<Step> list) {
            super(parcelable);
            this.progress = i7;
            this.steps = list;
        }

        private State(Parcel parcel) {
            super(parcel);
            this.progress = parcel.readInt();
            ArrayList arrayList = new ArrayList();
            this.steps = arrayList;
            parcel.readTypedList(arrayList, Step.CREATOR);
        }
    }

    private static class StateAwareAnimator extends AnimatorListenerAdapter {
        private final Animator animatorSet;
        private boolean started = false;
        private boolean ended = false;

        StateAwareAnimator(Animator animator) {
            this.animatorSet = animator;
            animator.addListener(this);
        }

        Animator get() {
            return this.animatorSet;
        }

        boolean isEnded() {
            return this.ended;
        }

        boolean isStarted() {
            return this.started;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.started = false;
            this.ended = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.started = false;
            this.ended = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            this.started = true;
            this.ended = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.started = true;
            this.ended = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static class Step implements Parcelable, Comparable<Step> {
        public static final Parcelable.Creator<Step> CREATOR = new Parcelable.Creator<Step>() { // from class: zendesk.support.request.ViewAlmostRealProgressBar.Step.1
            @Override // android.os.Parcelable.Creator
            public Step createFromParcel(Parcel parcel) {
                return new Step(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public Step[] newArray(int i7) {
                return new Step[i7];
            }
        };
        private final int target;
        private final long time;

        Step(int i7, long j7) {
            this.target = i7;
            this.time = j7;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeInt(this.target);
            parcel.writeLong(this.time);
        }

        @Override // java.lang.Comparable
        public int compareTo(@NonNull Step step) {
            return this.target - step.target;
        }

        Step(Parcel parcel) {
            this.target = parcel.readInt();
            this.time = parcel.readLong();
        }
    }

    public ViewAlmostRealProgressBar(Context context) {
        super(context);
        this.handler = new Handler(Looper.getMainLooper());
    }

    private Step adjustTime(int i7, int i8, Step step) {
        return new Step(step.target, (long) (step.time * (1.0f - ((i7 - i8) / (step.target - i8)))));
    }

    private StateAwareAnimator endAnimation(long j7) {
        Animator animatorProgressAnimator = progressAnimator(getProgress(), 100, j7);
        Animator animatorProgressBarAlphaAnimator = progressBarAlphaAnimator(1.0f, 0.0f, 100L);
        Animator animatorProgressAnimator2 = progressAnimator(100, 0, 0L);
        Animator animatorProgressBarAlphaAnimator2 = progressBarAlphaAnimator(0.0f, 1.0f, 0L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(animatorProgressAnimator).before(animatorProgressBarAlphaAnimator);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(animatorProgressAnimator2).before(animatorProgressBarAlphaAnimator2);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(j7);
        animatorSet3.play(animatorSet).before(animatorSet2);
        return new StateAwareAnimator(animatorSet3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishAnimation(long j7) {
        StateAwareAnimator stateAwareAnimator = this.progressAnimator;
        if (stateAwareAnimator != null) {
            stateAwareAnimator.get().cancel();
            this.progressAnimator = null;
            StateAwareAnimator stateAwareAnimatorEndAnimation = endAnimation(j7);
            this.finishAnimator = stateAwareAnimatorEndAnimation;
            stateAwareAnimatorEndAnimation.get().start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kickOffAnimation(List<Step> list, int i7) {
        if (this.progressAnimator == null) {
            StateAwareAnimator stateAwareAnimator = this.finishAnimator;
            long duration = (stateAwareAnimator == null || !stateAwareAnimator.isStarted() || this.finishAnimator.isEnded()) ? 0L : this.finishAnimator.get().getDuration();
            this.finishAnimator = null;
            StateAwareAnimator stateAwareAnimatorStartAnimation = startAnimation(list, i7, duration);
            this.progressAnimator = stateAwareAnimatorStartAnimation;
            stateAwareAnimatorStartAnimation.get().start();
        }
    }

    private Animator progressAnimator(int i7, int i8, long j7) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, NotificationCompat.CATEGORY_PROGRESS, i7, i8);
        objectAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfInt.setDuration(j7);
        return objectAnimatorOfInt;
    }

    private Animator progressBarAlphaAnimator(float f7, float f8, long j7) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", f7, f8);
        objectAnimatorOfFloat.setDuration(j7);
        return objectAnimatorOfFloat;
    }

    private void restoreProgress(State state) {
        if (state.progress <= 0) {
            setProgress(0);
            return;
        }
        ArrayList arrayList = new ArrayList(state.steps);
        ArrayList arrayList2 = new ArrayList();
        int i7 = 0;
        for (Step step : state.steps) {
            if (state.progress < step.target) {
                arrayList2.add(step);
            } else {
                i7 = step.target;
            }
        }
        if (a.i(arrayList2)) {
            arrayList2.add(0, adjustTime(state.progress, i7, arrayList2.remove(0)));
        }
        kickOffAnimation(arrayList2, state.progress);
        this.steps = arrayList;
    }

    private StateAwareAnimator startAnimation(List<Step> list, int i7, long j7) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Step step : list) {
            Animator animatorProgressAnimator = progressAnimator(i7, step.target, step.time);
            int i8 = step.target;
            arrayList.add(animatorProgressAnimator);
            i7 = i8;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(arrayList);
        animatorSet.setStartDelay(j7);
        return new StateAwareAnimator(animatorSet);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof State) {
            State state = (State) parcelable;
            restoreProgress(state);
            parcelable = state.getSuperState();
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public Parcelable onSaveInstanceState() {
        if (this.progressAnimator != null && this.stopDebounceRunnable == null) {
            return new State(super.onSaveInstanceState(), getProgress(), this.steps);
        }
        setProgress(0);
        return super.onSaveInstanceState();
    }

    public void start(final List<Step> list) {
        Runnable runnable = this.stopDebounceRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.stopDebounceRunnable = null;
        } else if (this.startDebounceRunnable == null) {
            Runnable runnable2 = new Runnable() { // from class: zendesk.support.request.ViewAlmostRealProgressBar.1
                @Override // java.lang.Runnable
                public void run() {
                    ViewAlmostRealProgressBar.this.startDebounceRunnable = null;
                    List listC = a.c(list);
                    Collections.sort(listC);
                    ViewAlmostRealProgressBar.this.steps = listC;
                    ViewAlmostRealProgressBar viewAlmostRealProgressBar = ViewAlmostRealProgressBar.this;
                    viewAlmostRealProgressBar.kickOffAnimation(viewAlmostRealProgressBar.steps, 0);
                }
            };
            this.startDebounceRunnable = runnable2;
            this.handler.postDelayed(runnable2, 100L);
        }
    }

    public void stop(final long j7) {
        Runnable runnable = this.startDebounceRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.startDebounceRunnable = null;
        } else if (this.stopDebounceRunnable == null) {
            Runnable runnable2 = new Runnable() { // from class: zendesk.support.request.ViewAlmostRealProgressBar.2
                @Override // java.lang.Runnable
                public void run() {
                    ViewAlmostRealProgressBar.this.stopDebounceRunnable = null;
                    ViewAlmostRealProgressBar.this.finishAnimation(j7);
                }
            };
            this.stopDebounceRunnable = runnable2;
            this.handler.postDelayed(runnable2, 200L);
        }
    }

    public ViewAlmostRealProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.handler = new Handler(Looper.getMainLooper());
    }

    public ViewAlmostRealProgressBar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.handler = new Handler(Looper.getMainLooper());
    }
}
