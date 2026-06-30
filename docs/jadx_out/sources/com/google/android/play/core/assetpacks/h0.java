package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y2.i0 f3051c = new y2.i0("AssetPackStorage");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f3052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f3053e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y2 f3055b;

    static {
        TimeUnit timeUnit = TimeUnit.DAYS;
        f3052d = timeUnit.toMillis(14L);
        f3053e = timeUnit.toMillis(28L);
    }

    h0(Context context, y2 y2Var) {
        this.f3054a = context;
        this.f3055b = y2Var;
    }

    private static long g(File file, boolean z7) {
        if (!file.exists()) {
            return -1L;
        }
        ArrayList arrayList = new ArrayList();
        if (z7 && file.listFiles().length > 1) {
            f3051c.e("Multiple pack versions found, using highest version code.", new Object[0]);
        }
        try {
            for (File file2 : file.listFiles()) {
                if (!file2.getName().equals("stale.tmp")) {
                    arrayList.add(Long.valueOf(file2.getName()));
                }
            }
        } catch (NumberFormatException e8) {
            f3051c.c(e8, "Corrupt asset pack directories.", new Object[0]);
        }
        if (arrayList.isEmpty()) {
            return -1L;
        }
        Collections.sort(arrayList);
        return ((Long) arrayList.get(arrayList.size() - 1)).longValue();
    }

    private final File h(String str) {
        return new File(k(), str);
    }

    private final File i(String str, int i7, long j7) {
        return new File(v(str, i7, j7), "merge.tmp");
    }

    private final File j(String str, int i7, long j7) {
        return new File(new File(new File(l(), str), String.valueOf(i7)), String.valueOf(j7));
    }

    private final File k() {
        return new File(this.f3054a.getFilesDir(), "assetpacks");
    }

    private final File l() {
        return new File(k(), "_tmp");
    }

    private final List m() {
        ArrayList arrayList = new ArrayList();
        try {
            if (k().exists() && k().listFiles() != null) {
                for (File file : k().listFiles()) {
                    if (!file.getCanonicalPath().equals(l().getCanonicalPath())) {
                        arrayList.add(file);
                    }
                }
            }
        } catch (IOException e8) {
            f3051c.b("Could not process directory while scanning installed packs. %s", e8);
        }
        return arrayList;
    }

    private static boolean n(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zN = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                zN &= n(file2);
            }
        }
        if (file.delete()) {
            return zN;
        }
        return false;
    }

    final File A(String str, int i7, long j7, String str2) {
        return new File(x(str, i7, j7), str2);
    }

    final File B(String str, int i7, long j7, String str2) {
        return new File(new File(new File(j(str, i7, j7), "_slices"), "_unverified"), str2);
    }

    final File C(String str, int i7, long j7, String str2) {
        return new File(new File(new File(j(str, i7, j7), "_slices"), "_verified"), str2);
    }

    final String D(String str) {
        int length;
        File file = new File(k(), str);
        if (!file.exists()) {
            f3051c.a("Pack not found with pack name: %s", str);
            return null;
        }
        File file2 = new File(file, String.valueOf(this.f3055b.a()));
        if (!file2.exists()) {
            f3051c.a("Pack not found with pack name: %s app version: %s", str, Integer.valueOf(this.f3055b.a()));
            return null;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null || (length = fileArrListFiles.length) == 0) {
            f3051c.a("No pack version found for pack name: %s app version: %s", str, Integer.valueOf(this.f3055b.a()));
            return null;
        }
        if (length <= 1) {
            return fileArrListFiles[0].getCanonicalPath();
        }
        f3051c.b("Multiple pack versions found for pack name: %s app version: %s", str, Integer.valueOf(this.f3055b.a()));
        return null;
    }

    final Map E() {
        HashMap map = new HashMap();
        Iterator it = m().iterator();
        while (it.hasNext()) {
            String name = ((File) it.next()).getName();
            int iG = (int) g(h(name), true);
            long jG = g(s(name, iG), true);
            if (t(name, iG, jG).exists()) {
                map.put(name, Long.valueOf(jG));
            }
        }
        return map;
    }

    final Map F() {
        HashMap map = new HashMap();
        for (String str : G().keySet()) {
            map.put(str, Long.valueOf(q(str)));
        }
        return map;
    }

    final Map G() {
        HashMap map = new HashMap();
        try {
            for (File file : m()) {
                b bVarR = r(file.getName());
                if (bVarR != null) {
                    map.put(file.getName(), bVarR);
                }
            }
        } catch (IOException e8) {
            f3051c.b("Could not process directory while scanning installed packs: %s", e8);
        }
        return map;
    }

    final void H() {
        n(k());
    }

    final void a(String str, int i7, long j7, int i8) throws IOException {
        File fileI = i(str, i7, j7);
        Properties properties = new Properties();
        properties.put("numberOfMerges", String.valueOf(i8));
        fileI.getParentFile().mkdirs();
        fileI.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(fileI);
        properties.store(fileOutputStream, (String) null);
        fileOutputStream.close();
    }

    final void b(String str, int i7, long j7) {
        File fileH = h(str);
        if (fileH.exists()) {
            for (File file : fileH.listFiles()) {
                if (!file.getName().equals(String.valueOf(i7)) && !file.getName().equals("stale.tmp")) {
                    n(file);
                } else if (file.getName().equals(String.valueOf(i7))) {
                    for (File file2 : file.listFiles()) {
                        if (!file2.getName().equals(String.valueOf(j7))) {
                            n(file2);
                        }
                    }
                }
            }
        }
    }

    final void c(List list) {
        int iA = this.f3055b.a();
        for (File file : m()) {
            if (!list.contains(file.getName()) && g(file, true) != iA) {
                n(file);
            }
        }
    }

    final boolean d(String str, int i7, long j7) {
        if (j(str, i7, j7).exists()) {
            return n(j(str, i7, j7));
        }
        return true;
    }

    final boolean e(String str, int i7, long j7) {
        if (t(str, i7, j7).exists()) {
            return n(t(str, i7, j7));
        }
        return true;
    }

    final boolean f(String str) {
        return D(str) != null;
    }

    final int o(String str) {
        return (int) g(h(str), true);
    }

    final int p(String str, int i7, long j7) throws IOException {
        File fileI = i(str, i7, j7);
        if (!fileI.exists()) {
            return 0;
        }
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream(fileI);
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            if (properties.getProperty("numberOfMerges") == null) {
                throw new i1("Merge checkpoint file corrupt.");
            }
            try {
                return Integer.parseInt(properties.getProperty("numberOfMerges"));
            } catch (NumberFormatException e8) {
                throw new i1("Merge checkpoint file corrupt.", e8);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final long q(String str) {
        return g(s(str, (int) g(h(str), true)), true);
    }

    final b r(String str) {
        String strD = D(str);
        if (strD == null) {
            return null;
        }
        File file = new File(strD, "assets");
        if (file.isDirectory()) {
            return new l0(0, strD, file.getCanonicalPath());
        }
        f3051c.b("Failed to find assets directory: %s", file);
        return null;
    }

    final File s(String str, int i7) {
        return new File(h(str), String.valueOf(i7));
    }

    final File t(String str, int i7, long j7) {
        return new File(s(str, i7), String.valueOf(j7));
    }

    final File u(String str, int i7, long j7) {
        return new File(t(str, i7, j7), "_metadata");
    }

    final File v(String str, int i7, long j7) {
        return new File(j(str, i7, j7), "_packs");
    }

    final File w(String str, int i7, long j7) {
        return new File(u(str, i7, j7), "properties.dat");
    }

    final File x(String str, int i7, long j7) {
        return new File(new File(j(str, i7, j7), "_slices"), "_metadata");
    }

    final File y(String str, int i7, long j7, String str2) {
        return new File(A(str, i7, j7, str2), "checkpoint_ext.dat");
    }

    final File z(String str, int i7, long j7, String str2) {
        return new File(A(str, i7, j7, str2), "checkpoint.dat");
    }
}
