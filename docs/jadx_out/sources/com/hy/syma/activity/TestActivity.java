package com.hy.syma.activity;

import android.content.Context;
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
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.hy.hs_fly2.R;
import com.lgGlView.lgHwEncoder;
import com.lgGlView.lgXxhView;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import com.lxWiFiUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TestActivity extends AppCompatActivity implements lgPro.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static SimpleDateFormat f4956j = new SimpleDateFormat("yyyyMMddHHmmssSS", Locale.ENGLISH);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private lgXxhView f4957a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f4960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f4961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f4962f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f4964h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lgPro f4958b = lxSigPro.getLogicInstance();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private lxWiFiUtil f4959c = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f4963g = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4965i = false;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TestActivity.this.h0();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TestActivity.this.f4962f) {
                TestActivity.this.j0();
            } else {
                TestActivity.this.i0();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(TestActivity.this, "拍照成功", 0).show();
        }
    }

    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4969a;

        d(String str) {
            this.f4969a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f4969a;
            if (str != null) {
                e.b.b(TestActivity.this, str);
            }
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TestActivity.this.f4964h != null) {
                TestActivity testActivity = TestActivity.this;
                e.b.c(testActivity, testActivity.f4964h);
            }
        }
    }

    class f implements lgHwEncoder.lgHwEncoderInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4972a;

        f(String str) {
            this.f4972a = str;
        }

        @Override // com.lgGlView.lgHwEncoder.lgHwEncoderInterface
        public void lgHwEncoderH264(byte[] bArr, long j7, int i7) {
            if (bArr == null) {
                return;
            }
            Log.d("lgHwEncoderH264", "keyFrame: " + i7 + "  pts:" + j7 + " us  recstate:" + TestActivity.this.f4958b.RecState() + "  " + TestActivity.this.f4958b.RecMode());
            if (TestActivity.this.f4958b.RecState() == 2 && TestActivity.this.f4958b.RecMode() == 1) {
                TestActivity.this.f4958b.RecH264(bArr, j7, i7);
            }
        }

        @Override // com.lgGlView.lgHwEncoder.lgHwEncoderInterface
        public void lgHwEncoderSpsPps(byte[] bArr, byte[] bArr2, int i7, int i8) {
            if (bArr == null || bArr2 == null) {
                return;
            }
            if (TestActivity.this.f4958b.RecState() == 0) {
                if (TestActivity.this.f4958b.SlRecStart(i7, i8, false, this.f4972a, 0) == 0) {
                    TestActivity.this.f4958b.RecSpsPps(bArr, bArr2);
                }
                TestActivity.this.f0(this.f4972a + ".pic");
                return;
            }
            Log.e("lgHwEncoderSpsPps", "mPro.RecState() :" + TestActivity.this.f4958b.RecState() + "  w:" + i7 + "  h:" + i8);
        }

        @Override // com.lgGlView.lgHwEncoder.lgHwEncoderInterface
        public void lgHwEncoderStop() {
            if (TestActivity.this.f4958b.RecState() != 0) {
                Log.d("lgHwEncoderStop", "停止录像:" + TestActivity.this.f4958b.RecStop());
            }
        }
    }

    private boolean b0(String str, int i7, boolean z7) {
        if (ContextCompat.checkSelfPermission(this, str) == 0) {
            return true;
        }
        if (z7) {
            ActivityCompat.requestPermissions(this, new String[]{str}, i7);
        }
        return false;
    }

    private String d0(boolean z7) {
        Date date = new Date();
        if (Build.VERSION.SDK_INT < 29) {
            lgPro.createDir(lgPro.getLCPath(this));
            if (z7) {
                return lgPro.getLCPath(this) + f4956j.format(date) + ".mp4";
            }
            return lgPro.getLCPath(this) + f4956j.format(date) + ".jpg";
        }
        if (z7) {
            return getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/" + f4956j.format(date) + ".mp4";
        }
        return getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath() + "/" + f4956j.format(date) + ".jpg";
    }

    private int e0(String str) {
        if (!c0(true)) {
            return -1;
        }
        if (this.f4958b.CntState() != 5 || this.f4958b.PlayState() != 1 || this.f4958b.lastFrame == null || TextUtils.isEmpty(str)) {
            return -2;
        }
        if (this.f4957a.getRecState() != 0) {
            return -1;
        }
        return this.f4957a.startLRecord(1280, 720, new f(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int f0(String str) {
        long jLxSnapshot;
        if (!c0(true)) {
            return -1;
        }
        if (this.f4958b.CntState() != 5 || this.f4958b.PlayState() != 1 || this.f4958b.lastFrame == null || TextUtils.isEmpty(str)) {
            return -2;
        }
        lgPro lgpro = this.f4958b;
        lgPro.lgFrameInFo lgframeinfo = lgpro.lastFrame;
        int i7 = lgframeinfo.FrameType;
        if (i7 == 2) {
            jLxSnapshot = lgpro.Capture(1920, 1080, str);
        } else if (i7 == 1) {
            byte[] bArr = lgframeinfo.FrameBuf;
            k0(this, BitmapFactory.decodeByteArray(bArr, 0, bArr.length), str);
            jLxSnapshot = -1;
        } else {
            jLxSnapshot = this.f4957a.lxSnapshot(1920, 1080, str);
        }
        return (int) jLxSnapshot;
    }

    private void g0(byte[] bArr) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0() {
        if (this.f4958b.CntState() == 5 && this.f4958b.PlayState() == 1) {
            lgPro lgpro = this.f4958b;
            if (lgpro.lastFrame == null) {
                return;
            }
            int iSdCarIsFull = lgpro.sdCarIsFull();
            Log.d("Main", "issdfull==" + iSdCarIsFull);
            String strD0 = d0(false);
            new Date();
            lgPro.createDir(lgPro.getLCPath(this));
            if (f0(strD0) == 0) {
                new Handler().postDelayed(new c(), iSdCarIsFull == 1 ? 500L : 0L);
            }
            this.f4963g.postDelayed(new d(strD0), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void i0() {
        if (c0(true)) {
            lgPro lgpro = this.f4958b;
            if (lgpro != null && lgpro.CntState() == 5 && this.f4958b.PlayState() == 1) {
                this.f4958b.sdCarIsFull();
                this.f4964h = null;
                new Date();
                lgPro.createDir(lgPro.getLCPath(this));
                String strD0 = d0(true);
                this.f4964h = strD0;
                e0(strD0);
                this.f4961e.setText("停止录像");
                this.f4962f = true;
                f0(this.f4964h + ".pic");
                return;
            }
            Toast.makeText(this, "未连接图传", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void j0() {
        try {
            lgPro lgpro = this.f4958b;
            if (lgpro != null) {
                lgpro.SdRecode(false);
            }
            if (this.f4957a.getRecState() != 0) {
                this.f4957a.stopRecord();
                sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + this.f4964h)));
            }
            this.f4963g.postDelayed(new e(), 800L);
            this.f4962f = false;
            this.f4961e.setText("开始录像");
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void k0(Context context, Bitmap bitmap, String str) {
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

    public boolean c0(boolean z7) {
        if (Build.VERSION.SDK_INT < 33) {
            Log.d("ActMain", "无1111111");
            this.f4965i = b0("android.permission.WRITE_EXTERNAL_STORAGE", 1, z7);
        } else if (ContextCompat.checkSelfPermission(this, "android.permission.READ_MEDIA_IMAGES") == 0) {
            this.f4965i = true;
            Log.d("ActMain", "有");
        } else {
            Log.d("ActMain", "无");
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO"}, 1);
        }
        return this.f4965i;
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
        if (i7 == 5) {
            lxWiFiUtil lxwifiutil = this.f4959c;
            if (lxwifiutil != null) {
                lxwifiutil.f6811d = lxWiFiUtil.q(this);
            }
            lgpro.StPlay(-1);
            Log.i("测试1", "打开流: " + i7);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_test);
        this.f4957a = (lgXxhView) findViewById(R.id.ActStPLaylgXxhViewView);
        this.f4960d = (Button) findViewById(R.id.PhotoBtn);
        this.f4961e = (Button) findViewById(R.id.RecBtn);
        this.f4960d.setOnClickListener(new a());
        this.f4961e.setOnClickListener(new b());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        lxWiFiUtil lxwifiutil = this.f4959c;
        if (lxwifiutil != null) {
            lxwifiutil.r();
        }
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
    protected void onPause() {
        super.onPause();
        lxWiFiUtil lxwifiutil = this.f4959c;
        if (lxwifiutil != null) {
            lxwifiutil.s();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f4958b.SetDevId();
        lgPro lgpro = this.f4958b;
        lgpro.Interface = this;
        lgpro.Connect("172.16.11.1");
        lxWiFiUtil lxwifiutil = this.f4959c;
        if (lxwifiutil != null) {
            lxwifiutil.u();
        }
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
        g0(bArr);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.f4957a.getRecState() != 0) {
            this.f4957a.stopRecord();
        }
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onStreamCbk(lgPro lgpro, lgPro.lgFrameInFo lgframeinfo) {
        lgXxhView lgxxhview;
        if (lgpro == null || lgframeinfo == null || this.f4957a == null) {
            return;
        }
        Log.d("onstreamcbk", "回传数据流" + lgframeinfo.toString() + "  " + lgframeinfo.FrameType);
        int i7 = lgframeinfo.FrameType;
        if (i7 == 0) {
            this.f4957a.lgHwDecoderH264(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H, lgframeinfo.Pts);
            return;
        }
        if (i7 == 1) {
            byte[] bArr = lgframeinfo.FrameBuf;
            this.f4957a.onDrawFrame(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } else if (i7 == 2) {
            this.f4957a.onDrawFrame(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H);
        } else {
            if (i7 != 3 || (lgxxhview = this.f4957a) == null) {
                return;
            }
            lgxxhview.lgHwDecoderH265(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H, lgframeinfo.Pts);
        }
    }
}
