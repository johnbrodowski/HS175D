package x3;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.model.GalleryInfo;
import com.hy.syma.model.l;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.libsdl.app.SDLActivity;
import t4.f;
import t4.q;

/* JADX INFO: loaded from: classes.dex */
public class b extends Thread {
    private static byte[] A = null;
    private static byte[] B = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f12803y = "b";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static byte[] f12804z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Surface f12805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaCodec f12806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MediaCodec.BufferInfo f12807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12809e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f12811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f12813i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12815k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f12818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ArrayList f12819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ArrayList f12820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f12821q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f12824t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private l f12825u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12826v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f12828x;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object f12810f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f12814j = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12816l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f12817m = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f12822r = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f12827w = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f12823s = false;

    public b(Context context, int i7, int i8, boolean z7, l lVar, c cVar, int i9) {
        int i10;
        int i11;
        int i12 = i7;
        this.f12815k = 0;
        this.f12818n = 0;
        this.f12813i = context;
        this.f12812h = z7;
        this.f12825u = lVar;
        this.f12826v = i9;
        this.f12824t = 1000 / i9;
        int i13 = i8;
        i13 = i13 == 1088 ? 1080 : i13;
        try {
            int i14 = ((i12 * i13) * i9) / 10;
            this.f12807c = new MediaCodec.BufferInfo();
            this.f12806b = MediaCodec.createEncoderByType("video/avc");
            Log.i(f12803y, "mEncoder:" + this.f12806b.getName());
            if (this.f12806b.getName().contains("MTK") || this.f12806b.getName().contains("mtk") || this.f12806b.getName().contains("MT") || this.f12806b.getName().contains("mt")) {
                if (i12 > 2000) {
                    i12 = 1920;
                    i13 = 1080;
                }
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i12, i13);
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat.setInteger("bitrate", i14);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", 25);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            this.f12806b.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        } catch (Exception e8) {
            e8.printStackTrace();
            if (i12 > 1920) {
                i10 = 1920;
                i11 = 1080;
            } else {
                i10 = 1280;
                i11 = 720;
            }
            this.f12807c = new MediaCodec.BufferInfo();
            MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/avc", i10, i11);
            mediaFormatCreateVideoFormat2.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat2.setInteger("bitrate", ((i10 * i11) * i9) / 10);
            mediaFormatCreateVideoFormat2.setInteger("frame-rate", 25);
            mediaFormatCreateVideoFormat2.setInteger("i-frame-interval", 1);
            try {
                this.f12806b = MediaCodec.createEncoderByType("video/avc");
            } catch (IOException e9) {
                e9.printStackTrace();
            }
            this.f12806b.configure(mediaFormatCreateVideoFormat2, (Surface) null, (MediaCrypto) null, 1);
            i13 = i11;
            i12 = i10;
        }
        this.f12808d = i12;
        this.f12809e = i13;
        this.f12828x = new byte[((i12 * i13) * 3) / 2];
        Log.i(f12803y, "mEncoder:" + this.f12806b.getCodecInfo().getName() + ";  width:" + i12 + ", height:" + i13);
        this.f12805a = this.f12806b.createInputSurface();
        this.f12815k = 0;
        this.f12818n = 0;
        this.f12819o = new ArrayList();
        this.f12820p = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.f12821q = arrayList;
        arrayList.add(0);
        this.f12806b.start();
    }

    private byte[] e(String str) {
        return t4.c.f(str.substring(str.lastIndexOf("00000001"), str.length()));
    }

    private byte[] h(String str) {
        return t4.c.f(str.substring(str.indexOf("00000001"), str.lastIndexOf("00000001")));
    }

    private void k(byte[] bArr, int i7, int i8) {
        if (this.f12811g == null) {
            String strV = f.p(this.f12813i).v(0);
            this.f12811g = strV;
            if (strV == null) {
                return;
            }
            SDLActivity.onRecordMp4Init(strV, this.f12808d, this.f12809e, this.f12826v);
            byte[] bArr2 = A;
            int length = bArr2.length;
            byte[] bArr3 = B;
            SDLActivity.onRecordSetSPSPPS(bArr2, length, bArr3, bArr3.length);
            this.f12818n++;
            this.f12822r = true;
        }
        SDLActivity.onRecordMp4WriteVideo(bArr, i7, i8);
        this.f12818n++;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(boolean r9) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.b.a(boolean):void");
    }

    public int b() {
        return this.f12816l;
    }

    public int c() {
        return this.f12809e;
    }

    public Surface d() {
        return this.f12805a;
    }

    public int f() {
        return this.f12826v;
    }

    public long g() {
        return System.currentTimeMillis() - this.f12827w;
    }

    public int i() {
        return this.f12808d;
    }

    public void j() {
        Log.d(f12803y, "releasing encoder objects：" + this.f12822r + " " + this.f12812h + " mp4Path：" + this.f12811g + " mp4FrameCount:" + this.f12818n);
        MediaCodec mediaCodec = this.f12806b;
        if (mediaCodec != null) {
            mediaCodec.stop();
            this.f12806b.release();
            this.f12806b = null;
            if (this.f12822r) {
                SDLActivity.onRecordMp4Close();
                File file = new File(this.f12811g);
                this.f12820p.add(new GalleryInfo(1, file.getAbsolutePath(), file.getName(), this.f12824t * ((long) this.f12818n), file.lastModified()));
                q.c(this.f12813i, this.f12811g);
                SettingHelper.O(this.f12813i).j1(this.f12820p);
            }
        }
    }

    public void l() {
        synchronized (this.f12810f) {
            this.f12816l++;
            this.f12810f.notify();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        while (!Thread.interrupted()) {
            try {
                synchronized (this.f12810f) {
                    this.f12810f.wait();
                }
                a(false);
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
        }
        if (this.f12812h) {
            SDLActivity.onRecordMp4WriteAac(this.f12825u.b(), 0, this.f12818n, this.f12826v);
        }
        j();
    }
}
