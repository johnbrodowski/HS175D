package com.google.android.play.core.assetpacks;

import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y2.o f3203a;

    r0(y2.o oVar) {
        this.f3203a = oVar;
    }

    final InputStream a(int i7, String str, String str2, int i8) {
        try {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) i2.j.a(((e4) this.f3203a.a()).e(i7, str, str2, i8));
            if (parcelFileDescriptor == null || parcelFileDescriptor.getFileDescriptor() == null) {
                throw new i1(String.format("Corrupted ParcelFileDescriptor, session %s packName %s sliceId %s, chunkNumber %s", Integer.valueOf(i7), str, str2, Integer.valueOf(i8)), i7);
            }
            return new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        } catch (InterruptedException e8) {
            throw new i1("Extractor was interrupted while waiting for chunk file.", e8, i7);
        } catch (ExecutionException e9) {
            throw new i1(String.format("Error opening chunk file, session %s packName %s sliceId %s, chunkNumber %s", Integer.valueOf(i7), str, str2, Integer.valueOf(i8)), e9, i7);
        }
    }
}
