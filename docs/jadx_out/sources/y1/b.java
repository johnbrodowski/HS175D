package y1;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f13135b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f13136a = null;

    public static a a(Context context) {
        return f13135b.b(context);
    }

    public final synchronized a b(Context context) {
        try {
            if (this.f13136a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f13136a = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f13136a;
    }
}
