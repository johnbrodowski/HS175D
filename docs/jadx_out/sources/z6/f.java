package z6;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public class f extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Socket f13315a;

    public f(Socket socket, InputStream inputStream) {
        super(inputStream);
        this.f13315a = socket;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.f13315a.close();
    }
}
