package zendesk.belvedere;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f13498b = {"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f13499a = null;

    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f13500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f13501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f13502c;

        a(Context context, List list, d dVar) {
            this.f13500a = context;
            this.f13501b = list;
            this.f13502c = dVar;
        }

        @Override // zendesk.belvedere.r.c
        public void a(Map map) {
            List listF = r.this.f(this.f13500a, this.f13501b);
            if (r.this.e(this.f13500a)) {
                this.f13502c.b(listF);
            } else {
                this.f13502c.a();
            }
        }
    }

    class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f13504a;

        b(c cVar) {
            this.f13504a = cVar;
        }

        @Override // zendesk.belvedere.r.c
        public void a(Map map) {
            this.f13504a.a(map);
            r.this.k(null);
        }
    }

    public interface c {
        void a(Map map);
    }

    interface d {
        void a();

        void b(List list);
    }

    r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(Context context) {
        return Build.VERSION.SDK_INT >= 33 ? s.c(context, f13498b) : s.b(context, "android.permission.READ_EXTERNAL_STORAGE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List f(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaIntent mediaIntent = (MediaIntent) it.next();
            if (mediaIntent.C()) {
                if (TextUtils.isEmpty(mediaIntent.A())) {
                    arrayList.add(mediaIntent);
                } else if (s.b(context, mediaIntent.A())) {
                    arrayList.add(mediaIntent);
                }
            }
        }
        return arrayList;
    }

    private List g(Context context) {
        ArrayList arrayList = new ArrayList();
        if (!e(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                Collections.addAll(arrayList, f13498b);
            } else {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
        }
        return arrayList;
    }

    private List h(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaIntent mediaIntent = (MediaIntent) it.next();
            if (!TextUtils.isEmpty(mediaIntent.A()) && mediaIntent.C()) {
                arrayList.add(mediaIntent.A());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(c cVar) {
        this.f13499a = cVar;
    }

    public void d(Fragment fragment, List list, c cVar) {
        k(new b(cVar));
        fragment.requestPermissions((String[]) list.toArray(new String[list.size()]), 9842);
    }

    void i(Fragment fragment, List list, d dVar) {
        Context context = fragment.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(g(context));
        arrayList.addAll(h(list));
        if (e(context) && arrayList.isEmpty()) {
            dVar.b(f(context, list));
        } else if (e(context) || !arrayList.isEmpty()) {
            d(fragment, arrayList, new a(context, list, dVar));
        } else {
            dVar.a();
        }
    }

    boolean j(int i7, String[] strArr, int[] iArr) {
        if (i7 != 9842) {
            return false;
        }
        HashMap map = new HashMap();
        int length = strArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = iArr[i8];
            if (i9 == 0) {
                map.put(strArr[i8], Boolean.TRUE);
            } else if (i9 == -1) {
                map.put(strArr[i8], Boolean.FALSE);
            }
        }
        c cVar = this.f13499a;
        if (cVar == null) {
            return true;
        }
        cVar.a(map);
        return true;
    }
}
