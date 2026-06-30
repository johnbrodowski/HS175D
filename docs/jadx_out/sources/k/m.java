package k;

import android.media.AudioManager;
import android.media.SoundPool;

/* JADX INFO: loaded from: classes.dex */
final class m implements j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SoundPool f8672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AudioManager f8673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f8674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final f0.l f8675d = new f0.l(8);

    m(SoundPool soundPool, AudioManager audioManager, int i7) {
        this.f8672a = soundPool;
        this.f8673b = audioManager;
        this.f8674c = i7;
    }

    @Override // f0.f
    public void dispose() {
        this.f8672a.unload(this.f8674c);
    }
}
