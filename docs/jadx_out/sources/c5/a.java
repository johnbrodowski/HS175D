package c5;

import android.util.Log;
import e5.f;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeZone f489a = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f490b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f492d;

    /* JADX INFO: renamed from: c5.a$a, reason: collision with other inner class name */
    static class C0010a implements c {
        C0010a() {
        }

        private boolean b(String str) {
            return f.b(str) && (str.endsWith("Provider") || str.endsWith("Service"));
        }

        @Override // c5.a.c
        public void a(d dVar, String str, String str2, Throwable th) {
            d dVar2;
            String strA = c5.b.a(str);
            if (b(str) && (dVar2 = d.ERROR) == dVar) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
                simpleDateFormat.setTimeZone(a.f489a);
                Log.println(dVar2.f499a, strA, "Time in UTC: " + simpleDateFormat.format(new Date()));
            }
            if (th != null) {
                str2 = str2 + f.f7779b + Log.getStackTraceString(th);
            }
            Iterator it = c5.b.c(str2, 4000).iterator();
            while (it.hasNext()) {
                Log.println(dVar == null ? d.INFO.f499a : dVar.f499a, strA, (String) it.next());
            }
        }
    }

    static class b implements c {
        b() {
        }

        @Override // c5.a.c
        public void a(d dVar, String str, String str2, Throwable th) {
            StringBuilder sb = new StringBuilder(100);
            sb.append("[");
            sb.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).format(new Date()));
            sb.append("]");
            sb.append(" ");
            sb.append(dVar == null ? c5.b.b(d.INFO.f499a) : c5.b.b(dVar.f499a));
            sb.append("/");
            if (!f.b(str)) {
                str = "UNKNOWN";
            }
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            PrintStream printStream = System.out;
            printStream.println(sb.toString());
            if (th != null) {
                th.printStackTrace(printStream);
            }
        }
    }

    public interface c {
        void a(d dVar, String str, String str2, Throwable th);
    }

    public enum d {
        VERBOSE(2),
        DEBUG(3),
        INFO(4),
        WARN(5),
        ERROR(6);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f499a;

        d(int i7) {
            this.f499a = i7;
        }
    }

    static {
        try {
            Class.forName("android.os.Build");
            f491c = new C0010a();
        } catch (ClassNotFoundException unused) {
            if (f491c == null) {
                f491c = new b();
            }
        } catch (Throwable th) {
            if (f491c == null) {
                f491c = new b();
            }
            throw th;
        }
        f492d = false;
    }

    public static void b(String str, String str2, Object... objArr) {
        i(d.DEBUG, str, str2, null, objArr);
    }

    public static void c(String str, d5.a aVar) {
        StringBuilder sb = new StringBuilder();
        if (aVar != null) {
            sb.append("Network Error: ");
            sb.append(aVar.b());
            sb.append(", Status Code: ");
            sb.append(aVar.getStatus());
            if (f.b(aVar.d())) {
                sb.append(", Reason: ");
                sb.append(aVar.d());
            }
        }
        String string = sb.toString();
        d dVar = d.ERROR;
        if (!f.b(string)) {
            string = "Unknown error";
        }
        i(dVar, str, string, null, new Object[0]);
    }

    public static void d(String str, String str2, Throwable th, Object... objArr) {
        i(d.ERROR, str, str2, th, objArr);
    }

    public static void e(String str, String str2, Object... objArr) {
        i(d.ERROR, str, str2, null, objArr);
    }

    public static void f(String str, String str2, Throwable th, Object... objArr) {
        i(d.INFO, str, str2, th, objArr);
    }

    public static void g(String str, String str2, Object... objArr) {
        i(d.INFO, str, str2, null, objArr);
    }

    public static boolean h() {
        return f492d;
    }

    private static void i(d dVar, String str, String str2, Throwable th, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str2 = String.format(Locale.US, str2, objArr);
        }
        if (f492d) {
            f491c.a(dVar, str, str2, th);
            Iterator it = f490b.iterator();
            while (it.hasNext()) {
                ((c) it.next()).a(dVar, str, str2, th);
            }
        }
    }

    public static void j(String str, String str2, Throwable th, Object... objArr) {
        i(d.WARN, str, str2, th, objArr);
    }

    public static void k(String str, String str2, Object... objArr) {
        i(d.WARN, str, str2, null, objArr);
    }
}
