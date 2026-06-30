package zendesk.commonui;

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
import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class AlmostRealProgressBar extends ProgressBar {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f13520g = Arrays.asList(new Step(60, 4000), new Step(90, 15000));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f13521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f13522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f13523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Handler f13524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f13525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f13526f;

    static class State extends View.BaseSavedState {
        public static final Parcelable.Creator<State> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f13528b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(Parcel parcel) {
                return new State(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i7) {
                return new State[i7];
            }
        }

        /* synthetic */ State(Parcel parcel, a aVar) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.f13527a);
            parcel.writeTypedList(this.f13528b);
        }

        public State(Parcelable parcelable, int i7, List list) {
            super(parcelable);
            this.f13527a = i7;
            this.f13528b = list;
        }

        private State(Parcel parcel) {
            super(parcel);
            this.f13527a = parcel.readInt();
            ArrayList arrayList = new ArrayList();
            this.f13528b = arrayList;
            parcel.readTypedList(arrayList, Step.CREATOR);
        }
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f13531a;

        a(List list) {
            this.f13531a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlmostRealProgressBar.this.f13526f = null;
            List listC = e5.a.c(this.f13531a);
            Collections.sort(listC);
            AlmostRealProgressBar.this.f13523c = listC;
            AlmostRealProgressBar almostRealProgressBar = AlmostRealProgressBar.this;
            almostRealProgressBar.j(almostRealProgressBar.f13523c, 0);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f13533a;

        b(long j7) {
            this.f13533a = j7;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlmostRealProgressBar.this.f13525e = null;
            AlmostRealProgressBar.this.i(this.f13533a);
        }
    }

    private static class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Animator f13535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f13536b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f13537c = false;

        c(Animator animator) {
            this.f13535a = animator;
            animator.addListener(this);
        }

        Animator a() {
            return this.f13535a;
        }

        boolean b() {
            return this.f13537c;
        }

        boolean c() {
            return this.f13536b;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f13536b = false;
            this.f13537c = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f13536b = false;
            this.f13537c = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            this.f13536b = true;
            this.f13537c = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f13536b = true;
            this.f13537c = false;
        }
    }

    public AlmostRealProgressBar(Context context) {
        super(context);
        this.f13524d = new Handler(Looper.getMainLooper());
    }

    private Step g(int i7, int i8, Step step) {
        return new Step(step.f13529a, (long) (step.f13530b * (1.0f - ((i7 - i8) / (step.f13529a - i8)))));
    }

    private c h(long j7) {
        Animator animatorK = k(getProgress(), 100, j7);
        Animator animatorL = l(1.0f, 0.0f, 100L);
        Animator animatorK2 = k(100, 0, 0L);
        Animator animatorL2 = l(0.0f, 1.0f, 0L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(animatorK).before(animatorL);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(animatorK2).before(animatorL2);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.setDuration(j7);
        animatorSet3.play(animatorSet).before(animatorSet2);
        return new c(animatorSet3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(long j7) {
        c cVar = this.f13521a;
        if (cVar != null) {
            cVar.a().cancel();
            this.f13521a = null;
            c cVarH = h(j7);
            this.f13522b = cVarH;
            cVarH.a().start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(List list, int i7) {
        if (this.f13521a == null) {
            c cVar = this.f13522b;
            long duration = (cVar == null || !cVar.c() || this.f13522b.b()) ? 0L : this.f13522b.a().getDuration();
            this.f13522b = null;
            c cVarO = o(list, i7, duration);
            this.f13521a = cVarO;
            cVarO.a().start();
        }
    }

    private Animator k(int i7, int i8, long j7) {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, NotificationCompat.CATEGORY_PROGRESS, i7, i8);
        objectAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfInt.setDuration(j7);
        return objectAnimatorOfInt;
    }

    private Animator l(float f7, float f8, long j7) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", f7, f8);
        objectAnimatorOfFloat.setDuration(j7);
        return objectAnimatorOfFloat;
    }

    private void m(State state) {
        if (state.f13527a <= 0) {
            setProgress(0);
            return;
        }
        ArrayList arrayList = new ArrayList(state.f13528b);
        ArrayList arrayList2 = new ArrayList();
        int i7 = 0;
        for (Step step : state.f13528b) {
            if (state.f13527a < step.f13529a) {
                arrayList2.add(step);
            } else {
                i7 = step.f13529a;
            }
        }
        if (e5.a.i(arrayList2)) {
            arrayList2.add(0, g(state.f13527a, i7, (Step) arrayList2.remove(0)));
        }
        j(arrayList2, state.f13527a);
        this.f13523c = arrayList;
    }

    private c o(List list, int i7, long j7) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Step step = (Step) it.next();
            Animator animatorK = k(i7, step.f13529a, step.f13530b);
            int i8 = step.f13529a;
            arrayList.add(animatorK);
            i7 = i8;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(arrayList);
        animatorSet.setStartDelay(j7);
        return new c(animatorSet);
    }

    public void n(List list) {
        Runnable runnable = this.f13525e;
        if (runnable != null) {
            this.f13524d.removeCallbacks(runnable);
            this.f13525e = null;
        } else if (this.f13526f == null) {
            a aVar = new a(list);
            this.f13526f = aVar;
            this.f13524d.postDelayed(aVar, 100L);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof State) {
            State state = (State) parcelable;
            m(state);
            parcelable = state.getSuperState();
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public Parcelable onSaveInstanceState() {
        if (this.f13521a != null && this.f13525e == null) {
            return new State(super.onSaveInstanceState(), getProgress(), this.f13523c);
        }
        setProgress(0);
        return super.onSaveInstanceState();
    }

    public void p(long j7) {
        Runnable runnable = this.f13526f;
        if (runnable != null) {
            this.f13524d.removeCallbacks(runnable);
            this.f13526f = null;
        } else if (this.f13525e == null) {
            b bVar = new b(j7);
            this.f13525e = bVar;
            this.f13524d.postDelayed(bVar, 200L);
        }
    }

    static class Step implements Parcelable, Comparable<Step> {
        public static final Parcelable.Creator<Step> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f13529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f13530b;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Step createFromParcel(Parcel parcel) {
                return new Step(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Step[] newArray(int i7) {
                return new Step[i7];
            }
        }

        Step(int i7, long j7) {
            this.f13529a = i7;
            this.f13530b = j7;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public int compareTo(Step step) {
            return this.f13529a - step.f13529a;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeInt(this.f13529a);
            parcel.writeLong(this.f13530b);
        }

        Step(Parcel parcel) {
            this.f13529a = parcel.readInt();
            this.f13530b = parcel.readLong();
        }
    }

    public AlmostRealProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13524d = new Handler(Looper.getMainLooper());
    }

    public AlmostRealProgressBar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f13524d = new Handler(Looper.getMainLooper());
    }
}
