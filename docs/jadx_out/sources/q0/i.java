package q0;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f10248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10249d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ActivityManager f10251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f10252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f10253d = 2.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f10254e = 4.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f10255f = 0.4f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f10256g = 0.33f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f10257h = 4194304;

        public a(Context context) {
            this.f10250a = context;
            this.f10251b = (ActivityManager) context.getSystemService("activity");
            this.f10252c = new b(context.getResources().getDisplayMetrics());
        }

        public i a() {
            return new i(this.f10250a, this.f10251b, this.f10252c, this.f10253d, this.f10254e, this.f10257h, this.f10255f, this.f10256g);
        }
    }

    private static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DisplayMetrics f10258a;

        public b(DisplayMetrics displayMetrics) {
            this.f10258a = displayMetrics;
        }

        @Override // q0.i.c
        public int a() {
            return this.f10258a.heightPixels;
        }

        @Override // q0.i.c
        public int b() {
            return this.f10258a.widthPixels;
        }
    }

    interface c {
        int a();

        int b();
    }

    i(Context context, ActivityManager activityManager, c cVar, float f7, float f8, int i7, float f9, float f10) {
        this.f10248c = context;
        i7 = e(activityManager) ? i7 / 2 : i7;
        this.f10249d = i7;
        int iC = c(activityManager, f9, f10);
        float fB = cVar.b() * cVar.a() * 4;
        int iRound = Math.round(fB * f8);
        int iRound2 = Math.round(fB * f7);
        int i8 = iC - i7;
        int i9 = iRound2 + iRound;
        if (i9 <= i8) {
            this.f10247b = iRound2;
            this.f10246a = iRound;
        } else {
            float f11 = i8 / (f8 + f7);
            this.f10247b = Math.round(f7 * f11);
            this.f10246a = Math.round(f11 * f8);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(f(this.f10247b));
            sb.append(", pool size: ");
            sb.append(f(this.f10246a));
            sb.append(", byte array size: ");
            sb.append(f(i7));
            sb.append(", memory class limited? ");
            sb.append(i9 > iC);
            sb.append(", max size: ");
            sb.append(f(iC));
            sb.append(", memoryClass: ");
            sb.append(activityManager.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(e(activityManager));
            Log.d("MemorySizeCalculator", sb.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f7, float f8) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (e(activityManager)) {
            f7 = f8;
        }
        return Math.round(memoryClass * f7);
    }

    private static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i7) {
        return Formatter.formatFileSize(this.f10248c, i7);
    }

    public int a() {
        return this.f10249d;
    }

    public int b() {
        return this.f10246a;
    }

    public int d() {
        return this.f10247b;
    }
}
