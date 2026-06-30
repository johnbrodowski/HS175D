package com.squareup.picasso;

import android.content.Context;
import java.io.File;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class p implements a5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Call.Factory f7004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Cache f7005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7006c;

    public p(Context context) {
        this(a0.e(context));
    }

    @Override // a5.c
    public Response a(Request request) {
        return this.f7004a.newCall(request).execute();
    }

    public p(File file) {
        this(file, a0.a(file));
    }

    public p(File file, long j7) {
        this(new OkHttpClient.Builder().cache(new Cache(file, j7)).build());
        this.f7006c = false;
    }

    public p(OkHttpClient okHttpClient) {
        this.f7006c = true;
        this.f7004a = okHttpClient;
        this.f7005b = okHttpClient.cache();
    }
}
