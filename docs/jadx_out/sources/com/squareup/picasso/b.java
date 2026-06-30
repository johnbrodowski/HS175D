package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.squareup.picasso.q;
import com.squareup.picasso.v;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
class b extends v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f6913d = 22;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f6914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f6915b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AssetManager f6916c;

    b(Context context) {
        this.f6914a = context;
    }

    static String j(t tVar) {
        return tVar.f7059d.toString().substring(f6913d);
    }

    @Override // com.squareup.picasso.v
    public boolean c(t tVar) {
        Uri uri = tVar.f7059d;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }

    @Override // com.squareup.picasso.v
    public v.a f(t tVar, int i7) {
        if (this.f6916c == null) {
            synchronized (this.f6915b) {
                try {
                    if (this.f6916c == null) {
                        this.f6916c = this.f6914a.getAssets();
                    }
                } finally {
                }
            }
        }
        return new v.a(Okio.source(this.f6916c.open(j(tVar))), q.e.DISK);
    }
}
