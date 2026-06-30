package zendesk.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import e5.b;
import e5.f;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import w4.a;

/* JADX INFO: loaded from: classes2.dex */
class ZendeskDiskLruCache implements BaseStorage {
    private static final int CACHE_INDEX = 0;
    private static final int ITEMS_PER_KEY = 1;
    private static final String LOG_TAG = "DiskLruStorage";
    private static final int VERSION_ONE = 1;
    private final File directory;
    private final long maxSize;
    private final Serializer serializer;
    private a storage;

    ZendeskDiskLruCache(File file, Serializer serializer, int i7) {
        this.directory = file;
        long j7 = i7;
        this.maxSize = j7;
        this.storage = openCache(file, j7);
        this.serializer = serializer;
    }

    private void close(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v0, types: [zendesk.core.ZendeskDiskLruCache] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v11, types: [okio.Source] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v8 */
    private String getString(String str, int i7) throws Throwable {
        Throwable th;
        BufferedSource bufferedSourceBuffer;
        String utf8;
        ?? r02 = 0;
        try {
            try {
                a.e eVarP = this.storage.p(key(str));
                if (eVarP != null) {
                    str = Okio.source(eVarP.a(i7));
                    try {
                        bufferedSourceBuffer = Okio.buffer((Source) str);
                        try {
                            r02 = str;
                            utf8 = bufferedSourceBuffer.readUtf8();
                        } catch (IOException e8) {
                            e = e8;
                            c5.a.j(LOG_TAG, "Unable to read from cache", e, new Object[0]);
                            close(str);
                            close(bufferedSourceBuffer);
                            return null;
                        }
                    } catch (IOException e9) {
                        e = e9;
                        bufferedSourceBuffer = null;
                    } catch (Throwable th2) {
                        th = th2;
                        i7 = 0;
                        close(str);
                        close(i7);
                        throw th;
                    }
                } else {
                    utf8 = null;
                    bufferedSourceBuffer = null;
                }
                close(r02);
                close(bufferedSourceBuffer);
                return utf8;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e10) {
            e = e10;
            str = 0;
            bufferedSourceBuffer = null;
        } catch (Throwable th4) {
            i7 = 0;
            th = th4;
            str = 0;
        }
    }

    private String key(String str) {
        return b.c(str);
    }

    private String keyMediaType(String str) {
        return key(String.format(Locale.US, "%s_content_type", str));
    }

    private a openCache(File file, long j7) {
        try {
            return a.s(file, 1, 1, j7);
        } catch (IOException unused) {
            c5.a.k(LOG_TAG, "Unable to open cache", new Object[0]);
            return null;
        }
    }

    private void putString(String str, int i7, String str2) throws Throwable {
        try {
            write(str, i7, Okio.source(new ByteArrayInputStream(str2.getBytes("UTF-8"))));
        } catch (UnsupportedEncodingException e8) {
            c5.a.j(LOG_TAG, "Unable to encode string", e8, new Object[0]);
        }
    }

    private void write(String str, int i7, Source source) throws Throwable {
        Sink sink;
        a.c cVarN;
        BufferedSink bufferedSinkBuffer = null;
        try {
            synchronized (this.directory) {
                cVarN = this.storage.n(key(str));
            }
            if (cVarN != null) {
                sink = Okio.sink(cVarN.f(i7));
                try {
                    try {
                        bufferedSinkBuffer = Okio.buffer(sink);
                        bufferedSinkBuffer.writeAll(source);
                        bufferedSinkBuffer.flush();
                        cVarN.e();
                    } catch (IOException e8) {
                        e = e8;
                        c5.a.j(LOG_TAG, "Unable to cache data", e, new Object[0]);
                    }
                } catch (Throwable th) {
                    th = th;
                    close(bufferedSinkBuffer);
                    close(sink);
                    close(source);
                    throw th;
                }
            } else {
                sink = null;
            }
        } catch (IOException e9) {
            e = e9;
            sink = null;
        } catch (Throwable th2) {
            th = th2;
            sink = null;
            close(bufferedSinkBuffer);
            close(sink);
            close(source);
            throw th;
        }
        close(bufferedSinkBuffer);
        close(sink);
        close(source);
    }

    @Override // zendesk.core.BaseStorage
    public void clear() {
        a aVar = this.storage;
        if (aVar == null) {
            return;
        }
        try {
            try {
                if (aVar.q() != null && this.storage.q().exists() && e5.a.j(this.storage.q().listFiles())) {
                    this.storage.l();
                } else {
                    this.storage.close();
                }
            } catch (IOException e8) {
                c5.a.b(LOG_TAG, "Error clearing cache. Error: %s", e8.getMessage());
            }
            this.storage = openCache(this.directory, this.maxSize);
        } catch (Throwable th) {
            this.storage = openCache(this.directory, this.maxSize);
            throw th;
        }
    }

    @Override // zendesk.core.BaseStorage
    @Nullable
    public String get(@NonNull String str) {
        if (this.storage == null) {
            return null;
        }
        return getString(str, 0);
    }

    @Override // zendesk.core.BaseStorage
    public void put(@NonNull String str, @Nullable String str2) throws Throwable {
        if (this.storage == null || f.d(str2)) {
            return;
        }
        putString(str, 0, str2);
    }

    @Override // zendesk.core.BaseStorage
    public void remove(@NonNull String str) {
    }

    @Override // zendesk.core.BaseStorage
    @Nullable
    public <E> E get(@NonNull String str, @NonNull Class<E> cls) throws Throwable {
        if (this.storage == null) {
            return null;
        }
        if (cls.equals(ResponseBody.class)) {
            try {
                a.e eVarP = this.storage.p(key(str));
                if (eVarP == null) {
                    return null;
                }
                Source source = Okio.source(eVarP.a(0));
                long jB = eVarP.b(0);
                String string = getString(keyMediaType(str), 0);
                return (E) ResponseBody.create(f.b(string) ? MediaType.parse(string) : null, jB, Okio.buffer(source));
            } catch (IOException e8) {
                c5.a.j(LOG_TAG, "Unable to read from cache", e8, new Object[0]);
                return null;
            }
        }
        return (E) this.serializer.deserialize(getString(str, 0), cls);
    }

    @Override // zendesk.core.BaseStorage
    public void put(@NonNull String str, @Nullable Object obj) throws Throwable {
        if (this.storage == null) {
            return;
        }
        if (obj instanceof ResponseBody) {
            ResponseBody responseBody = (ResponseBody) obj;
            write(str, 0, responseBody.source());
            putString(keyMediaType(str), 0, responseBody.contentType().toString());
            return;
        }
        put(str, obj != null ? this.serializer.serialize(obj) : null);
    }

    @VisibleForTesting
    ZendeskDiskLruCache(File file, long j7, a aVar, Serializer serializer) {
        this.directory = file;
        this.maxSize = j7;
        this.storage = aVar;
        this.serializer = serializer;
    }
}
