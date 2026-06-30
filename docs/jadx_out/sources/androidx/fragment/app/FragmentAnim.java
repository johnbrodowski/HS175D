package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.fragment.R;
import androidx.fragment.app.FragmentTransition;

/* JADX INFO: loaded from: classes.dex */
class FragmentAnim {
    private FragmentAnim() {
    }

    static void animateRemoveFragment(@NonNull final Fragment fragment, @NonNull AnimationOrAnimator animationOrAnimator, @NonNull final FragmentTransition.Callback callback) {
        final View view = fragment.mView;
        final ViewGroup viewGroup = fragment.mContainer;
        viewGroup.startViewTransition(view);
        final CancellationSignal cancellationSignal = new CancellationSignal();
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: androidx.fragment.app.FragmentAnim.1
            @Override // androidx.core.os.CancellationSignal.OnCancelListener
            public void onCancel() {
                if (fragment.getAnimatingAway() != null) {
                    View animatingAway = fragment.getAnimatingAway();
                    fragment.setAnimatingAway(null);
                    animatingAway.clearAnimation();
                }
                fragment.setAnimator(null);
            }
        });
        callback.onStart(fragment, cancellationSignal);
        if (animationOrAnimator.animation != null) {
            EndViewTransitionAnimation endViewTransitionAnimation = new EndViewTransitionAnimation(animationOrAnimator.animation, viewGroup, view);
            fragment.setAnimatingAway(fragment.mView);
            endViewTransitionAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: androidx.fragment.app.FragmentAnim.2
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    viewGroup.post(new Runnable() { // from class: androidx.fragment.app.FragmentAnim.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (fragment.getAnimatingAway() != null) {
                                fragment.setAnimatingAway(null);
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                callback.onComplete(fragment, cancellationSignal);
                            }
                        }
                    });
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            fragment.mView.startAnimation(endViewTransitionAnimation);
            return;
        }
        Animator animator = animationOrAnimator.animator;
        fragment.setAnimator(animator);
        animator.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.FragmentAnim.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                viewGroup.endViewTransition(view);
                Animator animator3 = fragment.getAnimator();
                fragment.setAnimator(null);
                if (animator3 == null || viewGroup.indexOfChild(view) >= 0) {
                    return;
                }
                callback.onComplete(fragment, cancellationSignal);
            }
        });
        animator.setTarget(fragment.mView);
        animator.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0069 A[Catch: RuntimeException -> 0x006f, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x006f, blocks: (B:29:0x0063, B:31:0x0069), top: B:48:0x0063 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static androidx.fragment.app.FragmentAnim.AnimationOrAnimator loadAnimation(@androidx.annotation.NonNull android.content.Context r5, @androidx.annotation.NonNull androidx.fragment.app.FragmentContainer r6, @androidx.annotation.NonNull androidx.fragment.app.Fragment r7, boolean r8) {
        /*
            int r0 = r7.getNextTransition()
            int r1 = r7.getNextAnim()
            r2 = 0
            r7.setNextAnim(r2)
            int r2 = r7.mContainerId
            android.view.View r6 = r6.onFindViewById(r2)
            r2 = 0
            if (r6 == 0) goto L20
            int r3 = androidx.fragment.R.id.visible_removing_fragment_view_tag
            java.lang.Object r4 = r6.getTag(r3)
            if (r4 == 0) goto L20
            r6.setTag(r3, r2)
        L20:
            android.view.ViewGroup r6 = r7.mContainer
            if (r6 == 0) goto L2b
            android.animation.LayoutTransition r6 = r6.getLayoutTransition()
            if (r6 == 0) goto L2b
            return r2
        L2b:
            android.view.animation.Animation r6 = r7.onCreateAnimation(r0, r8, r1)
            if (r6 == 0) goto L37
            androidx.fragment.app.FragmentAnim$AnimationOrAnimator r5 = new androidx.fragment.app.FragmentAnim$AnimationOrAnimator
            r5.<init>(r6)
            return r5
        L37:
            android.animation.Animator r6 = r7.onCreateAnimator(r0, r8, r1)
            if (r6 == 0) goto L43
            androidx.fragment.app.FragmentAnim$AnimationOrAnimator r5 = new androidx.fragment.app.FragmentAnim$AnimationOrAnimator
            r5.<init>(r6)
            return r5
        L43:
            if (r1 == 0) goto L7f
            android.content.res.Resources r6 = r5.getResources()
            java.lang.String r6 = r6.getResourceTypeName(r1)
            java.lang.String r7 = "anim"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L63
            android.view.animation.Animation r7 = android.view.animation.AnimationUtils.loadAnimation(r5, r1)     // Catch: android.content.res.Resources.NotFoundException -> L61 java.lang.RuntimeException -> L63
            if (r7 == 0) goto L7f
            androidx.fragment.app.FragmentAnim$AnimationOrAnimator r3 = new androidx.fragment.app.FragmentAnim$AnimationOrAnimator     // Catch: android.content.res.Resources.NotFoundException -> L61 java.lang.RuntimeException -> L63
            r3.<init>(r7)     // Catch: android.content.res.Resources.NotFoundException -> L61 java.lang.RuntimeException -> L63
            return r3
        L61:
            r5 = move-exception
            throw r5
        L63:
            android.animation.Animator r7 = android.animation.AnimatorInflater.loadAnimator(r5, r1)     // Catch: java.lang.RuntimeException -> L6f
            if (r7 == 0) goto L7f
            androidx.fragment.app.FragmentAnim$AnimationOrAnimator r3 = new androidx.fragment.app.FragmentAnim$AnimationOrAnimator     // Catch: java.lang.RuntimeException -> L6f
            r3.<init>(r7)     // Catch: java.lang.RuntimeException -> L6f
            return r3
        L6f:
            r7 = move-exception
            if (r6 != 0) goto L7e
            android.view.animation.Animation r6 = android.view.animation.AnimationUtils.loadAnimation(r5, r1)
            if (r6 == 0) goto L7f
            androidx.fragment.app.FragmentAnim$AnimationOrAnimator r5 = new androidx.fragment.app.FragmentAnim$AnimationOrAnimator
            r5.<init>(r6)
            return r5
        L7e:
            throw r7
        L7f:
            if (r0 != 0) goto L82
            return r2
        L82:
            int r6 = transitToAnimResourceId(r0, r8)
            if (r6 >= 0) goto L89
            return r2
        L89:
            androidx.fragment.app.FragmentAnim$AnimationOrAnimator r7 = new androidx.fragment.app.FragmentAnim$AnimationOrAnimator
            android.view.animation.Animation r5 = android.view.animation.AnimationUtils.loadAnimation(r5, r6)
            r7.<init>(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentAnim.loadAnimation(android.content.Context, androidx.fragment.app.FragmentContainer, androidx.fragment.app.Fragment, boolean):androidx.fragment.app.FragmentAnim$AnimationOrAnimator");
    }

    @AnimRes
    private static int transitToAnimResourceId(int i7, boolean z7) {
        if (i7 == 4097) {
            return z7 ? R.anim.fragment_open_enter : R.anim.fragment_open_exit;
        }
        if (i7 == 4099) {
            return z7 ? R.anim.fragment_fade_enter : R.anim.fragment_fade_exit;
        }
        if (i7 != 8194) {
            return -1;
        }
        return z7 ? R.anim.fragment_close_enter : R.anim.fragment_close_exit;
    }

    static class AnimationOrAnimator {
        public final Animation animation;
        public final Animator animator;

        AnimationOrAnimator(Animation animation) {
            this.animation = animation;
            this.animator = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        AnimationOrAnimator(Animator animator) {
            this.animation = null;
            this.animator = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    private static class EndViewTransitionAnimation extends AnimationSet implements Runnable {
        private boolean mAnimating;
        private final View mChild;
        private boolean mEnded;
        private final ViewGroup mParent;
        private boolean mTransitionEnded;

        EndViewTransitionAnimation(@NonNull Animation animation, @NonNull ViewGroup viewGroup, @NonNull View view) {
            super(false);
            this.mAnimating = true;
            this.mParent = viewGroup;
            this.mChild = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j7, @NonNull Transformation transformation) {
            this.mAnimating = true;
            if (this.mEnded) {
                return !this.mTransitionEnded;
            }
            if (!super.getTransformation(j7, transformation)) {
                this.mEnded = true;
                OneShotPreDrawListener.add(this.mParent, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mEnded || !this.mAnimating) {
                this.mParent.endViewTransition(this.mChild);
                this.mTransitionEnded = true;
            } else {
                this.mAnimating = false;
                this.mParent.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j7, @NonNull Transformation transformation, float f7) {
            this.mAnimating = true;
            if (this.mEnded) {
                return !this.mTransitionEnded;
            }
            if (!super.getTransformation(j7, transformation, f7)) {
                this.mEnded = true;
                OneShotPreDrawListener.add(this.mParent, this);
            }
            return true;
        }
    }
}
