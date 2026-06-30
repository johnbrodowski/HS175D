package zendesk.support;

import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.google.gson.Gson;
import e5.b;
import java.io.IOException;
import java.lang.reflect.Type;
import okio.Okio;
import w4.a;
import zendesk.support.Streams;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class SupportUiStorage {
    private static final int CACHE_INDEX = 0;
    private static final String LOG_TAG = "SupportUiStorage";
    public static final String REQUEST_MAPPER = "request_id_mapper";
    private final Gson gson;
    private final a storage;

    public SupportUiStorage(a aVar, Gson gson) {
        this.storage = aVar;
        this.gson = gson;
    }

    private static void abortEdit(a.c cVar) {
        c5.a.k(LOG_TAG, "Unable to cache data", new Object[0]);
        if (cVar != null) {
            try {
                cVar.a();
            } catch (IOException e8) {
                c5.a.j(LOG_TAG, "Unable to abort write", e8, new Object[0]);
            }
        }
    }

    private static String key(String str) {
        return b.c(str);
    }

    @WorkerThread
    public <E> E read(String str, final Type type) {
        E e8;
        try {
            synchronized (this.storage) {
                e8 = (E) Streams.use(this.storage.p(key(str)), new Streams.Use<E, a.e>() { // from class: zendesk.support.SupportUiStorage.1
                    @Override // zendesk.support.Streams.Use
                    public E use(a.e eVar) throws Exception {
                        return (E) SupportUiStorage.this.gson.fromJson(Streams.toReader(Okio.source(eVar.a(0))), type);
                    }
                });
            }
            return e8;
        } catch (IOException unused) {
            c5.a.k(LOG_TAG, "Unable to read from cache", new Object[0]);
            return null;
        }
    }

    @WorkerThread
    public void write(String str, Object obj) {
        a.c cVarN = null;
        try {
            synchronized (this.storage) {
                cVarN = this.storage.n(key(str));
            }
            if (cVarN != null) {
                Streams.toJson(this.gson, Okio.sink(cVarN.f(0)), obj);
                cVarN.e();
            }
        } catch (IOException unused) {
            abortEdit(cVarN);
        }
    }
}
