package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Oscillator {
    public static final int BOUNCE = 6;
    public static final int COS_WAVE = 5;
    public static final int REVERSE_SAW_WAVE = 4;
    public static final int SAW_WAVE = 3;
    public static final int SIN_WAVE = 0;
    public static final int SQUARE_WAVE = 1;
    public static String TAG = "Oscillator";
    public static final int TRIANGLE_WAVE = 2;
    double[] mArea;
    int mType;
    float[] mPeriod = new float[0];
    double[] mPosition = new double[0];
    double PI2 = 6.283185307179586d;
    private boolean mNormalized = false;

    public void addPoint(double d8, float f7) {
        int length = this.mPeriod.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d8);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.mPosition = Arrays.copyOf(this.mPosition, length);
        this.mPeriod = Arrays.copyOf(this.mPeriod, length);
        this.mArea = new double[length];
        double[] dArr = this.mPosition;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.mPosition[iBinarySearch] = d8;
        this.mPeriod[iBinarySearch] = f7;
        this.mNormalized = false;
    }

    double getDP(double d8) {
        if (d8 <= 0.0d) {
            d8 = 1.0E-5d;
        } else if (d8 >= 1.0d) {
            d8 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d8);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i7 = -iBinarySearch;
        int i8 = i7 - 1;
        float[] fArr = this.mPeriod;
        float f7 = fArr[i8];
        int i9 = i7 - 2;
        float f8 = fArr[i9];
        double[] dArr = this.mPosition;
        double d9 = dArr[i8];
        double d10 = dArr[i9];
        double d11 = ((double) (f7 - f8)) / (d9 - d10);
        return (d8 * d11) + (((double) f8) - (d11 * d10));
    }

    double getP(double d8) {
        if (d8 < 0.0d) {
            d8 = 0.0d;
        } else if (d8 > 1.0d) {
            d8 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d8);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i7 = -iBinarySearch;
        int i8 = i7 - 1;
        float[] fArr = this.mPeriod;
        float f7 = fArr[i8];
        int i9 = i7 - 2;
        float f8 = fArr[i9];
        double[] dArr = this.mPosition;
        double d9 = dArr[i8];
        double d10 = dArr[i9];
        double d11 = ((double) (f7 - f8)) / (d9 - d10);
        return this.mArea[i9] + ((((double) f8) - (d11 * d10)) * (d8 - d10)) + ((d11 * ((d8 * d8) - (d10 * d10))) / 2.0d);
    }

    public double getSlope(double d8) {
        double dp;
        double dSignum;
        double dp2;
        double dp3;
        double dSin;
        switch (this.mType) {
            case 1:
                return 0.0d;
            case 2:
                dp = getDP(d8) * 4.0d;
                dSignum = Math.signum((((getP(d8) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                return dp * dSignum;
            case 3:
                dp2 = getDP(d8);
                return dp2 * 2.0d;
            case 4:
                dp2 = -getDP(d8);
                return dp2 * 2.0d;
            case 5:
                dp3 = (-this.PI2) * getDP(d8);
                dSin = Math.sin(this.PI2 * getP(d8));
                return dp3 * dSin;
            case 6:
                dp = getDP(d8) * 4.0d;
                dSignum = (((getP(d8) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                return dp * dSignum;
            default:
                dp3 = this.PI2 * getDP(d8);
                dSin = Math.cos(this.PI2 * getP(d8));
                return dp3 * dSin;
        }
    }

    public double getValue(double d8) {
        double dAbs;
        switch (this.mType) {
            case 1:
                return Math.signum(0.5d - (getP(d8) % 1.0d));
            case 2:
                dAbs = Math.abs((((getP(d8) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((getP(d8) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((getP(d8) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.PI2 * getP(d8));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((getP(d8) * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            default:
                return Math.sin(this.PI2 * getP(d8));
        }
        return 1.0d - dAbs;
    }

    public void normalize() {
        double d8 = 0.0d;
        int i7 = 0;
        while (true) {
            float[] fArr = this.mPeriod;
            if (i7 >= fArr.length) {
                break;
            }
            d8 += (double) fArr[i7];
            i7++;
        }
        double d9 = 0.0d;
        int i8 = 1;
        while (true) {
            float[] fArr2 = this.mPeriod;
            if (i8 >= fArr2.length) {
                break;
            }
            int i9 = i8 - 1;
            float f7 = (fArr2[i9] + fArr2[i8]) / 2.0f;
            double[] dArr = this.mPosition;
            d9 += (dArr[i8] - dArr[i9]) * ((double) f7);
            i8++;
        }
        int i10 = 0;
        while (true) {
            float[] fArr3 = this.mPeriod;
            if (i10 >= fArr3.length) {
                break;
            }
            fArr3[i10] = (float) (((double) fArr3[i10]) * (d8 / d9));
            i10++;
        }
        this.mArea[0] = 0.0d;
        int i11 = 1;
        while (true) {
            float[] fArr4 = this.mPeriod;
            if (i11 >= fArr4.length) {
                this.mNormalized = true;
                return;
            }
            int i12 = i11 - 1;
            float f8 = (fArr4[i12] + fArr4[i11]) / 2.0f;
            double[] dArr2 = this.mPosition;
            double d10 = dArr2[i11] - dArr2[i12];
            double[] dArr3 = this.mArea;
            dArr3[i11] = dArr3[i12] + (d10 * ((double) f8));
            i11++;
        }
    }

    public void setType(int i7) {
        this.mType = i7;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.mPosition) + " period=" + Arrays.toString(this.mPeriod);
    }
}
