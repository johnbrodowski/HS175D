package com.hy.syma.mv;

import android.content.Context;
import android.util.Log;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.model.l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static g f6128l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f6130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f6131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f6132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f6133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f6134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f6135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List f6136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f6137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f6138j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f6139k = "MusicManager";

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6140a;

        static {
            int[] iArr = new int[t3.a.values().length];
            f6140a = iArr;
            try {
                iArr[t3.a.Hip_hop_rap.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6140a[t3.a.Exotic_customs.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6140a[t3.a.Funny_paragraph.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6140a[t3.a.Movie_soundtrack.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6140a[t3.a.Elegant_country.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6140a[t3.a.Popular_Classic.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6140a[t3.a.Collection.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public g(Context context) {
        this.f6129a = context;
        this.f6130b = t4.f.p(context).s(true);
        this.f6132d = SettingHelper.O(context).l();
        Log.i("onResume", "getAACListFrom:" + this.f6130b.size() + " collectionInfos:" + this.f6132d.size());
        this.f6135g = new ArrayList();
        this.f6131c = new ArrayList();
        this.f6133e = new ArrayList();
        this.f6134f = new ArrayList();
        this.f6135g = new ArrayList();
        this.f6136h = new ArrayList();
        this.f6137i = new ArrayList();
        this.f6138j = new ArrayList();
        for (int i7 = 0; i7 < this.f6130b.size(); i7++) {
            l lVar = (l) this.f6130b.get(i7);
            if (this.f6132d.contains(lVar)) {
                lVar.k(true);
                this.f6130b.set(i7, lVar);
            }
            switch (a.f6140a[t3.a.values()[lVar.a()].ordinal()]) {
                case 1:
                    this.f6135g.add(lVar);
                    break;
                case 2:
                    this.f6137i.add(lVar);
                    break;
                case 3:
                    this.f6134f.add(lVar);
                    break;
                case 4:
                    this.f6133e.add(lVar);
                    break;
                case 5:
                    this.f6136h.add(lVar);
                    break;
                case 6:
                    this.f6131c.add(lVar);
                    break;
            }
        }
    }

    public static g c(Context context) {
        if (f6128l == null) {
            f6128l = new g(context);
        }
        return f6128l;
    }

    public void a(l lVar) {
        this.f6132d.add(lVar);
    }

    public List b(int i7) {
        switch (a.f6140a[t3.a.values()[i7].ordinal()]) {
            case 1:
                return this.f6135g;
            case 2:
                return this.f6137i;
            case 3:
                return this.f6134f;
            case 4:
                return this.f6133e;
            case 5:
                return this.f6136h;
            case 6:
                return this.f6131c;
            case 7:
                return this.f6132d;
            default:
                return null;
        }
    }

    public List d() {
        Log.i("MusicManager", "getMusicManagerInfos LENGTH:" + this.f6130b.size());
        return this.f6130b;
    }

    public List e() {
        return this.f6138j;
    }

    public void f(l lVar) {
        this.f6132d.remove(lVar);
    }

    public void g(int i7, List list) {
        switch (a.f6140a[t3.a.values()[i7].ordinal()]) {
            case 1:
                this.f6135g = list;
                break;
            case 2:
                this.f6137i = list;
                break;
            case 3:
                this.f6134f = list;
                break;
            case 4:
                this.f6133e = list;
                break;
            case 5:
                this.f6136h = list;
                break;
            case 6:
                this.f6131c = list;
                break;
        }
    }

    public void h(List list) {
        this.f6138j = list;
    }
}
