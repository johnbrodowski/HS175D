package y;

import f.a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f13070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f13071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f13072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f13073g = "GLVersion";

    public enum a {
        OpenGL,
        GLES,
        WebGL,
        NONE
    }

    public c(a.EnumC0068a enumC0068a, String str, String str2, String str3) {
        if (enumC0068a == a.EnumC0068a.Android || enumC0068a == a.EnumC0068a.iOS) {
            this.f13072f = a.GLES;
        } else if (enumC0068a == a.EnumC0068a.Desktop || enumC0068a == a.EnumC0068a.Applet) {
            this.f13072f = a.OpenGL;
        } else if (enumC0068a == a.EnumC0068a.WebGL) {
            this.f13072f = a.WebGL;
        } else {
            this.f13072f = a.NONE;
        }
        a aVar = this.f13072f;
        if (aVar == a.GLES) {
            a("OpenGL ES (\\d(\\.\\d){0,2})", str);
        } else if (aVar == a.WebGL) {
            a("WebGL (\\d(\\.\\d){0,2})", str);
        } else if (aVar == a.OpenGL) {
            a("(\\d(\\.\\d){0,2})", str);
        } else {
            this.f13067a = -1;
            this.f13068b = -1;
            this.f13069c = -1;
            str2 = "";
            str3 = "";
        }
        this.f13070d = str2;
        this.f13071e = str3;
    }

    private void a(String str, String str2) {
        Matcher matcher = Pattern.compile(str).matcher(str2);
        if (matcher.find()) {
            String[] strArrSplit = matcher.group(1).split("\\.");
            this.f13067a = c(strArrSplit[0], 2);
            this.f13068b = strArrSplit.length < 2 ? 0 : c(strArrSplit[1], 0);
            this.f13069c = strArrSplit.length >= 3 ? c(strArrSplit[2], 0) : 0;
            return;
        }
        f.f.f7817a.e("GLVersion", "Invalid version string: " + str2);
        this.f13067a = 2;
        this.f13068b = 0;
        this.f13069c = 0;
    }

    private int c(String str, int i7) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            f.f.f7817a.f("LibGDX GL", "Error parsing number: " + str + ", assuming: " + i7);
            return i7;
        }
    }

    public int b() {
        return this.f13067a;
    }
}
