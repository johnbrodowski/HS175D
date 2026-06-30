package com.squareup.picasso;

import android.content.Context;
import com.squareup.picasso.q;
import com.squareup.picasso.v;
import java.io.InputStream;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
class e extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f6947a;

    e(Context context) {
        this.f6947a = context;
    }

    @Override // com.squareup.picasso.v
    public boolean c(t tVar) {
        return "content".equals(tVar.f7059d.getScheme());
    }

    @Override // com.squareup.picasso.v
    public v.a f(t tVar, int i7) {
        return new v.a(Okio.source(j(tVar)), q.e.DISK);
    }

    InputStream j(t tVar) {
        return this.f6947a.getContentResolver().openInputStream(tVar.f7059d);
    }
}
