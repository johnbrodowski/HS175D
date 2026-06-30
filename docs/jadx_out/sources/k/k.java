package k;

import android.media.MediaPlayer;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class k implements j.a, MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f8665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaPlayer f8666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8667c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f8668d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f8669e = 1.0f;

    k(d dVar, MediaPlayer mediaPlayer) {
        this.f8665a = dVar;
        this.f8666b = mediaPlayer;
        mediaPlayer.setOnCompletionListener(this);
    }

    @Override // f0.f
    public void dispose() {
        MediaPlayer mediaPlayer = this.f8666b;
        if (mediaPlayer == null) {
            return;
        }
        try {
            try {
                mediaPlayer.release();
                this.f8666b = null;
                synchronized (this.f8665a.f8655c) {
                    this.f8665a.f8655c.remove(this);
                }
            } catch (Throwable th) {
                this.f8666b = null;
                synchronized (this.f8665a.f8655c) {
                    this.f8665a.f8655c.remove(this);
                    throw th;
                }
            }
        } finally {
            f.f.f7817a.e("AndroidMusic", "error while disposing AndroidMusic instance, non-fatal");
        }
    }

    public boolean e() {
        MediaPlayer mediaPlayer = this.f8666b;
        if (mediaPlayer == null) {
            return false;
        }
        try {
            return mediaPlayer.isPlaying();
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public void f() {
        MediaPlayer mediaPlayer = this.f8666b;
        if (mediaPlayer == null) {
            return;
        }
        try {
            if (mediaPlayer.isPlaying()) {
                this.f8666b.pause();
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        this.f8668d = false;
    }

    public void g() {
        MediaPlayer mediaPlayer = this.f8666b;
        if (mediaPlayer == null) {
            return;
        }
        try {
            if (mediaPlayer.isPlaying()) {
                return;
            }
            try {
                if (!this.f8667c) {
                    this.f8666b.prepare();
                    this.f8667c = true;
                }
                this.f8666b.start();
            } catch (IOException e8) {
                e8.printStackTrace();
            } catch (IllegalStateException e9) {
                e9.printStackTrace();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
    }
}
