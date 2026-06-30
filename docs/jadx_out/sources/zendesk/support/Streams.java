package zendesk.support;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import c5.a;
import com.google.gson.Gson;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class Streams {

    public interface Use<R, P extends Closeable> {
        R use(P p7) throws Exception;
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e8) {
                throw e8;
            } catch (Exception unused) {
            }
        }
    }

    public static <T> T fromJson(final Gson gson, Source source, final Type type) {
        return (T) use(toReader(source), new Use<T, Reader>() { // from class: zendesk.support.Streams.1
            @Override // zendesk.support.Streams.Use
            public T use(Reader reader) throws Exception {
                return (T) gson.fromJson(reader, type);
            }
        });
    }

    public static void toJson(final Gson gson, Sink sink, final Object obj) {
        use(toWriter(sink), new Use<Void, Writer>() { // from class: zendesk.support.Streams.2
            @Override // zendesk.support.Streams.Use
            public Void use(Writer writer) throws Exception {
                gson.toJson(obj, writer);
                return null;
            }
        });
    }

    public static Reader toReader(Source source) {
        return source instanceof BufferedSource ? new InputStreamReader(((BufferedSource) source).inputStream()) : new InputStreamReader(Okio.buffer(source).inputStream());
    }

    public static Writer toWriter(Sink sink) {
        return sink instanceof BufferedSink ? new OutputStreamWriter(((BufferedSink) sink).outputStream()) : new OutputStreamWriter(Okio.buffer(sink).outputStream());
    }

    public static <R, P extends Closeable> R use(@Nullable P p7, @NonNull Use<R, P> use) {
        if (p7 == null) {
            return null;
        }
        try {
            return use.use(p7);
        } catch (Exception e8) {
            a.f("Streams", "Error using stream", e8, new Object[0]);
            return null;
        } finally {
            closeQuietly(p7);
        }
    }
}
