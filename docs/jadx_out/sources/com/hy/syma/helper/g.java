package com.hy.syma.helper;

import android.content.Context;
import android.media.MediaPlayer;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static g f5826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static MediaPlayer f5827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Context f5828d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5829a;

    class a implements MediaPlayer.OnPreparedListener {
        a() {
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            mediaPlayer.start();
        }
    }

    public static g a(Context context) {
        if (f5826b == null) {
            f5828d = context;
            f5826b = new g();
            f5827c = new MediaPlayer();
        }
        return f5826b;
    }

    public void b() {
        if (f5827c.isPlaying()) {
            f5827c.pause();
        }
    }

    public void c(String str) {
        f5827c.reset();
        try {
            Log.i("setDataSource", "setDataSource:" + str);
            f5827c.setDataSource(str);
            f5827c.prepareAsync();
            f5827c.setLooping(true);
            f5827c.setOnPreparedListener(new a());
            this.f5829a = str;
        } catch (IOException e8) {
            e8.printStackTrace();
        }
    }

    public void d() {
        if (f5827c.isPlaying()) {
            f5827c.stop();
            f5827c.release();
        }
    }
}
