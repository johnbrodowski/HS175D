package com.hy.syma.bluetooth;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import b3.a;
import com.hy.hs_fly2.R;
import com.hy.syma.bluetooth.a;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.view.SNTextView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Vector;
import s3.j;
import t4.d0;

/* JADX INFO: loaded from: classes.dex */
public class BlueToothMainActivity extends AppCompatActivity implements e3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView f5680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CheckBox f5681b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Context f5683d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.hy.syma.bluetooth.a f5685f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    ImageView f5687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ImageView f5688i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ConstraintLayout f5689j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Vector f5690k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Paint f5692m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Rect f5693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Rect f5694o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private SNTextView f5695p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Bitmap f5699t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private SettingHelper f5700u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    s3.h f5682c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f5684e = BlueToothMainActivity.class.getSimpleName();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Handler f5686g = new a(Looper.getMainLooper());

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f5691l = "SN:1865C000001004208208";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f5696q = 40;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5697r = 30;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f5698s = "123456789";

    class a extends Handler {

        /* JADX INFO: renamed from: com.hy.syma.bluetooth.BlueToothMainActivity$a$a, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0041a implements DialogInterface.OnClickListener {
            DialogInterfaceOnClickListenerC0041a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i7) {
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BlueToothMainActivity.this.f5682c.e() != null) {
                    BlueToothMainActivity.this.f5682c.a();
                }
            }
        }

        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                d0.h(BlueToothMainActivity.this.f5683d, (String) message.obj, 0);
                return;
            }
            if (i7 != 1) {
                if (i7 == 2) {
                    new Thread(new b()).start();
                    BlueToothMainActivity blueToothMainActivity = BlueToothMainActivity.this;
                    blueToothMainActivity.f5680a.setText(blueToothMainActivity.getString(R.string.not_connected));
                    return;
                } else {
                    if (i7 != 3) {
                        return;
                    }
                    d0.g(BlueToothMainActivity.this.getApplicationContext(), (String) message.obj);
                    return;
                }
            }
            int i8 = message.arg1;
            if (i8 == -1) {
                new AlertDialog.Builder(BlueToothMainActivity.this.f5683d).setTitle(BlueToothMainActivity.this.getString(R.string.tip)).setMessage(BlueToothMainActivity.this.getString(R.string.status_fail)).setIcon(R.mipmap.ic_launcher).setPositiveButton(BlueToothMainActivity.this.getString(R.string.ok), new DialogInterfaceOnClickListenerC0041a()).create().show();
                return;
            }
            if (i8 == 1) {
                BlueToothMainActivity blueToothMainActivity2 = BlueToothMainActivity.this;
                Toast.makeText(blueToothMainActivity2.f5683d, blueToothMainActivity2.getString(R.string.status_feed), 0).show();
                return;
            }
            if (i8 == 0) {
                BlueToothMainActivity blueToothMainActivity3 = BlueToothMainActivity.this;
                Toast.makeText(blueToothMainActivity3.f5683d, blueToothMainActivity3.getString(R.string.status_normal), 0).show();
                return;
            }
            if (i8 == -2) {
                BlueToothMainActivity blueToothMainActivity4 = BlueToothMainActivity.this;
                Toast.makeText(blueToothMainActivity4.f5683d, blueToothMainActivity4.getString(R.string.status_out_of_paper), 0).show();
            } else if (i8 == -3) {
                BlueToothMainActivity blueToothMainActivity5 = BlueToothMainActivity.this;
                Toast.makeText(blueToothMainActivity5.f5683d, blueToothMainActivity5.getString(R.string.status_open), 0).show();
            } else if (i8 == -4) {
                BlueToothMainActivity blueToothMainActivity6 = BlueToothMainActivity.this;
                Toast.makeText(blueToothMainActivity6.f5683d, blueToothMainActivity6.getString(R.string.status_overheated), 0).show();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BlueToothMainActivity.this.f5689j.setVisibility(8);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BlueToothMainActivity.this.f5689j.setVisibility(0);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BlueToothMainActivity.this.d0();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BlueToothMainActivity.this.f5682c.e() == null) {
                BlueToothMainActivity blueToothMainActivity = BlueToothMainActivity.this;
                blueToothMainActivity.g0(blueToothMainActivity.getString(R.string.conn_first));
                return;
            }
            try {
                BlueToothMainActivity blueToothMainActivity2 = BlueToothMainActivity.this;
                blueToothMainActivity2.f5690k = s3.g.a(blueToothMainActivity2.f5699t, BlueToothMainActivity.this.f5696q, BlueToothMainActivity.this.f5697r);
                if (BlueToothMainActivity.this.f5682c.e().f(BlueToothMainActivity.this.f5690k)) {
                    BlueToothMainActivity blueToothMainActivity3 = BlueToothMainActivity.this;
                    blueToothMainActivity3.g0(blueToothMainActivity3.getString(R.string.send_success));
                } else {
                    BlueToothMainActivity blueToothMainActivity4 = BlueToothMainActivity.this;
                    blueToothMainActivity4.g0(blueToothMainActivity4.getString(R.string.send_fail));
                }
            } catch (IOException e8) {
                BlueToothMainActivity.this.g0(BlueToothMainActivity.this.getString(R.string.status_error) + e8.getMessage());
            } catch (Exception e9) {
                BlueToothMainActivity.this.g0(BlueToothMainActivity.this.getString(R.string.status_error) + e9.getMessage());
            }
        }
    }

    class f implements a.b {
        f() {
        }

        @Override // com.hy.syma.bluetooth.a.b
        public void a(String... strArr) {
        }

        @Override // com.hy.syma.bluetooth.a.b
        public void b(String... strArr) {
            for (String str : strArr) {
                str.hashCode();
                if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                    BlueToothMainActivity blueToothMainActivity = BlueToothMainActivity.this;
                    j.a(blueToothMainActivity.f5683d, blueToothMainActivity.getString(R.string.no_permission));
                } else if (str.equals("android.permission.READ_EXTERNAL_STORAGE")) {
                    BlueToothMainActivity blueToothMainActivity2 = BlueToothMainActivity.this;
                    j.a(blueToothMainActivity2.f5683d, blueToothMainActivity2.getString(R.string.no_read));
                }
            }
        }
    }

    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                } catch (IOException e8) {
                    BlueToothMainActivity.this.g0(BlueToothMainActivity.this.getString(R.string.print_fail) + e8.getMessage());
                    if (BlueToothMainActivity.this.f5682c.e() != null) {
                        return;
                    }
                } catch (Exception e9) {
                    BlueToothMainActivity.this.g0(BlueToothMainActivity.this.getString(R.string.print_fail) + e9.getMessage());
                    if (BlueToothMainActivity.this.f5682c.e() != null) {
                        return;
                    }
                }
                if (BlueToothMainActivity.this.f5682c.e() == null) {
                    BlueToothMainActivity blueToothMainActivity = BlueToothMainActivity.this;
                    blueToothMainActivity.h0(blueToothMainActivity.getString(R.string.conn_first));
                    if (BlueToothMainActivity.this.f5682c.e() == null) {
                        BlueToothMainActivity.this.f5682c.a();
                        return;
                    }
                    return;
                }
                if (BlueToothMainActivity.this.f5681b.isChecked()) {
                    int iF = BlueToothMainActivity.this.f5682c.f(BlueToothMainActivity.this.f5682c.e().b(), 2000L);
                    if (iF != 0) {
                        Message message = new Message();
                        message.what = 1;
                        message.arg1 = iF;
                        BlueToothMainActivity.this.f5686g.sendMessage(message);
                        if (BlueToothMainActivity.this.f5682c.e() == null) {
                            BlueToothMainActivity.this.f5682c.a();
                            return;
                        }
                        return;
                    }
                }
                BlueToothMainActivity blueToothMainActivity2 = BlueToothMainActivity.this;
                blueToothMainActivity2.g0(blueToothMainActivity2.getString(R.string.send_fail));
                e3.g.b("send result", Boolean.FALSE);
                if (BlueToothMainActivity.this.f5682c.e() != null) {
                    return;
                }
                BlueToothMainActivity.this.f5682c.a();
            } catch (Throwable th) {
                if (BlueToothMainActivity.this.f5682c.e() == null) {
                    BlueToothMainActivity.this.f5682c.a();
                }
                throw th;
            }
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (BlueToothMainActivity.this.f5682c.e() == null) {
                        BlueToothMainActivity blueToothMainActivity = BlueToothMainActivity.this;
                        blueToothMainActivity.h0(blueToothMainActivity.getString(R.string.conn_first));
                        return;
                    }
                    if (BlueToothMainActivity.this.f5681b.isChecked()) {
                        int iF = BlueToothMainActivity.this.f5682c.f(BlueToothMainActivity.this.f5682c.e().b(), 2000L);
                        if (iF != 0) {
                            Message message = new Message();
                            message.what = 1;
                            message.arg1 = iF;
                            BlueToothMainActivity.this.f5686g.sendMessage(message);
                            return;
                        }
                    }
                    try {
                        File file = new File(BlueToothMainActivity.this.f5683d.getExternalCacheDir(), "WalmartFile.pdf");
                        if (!file.exists()) {
                            InputStream inputStreamOpen = BlueToothMainActivity.this.f5683d.getAssets().open("WalmartFile.pdf");
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i7 = inputStreamOpen.read(bArr);
                                if (i7 == -1) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i7);
                                }
                            }
                            inputStreamOpen.close();
                            fileOutputStream.close();
                        }
                        boolean zG = BlueToothMainActivity.this.f5682c.e().g(file, 576, 0, true, true, false, 160);
                        if (zG) {
                            BlueToothMainActivity blueToothMainActivity2 = BlueToothMainActivity.this;
                            blueToothMainActivity2.g0(blueToothMainActivity2.getString(R.string.send_success));
                        } else {
                            BlueToothMainActivity blueToothMainActivity3 = BlueToothMainActivity.this;
                            blueToothMainActivity3.g0(blueToothMainActivity3.getString(R.string.send_fail));
                        }
                        e3.g.b("send result", Boolean.valueOf(zG));
                    } catch (IOException unused) {
                        BlueToothMainActivity blueToothMainActivity4 = BlueToothMainActivity.this;
                        blueToothMainActivity4.h0(blueToothMainActivity4.getString(R.string.pdf_error));
                    }
                } catch (Exception e8) {
                    BlueToothMainActivity.this.g0(BlueToothMainActivity.this.getString(R.string.print_fail) + e8.getMessage());
                }
            } catch (IOException e9) {
                BlueToothMainActivity.this.g0(BlueToothMainActivity.this.getString(R.string.disconnect) + "\n" + BlueToothMainActivity.this.getString(R.string.print_fail) + e9.getMessage());
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BlueToothMainActivity.this.f5682c.e() == null) {
                BlueToothMainActivity blueToothMainActivity = BlueToothMainActivity.this;
                blueToothMainActivity.h0(blueToothMainActivity.getString(R.string.conn_first));
                return;
            }
            try {
                int iF = BlueToothMainActivity.this.f5682c.f(BlueToothMainActivity.this.f5682c.e().b(), 2000L);
                Message message = new Message();
                message.what = 1;
                message.arg1 = iF;
                BlueToothMainActivity.this.f5686g.sendMessage(message);
            } catch (IOException e8) {
                BlueToothMainActivity.this.g0(BlueToothMainActivity.this.getString(R.string.status_error) + e8.getMessage());
            } catch (Exception e9) {
                BlueToothMainActivity.this.g0(BlueToothMainActivity.this.getString(R.string.status_error) + e9.getMessage());
            }
        }
    }

    private void b0(String str) {
        this.f5682c.b(new a.b().t(this.f5683d).s(e3.d.BLUETOOTH).u(str).r(e3.c.TSC).q(this).p());
    }

    private Bitmap c0(int i7, int i8) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        this.f5692m = new Paint();
        Typeface.create(Typeface.MONOSPACE, 0);
        this.f5692m.setTypeface(Typeface.createFromAsset(getAssets(), "fonts/TimesNewRoman.ttf"));
        this.f5692m.setAntiAlias(true);
        this.f5692m.setTextSize(26.0f);
        Log.d(this.f5684e, "println_XML getTextSize:" + this.f5692m.getTextSize());
        this.f5692m.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.f5693n = new Rect();
        this.f5694o = new Rect();
        Paint.FontMetricsInt fontMetricsInt = this.f5692m.getFontMetricsInt();
        int i9 = fontMetricsInt.bottom - fontMetricsInt.top;
        Paint paint = this.f5692m;
        String str = this.f5691l;
        paint.getTextBounds(str, 0, str.length(), this.f5693n);
        Rect rect = this.f5693n;
        int i10 = rect.right;
        int i11 = rect.left;
        int i12 = ((i8 - i9) / 2) - fontMetricsInt.top;
        this.f5692m.setColor(ViewCompat.MEASURED_STATE_MASK);
        canvas.drawText(this.f5691l, 0.0f, i12, this.f5692m);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0() {
        this.f5696q = 50;
        this.f5697r = 10;
        Bitmap bitmapC0 = c0(50 * 8, 10 * 8);
        this.f5699t = bitmapC0;
        this.f5688i.setImageBitmap(bitmapC0);
        this.f5687h.setImageBitmap(this.f5699t);
        Log.d(this.f5684e, "println_XML cm:" + this.f5696q + " " + this.f5697r);
    }

    private void e0() {
        this.f5685f.i(getString(R.string.permission), new f(), "android.permission.READ_EXTERNAL_STORAGE", "android.permission.ACCESS_FINE_LOCATION");
    }

    private void f0() {
        this.f5683d = this;
        this.f5685f = new com.hy.syma.bluetooth.a(this);
        this.f5680a = (TextView) findViewById(R.id.tvState);
        this.f5681b = (CheckBox) findViewById(R.id.swState);
        this.f5682c = s3.h.d();
        this.f5695p = (SNTextView) findViewById(R.id.content_tv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(String str) {
        Message message = new Message();
        message.what = 3;
        message.obj = str;
        this.f5686g.sendMessage(message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(String str) {
        Message message = new Message();
        message.what = 0;
        message.obj = str;
        this.f5686g.sendMessage(message);
    }

    @Override // e3.b
    public void P() {
        Toast.makeText(this.f5683d, getString(R.string.disconnect), 0).show();
        this.f5686g.obtainMessage(2).sendToTarget();
    }

    @Override // e3.b
    public void Q(byte[] bArr) {
    }

    @Override // e3.b
    public void R() {
        this.f5680a.setText(getString(R.string.checking));
    }

    public void blueToothDevices(View view) {
        startActivityForResult(new Intent(this.f5683d, (Class<?>) BlueToothDeviceActivity.class), 0);
    }

    public void checkState(View view) {
        s3.i.d().c(new i());
    }

    public void disconnect(View view) {
        this.f5686g.obtainMessage(2).sendToTarget();
    }

    @Override // e3.b
    public void i() {
        this.f5680a.setText(getString(R.string.conning));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        if (i8 == -1 && i7 == 0) {
            String stringExtra = intent.getStringExtra("address");
            this.f5700u.L0(stringExtra);
            Log.e(this.f5684e, e3.i.a(stringExtra.getBytes()));
            b0(stringExtra);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bluetooth_main);
        this.f5700u = SettingHelper.O(this);
        f0();
        e0();
        this.f5687h = (ImageView) findViewById(R.id.code_img);
        this.f5688i = (ImageView) findViewById(R.id.code_128_img);
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.code_layout);
        this.f5689j = constraintLayout;
        constraintLayout.setOnClickListener(new b());
        this.f5695p.setOnClickListener(new c());
        this.f5695p.post(new d());
        if (this.f5700u.e().equals("")) {
            return;
        }
        b0(this.f5700u.e());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f5682c.e() != null) {
            this.f5682c.a();
        }
        Bitmap bitmap = this.f5699t;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f5699t.recycle();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        this.f5685f.f(i7, strArr, iArr);
    }

    public void print(View view) {
        s3.i.d().c(new g());
    }

    public void printPDF(View view) {
        if (com.hy.syma.bluetooth.a.g(this.f5683d, "android.permission.READ_EXTERNAL_STORAGE")) {
            s3.i.d().c(new h());
        } else {
            j.a(this.f5683d, getString(R.string.no_read));
        }
    }

    @Override // e3.b
    public void r(b3.a aVar) {
        Toast.makeText(this.f5683d, getString(R.string.conn_success), 0).show();
        this.f5680a.setText(aVar.toString());
    }

    public void xml(View view) {
        s3.i.d().c(new e());
    }

    @Override // e3.b
    public void y() {
        Toast.makeText(this.f5683d, getString(R.string.conn_fail), 0).show();
        this.f5686g.obtainMessage(2).sendToTarget();
    }
}
