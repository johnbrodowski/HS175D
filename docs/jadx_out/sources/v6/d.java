package v6;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12502a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f12503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f12504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f12505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f12506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f12507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f12508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Charset f12509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Charset f12510i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.j.d(charsetForName, "forName(\"UTF-8\")");
        f12503b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        kotlin.jvm.internal.j.d(charsetForName2, "forName(\"UTF-16\")");
        f12504c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        kotlin.jvm.internal.j.d(charsetForName3, "forName(\"UTF-16BE\")");
        f12505d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        kotlin.jvm.internal.j.d(charsetForName4, "forName(\"UTF-16LE\")");
        f12506e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.j.d(charsetForName5, "forName(\"US-ASCII\")");
        f12507f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.j.d(charsetForName6, "forName(\"ISO-8859-1\")");
        f12508g = charsetForName6;
    }

    private d() {
    }

    public final Charset a() {
        Charset charset = f12510i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        kotlin.jvm.internal.j.d(charsetForName, "forName(\"UTF-32BE\")");
        f12510i = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = f12509h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        kotlin.jvm.internal.j.d(charsetForName, "forName(\"UTF-32LE\")");
        f12509h = charsetForName;
        return charsetForName;
    }
}
