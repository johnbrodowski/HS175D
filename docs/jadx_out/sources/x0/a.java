package x0;

import java.nio.ByteBuffer;
import m0.c;

/* JADX INFO: loaded from: classes.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f12787a;

    /* JADX INFO: renamed from: x0.a$a, reason: collision with other inner class name */
    public static class C0166a implements c.a {
        @Override // m0.c.a
        public Class a() {
            return ByteBuffer.class;
        }

        @Override // m0.c.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f12787a = byteBuffer;
    }

    @Override // m0.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteBuffer a() {
        this.f12787a.position(0);
        return this.f12787a;
    }

    @Override // m0.c
    public void b() {
    }
}
