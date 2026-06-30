package t1;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import x1.i;

/* JADX INFO: loaded from: classes.dex */
public class b implements Handler.Callback {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Status f10738m = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Status f10739n = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f10740o = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static b f10741p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f10745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.common.a f10746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u1.d f10747f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Handler f10753l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f10742a = 5000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10743b = 120000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10744c = 10000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f10748g = new AtomicInteger(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f10749h = new AtomicInteger(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f10750i = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Set f10751j = new ArraySet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Set f10752k = new ArraySet();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue f10754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f10755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f10756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f10757d;

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(C0139b c0139b) {
            if (this.f10756c.contains(c0139b) && !this.f10755b) {
                throw null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h(C0139b c0139b) {
            Feature[] featureArrB;
            if (this.f10756c.remove(c0139b)) {
                this.f10757d.f10753l.removeMessages(15, c0139b);
                this.f10757d.f10753l.removeMessages(16, c0139b);
                Feature feature = c0139b.f10758a;
                ArrayList arrayList = new ArrayList(this.f10754a.size());
                for (e eVar : this.f10754a) {
                    if ((eVar instanceof g) && (featureArrB = ((g) eVar).b(this)) != null && x1.a.a(featureArrB, feature)) {
                        arrayList.add(eVar);
                    }
                }
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    e eVar2 = (e) obj;
                    this.f10754a.remove(eVar2);
                    eVar2.a(new s1.d(feature));
                }
            }
        }

        public abstract void a();

        public abstract int b();

        public abstract void c();

        public abstract void f();

        public abstract void i();

        public abstract void j();

        public abstract boolean k();

        public abstract void l(Status status);
    }

    /* JADX INFO: renamed from: t1.b$b, reason: collision with other inner class name */
    private static class C0139b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Feature f10758a;

        static /* synthetic */ h a(C0139b c0139b) {
            c0139b.getClass();
            return null;
        }
    }

    private b(Context context, Looper looper, com.google.android.gms.common.a aVar) {
        this.f10745d = context;
        b2.d dVar = new b2.d(looper, this);
        this.f10753l = dVar;
        this.f10746e = aVar;
        this.f10747f = new u1.d(aVar);
        dVar.sendMessage(dVar.obtainMessage(6));
    }

    public static b c(Context context) {
        b bVar;
        synchronized (f10740o) {
            try {
                if (f10741p == null) {
                    HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
                    handlerThread.start();
                    f10741p = new b(context.getApplicationContext(), handlerThread.getLooper(), com.google.android.gms.common.a.k());
                }
                bVar = f10741p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    private final void d(s1.c cVar) {
        throw null;
    }

    public final void b(ConnectionResult connectionResult, int i7) {
        if (e(connectionResult, i7)) {
            return;
        }
        Handler handler = this.f10753l;
        handler.sendMessage(handler.obtainMessage(5, i7, 0, connectionResult));
    }

    final boolean e(ConnectionResult connectionResult, int i7) {
        return this.f10746e.r(this.f10745d, connectionResult, i7);
    }

    public final void f() {
        Handler handler = this.f10753l;
        handler.sendMessage(handler.obtainMessage(3));
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i7 = message.what;
        switch (i7) {
            case 1:
                this.f10744c = ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f10753l.removeMessages(12);
                Iterator it = this.f10750i.keySet().iterator();
                while (it.hasNext()) {
                    h.c.a(it.next());
                    Handler handler = this.f10753l;
                    handler.sendMessageDelayed(handler.obtainMessage(12, null), this.f10744c);
                }
                return true;
            case 2:
                h.c.a(message.obj);
                throw null;
            case 3:
                for (a aVar : this.f10750i.values()) {
                    aVar.j();
                    aVar.a();
                }
                return true;
            case 4:
            case 8:
            case 13:
                h.c.a(message.obj);
                throw null;
            case 5:
                int i8 = message.arg1;
                Iterator it2 = this.f10750i.values().iterator();
                while (it2.hasNext() && ((a) it2.next()).b() != i8) {
                }
                StringBuilder sb = new StringBuilder(76);
                sb.append("Could not find API instance ");
                sb.append(i8);
                sb.append(" while trying to fail enqueued calls.");
                Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                return true;
            case 6:
                if (i.a() && (this.f10745d.getApplicationContext() instanceof Application)) {
                    t1.a.c((Application) this.f10745d.getApplicationContext());
                    t1.a.b().a(new f(this));
                    if (!t1.a.b().e(true)) {
                        this.f10744c = 300000L;
                    }
                }
                return true;
            case 7:
                h.c.a(message.obj);
                d(null);
                return true;
            case 9:
                if (this.f10750i.containsKey(message.obj)) {
                    ((a) this.f10750i.get(message.obj)).c();
                }
                return true;
            case 10:
                Iterator it3 = this.f10752k.iterator();
                while (it3.hasNext()) {
                    h.c.a(it3.next());
                    ((a) this.f10750i.remove(null)).i();
                }
                this.f10752k.clear();
                return true;
            case 11:
                if (this.f10750i.containsKey(message.obj)) {
                    ((a) this.f10750i.get(message.obj)).f();
                }
                return true;
            case 12:
                if (this.f10750i.containsKey(message.obj)) {
                    ((a) this.f10750i.get(message.obj)).k();
                }
                return true;
            case 14:
                h.c.a(message.obj);
                throw null;
            case 15:
                C0139b c0139b = (C0139b) message.obj;
                Map map = this.f10750i;
                C0139b.a(c0139b);
                if (map.containsKey(null)) {
                    Map map2 = this.f10750i;
                    C0139b.a(c0139b);
                    ((a) map2.get(null)).e(c0139b);
                }
                return true;
            case 16:
                C0139b c0139b2 = (C0139b) message.obj;
                Map map3 = this.f10750i;
                C0139b.a(c0139b2);
                if (map3.containsKey(null)) {
                    Map map4 = this.f10750i;
                    C0139b.a(c0139b2);
                    ((a) map4.get(null)).h(c0139b2);
                }
                return true;
            default:
                StringBuilder sb2 = new StringBuilder(31);
                sb2.append("Unknown message id: ");
                sb2.append(i7);
                Log.w("GoogleApiManager", sb2.toString());
                return false;
        }
    }
}
