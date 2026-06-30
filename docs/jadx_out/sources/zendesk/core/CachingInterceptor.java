package zendesk.core;

import c5.a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes2.dex */
class CachingInterceptor implements Interceptor {
    private static final String LOG_TAG = "CachingInterceptor";
    private final BaseStorage cache;
    private final Map<String, Lock> locks = new HashMap();

    CachingInterceptor(BaseStorage baseStorage) {
        this.cache = baseStorage;
    }

    private Response createResponse(int i7, Request request, ResponseBody responseBody) {
        Response.Builder builder = new Response.Builder();
        if (responseBody != null) {
            builder.body(responseBody);
        } else {
            a.k(LOG_TAG, "Response body is null", new Object[0]);
        }
        return builder.code(i7).message(request.method()).request(request).protocol(Protocol.HTTP_1_1).build();
    }

    private Response loadData(String str, Interceptor.Chain chain) throws IOException {
        int iCode;
        ResponseBody responseBodyBody;
        ResponseBody responseBody = (ResponseBody) this.cache.get(str, ResponseBody.class);
        if (responseBody == null) {
            a.b(LOG_TAG, "Response not cached, loading it from the network. | %s", str);
            Response responseProceed = chain.proceed(chain.request());
            if (responseProceed.isSuccessful()) {
                MediaType mediaTypeContentType = responseProceed.body().contentType();
                byte[] bArrBytes = responseProceed.body().bytes();
                this.cache.put(str, ResponseBody.create(mediaTypeContentType, bArrBytes));
                responseBodyBody = ResponseBody.create(mediaTypeContentType, bArrBytes);
            } else {
                a.b(LOG_TAG, "Unable to load data from network. | %s", str);
                responseBodyBody = responseProceed.body();
            }
            iCode = responseProceed.code();
        } else {
            iCode = 200;
            responseBodyBody = responseBody;
        }
        return createResponse(iCode, chain.request(), responseBodyBody);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Lock reentrantLock;
        String string = chain.request().url().toString();
        synchronized (this.locks) {
            try {
                if (this.locks.containsKey(string)) {
                    reentrantLock = this.locks.get(string);
                } else {
                    reentrantLock = new ReentrantLock();
                    this.locks.put(string, reentrantLock);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            reentrantLock.lock();
            return loadData(string, chain);
        } finally {
            reentrantLock.unlock();
        }
    }
}
