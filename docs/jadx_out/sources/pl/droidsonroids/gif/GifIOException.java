package pl.droidsonroids.gif;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class GifIOException extends IOException {
    private static final long serialVersionUID = 13038402904505L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10117b;

    GifIOException(int i7, String str) {
        this.f10116a = c.a(i7);
        this.f10117b = str;
    }

    static GifIOException a(int i7) {
        if (i7 == c.NO_ERROR.f10183b) {
            return null;
        }
        return new GifIOException(i7, null);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.f10117b == null) {
            return this.f10116a.b();
        }
        return this.f10116a.b() + ": " + this.f10117b;
    }
}
