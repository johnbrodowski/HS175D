package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;

/* JADX INFO: loaded from: classes.dex */
final class p extends n {
    p(v vVar, i2.h hVar) {
        super(vVar, hVar);
    }

    @Override // com.google.android.play.core.assetpacks.n, y2.a0
    public final void T(Bundle bundle, Bundle bundle2) {
        super.T(bundle, bundle2);
        this.f3162a.e((ParcelFileDescriptor) bundle.getParcelable("chunk_file_descriptor"));
    }
}
