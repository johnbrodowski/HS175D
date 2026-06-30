package t4;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static double f10957a = 3.141592653589793d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static double f10958b = 6378245.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static double f10959c = 0.006693421622965943d;

    public static double[] a(double d8, double d9) {
        double[] dArrF = f(d8, d9);
        return new double[]{(d8 * 2.0d) - dArrF[0], (d9 * 2.0d) - dArrF[1]};
    }

    public static boolean b(double d8, double d9) {
        if (d9 <= 120.0d || d9 >= 122.0d || d8 >= 25.23d || d8 <= 21.98d) {
            return (d9 <= 124.18338d || d9 >= 134.9560546d || d8 >= 42.518361d || d8 <= 25.32416d) && d8 > 18.0d && d8 < 41.5d && d9 < 124.0d && d9 > 80.0d;
        }
        return false;
    }

    public static boolean c(double d8, double d9) {
        if (d9 <= 120.0d || d9 >= 122.0d || d8 >= 25.23d || d8 <= 21.98d) {
            return d8 > 3.837031d && d8 < 53.563624d && d9 < 135.09567d && d9 > 73.502355d;
        }
        return true;
    }

    public static boolean d(float f7, float f8) {
        if (f8 >= 150.0f || f8 <= 129.45d || f7 >= 40.0f || f7 <= 27.0f) {
            return f8 < 150.0f && f8 > 137.0f && f7 >= 40.0f && f7 < 46.0f;
        }
        return true;
    }

    public static boolean e(double d8, double d9) {
        return d9 < 72.004d || d9 > 137.8347d || d8 < 0.8293d || d8 > 55.8271d;
    }

    public static double[] f(double d8, double d9) {
        if (e(d8, d9)) {
            return new double[]{d8, d9};
        }
        double d10 = d9 - 105.0d;
        double d11 = d8 - 35.0d;
        double dG = g(d10, d11);
        double dH = h(d10, d11);
        double d12 = (d8 / 180.0d) * f10957a;
        double dSin = Math.sin(d12);
        double d13 = 1.0d - ((f10959c * dSin) * dSin);
        double dSqrt = Math.sqrt(d13);
        double d14 = f10958b;
        return new double[]{d8 + ((dG * 180.0d) / ((((1.0d - f10959c) * d14) / (d13 * dSqrt)) * f10957a)), d9 + ((dH * 180.0d) / (((d14 / dSqrt) * Math.cos(d12)) * f10957a))};
    }

    public static double g(double d8, double d9) {
        double d10 = d8 * 2.0d;
        return (-100.0d) + d10 + (d9 * 3.0d) + (d9 * 0.2d * d9) + (0.1d * d8 * d9) + (Math.sqrt(Math.abs(d8)) * 0.2d) + ((((Math.sin((d8 * 6.0d) * f10957a) * 20.0d) + (Math.sin(d10 * f10957a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f10957a * d9) * 20.0d) + (Math.sin((d9 / 3.0d) * f10957a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d9 / 12.0d) * f10957a) * 160.0d) + (Math.sin((d9 * f10957a) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    public static double h(double d8, double d9) {
        double d10 = d8 * 0.1d;
        return d8 + 300.0d + (d9 * 2.0d) + (d10 * d8) + (d10 * d9) + (Math.sqrt(Math.abs(d8)) * 0.1d) + ((((Math.sin((6.0d * d8) * f10957a) * 20.0d) + (Math.sin((d8 * 2.0d) * f10957a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f10957a * d8) * 20.0d) + (Math.sin((d8 / 3.0d) * f10957a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d8 / 12.0d) * f10957a) * 150.0d) + (Math.sin((d8 / 30.0d) * f10957a) * 300.0d)) * 2.0d) / 3.0d);
    }
}
