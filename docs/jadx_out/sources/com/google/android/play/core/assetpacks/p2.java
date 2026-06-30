package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class p2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y2.i0 f3193b = new y2.i0("MergeSliceTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f3194a;

    p2(h0 h0Var) {
        this.f3194a = h0Var;
    }

    private static void b(File file, File file2) {
        if (!file.isDirectory()) {
            if (file2.exists()) {
                throw new i1("File clashing with existing file from other slice: ".concat(file2.toString()));
            }
            if (!file.renameTo(file2)) {
                throw new i1("Unable to move file: ".concat(String.valueOf(file)));
            }
            return;
        }
        file2.mkdirs();
        for (File file3 : file.listFiles()) {
            b(file3, new File(file2, file3.getName()));
        }
        if (!file.delete()) {
            throw new i1("Unable to delete directory: ".concat(String.valueOf(file)));
        }
    }

    public final void a(o2 o2Var) {
        File fileC = this.f3194a.C(o2Var.f3004b, o2Var.f3182c, o2Var.f3183d, o2Var.f3184e);
        if (!fileC.exists()) {
            throw new i1(String.format("Cannot find verified files for slice %s.", o2Var.f3184e), o2Var.f3003a);
        }
        File fileV = this.f3194a.v(o2Var.f3004b, o2Var.f3182c, o2Var.f3183d);
        if (!fileV.exists()) {
            fileV.mkdirs();
        }
        b(fileC, fileV);
        try {
            this.f3194a.a(o2Var.f3004b, o2Var.f3182c, o2Var.f3183d, this.f3194a.p(o2Var.f3004b, o2Var.f3182c, o2Var.f3183d) + 1);
        } catch (IOException e8) {
            f3193b.b("Writing merge checkpoint failed with %s.", e8.getMessage());
            throw new i1("Writing merge checkpoint failed.", e8, o2Var.f3003a);
        }
    }
}
