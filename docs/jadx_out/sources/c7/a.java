package c7;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import c7.c;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class a implements c.a {

    /* JADX INFO: renamed from: c7.a$a, reason: collision with other inner class name */
    private static class C0011a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ZipFile f520a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ZipEntry f521b;

        public C0011a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f520a = zipFile;
            this.f521b = zipEntry;
        }
    }

    private void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private long c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j7 = 0;
        while (true) {
            int i7 = inputStream.read(bArr);
            if (i7 == -1) {
                outputStream.flush();
                return j7;
            }
            outputStream.write(bArr, 0, i7);
            j7 += (long) i7;
        }
    }

    private C0011a d(Context context, String[] strArr, String str, d dVar) {
        ZipFile zipFile = null;
        for (String str2 : e(context)) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i7 = i8;
                }
            }
            if (zipFile != null) {
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    if (i9 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("lib");
                            char c8 = File.separatorChar;
                            sb.append(c8);
                            sb.append(str3);
                            sb.append(c8);
                            sb.append(str);
                            String string = sb.toString();
                            dVar.i("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new C0011a(zipFile, entry);
                            }
                        }
                        i9 = i10;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        }
        return null;
    }

    private String[] e(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // c7.c.a
    public void a(Context context, String[] strArr, String str, File file, d dVar) throws Throwable {
        C0011a c0011aD;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        long jC;
        C0011a c0011a = null;
        Closeable closeable = null;
        try {
            c0011aD = d(context, strArr, str, dVar);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (c0011aD == null) {
                throw new b(str);
            }
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 >= 5) {
                    dVar.h("FATAL! Couldn't extract the library from the APK!");
                    try {
                        ZipFile zipFile = c0011aD.f520a;
                        if (zipFile != null) {
                            zipFile.close();
                            return;
                        }
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
                dVar.i("Found %s! Extracting...", str);
                try {
                    if (file.exists() || file.createNewFile()) {
                        try {
                            inputStream = c0011aD.f520a.getInputStream(c0011aD.f521b);
                            try {
                                fileOutputStream = new FileOutputStream(file);
                            } catch (FileNotFoundException unused2) {
                                fileOutputStream = null;
                            } catch (IOException unused3) {
                                fileOutputStream = null;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = null;
                            }
                        } catch (FileNotFoundException unused4) {
                            inputStream = null;
                            fileOutputStream = null;
                        } catch (IOException unused5) {
                            inputStream = null;
                            fileOutputStream = null;
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream = null;
                        }
                        try {
                            jC = c(inputStream, fileOutputStream);
                            fileOutputStream.getFD().sync();
                        } catch (FileNotFoundException unused6) {
                            b(inputStream);
                        } catch (IOException unused7) {
                            b(inputStream);
                        } catch (Throwable th4) {
                            th = th4;
                            closeable = inputStream;
                            b(closeable);
                            b(fileOutputStream);
                            throw th;
                        }
                        if (jC == file.length()) {
                            b(inputStream);
                            b(fileOutputStream);
                            file.setReadable(true, false);
                            file.setExecutable(true, false);
                            file.setWritable(true);
                            try {
                                ZipFile zipFile2 = c0011aD.f520a;
                                if (zipFile2 != null) {
                                    zipFile2.close();
                                    return;
                                }
                                return;
                            } catch (IOException unused8) {
                                return;
                            }
                        }
                        b(inputStream);
                        b(fileOutputStream);
                    }
                } catch (IOException unused9) {
                }
                i7 = i8;
            }
        } catch (Throwable th5) {
            th = th5;
            c0011a = c0011aD;
            if (c0011a != null) {
                try {
                    ZipFile zipFile3 = c0011a.f520a;
                    if (zipFile3 != null) {
                        zipFile3.close();
                    }
                } catch (IOException unused10) {
                }
            }
            throw th;
        }
    }
}
