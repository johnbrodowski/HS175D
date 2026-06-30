package p0;

import android.graphics.Bitmap;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class l implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Bitmap.Config[] f10023d = {Bitmap.Config.ARGB_8888, null};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Bitmap.Config[] f10024e = {Bitmap.Config.RGB_565};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Bitmap.Config[] f10025f = {Bitmap.Config.ARGB_4444};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Bitmap.Config[] f10026g = {Bitmap.Config.ALPHA_8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f10027a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f10028b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f10029c = new HashMap();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10030a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f10030a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10030a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10030a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10030a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static final class b implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f10031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f10033c;

        public b(c cVar) {
            this.f10031a = cVar;
        }

        @Override // p0.k
        public void a() {
            this.f10031a.c(this);
        }

        public void b(int i7, Bitmap.Config config) {
            this.f10032b = i7;
            this.f10033c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f10032b == bVar.f10032b && j1.i.b(this.f10033c, bVar.f10033c);
        }

        public int hashCode() {
            int i7 = this.f10032b * 31;
            Bitmap.Config config = this.f10033c;
            return i7 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return l.h(this.f10032b, this.f10033c);
        }
    }

    static class c extends p0.c {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p0.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i7, Bitmap.Config config) {
            b bVar = (b) b();
            bVar.b(i7, config);
            return bVar;
        }
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    private b g(int i7, Bitmap.Config config) {
        b bVarE = this.f10027a.e(i7, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer num = (Integer) j(config2).ceilingKey(Integer.valueOf(i7));
            if (num != null && num.intValue() <= i7 * 8) {
                if (num.intValue() == i7) {
                    if (config2 == null) {
                        if (config == null) {
                            return bVarE;
                        }
                    } else if (config2.equals(config)) {
                        return bVarE;
                    }
                }
                this.f10027a.c(bVarE);
                return this.f10027a.e(num.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i7, Bitmap.Config config) {
        return "[" + i7 + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        int i7 = a.f10030a[config.ordinal()];
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? i7 != 4 ? new Bitmap.Config[]{config} : f10026g : f10025f : f10024e : f10023d;
    }

    private NavigableMap j(Bitmap.Config config) {
        NavigableMap navigableMap = (NavigableMap) this.f10029c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f10029c.put(config, treeMap);
        return treeMap;
    }

    @Override // p0.j
    public String a(int i7, int i8, Bitmap.Config config) {
        return h(j1.i.e(i7, i8, config), config);
    }

    @Override // p0.j
    public int b(Bitmap bitmap) {
        return j1.i.f(bitmap);
    }

    @Override // p0.j
    public Bitmap c(int i7, int i8, Bitmap.Config config) {
        b bVarG = g(j1.i.e(i7, i8, config), config);
        Bitmap bitmap = (Bitmap) this.f10028b.a(bVarG);
        if (bitmap != null) {
            f(Integer.valueOf(bVarG.f10032b), bitmap);
            bitmap.reconfigure(i7, i8, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        }
        return bitmap;
    }

    @Override // p0.j
    public void d(Bitmap bitmap) {
        b bVarE = this.f10027a.e(j1.i.f(bitmap), bitmap.getConfig());
        this.f10028b.d(bVarE, bitmap);
        NavigableMap navigableMapJ = j(bitmap.getConfig());
        Integer num = (Integer) navigableMapJ.get(Integer.valueOf(bVarE.f10032b));
        navigableMapJ.put(Integer.valueOf(bVarE.f10032b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // p0.j
    public String e(Bitmap bitmap) {
        return h(j1.i.f(bitmap), bitmap.getConfig());
    }

    @Override // p0.j
    public Bitmap removeLast() {
        Bitmap bitmap = (Bitmap) this.f10028b.f();
        if (bitmap != null) {
            f(Integer.valueOf(j1.i.f(bitmap)), bitmap);
        }
        return bitmap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f10028b);
        sb.append(", sortedSizes=(");
        for (Map.Entry entry : this.f10029c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f10029c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
