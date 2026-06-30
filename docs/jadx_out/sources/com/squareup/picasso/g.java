package com.squareup.picasso;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.squareup.picasso.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f6951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Context f6952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ExecutorService f6953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final a5.c f6954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map f6955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map f6956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map f6957g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Set f6958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Handler f6959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Handler f6960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final a5.a f6961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final x f6962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final List f6963m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final c f6964n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final boolean f6965o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f6966p;

    private static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f6967a;

        /* JADX INFO: renamed from: com.squareup.picasso.g$a$a, reason: collision with other inner class name */
        class RunnableC0053a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Message f6968a;

            RunnableC0053a(Message message) {
                this.f6968a = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unknown handler message received: " + this.f6968a.what);
            }
        }

        a(Looper looper, g gVar) {
            super(looper);
            this.f6967a = gVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    this.f6967a.v((com.squareup.picasso.a) message.obj);
                    break;
                case 2:
                    this.f6967a.o((com.squareup.picasso.a) message.obj);
                    break;
                case 3:
                case 8:
                default:
                    q.f7007o.post(new RunnableC0053a(message));
                    break;
                case 4:
                    this.f6967a.p((com.squareup.picasso.c) message.obj);
                    break;
                case 5:
                    this.f6967a.u((com.squareup.picasso.c) message.obj);
                    break;
                case 6:
                    this.f6967a.q((com.squareup.picasso.c) message.obj, false);
                    break;
                case 7:
                    this.f6967a.n();
                    break;
                case 9:
                    this.f6967a.r((NetworkInfo) message.obj);
                    break;
                case 10:
                    this.f6967a.m(message.arg1 == 1);
                    break;
                case 11:
                    this.f6967a.s(message.obj);
                    break;
                case 12:
                    this.f6967a.t(message.obj);
                    break;
            }
        }
    }

    static class b extends HandlerThread {
        b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    static class c extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f6970a;

        c(g gVar) {
            this.f6970a = gVar;
        }

        void a() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.f6970a.f6965o) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.f6970a.f6952b.registerReceiver(this, intentFilter);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                if (intent.hasExtra("state")) {
                    this.f6970a.b(intent.getBooleanExtra("state", false));
                }
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                this.f6970a.f(((ConnectivityManager) a0.n(context, "connectivity")).getActiveNetworkInfo());
            }
        }
    }

    g(Context context, ExecutorService executorService, Handler handler, a5.c cVar, a5.a aVar, x xVar) {
        b bVar = new b();
        this.f6951a = bVar;
        bVar.start();
        a0.h(bVar.getLooper());
        this.f6952b = context;
        this.f6953c = executorService;
        this.f6955e = new LinkedHashMap();
        this.f6956f = new WeakHashMap();
        this.f6957g = new WeakHashMap();
        this.f6958h = new LinkedHashSet();
        this.f6959i = new a(bVar.getLooper(), this);
        this.f6954d = cVar;
        this.f6960j = handler;
        this.f6961k = aVar;
        this.f6962l = xVar;
        this.f6963m = new ArrayList(4);
        this.f6966p = a0.p(context);
        this.f6965o = a0.o(context, "android.permission.ACCESS_NETWORK_STATE");
        c cVar2 = new c(this);
        this.f6964n = cVar2;
        cVar2.a();
    }

    private void a(com.squareup.picasso.c cVar) {
        if (cVar.u()) {
            return;
        }
        Bitmap bitmap = cVar.f6933m;
        if (bitmap != null) {
            bitmap.prepareToDraw();
        }
        this.f6963m.add(cVar);
        if (this.f6959i.hasMessages(7)) {
            return;
        }
        this.f6959i.sendEmptyMessageDelayed(7, 200L);
    }

    private void i() {
        if (this.f6956f.isEmpty()) {
            return;
        }
        Iterator it = this.f6956f.values().iterator();
        while (it.hasNext()) {
            com.squareup.picasso.a aVar = (com.squareup.picasso.a) it.next();
            it.remove();
            if (aVar.g().f7021m) {
                a0.s("Dispatcher", "replaying", aVar.i().d());
            }
            w(aVar, false);
        }
    }

    private void j(List list) {
        if (list == null || list.isEmpty() || !((com.squareup.picasso.c) list.get(0)).q().f7021m) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.squareup.picasso.c cVar = (com.squareup.picasso.c) it.next();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(a0.j(cVar));
        }
        a0.s("Dispatcher", "delivered", sb.toString());
    }

    private void k(com.squareup.picasso.a aVar) {
        Object objK = aVar.k();
        if (objK != null) {
            aVar.f6907k = true;
            this.f6956f.put(objK, aVar);
        }
    }

    private void l(com.squareup.picasso.c cVar) {
        com.squareup.picasso.a aVarH = cVar.h();
        if (aVarH != null) {
            k(aVarH);
        }
        List listI = cVar.i();
        if (listI != null) {
            int size = listI.size();
            for (int i7 = 0; i7 < size; i7++) {
                k((com.squareup.picasso.a) listI.get(i7));
            }
        }
    }

    void b(boolean z7) {
        Handler handler = this.f6959i;
        handler.sendMessage(handler.obtainMessage(10, z7 ? 1 : 0, 0));
    }

    void c(com.squareup.picasso.a aVar) {
        Handler handler = this.f6959i;
        handler.sendMessage(handler.obtainMessage(2, aVar));
    }

    void d(com.squareup.picasso.c cVar) {
        Handler handler = this.f6959i;
        handler.sendMessage(handler.obtainMessage(4, cVar));
    }

    void e(com.squareup.picasso.c cVar) {
        Handler handler = this.f6959i;
        handler.sendMessage(handler.obtainMessage(6, cVar));
    }

    void f(NetworkInfo networkInfo) {
        Handler handler = this.f6959i;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    void g(com.squareup.picasso.c cVar) {
        Handler handler = this.f6959i;
        handler.sendMessageDelayed(handler.obtainMessage(5, cVar), 500L);
    }

    void h(com.squareup.picasso.a aVar) {
        Handler handler = this.f6959i;
        handler.sendMessage(handler.obtainMessage(1, aVar));
    }

    void m(boolean z7) {
        this.f6966p = z7;
    }

    void n() {
        ArrayList arrayList = new ArrayList(this.f6963m);
        this.f6963m.clear();
        Handler handler = this.f6960j;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        j(arrayList);
    }

    void o(com.squareup.picasso.a aVar) {
        String strD = aVar.d();
        com.squareup.picasso.c cVar = (com.squareup.picasso.c) this.f6955e.get(strD);
        if (cVar != null) {
            cVar.f(aVar);
            if (cVar.c()) {
                this.f6955e.remove(strD);
                if (aVar.g().f7021m) {
                    a0.s("Dispatcher", "canceled", aVar.i().d());
                }
            }
        }
        if (this.f6958h.contains(aVar.j())) {
            this.f6957g.remove(aVar.k());
            if (aVar.g().f7021m) {
                a0.t("Dispatcher", "canceled", aVar.i().d(), "because paused request got canceled");
            }
        }
        com.squareup.picasso.a aVar2 = (com.squareup.picasso.a) this.f6956f.remove(aVar.k());
        if (aVar2 == null || !aVar2.g().f7021m) {
            return;
        }
        a0.t("Dispatcher", "canceled", aVar2.i().d(), "from replaying");
    }

    void p(com.squareup.picasso.c cVar) {
        if (m.b(cVar.p())) {
            this.f6961k.b(cVar.n(), cVar.s());
        }
        this.f6955e.remove(cVar.n());
        a(cVar);
        if (cVar.q().f7021m) {
            a0.t("Dispatcher", "batched", a0.j(cVar), "for completion");
        }
    }

    void q(com.squareup.picasso.c cVar, boolean z7) {
        if (cVar.q().f7021m) {
            String strJ = a0.j(cVar);
            StringBuilder sb = new StringBuilder();
            sb.append("for error");
            sb.append(z7 ? " (will replay)" : "");
            a0.t("Dispatcher", "batched", strJ, sb.toString());
        }
        this.f6955e.remove(cVar.n());
        a(cVar);
    }

    void r(NetworkInfo networkInfo) {
        ExecutorService executorService = this.f6953c;
        if (executorService instanceof s) {
            ((s) executorService).a(networkInfo);
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return;
        }
        i();
    }

    void s(Object obj) {
        if (this.f6958h.add(obj)) {
            Iterator it = this.f6955e.values().iterator();
            while (it.hasNext()) {
                com.squareup.picasso.c cVar = (com.squareup.picasso.c) it.next();
                boolean z7 = cVar.q().f7021m;
                com.squareup.picasso.a aVarH = cVar.h();
                List listI = cVar.i();
                boolean z8 = (listI == null || listI.isEmpty()) ? false : true;
                if (aVarH != null || z8) {
                    if (aVarH != null && aVarH.j().equals(obj)) {
                        cVar.f(aVarH);
                        this.f6957g.put(aVarH.k(), aVarH);
                        if (z7) {
                            a0.t("Dispatcher", "paused", aVarH.f6898b.d(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z8) {
                        for (int size = listI.size() - 1; size >= 0; size--) {
                            com.squareup.picasso.a aVar = (com.squareup.picasso.a) listI.get(size);
                            if (aVar.j().equals(obj)) {
                                cVar.f(aVar);
                                this.f6957g.put(aVar.k(), aVar);
                                if (z7) {
                                    a0.t("Dispatcher", "paused", aVar.f6898b.d(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (cVar.c()) {
                        it.remove();
                        if (z7) {
                            a0.t("Dispatcher", "canceled", a0.j(cVar), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    void t(Object obj) {
        if (this.f6958h.remove(obj)) {
            Iterator it = this.f6957g.values().iterator();
            ArrayList arrayList = null;
            while (it.hasNext()) {
                com.squareup.picasso.a aVar = (com.squareup.picasso.a) it.next();
                if (aVar.j().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(aVar);
                    it.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.f6960j;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    void u(com.squareup.picasso.c cVar) {
        if (cVar.u()) {
            return;
        }
        boolean z7 = false;
        if (this.f6953c.isShutdown()) {
            q(cVar, false);
            return;
        }
        if (cVar.w(this.f6966p, this.f6965o ? ((ConnectivityManager) a0.n(this.f6952b, "connectivity")).getActiveNetworkInfo() : null)) {
            if (cVar.q().f7021m) {
                a0.s("Dispatcher", "retrying", a0.j(cVar));
            }
            if (cVar.k() instanceof o.a) {
                cVar.f6929i |= n.NO_CACHE.f6999a;
            }
            cVar.f6934n = this.f6953c.submit(cVar);
            return;
        }
        if (this.f6965o && cVar.x()) {
            z7 = true;
        }
        q(cVar, z7);
        if (z7) {
            l(cVar);
        }
    }

    void v(com.squareup.picasso.a aVar) {
        w(aVar, true);
    }

    void w(com.squareup.picasso.a aVar, boolean z7) {
        if (this.f6958h.contains(aVar.j())) {
            this.f6957g.put(aVar.k(), aVar);
            if (aVar.g().f7021m) {
                a0.t("Dispatcher", "paused", aVar.f6898b.d(), "because tag '" + aVar.j() + "' is paused");
                return;
            }
            return;
        }
        com.squareup.picasso.c cVar = (com.squareup.picasso.c) this.f6955e.get(aVar.d());
        if (cVar != null) {
            cVar.b(aVar);
            return;
        }
        if (this.f6953c.isShutdown()) {
            if (aVar.g().f7021m) {
                a0.t("Dispatcher", "ignored", aVar.f6898b.d(), "because shut down");
                return;
            }
            return;
        }
        com.squareup.picasso.c cVarG = com.squareup.picasso.c.g(aVar.g(), this, this.f6961k, this.f6962l, aVar);
        cVarG.f6934n = this.f6953c.submit(cVarG);
        this.f6955e.put(aVar.d(), cVarG);
        if (z7) {
            this.f6956f.remove(aVar.k());
        }
        if (aVar.g().f7021m) {
            a0.s("Dispatcher", "enqueued", aVar.f6898b.d());
        }
    }
}
