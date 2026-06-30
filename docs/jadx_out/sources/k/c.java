package k;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class c implements f.c {
    @Override // f.c
    public void a(String str, String str2, Throwable th) {
        Log.i(str, str2, th);
    }

    @Override // f.c
    public void d(String str, String str2) {
        Log.d(str, str2);
    }

    @Override // f.c
    public void e(String str, String str2) {
        Log.i(str, str2);
    }

    @Override // f.c
    public void f(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // f.c
    public void g(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }
}
