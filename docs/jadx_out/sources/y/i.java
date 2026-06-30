package y;

import com.badlogic.gdx.utils.BufferUtils;
import f0.l;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import n.p;

/* JADX INFO: loaded from: classes.dex */
public class i implements j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final IntBuffer f13121l = BufferUtils.d(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final p f13122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final FloatBuffer f13123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ByteBuffer f13124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f13125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f13126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f13127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f13128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f13129h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f13130i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f13131j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    l f13132k = new l();

    public i(boolean z7, int i7, p pVar) {
        this.f13127f = z7;
        this.f13122a = pVar;
        ByteBuffer byteBufferE = BufferUtils.e(pVar.f9179b * i7);
        this.f13124c = byteBufferE;
        FloatBuffer floatBufferAsFloatBuffer = byteBufferE.asFloatBuffer();
        this.f13123b = floatBufferAsFloatBuffer;
        this.f13125d = true;
        floatBufferAsFloatBuffer.flip();
        byteBufferE.flip();
        this.f13126e = f.f.f7823g.q();
        this.f13128g = z7 ? 35044 : 35048;
        e();
    }

    private void e() {
        IntBuffer intBuffer = f13121l;
        intBuffer.clear();
        f.f.f7824h.z(1, intBuffer);
        this.f13131j = intBuffer.get();
    }

    private void f() {
        if (this.f13131j != -1) {
            IntBuffer intBuffer = f13121l;
            intBuffer.clear();
            intBuffer.put(this.f13131j);
            intBuffer.flip();
            f.f.f7824h.u(1, intBuffer);
            this.f13131j = -1;
        }
    }

    @Override // y.j
    public void a() {
        this.f13126e = f.f.f7824h.q();
        e();
        this.f13129h = true;
    }

    @Override // y.j
    public int c() {
        return (this.f13123b.limit() * 4) / this.f13122a.f9179b;
    }

    @Override // y.j
    public p d() {
        return this.f13122a;
    }

    @Override // y.j, f0.f
    public void dispose() {
        n.f fVar = f.f.f7824h;
        fVar.N(34962, 0);
        fVar.t(this.f13126e);
        this.f13126e = 0;
        if (this.f13125d) {
            BufferUtils.b(this.f13124c);
        }
        f();
    }

    @Override // y.j
    public FloatBuffer getBuffer() {
        this.f13129h = true;
        return this.f13123b;
    }
}
