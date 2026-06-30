package zendesk.belvedere;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.provider.MediaStore;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f13428c = {"_id", "_display_name", "_size", "width", "height"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13430b;

    g(Context context, int i7) {
        this.f13429a = context;
        this.f13430b = i7;
    }

    Cursor a(int i7) {
        if (this.f13429a == null) {
            return null;
        }
        String strB = b();
        if (this.f13430b < 26) {
            return this.f13429a.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, f13428c, null, null, String.format(Locale.US, "%s DESC LIMIT %s", strB, Integer.valueOf(i7)));
        }
        Bundle bundle = new Bundle();
        bundle.putInt("android:query-arg-limit", i7);
        bundle.putStringArray("android:query-arg-sort-columns", new String[]{strB});
        bundle.putInt("android:query-arg-sort-direction", 1);
        return this.f13429a.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, f13428c, bundle, null);
    }

    String b() {
        return this.f13430b >= 29 ? "datetaken" : "date_modified";
    }
}
