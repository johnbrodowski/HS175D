package com.google.android.play.core.assetpacks;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.io.SequenceInputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
final class d1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final y2.i0 f2996g = new y2.i0("ExtractChunkTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f2997a = new byte[8192];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f2998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m1 f2999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w2 f3000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y2.o f3001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y2.o f3002f;

    d1(h0 h0Var, y2.o oVar, y2.o oVar2, m1 m1Var, w2 w2Var) {
        this.f2998b = h0Var;
        this.f3001e = oVar;
        this.f3002f = oVar2;
        this.f2999c = m1Var;
        this.f3000d = w2Var;
    }

    private final File b(c1 c1Var) {
        File fileB = this.f2998b.B(c1Var.f3004b, c1Var.f2979c, c1Var.f2980d, c1Var.f2982f);
        if (!fileB.exists()) {
            fileB.mkdirs();
        }
        return fileB;
    }

    public final void a(c1 c1Var) {
        InputStream sequenceInputStream;
        o3 o3VarB;
        File fileC;
        long length;
        int iMin;
        int iMax;
        long j7;
        h0 h0Var = this.f2998b;
        String str = c1Var.f3004b;
        int i7 = c1Var.f2979c;
        long j8 = c1Var.f2980d;
        String str2 = c1Var.f2982f;
        i3 i3Var = new i3(h0Var, str, i7, j8, str2);
        File fileA = h0Var.A(str, i7, j8, str2);
        if (!fileA.exists()) {
            fileA.mkdirs();
        }
        try {
            InputStream inputStream = c1Var.f2988l;
            InputStream gZIPInputStream = c1Var.f2983g != 1 ? inputStream : new GZIPInputStream(inputStream, 8192);
            try {
                if (c1Var.f2984h > 0) {
                    h3 h3VarB = i3Var.b();
                    int iB = h3VarB.b();
                    int i8 = c1Var.f2984h;
                    if (iB != i8 - 1) {
                        throw new i1(String.format("Trying to resume with chunk number %s when previously processed chunk was number %s.", Integer.valueOf(i8), Integer.valueOf(h3VarB.b())), c1Var.f3003a);
                    }
                    int iA = h3VarB.a();
                    if (iA == 1) {
                        f2996g.a("Resuming zip entry from last chunk during file %s.", h3VarB.e());
                        File file = new File(h3VarB.e());
                        if (!file.exists()) {
                            throw new i1("Partial file specified in checkpoint does not exist. Corrupt directory.", c1Var.f3003a);
                        }
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                        randomAccessFile.seek(h3VarB.c());
                        long jD = h3VarB.d();
                        while (true) {
                            iMin = (int) Math.min(jD, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                            iMax = Math.max(gZIPInputStream.read(this.f2997a, 0, iMin), 0);
                            if (iMax > 0) {
                                randomAccessFile.write(this.f2997a, 0, iMax);
                            }
                            j7 = jD - ((long) iMax);
                            if (j7 <= 0 || iMax <= 0) {
                                break;
                            } else {
                                jD = j7;
                            }
                        }
                        long length2 = randomAccessFile.length();
                        randomAccessFile.close();
                        if (iMax != iMin) {
                            f2996g.a("Chunk has ended while resuming the previous chunks file content.", new Object[0]);
                            i3Var.g(file.getCanonicalPath(), length2, j7, c1Var.f2984h);
                        }
                        sequenceInputStream = gZIPInputStream;
                    } else if (iA == 2) {
                        f2996g.a("Resuming zip entry from last chunk during local file header.", new Object[0]);
                        File fileY = this.f2998b.y(c1Var.f3004b, c1Var.f2979c, c1Var.f2980d, c1Var.f2982f);
                        if (!fileY.exists()) {
                            throw new i1("Checkpoint extension file not found.", c1Var.f3003a);
                        }
                        sequenceInputStream = new SequenceInputStream(new FileInputStream(fileY), gZIPInputStream);
                    } else {
                        if (iA != 3) {
                            throw new i1(String.format("Slice checkpoint file corrupt. Unexpected FileExtractionStatus %s.", Integer.valueOf(h3VarB.a())), c1Var.f3003a);
                        }
                        f2996g.a("Resuming central directory from last chunk.", new Object[0]);
                        i3Var.d(gZIPInputStream, h3VarB.c());
                        if (!c1Var.a()) {
                            throw new i1("Chunk has ended twice during central directory. This should not be possible with chunk sizes of 50MB.", c1Var.f3003a);
                        }
                    }
                    sequenceInputStream = null;
                } else {
                    sequenceInputStream = gZIPInputStream;
                }
                if (sequenceInputStream != null) {
                    t0 t0Var = new t0(sequenceInputStream);
                    File fileB = b(c1Var);
                    do {
                        o3VarB = t0Var.b();
                        if (!o3VarB.e() && !t0Var.c()) {
                            if (!o3VarB.h() || o3VarB.g()) {
                                i3Var.k(o3VarB.f(), t0Var);
                            } else {
                                i3Var.j(o3VarB.f());
                                File file2 = new File(fileB, o3VarB.c());
                                file2.getParentFile().mkdirs();
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                int i9 = t0Var.read(this.f2997a, 0, 8192);
                                while (i9 > 0) {
                                    fileOutputStream.write(this.f2997a, 0, i9);
                                    i9 = t0Var.read(this.f2997a, 0, 8192);
                                }
                                fileOutputStream.close();
                            }
                        }
                        if (t0Var.d()) {
                            break;
                        }
                    } while (!t0Var.c());
                    if (t0Var.c()) {
                        f2996g.a("Writing central directory metadata.", new Object[0]);
                        i3Var.k(o3VarB.f(), sequenceInputStream);
                    }
                    if (!c1Var.a()) {
                        if (o3VarB.e()) {
                            f2996g.a("Writing slice checkpoint for partial local file header.", new Object[0]);
                            i3Var.h(o3VarB.f(), c1Var.f2984h);
                        } else if (t0Var.c()) {
                            f2996g.a("Writing slice checkpoint for central directory.", new Object[0]);
                            i3Var.f(c1Var.f2984h);
                        } else {
                            if (o3VarB.a() == 0) {
                                f2996g.a("Writing slice checkpoint for partial file.", new Object[0]);
                                fileC = new File(b(c1Var), o3VarB.c());
                                length = o3VarB.b() - t0Var.a();
                                if (fileC.length() != length) {
                                    throw new i1("Partial file is of unexpected size.");
                                }
                            } else {
                                f2996g.a("Writing slice checkpoint for partial unextractable file.", new Object[0]);
                                fileC = i3Var.c();
                                length = fileC.length();
                            }
                            i3Var.g(fileC.getCanonicalPath(), length, t0Var.a(), c1Var.f2984h);
                        }
                    }
                }
                gZIPInputStream.close();
                if (c1Var.a()) {
                    try {
                        i3Var.i(c1Var.f2984h);
                    } catch (IOException e8) {
                        f2996g.b("Writing extraction finished checkpoint failed with %s.", e8.getMessage());
                        throw new i1("Writing extraction finished checkpoint failed.", e8, c1Var.f3003a);
                    }
                }
                f2996g.d("Extraction finished for chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(c1Var.f2984h), c1Var.f2982f, c1Var.f3004b, Integer.valueOf(c1Var.f3003a));
                ((e4) this.f3001e.a()).c(c1Var.f3003a, c1Var.f3004b, c1Var.f2982f, c1Var.f2984h);
                try {
                    c1Var.f2988l.close();
                } catch (IOException unused) {
                    f2996g.e("Could not close file for chunk %s of slice %s of pack %s.", Integer.valueOf(c1Var.f2984h), c1Var.f2982f, c1Var.f3004b);
                }
                if (c1Var.f2987k == 3) {
                    b0 b0Var = (b0) this.f3002f.a();
                    String str3 = c1Var.f3004b;
                    long j9 = c1Var.f2986j;
                    b0Var.h(AssetPackState.a(str3, 3, 0, j9, j9, this.f2999c.b(str3, c1Var), 1, c1Var.f2981e, this.f3000d.a(c1Var.f3004b)));
                }
            } finally {
            }
        } catch (IOException e9) {
            f2996g.b("IOException during extraction %s.", e9.getMessage());
            throw new i1(String.format("Error extracting chunk %s of slice %s of pack %s of session %s.", Integer.valueOf(c1Var.f2984h), c1Var.f2982f, c1Var.f3004b, Integer.valueOf(c1Var.f3003a)), e9, c1Var.f3003a);
        }
    }
}
