package okhttp3.internal.http;

import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public final class HttpMethod {
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public static final boolean permitsRequestBody(String method) {
        j.e(method, "method");
        return (j.a(method, "GET") || j.a(method, "HEAD")) ? false : true;
    }

    public static final boolean requiresRequestBody(String method) {
        j.e(method, "method");
        return j.a(method, "POST") || j.a(method, "PUT") || j.a(method, "PATCH") || j.a(method, "PROPPATCH") || j.a(method, "REPORT");
    }

    public final boolean invalidatesCache(String method) {
        j.e(method, "method");
        return j.a(method, "POST") || j.a(method, "PATCH") || j.a(method, "PUT") || j.a(method, "DELETE") || j.a(method, "MOVE");
    }

    public final boolean redirectsToGet(String method) {
        j.e(method, "method");
        return !j.a(method, "PROPFIND");
    }

    public final boolean redirectsWithBody(String method) {
        j.e(method, "method");
        return j.a(method, "PROPFIND");
    }
}
