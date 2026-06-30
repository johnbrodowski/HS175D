package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
abstract class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f3125a = Pattern.compile("[0-9]+-(NAM|LFH)\\.dat");

    static List a(File file, File file2) throws IOException {
        File[] fileArr;
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = file2.listFiles(new FilenameFilter() { // from class: com.google.android.play.core.assetpacks.j3
            @Override // java.io.FilenameFilter
            public final boolean accept(File file3, String str) {
                return k3.f3125a.matcher(str).matches();
            }
        });
        if (fileArrListFiles != null) {
            File[] fileArr2 = new File[fileArrListFiles.length];
            int i7 = 0;
            while (true) {
                int length = fileArrListFiles.length;
                if (i7 >= length) {
                    fileArr = fileArr2;
                    break;
                }
                File file3 = fileArrListFiles[i7];
                int i8 = Integer.parseInt(file3.getName().split("-")[0]);
                if (i8 > length || fileArr2[i8] != null) {
                    break;
                }
                fileArr2[i8] = file3;
                i7++;
            }
            throw new i1("Metadata folder ordering corrupt.");
        }
        fileArr = new File[0];
        for (File file4 : fileArr) {
            arrayList.add(file4);
            if (file4.getName().contains("LFH")) {
                FileInputStream fileInputStream = new FileInputStream(file4);
                try {
                    o3 o3VarB = new t0(fileInputStream).b();
                    if (o3VarB.c() == null) {
                        throw new i1("Metadata files corrupt. Could not read local file header.");
                    }
                    File file5 = new File(file, o3VarB.c());
                    if (!file5.exists()) {
                        throw new i1(String.format("Missing asset file %s during slice reconstruction.", file5.getCanonicalPath()));
                    }
                    arrayList.add(file5);
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        }
        return arrayList;
    }
}
