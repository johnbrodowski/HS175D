package com.hy.syma.activity;

import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hy.hs_fly2.R;
import com.hy.syma.model.GalleryInfo;
import com.hy.syma.view.ScaleTextureView;
import d4.b1;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ScalePlayerActivity extends BaseActivity {
    private static boolean E = true;
    private View A;
    private View B;
    private View C;
    private View D;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Surface f4323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ScaleTextureView f4324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f4325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SeekBar f4326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f4327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f4328g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f4329h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f4330i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f4331j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f4332k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MediaPlayer f4333l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b4.a f4335n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r4.c f4336o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PowerManager.WakeLock f4337p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f4338q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList f4341t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList f4342u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f4346y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f4347z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4322a = "NewPlayerActivity";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f4334m = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4339r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4340s = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Handler f4343v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private SurfaceHolder.Callback f4344w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f4345x = new e();

    class a implements MediaPlayer.OnErrorListener {
        a() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i7, int i8) {
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", " onError:" + ScalePlayerActivity.this.f4333l.getDuration());
            }
            ScalePlayerActivity.this.K0();
            ScalePlayerActivity.this.f4343v.removeMessages(0);
            return false;
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4350b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList f4351c;

        b(t3.c cVar, int i7, ArrayList arrayList) {
            this.f4349a = cVar;
            this.f4350b = i7;
            this.f4351c = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScalePlayerActivity.this.f4336o.g(t4.m.h(this.f4349a, this.f4350b, this.f4351c));
        }
    }

    class c extends Handler {
        c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                if (ScalePlayerActivity.this.f4333l != null) {
                    int currentPosition = ScalePlayerActivity.this.f4333l.getCurrentPosition();
                    ScalePlayerActivity scalePlayerActivity = ScalePlayerActivity.this;
                    scalePlayerActivity.H0(currentPosition, scalePlayerActivity.f4333l.getDuration());
                    ScalePlayerActivity.this.f4326e.setProgress(ScalePlayerActivity.this.v0(currentPosition));
                    sendEmptyMessageDelayed(0, 500L);
                    return;
                }
                return;
            }
            if (i7 != 1) {
                return;
            }
            ScalePlayerActivity.this.f4329h.setImageResource(R.drawable.src_play);
            ScalePlayerActivity.this.f4334m = 0;
            ScalePlayerActivity.this.f4343v.removeMessages(0);
            ScalePlayerActivity scalePlayerActivity2 = ScalePlayerActivity.this;
            scalePlayerActivity2.H0(scalePlayerActivity2.f4333l.getDuration(), ScalePlayerActivity.this.f4333l.getDuration());
            SeekBar seekBar = ScalePlayerActivity.this.f4326e;
            ScalePlayerActivity scalePlayerActivity3 = ScalePlayerActivity.this;
            seekBar.setProgress(scalePlayerActivity3.v0(scalePlayerActivity3.f4333l.getDuration()));
        }
    }

    class d implements SurfaceHolder.Callback {
        d() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", "SurfaceHolder 大小被改变");
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (ScalePlayerActivity.E) {
                StringBuilder sb = new StringBuilder();
                sb.append("SurfaceHolder 被创建");
                sb.append(ScalePlayerActivity.this.f4334m);
                sb.append(" ");
                sb.append(ScalePlayerActivity.this.f4333l == null);
                Log.i("NewPlayerActivity", sb.toString());
            }
            if (ScalePlayerActivity.this.f4334m <= 0) {
                ScalePlayerActivity.this.F0(0);
            } else if (ScalePlayerActivity.E) {
                Log.d("NewPlayerActivity", "SurfaceHolder 被创建 pause");
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", "SurfaceHolder 被销毁");
            }
            if (ScalePlayerActivity.this.f4333l != null) {
                if (ScalePlayerActivity.this.f4333l.isPlaying()) {
                    ScalePlayerActivity.this.f4333l.pause();
                }
                ScalePlayerActivity scalePlayerActivity = ScalePlayerActivity.this;
                scalePlayerActivity.f4334m = scalePlayerActivity.f4333l.getCurrentPosition();
                if (ScalePlayerActivity.E) {
                    Log.i("NewPlayerActivity", "stop 被销毁");
                }
                ScalePlayerActivity.this.f4333l.stop();
                ScalePlayerActivity.this.f4333l.release();
                ScalePlayerActivity.this.f4333l = null;
            }
        }
    }

    class e implements SeekBar.OnSeekBarChangeListener {
        e() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i7, boolean z7) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (ScalePlayerActivity.this.f4333l == null || seekBar.getMax() == 0) {
                if (ScalePlayerActivity.this.f4334m <= 0 || ScalePlayerActivity.this.f4339r <= 0) {
                    return;
                }
                ScalePlayerActivity.this.F0((seekBar.getProgress() * ScalePlayerActivity.this.f4339r) / seekBar.getMax());
                return;
            }
            int progress = (seekBar.getProgress() * ScalePlayerActivity.this.f4333l.getDuration()) / seekBar.getMax();
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", "value:" + progress);
            }
            ScalePlayerActivity.this.f4333l.seekTo(progress);
            ScalePlayerActivity.this.f4333l.start();
            ScalePlayerActivity.this.f4343v.removeMessages(1);
            if (!ScalePlayerActivity.this.f4343v.hasMessages(0)) {
                ScalePlayerActivity.this.f4343v.sendEmptyMessage(0);
            }
            ScalePlayerActivity.this.f4329h.setImageResource(R.drawable.src_suspended);
        }
    }

    class f implements TextureView.SurfaceTextureListener {
        f() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i8) {
            ScalePlayerActivity.this.f4323b = new Surface(surfaceTexture);
            if (ScalePlayerActivity.E) {
                StringBuilder sb = new StringBuilder();
                sb.append("SurfaceHolder 被创建");
                sb.append(ScalePlayerActivity.this.f4334m);
                sb.append(" ");
                sb.append(ScalePlayerActivity.this.f4333l == null);
                Log.i("NewPlayerActivity", sb.toString());
            }
            if (ScalePlayerActivity.this.f4334m <= 0) {
                ScalePlayerActivity.this.F0(0);
            } else if (ScalePlayerActivity.E) {
                Log.d("NewPlayerActivity", "SurfaceHolder 被创建 pause");
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", "SurfaceHolder 被销毁");
            }
            if (ScalePlayerActivity.this.f4333l == null) {
                return false;
            }
            if (ScalePlayerActivity.this.f4333l.isPlaying()) {
                ScalePlayerActivity.this.f4333l.pause();
            }
            ScalePlayerActivity scalePlayerActivity = ScalePlayerActivity.this;
            scalePlayerActivity.f4334m = scalePlayerActivity.f4333l.getCurrentPosition();
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", "stop 被销毁");
            }
            ScalePlayerActivity.this.f4333l.stop();
            ScalePlayerActivity.this.f4333l.release();
            ScalePlayerActivity.this.f4333l = null;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i8) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    class g implements b1.a {
        g() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                int i8 = ScalePlayerActivity.this.f4340s;
                if (ScalePlayerActivity.E) {
                    Log.d("NewPlayerActivity", " delete_img  playPosition :" + i8 + "; galleryInfos.size():" + ScalePlayerActivity.this.f4341t.size());
                }
                ScalePlayerActivity scalePlayerActivity = ScalePlayerActivity.this;
                scalePlayerActivity.t0(((GalleryInfo) scalePlayerActivity.f4341t.get(i8)).D());
                if (((GalleryInfo) ScalePlayerActivity.this.f4341t.get(i8)).D().contains("/SD/")) {
                    t4.f.p(null);
                    ScalePlayerActivity.this.t0(t4.f.y(0) + "/" + ((GalleryInfo) ScalePlayerActivity.this.f4341t.get(i8)).C());
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ScalePlayerActivity.this.f4341t.get(i8));
                    ScalePlayerActivity.this.J0(t3.c.DEL_FILE, 2, arrayList);
                }
                ScalePlayerActivity.this.onBackPressed();
            }
            b1Var.dismiss();
        }
    }

    class h implements b1.a {
        h() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            b1Var.dismiss();
        }
    }

    class i implements MediaPlayer.OnVideoSizeChangedListener {
        i() {
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i7, int i8) {
            Log.i("NewPlayerActivity", "===========video=================" + i7 + "   " + i8 + "    " + mediaPlayer.getVideoWidth() + "   " + mediaPlayer.getVideoHeight());
            if (i7 <= 0 || i8 <= 0 || mediaPlayer.getVideoHeight() <= 0 || mediaPlayer.getVideoWidth() <= 0) {
                return;
            }
            int width = (int) (((WindowManager) ScalePlayerActivity.this.getSystemService("window")).getDefaultDisplay().getWidth() * ((mediaPlayer.getVideoHeight() * 1.0f) / (mediaPlayer.getVideoWidth() * 1.0f)));
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ScalePlayerActivity.this.f4324c.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).height = width;
            ScalePlayerActivity.this.f4324c.setLayoutParams(layoutParams);
        }
    }

    class j implements MediaPlayer.OnPreparedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4360a;

        j(int i7) {
            this.f4360a = i7;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", "装载完成");
            }
            ScalePlayerActivity.this.f4333l.start();
            int i7 = this.f4360a;
            if (i7 + 500 >= ScalePlayerActivity.this.f4333l.getDuration()) {
                i7 = 0;
            }
            ScalePlayerActivity.this.f4333l.seekTo(i7);
            ScalePlayerActivity.this.f4326e.setMax(ScalePlayerActivity.this.f4333l.getDuration() / 1000);
            ScalePlayerActivity scalePlayerActivity = ScalePlayerActivity.this;
            scalePlayerActivity.f4339r = scalePlayerActivity.f4333l.getDuration();
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", "setMax" + ScalePlayerActivity.this.f4333l.getDuration());
            }
            ScalePlayerActivity scalePlayerActivity2 = ScalePlayerActivity.this;
            scalePlayerActivity2.H0(i7, scalePlayerActivity2.f4333l.getDuration());
            ScalePlayerActivity.this.f4334m = 0;
            ScalePlayerActivity.this.f4343v.sendEmptyMessage(0);
            ScalePlayerActivity.this.f4329h.setImageResource(R.drawable.src_suspended);
        }
    }

    class k implements MediaPlayer.OnCompletionListener {
        k() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (ScalePlayerActivity.E) {
                Log.i("NewPlayerActivity", "setOnCompletionListener:" + mediaPlayer.getCurrentPosition() + " / " + mediaPlayer.getDuration());
            }
            ScalePlayerActivity.this.f4329h.setImageResource(R.drawable.src_play);
            ScalePlayerActivity.this.f4334m = 0;
            ScalePlayerActivity.this.f4343v.removeMessages(0);
            ScalePlayerActivity scalePlayerActivity = ScalePlayerActivity.this;
            scalePlayerActivity.H0(scalePlayerActivity.f4333l.getDuration(), ScalePlayerActivity.this.f4333l.getDuration());
            SeekBar seekBar = ScalePlayerActivity.this.f4326e;
            ScalePlayerActivity scalePlayerActivity2 = ScalePlayerActivity.this;
            seekBar.setProgress(scalePlayerActivity2.v0(scalePlayerActivity2.f4333l.getDuration()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(int i7, int i8) {
        this.f4328g.setText(getString(R.string.time_indicator, t4.c0.m(v0(i7)), t4.c0.m(v0(i8))));
    }

    private void I0(Intent intent, int i7, ArrayList arrayList) {
        if (E) {
            Log.i("NewPlayerActivity", "startActivityByTag:" + i7 + " " + arrayList.size());
        }
        Bundle bundle = new Bundle();
        bundle.putInt("image_index", i7);
        intent.putExtras(bundle);
        com.hy.syma.helper.c.c().d(arrayList);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(t3.c cVar, int i7, ArrayList arrayList) {
        com.hy.syma.helper.k.a().b(new Thread(new b(cVar, i7, arrayList)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void z0(View view) {
        StringBuilder sb;
        String str;
        switch (view.getId()) {
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.control_img /* 2131296534 */:
                MediaPlayer mediaPlayer = this.f4333l;
                if (mediaPlayer == null) {
                    if (E) {
                        Log.d("NewPlayerActivity", "play_img mediaPlayer == null");
                    }
                    F0(this.f4334m);
                } else if (!mediaPlayer.isPlaying()) {
                    if (E) {
                        Log.d("NewPlayerActivity", "play_img resume ");
                    }
                    G0();
                } else {
                    this.f4333l.pause();
                    if (E) {
                        Log.d("NewPlayerActivity", "play_img pause");
                    }
                    this.f4329h.setImageResource(R.drawable.src_play);
                    this.f4343v.removeMessages(0);
                }
                break;
            case R.id.delete_img /* 2131296566 */:
                d4.b1.e(this, R.layout.dialog_choice, new int[]{R.id.cancel_tv, R.id.submit_tv}).f(new g()).h(getString(R.string.delete_file), R.id.content_tv).i();
                break;
            case R.id.info_img /* 2131296861 */:
                int i7 = this.f4340s;
                String strC = ((GalleryInfo) this.f4341t.get(i7)).C();
                String strSubstring = strC.substring(strC.lastIndexOf(".") + 1);
                String strD = ((GalleryInfo) this.f4341t.get(i7)).D();
                String strA = t4.c0.a(((GalleryInfo) this.f4341t.get(i7)).B());
                long length = new File(strD).length();
                Log.i("NewPlayerActivity", "path:" + strD + "; length" + length);
                DecimalFormat decimalFormat = new DecimalFormat("0.00");
                if ((length / 1024) / 1024 > 0) {
                    sb = new StringBuilder();
                    sb.append(decimalFormat.format((length / 1024.0f) / 1024.0f));
                    str = "M";
                } else {
                    sb = new StringBuilder();
                    sb.append(decimalFormat.format(length / 1024.0f));
                    str = "k";
                }
                sb.append(str);
                String string = sb.toString();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(strD);
                String str2 = mediaMetadataRetriever.extractMetadata(18) + "*" + mediaMetadataRetriever.extractMetadata(19);
                int iX0 = x0(strD);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(iX0 / 60);
                sb2.append(":");
                int i8 = iX0 % 60;
                sb2.append(i8 >= 10 ? Integer.valueOf(i8) : "0" + i8);
                d4.b1.e(this, R.layout.dialog_file_info, new int[]{R.id.constraint_layout}).f(new h()).h(sb2.toString(), R.id.duration_tv).h(strA, R.id.date_tv).h(strSubstring, R.id.format_tv).h(string, R.id.size_tv).h(str2, R.id.size_pix_tv).i();
                break;
            case R.id.next_img /* 2131297231 */:
                if (this.f4340s != this.f4341t.size() - 1) {
                    this.f4340s++;
                    int iW0 = w0();
                    if (iW0 < 0) {
                        t4.d0.e(getApplicationContext(), R.string.last_video);
                    } else {
                        this.f4340s = iW0;
                        F0(0);
                    }
                } else {
                    t4.d0.e(getApplicationContext(), R.string.last_video);
                }
                break;
            case R.id.share_img /* 2131297535 */:
                I0(new Intent(this, (Class<?>) ShareActivity.class), this.f4340s, this.f4341t);
                break;
        }
    }

    private void s0(View view) {
        this.f4324c = (ScaleTextureView) view.findViewById(R.id.surface_view);
        this.f4325d = (TextView) view.findViewById(R.id.title_tv);
        this.f4326e = (SeekBar) view.findViewById(R.id.video_seekbar);
        this.f4327f = (ImageView) view.findViewById(R.id.back_img);
        this.f4328g = (TextView) view.findViewById(R.id.time_tv);
        this.f4329h = (ImageView) view.findViewById(R.id.control_img);
        this.f4330i = (ImageView) view.findViewById(R.id.delete_img);
        this.f4331j = (ImageView) view.findViewById(R.id.next_img);
        this.f4332k = (ImageView) view.findViewById(R.id.share_img);
        this.f4346y = view.findViewById(R.id.back_img);
        this.f4347z = view.findViewById(R.id.control_img);
        this.A = view.findViewById(R.id.delete_img);
        this.B = view.findViewById(R.id.next_img);
        this.C = view.findViewById(R.id.share_img);
        this.D = view.findViewById(R.id.info_img);
        this.f4346y.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5337a.z0(view2);
            }
        });
        this.f4347z.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5353a.A0(view2);
            }
        });
        this.A.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5367a.B0(view2);
            }
        });
        this.B.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5382a.C0(view2);
            }
        });
        this.C.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5398a.D0(view2);
            }
        });
        this.D.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4983a.E0(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(String str) {
        if (str == null) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    private void u0() {
        this.f4340s = getIntent().getIntExtra("image_index", 0);
        this.f4341t = com.hy.syma.helper.c.c().a();
        this.f4342u = com.hy.syma.helper.c.c().b();
        if (E) {
            Log.d("NewPlayerActivity", "getBundle called:" + this.f4340s + " " + this.f4341t.toString());
        }
        w0();
        H0(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v0(int i7) {
        return (int) (i7 / 1000.0f);
    }

    private int w0() {
        for (int i7 = this.f4340s; i7 < this.f4341t.size(); i7++) {
            if (E) {
                Log.i("NewPlayerActivity", "galleryInfos:" + this.f4341t.get(i7));
            }
            if (!((GalleryInfo) this.f4341t.get(i7)).F()) {
                this.f4338q = ((GalleryInfo) this.f4341t.get(i7)).D();
                this.f4325d.setText(((GalleryInfo) this.f4341t.get(i7)).C());
                return i7;
            }
            t4.f.p(this);
            String strW = t4.f.w(0);
            String strReplace = ((GalleryInfo) this.f4341t.get(i7)).C().replace(".jpg", ".mp4");
            String str = strW + "/" + strReplace;
            if (new File(str).exists()) {
                GalleryInfo galleryInfo = new GalleryInfo();
                galleryInfo.K(str);
                galleryInfo.J(strReplace);
                this.f4338q = str;
                this.f4325d.setText(strReplace);
                return i7;
            }
        }
        return -1;
    }

    private int x0(String str) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        if (str != null) {
            try {
                mediaMetadataRetriever.setDataSource(str);
            } catch (Exception unused) {
                return -1;
            }
        }
        return Integer.parseInt(mediaMetadataRetriever.extractMetadata(9)) / 1000;
    }

    private void y0() {
        try {
            this.f4324c.setSurfaceTextureListener(new f());
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        this.f4326e.setOnSeekBarChangeListener(this.f4345x);
    }

    protected void F0(int i7) {
        if (E) {
            Log.d("NewPlayerActivity", "play  " + i7);
        }
        this.f4343v.removeMessages(1);
        try {
            if (this.f4333l == null) {
                this.f4333l = new MediaPlayer();
            }
            this.f4333l.reset();
            this.f4333l.setSurface(this.f4323b);
            this.f4333l.setAudioStreamType(3);
            this.f4333l.setDataSource(this.f4338q);
            if (E) {
                Log.i("NewPlayerActivity", "开始装载");
            }
            this.f4333l.setOnVideoSizeChangedListener(new i());
            this.f4333l.prepareAsync();
            this.f4333l.setOnPreparedListener(new j(i7));
            this.f4333l.setOnCompletionListener(new k());
            this.f4333l.setOnErrorListener(new a());
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    public void G0() {
        if (this.f4326e.getMax() != 0) {
            int progress = (this.f4326e.getProgress() * this.f4333l.getDuration()) / this.f4326e.getMax();
            if (E) {
                Log.d("NewPlayerActivity", "resumePlay" + progress);
            }
            this.f4333l.start();
            this.f4343v.removeMessages(1);
            if (!this.f4343v.hasMessages(0)) {
                this.f4343v.sendEmptyMessage(0);
            }
            this.f4329h.setImageResource(R.drawable.src_suspended);
        }
    }

    protected void K0() {
        if (E) {
            Log.d("NewPlayerActivity", "stop");
        }
        MediaPlayer mediaPlayer = this.f4333l;
        if (mediaPlayer == null) {
            return;
        }
        if (mediaPlayer.isPlaying()) {
            this.f4333l.pause();
        }
        if (E) {
            Log.d("NewPlayerActivity", " mediaPlayer stop");
        }
        this.f4333l.stop();
        this.f4333l.release();
        this.f4333l = null;
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_scale_player);
        s0(getWindow().getDecorView());
        this.f4337p = ((PowerManager) getSystemService("power")).newWakeLock(536870922, "NewPlayerActivity");
        this.f4336o = r4.c.a(this);
        u0();
        if (E) {
            Log.d("NewPlayerActivity", "filePath:" + this.f4338q);
        }
        this.f4335n = b4.a.n();
        y0();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (E) {
            Log.d("NewPlayerActivity", "onDestroy");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f4337p.release();
        this.f4335n.p();
        this.f4343v.removeCallbacksAndMessages(null);
        if (E) {
            Log.d("NewPlayerActivity", "onPause");
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f4337p.acquire();
        this.f4335n.s(null);
        this.f4329h.setImageResource(R.drawable.src_play);
        if (E) {
            Log.d("NewPlayerActivity", "onResume");
        }
    }
}
