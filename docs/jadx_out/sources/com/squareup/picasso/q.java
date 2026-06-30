package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.widget.ImageView;
import androidx.core.internal.view.SupportMenu;
import com.squareup.picasso.a;
import java.io.File;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Handler f7007o = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static volatile q f7008p = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f7009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f7010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f7011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Context f7012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final com.squareup.picasso.g f7013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final a5.a f7014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final x f7015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Map f7016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Map f7017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ReferenceQueue f7018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Bitmap.Config f7019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    boolean f7020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    volatile boolean f7021m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f7022n;

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 3) {
                com.squareup.picasso.a aVar = (com.squareup.picasso.a) message.obj;
                if (aVar.g().f7021m) {
                    a0.t("Main", "canceled", aVar.f6898b.d(), "target got garbage collected");
                }
                aVar.f6897a.a(aVar.k());
                return;
            }
            int i8 = 0;
            if (i7 == 8) {
                List list = (List) message.obj;
                int size = list.size();
                while (i8 < size) {
                    com.squareup.picasso.c cVar = (com.squareup.picasso.c) list.get(i8);
                    cVar.f6922b.d(cVar);
                    i8++;
                }
                return;
            }
            if (i7 != 13) {
                throw new AssertionError("Unknown handler message received: " + message.what);
            }
            List list2 = (List) message.obj;
            int size2 = list2.size();
            while (i8 < size2) {
                com.squareup.picasso.a aVar2 = (com.squareup.picasso.a) list2.get(i8);
                aVar2.f6897a.n(aVar2);
                i8++;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f7023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private a5.c f7024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ExecutorService f7025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private a5.a f7026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private g f7027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f7028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Bitmap.Config f7029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f7030h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f7031i;

        public b(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.f7023a = context.getApplicationContext();
        }

        public q a() {
            Context context = this.f7023a;
            if (this.f7024b == null) {
                this.f7024b = new p(context);
            }
            if (this.f7026d == null) {
                this.f7026d = new j(context);
            }
            if (this.f7025c == null) {
                this.f7025c = new s();
            }
            if (this.f7027e == null) {
                this.f7027e = g.f7045a;
            }
            x xVar = new x(this.f7026d);
            return new q(context, new com.squareup.picasso.g(context, this.f7025c, q.f7007o, this.f7024b, this.f7026d, xVar), this.f7026d, null, this.f7027e, this.f7028f, xVar, this.f7029g, this.f7030h, this.f7031i);
        }

        public b b(Bitmap.Config config) {
            if (config == null) {
                throw new IllegalArgumentException("Bitmap config must not be null.");
            }
            this.f7029g = config;
            return this;
        }

        public b c(a5.c cVar) {
            if (cVar == null) {
                throw new IllegalArgumentException("Downloader must not be null.");
            }
            if (this.f7024b != null) {
                throw new IllegalStateException("Downloader already set.");
            }
            this.f7024b = cVar;
            return this;
        }

        public b d(ExecutorService executorService) {
            if (executorService == null) {
                throw new IllegalArgumentException("Executor service must not be null.");
            }
            if (this.f7025c != null) {
                throw new IllegalStateException("Executor service already set.");
            }
            this.f7025c = executorService;
            return this;
        }
    }

    private static class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ReferenceQueue f7032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Handler f7033b;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Exception f7034a;

            a(Exception exc) {
                this.f7034a = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new RuntimeException(this.f7034a);
            }
        }

        c(ReferenceQueue referenceQueue, Handler handler) {
            this.f7032a = referenceQueue;
            this.f7033b = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a.C0051a c0051a = (a.C0051a) this.f7032a.remove(1000L);
                    Message messageObtainMessage = this.f7033b.obtainMessage();
                    if (c0051a != null) {
                        messageObtainMessage.what = 3;
                        messageObtainMessage.obj = c0051a.f6909a;
                        this.f7033b.sendMessage(messageObtainMessage);
                    } else {
                        messageObtainMessage.recycle();
                    }
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e8) {
                    this.f7033b.post(new a(e8));
                    return;
                }
            }
        }
    }

    public interface d {
    }

    public enum e {
        MEMORY(-16711936),
        DISK(-16776961),
        NETWORK(SupportMenu.CATEGORY_MASK);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7040a;

        e(int i7) {
            this.f7040a = i7;
        }
    }

    public enum f {
        LOW,
        NORMAL,
        HIGH
    }

    public interface g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f7045a = new a();

        static class a implements g {
            a() {
            }

            @Override // com.squareup.picasso.q.g
            public t a(t tVar) {
                return tVar;
            }
        }

        t a(t tVar);
    }

    q(Context context, com.squareup.picasso.g gVar, a5.a aVar, d dVar, g gVar2, List list, x xVar, Bitmap.Config config, boolean z7, boolean z8) {
        this.f7012d = context;
        this.f7013e = gVar;
        this.f7014f = aVar;
        this.f7009a = gVar2;
        this.f7019k = config;
        ArrayList arrayList = new ArrayList((list != null ? list.size() : 0) + 7);
        arrayList.add(new w(context));
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.add(new com.squareup.picasso.d(context));
        arrayList.add(new l(context));
        arrayList.add(new com.squareup.picasso.e(context));
        arrayList.add(new com.squareup.picasso.b(context));
        arrayList.add(new h(context));
        arrayList.add(new o(gVar.f6954d, xVar));
        this.f7011c = Collections.unmodifiableList(arrayList);
        this.f7015g = xVar;
        this.f7016h = new WeakHashMap();
        this.f7017i = new WeakHashMap();
        this.f7020l = z7;
        this.f7021m = z8;
        ReferenceQueue referenceQueue = new ReferenceQueue();
        this.f7018j = referenceQueue;
        c cVar = new c(referenceQueue, f7007o);
        this.f7010b = cVar;
        cVar.start();
    }

    private void f(Bitmap bitmap, e eVar, com.squareup.picasso.a aVar, Exception exc) {
        if (aVar.l()) {
            return;
        }
        if (!aVar.m()) {
            this.f7016h.remove(aVar.k());
        }
        if (bitmap == null) {
            aVar.c(exc);
            if (this.f7021m) {
                a0.t("Main", "errored", aVar.f6898b.d(), exc.getMessage());
                return;
            }
            return;
        }
        if (eVar == null) {
            throw new AssertionError("LoadedFrom cannot be null.");
        }
        aVar.b(bitmap, eVar);
        if (this.f7021m) {
            a0.t("Main", "completed", aVar.f6898b.d(), "from " + eVar);
        }
    }

    public static q h() {
        if (f7008p == null) {
            synchronized (q.class) {
                try {
                    if (f7008p == null) {
                        Context context = PicassoProvider.f6896a;
                        if (context == null) {
                            throw new IllegalStateException("context == null");
                        }
                        f7008p = new b(context).a();
                    }
                } finally {
                }
            }
        }
        return f7008p;
    }

    void a(Object obj) {
        a0.c();
        com.squareup.picasso.a aVar = (com.squareup.picasso.a) this.f7016h.remove(obj);
        if (aVar != null) {
            aVar.a();
            this.f7013e.c(aVar);
        }
        if (obj instanceof ImageView) {
            com.squareup.picasso.f fVar = (com.squareup.picasso.f) this.f7017i.remove((ImageView) obj);
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    public void b(ImageView imageView) {
        if (imageView == null) {
            throw new IllegalArgumentException("view cannot be null.");
        }
        a(imageView);
    }

    public void c(y yVar) {
        if (yVar == null) {
            throw new IllegalArgumentException("target cannot be null.");
        }
        a(yVar);
    }

    void d(com.squareup.picasso.c cVar) {
        com.squareup.picasso.a aVarH = cVar.h();
        List listI = cVar.i();
        boolean z7 = (listI == null || listI.isEmpty()) ? false : true;
        if (aVarH != null || z7) {
            Uri uri = cVar.j().f7059d;
            Exception excK = cVar.k();
            Bitmap bitmapS = cVar.s();
            e eVarO = cVar.o();
            if (aVarH != null) {
                f(bitmapS, eVarO, aVarH, excK);
            }
            if (z7) {
                int size = listI.size();
                for (int i7 = 0; i7 < size; i7++) {
                    f(bitmapS, eVarO, (com.squareup.picasso.a) listI.get(i7), excK);
                }
            }
        }
    }

    void e(ImageView imageView, com.squareup.picasso.f fVar) {
        if (this.f7017i.containsKey(imageView)) {
            a(imageView);
        }
        this.f7017i.put(imageView, fVar);
    }

    void g(com.squareup.picasso.a aVar) {
        Object objK = aVar.k();
        if (objK != null && this.f7016h.get(objK) != aVar) {
            a(objK);
            this.f7016h.put(objK, aVar);
        }
        o(aVar);
    }

    List i() {
        return this.f7011c;
    }

    public u j(Uri uri) {
        return new u(this, uri, 0);
    }

    public u k(File file) {
        return file == null ? new u(this, null, 0) : j(Uri.fromFile(file));
    }

    public u l(String str) {
        if (str == null) {
            return new u(this, null, 0);
        }
        if (str.trim().length() != 0) {
            return j(Uri.parse(str));
        }
        throw new IllegalArgumentException("Path must not be empty.");
    }

    Bitmap m(String str) {
        Bitmap bitmap = this.f7014f.get(str);
        if (bitmap != null) {
            this.f7015g.d();
        } else {
            this.f7015g.e();
        }
        return bitmap;
    }

    void n(com.squareup.picasso.a aVar) {
        Bitmap bitmapM = m.a(aVar.f6901e) ? m(aVar.d()) : null;
        if (bitmapM == null) {
            g(aVar);
            if (this.f7021m) {
                a0.s("Main", "resumed", aVar.f6898b.d());
                return;
            }
            return;
        }
        e eVar = e.MEMORY;
        f(bitmapM, eVar, aVar, null);
        if (this.f7021m) {
            a0.t("Main", "completed", aVar.f6898b.d(), "from " + eVar);
        }
    }

    void o(com.squareup.picasso.a aVar) {
        this.f7013e.h(aVar);
    }

    t p(t tVar) {
        t tVarA = this.f7009a.a(tVar);
        if (tVarA != null) {
            return tVarA;
        }
        throw new IllegalStateException("Request transformer " + this.f7009a.getClass().getCanonicalName() + " returned null for " + tVar);
    }
}
