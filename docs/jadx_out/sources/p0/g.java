package p0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements a {
    @Override // p0.a
    public int b() {
        return 4;
    }

    @Override // p0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(int[] iArr) {
        return iArr.length;
    }

    @Override // p0.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i7) {
        return new int[i7];
    }

    @Override // p0.a
    public String getTag() {
        return "IntegerArrayPool";
    }
}
