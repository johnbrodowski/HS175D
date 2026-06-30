package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes.dex */
public class u {
    public t6.c a(Class cls) {
        return new e(cls);
    }

    public t6.d b(Class cls, String str) {
        return new o(cls, str);
    }

    public String d(h hVar) {
        String string = hVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String e(k kVar) {
        return d(kVar);
    }

    public t6.f c(l lVar) {
        return lVar;
    }
}
