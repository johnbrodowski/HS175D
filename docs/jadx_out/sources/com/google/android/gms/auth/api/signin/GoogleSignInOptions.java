package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Scope f970k = new Scope("profile");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Scope f971l = new Scope(NotificationCompat.CATEGORY_EMAIL);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Scope f972m = new Scope("openid");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Scope f973n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Scope f974o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final GoogleSignInOptions f975p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final GoogleSignInOptions f976q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Comparator f977r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Account f980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f987j;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Account f993f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f994g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Set f988a = new HashSet();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Map f995h = new HashMap();

        public final GoogleSignInOptions a() {
            if (this.f988a.contains(GoogleSignInOptions.f974o)) {
                Set set = this.f988a;
                Scope scope = GoogleSignInOptions.f973n;
                if (set.contains(scope)) {
                    this.f988a.remove(scope);
                }
            }
            if (this.f991d && (this.f993f == null || !this.f988a.isEmpty())) {
                b();
            }
            return new GoogleSignInOptions(3, new ArrayList(this.f988a), this.f993f, this.f991d, this.f989b, this.f990c, this.f992e, this.f994g, this.f995h, null);
        }

        public final a b() {
            this.f988a.add(GoogleSignInOptions.f972m);
            return this;
        }

        public final a c() {
            this.f988a.add(GoogleSignInOptions.f970k);
            return this;
        }

        public final a d(Scope scope, Scope... scopeArr) {
            this.f988a.add(scope);
            this.f988a.addAll(Arrays.asList(scopeArr));
            return this;
        }
    }

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f973n = scope;
        f974o = new Scope("https://www.googleapis.com/auth/games");
        f975p = new a().b().c().a();
        f976q = new a().d(scope, new Scope[0]).a();
        CREATOR = new c();
        f977r = new b();
    }

    GoogleSignInOptions(int i7, ArrayList arrayList, Account account, boolean z7, boolean z8, boolean z9, String str, String str2, ArrayList arrayList2) {
        this(i7, arrayList, account, z7, z8, z9, str, str2, H(arrayList2));
    }

    private static Map H(List list) {
        HashMap map = new HashMap();
        if (list == null) {
            return map;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
            map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.A()), googleSignInOptionsExtensionParcelable);
        }
        return map;
    }

    public Account A() {
        return this.f980c;
    }

    public ArrayList B() {
        return this.f986i;
    }

    public ArrayList C() {
        return new ArrayList(this.f979b);
    }

    public String D() {
        return this.f984g;
    }

    public boolean E() {
        return this.f983f;
    }

    public boolean F() {
        return this.f981d;
    }

    public boolean G() {
        return this.f982e;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[Catch: ClassCastException -> 0x0082, TryCatch #0 {ClassCastException -> 0x0082, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0017, B:12:0x0027, B:15:0x0034, B:17:0x0038, B:22:0x0049, B:24:0x0051, B:29:0x0068, B:31:0x0070, B:33:0x0078, B:27:0x005c, B:20:0x003f), top: B:39:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c A[Catch: ClassCastException -> 0x0082, TryCatch #0 {ClassCastException -> 0x0082, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0017, B:12:0x0027, B:15:0x0034, B:17:0x0038, B:22:0x0049, B:24:0x0051, B:29:0x0068, B:31:0x0070, B:33:0x0078, B:27:0x005c, B:20:0x003f), top: B:39:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r4     // Catch: java.lang.ClassCastException -> L82
            java.util.ArrayList r1 = r3.f986i     // Catch: java.lang.ClassCastException -> L82
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L82
            if (r1 > 0) goto L82
            java.util.ArrayList r1 = r4.f986i     // Catch: java.lang.ClassCastException -> L82
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L82
            if (r1 <= 0) goto L17
            goto L82
        L17:
            java.util.ArrayList r1 = r3.f979b     // Catch: java.lang.ClassCastException -> L82
            int r1 = r1.size()     // Catch: java.lang.ClassCastException -> L82
            java.util.ArrayList r2 = r4.C()     // Catch: java.lang.ClassCastException -> L82
            int r2 = r2.size()     // Catch: java.lang.ClassCastException -> L82
            if (r1 != r2) goto L82
            java.util.ArrayList r1 = r3.f979b     // Catch: java.lang.ClassCastException -> L82
            java.util.ArrayList r2 = r4.C()     // Catch: java.lang.ClassCastException -> L82
            boolean r1 = r1.containsAll(r2)     // Catch: java.lang.ClassCastException -> L82
            if (r1 != 0) goto L34
            goto L82
        L34:
            android.accounts.Account r1 = r3.f980c     // Catch: java.lang.ClassCastException -> L82
            if (r1 != 0) goto L3f
            android.accounts.Account r1 = r4.A()     // Catch: java.lang.ClassCastException -> L82
            if (r1 != 0) goto L82
            goto L49
        L3f:
            android.accounts.Account r2 = r4.A()     // Catch: java.lang.ClassCastException -> L82
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L82
            if (r1 == 0) goto L82
        L49:
            java.lang.String r1 = r3.f984g     // Catch: java.lang.ClassCastException -> L82
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L82
            if (r1 == 0) goto L5c
            java.lang.String r1 = r4.D()     // Catch: java.lang.ClassCastException -> L82
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L82
            if (r1 == 0) goto L82
            goto L68
        L5c:
            java.lang.String r1 = r3.f984g     // Catch: java.lang.ClassCastException -> L82
            java.lang.String r2 = r4.D()     // Catch: java.lang.ClassCastException -> L82
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L82
            if (r1 == 0) goto L82
        L68:
            boolean r1 = r3.f983f     // Catch: java.lang.ClassCastException -> L82
            boolean r2 = r4.E()     // Catch: java.lang.ClassCastException -> L82
            if (r1 != r2) goto L82
            boolean r1 = r3.f981d     // Catch: java.lang.ClassCastException -> L82
            boolean r2 = r4.F()     // Catch: java.lang.ClassCastException -> L82
            if (r1 != r2) goto L82
            boolean r1 = r3.f982e     // Catch: java.lang.ClassCastException -> L82
            boolean r4 = r4.G()     // Catch: java.lang.ClassCastException -> L82
            if (r1 != r4) goto L82
            r4 = 1
            return r4
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f979b;
        int size = arrayList2.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            arrayList.add(((Scope) obj).A());
        }
        Collections.sort(arrayList);
        return new q1.a().a(arrayList).a(this.f980c).a(this.f984g).c(this.f983f).c(this.f981d).c(this.f982e).b();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f978a);
        v1.b.v(parcel, 2, C(), false);
        v1.b.q(parcel, 3, A(), i7, false);
        v1.b.c(parcel, 4, F());
        v1.b.c(parcel, 5, G());
        v1.b.c(parcel, 6, E());
        v1.b.r(parcel, 7, D(), false);
        v1.b.r(parcel, 8, this.f985h, false);
        v1.b.v(parcel, 9, B(), false);
        v1.b.b(parcel, iA);
    }

    private GoogleSignInOptions(int i7, ArrayList arrayList, Account account, boolean z7, boolean z8, boolean z9, String str, String str2, Map map) {
        this.f978a = i7;
        this.f979b = arrayList;
        this.f980c = account;
        this.f981d = z7;
        this.f982e = z8;
        this.f983f = z9;
        this.f984g = str;
        this.f985h = str2;
        this.f986i = new ArrayList(map.values());
        this.f987j = map;
    }

    /* synthetic */ GoogleSignInOptions(int i7, ArrayList arrayList, Account account, boolean z7, boolean z8, boolean z9, String str, String str2, Map map, b bVar) {
        this(3, arrayList, account, z7, z8, z9, str, str2, map);
    }
}
