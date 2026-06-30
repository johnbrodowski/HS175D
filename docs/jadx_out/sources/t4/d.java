package t4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import com.hy.hs_fly2.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static d f10911f = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f10912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f10913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f10914c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DateFormat f10915d = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f10916e;

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            d0.e(d.this.f10913b, R.string.crash);
            Looper.loop();
        }
    }

    private d() {
    }

    public static d c() {
        return f10911f;
    }

    private boolean d(Throwable th) {
        if (th == null) {
            return false;
        }
        new a().start();
        b(this.f10913b);
        f(th);
        return true;
    }

    private String f(Throwable th) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : this.f10914c.entrySet()) {
            stringBuffer.append(((String) entry.getKey()) + "=" + ((String) entry.getValue()) + "\n");
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        stringBuffer.append(stringWriter.toString());
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = this.f10915d.format(new Date());
            String str2 = this.f10916e + "-" + str + "-" + jCurrentTimeMillis + ".Log";
            f.p(this.f10913b);
            String strJ = f.j();
            if (strJ == null) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(strJ);
            String str3 = File.separator;
            sb.append(str3);
            sb.append("SYMA");
            sb.append(str3);
            sb.append("Crash");
            String string = sb.toString();
            File file = new File(string);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(string + str3 + str2);
            PackageInfo packageInfo = this.f10913b.getPackageManager().getPackageInfo(this.f10913b.getPackageName(), 1);
            fileOutputStream.write(("发生异常时间：" + str + "\n").getBytes());
            fileOutputStream.write(("应用版本：" + packageInfo.versionName + "\n").getBytes());
            fileOutputStream.write(("应用版本号：" + packageInfo.versionCode + "\n").getBytes());
            fileOutputStream.write(("android版本号：" + Build.VERSION.RELEASE + "\n").getBytes());
            fileOutputStream.write(("android版本号API：" + Build.VERSION.SDK_INT + "\n").getBytes());
            fileOutputStream.write(("手机制造商:" + Build.MANUFACTURER + "\n").getBytes());
            fileOutputStream.write(("手机型号：" + Build.MODEL + "\n").getBytes());
            fileOutputStream.write(stringBuffer.toString().getBytes());
            fileOutputStream.close();
            return str2;
        } catch (Exception unused) {
            return null;
        }
    }

    public void b(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                String str = packageInfo.versionName;
                if (str == null) {
                    str = "null";
                }
                String str2 = packageInfo.versionCode + "";
                this.f10914c.put("versionName", str);
                this.f10914c.put("versionCode", str2);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        for (Field field : Build.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                this.f10914c.put(field.getName(), field.get(null).toString());
            } catch (Exception unused2) {
            }
        }
    }

    public void e(Context context) {
        this.f10913b = context;
        this.f10912a = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f10916e = "Crash";
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        d(th);
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f10912a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
