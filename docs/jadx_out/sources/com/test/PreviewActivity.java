package com.test;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.hy.lglib.R$id;
import com.hy.lglib.R$layout;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import com.lgQxView.LgHwEncoderCallback;
import com.lgQxView.LgVideoView;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class PreviewActivity extends AppCompatActivity implements lgPro.Callback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static SimpleDateFormat f7134h = new SimpleDateFormat("yyyyMMddHHmmssSS", Locale.ENGLISH);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LgVideoView f7135a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f7137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f7138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7139e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f7141g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lgPro f7136b = lxSigPro.getLogicInstance();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f7140f = new Handler();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PreviewActivity.this.f0();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PreviewActivity.this.f7139e) {
                PreviewActivity.this.h0();
            } else {
                PreviewActivity.this.g0();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(PreviewActivity.this, "拍照成功", 0).show();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7145a;

        d(String str) {
            this.f7145a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f7145a;
            if (str != null) {
                e.b.b(PreviewActivity.this, str);
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (PreviewActivity.this.f7141g != null) {
                PreviewActivity previewActivity = PreviewActivity.this;
                e.b.c(previewActivity, previewActivity.f7141g);
            }
        }
    }

    class f implements LgHwEncoderCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f7148a;

        f(String str) {
            this.f7148a = str;
        }

        @Override // com.lgQxView.LgHwEncoderCallback
        public void lgHwEncoderH264(byte[] bArr, long j7, int i7) {
            if (bArr == null) {
                return;
            }
            Log.d("lgHwEncoderH264", "keyFrame: " + i7 + "  pts:" + j7 + " us  recstate:" + PreviewActivity.this.f7136b.RecState() + "  " + PreviewActivity.this.f7136b.RecMode());
            if (PreviewActivity.this.f7136b.RecState() == 2 && PreviewActivity.this.f7136b.RecMode() == 1) {
                PreviewActivity.this.f7136b.RecH264(bArr, j7, i7);
            }
        }

        @Override // com.lgQxView.LgHwEncoderCallback
        public void lgHwEncoderSpsPps(byte[] bArr, byte[] bArr2, int i7, int i8) {
            if (bArr == null || bArr2 == null) {
                return;
            }
            if (PreviewActivity.this.f7136b.RecState() == 0) {
                if (PreviewActivity.this.f7136b.SlRecStart(i7, i8, false, this.f7148a, 0) == 0) {
                    PreviewActivity.this.f7136b.RecSpsPps(bArr, bArr2);
                }
                PreviewActivity.this.d0(this.f7148a + ".pic");
                return;
            }
            Log.e("lgHwEncoderSpsPps", "mPro.RecState() :" + PreviewActivity.this.f7136b.RecState() + "  w:" + i7 + "  h:" + i8);
        }

        @Override // com.lgQxView.LgHwEncoderCallback
        public void lgHwEncoderStop() {
            if (PreviewActivity.this.f7136b.RecState() != 0) {
                Log.d("lgHwEncoderStop", "停止录像:" + PreviewActivity.this.f7136b.RecStop());
            }
        }
    }

    private String b0(boolean z7) {
        Date date = new Date();
        if (Build.VERSION.SDK_INT < 29) {
            lgPro.createDir(lgPro.getLCPath(this));
            if (z7) {
                return lgPro.getLCPath(this) + f7134h.format(date) + ".mp4";
            }
            return lgPro.getLCPath(this) + f7134h.format(date) + ".jpg";
        }
        if (z7) {
            return getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/" + f7134h.format(date) + ".mp4";
        }
        return getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/" + f7134h.format(date) + ".jpg";
    }

    private int c0(String str) {
        if (this.f7136b.CntState() != 5 || this.f7136b.PlayState() != 1 || this.f7136b.lastFrame == null || TextUtils.isEmpty(str)) {
            return -2;
        }
        if (this.f7135a.getRecordState() != 0) {
            return -1;
        }
        this.f7135a.startLRecord(1280, 720, new f(str));
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int d0(String str) {
        long jCapture;
        if (this.f7136b.CntState() != 5 || this.f7136b.PlayState() != 1 || this.f7136b.lastFrame == null || TextUtils.isEmpty(str)) {
            return -2;
        }
        lgPro lgpro = this.f7136b;
        lgPro.lgFrameInFo lgframeinfo = lgpro.lastFrame;
        int i7 = lgframeinfo.FrameType;
        if (i7 == 2) {
            jCapture = lgpro.Capture(1280, 720, str);
        } else {
            if (i7 == 1) {
                byte[] bArr = lgframeinfo.FrameBuf;
                i0(this, BitmapFactory.decodeByteArray(bArr, 0, bArr.length), str);
            } else {
                this.f7135a.takeScreenshot(1280, 720, str, true);
            }
            jCapture = -1;
        }
        return (int) jCapture;
    }

    private void e0(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f0() {
        if (this.f7136b.CntState() == 5 && this.f7136b.PlayState() == 1) {
            lgPro lgpro = this.f7136b;
            if (lgpro.lastFrame == null) {
                return;
            }
            int iSdCarIsFull = lgpro.sdCarIsFull();
            Log.d("Main", "issdfull==" + iSdCarIsFull);
            String strB0 = b0(false);
            new Date();
            lgPro.createDir(lgPro.getLCPath(this));
            if (d0(strB0) == 0) {
                new Handler().postDelayed(new c(), iSdCarIsFull == 1 ? 500L : 0L);
            }
            this.f7140f.postDelayed(new d(strB0), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void g0() {
        lgPro lgpro = this.f7136b;
        if (lgpro != null && lgpro.CntState() == 5 && this.f7136b.PlayState() == 1) {
            this.f7136b.sdCarIsFull();
            this.f7141g = null;
            new Date();
            lgPro.createDir(lgPro.getLCPath(this));
            String strB0 = b0(true);
            this.f7141g = strB0;
            c0(strB0);
            this.f7138d.setText("停止录像");
            this.f7139e = true;
            d0(this.f7141g + ".pic");
            return;
        }
        Toast.makeText(this, "未连接图传", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void h0() {
        try {
            lgPro lgpro = this.f7136b;
            if (lgpro != null) {
                lgpro.SdRecode(false);
            }
            if (this.f7135a.getRecordState() != 0) {
                this.f7135a.stopRecord();
                sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + this.f7141g)));
            }
            this.f7140f.postDelayed(new e(), 800L);
            this.f7139e = false;
            this.f7138d.setText("开始录像");
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void i0(PreviewActivity previewActivity, Bitmap bitmap, String str) {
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
        previewActivity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + str)));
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
        Log.e("连接状态", "连接: " + i7);
        if (i7 == 5) {
            lgpro.StPlay(-1);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.activity_preview);
        this.f7135a = (LgVideoView) findViewById(R$id.LgVideoView);
        this.f7137c = (Button) findViewById(R$id.PhotoBtn);
        this.f7138d = (Button) findViewById(R$id.RecBtn);
        this.f7137c.setOnClickListener(new a());
        this.f7138d.setOnClickListener(new b());
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onDevInFoCbk(lgPro lgpro, lgPro.lgDevInFo lgdevinfo) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onDlStateCbk(lgPro lgpro, int i7, lgPro.lgDlState lgdlstate) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onFileListCbk(lgPro lgpro, int i7, int i8, lgPro.lgFileItem[] lgfileitemArr) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onHwInFoCbk(lgPro lgpro, lgPro.lgHwInFo lghwinfo) {
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f7136b.SetDevId();
        lgPro lgpro = this.f7136b;
        lgpro.Interface = this;
        lgpro.Connect("172.16.11.1");
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
        e0(bArr);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.f7135a.getRecordState() != 0) {
            this.f7135a.stopRecord();
        }
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onStreamCbk(lgPro lgpro, lgPro.lgFrameInFo lgframeinfo) {
        LgVideoView lgVideoView;
        if (lgpro == null || lgframeinfo == null || this.f7135a == null) {
            return;
        }
        Log.d("onstreamcbk", "回传数据流" + lgframeinfo.toString());
        int i7 = lgframeinfo.FrameType;
        if (i7 == 0) {
            this.f7135a.feedH264(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H, lgframeinfo.Pts);
            return;
        }
        if (i7 == 1) {
            LgVideoView lgVideoView2 = this.f7135a;
            byte[] bArr = lgframeinfo.FrameBuf;
            lgVideoView2.feedJPEG(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } else if (i7 == 2) {
            this.f7135a.feedYUV420(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H);
        } else {
            if (i7 != 3 || (lgVideoView = this.f7135a) == null) {
                return;
            }
            lgVideoView.feedH265(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H, lgframeinfo.Pts);
        }
    }
}
