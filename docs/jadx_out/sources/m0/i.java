package m0;

import java.io.InputStream;
import m0.c;
import w0.o;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f8950a;

    public static final class a implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p0.b f8951a;

        public a(p0.b bVar) {
            this.f8951a = bVar;
        }

        @Override // m0.c.a
        public Class a() {
            return InputStream.class;
        }

        @Override // m0.c.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public c b(InputStream inputStream) {
            return new i(inputStream, this.f8951a);
        }
    }

    i(InputStream inputStream, p0.b bVar) {
        o oVar = new o(inputStream, bVar);
        this.f8950a = oVar;
        oVar.mark(5242880);
    }

    @Override // m0.c
    public void b() {
        this.f8950a.c();
    }

    @Override // m0.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InputStream a() {
        this.f8950a.reset();
        return this.f8950a;
    }
}
