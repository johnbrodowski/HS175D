package t4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static void a(Context context, File file, String str) {
        b(context, file, "*/*", str);
    }

    public static void b(Context context, File file, String str, String str2) {
        Intent intent = new Intent("android.intent.action.SEND");
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file);
        intent.addFlags(1);
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        intent.setType(str);
        Intent intentCreateChooser = Intent.createChooser(intent, str2);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intentCreateChooser);
        }
    }

    public static void c(Context context, List list, String str, String str2) {
        Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", (File) it.next());
            intent.addFlags(1);
            arrayList.add(uriForFile);
        }
        intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent.setType(str);
        Intent intentCreateChooser = Intent.createChooser(intent, str2);
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intentCreateChooser);
        }
    }

    public static void d(Context context, File file, String str) {
        b(context, file, "image/*", str);
    }

    public static void e(Context context, List list, String str) {
        c(context, list, "image/*", str);
    }

    public static void f(Context context, File file, String str) {
        b(context, file, "video/*", str);
    }

    public static void g(Context context, List list, String str) {
        c(context, list, "video/*", str);
    }
}
