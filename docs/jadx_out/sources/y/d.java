package y;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ShortBuffer f13079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ByteBuffer f13080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f13081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f13082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f13083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f13084f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f13085g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f13086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f13087i;

    public d(boolean z7, int i7) {
        boolean z8 = i7 == 0;
        this.f13087i = z8;
        ByteBuffer byteBufferE = BufferUtils.e((z8 ? 1 : i7) * 2);
        this.f13080b = byteBufferE;
        this.f13083e = true;
        ShortBuffer shortBufferAsShortBuffer = byteBufferE.asShortBuffer();
        this.f13079a = shortBufferAsShortBuffer;
        this.f13081c = true;
        shortBufferAsShortBuffer.flip();
        byteBufferE.flip();
        this.f13082d = f.f.f7823g.q();
        this.f13086h = z7 ? 35044 : 35048;
    }

    @Override // y.e
    public void a() {
        this.f13082d = f.f.f7823g.q();
        this.f13084f = true;
    }

    @Override // y.e
    public int b() {
        if (this.f13087i) {
            return 0;
        }
        return this.f13079a.limit();
    }

    @Override // y.e, f0.f
    public void dispose() {
        f.f.f7823g.N(34963, 0);
        f.f.f7823g.t(this.f13082d);
        this.f13082d = 0;
        if (this.f13081c) {
            BufferUtils.b(this.f13080b);
        }
    }

    @Override // y.e
    public ShortBuffer getBuffer() {
        this.f13084f = true;
        return this.f13079a;
    }
}
