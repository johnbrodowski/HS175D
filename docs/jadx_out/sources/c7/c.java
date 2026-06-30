package c7;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    public interface a {
        void a(Context context, String[] strArr, String str, File file, d dVar);
    }

    public interface b {
        String a(String str);

        String b(String str);

        void c(String str);

        String[] d();

        void e(String str);
    }

    /* JADX INFO: renamed from: c7.c$c, reason: collision with other inner class name */
    public interface InterfaceC0012c {
    }

    public static void a(Context context, String str) {
        b(context, str, null, null);
    }

    public static void b(Context context, String str, String str2, InterfaceC0012c interfaceC0012c) {
        new d().f(context, str, str2, interfaceC0012c);
    }
}
