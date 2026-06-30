package androidx.dynamicanimation.animation;

import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: loaded from: classes.dex */
public final class SpringForce implements Force {
    public static final float DAMPING_RATIO_HIGH_BOUNCY = 0.2f;
    public static final float DAMPING_RATIO_LOW_BOUNCY = 0.75f;
    public static final float DAMPING_RATIO_MEDIUM_BOUNCY = 0.5f;
    public static final float DAMPING_RATIO_NO_BOUNCY = 1.0f;
    public static final float STIFFNESS_HIGH = 10000.0f;
    public static final float STIFFNESS_LOW = 200.0f;
    public static final float STIFFNESS_MEDIUM = 1500.0f;
    public static final float STIFFNESS_VERY_LOW = 50.0f;
    private static final double UNSET = Double.MAX_VALUE;
    private static final double VELOCITY_THRESHOLD_MULTIPLIER = 62.5d;
    private double mDampedFreq;
    double mDampingRatio;
    private double mFinalPosition;
    private double mGammaMinus;
    private double mGammaPlus;
    private boolean mInitialized;
    private final DynamicAnimation.MassState mMassState;
    double mNaturalFreq;
    private double mValueThreshold;
    private double mVelocityThreshold;

    public SpringForce() {
        this.mNaturalFreq = Math.sqrt(1500.0d);
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = UNSET;
        this.mMassState = new DynamicAnimation.MassState();
    }

    private void init() {
        if (this.mInitialized) {
            return;
        }
        if (this.mFinalPosition == UNSET) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d8 = this.mDampingRatio;
        if (d8 > 1.0d) {
            double d9 = this.mNaturalFreq;
            this.mGammaPlus = ((-d8) * d9) + (d9 * Math.sqrt((d8 * d8) - 1.0d));
            double d10 = this.mDampingRatio;
            double d11 = this.mNaturalFreq;
            this.mGammaMinus = ((-d10) * d11) - (d11 * Math.sqrt((d10 * d10) - 1.0d));
        } else if (d8 >= 0.0d && d8 < 1.0d) {
            this.mDampedFreq = this.mNaturalFreq * Math.sqrt(1.0d - (d8 * d8));
        }
        this.mInitialized = true;
    }

    @Override // androidx.dynamicanimation.animation.Force
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public float getAcceleration(float f7, float f8) {
        float finalPosition = f7 - getFinalPosition();
        double d8 = this.mNaturalFreq;
        return (float) (((-(d8 * d8)) * ((double) finalPosition)) - (((d8 * 2.0d) * this.mDampingRatio) * ((double) f8)));
    }

    public float getDampingRatio() {
        return (float) this.mDampingRatio;
    }

    public float getFinalPosition() {
        return (float) this.mFinalPosition;
    }

    public float getStiffness() {
        double d8 = this.mNaturalFreq;
        return (float) (d8 * d8);
    }

    @Override // androidx.dynamicanimation.animation.Force
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean isAtEquilibrium(float f7, float f8) {
        return ((double) Math.abs(f8)) < this.mVelocityThreshold && ((double) Math.abs(f7 - getFinalPosition())) < this.mValueThreshold;
    }

    public SpringForce setDampingRatio(@FloatRange(from = 0.0d) float f7) {
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.mDampingRatio = f7;
        this.mInitialized = false;
        return this;
    }

    public SpringForce setFinalPosition(float f7) {
        this.mFinalPosition = f7;
        return this;
    }

    public SpringForce setStiffness(@FloatRange(from = 0.0d, fromInclusive = false) float f7) {
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.mNaturalFreq = Math.sqrt(f7);
        this.mInitialized = false;
        return this;
    }

    void setValueThreshold(double d8) {
        double dAbs = Math.abs(d8);
        this.mValueThreshold = dAbs;
        this.mVelocityThreshold = dAbs * VELOCITY_THRESHOLD_MULTIPLIER;
    }

    DynamicAnimation.MassState updateValues(double d8, double d9, long j7) {
        double dCos;
        double dPow;
        init();
        double d10 = j7 / 1000.0d;
        double d11 = d8 - this.mFinalPosition;
        double d12 = this.mDampingRatio;
        if (d12 > 1.0d) {
            double d13 = this.mGammaMinus;
            double d14 = this.mGammaPlus;
            double d15 = d11 - (((d13 * d11) - d9) / (d13 - d14));
            double d16 = ((d11 * d13) - d9) / (d13 - d14);
            dPow = (Math.pow(2.718281828459045d, d13 * d10) * d15) + (Math.pow(2.718281828459045d, this.mGammaPlus * d10) * d16);
            double d17 = this.mGammaMinus;
            double dPow2 = d15 * d17 * Math.pow(2.718281828459045d, d17 * d10);
            double d18 = this.mGammaPlus;
            dCos = dPow2 + (d16 * d18 * Math.pow(2.718281828459045d, d18 * d10));
        } else if (d12 == 1.0d) {
            double d19 = this.mNaturalFreq;
            double d20 = d9 + (d19 * d11);
            double d21 = d11 + (d20 * d10);
            dPow = Math.pow(2.718281828459045d, (-d19) * d10) * d21;
            double dPow3 = d21 * Math.pow(2.718281828459045d, (-this.mNaturalFreq) * d10);
            double d22 = this.mNaturalFreq;
            dCos = (d20 * Math.pow(2.718281828459045d, (-d22) * d10)) + (dPow3 * (-d22));
        } else {
            double d23 = 1.0d / this.mDampedFreq;
            double d24 = this.mNaturalFreq;
            double d25 = d23 * ((d12 * d24 * d11) + d9);
            double dPow4 = Math.pow(2.718281828459045d, (-d12) * d24 * d10) * ((Math.cos(this.mDampedFreq * d10) * d11) + (Math.sin(this.mDampedFreq * d10) * d25));
            double d26 = this.mNaturalFreq;
            double d27 = this.mDampingRatio;
            double d28 = (-d26) * dPow4 * d27;
            double dPow5 = Math.pow(2.718281828459045d, (-d27) * d26 * d10);
            double d29 = this.mDampedFreq;
            double dSin = (-d29) * d11 * Math.sin(d29 * d10);
            double d30 = this.mDampedFreq;
            dCos = d28 + (dPow5 * (dSin + (d25 * d30 * Math.cos(d30 * d10))));
            dPow = dPow4;
        }
        DynamicAnimation.MassState massState = this.mMassState;
        massState.mValue = (float) (dPow + this.mFinalPosition);
        massState.mVelocity = (float) dCos;
        return massState;
    }

    public SpringForce(float f7) {
        this.mNaturalFreq = Math.sqrt(1500.0d);
        this.mDampingRatio = 0.5d;
        this.mInitialized = false;
        this.mFinalPosition = UNSET;
        this.mMassState = new DynamicAnimation.MassState();
        this.mFinalPosition = f7;
    }
}
