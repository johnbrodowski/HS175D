package x;

import com.badlogic.gdx.utils.BufferUtils;
import java.nio.IntBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n.g[] f12767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int[] f12768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f12769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i f12772i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12773j;

    public d(int i7, int i8) {
        this(i7, i8, -1);
    }

    private static int b() {
        IntBuffer intBufferD = BufferUtils.d(16);
        f.f.f7822f.C(34930, intBufferD);
        return intBufferD.get(0);
    }

    @Override // x.h
    public void a() {
        for (int i7 = 0; i7 < this.f12765b; i7++) {
            this.f12767d[i7] = null;
            int[] iArr = this.f12768e;
            if (iArr != null) {
                iArr[i7] = 0;
            }
        }
    }

    @Override // x.h
    public void end() {
        f.f.f7822f.o(33984);
    }

    public d(int i7, int i8, int i9) {
        this(i7, i8, i9, 10);
    }

    public d(int i7, int i8, int i9, int i10) {
        this.f12770g = 0;
        this.f12771h = 0;
        this.f12772i = new i();
        this.f12773j = 0;
        int iMin = Math.min(b(), 32);
        i9 = i9 < 0 ? iMin - i8 : i9;
        if (i8 >= 0 && i9 >= 0 && i8 + i9 <= iMin && i10 >= 1) {
            this.f12769f = i7;
            this.f12764a = i8;
            this.f12765b = i9;
            this.f12767d = new n.g[i9];
            this.f12766c = i10;
            this.f12768e = i7 == 1 ? new int[i9] : null;
            return;
        }
        throw new f0.j("Illegal arguments");
    }
}
