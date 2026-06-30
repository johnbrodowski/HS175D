package f;

/* JADX INFO: loaded from: classes.dex */
public interface e {

    public enum a {
        Classpath,
        Internal,
        External,
        Absolute,
        Local
    }

    m.a a(String str);

    m.a b(String str);

    String c();

    m.a d(String str, a aVar);

    String e();
}
