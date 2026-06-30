package n4;

/* JADX INFO: loaded from: classes.dex */
public class k extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f9338d = a.f9340a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f9339e = new byte[0];

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9340a = new a("Text", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9341b = new a("Emergency", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f9342c = new C0093a("Extended_Status", 2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f9343d = new a("Invalid", 3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ a[] f9344e = a();

        /* JADX INFO: renamed from: n4.k$a$a, reason: collision with other inner class name */
        enum C0093a extends a {
            @Override // java.lang.Enum
            public String toString() {
                return "Ext_Status";
            }

            private C0093a(String str, int i7) {
                super(str, i7);
            }
        }

        private static /* synthetic */ a[] a() {
            return new a[]{f9340a, f9341b, f9342c, f9343d};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f9344e.clone();
        }

        private a(String str, int i7) {
        }
    }

    public void g(int i7) {
        if (i7 == 0) {
            this.f9338d = a.f9340a;
            return;
        }
        if (i7 == 1) {
            this.f9338d = a.f9341b;
        } else if (i7 != 2) {
            this.f9338d = a.f9343d;
        } else {
            this.f9338d = a.f9342c;
        }
    }

    public void h(byte[] bArr) {
        if (bArr.length <= 23) {
            this.f9339e = bArr;
        }
    }
}
