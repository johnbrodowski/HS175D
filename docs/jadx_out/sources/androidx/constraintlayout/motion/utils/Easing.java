package androidx.constraintlayout.motion.utils;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Easing {
    private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
    private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
    private static final String LINEAR = "cubic(1, 1, 0, 0)";
    private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
    String str = "identity";
    static Easing sDefault = new Easing();
    private static final String STANDARD_NAME = "standard";
    private static final String ACCELERATE_NAME = "accelerate";
    private static final String DECELERATE_NAME = "decelerate";
    private static final String LINEAR_NAME = "linear";
    public static String[] NAMED_EASING = {STANDARD_NAME, ACCELERATE_NAME, DECELERATE_NAME, LINEAR_NAME};

    public static Easing getInterpolator(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new CubicEasing(str);
        }
        switch (str) {
            case "accelerate":
                return new CubicEasing(ACCELERATE);
            case "decelerate":
                return new CubicEasing(DECELERATE);
            case "linear":
                return new CubicEasing(LINEAR);
            case "standard":
                return new CubicEasing(STANDARD);
            default:
                Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(NAMED_EASING));
                return sDefault;
        }
    }

    public double get(double d8) {
        return d8;
    }

    public double getDiff(double d8) {
        return 1.0d;
    }

    public String toString() {
        return this.str;
    }

    static class CubicEasing extends Easing {
        private static double d_error = 1.0E-4d;
        private static double error = 0.01d;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        double f197x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        double f198x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        double f199y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        double f200y2;

        CubicEasing(String str) {
            this.str = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f197x1 = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i7 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i7);
            this.f199y1 = Double.parseDouble(str.substring(i7, iIndexOf3).trim());
            int i8 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i8);
            this.f198x2 = Double.parseDouble(str.substring(i8, iIndexOf4).trim());
            int i9 = iIndexOf4 + 1;
            this.f200y2 = Double.parseDouble(str.substring(i9, str.indexOf(41, i9)).trim());
        }

        private double getDiffX(double d8) {
            double d9 = 1.0d - d8;
            double d10 = this.f197x1;
            double d11 = this.f198x2;
            return (d9 * 3.0d * d9 * d10) + (d9 * 6.0d * d8 * (d11 - d10)) + (3.0d * d8 * d8 * (1.0d - d11));
        }

        private double getDiffY(double d8) {
            double d9 = 1.0d - d8;
            double d10 = this.f199y1;
            double d11 = this.f200y2;
            return (d9 * 3.0d * d9 * d10) + (d9 * 6.0d * d8 * (d11 - d10)) + (3.0d * d8 * d8 * (1.0d - d11));
        }

        private double getX(double d8) {
            double d9 = 1.0d - d8;
            double d10 = 3.0d * d9;
            return (this.f197x1 * d9 * d10 * d8) + (this.f198x2 * d10 * d8 * d8) + (d8 * d8 * d8);
        }

        private double getY(double d8) {
            double d9 = 1.0d - d8;
            double d10 = 3.0d * d9;
            return (this.f199y1 * d9 * d10 * d8) + (this.f200y2 * d10 * d8 * d8) + (d8 * d8 * d8);
        }

        @Override // androidx.constraintlayout.motion.utils.Easing
        public double get(double d8) {
            if (d8 <= 0.0d) {
                return 0.0d;
            }
            if (d8 >= 1.0d) {
                return 1.0d;
            }
            double d9 = 0.5d;
            double d10 = 0.5d;
            while (d9 > error) {
                d9 *= 0.5d;
                d10 = getX(d10) < d8 ? d10 + d9 : d10 - d9;
            }
            double d11 = d10 - d9;
            double x7 = getX(d11);
            double d12 = d10 + d9;
            double x8 = getX(d12);
            double y7 = getY(d11);
            return (((getY(d12) - y7) * (d8 - x7)) / (x8 - x7)) + y7;
        }

        @Override // androidx.constraintlayout.motion.utils.Easing
        public double getDiff(double d8) {
            double d9 = 0.5d;
            double d10 = 0.5d;
            while (d9 > d_error) {
                d9 *= 0.5d;
                d10 = getX(d10) < d8 ? d10 + d9 : d10 - d9;
            }
            double d11 = d10 - d9;
            double d12 = d10 + d9;
            return (getY(d12) - getY(d11)) / (getX(d12) - getX(d11));
        }

        void setup(double d8, double d9, double d10, double d11) {
            this.f197x1 = d8;
            this.f199y1 = d9;
            this.f198x2 = d10;
            this.f200y2 = d11;
        }

        public CubicEasing(double d8, double d9, double d10, double d11) {
            setup(d8, d9, d10, d11);
        }
    }
}
