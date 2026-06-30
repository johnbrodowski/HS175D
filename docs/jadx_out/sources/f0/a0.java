package f0;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.zip.CRC32;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f7845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f7846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f7847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f7848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f7849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f7850g = System.getProperty("os.arch").startsWith("arm");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f7851h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f7852i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final HashSet f7853j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7854a;

    static {
        f7845b = System.getProperty("os.name").contains("Windows");
        f7846c = System.getProperty("os.name").contains("Linux");
        f7847d = System.getProperty("os.name").contains("Mac");
        f7848e = false;
        f7849f = false;
        f7851h = System.getProperty("os.arch").equals("amd64") || System.getProperty("os.arch").equals("x86_64");
        f7852i = System.getProperty("sun.arch.abi") != null ? System.getProperty("sun.arch.abi") : "";
        boolean zEquals = "iOS".equals(System.getProperty("moe.platform.name"));
        String property = System.getProperty("java.runtime.name");
        if (property != null && property.contains("Android Runtime")) {
            f7849f = true;
            f7845b = false;
            f7846c = false;
            f7847d = false;
            f7851h = false;
        }
        if (zEquals || (!f7849f && !f7845b && !f7846c && !f7847d)) {
            f7848e = true;
            f7849f = false;
            f7845b = false;
            f7846c = false;
            f7847d = false;
            f7851h = false;
        }
        f7853j = new HashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean] */
    private File b(String str, String str2, File file) throws Throwable {
        String strA;
        ?? r02;
        IOException e8;
        ?? r12 = 0;
        if (file.exists()) {
            try {
                strA = a(new FileInputStream(file));
            } catch (FileNotFoundException unused) {
                strA = null;
            }
        } else {
            strA = null;
        }
        if (strA == null || (str2 = strA.equals(str2)) == 0) {
            try {
                try {
                    str2 = h(str);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    file.getParentFile().mkdirs();
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[4096];
                        while (true) {
                            int i7 = str2.read(bArr);
                            if (i7 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i7);
                        }
                        e0.a(str2);
                        e0.a(fileOutputStream);
                    } catch (IOException e9) {
                        e8 = e9;
                        throw new j("Error extracting file: " + str + "\nTo: " + file.getAbsolutePath(), e8);
                    }
                } catch (IOException e10) {
                    e8 = e10;
                } catch (Throwable th2) {
                    th = th2;
                    strA = null;
                    r12 = str2;
                    r02 = strA;
                    e0.a(r12);
                    e0.a(r02);
                    throw th;
                }
            } catch (IOException e11) {
                e8 = e11;
            } catch (Throwable th3) {
                th = th3;
                r02 = 0;
                e0.a(r12);
                e0.a(r02);
                throw th;
            }
        }
        return file;
    }

    public static synchronized boolean c(String str) {
        return f7853j.contains(str);
    }

    private Throwable e(String str, String str2, File file) {
        try {
            System.load(b(str, str2, file).getAbsolutePath());
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    private void f(String str) {
        String strA = a(h(str));
        String name = new File(str).getName();
        Throwable thE = e(str, strA, new File(System.getProperty("java.io.tmpdir") + "/libgdx" + System.getProperty("user.name") + "/" + strA, name));
        if (thE == null) {
            return;
        }
        try {
            File fileCreateTempFile = File.createTempFile(strA, null);
            if (fileCreateTempFile.delete()) {
                if (e(str, strA, fileCreateTempFile) == null) {
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        if (e(str, strA, new File(System.getProperty("user.home") + "/.libgdx/" + strA, name)) == null) {
            return;
        }
        if (e(str, strA, new File(".temp/" + strA, name)) == null) {
            return;
        }
        File file = new File(System.getProperty("java.library.path"), str);
        if (!file.exists()) {
            throw new j(thE);
        }
        System.load(file.getAbsolutePath());
    }

    private InputStream h(String str) {
        if (this.f7854a == null) {
            InputStream resourceAsStream = a0.class.getResourceAsStream("/" + str);
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            throw new j("Unable to read file for extraction: " + str);
        }
        try {
            ZipFile zipFile = new ZipFile(this.f7854a);
            ZipEntry entry = zipFile.getEntry(str);
            if (entry != null) {
                return zipFile.getInputStream(entry);
            }
            throw new j("Couldn't find '" + str + "' in JAR: " + this.f7854a);
        } catch (IOException e8) {
            throw new j("Error reading '" + str + "' in JAR: " + this.f7854a, e8);
        }
    }

    public static synchronized void i(String str) {
        f7853j.add(str);
    }

    public String a(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalArgumentException("input cannot be null.");
        }
        CRC32 crc32 = new CRC32();
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i7 = inputStream.read(bArr);
                if (i7 == -1) {
                    break;
                }
                crc32.update(bArr, 0, i7);
            } catch (Exception unused) {
            } catch (Throwable th) {
                e0.a(inputStream);
                throw th;
            }
        }
        e0.a(inputStream);
        return Long.toString(crc32.getValue(), 16);
    }

    public void d(String str) {
        String strG;
        if (f7848e) {
            return;
        }
        synchronized (a0.class) {
            try {
                if (c(str)) {
                    return;
                }
                strG = g(str);
                if (f7849f) {
                    System.loadLibrary(strG);
                } else {
                    f(strG);
                }
                i(str);
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder();
                sb.append("Couldn't load shared library '");
                sb.append(strG);
                sb.append("' for target: ");
                sb.append(System.getProperty("os.name"));
                sb.append(f7851h ? ", 64-bit" : ", 32-bit");
                throw new j(sb.toString(), th);
            } finally {
            }
        }
    }

    public String g(String str) {
        String str2;
        if (f7845b) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(f7851h ? "64.dll" : ".dll");
            return sb.toString();
        }
        if (!f7846c) {
            if (!f7847d) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("lib");
            sb2.append(str);
            sb2.append(f7851h ? "64.dylib" : ".dylib");
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("lib");
        sb3.append(str);
        if (f7850g) {
            str2 = "arm" + f7852i;
        } else {
            str2 = "";
        }
        sb3.append(str2);
        sb3.append(f7851h ? "64.so" : ".so");
        return sb3.toString();
    }
}
