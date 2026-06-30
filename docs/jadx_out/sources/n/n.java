package n;

import n.j;

/* JADX INFO: loaded from: classes.dex */
public interface n {

    public static class a {
        public static n a(m.a aVar, j.c cVar, boolean z7) {
            if (aVar == null) {
                return null;
            }
            return aVar.g().endsWith(".cim") ? new y.a(aVar, k.a(aVar), cVar, z7) : aVar.g().endsWith(".etc1") ? new com.badlogic.gdx.graphics.glutils.a(aVar, z7) : (aVar.g().endsWith(".ktx") || aVar.g().endsWith(".zktx")) ? new com.badlogic.gdx.graphics.glutils.b(aVar, z7) : new y.a(aVar, new j(aVar), cVar, z7);
        }
    }

    public enum b {
        Pixmap,
        Custom
    }

    int a();

    boolean b();

    b c();

    boolean d();

    boolean f();

    void g(int i7);

    int getHeight();

    j h();

    boolean i();

    j.c j();

    void prepare();
}
