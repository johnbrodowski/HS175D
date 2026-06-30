package u3;

import android.util.Log;
import org.libsdl.app.FlySendInfo;

/* JADX INFO: loaded from: classes.dex */
public class e implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f12306a = 0.6f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlySendInfo f12307b;

    public e(FlySendInfo flySendInfo) {
        this.f12307b = flySendInfo;
    }

    private int b(float f7, float f8) {
        if (f7 > 128.0f) {
            f7 = ((((f7 - 196.0f) * 128.0f) * f8) / 60.0f) + 128.0f;
        } else if (f7 < 128.0f) {
            f7 = 128.0f - ((((60.0f - f7) * 128.0f) * f8) / 60.0f);
        }
        return (int) f7;
    }

    @Override // u3.c
    public void a(int i7, float f7, float f8) {
        if (i7 == 1) {
            this.f12307b.setYaw(128);
            this.f12307b.setAccelerate(128);
        } else {
            this.f12307b.setYaw(b(f7, this.f12306a));
            this.f12307b.setAccelerate(b(f8, 1.0f));
        }
        Log.i("RockerLeftMoveListener", "rollLeftImg  x:" + f7 + "/y:" + f8 + " ch_x:" + b(f7, this.f12306a) + " ch_y:" + b(f8, 1.0f));
        b4.a.n().J(this.f12307b);
    }
}
