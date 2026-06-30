package zendesk.belvedere;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f13493a = new a();

    static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f13494a = false;

        a() {
        }

        @Override // zendesk.belvedere.p.b
        public void a(String str, String str2) {
            if (this.f13494a) {
                Log.w(str, str2);
            }
        }

        @Override // zendesk.belvedere.p.b
        public void b(String str, String str2) {
            if (this.f13494a) {
                Log.e(str, str2);
            }
        }

        @Override // zendesk.belvedere.p.b
        public void c(boolean z7) {
            this.f13494a = z7;
        }

        @Override // zendesk.belvedere.p.b
        public void d(String str, String str2, Throwable th) {
            if (this.f13494a) {
                Log.e(str, str2, th);
            }
        }

        @Override // zendesk.belvedere.p.b
        public void e(String str, String str2) {
            if (this.f13494a) {
                Log.d(str, str2);
            }
        }
    }

    public interface b {
        void a(String str, String str2);

        void b(String str, String str2);

        void c(boolean z7);

        void d(String str, String str2, Throwable th);

        void e(String str, String str2);
    }

    static void a(String str, String str2) {
        f13493a.e(str, str2);
    }

    static void b(String str, String str2) {
        f13493a.b(str, str2);
    }

    static void c(String str, String str2, Throwable th) {
        f13493a.d(str, str2, th);
    }

    static void d(b bVar) {
        f13493a = bVar;
    }

    static void e(String str, String str2) {
        f13493a.a(str, str2);
    }
}
