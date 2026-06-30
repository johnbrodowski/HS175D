package zendesk.belvedere;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class u {
    u() {
    }

    private File a(File file, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        sb.append(str2);
        return new File(file, sb.toString());
    }

    private File b(Context context, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "";
        } else {
            str2 = str + File.separator;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(k(context));
        String str3 = File.separator;
        sb.append(str3);
        sb.append("belvedere-data-v2");
        sb.append(str3);
        sb.append(str2);
        File file = new File(sb.toString());
        if (!file.isDirectory()) {
            file.mkdirs();
        }
        if (file.isDirectory()) {
            return file;
        }
        return null;
    }

    private static String c(Context context, Uri uri, boolean z7) {
        String lastPathSegment;
        int iLastIndexOf;
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String scheme = uri.getScheme();
        String extensionFromMimeType = "content".equals(scheme) ? singleton.getExtensionFromMimeType(context.getContentResolver().getType(uri)) : (!"file".equals(scheme) || (iLastIndexOf = (lastPathSegment = uri.getLastPathSegment()).lastIndexOf(".")) == -1) ? "tmp" : lastPathSegment.substring(iLastIndexOf + 1, lastPathSegment.length());
        return z7 ? String.format(Locale.US, ".%s", extensionFromMimeType) : extensionFromMimeType;
    }

    private static String g(Context context, Uri uri) {
        String scheme = uri.getScheme();
        if (!"content".equals(scheme)) {
            return "file".equals(scheme) ? uri.getLastPathSegment() : "";
        }
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery == null) {
            return "";
        }
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getString(0) : "";
        } finally {
            cursorQuery.close();
        }
    }

    static MediaResult j(Context context, Uri uri) {
        long j7;
        String str;
        String str2;
        long j8 = -1;
        String string = "";
        if ("content".equals(uri.getScheme())) {
            ContentResolver contentResolver = context.getContentResolver();
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_size", "_display_name"}, null, null, null);
            String type = contentResolver.getType(uri);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        j8 = cursorQuery.getLong(cursorQuery.getColumnIndex("_size"));
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                    }
                } finally {
                    cursorQuery.close();
                }
            }
            j7 = j8;
            str = string;
            str2 = type;
        } else {
            j7 = -1;
            str = "";
            str2 = str;
        }
        return new MediaResult(null, uri, uri, str, str2, j7, -1L, -1L);
    }

    private String k(Context context) {
        return context.getCacheDir().getAbsolutePath();
    }

    File d(Context context, String str, String str2) {
        String str3 = "user";
        if (!TextUtils.isEmpty(str)) {
            str3 = "user" + File.separator + str;
        }
        File fileB = b(context, str3);
        if (fileB != null) {
            return a(fileB, str2, null);
        }
        p.e("Belvedere", "Error creating cache directory");
        return null;
    }

    File e(Context context) {
        File fileB = b(context, "media");
        if (fileB == null) {
            p.e("Belvedere", "Error creating cache directory");
            return null;
        }
        Locale locale = Locale.US;
        return a(fileB, String.format(locale, "camera_image_%s", new SimpleDateFormat("yyyyMMddHHmmssSSS", locale).format(new Date(System.currentTimeMillis()))), ".jpg");
    }

    File f(Context context, Uri uri, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            str2 = "media";
        } else {
            str2 = "user" + File.separator + str;
        }
        File fileB = b(context, str2);
        String strC = null;
        if (fileB == null) {
            p.e("Belvedere", "Error creating cache directory");
            return null;
        }
        String strG = g(context, uri);
        if (TextUtils.isEmpty(strG)) {
            Locale locale = Locale.US;
            strG = String.format(locale, "attachment_%s", new SimpleDateFormat("yyyyMMddHHmmssSSS", locale).format(new Date(System.currentTimeMillis())));
            strC = c(context, uri, true);
        }
        return a(fileB, strG, strC);
    }

    String h(Context context) {
        return String.format(Locale.US, "%s%s", context.getPackageName(), context.getString(R$string.belvedere_sdk_fpa_suffix_v2));
    }

    Uri i(Context context, File file) {
        String strH = h(context);
        try {
            return FileProvider.getUriForFile(context, strH, file);
        } catch (IllegalArgumentException unused) {
            p.b("Belvedere", String.format(Locale.US, "The selected file can't be shared %s", file.toString()));
            return null;
        } catch (NullPointerException e8) {
            String str = String.format(Locale.US, "=====================\nFileProvider failed to retrieve file uri. There might be an issue with the FileProvider \nPlease make sure that manifest-merger is working, and that you have defined the applicationId (package name) in the build.gradle\nManifest merger: http://tools.android.com/tech-docs/new-build-system/user-guide/manifest-merger\nIf your are not able to use gradle or the manifest merger, please add the following to your AndroidManifest.xml:\n        <provider\n            android:name=\"com.zendesk.belvedere.BelvedereFileProvider\"\n            android:authorities=\"${applicationId}%s\"\n            android:exported=\"false\"\n            android:grantUriPermissions=\"true\">\n            <meta-data\n                android:name=\"android.support.FILE_PROVIDER_PATHS\"\n                android:resource=\"@xml/belvedere_attachment_storage_v2\" />\n        </provider>\n=====================", strH);
            Log.e("Belvedere", str, e8);
            p.c("Belvedere", str, e8);
            throw new RuntimeException("Please specify your application id");
        }
    }

    void l(Context context, Intent intent, Uri uri, int i7) {
        intent.addFlags(i7);
    }

    void m(Context context, Uri uri, int i7) {
        context.revokeUriPermission(uri, i7);
    }
}
