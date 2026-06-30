package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
final class k0 extends y2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f3106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f3107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavigableMap f3108c = new TreeMap();

    k0(File file, File file2) throws IOException {
        this.f3106a = file;
        this.f3107b = file2;
        List<File> listA = k3.a(file, file2);
        if (listA.isEmpty()) {
            throw new i1(String.format("Virtualized slice archive empty for %s, %s", file, file2));
        }
        long length = 0;
        for (File file3 : listA) {
            this.f3108c.put(Long.valueOf(length), file3);
            length += file3.length();
        }
    }

    private final InputStream d(long j7, Long l7) {
        FileInputStream fileInputStream = new FileInputStream((File) this.f3108c.get(l7));
        if (fileInputStream.skip(j7 - l7.longValue()) == j7 - l7.longValue()) {
            return fileInputStream;
        }
        throw new i1(String.format("Virtualized slice archive corrupt, could not skip in file with key %s", l7));
    }

    @Override // y2.l
    public final long a() {
        Map.Entry entryLastEntry = this.f3108c.lastEntry();
        return ((Long) entryLastEntry.getKey()).longValue() + ((File) entryLastEntry.getValue()).length();
    }

    @Override // y2.l
    protected final InputStream b(long j7, long j8) {
        if (j7 < 0 || j8 < 0) {
            throw new i1(String.format("Invalid input parameters %s, %s", Long.valueOf(j7), Long.valueOf(j8)));
        }
        long j9 = j7 + j8;
        if (j9 > a()) {
            throw new i1(String.format("Trying to access archive out of bounds. Archive ends at: %s. Tried accessing: %s", Long.valueOf(a()), Long.valueOf(j9)));
        }
        Long l7 = (Long) this.f3108c.floorKey(Long.valueOf(j7));
        Long l8 = (Long) this.f3108c.floorKey(Long.valueOf(j9));
        if (l7.equals(l8)) {
            return new j0(d(j7, l7), j8);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(d(j7, l7));
        Collection collectionValues = this.f3108c.subMap(l7, false, l8, false).values();
        if (!collectionValues.isEmpty()) {
            arrayList.add(new m2(Collections.enumeration(collectionValues)));
        }
        arrayList.add(new j0(new FileInputStream((File) this.f3108c.get(l8)), j8 - (l8.longValue() - j7)));
        return new SequenceInputStream(Collections.enumeration(arrayList));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
