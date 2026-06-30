package zendesk.belvedere;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f13465b;

    m(Context context) {
        this.f13464a = context.getApplicationContext();
        this.f13465b = new g(context, Build.VERSION.SDK_INT);
    }

    boolean a(String str) {
        return v.c(str, this.f13464a);
    }

    List b(int i7) {
        int iLastIndexOf;
        ArrayList arrayList = new ArrayList();
        Cursor cursorA = this.f13465b.a(i7);
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                try {
                    Uri contentUri = MediaStore.Files.getContentUri("external", cursorA.getLong(cursorA.getColumnIndex("_id")));
                    long j7 = cursorA.getLong(cursorA.getColumnIndex("_size"));
                    long j8 = cursorA.getLong(cursorA.getColumnIndex("width"));
                    long j9 = cursorA.getLong(cursorA.getColumnIndex("height"));
                    String string = cursorA.getString(cursorA.getColumnIndex("_display_name"));
                    String mimeTypeFromExtension = "image/jpeg";
                    if (!TextUtils.isEmpty(string) && (iLastIndexOf = string.lastIndexOf(".")) != -1) {
                        mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(string.substring(iLastIndexOf + 1));
                    }
                    arrayList.add(new MediaResult(null, contentUri, contentUri, string, mimeTypeFromExtension, j7, j8, j9));
                } catch (Throwable th) {
                    cursorA.close();
                    throw th;
                }
            }
        }
        if (cursorA != null) {
            cursorA.close();
        }
        return arrayList;
    }
}
