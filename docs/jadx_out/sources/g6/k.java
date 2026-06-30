package g6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class k implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8271a = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public static final class b implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f8272a;

        public b(Throwable exception) {
            kotlin.jvm.internal.j.e(exception, "exception");
            this.f8272a = exception;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && kotlin.jvm.internal.j.a(this.f8272a, ((b) obj).f8272a);
        }

        public int hashCode() {
            return this.f8272a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f8272a + ')';
        }
    }

    public static Object a(Object obj) {
        return obj;
    }
}
