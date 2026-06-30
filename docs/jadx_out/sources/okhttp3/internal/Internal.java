package okhttp3.internal;

import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.j;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class Internal {
    public static final Headers.Builder addHeaderLenient(Headers.Builder builder, String line) {
        j.e(builder, "builder");
        j.e(line, "line");
        return builder.addLenient$okhttp(line);
    }

    public static final void applyConnectionSpec(ConnectionSpec connectionSpec, SSLSocket sslSocket, boolean z7) throws CloneNotSupportedException {
        j.e(connectionSpec, "connectionSpec");
        j.e(sslSocket, "sslSocket");
        connectionSpec.apply$okhttp(sslSocket, z7);
    }

    public static final Response cacheGet(Cache cache, Request request) {
        j.e(cache, "cache");
        j.e(request, "request");
        return cache.get$okhttp(request);
    }

    public static final String cookieToString(Cookie cookie, boolean z7) {
        j.e(cookie, "cookie");
        return cookie.toString$okhttp(z7);
    }

    public static final Cookie parseCookie(long j7, HttpUrl url, String setCookie) {
        j.e(url, "url");
        j.e(setCookie, "setCookie");
        return Cookie.Companion.parse$okhttp(j7, url, setCookie);
    }

    public static final Headers.Builder addHeaderLenient(Headers.Builder builder, String name, String value) {
        j.e(builder, "builder");
        j.e(name, "name");
        j.e(value, "value");
        return builder.addLenient$okhttp(name, value);
    }
}
