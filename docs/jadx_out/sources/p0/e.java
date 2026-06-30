package p0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements a {
    @Override // p0.a
    public int b() {
        return 1;
    }

    @Override // p0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int a(byte[] bArr) {
        return bArr.length;
    }

    @Override // p0.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i7) {
        return new byte[i7];
    }

    @Override // p0.a
    public String getTag() {
        return "ByteArrayPool";
    }
}
