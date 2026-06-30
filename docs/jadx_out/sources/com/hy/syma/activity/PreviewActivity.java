package com.hy.syma.activity;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.model.GalleryInfo;
import com.hy.syma.view.PreviewSeekBar;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PreviewActivity extends BaseActivity {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static boolean f4230x = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SurfaceView f4232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f4233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f4234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f4235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f4236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PreviewSeekBar f4237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private PowerManager.WakeLock f4238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f4239i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List f4242l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.hy.syma.helper.g f4243m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MediaPlayer f4244n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private e f4245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f4246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private t4.a f4247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private b4.a f4248r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f4250t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private View f4251u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private View f4252v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f4253w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4231a = "PreviewActivity";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f4240j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4241k = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private SurfaceHolder.Callback f4249s = new b();

    class a implements PreviewSeekBar.b {
        a() {
        }

        @Override // com.hy.syma.view.PreviewSeekBar.b
        public void a(int i7, float f7) {
            PreviewActivity.this.f4245o.removeMessages(0);
        }

        @Override // com.hy.syma.view.PreviewSeekBar.b
        public void b(int i7, float f7) {
            if (PreviewActivity.f4230x) {
                Log.w("PreviewActivity", "mediaPlayer onSeekBarStop:" + i7 + " " + f7);
            }
            if (PreviewActivity.this.f4240j != i7) {
                PreviewActivity.this.f4240j = i7;
                PreviewActivity previewActivity = PreviewActivity.this;
                previewActivity.t0(((GalleryInfo) previewActivity.f4242l.get(i7)).D(), (int) f7);
            } else {
                PreviewActivity.this.f4244n.seekTo((int) f7);
                PreviewActivity.this.f4244n.start();
                PreviewActivity.this.f4245o.sendEmptyMessage(0);
                PreviewActivity.this.f4236f.setImageResource(R.drawable.yulan_stop);
            }
        }
    }

    class b implements SurfaceHolder.Callback {
        b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            Log.i("PreviewActivity", "surfaceCreated");
            PreviewActivity previewActivity = PreviewActivity.this;
            previewActivity.t0(((GalleryInfo) previewActivity.f4242l.get(PreviewActivity.this.f4240j)).D(), PreviewActivity.this.f4241k);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            PreviewActivity previewActivity = PreviewActivity.this;
            previewActivity.f4241k = previewActivity.f4244n.getCurrentPosition();
            PreviewActivity.this.f4244n.stop();
            PreviewActivity.this.f4244n.release();
            PreviewActivity.this.f4244n = null;
        }
    }

    class c implements MediaPlayer.OnPreparedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4256a;

        c(int i7) {
            this.f4256a = i7;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            PreviewActivity.this.f4244n.seekTo(this.f4256a);
            PreviewActivity.this.f4244n.start();
            if (!PreviewActivity.this.f4245o.hasMessages(0)) {
                PreviewActivity.this.f4245o.sendEmptyMessage(0);
            }
            PreviewActivity previewActivity = PreviewActivity.this;
            previewActivity.v0(previewActivity.f4244n.getCurrentPosition() / 1000, PreviewActivity.this.f4244n.getDuration() / 1000);
            PreviewActivity.this.f4246p = true;
        }
    }

    class d implements MediaPlayer.OnCompletionListener {
        d() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (PreviewActivity.f4230x) {
                Log.d("PreviewActivity", "setOnCompletionListener onResume playIndex:" + PreviewActivity.this.f4240j);
            }
            PreviewActivity.this.u0();
        }
    }

    public class e extends Handler {
        public e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 0 && PreviewActivity.this.f4244n != null) {
                if (PreviewActivity.f4230x) {
                    Log.i("PreviewActivity", "mediaPlayer.getDuration(): " + PreviewActivity.this.f4244n.getCurrentPosition());
                }
                if (PreviewActivity.this.f4244n.isPlaying()) {
                    PreviewActivity.this.f4237g.l(PreviewActivity.this.f4240j, PreviewActivity.this.f4244n.getCurrentPosition());
                    PreviewActivity previewActivity = PreviewActivity.this;
                    previewActivity.v0(previewActivity.f4244n.getCurrentPosition() / 1000, PreviewActivity.this.f4244n.getDuration() / 1000);
                }
                sendEmptyMessageDelayed(0, 1000L);
            }
        }
    }

    private void m0(View view) {
        this.f4232b = (SurfaceView) view.findViewById(R.id.surface_view);
        this.f4233c = (TextView) view.findViewById(R.id.index_total_tv);
        this.f4234d = (ImageView) view.findViewById(R.id.mv_cancel_img);
        this.f4235e = (ImageView) view.findViewById(R.id.delete_img);
        this.f4236f = (ImageView) view.findViewById(R.id.control_img);
        this.f4237g = (PreviewSeekBar) view.findViewById(R.id.preview_seekbar);
        this.f4250t = view.findViewById(R.id.surface_view);
        this.f4251u = view.findViewById(R.id.mv_cancel_img);
        this.f4252v = view.findViewById(R.id.delete_img);
        this.f4253w = view.findViewById(R.id.control_img);
        this.f4250t.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5061a.p0(view2);
            }
        });
        this.f4251u.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5077a.q0(view2);
            }
        });
        this.f4252v.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5093a.r0(view2);
            }
        });
        this.f4253w.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5109a.s0(view2);
            }
        });
    }

    private void n0() {
        this.f4240j = 0;
        this.f4242l = getIntent().getParcelableArrayListExtra("image_urls");
        for (int i7 = 0; i7 < this.f4242l.size(); i7++) {
            if (f4230x) {
                Log.w("PreviewActivity", "getBundle called:" + this.f4240j + " " + ((GalleryInfo) this.f4242l.get(i7)).toString());
            }
        }
        this.f4239i = ((GalleryInfo) this.f4242l.get(this.f4240j)).D();
        this.f4237g.setDurationPlayer(this.f4242l);
        this.f4237g.setPreviewSeekBarListener(new a());
    }

    private void o0() {
        this.f4232b.getHolder().addCallback(this.f4249s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void s0(View view) {
        MediaPlayer mediaPlayer;
        int id = view.getId();
        if (id == R.id.control_img) {
            if (this.f4237g.j() || (mediaPlayer = this.f4244n) == null) {
                return;
            }
            if (mediaPlayer.isPlaying()) {
                this.f4244n.pause();
                this.f4236f.setImageResource(R.drawable.yulan1_play);
                return;
            } else {
                if (this.f4246p) {
                    this.f4244n.start();
                    this.f4236f.setImageResource(R.drawable.yulan_stop);
                    return;
                }
                return;
            }
        }
        if (id != R.id.delete_img) {
            if (id == R.id.mv_cancel_img && !this.f4237g.j()) {
                onBackPressed();
                return;
            }
            return;
        }
        if (this.f4237g.j()) {
            return;
        }
        this.f4244n.pause();
        if (this.f4242l.size() == 1) {
            new File(((GalleryInfo) this.f4242l.get(0)).D()).delete();
            finish();
            return;
        }
        this.f4237g.g(this.f4240j);
        new File(((GalleryInfo) this.f4242l.get(this.f4240j)).D()).delete();
        this.f4242l.remove(this.f4240j);
        if (this.f4240j == this.f4242l.size()) {
            this.f4240j = 0;
        }
        t0(((GalleryInfo) this.f4242l.get(this.f4240j)).D(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(String str, int i7) {
        Log.i("PreviewActivity", "play path:" + str);
        try {
            if (this.f4244n == null) {
                this.f4244n = new MediaPlayer();
            }
            this.f4244n.reset();
            this.f4236f.setImageResource(R.drawable.yulan_stop);
            this.f4244n.setDataSource(str);
            this.f4244n.setAudioStreamType(3);
            this.f4244n.setDisplay(this.f4232b.getHolder());
            this.f4244n.prepareAsync();
            this.f4244n.setOnPreparedListener(new c(i7));
            if (this.f4242l.size() == 1) {
                this.f4244n.setLooping(true);
            } else {
                this.f4244n.setOnCompletionListener(new d());
            }
        } catch (IOException e8) {
            e8.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u0() {
        int i7 = this.f4240j + 1;
        this.f4240j = i7;
        if (i7 == this.f4242l.size()) {
            this.f4240j = 0;
        }
        t0(((GalleryInfo) this.f4242l.get(this.f4240j)).D(), 0);
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_preview);
        m0(getWindow().getDecorView());
        this.f4243m = com.hy.syma.helper.g.a(this);
        this.f4238h = ((PowerManager) getSystemService("power")).newWakeLock(536870922, "PreviewActivity");
        n0();
        this.f4245o = new e();
        this.f4247q = t4.a.d(this);
        v0(0, 0);
        this.f4248r = b4.a.n();
        o0();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (f4230x) {
            Log.d("PreviewActivity", "onDestroy");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f4238h.release();
        this.f4248r.p();
        this.f4245o.removeCallbacksAndMessages(null);
        if (f4230x) {
            Log.d("PreviewActivity", "onPause");
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f4248r.s(null);
        this.f4238h.acquire();
        if (f4230x) {
            Log.d("PreviewActivity", "onResume");
        }
    }

    public void v0(int i7, int i8) {
        this.f4233c.setText(getString(R.string.index_total, Integer.valueOf(i7), Integer.valueOf(i8)));
    }
}
