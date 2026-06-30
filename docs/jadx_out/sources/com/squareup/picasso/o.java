package com.squareup.picasso;

import android.net.NetworkInfo;
import com.squareup.picasso.q;
import com.squareup.picasso.v;
import java.io.IOException;
import okhttp3.CacheControl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes.dex */
class o extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a5.c f7000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f7001b;

    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    static final class b extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f7003b;

        b(int i7, int i8) {
            super("HTTP " + i7);
            this.f7002a = i7;
            this.f7003b = i8;
        }
    }

    o(a5.c cVar, x xVar) {
        this.f7000a = cVar;
        this.f7001b = xVar;
    }

    private static Request j(t tVar, int i7) {
        CacheControl cacheControlBuild;
        if (i7 == 0) {
            cacheControlBuild = null;
        } else if (n.a(i7)) {
            cacheControlBuild = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!n.b(i7)) {
                builder.noCache();
            }
            if (!n.c(i7)) {
                builder.noStore();
            }
            cacheControlBuild = builder.build();
        }
        Request.Builder builderUrl = new Request.Builder().url(tVar.f7059d.toString());
        if (cacheControlBuild != null) {
            builderUrl.cacheControl(cacheControlBuild);
        }
        return builderUrl.build();
    }

    @Override // com.squareup.picasso.v
    public boolean c(t tVar) {
        String scheme = tVar.f7059d.getScheme();
        return "http".equals(scheme) || "https".equals(scheme);
    }

    @Override // com.squareup.picasso.v
    int e() {
        return 2;
    }

    @Override // com.squareup.picasso.v
    public v.a f(t tVar, int i7) throws b, a {
        Response responseA = this.f7000a.a(j(tVar, i7));
        ResponseBody responseBodyBody = responseA.body();
        if (!responseA.isSuccessful()) {
            responseBodyBody.close();
            throw new b(responseA.code(), tVar.f7058c);
        }
        q.e eVar = responseA.cacheResponse() == null ? q.e.NETWORK : q.e.DISK;
        if (eVar == q.e.DISK && responseBodyBody.contentLength() == 0) {
            responseBodyBody.close();
            throw new a("Received response with 0 content-length header.");
        }
        if (eVar == q.e.NETWORK && responseBodyBody.contentLength() > 0) {
            this.f7001b.f(responseBodyBody.contentLength());
        }
        return new v.a(responseBodyBody.source(), eVar);
    }

    @Override // com.squareup.picasso.v
    boolean h(boolean z7, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    @Override // com.squareup.picasso.v
    boolean i() {
        return true;
    }
}
