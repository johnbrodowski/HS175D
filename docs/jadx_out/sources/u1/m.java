package u1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f12262a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f12263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f12264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f12265d;

    public static int a(Context context) {
        b(context);
        return f12265d;
    }

    private static void b(Context context) {
        synchronized (f12262a) {
            try {
                if (f12263b) {
                    return;
                }
                f12263b = true;
                try {
                    Bundle bundle = y1.b.a(context).a(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f12264c = bundle.getString("com.google.app.id");
                    f12265d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e8) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
