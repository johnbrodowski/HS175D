package y;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import n.p;

/* JADX INFO: loaded from: classes.dex */
public class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p f13113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FloatBuffer f13114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f13115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13116d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13118f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f13119g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f13120h = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13117e = f.f.f7823g.q();

    public h(boolean z7, int i7, p pVar) {
        ByteBuffer byteBufferE = BufferUtils.e(pVar.f9179b * i7);
        byteBufferE.limit(0);
        e(byteBufferE, true, pVar);
        f(z7 ? 35044 : 35048);
    }

    @Override // y.j
    public void a() {
        this.f13117e = f.f.f7823g.q();
        this.f13119g = true;
    }

    @Override // y.j
    public int c() {
        return (this.f13114b.limit() * 4) / this.f13113a.f9179b;
    }

    @Override // y.j
    public p d() {
        return this.f13113a;
    }

    @Override // y.j, f0.f
    public void dispose() {
        n.e eVar = f.f.f7823g;
        eVar.N(34962, 0);
        eVar.t(this.f13117e);
        this.f13117e = 0;
        if (this.f13116d) {
            BufferUtils.b(this.f13115c);
        }
    }

    protected void e(Buffer buffer, boolean z7, p pVar) {
        ByteBuffer byteBuffer;
        if (this.f13120h) {
            throw new f0.j("Cannot change attributes while VBO is bound");
        }
        if (this.f13116d && (byteBuffer = this.f13115c) != null) {
            BufferUtils.b(byteBuffer);
        }
        this.f13113a = pVar;
        if (!(buffer instanceof ByteBuffer)) {
            throw new f0.j("Only ByteBuffer is currently supported");
        }
        ByteBuffer byteBuffer2 = (ByteBuffer) buffer;
        this.f13115c = byteBuffer2;
        this.f13116d = z7;
        int iLimit = byteBuffer2.limit();
        ByteBuffer byteBuffer3 = this.f13115c;
        byteBuffer3.limit(byteBuffer3.capacity());
        this.f13114b = this.f13115c.asFloatBuffer();
        this.f13115c.limit(iLimit);
        this.f13114b.limit(iLimit / 4);
    }

    protected void f(int i7) {
        if (this.f13120h) {
            throw new f0.j("Cannot change usage while VBO is bound");
        }
        this.f13118f = i7;
    }

    @Override // y.j
    public FloatBuffer getBuffer() {
        this.f13119g = true;
        return this.f13114b;
    }
}
