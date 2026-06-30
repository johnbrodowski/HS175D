package z3;

import a4.f;
import android.content.Context;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static b f13262h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f13263a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f13264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f13267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f13268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f13269g;

    public b(Context context) {
        ArrayList arrayList = new ArrayList();
        this.f13264b = arrayList;
        this.f13265c = 0;
        this.f13266d = 0;
        this.f13267e = new int[]{R.raw.lookup_pb_basin, R.raw.lookup_pb_oaxaca, R.raw.lookup_pb_oslo, R.raw.lookup_pb_pocatello, R.raw.lookup_c8120, R.raw.lookup_f6800, R.raw.lookup_2strip, R.raw.lookup_candlelight, R.raw.lookup_foggy_night, R.raw.lookup_late_sunset, R.raw.lookup_teal_orange, R.raw.lookup_folger, R.raw.lookup_lenox, R.raw.lookup_neon, R.raw.lookup_paladin, R.raw.lookup_soft_elegance_1};
        int[] iArr = {R$drawable.fil_, R$drawable.fil_0, R$drawable.fil_1, R$drawable.fil_2, R$drawable.fil_3, R$drawable.fil_4, R$drawable.fil_5, R$drawable.fil_6, R$drawable.fil_7, R$drawable.fil_8, R$drawable.fil_9, R$drawable.fil_10, R$drawable.fil_11, R$drawable.fil_12, R$drawable.fil_13, R$drawable.fil_14, R$drawable.fil_15, R$drawable.fil_16, R$drawable.fil_17};
        this.f13268f = iArr;
        this.f13269g = new int[]{R.string.fil_, R.string.fil_0, R.string.fil_1, R.string.fil_2, R.string.fil_3, R.string.fil_4, R.string.fil_5, R.string.fil_6, R.string.fil_7, R.string.fil_8, R.string.fil_9, R.string.fil_10, R.string.fil_11, R.string.fil_12, R.string.fil_13, R.string.fil_14, R.string.fil_15, R.string.fil_16, R.string.fil_17};
        arrayList.add(Integer.valueOf(iArr[0]));
        this.f13263a.add(new a4.a[]{new f()});
    }

    public static b c(Context context) {
        if (f13262h == null) {
            f13262h = new b(context);
        }
        return f13262h;
    }

    public a4.a a() {
        return ((a4.a[]) this.f13263a.get(this.f13265c))[0];
    }

    public int b() {
        return this.f13265c;
    }

    public void d() {
        for (int i7 = 0; i7 < this.f13263a.size(); i7++) {
            for (a4.a aVar : (a4.a[]) this.f13263a.get(this.f13265c)) {
                aVar.o();
            }
        }
    }
}
