package i4;

import android.util.Log;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes.dex */
public class c extends ResponseBody {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ResponseBody f8502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f8503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BufferedSource f8504c;

    class a extends ForwardingSource {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f8505a;

        a(Source source) {
            super(source);
            this.f8505a = 0L;
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(Buffer buffer, long j7) throws IOException {
            long j8 = super.read(buffer, j7);
            this.f8505a += j8 != -1 ? j8 : 0L;
            Log.i("download", "read: " + ((int) ((this.f8505a * 100) / c.this.f8502a.contentLength())));
            if (c.this.f8503b != null && j8 != -1) {
                c.this.f8503b.a((int) ((this.f8505a * 100) / c.this.f8502a.contentLength()));
            }
            return j8;
        }
    }

    public c(ResponseBody responseBody, b bVar) {
        this.f8502a = responseBody;
        this.f8503b = bVar;
    }

    private Source c(Source source) {
        return new a(source);
    }

    @Override // okhttp3.ResponseBody
    public long contentLength() {
        return this.f8502a.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public MediaType contentType() {
        return this.f8502a.contentType();
    }

    @Override // okhttp3.ResponseBody
    public BufferedSource source() {
        if (this.f8504c == null) {
            this.f8504c = Okio.buffer(c(this.f8502a.source()));
        }
        return this.f8504c;
    }
}
