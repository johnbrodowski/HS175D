package k;

import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import f.e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SoundPool f8653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f8654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final List f8655c = new ArrayList();

    public d(Context context, b bVar) {
        if (bVar.f8645p) {
            this.f8653a = null;
            this.f8654b = null;
            return;
        }
        this.f8653a = new SoundPool.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).setMaxStreams(bVar.f8646q).build();
        this.f8654b = (AudioManager) context.getSystemService("audio");
        if (context instanceof Activity) {
            ((Activity) context).setVolumeControlStream(3);
        }
    }

    @Override // f.d
    public j.a a(m.a aVar) {
        if (this.f8653a == null) {
            throw new f0.j("Android audio is not enabled by the application config.");
        }
        f fVar = (f) aVar;
        MediaPlayer mediaPlayer = new MediaPlayer();
        if (fVar.t() != e.a.Internal) {
            try {
                mediaPlayer.setDataSource(fVar.e().getPath());
                mediaPlayer.prepare();
                k kVar = new k(this, mediaPlayer);
                synchronized (this.f8655c) {
                    this.f8655c.add(kVar);
                }
                return kVar;
            } catch (Exception e8) {
                throw new f0.j("Error loading audio file: " + aVar, e8);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorU = fVar.u();
            mediaPlayer.setDataSource(assetFileDescriptorU.getFileDescriptor(), assetFileDescriptorU.getStartOffset(), assetFileDescriptorU.getLength());
            assetFileDescriptorU.close();
            mediaPlayer.prepare();
            k kVar2 = new k(this, mediaPlayer);
            synchronized (this.f8655c) {
                this.f8655c.add(kVar2);
            }
            return kVar2;
        } catch (Exception e9) {
            throw new f0.j("Error loading audio file: " + aVar + "\nNote: Internal audio files must be placed in the assets directory.", e9);
        }
    }

    @Override // f.d
    public j.b b(m.a aVar) {
        if (this.f8653a == null) {
            throw new f0.j("Android audio is not enabled by the application config.");
        }
        f fVar = (f) aVar;
        if (fVar.t() != e.a.Internal) {
            try {
                SoundPool soundPool = this.f8653a;
                return new m(soundPool, this.f8654b, soundPool.load(fVar.e().getPath(), 1));
            } catch (Exception e8) {
                throw new f0.j("Error loading audio file: " + aVar, e8);
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorU = fVar.u();
            SoundPool soundPool2 = this.f8653a;
            m mVar = new m(soundPool2, this.f8654b, soundPool2.load(assetFileDescriptorU, 1));
            assetFileDescriptorU.close();
            return mVar;
        } catch (IOException e9) {
            throw new f0.j("Error loading audio file: " + aVar + "\nNote: Internal audio files must be placed in the assets directory.", e9);
        }
    }

    public void c() {
        if (this.f8653a == null) {
            return;
        }
        synchronized (this.f8655c) {
            try {
                Iterator it = new ArrayList(this.f8655c).iterator();
                while (it.hasNext()) {
                    ((k) it.next()).dispose();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f8653a.release();
    }

    public void d() {
        if (this.f8653a == null) {
            return;
        }
        synchronized (this.f8655c) {
            try {
                for (k kVar : this.f8655c) {
                    if (kVar.e()) {
                        kVar.f();
                        kVar.f8668d = true;
                    } else {
                        kVar.f8668d = false;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f8653a.autoPause();
    }

    public void e() {
        if (this.f8653a == null) {
            return;
        }
        synchronized (this.f8655c) {
            for (int i7 = 0; i7 < this.f8655c.size(); i7++) {
                try {
                    if (((k) this.f8655c.get(i7)).f8668d) {
                        ((k) this.f8655c.get(i7)).g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f8653a.autoResume();
    }
}
