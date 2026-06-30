package t4;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r4.c f10972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t3.c f10973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f10974c;

        a(r4.c cVar, t3.c cVar2, int i7) {
            this.f10972a = cVar;
            this.f10973b = cVar2;
            this.f10974c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10972a.g(m.e(this.f10973b, this.f10974c));
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f10975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ r4.c f10976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t3.c f10977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10978d;

        b(int i7, r4.c cVar, t3.c cVar2, int i8) {
            this.f10975a = i7;
            this.f10976b = cVar;
            this.f10977c = cVar2;
            this.f10978d = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i7 = this.f10975a;
            if (i7 > 0) {
                try {
                    Thread.sleep(i7);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
            this.f10976b.g(m.e(this.f10977c, this.f10978d));
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r4.c f10979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t3.c f10980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f10981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f10982d;

        c(r4.c cVar, t3.c cVar2, String str, int i7) {
            this.f10979a = cVar;
            this.f10980b = cVar2;
            this.f10981c = str;
            this.f10982d = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f10979a.g(m.k(this.f10980b, this.f10981c, this.f10982d));
        }
    }

    public static void a(r4.c cVar, t3.c cVar2, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new a(cVar, cVar2, i7)));
    }

    public static void b(r4.c cVar, t3.c cVar2, int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new b(i8, cVar, cVar2, i7)));
    }

    public static void c(r4.c cVar, t3.c cVar2, String str, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new c(cVar, cVar2, str, i7)));
    }
}
