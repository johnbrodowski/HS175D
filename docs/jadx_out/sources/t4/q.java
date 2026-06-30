package t4;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.FileUtils;
import android.provider.MediaStore;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.URLConnection;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static void b(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            g(context, file, false);
        }
    }

    public static void c(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        g(context, new File(str), true);
    }

    public static String d(File file) {
        return URLConnection.getFileNameMap().getContentTypeFor(file.getName());
    }

    public static ContentValues e(Context context, File file, long j7) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", file.getName());
        contentValues.put("_display_name", file.getName());
        contentValues.put("mime_type", "video/3gp");
        contentValues.put("datetaken", Long.valueOf(j7));
        contentValues.put("date_modified", Long.valueOf(j7));
        contentValues.put("date_added", Long.valueOf(j7));
        contentValues.put("_data", file.getAbsolutePath());
        contentValues.put("_size", Long.valueOf(file.length()));
        return contentValues;
    }

    public static void g(Context context, File file, boolean z7) {
        FileChannel fileChannel;
        String str;
        FileChannel channel;
        String strD = d(file);
        if (Build.VERSION.SDK_INT >= 29) {
            String name = file.getName();
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", name);
            contentValues.put("mime_type", strD);
            contentValues.put("relative_path", Environment.DIRECTORY_DCIM);
            ContentResolver contentResolver = context.getContentResolver();
            Uri uriInsert = z7 ? contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues) : contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                return;
            }
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                FileInputStream fileInputStream = new FileInputStream(file);
                FileUtils.copy(fileInputStream, outputStreamOpenOutputStream);
                fileInputStream.close();
                outputStreamOpenOutputStream.close();
                return;
            } catch (IOException e8) {
                Log.i("MediaUtil", "error:" + e8.toString());
                return;
            }
        }
        FileChannel channel2 = null;
        if (z7) {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            if (file != null && file.exists()) {
                intent.setData(Uri.fromFile(file));
                context.sendBroadcast(intent);
            }
            try {
                str = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsoluteFile().getPath() + "/Camera/" + file.getName();
                channel = new RandomAccessFile(str, "rwd").getChannel();
            } catch (Exception e9) {
                e = e9;
                fileChannel = null;
            }
            try {
                channel2 = new FileInputStream(file.getAbsolutePath()).getChannel();
                channel2.transferTo(0L, channel2.size(), channel);
                channel2.close();
                channel.close();
                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, e(context, new File(str), System.currentTimeMillis()))));
            } catch (Exception e10) {
                e = e10;
                fileChannel = channel2;
                channel2 = channel;
                Log.i("MediaUtil", "error:" + e.toString());
                if (channel2 != null) {
                    try {
                        channel2.close();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
            }
        } else {
            try {
                MediaStore.Images.Media.insertImage(context.getContentResolver(), file.getAbsolutePath(), file.getName(), (String) null);
            } catch (FileNotFoundException e13) {
                Log.i("MediaUtil", "error:" + e13.toString());
            }
        }
        MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, new String[]{strD}, new MediaScannerConnection.OnScanCompletedListener() { // from class: t4.p
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public final void onScanCompleted(String str2, Uri uri) {
                q.f(str2, uri);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(String str, Uri uri) {
    }
}
