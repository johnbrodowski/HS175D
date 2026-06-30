package y2;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class l implements Closeable {
    public abstract long a();

    protected abstract InputStream b(long j7, long j8);

    public final synchronized InputStream c() {
        return b(0L, a());
    }
}
