package zendesk.messaging.ui;

import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;

/* JADX INFO: loaded from: classes2.dex */
abstract class UtilsAttachment {
    static String formatFileSize(Context context, long j7) {
        if (Build.VERSION.SDK_INT >= 26) {
            j7 = ((j7 * 1000000) / 1024) / 1024;
        }
        return Formatter.formatFileSize(context, j7);
    }
}
