package t0;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import zendesk.core.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f10676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map f10677d;

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f10678e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Map f10679f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f10680a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f10681b = f10679f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10682c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f10683d = true;

        static {
            String property = System.getProperty("http.agent");
            f10678e = property;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(property)) {
                map.put(Constants.USER_AGENT_HEADER_KEY, Collections.singletonList(new b(property)));
            }
            map.put("Accept-Encoding", Collections.singletonList(new b("identity")));
            f10679f = Collections.unmodifiableMap(map);
        }

        public j a() {
            this.f10680a = true;
            return new j(this.f10681b);
        }
    }

    static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10684a;

        b(String str) {
            this.f10684a = str;
        }

        @Override // t0.i
        public String a() {
            return this.f10684a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f10684a.equals(((b) obj).f10684a);
            }
            return false;
        }

        public int hashCode() {
            return this.f10684a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f10684a + "'}";
        }
    }

    j(Map map) {
        this.f10676c = Collections.unmodifiableMap(map);
    }

    private Map b() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f10676c.entrySet()) {
            StringBuilder sb = new StringBuilder();
            List list = (List) entry.getValue();
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                String strA = ((i) list.get(i7)).a();
                if (!TextUtils.isEmpty(strA)) {
                    sb.append(strA);
                    if (i7 != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            if (!TextUtils.isEmpty(sb.toString())) {
                map.put(entry.getKey(), sb.toString());
            }
        }
        return map;
    }

    @Override // t0.h
    public Map a() {
        if (this.f10677d == null) {
            synchronized (this) {
                try {
                    if (this.f10677d == null) {
                        this.f10677d = Collections.unmodifiableMap(b());
                    }
                } finally {
                }
            }
        }
        return this.f10677d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f10676c.equals(((j) obj).f10676c);
        }
        return false;
    }

    public int hashCode() {
        return this.f10676c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f10676c + '}';
    }
}
