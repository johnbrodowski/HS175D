package t0;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import m0.b;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class f implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f10662a;

    public static class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f10663a;

        public a(d dVar) {
            this.f10663a = dVar;
        }

        @Override // t0.n
        public final m b(q qVar) {
            return new f(this.f10663a);
        }
    }

    public static class b extends a {

        class a implements d {
            a() {
            }

            @Override // t0.f.d
            public Class a() {
                return ParcelFileDescriptor.class;
            }

            @Override // t0.f.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // t0.f.d
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    public interface d {
        Class a();

        void b(Object obj);

        Object c(File file);
    }

    public static class e extends a {

        class a implements d {
            a() {
            }

            @Override // t0.f.d
            public Class a() {
                return InputStream.class;
            }

            @Override // t0.f.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // t0.f.d
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream c(File file) {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public f(d dVar) {
        this.f10662a = dVar;
    }

    @Override // t0.m
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m.a a(File file, int i7, int i8, l0.j jVar) {
        return new m.a(new i1.b(file), new c(file, this.f10662a));
    }

    @Override // t0.m
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(File file) {
        return true;
    }

    private static class c implements m0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f10664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f10665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f10666c;

        public c(File file, d dVar) {
            this.f10664a = file;
            this.f10665b = dVar;
        }

        @Override // m0.b
        public Class a() {
            return this.f10665b.a();
        }

        @Override // m0.b
        public void b() {
            Object obj = this.f10666c;
            if (obj != null) {
                try {
                    this.f10665b.b(obj);
                } catch (IOException unused) {
                }
            }
        }

        @Override // m0.b
        public void d(i0.g gVar, b.a aVar) {
            try {
                Object objC = this.f10665b.c(this.f10664a);
                this.f10666c = objC;
                aVar.e(objC);
            } catch (FileNotFoundException e8) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e8);
                }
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
