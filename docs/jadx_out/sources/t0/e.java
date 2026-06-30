package t0;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import m0.b;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public final class e implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10656a;

    public interface a {
        Class a();

        void b(Object obj);

        Object c(String str);
    }

    public static final class c implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f10660a = new a();

        class a implements a {
            a() {
            }

            @Override // t0.e.a
            public Class a() {
                return InputStream.class;
            }

            @Override // t0.e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // t0.e.a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // t0.n
        public final m b(q qVar) {
            return new e(this.f10660a);
        }
    }

    public e(a aVar) {
        this.f10656a = aVar;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(String str, int i7, int i8, l0.j jVar) {
        return new m.a(new i1.b(str), new b(str, this.f10656a));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(String str) {
        return str.startsWith("data:image");
    }

    private static final class b implements m0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a f10658b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f10659c;

        public b(String str, a aVar) {
            this.f10657a = str;
            this.f10658b = aVar;
        }

        @Override // m0.b
        public Class a() {
            return this.f10658b.a();
        }

        @Override // m0.b
        public void b() {
            try {
                this.f10658b.b(this.f10659c);
            } catch (IOException unused) {
            }
        }

        @Override // m0.b
        public void d(i0.g gVar, b.a aVar) {
            try {
                Object objC = this.f10658b.c(this.f10657a);
                this.f10659c = objC;
                aVar.e(objC);
            } catch (IllegalArgumentException e8) {
                aVar.c(e8);
            }
        }

        @Override // m0.b
        public l0.a f() {
            return l0.a.LOCAL;
        }

        @Override // m0.b
        public void cancel() {
        }
    }
}
