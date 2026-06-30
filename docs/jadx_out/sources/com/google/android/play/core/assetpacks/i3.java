package com.google.android.play.core.assetpacks;

import androidx.exifinterface.media.ExifInterface;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
final class i3 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final y2.i0 f3070h = new y2.i0("SliceMetadataManager");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f3072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f3074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3076f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f3071a = new byte[8192];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3077g = -1;

    i3(h0 h0Var, String str, int i7, long j7, String str2) {
        this.f3072b = h0Var;
        this.f3073c = str;
        this.f3074d = i7;
        this.f3075e = j7;
        this.f3076f = str2;
    }

    private final File n() {
        File fileA = this.f3072b.A(this.f3073c, this.f3074d, this.f3075e, this.f3076f);
        if (!fileA.exists()) {
            fileA.mkdirs();
        }
        return fileA;
    }

    private final File o() throws IOException {
        File fileZ = this.f3072b.z(this.f3073c, this.f3074d, this.f3075e, this.f3076f);
        fileZ.getParentFile().mkdirs();
        fileZ.createNewFile();
        return fileZ;
    }

    final int a() throws IOException {
        File fileZ = this.f3072b.z(this.f3073c, this.f3074d, this.f3075e, this.f3076f);
        if (!fileZ.exists()) {
            return 0;
        }
        FileInputStream fileInputStream = new FileInputStream(fileZ);
        try {
            Properties properties = new Properties();
            properties.load(fileInputStream);
            fileInputStream.close();
            if (Integer.parseInt(properties.getProperty("fileStatus", "-1")) == 4) {
                return -1;
            }
            if (properties.getProperty("previousChunk") != null) {
                return Integer.parseInt(properties.getProperty("previousChunk")) + 1;
            }
            throw new i1("Slice checkpoint file corrupt.");
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final h3 b() throws IOException {
        File fileZ = this.f3072b.z(this.f3073c, this.f3074d, this.f3075e, this.f3076f);
        if (!fileZ.exists()) {
            throw new i1("Slice checkpoint file does not exist.");
        }
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream(fileZ);
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            if (properties.getProperty("fileStatus") == null || properties.getProperty("previousChunk") == null) {
                throw new i1("Slice checkpoint file corrupt.");
            }
            try {
                int i7 = Integer.parseInt(properties.getProperty("fileStatus"));
                String property = properties.getProperty("fileName");
                long j7 = Long.parseLong(properties.getProperty("fileOffset", "-1"));
                long j8 = Long.parseLong(properties.getProperty("remainingBytes", "-1"));
                int i8 = Integer.parseInt(properties.getProperty("previousChunk"));
                this.f3077g = Integer.parseInt(properties.getProperty("metadataFileCounter", "0"));
                return new o0(i7, property, j7, j8, i8);
            } catch (NumberFormatException e8) {
                throw new i1("Slice checkpoint file corrupt.", e8);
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

    final File c() {
        return new File(n(), String.format("%s-NAM.dat", Integer.valueOf(this.f3077g)));
    }

    final void d(InputStream inputStream, long j7) throws IOException {
        int i7;
        RandomAccessFile randomAccessFile = new RandomAccessFile(c(), "rw");
        try {
            randomAccessFile.seek(j7);
            do {
                i7 = inputStream.read(this.f3071a);
                if (i7 > 0) {
                    randomAccessFile.write(this.f3071a, 0, i7);
                }
            } while (i7 >= 0);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void e(long j7, byte[] bArr, int i7, int i8) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(c(), "rw");
        try {
            randomAccessFile.seek(j7);
            randomAccessFile.write(bArr, i7, i8);
            randomAccessFile.close();
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void f(int i7) throws IOException {
        Properties properties = new Properties();
        properties.put("fileStatus", ExifInterface.GPS_MEASUREMENT_3D);
        properties.put("fileOffset", String.valueOf(c().length()));
        properties.put("previousChunk", String.valueOf(i7));
        properties.put("metadataFileCounter", String.valueOf(this.f3077g));
        FileOutputStream fileOutputStream = new FileOutputStream(o());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void g(String str, long j7, long j8, int i7) throws IOException {
        Properties properties = new Properties();
        properties.put("fileStatus", "1");
        properties.put("fileName", str);
        properties.put("fileOffset", String.valueOf(j7));
        properties.put("remainingBytes", String.valueOf(j8));
        properties.put("previousChunk", String.valueOf(i7));
        properties.put("metadataFileCounter", String.valueOf(this.f3077g));
        FileOutputStream fileOutputStream = new FileOutputStream(o());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void h(byte[] bArr, int i7) throws IOException {
        Properties properties = new Properties();
        properties.put("fileStatus", ExifInterface.GPS_MEASUREMENT_2D);
        properties.put("previousChunk", String.valueOf(i7));
        properties.put("metadataFileCounter", String.valueOf(this.f3077g));
        FileOutputStream fileOutputStream = new FileOutputStream(o());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
            File fileY = this.f3072b.y(this.f3073c, this.f3074d, this.f3075e, this.f3076f);
            if (fileY.exists()) {
                fileY.delete();
            }
            fileOutputStream = new FileOutputStream(fileY);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } finally {
                try {
                    fileOutputStream.close();
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    final void i(int i7) throws IOException {
        Properties properties = new Properties();
        properties.put("fileStatus", "4");
        properties.put("previousChunk", String.valueOf(i7));
        properties.put("metadataFileCounter", String.valueOf(this.f3077g));
        FileOutputStream fileOutputStream = new FileOutputStream(o());
        try {
            properties.store(fileOutputStream, (String) null);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void j(byte[] bArr) {
        this.f3077g++;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(n(), String.format("%s-LFH.dat", Integer.valueOf(this.f3077g))));
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
            } finally {
            }
        } catch (IOException e8) {
            throw new i1("Could not write metadata file.", e8);
        }
    }

    final void k(byte[] bArr, InputStream inputStream) throws IOException {
        this.f3077g++;
        FileOutputStream fileOutputStream = new FileOutputStream(c());
        try {
            fileOutputStream.write(bArr);
            int i7 = inputStream.read(this.f3071a);
            while (i7 > 0) {
                fileOutputStream.write(this.f3071a, 0, i7);
                i7 = inputStream.read(this.f3071a);
            }
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final void l(byte[] bArr, int i7, int i8) throws IOException {
        this.f3077g++;
        FileOutputStream fileOutputStream = new FileOutputStream(c());
        try {
            fileOutputStream.write(bArr, 0, i8);
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final boolean m() {
        File fileZ = this.f3072b.z(this.f3073c, this.f3074d, this.f3075e, this.f3076f);
        if (!fileZ.exists()) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(fileZ);
            try {
                Properties properties = new Properties();
                properties.load(fileInputStream);
                fileInputStream.close();
                if (properties.getProperty("fileStatus") != null) {
                    return Integer.parseInt(properties.getProperty("fileStatus")) == 4;
                }
                f3070h.b("Slice checkpoint file corrupt while checking if extraction finished.", new Object[0]);
                return false;
            } finally {
            }
        } catch (IOException e8) {
            f3070h.b("Could not read checkpoint while checking if extraction finished. %s", e8);
            return false;
        }
    }
}
