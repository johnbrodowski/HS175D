package y6;

/* JADX INFO: loaded from: classes.dex */
public class a extends x6.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x6.h[] f13214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x6.h f13215b = null;

    public a(x6.h[] hVarArr) {
        this.f13214a = hVarArr;
    }

    @Override // x6.h
    public x6.g d(String str) {
        x6.h hVar = this.f13215b;
        if (hVar != null) {
            x6.g gVarD = hVar.d(str);
            if (gVarD != null) {
                return gVarD;
            }
            return null;
        }
        int i7 = 0;
        while (true) {
            x6.h[] hVarArr = this.f13214a;
            if (i7 >= hVarArr.length) {
                return null;
            }
            x6.h hVar2 = hVarArr[i7];
            x6.g gVarD2 = hVar2.d(str);
            if (gVarD2 != null) {
                this.f13215b = hVar2;
                return gVarD2;
            }
            i7++;
        }
    }
}
