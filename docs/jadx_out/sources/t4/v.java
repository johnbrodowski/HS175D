package t4;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {
    public static boolean a(Activity activity, String[] strArr) {
        if (!c(activity, strArr)) {
            return true;
        }
        activity.requestPermissions(strArr, 1);
        return false;
    }

    private static boolean b(Context context, String str) {
        return context.checkSelfPermission(str) == -1;
    }

    public static boolean c(Context context, String... strArr) {
        for (String str : strArr) {
            if (b(context, str)) {
                return true;
            }
        }
        return false;
    }
}
