package com.hy.syma.helper;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.hy.hs_fly2.R;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class i implements SoundPool.OnLoadCompleteListener {
    private static i P;
    int A;
    int B;
    int C;
    int D;
    int E;
    int F;
    int G;
    int H;
    int I;
    int J;
    String O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SoundPool f5835a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f5843i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AudioManager f5844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handler f5845k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private SettingHelper f5846l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private t4.f f5847m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f5848n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f5849o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f5850p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f5851q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f5852r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f5853s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f5854t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f5855u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f5856v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f5857w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f5858x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f5859y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f5860z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5836b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5837c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5838d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5839e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5840f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5841g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5842h = false;
    public int K = -1;
    private LinkedBlockingQueue L = new LinkedBlockingQueue();
    private boolean M = false;
    Map N = new HashMap();

    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
        }
    }

    private class b extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!i.this.M) {
                try {
                    i.this.f5835a.play(((Integer) i.this.L.take()).intValue(), 1.0f, 1.0f, 0, 0, 1.0f);
                    try {
                        Thread.sleep(((Integer) i.this.N.get(r0)).intValue());
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                } catch (InterruptedException e9) {
                    e9.printStackTrace();
                    return;
                }
            }
        }

        private b() {
        }
    }

    public i(Context context) {
        this.f5843i = context;
        this.f5846l = SettingHelper.O(context);
        this.f5847m = t4.f.p(context);
        SoundPool soundPool = new SoundPool(16, 3, 0);
        this.f5835a = soundPool;
        soundPool.setOnLoadCompleteListener(this);
        this.f5844j = (AudioManager) context.getSystemService("audio");
        new b().start();
        this.f5845k = new a(Looper.getMainLooper());
    }

    public static synchronized i e(Context context) {
        try {
            if (P == null) {
                P = new i(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return P;
    }

    private int f(Context context, int i7) {
        try {
            Uri uri = Uri.parse("android.resource://" + context.getPackageName() + "/" + i7);
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(context, uri);
            mediaPlayer.setAudioStreamType(3);
            mediaPlayer.prepare();
            return mediaPlayer.getDuration();
        } catch (IOException e8) {
            e8.printStackTrace();
            return 0;
        }
    }

    private int g(Context context, String str) {
        try {
            Uri uriFromFile = Uri.fromFile(new File(str));
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(context, uriFromFile);
            mediaPlayer.setAudioStreamType(3);
            mediaPlayer.prepare();
            return mediaPlayer.getDuration();
        } catch (IOException e8) {
            e8.printStackTrace();
            return 0;
        }
    }

    private Integer[] i(SoundPool soundPool, Context context, int i7) {
        return new Integer[]{Integer.valueOf(soundPool.load(context, i7, 1)), Integer.valueOf(f(context, i7))};
    }

    private Integer[] j(SoundPool soundPool, String str) {
        return new Integer[]{Integer.valueOf(soundPool.load(str, 1)), Integer.valueOf(g(this.f5843i, str))};
    }

    public void A() {
        if (this.f5846l.D0()) {
            k(this.f5857w);
        }
    }

    public void B() {
        if (this.f5846l.D0()) {
            k(this.D);
        }
    }

    public void C() {
        if (this.f5846l.D0()) {
            k(this.J);
        }
    }

    public void D() {
        this.M = true;
        int i7 = this.f5836b;
        if (i7 != -1) {
            this.f5835a.unload(i7);
            this.f5835a.release();
            this.f5836b = -1;
        }
        int i8 = this.f5838d;
        if (i8 != -1) {
            this.f5835a.unload(i8);
            this.f5835a.release();
            this.f5838d = -1;
        }
        int i9 = this.f5837c;
        if (i9 != -1) {
            this.f5835a.unload(i9);
            this.f5835a.release();
            this.f5837c = -1;
        }
        int i10 = this.f5839e;
        if (i10 != -1) {
            this.f5835a.unload(i10);
            this.f5835a.release();
            this.f5839e = -1;
        }
        int i11 = this.f5841g;
        if (i11 != -1) {
            this.f5835a.unload(i11);
            this.f5835a.release();
            this.f5841g = -1;
        }
        P = null;
    }

    public void d() {
        this.L.clear();
    }

    public void h() {
        if (this.f5836b == -1) {
            this.N.clear();
            Integer[] numArrI = i(this.f5835a, this.f5843i, R.raw.camera);
            this.N.put(numArrI[0], numArrI[1]);
            this.f5836b = numArrI[0].intValue();
            Integer[] numArrI2 = i(this.f5835a, this.f5843i, R.raw.button);
            this.N.put(numArrI2[0], numArrI2[1]);
            this.f5837c = numArrI2[0].intValue();
            Integer[] numArrI3 = i(this.f5835a, this.f5843i, R.raw.alarm);
            this.N.put(numArrI3[0], numArrI3[1]);
            this.f5838d = numArrI3[0].intValue();
            Integer[] numArrI4 = i(this.f5835a, this.f5843i, R.raw.fly);
            this.N.put(numArrI4[0], numArrI4[1]);
            this.f5839e = numArrI4[0].intValue();
            Integer[] numArrI5 = i(this.f5835a, this.f5843i, R.raw.du);
            this.N.put(numArrI5[0], numArrI5[1]);
            this.f5841g = numArrI5[0].intValue();
            String language = SettingHelper.p(this.f5843i).getLanguage();
            this.O = language;
            if (language.equals("zh")) {
                Integer[] numArrI6 = i(this.f5835a, this.f5843i, R.raw.cn_update_home_locat);
                this.N.put(numArrI6[0], numArrI6[1]);
                this.K = numArrI6[0].intValue();
                Integer[] numArrJ = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/GPS模式.mp3");
                this.N.put(numArrJ[0], numArrJ[1]);
                this.f5848n = numArrJ[0].intValue();
                Integer[] numArrJ2 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/GPS信号弱.mp3");
                this.N.put(numArrJ2[0], numArrJ2[1]);
                this.f5849o = numArrJ2[0].intValue();
                Integer[] numArrJ3 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/把飞机放在水平面.mp3");
                this.N.put(numArrJ3[0], numArrJ3[1]);
                this.f5850p = numArrJ3[0].intValue();
                Integer[] numArrJ4 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/到达高度限制.mp3");
                this.N.put(numArrJ4[0], numArrJ4[1]);
                this.f5851q = numArrJ4[0].intValue();
                Integer[] numArrJ5 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/到达距离限制.mp3");
                this.N.put(numArrJ5[0], numArrJ5[1]);
                this.f5852r = numArrJ5[0].intValue();
                Integer[] numArrJ6 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/返回起飞点.mp3");
                this.N.put(numArrJ6[0], numArrJ6[1]);
                this.f5853s = numArrJ6[0].intValue();
                Integer[] numArrJ7 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/飞行.mp3");
                this.N.put(numArrJ7[0], numArrJ7[1]);
                this.f5854t = numArrJ7[0].intValue();
                Integer[] numArrJ8 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/跟随.mp3");
                this.N.put(numArrJ8[0], numArrJ8[1]);
                this.f5855u = numArrJ8[0].intValue();
                Integer[] numArrJ9 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/降落.mp3");
                this.N.put(numArrJ9[0], numArrJ9[1]);
                this.f5856v = numArrJ9[0].intValue();
                Integer[] numArrJ10 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/开始环绕.mp3");
                this.N.put(numArrJ10[0], numArrJ10[1]);
                this.f5857w = numArrJ10[0].intValue();
                Integer[] numArrJ11 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/可以起飞.mp3");
                this.N.put(numArrJ11[0], numArrJ11[1]);
                this.f5858x = numArrJ11[0].intValue();
                Integer[] numArrJ12 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/取消跟随.mp3");
                this.N.put(numArrJ12[0], numArrJ12[1]);
                this.f5859y = numArrJ12[0].intValue();
                Integer[] numArrJ13 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/取消环绕.mp3");
                this.N.put(numArrJ13[0], numArrJ13[1]);
                this.f5860z = numArrJ13[0].intValue();
                Integer[] numArrJ14 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/取消降落.mp3");
                this.N.put(numArrJ14[0], numArrJ14[1]);
                this.A = numArrJ14[0].intValue();
                Integer[] numArrJ15 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/手机GPS信号弱.mp3");
                this.N.put(numArrJ15[0], numArrJ15[1]);
                this.B = numArrJ15[0].intValue();
                Integer[] numArrJ16 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/水平校准成功.mp3");
                this.N.put(numArrJ16[0], numArrJ16[1]);
                this.C = numArrJ16[0].intValue();
                Integer[] numArrJ17 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/停止返航.mp3");
                this.N.put(numArrJ17[0], numArrJ17[1]);
                this.D = numArrJ17[0].intValue();
                Integer[] numArrJ18 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/无人机电压低.mp3");
                this.N.put(numArrJ18[0], numArrJ18[1]);
                this.E = numArrJ18[0].intValue();
                Integer[] numArrJ19 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/正在搜索GPS信号.mp3");
                this.N.put(numArrJ19[0], numArrJ19[1]);
                this.F = numArrJ19[0].intValue();
                Integer[] numArrJ20 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/指南针受到干扰.mp3");
                this.N.put(numArrJ20[0], numArrJ20[1]);
                this.G = numArrJ20[0].intValue();
                Integer[] numArrJ21 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/姿态模式.mp3");
                this.N.put(numArrJ21[0], numArrJ21[1]);
                this.H = numArrJ21[0].intValue();
                Integer[] numArrJ22 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/指南针校准成功.mp3");
                this.N.put(numArrJ22[0], numArrJ22[1]);
                this.I = numArrJ22[0].intValue();
                Integer[] numArrJ23 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/chinese_unlock.m4a");
                this.N.put(numArrJ23[0], numArrJ23[1]);
                this.J = numArrJ23[0].intValue();
                return;
            }
            if (this.O.equals("de")) {
                Integer[] numArrI7 = i(this.f5835a, this.f5843i, R.raw.return_point_refreshed);
                this.N.put(numArrI7[0], numArrI7[1]);
                this.K = numArrI7[0].intValue();
                Integer[] numArrJ24 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_GPS模式.aac");
                this.N.put(numArrJ24[0], numArrJ24[1]);
                this.f5848n = numArrJ24[0].intValue();
                Integer[] numArrJ25 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/GPS信号弱.mp3");
                this.N.put(numArrJ25[0], numArrJ25[1]);
                this.f5849o = numArrJ25[0].intValue();
                Integer[] numArrJ26 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_把飞机放在水平地面上.aac");
                this.N.put(numArrJ26[0], numArrJ26[1]);
                this.f5850p = numArrJ26[0].intValue();
                Integer[] numArrJ27 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_到达高度限制.aac");
                this.N.put(numArrJ27[0], numArrJ27[1]);
                this.f5851q = numArrJ27[0].intValue();
                Integer[] numArrJ28 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_到达距离限制.aac");
                this.N.put(numArrJ28[0], numArrJ28[1]);
                this.f5852r = numArrJ28[0].intValue();
                Integer[] numArrJ29 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_返回起飞点.aac");
                this.N.put(numArrJ29[0], numArrJ29[1]);
                this.f5853s = numArrJ29[0].intValue();
                Integer[] numArrJ30 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_飞行.aac");
                this.N.put(numArrJ30[0], numArrJ30[1]);
                this.f5854t = numArrJ30[0].intValue();
                Integer[] numArrJ31 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_跟随.aac");
                this.N.put(numArrJ31[0], numArrJ31[1]);
                this.f5855u = numArrJ31[0].intValue();
                Integer[] numArrJ32 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_降落.aac");
                this.N.put(numArrJ32[0], numArrJ32[1]);
                this.f5856v = numArrJ32[0].intValue();
                Integer[] numArrJ33 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_开始环绕.aac");
                this.N.put(numArrJ33[0], numArrJ33[1]);
                this.f5857w = numArrJ33[0].intValue();
                Integer[] numArrJ34 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_可以起飞.aac");
                this.N.put(numArrJ34[0], numArrJ34[1]);
                this.f5858x = numArrJ34[0].intValue();
                Integer[] numArrJ35 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_取消跟随.aac");
                this.N.put(numArrJ35[0], numArrJ35[1]);
                this.f5859y = numArrJ35[0].intValue();
                Integer[] numArrJ36 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_取消环绕.aac");
                this.N.put(numArrJ36[0], numArrJ36[1]);
                this.f5860z = numArrJ36[0].intValue();
                Integer[] numArrJ37 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_取消降落.aac");
                this.N.put(numArrJ37[0], numArrJ37[1]);
                this.A = numArrJ37[0].intValue();
                Integer[] numArrJ38 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_手机信号弱.aac");
                this.N.put(numArrJ38[0], numArrJ38[1]);
                this.B = numArrJ38[0].intValue();
                Integer[] numArrJ39 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_水平校准成功.aac");
                this.N.put(numArrJ39[0], numArrJ39[1]);
                this.C = numArrJ39[0].intValue();
                Integer[] numArrJ40 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_停止返回起飞点.aac");
                this.N.put(numArrJ40[0], numArrJ40[1]);
                this.D = numArrJ40[0].intValue();
                Integer[] numArrJ41 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_无人机电池电量低.aac");
                this.N.put(numArrJ41[0], numArrJ41[1]);
                this.E = numArrJ41[0].intValue();
                Integer[] numArrJ42 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_正在搜索GPS信号.aac");
                this.N.put(numArrJ42[0], numArrJ42[1]);
                this.F = numArrJ42[0].intValue();
                Integer[] numArrJ43 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_指南针故障需手动返航和降落.aac");
                this.N.put(numArrJ43[0], numArrJ43[1]);
                this.G = numArrJ43[0].intValue();
                Integer[] numArrJ44 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_姿态模式.aac");
                this.N.put(numArrJ44[0], numArrJ44[1]);
                this.H = numArrJ44[0].intValue();
                Integer[] numArrJ45 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_指南针校准成功.aac");
                this.N.put(numArrJ45[0], numArrJ45[1]);
                this.I = numArrJ45[0].intValue();
                Integer[] numArrJ46 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/de_解锁.aac");
                this.N.put(numArrJ46[0], numArrJ46[1]);
                this.J = numArrJ46[0].intValue();
                return;
            }
            Integer[] numArrI8 = i(this.f5835a, this.f5843i, R.raw.return_point_refreshed);
            this.N.put(numArrI8[0], numArrI8[1]);
            this.K = numArrI8[0].intValue();
            Integer[] numArrJ47 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/GPS模式.mp3");
            this.N.put(numArrJ47[0], numArrJ47[1]);
            this.f5849o = numArrJ47[0].intValue();
            Integer[] numArrJ48 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/hint_gps_mode.mp3");
            this.N.put(numArrJ48[0], numArrJ48[1]);
            this.f5848n = numArrJ48[0].intValue();
            Integer[] numArrJ49 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Place_the_drone_in_a_horizontal_plane_to_calibrate_the_posture.mp3");
            this.N.put(numArrJ49[0], numArrJ49[1]);
            this.f5850p = numArrJ49[0].intValue();
            Integer[] numArrJ50 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/hint_height_limited.mp3");
            this.N.put(numArrJ50[0], numArrJ50[1]);
            this.f5851q = numArrJ50[0].intValue();
            Integer[] numArrJ51 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/hint_distance_limited.mp3");
            this.N.put(numArrJ51[0], numArrJ51[1]);
            this.f5852r = numArrJ51[0].intValue();
            Integer[] numArrJ52 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/hint_return_home.mp3");
            this.N.put(numArrJ52[0], numArrJ52[1]);
            this.f5853s = numArrJ52[0].intValue();
            Integer[] numArrJ53 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/hint_fly.mp3");
            this.N.put(numArrJ53[0], numArrJ53[1]);
            this.f5854t = numArrJ53[0].intValue();
            Integer[] numArrJ54 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Following.mp3");
            this.N.put(numArrJ54[0], numArrJ54[1]);
            this.f5855u = numArrJ54[0].intValue();
            Integer[] numArrJ55 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Land.mp3");
            this.N.put(numArrJ55[0], numArrJ55[1]);
            this.f5856v = numArrJ55[0].intValue();
            Integer[] numArrJ56 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Start_circling.mp3");
            this.N.put(numArrJ56[0], numArrJ56[1]);
            this.f5857w = numArrJ56[0].intValue();
            Integer[] numArrJ57 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Ready_to_fly.mp3");
            this.N.put(numArrJ57[0], numArrJ57[1]);
            this.f5858x = numArrJ57[0].intValue();
            Integer[] numArrJ58 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Stop_GPS_Follow.mp3");
            this.N.put(numArrJ58[0], numArrJ58[1]);
            this.f5859y = numArrJ58[0].intValue();
            Integer[] numArrJ59 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Stop_circling.mp3");
            this.N.put(numArrJ59[0], numArrJ59[1]);
            this.f5860z = numArrJ59[0].intValue();
            Integer[] numArrJ60 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Stop_landing.mp3");
            this.N.put(numArrJ60[0], numArrJ60[1]);
            this.A = numArrJ60[0].intValue();
            Integer[] numArrJ61 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Phone_GPS_signal_too_weak.mp3");
            this.N.put(numArrJ61[0], numArrJ61[1]);
            this.B = numArrJ61[0].intValue();
            Integer[] numArrJ62 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Vertical_calibration_okay.mp3");
            this.N.put(numArrJ62[0], numArrJ62[1]);
            this.C = numArrJ62[0].intValue();
            Integer[] numArrJ63 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/hint_stop_return_home.mp3");
            this.N.put(numArrJ63[0], numArrJ63[1]);
            this.D = numArrJ63[0].intValue();
            Integer[] numArrJ64 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Low_battery.mp3");
            this.N.put(numArrJ64[0], numArrJ64[1]);
            this.E = numArrJ64[0].intValue();
            Integer[] numArrJ65 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Waiting_for_GPS_signal.mp3");
            this.N.put(numArrJ65[0], numArrJ65[1]);
            this.F = numArrJ65[0].intValue();
            Integer[] numArrJ66 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/hint_compass_fault_alert.mp3");
            this.N.put(numArrJ66[0], numArrJ66[1]);
            this.G = numArrJ66[0].intValue();
            Integer[] numArrJ67 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/hint_attitude_mode.mp3");
            this.N.put(numArrJ67[0], numArrJ67[1]);
            this.H = numArrJ67[0].intValue();
            Integer[] numArrJ68 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/Compass_calibration_successful.mp3");
            this.N.put(numArrJ68[0], numArrJ68[1]);
            this.I = numArrJ68[0].intValue();
            Integer[] numArrJ69 = j(this.f5835a, this.f5843i.getFilesDir().toString() + "/sound/en_unlock.m4a");
            this.N.put(numArrJ69[0], numArrJ69[1]);
            this.J = numArrJ69[0].intValue();
        }
    }

    public void k(int i7) {
        if (i7 == this.f5837c) {
            this.f5835a.play(i7, 1.0f, 1.0f, 1, 0, 1.0f);
            return;
        }
        try {
            if (this.L.size() > 5) {
                d();
            }
            this.L.put(Integer.valueOf(i7));
        } catch (InterruptedException e8) {
            e8.printStackTrace();
        }
    }

    public void l() {
        if (this.f5846l.D0()) {
            k(this.H);
        }
    }

    public void m() {
        if (this.f5846l.D0()) {
            k(this.E);
        }
    }

    public void n() {
        if (this.f5846l.D0()) {
            k(this.f5858x);
        }
    }

    public void o() {
        if (this.f5846l.D0()) {
            k(this.f5860z);
        }
    }

    @Override // android.media.SoundPool.OnLoadCompleteListener
    public void onLoadComplete(SoundPool soundPool, int i7, int i8) {
        this.f5842h = true;
        this.f5845k.sendEmptyMessage(0);
    }

    public void p() {
        if (this.f5846l.D0()) {
            k(this.f5859y);
        }
    }

    public void q() {
        if (this.f5846l.D0()) {
            k(this.A);
        }
    }

    public void r() {
        if (this.f5846l.D0()) {
            k(this.I);
        }
    }

    public void s() {
        if (this.f5846l.D0()) {
            k(this.f5854t);
        }
    }

    public void t() {
        if (this.f5846l.D0()) {
            k(this.f5855u);
        }
    }

    public void u() {
        if (this.f5846l.D0()) {
            k(this.f5853s);
        }
    }

    public void v() {
        if (this.f5846l.D0()) {
            k(this.f5848n);
        }
    }

    public void w() {
        if (this.f5846l.D0()) {
            k(this.C);
        }
    }

    public void x() {
        if (this.f5846l.D0()) {
            k(this.f5856v);
        }
    }

    public void y() {
        if (this.f5846l.D0()) {
            k(this.f5852r);
        }
    }

    public void z() {
        if (this.f5846l.D0()) {
            k(this.f5851q);
        }
    }
}
