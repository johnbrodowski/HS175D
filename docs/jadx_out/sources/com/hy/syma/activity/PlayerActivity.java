package com.hy.syma.activity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.model.GalleryInfo;
import d4.b0;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PlayerActivity extends BaseActivity {
    private static boolean B = false;
    private View A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SurfaceView f4190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f4191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private SeekBar f4192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f4193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f4194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f4195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ImageView f4196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImageView f4197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ImageView f4198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediaPlayer f4199k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private b4.a f4202n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private r4.c f4203o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PowerManager.WakeLock f4204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f4205q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList f4208t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private View f4211w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f4212x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f4213y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f4214z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4189a = "PlayerActivity";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4200l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    Handler f4201m = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4206r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f4207s = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private SurfaceHolder.Callback f4209u = new b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private SeekBar.OnSeekBarChangeListener f4210v = new c();

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                if (PlayerActivity.this.f4199k != null) {
                    int currentPosition = PlayerActivity.this.f4199k.getCurrentPosition();
                    PlayerActivity playerActivity = PlayerActivity.this;
                    playerActivity.y0(currentPosition, playerActivity.f4199k.getDuration());
                    PlayerActivity.this.f4192d.setProgress(PlayerActivity.this.p0(currentPosition));
                    sendEmptyMessageDelayed(0, 500L);
                    return;
                }
                return;
            }
            if (i7 != 1) {
                return;
            }
            PlayerActivity.this.f4195g.setImageResource(R.drawable.src_play);
            PlayerActivity.this.f4200l = 0;
            PlayerActivity.this.f4201m.removeMessages(0);
            PlayerActivity playerActivity2 = PlayerActivity.this;
            playerActivity2.y0(playerActivity2.f4199k.getDuration(), PlayerActivity.this.f4199k.getDuration());
            SeekBar seekBar = PlayerActivity.this.f4192d;
            PlayerActivity playerActivity3 = PlayerActivity.this;
            seekBar.setProgress(playerActivity3.p0(playerActivity3.f4199k.getDuration()));
        }
    }

    class b implements SurfaceHolder.Callback {
        b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
            if (PlayerActivity.B) {
                Log.i("PlayerActivity", "SurfaceHolder 大小被改变");
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (PlayerActivity.B) {
                StringBuilder sb = new StringBuilder();
                sb.append("SurfaceHolder 被创建");
                sb.append(PlayerActivity.this.f4200l);
                sb.append(" ");
                sb.append(PlayerActivity.this.f4199k == null);
                Log.i("PlayerActivity", sb.toString());
            }
            if (PlayerActivity.this.f4200l <= 0) {
                PlayerActivity.this.w0(0);
            } else if (PlayerActivity.B) {
                Log.d("PlayerActivity", "SurfaceHolder 被创建 pause");
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (PlayerActivity.B) {
                Log.i("PlayerActivity", "SurfaceHolder 被销毁");
            }
            if (PlayerActivity.this.f4199k != null) {
                if (PlayerActivity.this.f4199k.isPlaying()) {
                    PlayerActivity.this.f4199k.pause();
                }
                PlayerActivity playerActivity = PlayerActivity.this;
                playerActivity.f4200l = playerActivity.f4199k.getCurrentPosition();
                if (PlayerActivity.B) {
                    Log.i("PlayerActivity", "stop 被销毁");
                }
                PlayerActivity.this.f4199k.stop();
                PlayerActivity.this.f4199k.release();
                PlayerActivity.this.f4199k = null;
            }
        }
    }

    class c implements SeekBar.OnSeekBarChangeListener {
        c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i7, boolean z7) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (PlayerActivity.this.f4199k == null || seekBar.getMax() == 0) {
                if (PlayerActivity.this.f4200l <= 0 || PlayerActivity.this.f4206r <= 0) {
                    return;
                }
                PlayerActivity.this.w0((seekBar.getProgress() * PlayerActivity.this.f4206r) / seekBar.getMax());
                return;
            }
            int progress = (seekBar.getProgress() * PlayerActivity.this.f4199k.getDuration()) / seekBar.getMax();
            if (PlayerActivity.B) {
                Log.i("PlayerActivity", "value:" + progress);
            }
            PlayerActivity.this.f4199k.seekTo(progress);
            PlayerActivity.this.f4199k.start();
            PlayerActivity.this.f4201m.removeMessages(1);
            if (!PlayerActivity.this.f4201m.hasMessages(0)) {
                PlayerActivity.this.f4201m.sendEmptyMessage(0);
            }
            PlayerActivity.this.f4195g.setImageResource(R.drawable.src_suspended);
        }
    }

    class d implements b0.a {
        d() {
        }

        @Override // d4.b0.a
        public void a() {
            int i7 = PlayerActivity.this.f4207s;
            if (PlayerActivity.B) {
                Log.d("PlayerActivity", " delete_img  playPosition :" + i7 + "; galleryInfos.size():" + PlayerActivity.this.f4208t.size());
            }
            if (PlayerActivity.this.f4207s == PlayerActivity.this.f4208t.size() - 1) {
                PlayerActivity playerActivity = PlayerActivity.this;
                playerActivity.f4207s--;
            }
            new File(((GalleryInfo) PlayerActivity.this.f4208t.get(i7)).D()).delete();
            PlayerActivity.this.f4208t.remove(i7);
            PlayerActivity.this.onBackPressed();
            com.hy.syma.helper.i iVar = PlayerActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
        }

        @Override // d4.b0.a
        public void b() {
            com.hy.syma.helper.i iVar = PlayerActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
        }
    }

    class e implements MediaPlayer.OnPreparedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4219a;

        e(int i7) {
            this.f4219a = i7;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (PlayerActivity.B) {
                Log.i("PlayerActivity", "装载完成");
            }
            PlayerActivity.this.f4199k.start();
            int i7 = this.f4219a;
            if (i7 + 500 >= PlayerActivity.this.f4199k.getDuration()) {
                i7 = 0;
            }
            PlayerActivity.this.f4199k.seekTo(i7);
            PlayerActivity.this.f4192d.setMax(PlayerActivity.this.f4199k.getDuration() / 1000);
            PlayerActivity playerActivity = PlayerActivity.this;
            playerActivity.f4206r = playerActivity.f4199k.getDuration();
            if (PlayerActivity.B) {
                Log.i("PlayerActivity", "setMax" + PlayerActivity.this.f4199k.getDuration());
            }
            PlayerActivity playerActivity2 = PlayerActivity.this;
            playerActivity2.y0(i7, playerActivity2.f4199k.getDuration());
            PlayerActivity.this.f4200l = 0;
            PlayerActivity.this.f4201m.sendEmptyMessage(0);
            PlayerActivity.this.f4195g.setImageResource(R.drawable.src_suspended);
        }
    }

    class f implements MediaPlayer.OnCompletionListener {
        f() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (PlayerActivity.B) {
                Log.i("PlayerActivity", "setOnCompletionListener:" + mediaPlayer.getCurrentPosition() + " / " + mediaPlayer.getDuration());
            }
            PlayerActivity.this.f4195g.setImageResource(R.drawable.src_play);
            PlayerActivity.this.f4200l = 0;
            PlayerActivity.this.f4201m.removeMessages(0);
            PlayerActivity playerActivity = PlayerActivity.this;
            playerActivity.y0(playerActivity.f4199k.getDuration(), PlayerActivity.this.f4199k.getDuration());
            SeekBar seekBar = PlayerActivity.this.f4192d;
            PlayerActivity playerActivity2 = PlayerActivity.this;
            seekBar.setProgress(playerActivity2.p0(playerActivity2.f4199k.getDuration()));
        }
    }

    class g implements MediaPlayer.OnErrorListener {
        g() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i7, int i8) {
            if (PlayerActivity.B) {
                Log.i("PlayerActivity", " onError:" + PlayerActivity.this.f4199k.getDuration());
            }
            PlayerActivity.this.A0();
            PlayerActivity.this.f4201m.removeMessages(0);
            return false;
        }
    }

    private void n0(View view) {
        this.f4190b = (SurfaceView) view.findViewById(R.id.surface_view);
        this.f4191c = (TextView) view.findViewById(R.id.title_tv);
        this.f4192d = (SeekBar) view.findViewById(R.id.video_seekbar);
        this.f4193e = (ImageView) view.findViewById(R.id.back_img);
        this.f4194f = (TextView) view.findViewById(R.id.time_tv);
        this.f4195g = (ImageView) view.findViewById(R.id.control_img);
        this.f4196h = (ImageView) view.findViewById(R.id.delete_img);
        this.f4197i = (ImageView) view.findViewById(R.id.next_img);
        this.f4198j = (ImageView) view.findViewById(R.id.share_img);
        this.f4211w = view.findViewById(R.id.back_img);
        this.f4212x = view.findViewById(R.id.control_img);
        this.f4213y = view.findViewById(R.id.delete_img);
        this.f4214z = view.findViewById(R.id.next_img);
        this.A = view.findViewById(R.id.share_img);
        this.f4211w.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4982a.r0(view2);
            }
        });
        this.f4212x.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4998a.s0(view2);
            }
        });
        this.f4213y.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5015a.t0(view2);
            }
        });
        this.f4214z.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5030a.u0(view2);
            }
        });
        this.A.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5045a.v0(view2);
            }
        });
    }

    private void o0() {
        this.f4207s = getIntent().getIntExtra("image_index", 0);
        this.f4208t = com.hy.syma.helper.c.c().a();
        if (B) {
            Log.d("PlayerActivity", "getBundle called:" + this.f4207s + " " + this.f4208t.toString());
        }
        this.f4205q = ((GalleryInfo) this.f4208t.get(this.f4207s)).D();
        this.f4191c.setText(((GalleryInfo) this.f4208t.get(this.f4207s)).C());
        y0(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void v0(View view) {
        switch (view.getId()) {
            case R.id.back_img /* 2131296398 */:
                onBackPressed();
                break;
            case R.id.control_img /* 2131296534 */:
                MediaPlayer mediaPlayer = this.f4199k;
                if (mediaPlayer == null) {
                    if (B) {
                        Log.d("PlayerActivity", "play_img mediaPlayer == null");
                    }
                    w0(this.f4200l);
                } else if (!mediaPlayer.isPlaying()) {
                    if (B) {
                        Log.d("PlayerActivity", "play_img resume ");
                    }
                    x0();
                } else {
                    this.f4199k.pause();
                    if (B) {
                        Log.d("PlayerActivity", "play_img pause");
                    }
                    this.f4195g.setImageResource(R.drawable.src_play);
                    this.f4201m.removeMessages(0);
                }
                break;
            case R.id.delete_img /* 2131296566 */:
                String string = getString(R.string.delete_file);
                Bundle bundle = new Bundle();
                bundle.putString("extra_dialog_title_key", string.toString());
                bundle.putBoolean("extra_dialog_cancelable", false);
                this.mDialogFactory.c(bundle, new d());
                break;
            case R.id.next_img /* 2131297231 */:
                if (this.f4207s != this.f4208t.size() - 1) {
                    int i7 = this.f4207s + 1;
                    this.f4207s = i7;
                    this.f4205q = ((GalleryInfo) this.f4208t.get(i7)).D();
                    this.f4191c.setText(((GalleryInfo) this.f4208t.get(this.f4207s)).C());
                    w0(0);
                } else {
                    t4.d0.e(getApplicationContext(), R.string.last_video);
                }
                break;
            case R.id.share_img /* 2131297535 */:
                z0("share", "", ((GalleryInfo) this.f4208t.get(this.f4207s)).D());
                break;
        }
        com.hy.syma.helper.i iVar = this.soundPoolHelper;
        iVar.k(iVar.f5837c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int p0(int i7) {
        return (int) (i7 / 1000.0f);
    }

    private void q0() {
        this.f4190b.getHolder().addCallback(this.f4209u);
        this.f4192d.setOnSeekBarChangeListener(this.f4210v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(int i7, int i8) {
        this.f4194f.setText(getString(R.string.time_indicator, t4.c0.m(p0(i7)), t4.c0.m(p0(i8))));
    }

    protected void A0() {
        if (B) {
            Log.d("PlayerActivity", "stop");
        }
        MediaPlayer mediaPlayer = this.f4199k;
        if (mediaPlayer == null) {
            return;
        }
        if (mediaPlayer.isPlaying()) {
            this.f4199k.pause();
        }
        if (B) {
            Log.d("PlayerActivity", " mediaPlayer stop");
        }
        this.f4199k.stop();
        this.f4199k.release();
        this.f4199k = null;
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_player);
        n0(getWindow().getDecorView());
        this.f4204p = ((PowerManager) getSystemService("power")).newWakeLock(536870922, "PlayerActivity");
        this.f4203o = r4.c.a(this);
        o0();
        if (B) {
            Log.d("PlayerActivity", "filePath:" + this.f4205q);
        }
        this.f4202n = b4.a.n();
        q0();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (B) {
            Log.d("PlayerActivity", "onDestroy");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f4204p.release();
        this.f4202n.p();
        this.f4201m.removeCallbacksAndMessages(null);
        if (B) {
            Log.d("PlayerActivity", "onPause");
        }
    }

    @Override // com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f4204p.acquire();
        this.f4202n.s(null);
        this.f4195g.setImageResource(R.drawable.src_play);
        if (B) {
            Log.d("PlayerActivity", "onResume");
        }
    }

    protected void w0(int i7) {
        if (B) {
            Log.d("PlayerActivity", "play  " + i7);
        }
        this.f4201m.removeMessages(1);
        try {
            if (this.f4199k == null) {
                this.f4199k = new MediaPlayer();
            }
            this.f4199k.reset();
            this.f4199k.setAudioStreamType(3);
            this.f4199k.setDataSource(this.f4205q);
            this.f4199k.setDisplay(this.f4190b.getHolder());
            if (B) {
                Log.i("PlayerActivity", "开始装载");
            }
            this.f4199k.prepareAsync();
            this.f4199k.setOnPreparedListener(new e(i7));
            this.f4199k.setOnCompletionListener(new f());
            this.f4199k.setOnErrorListener(new g());
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    public void x0() {
        if (this.f4192d.getMax() != 0) {
            int progress = (this.f4192d.getProgress() * this.f4199k.getDuration()) / this.f4192d.getMax();
            if (B) {
                Log.d("PlayerActivity", "resumePlay" + progress);
            }
            this.f4199k.start();
            this.f4201m.removeMessages(1);
            if (!this.f4201m.hasMessages(0)) {
                this.f4201m.sendEmptyMessage(0);
            }
            this.f4195g.setImageResource(R.drawable.src_suspended);
        }
    }

    public void z0(String str, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.SEND");
        if (str3 == null || str3.equals("")) {
            intent.setType("text/plain");
        } else {
            File file = new File(str3);
            intent.setType("video/*");
            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
        }
        intent.putExtra("android.intent.extra.TEXT", str2);
        startActivity(Intent.createChooser(intent, str));
    }
}
