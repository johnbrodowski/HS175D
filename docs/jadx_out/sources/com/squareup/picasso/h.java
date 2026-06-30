package com.squareup.picasso;

import android.content.Context;
import android.net.Uri;
import androidx.exifinterface.media.ExifInterface;
import com.squareup.picasso.q;
import com.squareup.picasso.v;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
class h extends e {
    h(Context context) {
        super(context);
    }

    static int k(Uri uri) {
        return new ExifInterface(uri.getPath()).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.v
    public boolean c(t tVar) {
        return "file".equals(tVar.f7059d.getScheme());
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.v
    public v.a f(t tVar, int i7) {
        return new v.a(null, Okio.source(j(tVar)), q.e.DISK, k(tVar.f7059d));
    }
}
