package t0;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import m0.b;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0136b f10650a;

    public static class a implements n {

        /* JADX INFO: renamed from: t0.b$a$a, reason: collision with other inner class name */
        class C0135a implements InterfaceC0136b {
            C0135a() {
            }

            @Override // t0.b.InterfaceC0136b
            public Class a() {
                return ByteBuffer.class;
            }

            @Override // t0.b.InterfaceC0136b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // t0.n
        public m b(q qVar) {
            return new b(new C0135a());
        }
    }

    /* JADX INFO: renamed from: t0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0136b {
        Class a();

        Object b(byte[] bArr);
    }

    public static class d implements n {

        class a implements InterfaceC0136b {
            a() {
            }

            @Override // t0.b.InterfaceC0136b
            public Class a() {
                return InputStream.class;
            }

            @Override // t0.b.InterfaceC0136b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // t0.n
        public m b(q qVar) {
            return new b(new a());
        }
    }

    public b(InterfaceC0136b interfaceC0136b) {
        this.f10650a = interfaceC0136b;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(byte[] bArr, int i7, int i8, l0.j jVar) {
        return new m.a(i1.a.c(), new c(bArr, this.f10650a));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(byte[] bArr) {
        return true;
    }

    private static class c implements m0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f10652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC0136b f10653b;

        public c(byte[] bArr, InterfaceC0136b interfaceC0136b) {
            this.f10652a = bArr;
            this.f10653b = interfaceC0136b;
        }

        @Override // m0.b
        public Class a() {
            return this.f10653b.a();
        }

        @Override // m0.b
        public void d(i0.g gVar, b.a aVar) {
            aVar.e(this.f10653b.b(this.f10652a));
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
