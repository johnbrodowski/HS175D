package w0;

import java.nio.ByteBuffer;
import o0.s;

/* JADX INFO: loaded from: classes.dex */
public class g implements l0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f12552a;

    public g(l lVar) {
        this.f12552a = lVar;
    }

    @Override // l0.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public s a(ByteBuffer byteBuffer, int i7, int i8, l0.j jVar) {
        return this.f12552a.b(j1.a.e(byteBuffer), i7, i8, jVar);
    }

    @Override // l0.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(ByteBuffer byteBuffer, l0.j jVar) {
        return this.f12552a.l(byteBuffer);
    }
}
