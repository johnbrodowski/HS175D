package com.hy.syma.helper;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.hy.hs_fly2.R;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import com.lgQxView.LgHwEncoderCallback;
import com.lgQxView.LgVideoView;
import java.io.File;
import java.io.FileOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import org.libsdl.app.SDLActivity;
import t4.c0;
import t4.d0;
import t4.q;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static e f5801d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private lgPro f5802a = lxSigPro.getLogicInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f5803b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Object f5804c = new Object();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f5805a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f5806b;

        a(Context context, String str) {
            this.f5805a = context;
            this.f5806b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            q.b(this.f5805a, this.f5806b);
            d0.f(this.f5805a, R.string.take_photo_success, 0);
        }
    }

    class b implements LgHwEncoderCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f5808a;

        b(String str) {
            this.f5808a = str;
        }

        @Override // com.lgQxView.LgHwEncoderCallback
        public void lgHwEncoderH264(byte[] bArr, long j7, int i7) {
            if (bArr == null) {
                return;
            }
            Log.d("lgHwEncoderH264", "keyFrame: " + i7 + "  pts:" + j7 + " us  recstate:" + e.this.f5802a.RecState() + "  " + e.this.f5802a.RecMode());
            e.this.n(bArr);
        }

        @Override // com.lgQxView.LgHwEncoderCallback
        public void lgHwEncoderSpsPps(byte[] bArr, byte[] bArr2, int i7, int i8) {
            if (bArr == null || bArr2 == null) {
                return;
            }
            e eVar = e.this;
            if (eVar.f5803b == 0) {
                eVar.g(this.f5808a, i7, i8, 30, bArr, bArr2);
            }
        }

        @Override // com.lgQxView.LgHwEncoderCallback
        public void lgHwEncoderStop() {
            SDLActivity.onRecordMp4Close();
            Log.d("lgHwEncoder", "Stop");
        }
    }

    class c implements lgPro.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0044e f5810a;

        c(InterfaceC0044e interfaceC0044e) {
            this.f5810a = interfaceC0044e;
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onBoradCastCbk(lgPro lgpro, lgPro.lgBroadCast lgbroadcast) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onCaptureCbk(lgPro lgpro, int i7, String str) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onCfgCbk(lgPro lgpro, int i7, int i8, String str) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onCntStateCbk(lgPro lgpro, int i7) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onDevInFoCbk(lgPro lgpro, lgPro.lgDevInFo lgdevinfo) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onDlStateCbk(lgPro lgpro, int i7, lgPro.lgDlState lgdlstate) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onFileListCbk(lgPro lgpro, int i7, int i8, lgPro.lgFileItem[] lgfileitemArr) {
            this.f5810a.a(lgfileitemArr);
            synchronized (e.this.f5804c) {
                e.this.f5804c.notify();
            }
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onHwInFoCbk(lgPro lgpro, lgPro.lgHwInFo lghwinfo) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onStreamCbk(lgPro lgpro, lgPro.lgFrameInFo lgframeinfo) {
        }
    }

    class d implements lgPro.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f5812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f5814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f5815d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ File f5816e;

        d(Handler handler, int i7, String str, int i8, File file) {
            this.f5812a = handler;
            this.f5813b = i7;
            this.f5814c = str;
            this.f5815d = i8;
            this.f5816e = file;
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onBoradCastCbk(lgPro lgpro, lgPro.lgBroadCast lgbroadcast) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onCaptureCbk(lgPro lgpro, int i7, String str) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onCfgCbk(lgPro lgpro, int i7, int i8, String str) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onCntStateCbk(lgPro lgpro, int i7) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onDevInFoCbk(lgPro lgpro, lgPro.lgDevInFo lgdevinfo) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onDlStateCbk(lgPro lgpro, int i7, lgPro.lgDlState lgdlstate) {
            if (this.f5812a == null || lgdlstate == null) {
                return;
            }
            int i8 = (int) ((lgdlstate.Receive * 100) / lgdlstate.Size);
            Log.i("LGtest", "SdDlStart type:" + lgdlstate.FType + ", fileName:" + lgdlstate.Name + ", pro:" + i8);
            if (i8 == 100) {
                if (this.f5813b == 0) {
                    t4.i.f(this.f5814c + ".Pic", this.f5814c);
                    t4.i.f(this.f5814c + ".pic", this.f5814c);
                } else {
                    t4.i.f(this.f5814c + "jpg", this.f5814c);
                }
                synchronized (e.this.f5804c) {
                    e.this.f5804c.notify();
                }
            }
            this.f5812a.obtainMessage(this.f5815d, i8, 0, this.f5816e).sendToTarget();
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onFileListCbk(lgPro lgpro, int i7, int i8, lgPro.lgFileItem[] lgfileitemArr) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onHwInFoCbk(lgPro lgpro, lgPro.lgHwInFo lghwinfo) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
        }

        @Override // com.lgProLib.lgPro.Callback
        public void onStreamCbk(lgPro lgpro, lgPro.lgFrameInFo lgframeinfo) {
        }
    }

    /* JADX INFO: renamed from: com.hy.syma.helper.e$e, reason: collision with other inner class name */
    public interface InterfaceC0044e {
        void a(lgPro.lgFileItem[] lgfileitemArr);
    }

    public static synchronized e f() {
        try {
            if (f5801d == null) {
                f5801d = new e();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5801d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str, int i7, int i8, int i9, byte[] bArr, byte[] bArr2) {
        SDLActivity.onRecordMp4Init(str, i7, i8, i9);
        SDLActivity.onRecordSetSPSPPS(bArr, bArr.length, bArr2, bArr2.length);
        this.f5803b++;
    }

    private int h(Context context, LgVideoView lgVideoView, String str) {
        if (this.f5802a.CntState() != 5 || this.f5802a.PlayState() != 1 || this.f5802a.lastFrame == null || TextUtils.isEmpty(str)) {
            return -2;
        }
        if (lgVideoView.getRecordState() != 0) {
            return -1;
        }
        this.f5803b = 0;
        lgVideoView.startLRecord(1280, 720, new b(str));
        return 0;
    }

    private int i(Context context, LgVideoView lgVideoView, String str) {
        long jCapture;
        if (this.f5802a.CntState() != 5 || this.f5802a.PlayState() != 1 || this.f5802a.lastFrame == null || TextUtils.isEmpty(str)) {
            return -2;
        }
        lgPro lgpro = this.f5802a;
        lgPro.lgFrameInFo lgframeinfo = lgpro.lastFrame;
        int i7 = lgframeinfo.FrameType;
        if (i7 == 2) {
            jCapture = lgpro.Capture(3840, 2160, str);
        } else if (i7 == 1) {
            byte[] bArr = lgframeinfo.FrameBuf;
            m(context, BitmapFactory.decodeByteArray(bArr, 0, bArr.length), str);
            jCapture = -1;
        } else {
            lgVideoView.takeScreenshot(3840, 2160, str, true);
            jCapture = 0;
        }
        return (int) jCapture;
    }

    public static void m(Context context, Bitmap bitmap, String str) {
        if (bitmap == null || str == null) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Exception unused) {
        }
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(byte[] bArr) {
        SDLActivity.onRecordMp4WriteVideo(bArr, 0, bArr.length);
        this.f5803b++;
    }

    private void o() {
        String strE = c0.e(System.currentTimeMillis());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cmd", 131072);
            jSONObject.put("result", 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("RealtimeSet", strE);
            jSONObject.put("data", jSONObject2);
            Log.i("LGLive", "updateSystemTime " + jSONObject.toString());
            this.f5802a.SetCfg(lgPro.lgExtendCfg.getKId(), jSONObject.toString());
        } catch (JSONException e8) {
            throw new RuntimeException(e8);
        }
    }

    public synchronized void d(boolean z7, InterfaceC0044e interfaceC0044e) {
        synchronized (this.f5804c) {
            this.f5802a.Interface = new c(interfaceC0044e);
            this.f5802a.GetSdDir(z7 ? 1 : 2);
            try {
                this.f5804c.wait(5000L);
            } catch (InterruptedException e8) {
                throw new RuntimeException(e8);
            }
        }
    }

    public synchronized void e(int i7, String str, String str2, Handler handler, int i8) {
        synchronized (this.f5804c) {
            try {
                Log.i("LGtest", "SdDlStart type:" + i7 + ", fileName:" + str);
                this.f5802a.Interface = new d(handler, i7, str2, i8, new File(str2));
                this.f5802a.SdDlStart(i7, str, str2, 0L);
                try {
                    if (i7 == 0) {
                        this.f5804c.wait(2000L);
                    } else {
                        this.f5804c.wait(30000L);
                    }
                } catch (InterruptedException e8) {
                    throw new RuntimeException(e8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(Context context, LgVideoView lgVideoView, String str) {
        if (this.f5802a.CntState() == 5 && this.f5802a.PlayState() == 1) {
            lgPro lgpro = this.f5802a;
            if (lgpro.lastFrame == null) {
                return;
            }
            Log.d("Main", "issdfull==" + lgpro.sdCarIsFull());
            if (this.f5802a.sdCarIsOnline()) {
                o();
                this.f5802a.SdCapture(1);
            }
            if (i(context, lgVideoView, str) == 0) {
                new Handler().postDelayed(new a(context, str), 1000L);
            }
        }
    }

    public synchronized void k(Context context, LgVideoView lgVideoView, String str) {
        try {
            lgPro lgpro = this.f5802a;
            if (lgpro != null && lgpro.CntState() == 5 && this.f5802a.PlayState() == 1) {
                this.f5802a.sdCarIsFull();
                if (this.f5802a.sdCarIsOnline()) {
                    o();
                    this.f5802a.SdRecode(true);
                }
                h(context, lgVideoView, str);
            }
        } finally {
        }
    }

    public synchronized void l(Context context, LgVideoView lgVideoView, String str) {
        try {
            lgPro lgpro = this.f5802a;
            if (lgpro != null && lgpro.sdCarIsOnline()) {
                this.f5802a.SdRecode(false);
            }
            if (lgVideoView.getRecordState() != 0) {
                lgVideoView.stopRecord();
                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + str)));
            }
            if (str != null) {
                e.b.c(context, str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
