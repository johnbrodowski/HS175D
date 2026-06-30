package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
final class w2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y2.i0 f3276c = new y2.i0("PackMetadataManager");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f3277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y2 f3278b;

    w2(h0 h0Var, y2 y2Var) {
        this.f3277a = h0Var;
        this.f3278b = y2Var;
    }

    final String a(String str) {
        if (!this.f3277a.f(str)) {
            return "";
        }
        y2 y2Var = this.f3278b;
        h0 h0Var = this.f3277a;
        int iA = y2Var.a();
        File fileW = h0Var.w(str, iA, h0Var.q(str));
        try {
            if (!fileW.exists()) {
                return String.valueOf(iA);
            }
            FileInputStream fileInputStream = new FileInputStream(fileW);
            try {
                Properties properties = new Properties();
                properties.load(fileInputStream);
                fileInputStream.close();
                String property = properties.getProperty("moduleVersionTag");
                return property == null ? String.valueOf(iA) : property;
            } finally {
            }
        } catch (IOException unused) {
            f3276c.b("Failed to read pack version tag for pack %s", str);
            return "";
        }
    }

    final void b(String str, int i7, long j7, String str2) throws IOException {
        if (str2 == null || str2.isEmpty()) {
            str2 = String.valueOf(i7);
        }
        Properties properties = new Properties();
        properties.put("moduleVersionTag", str2);
        File fileW = this.f3277a.w(str, i7, j7);
        fileW.getParentFile().mkdirs();
        fileW.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(fileW);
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
}
