package t0;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import m0.b;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class d implements m {

    public static class b implements n {
        @Override // t0.n
        public m b(q qVar) {
            return new d();
        }
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(File file, int i7, int i8, l0.j jVar) {
        return new m.a(new i1.b(file), new a(file));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(File file) {
        return true;
    }

    private static class a implements m0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f10655a;

        public a(File file) {
            this.f10655a = file;
        }

        @Override // m0.b
        public Class a() {
            return ByteBuffer.class;
        }

        @Override // m0.b
        public void d(i0.g gVar, b.a aVar) {
            try {
                aVar.e(j1.a.a(this.f10655a));
            } catch (IOException e8) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e8);
                }
                aVar.c(e8);
            }
        }

        @Override // m0.b
        public l0.a f() {
            return l0.a.LOCAL;
        }

        @Override // m0.b
        public void b() {
        }

        @Override // m0.b
        public void cancel() {
        }
    }
}
