package o;

import f0.l;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final n.b f9422j = new n.b(1.0f, 1.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0.a f9425c = new f0.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f0.a f9426d = new f0.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n.b f9427e = new n.b(1.0f, 1.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[][] f9428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f9429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private l[] f9430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f9431i;

    public b(a aVar, boolean z7) {
        this.f9423a = aVar;
        this.f9424b = z7;
        int i7 = aVar.f9380b.f7834b;
        if (i7 == 0) {
            throw new IllegalArgumentException("The specified font must contain at least one texture page.");
        }
        this.f9428f = new float[i7][];
        this.f9429g = new int[i7];
        if (i7 > 1) {
            l[] lVarArr = new l[i7];
            this.f9430h = lVarArr;
            int length = lVarArr.length;
            for (int i8 = 0; i8 < length; i8++) {
                this.f9430h[i8] = new l();
            }
        }
        this.f9431i = new int[i7];
    }
}
