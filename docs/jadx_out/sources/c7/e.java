package c7;

import android.os.Build;
import c7.c;

/* JADX INFO: loaded from: classes.dex */
final class e implements c.b {
    e() {
    }

    @Override // c7.c.b
    public String a(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // c7.c.b
    public String b(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // c7.c.b
    public void c(String str) {
        System.loadLibrary(str);
    }

    @Override // c7.c.b
    public String[] d() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !f.a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // c7.c.b
    public void e(String str) {
        System.load(str);
    }
}
