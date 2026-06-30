package w0;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import o0.s;
import w0.l;

/* JADX INFO: loaded from: classes.dex */
public class p implements l0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f12591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0.b f12592b;

    static class a implements l.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o f12593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final j1.c f12594b;

        public a(o oVar, j1.c cVar) {
            this.f12593a = oVar;
            this.f12594b = cVar;
        }

        @Override // w0.l.b
        public void a(p0.d dVar, Bitmap bitmap) throws IOException {
            IOException iOExceptionA = this.f12594b.a();
            if (iOExceptionA != null) {
                if (bitmap == null) {
                    throw iOExceptionA;
                }
                dVar.d(bitmap);
                throw iOExceptionA;
            }
        }

        @Override // w0.l.b
        public void b() {
            this.f12593a.b();
        }
    }

    public p(l lVar, p0.b bVar) {
        this.f12591a = lVar;
        this.f12592b = bVar;
    }

    @Override // l0.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s a(InputStream inputStream, int i7, int i8, l0.j jVar) {
        boolean z7;
        o oVar;
        if (inputStream instanceof o) {
            oVar = (o) inputStream;
            z7 = false;
        } else {
            z7 = true;
            oVar = new o(inputStream, this.f12592b);
        }
        j1.c cVarB = j1.c.b(oVar);
        try {
            return this.f12591a.c(new j1.f(cVarB), i7, i8, jVar, new a(oVar, cVarB));
        } finally {
            cVarB.c();
            if (z7) {
                oVar.c();
            }
        }
    }

    @Override // l0.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(InputStream inputStream, l0.j jVar) {
        return this.f12591a.k(inputStream);
    }
}
