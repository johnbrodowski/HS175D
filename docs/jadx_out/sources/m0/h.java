package m0;

import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import m0.b;

/* JADX INFO: loaded from: classes.dex */
public class h implements m0.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final b f8943g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0.g f8944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f8946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HttpURLConnection f8947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private InputStream f8948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f8949f;

    private static class a implements b {
        a() {
        }

        @Override // m0.h.b
        public HttpURLConnection a(URL url) {
            return (HttpURLConnection) url.openConnection();
        }
    }

    interface b {
        HttpURLConnection a(URL url);
    }

    public h(t0.g gVar, int i7) {
        this(gVar, i7, f8943g);
    }

    private InputStream c(HttpURLConnection httpURLConnection) {
        if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
            this.f8948e = j1.b.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        } else {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection.getContentEncoding());
            }
            this.f8948e = httpURLConnection.getInputStream();
        }
        return this.f8948e;
    }

    private InputStream e(URL url, int i7, URL url2, Map map) throws IOException {
        if (i7 >= 5) {
            throw new l0.e("Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new l0.e("In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        this.f8947d = this.f8946c.a(url);
        for (Map.Entry entry : map.entrySet()) {
            this.f8947d.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        this.f8947d.setConnectTimeout(this.f8945b);
        this.f8947d.setReadTimeout(this.f8945b);
        this.f8947d.setUseCaches(false);
        this.f8947d.setDoInput(true);
        this.f8947d.setInstanceFollowRedirects(false);
        this.f8947d.connect();
        if (this.f8949f) {
            return null;
        }
        int responseCode = this.f8947d.getResponseCode();
        int i8 = responseCode / 100;
        if (i8 == 2) {
            return c(this.f8947d);
        }
        if (i8 != 3) {
            if (responseCode == -1) {
                throw new l0.e(responseCode);
            }
            throw new l0.e(this.f8947d.getResponseMessage(), responseCode);
        }
        String headerField = this.f8947d.getHeaderField("Location");
        if (TextUtils.isEmpty(headerField)) {
            throw new l0.e("Received empty or null redirect url");
        }
        return e(new URL(url, headerField), i7 + 1, url, map);
    }

    @Override // m0.b
    public Class a() {
        return InputStream.class;
    }

    @Override // m0.b
    public void b() {
        InputStream inputStream = this.f8948e;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f8947d;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // m0.b
    public void cancel() {
        this.f8949f = true;
    }

    @Override // m0.b
    public void d(i0.g gVar, b.a aVar) {
        long jB = j1.d.b();
        try {
            InputStream inputStreamE = e(this.f8944a.h(), 0, null, this.f8944a.e());
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + j1.d.a(jB) + " ms and loaded " + inputStreamE);
            }
            aVar.e(inputStreamE);
        } catch (IOException e8) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e8);
            }
            aVar.c(e8);
        }
    }

    @Override // m0.b
    public l0.a f() {
        return l0.a.REMOTE;
    }

    h(t0.g gVar, int i7, b bVar) {
        this.f8944a = gVar;
        this.f8945b = i7;
        this.f8946c = bVar;
    }
}
