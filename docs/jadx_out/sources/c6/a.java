package c6;

import i5.h;
import i5.i;
import i5.l;
import i5.r;
import i5.s;
import i5.t;
import i5.u;
import java.util.concurrent.Callable;
import m5.d;
import n5.c;
import n5.f;
import n5.n;
import p5.b;
import z5.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile f f500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile n f501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile n f502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static volatile n f503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static volatile n f504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static volatile n f505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static volatile n f506g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static volatile n f507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static volatile n f508i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static volatile n f509j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static volatile n f510k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static volatile n f511l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static volatile n f512m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static volatile n f513n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static volatile c f514o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static volatile c f515p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static volatile c f516q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static volatile c f517r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static volatile c f518s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static volatile boolean f519t;

    static void A(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    static Object a(c cVar, Object obj, Object obj2) {
        try {
            return cVar.apply(obj, obj2);
        } catch (Throwable th) {
            throw j.c(th);
        }
    }

    static Object b(n nVar, Object obj) {
        try {
            return nVar.apply(obj);
        } catch (Throwable th) {
            throw j.c(th);
        }
    }

    static s c(n nVar, Callable callable) {
        return (s) b.e(b(nVar, callable), "Scheduler Callable result can't be null");
    }

    static s d(Callable callable) {
        try {
            return (s) b.e(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw j.c(th);
        }
    }

    public static s e(Callable callable) {
        b.e(callable, "Scheduler Callable can't be null");
        n nVar = f502c;
        return nVar == null ? d(callable) : c(nVar, callable);
    }

    public static s f(Callable callable) {
        b.e(callable, "Scheduler Callable can't be null");
        n nVar = f504e;
        return nVar == null ? d(callable) : c(nVar, callable);
    }

    public static s g(Callable callable) {
        b.e(callable, "Scheduler Callable can't be null");
        n nVar = f505f;
        return nVar == null ? d(callable) : c(nVar, callable);
    }

    public static s h(Callable callable) {
        b.e(callable, "Scheduler Callable can't be null");
        n nVar = f503d;
        return nVar == null ? d(callable) : c(nVar, callable);
    }

    static boolean i(Throwable th) {
        return (th instanceof d) || (th instanceof m5.c) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof m5.a);
    }

    public static boolean j() {
        return f519t;
    }

    public static a6.a k(a6.a aVar) {
        n nVar = f510k;
        return nVar != null ? (a6.a) b(nVar, aVar) : aVar;
    }

    public static i5.b l(i5.b bVar) {
        n nVar = f513n;
        return nVar != null ? (i5.b) b(nVar, bVar) : bVar;
    }

    public static i5.f m(i5.f fVar) {
        n nVar = f508i;
        return nVar != null ? (i5.f) b(nVar, fVar) : fVar;
    }

    public static h n(h hVar) {
        n nVar = f511l;
        return nVar != null ? (h) b(nVar, hVar) : hVar;
    }

    public static l o(l lVar) {
        n nVar = f509j;
        return nVar != null ? (l) b(nVar, lVar) : lVar;
    }

    public static t p(t tVar) {
        n nVar = f512m;
        return nVar != null ? (t) b(nVar, tVar) : tVar;
    }

    public static boolean q() {
        return false;
    }

    public static s r(s sVar) {
        n nVar = f506g;
        return nVar == null ? sVar : (s) b(nVar, sVar);
    }

    public static void s(Throwable th) {
        f fVar = f500a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!i(th)) {
            th = new m5.f(th);
        }
        if (fVar != null) {
            try {
                fVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                A(th2);
            }
        }
        th.printStackTrace();
        A(th);
    }

    public static s t(s sVar) {
        n nVar = f507h;
        return nVar == null ? sVar : (s) b(nVar, sVar);
    }

    public static Runnable u(Runnable runnable) {
        n nVar = f501b;
        return nVar == null ? runnable : (Runnable) b(nVar, runnable);
    }

    public static b7.b v(i5.f fVar, b7.b bVar) {
        c cVar = f514o;
        return cVar != null ? (b7.b) a(cVar, fVar, bVar) : bVar;
    }

    public static i5.c w(i5.b bVar, i5.c cVar) {
        c cVar2 = f518s;
        return cVar2 != null ? (i5.c) a(cVar2, bVar, cVar) : cVar;
    }

    public static i x(h hVar, i iVar) {
        c cVar = f515p;
        return cVar != null ? (i) a(cVar, hVar, iVar) : iVar;
    }

    public static r y(l lVar, r rVar) {
        c cVar = f516q;
        return cVar != null ? (r) a(cVar, lVar, rVar) : rVar;
    }

    public static u z(t tVar, u uVar) {
        c cVar = f517r;
        return cVar != null ? (u) a(cVar, tVar, uVar) : uVar;
    }
}
