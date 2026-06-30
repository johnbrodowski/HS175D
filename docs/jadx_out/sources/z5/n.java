package z5;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public enum n {
    COMPLETE;

    static final class a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l5.b f13300a;

        a(l5.b bVar) {
            this.f13300a = bVar;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f13300a + "]";
        }
    }

    static final class b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f13301a;

        b(Throwable th) {
            this.f13301a = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return p5.b.c(this.f13301a, ((b) obj).f13301a);
            }
            return false;
        }

        public int hashCode() {
            return this.f13301a.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f13301a + "]";
        }
    }

    public static boolean a(Object obj, i5.r rVar) {
        if (obj == COMPLETE) {
            rVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            rVar.onError(((b) obj).f13301a);
            return true;
        }
        rVar.onNext(obj);
        return false;
    }

    public static boolean b(Object obj, i5.r rVar) {
        if (obj == COMPLETE) {
            rVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            rVar.onError(((b) obj).f13301a);
            return true;
        }
        if (obj instanceof a) {
            rVar.onSubscribe(((a) obj).f13300a);
            return false;
        }
        rVar.onNext(obj);
        return false;
    }

    public static Object c() {
        return COMPLETE;
    }

    public static Object d(l5.b bVar) {
        return new a(bVar);
    }

    public static Object e(Throwable th) {
        return new b(th);
    }

    public static l5.b f(Object obj) {
        return ((a) obj).f13300a;
    }

    public static Throwable g(Object obj) {
        return ((b) obj).f13301a;
    }

    public static boolean i(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean j(Object obj) {
        return obj instanceof a;
    }

    public static boolean k(Object obj) {
        return obj instanceof b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static Object h(Object obj) {
        return obj;
    }

    public static Object l(Object obj) {
        return obj;
    }
}
