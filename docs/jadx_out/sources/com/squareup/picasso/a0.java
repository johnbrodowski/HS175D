package com.squareup.picasso;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final StringBuilder f6910a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ByteString f6911b = ByteString.encodeUtf8("RIFF");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ByteString f6912c = ByteString.encodeUtf8("WEBP");

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            sendMessageDelayed(obtainMessage(), 1000L);
        }
    }

    private static class b extends Thread {
        b(Runnable runnable) {
            super(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    static class c implements ThreadFactory {
        c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new b(runnable);
        }
    }

    static long a(File file) {
        long blockCountLong;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            blockCountLong = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 50;
        } catch (IllegalArgumentException unused) {
            blockCountLong = 5242880;
        }
        return Math.max(Math.min(blockCountLong, 52428800L), 5242880L);
    }

    static int b(Context context) {
        ActivityManager activityManager = (ActivityManager) n(context, "activity");
        return (int) ((((long) ((context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass())) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 7);
    }

    static void c() {
        if (!q()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    static Object d(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    static File e(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    static String f(t tVar) {
        StringBuilder sb = f6910a;
        String strG = g(tVar, sb);
        sb.setLength(0);
        return strG;
    }

    static String g(t tVar, StringBuilder sb) {
        String str = tVar.f7061f;
        if (str != null) {
            sb.ensureCapacity(str.length() + 50);
            sb.append(tVar.f7061f);
        } else {
            Uri uri = tVar.f7059d;
            if (uri != null) {
                String string = uri.toString();
                sb.ensureCapacity(string.length() + 50);
                sb.append(string);
            } else {
                sb.ensureCapacity(50);
                sb.append(tVar.f7060e);
            }
        }
        sb.append('\n');
        if (tVar.f7069n != 0.0f) {
            sb.append("rotation:");
            sb.append(tVar.f7069n);
            if (tVar.f7072q) {
                sb.append('@');
                sb.append(tVar.f7070o);
                sb.append('x');
                sb.append(tVar.f7071p);
            }
            sb.append('\n');
        }
        if (tVar.c()) {
            sb.append("resize:");
            sb.append(tVar.f7063h);
            sb.append('x');
            sb.append(tVar.f7064i);
            sb.append('\n');
        }
        if (tVar.f7065j) {
            sb.append("centerCrop:");
            sb.append(tVar.f7066k);
            sb.append('\n');
        } else if (tVar.f7067l) {
            sb.append("centerInside");
            sb.append('\n');
        }
        List list = tVar.f7062g;
        if (list != null) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                sb.append(((a5.e) tVar.f7062g.get(i7)).key());
                sb.append('\n');
            }
        }
        return sb.toString();
    }

    static void h(Looper looper) {
        a aVar = new a(looper);
        aVar.sendMessageDelayed(aVar.obtainMessage(), 1000L);
    }

    static int i(Bitmap bitmap) {
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount >= 0) {
            return allocationByteCount;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    static String j(com.squareup.picasso.c cVar) {
        return k(cVar, "");
    }

    static String k(com.squareup.picasso.c cVar, String str) {
        StringBuilder sb = new StringBuilder(str);
        com.squareup.picasso.a aVarH = cVar.h();
        if (aVarH != null) {
            sb.append(aVarH.f6898b.d());
        }
        List listI = cVar.i();
        if (listI != null) {
            int size = listI.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (i7 > 0 || aVarH != null) {
                    sb.append(", ");
                }
                sb.append(((com.squareup.picasso.a) listI.get(i7)).f6898b.d());
            }
        }
        return sb.toString();
    }

    static int l(Resources resources, t tVar) throws FileNotFoundException {
        Uri uri;
        int i7 = tVar.f7060e;
        if (i7 != 0 || (uri = tVar.f7059d) == null) {
            return i7;
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + tVar.f7059d);
        }
        List<String> pathSegments = tVar.f7059d.getPathSegments();
        if (pathSegments == null || pathSegments.isEmpty()) {
            throw new FileNotFoundException("No path segments: " + tVar.f7059d);
        }
        if (pathSegments.size() == 1) {
            try {
                return Integer.parseInt(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                throw new FileNotFoundException("Last path segment is not a resource ID: " + tVar.f7059d);
            }
        }
        if (pathSegments.size() == 2) {
            return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        }
        throw new FileNotFoundException("More than two path segments: " + tVar.f7059d);
    }

    static Resources m(Context context, t tVar) throws FileNotFoundException {
        Uri uri;
        if (tVar.f7060e != 0 || (uri = tVar.f7059d) == null) {
            return context.getResources();
        }
        String authority = uri.getAuthority();
        if (authority == null) {
            throw new FileNotFoundException("No package provided: " + tVar.f7059d);
        }
        try {
            return context.getPackageManager().getResourcesForApplication(authority);
        } catch (PackageManager.NameNotFoundException unused) {
            throw new FileNotFoundException("Unable to obtain resources for package: " + tVar.f7059d);
        }
    }

    static Object n(Context context, String str) {
        return context.getSystemService(str);
    }

    static boolean o(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    static boolean p(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (NullPointerException | SecurityException unused) {
            return false;
        }
    }

    static boolean q() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    static boolean r(BufferedSource bufferedSource) {
        return bufferedSource.rangeEquals(0L, f6911b) && bufferedSource.rangeEquals(8L, f6912c);
    }

    static void s(String str, String str2, String str3) {
        t(str, str2, str3, "");
    }

    static void t(String str, String str2, String str3, String str4) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", str, str2, str3, str4));
    }
}
