package zendesk.belvedere;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import zendesk.belvedere.BelvedereUi;

/* JADX INFO: loaded from: classes2.dex */
class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f13449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f13450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f13451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f13452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f13453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13454f;

    i(Context context, BelvedereUi.UiConfig uiConfig) {
        this.f13449a = new m(context);
        this.f13450b = uiConfig.A();
        this.f13451c = uiConfig.C();
        this.f13452d = uiConfig.d();
        this.f13453e = uiConfig.B();
        this.f13454f = uiConfig.E();
    }

    private MediaIntent m(int i7) {
        for (MediaIntent mediaIntent : this.f13450b) {
            if (mediaIntent.B() == i7) {
                return mediaIntent;
            }
        }
        return null;
    }

    private List n(List list, List list2) {
        HashSet hashSet = new HashSet(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((MediaResult) it.next()).F());
        }
        ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        for (int size = list2.size() - 1; size >= 0; size--) {
            MediaResult mediaResult = (MediaResult) list2.get(size);
            if (!hashSet.contains(mediaResult.F())) {
                arrayList.add(0, mediaResult);
            }
        }
        return arrayList;
    }

    @Override // zendesk.belvedere.j
    public MediaIntent a() {
        MediaIntent mediaIntentI = i();
        if (mediaIntentI == null) {
            return null;
        }
        Intent intentD = mediaIntentI.d();
        intentD.setPackage("com.google.android.apps.photos");
        intentD.setAction("android.intent.action.GET_CONTENT");
        return mediaIntentI;
    }

    @Override // zendesk.belvedere.j
    public MediaIntent b() {
        return m(2);
    }

    @Override // zendesk.belvedere.j
    public long c() {
        return this.f13453e;
    }

    @Override // zendesk.belvedere.j
    public boolean d() {
        return b() != null;
    }

    @Override // zendesk.belvedere.j
    public List e(MediaResult mediaResult) {
        this.f13451c.add(mediaResult);
        return this.f13451c;
    }

    @Override // zendesk.belvedere.j
    public List f(MediaResult mediaResult) {
        this.f13451c.remove(mediaResult);
        return this.f13451c;
    }

    @Override // zendesk.belvedere.j
    public List g() {
        return this.f13451c;
    }

    @Override // zendesk.belvedere.j
    public boolean h() {
        return i() != null;
    }

    @Override // zendesk.belvedere.j
    public MediaIntent i() {
        return m(1);
    }

    @Override // zendesk.belvedere.j
    public boolean j() {
        return i() != null && this.f13449a.a("com.google.android.apps.photos");
    }

    @Override // zendesk.belvedere.j
    public boolean k() {
        return this.f13454f;
    }

    @Override // zendesk.belvedere.j
    public List l() {
        return n(this.f13449a.b(500), n(this.f13452d, this.f13451c));
    }
}
