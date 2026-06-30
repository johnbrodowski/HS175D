package u1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f12256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f12257b;

        /* synthetic */ a(Object obj, n nVar) {
            g.j(obj);
            this.f12257b = obj;
            this.f12256a = new ArrayList();
        }

        public a a(String str, Object obj) {
            g.j(str);
            this.f12256a.add(str + "=" + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f12257b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f12256a.size();
            for (int i7 = 0; i7 < size; i7++) {
                sb.append((String) this.f12256a.get(i7));
                if (i7 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a c(Object obj) {
        return new a(obj, null);
    }
}
