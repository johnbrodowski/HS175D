package e;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f7701a = "MediaUtils";

    public static boolean a(String str, OutputStream outputStream) {
        try {
        } catch (Exception e8) {
            Log.e(f7701a, "复制单个文件操作出错");
            e8.printStackTrace();
        }
        if (!new File(str).exists()) {
            Log.w(f7701a, String.format("文件(%s)不存在。", str));
            return false;
        }
        FileInputStream fileInputStream = new FileInputStream(str);
        byte[] bArr = new byte[1444];
        while (true) {
            int i7 = fileInputStream.read(bArr);
            if (i7 == -1) {
                fileInputStream.close();
                outputStream.close();
                return true;
            }
            outputStream.write(bArr, 0, i7);
        }
    }

    public static boolean b(Context context, String str) {
        File file = new File(str);
        String str2 = f7701a;
        StringBuilder sb = new StringBuilder();
        sb.append("MEDIAUTILS==");
        int i7 = Build.VERSION.SDK_INT;
        sb.append(i7);
        Log.d(str2, sb.toString());
        if (i7 >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", file.getName());
            contentValues.put("_display_name", file.getName());
            contentValues.put("mime_type", "image/png");
            Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                Log.d(f7701a, "Insert file to resolver failed.");
                return false;
            }
            try {
                a(str, context.getContentResolver().openOutputStream(uriInsert));
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            Log.e(f7701a, " uri " + uriInsert);
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.addFlags(1);
            intent.setData(uriInsert);
            context.sendBroadcast(intent);
        } else {
            new a(context, str);
        }
        return true;
    }

    public static boolean c(Context context, String str) {
        File file = new File(str);
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("title", file.getName());
            contentValues.put("_display_name", file.getName());
            contentValues.put("mime_type", "video/mp4");
            Uri uriInsert = context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                Log.d(f7701a, "Insert file to resolver failed.");
                return false;
            }
            try {
                a(str, context.getContentResolver().openOutputStream(uriInsert));
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            Log.e(f7701a, " uri " + uriInsert);
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.addFlags(1);
            intent.setData(uriInsert);
            context.sendBroadcast(intent);
        } else {
            new a(context, str);
        }
        return true;
    }
}
