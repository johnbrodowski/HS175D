package u3;

import org.libsdl.app.FlySendInfo;

/* JADX INFO: loaded from: classes.dex */
public class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f12308a = 0.6f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlySendInfo f12309b;

    public f(FlySendInfo flySendInfo) {
        this.f12309b = flySendInfo;
    }

    private int b(float f7) {
        if (f7 > 128.0f) {
            f7 = ((((f7 - 196.0f) * 128.0f) * this.f12308a) / 60.0f) + 128.0f;
        } else if (f7 < 128.0f) {
            f7 = 128.0f - ((((60.0f - f7) * 128.0f) * this.f12308a) / 60.0f);
        }
        return (int) f7;
    }

    @Override // u3.c
    public void a(int i7, float f7, float f8) {
        if (i7 == 1) {
            this.f12309b.setRoll(128);
            this.f12309b.setPitch(128);
        } else {
            this.f12309b.setRoll(b(f7));
            this.f12309b.setPitch(b(f8));
        }
        b4.a.n().J(this.f12309b);
    }
}
