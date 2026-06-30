package com.hy.syma.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaCodec;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Parcelable;
import android.os.PowerManager;
import android.text.format.Time;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.solver.widgets.Optimizer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import b3.a;
import b4.a;
import com.hy.hs_fly2.R;
import com.hy.syma.HyApplication;
import com.hy.syma.R$drawable;
import com.hy.syma.arBase.ARApplication;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.map.MapBaseActivity;
import com.hy.syma.model.GalleryInfo;
import com.hy.syma.view.ArcView;
import com.hy.syma.view.CompassView;
import com.hy.syma.view.HelperGridsView;
import com.hy.syma.view.HomeLayout;
import com.hy.syma.view.MainVerticalSeekBar;
import com.hy.syma.view.MarqueeTextView;
import com.hy.syma.view.RockerControlSuperView;
import com.hy.syma.view.RockerControlView;
import com.hy.syma.view.SensoryLeftView;
import com.hy.syma.view.TrailLayoutView;
import com.lgProLib.lgPro;
import com.lgProLib.lxSigPro;
import com.lgQxView.LgVideoView;
import d4.b1;
import d4.e0;
import d4.k;
import d4.s0;
import d4.t0;
import d4.u;
import d4.w0;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;
import java.util.function.Supplier;
import m4.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlyRemoteIdInfo;
import org.libsdl.app.FlySendBaseInfo;
import org.libsdl.app.FlySendCircleInfo;
import org.libsdl.app.FlySendControl;
import org.libsdl.app.FlySendGPSInfo;
import org.libsdl.app.FlySendInfo;
import org.libsdl.app.FlySendWayPointInfo;
import org.libsdl.app.SDLActivity;
import org.libsdl.app.SDLMain;
import org.libsdl.app.SDLSurface;
import pl.droidsonroids.gif.GifImageView;
import s3.d;
import u3.a;

/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends ARApplication implements g3.a, r4.d, j4.a, j4.f, j4.b, j4.c, j4.d, TrailLayoutView.i, com.hy.syma.mv.i, e3.b, lgPro.Callback {
    public static int A7 = 1;
    public static boolean B7 = false;
    private static boolean x7 = true;
    private static MediaCodec y7;
    private static long z7;
    private ImageView A1;
    private ArcView A2;
    private String A3;
    private int A4;
    private View A6;
    private ImageView B1;
    private SensoryLeftView B2;
    private int B4;
    private View B6;
    private ImageView C1;
    private LinearLayout C2;
    private View C6;
    private ImageView D1;
    private CompassView D2;
    private x3.b D5;
    private View D6;
    private ImageView E1;
    private ImageView E2;
    private ByteBuffer E5;
    private View E6;
    private RockerControlView F1;
    private ImageView F2;
    private m4.d F4;
    private com.hy.syma.helper.h F5;
    private View F6;
    private RockerControlView G1;
    private ConstraintLayout G2;
    private d.b G4;
    private com.hy.syma.helper.h G5;
    private View G6;
    private ImageView H1;
    private ConstraintLayout H2;
    private int H3;
    private u3.f H4;
    private View H6;
    private TextView I1;
    private TextView I2;
    private WifiInfo I3;
    private u3.e I4;
    private View I6;
    private ImageView J1;
    private View J2;
    private t4.a J3;
    private View J6;
    private ImageView K1;
    private RecyclerView K2;
    private Bundle K3;
    private View K6;
    private ImageView L1;
    private ImageView L2;
    private com.hy.syma.helper.k L3;
    private View L6;
    private ImageView M1;
    private ImageView M2;
    private FlySendInfo M3;
    private View M6;
    private ImageView N1;
    private ImageView N2;
    private FlySendControl N3;
    private View N6;
    private TextView O1;
    private ConstraintLayout O2;
    private FlySendGPSInfo O3;
    private z3.b O5;
    private View O6;
    private TextView P1;
    private ConstraintLayout P2;
    private FlySendBaseInfo P3;
    private com.hy.syma.model.l P5;
    private View P6;
    private TextView Q1;
    private MainVerticalSeekBar Q2;
    private FlySendCircleInfo Q3;
    private boolean Q5;
    private View Q6;
    private TextView R1;
    private ImageView R2;
    private FlySendWayPointInfo R3;
    private View R6;
    private TextView S1;
    private ImageView S2;
    private FlyReceiveInfo S3;
    private PowerManager.WakeLock S5;
    private View S6;
    private TextView T1;
    private ConstraintLayout T2;
    private FlyReceiveInfo2 T3;
    private byte[] T5;
    private View T6;
    private TextView U1;
    private TextView U2;
    private FlyReceiveGPSInfo U3;
    private byte[] U5;
    private View U6;
    private d4.b1 V0;
    private TextView V1;
    private ImageView V2;
    private FlyReceiveBaseInfo V3;
    private boolean V5;
    private View V6;
    private TextView W1;
    private ImageView W2;
    private b4.a W3;
    private v3.a W4;
    private SensorManager W5;
    private View W6;
    private com.hy.syma.usb.a X0;
    private TextView X1;
    private TextView X2;
    private d4.w0 X4;
    private View X5;
    private View X6;
    d4.b1 Y0;
    private ImageView Y1;
    private LinearLayout Y2;
    private r4.c Y3;
    private String Y4;
    private u3.a Y5;
    private View Y6;
    d4.b1 Z0;
    private ImageView Z1;
    private TextView Z2;
    private a1 Z3;
    private float Z4;
    private int Z5;
    private View Z6;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private FlyRemoteIdInfo f3930a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private TextView f3931a2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private ImageView f3932a3;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private float f3934a5;

    /* JADX INFO: renamed from: a7, reason: collision with root package name */
    private View f3936a7;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private View f3938b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private ImageView f3939b3;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    private SettingHelper f3940b4;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private v3.b f3941b5;

    /* JADX INFO: renamed from: b7, reason: collision with root package name */
    private View f3943b7;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private ImageView f3944c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private View f3945c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private ImageView f3946c3;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    private d4.e0 f3947c4;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    private long f3948c5;

    /* JADX INFO: renamed from: c7, reason: collision with root package name */
    private View f3950c7;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private ImageView f3951d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private TextView f3952d2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private ConstraintLayout f3953d3;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    private s3.d f3954d4;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    private long f3955d5;

    /* JADX INFO: renamed from: d7, reason: collision with root package name */
    private View f3957d7;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private ImageView f3958e1;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private RockerControlSuperView f3959e2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private ImageView f3960e3;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    private com.hy.syma.model.b f3961e4;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    private float f3962e5;

    /* JADX INFO: renamed from: e6, reason: collision with root package name */
    private LgVideoView f3963e6;

    /* JADX INFO: renamed from: e7, reason: collision with root package name */
    private View f3964e7;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private ConstraintLayout f3965f1;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private TextView f3966f2;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private TextView f3967f3;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    private float f3969f5;
    private View f7;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private CompassView f3971g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private ImageView f3972g2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private TextView f3973g3;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    private float f3975g5;
    private View g7;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private ImageView f3977h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private ImageView f3978h2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private TextView f3979h3;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    private int f3981h5;
    private View h7;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TextView f3983i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private ImageView f3984i2;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private TextView f3985i3;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    private int f3987i5;
    private View i7;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private ImageView f3989j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private Guideline f3990j2;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private TextView f3991j3;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    private boolean f3992j4;

    /* JADX INFO: renamed from: j6, reason: collision with root package name */
    private z0 f3994j6;
    private View j7;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private ImageView f3995k1;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private ImageView f3996k2;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private TextView f3997k3;
    private View k7;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private ConstraintLayout f4001l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private ImageView f4002l2;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private ImageView f4003l3;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    private com.hy.syma.mv.e f4005l5;
    private View l7;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private ImageView f4007m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private TextView f4008m2;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private TextView f4009m3;
    private View m7;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private HelperGridsView f4013n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private SeekBar f4014n2;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private TextView f4015n3;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private y3.c f4016n4;
    private View n7;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private HomeLayout f4019o1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private TextView f4020o2;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private ImageView f4021o3;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private int f4022o4;
    private View o7;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private ConstraintLayout f4025p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private TextView f4026p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private ImageView f4027p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private int f4028p4;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    private com.hy.syma.helper.g f4029p5;
    private View p7;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private ConstraintLayout f4031q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private RecyclerView f4032q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private ImageView f4033q3;
    private View q7;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private ConstraintLayout f4037r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private RecyclerView f4038r2;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private String f4039r3;
    private View r7;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private TextView f4043s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private ImageView f4044s2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private w3.a f4045s3;
    private View s7;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private TextView f4049t1;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private ImageView f4050t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private Thread f4051t3;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int f4052t4;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    private com.hy.syma.mv.h f4053t5;
    private View t7;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private TextView f4055u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private ImageView f4056u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    d4.k f4057u3;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    private d4.t0 f4059u5;

    /* JADX INFO: renamed from: u6, reason: collision with root package name */
    private Handler f4060u6;
    private View u7;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private MarqueeTextView f4061v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private ImageView f4062v2;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    private int f4065v5;

    /* JADX INFO: renamed from: v6, reason: collision with root package name */
    private View f4066v6;
    private View v7;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private ImageView f4068w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private TextView f4069w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private s4.a f4070w3;

    /* JADX INFO: renamed from: w6, reason: collision with root package name */
    private View f4073w6;
    private View w7;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private ImageView f4075x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private ImageView f4076x2;

    /* JADX INFO: renamed from: x6, reason: collision with root package name */
    private View f4080x6;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private ConstraintLayout f4082y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private ImageView f4083y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    private m4.b f4084y3;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private int f4085y4;

    /* JADX INFO: renamed from: y6, reason: collision with root package name */
    private View f4087y6;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private Button f4089z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private ConstraintLayout f4090z2;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private int f4092z4;

    /* JADX INFO: renamed from: z6, reason: collision with root package name */
    private View f4094z6;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f4067w0 = 100;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f4074x0 = 10;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f4081y0 = 100;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f4088z0 = 350;
    private int A0 = 100;
    private int B0 = 100;
    private int C0 = 10;
    private int D0 = 50;
    private int E0 = 10;
    private int F0 = 0;
    private int G0 = 5;
    private int H0 = 5;
    private int I0 = 0;
    private final int J0 = 4;
    private boolean K0 = false;
    private int L0 = -1;
    private int M0 = 25;
    private final int N0 = 1;
    private final int O0 = 2;
    private final int P0 = 3;
    private final int Q0 = 4;
    private final int R0 = 5;
    private final int S0 = 6;
    private final int T0 = 7;
    private boolean U0 = false;
    private n4.d W0 = new n4.d();

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f3937b1 = false;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private SDLSurface f4063v3 = null;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private boolean f4077x3 = true;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private boolean f4091z3 = false;
    private boolean B3 = false;
    private boolean C3 = false;
    private int D3 = 0;
    private boolean E3 = false;
    private boolean F3 = false;
    private int G3 = 0;
    DecimalFormat X3 = new DecimalFormat("0");

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    private int f3933a4 = 0;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    private Timer f3968f4 = new Timer();

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    private boolean f3974g4 = false;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    private int f3980h4 = 0;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    private boolean f3986i4 = false;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    private boolean f3998k4 = false;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    private boolean f4004l4 = false;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f4010m4 = false;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private int f4034q4 = 0;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private int f4040r4 = 78;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private int f4046s4 = 0;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private boolean f4058u4 = false;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f4064v4 = false;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private boolean f4071w4 = false;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private int f4078x4 = 0;
    private int C4 = 0;
    private boolean D4 = false;
    private boolean E4 = false;
    private s3.h J4 = null;
    private boolean K4 = false;
    private boolean L4 = false;
    private long M4 = 0;
    private long N4 = 0;
    private boolean O4 = false;
    private boolean P4 = false;
    private boolean Q4 = true;
    private boolean R4 = false;
    private boolean S4 = false;
    private boolean T4 = false;
    private boolean U4 = false;
    private boolean V4 = false;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    private boolean f3993j5 = false;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    private boolean f3999k5 = false;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    private boolean f4011m5 = false;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    private boolean f4017n5 = true;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    private boolean f4023o5 = false;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    private int f4035q5 = 0;

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    private int f4041r5 = 0;

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    private int f4047s5 = 0;

    /* JADX INFO: renamed from: w5, reason: collision with root package name */
    private int f4072w5 = 0;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    private int f4079x5 = 0;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    private int f4086y5 = -1;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    private boolean f4093z5 = false;
    private boolean A5 = false;
    private boolean B5 = false;
    private boolean C5 = false;
    private long H5 = 0;
    private long I5 = 0;
    private long J5 = 0;
    private long K5 = 0;
    private long L5 = 0;
    private long M5 = 0;
    private boolean N5 = false;
    private SDLMain R5 = null;

    /* JADX INFO: renamed from: a6, reason: collision with root package name */
    private ArrayList f3935a6 = new ArrayList();

    /* JADX INFO: renamed from: b6, reason: collision with root package name */
    private int f3942b6 = 0;

    /* JADX INFO: renamed from: c6, reason: collision with root package name */
    private ArrayList f3949c6 = new ArrayList();

    /* JADX INFO: renamed from: d6, reason: collision with root package name */
    private int f3956d6 = -1;

    /* JADX INFO: renamed from: f6, reason: collision with root package name */
    private com.hy.syma.helper.e f3970f6 = com.hy.syma.helper.e.f();

    /* JADX INFO: renamed from: g6, reason: collision with root package name */
    private View.OnTouchListener f3976g6 = new j();

    /* JADX INFO: renamed from: h6, reason: collision with root package name */
    private Handler f3982h6 = new s();

    /* JADX INFO: renamed from: i6, reason: collision with root package name */
    private com.hy.syma.model.d f3988i6 = new com.hy.syma.model.d();

    /* JADX INFO: renamed from: k6, reason: collision with root package name */
    String f4000k6 = "";

    /* JADX INFO: renamed from: l6, reason: collision with root package name */
    int f4006l6 = 0;

    /* JADX INFO: renamed from: m6, reason: collision with root package name */
    int f4012m6 = 0;

    /* JADX INFO: renamed from: n6, reason: collision with root package name */
    private boolean f4018n6 = false;

    /* JADX INFO: renamed from: o6, reason: collision with root package name */
    private OutputStream f4024o6 = null;

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    private String f4030p6 = "";

    /* JADX INFO: renamed from: q6, reason: collision with root package name */
    public BroadcastReceiver f4036q6 = new i0();

    /* JADX INFO: renamed from: r6, reason: collision with root package name */
    private float[] f4042r6 = new float[3];

    /* JADX INFO: renamed from: s6, reason: collision with root package name */
    private float[] f4048s6 = new float[3];

    /* JADX INFO: renamed from: t6, reason: collision with root package name */
    private SensorEventListener f4054t6 = new j0();

    class a implements b1.a {
        a() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.mPro.SdFormat();
                t4.d0.g(SDLActivity.getContext(), SDLActivity.getContext().getResources().getString(R.string.tf_format_in));
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
            MainActivity.this.V0 = null;
        }
    }

    class a0 implements Runnable {
        a0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time();
            time.setToNow();
            MainActivity.this.Y3.g(t4.m.c(t3.c.DATE_TIME_SET, time.year, time.month + 1, time.monthDay, time.hour, time.minute, time.second));
        }
    }

    private class a1 extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f4098b;

        public a1() {
            byte[] bArr = new byte[17];
            this.f4098b = bArr;
            this.f4098b = SDLActivity.getEncData(bArr, bArr.length);
            if (MainActivity.x7) {
                Log.i("MainActivity", "live555 TcpInitThread dst getEncData:" + t4.c.b(this.f4098b));
            }
        }

        public boolean a() {
            return this.f4097a;
        }

        public void b(boolean z7) {
            this.f4097a = z7;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean zH;
            super.run();
            if (MainActivity.x7) {
                Log.i("MainActivity", "TcpInitThread；");
            }
            while (!this.f4097a) {
                if (MainActivity.x7) {
                    Log.i("MainActivity", "TcpInitThread RUN");
                }
                if (!MainActivity.this.Y3.b()) {
                    zH = false;
                } else if (SDLActivity.isPassEnc()) {
                    if (MainActivity.x7) {
                        Log.i("MainActivity", "TcpInitThread live555 followMode；MSG_TCP_CONNECTED");
                    }
                    MainActivity.this.Y3.g(t4.m.i(1, ""));
                    MainActivity.this.f3982h6.sendEmptyMessage(33);
                    zH = true;
                } else {
                    zH = MainActivity.this.Y3.h(this.f4098b);
                }
                if (zH) {
                    this.f4097a = true;
                    return;
                } else {
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                }
            }
        }
    }

    class b implements b1.a {
        b() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.U0 = true;
                MainActivity.this.b8(t3.c.FORMAT, 2);
                MainActivity.this.R7(SDLActivity.getContext().getResources().getString(R.string.tf_format_in));
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
            MainActivity.this.V0 = null;
        }
    }

    class b0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4103c;

        b0(t3.c cVar, String str, int i7) {
            this.f4101a = cVar;
            this.f4102b = str;
            this.f4103c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.Y3.g(t4.m.k(this.f4101a, this.f4102b, this.f4103c));
        }
    }

    class c implements b1.a {
        c() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.x7();
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class c0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4108c;

        c0(t3.c cVar, int i7, int i8) {
            this.f4106a = cVar;
            this.f4107b = i7;
            this.f4108c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.Y3.g(t4.m.j(this.f4106a, this.f4107b, this.f4108c));
        }
    }

    class d implements b1.a {
        d() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.z7();
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class d0 implements t0.b {
        d0() {
        }

        @Override // d4.t0.b
        public void a(ArrayList arrayList, boolean z7) {
            MainActivity.this.f3982h6.sendMessage(MainActivity.this.f3982h6.obtainMessage(86, 0, 0, arrayList));
        }
    }

    class e implements b1.a {
        e() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.A7();
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class e0 implements d.b {
        e0() {
        }

        @Override // m4.d.b
        public void a(n4.d dVar) {
            MainActivity.this.f3982h6.obtainMessage(149, dVar).sendToTarget();
        }

        @Override // m4.d.b
        public void b(m4.b bVar) {
            MainActivity.this.f3982h6.obtainMessage(152, bVar).sendToTarget();
        }

        @Override // m4.d.b
        public void c(String str) {
        }

        @Override // m4.d.b
        public void d(boolean z7) {
            if (MainActivity.this.f3982h6 != null) {
                Log.d("MainActivity", "updateRemoteIdState: isUnLockTakeOffTag " + z7);
            }
        }

        @Override // m4.d.b
        public void e(byte[] bArr) {
            MainActivity.this.f3982h6.obtainMessage(150, bArr).sendToTarget();
        }
    }

    class f implements b1.a {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            MainActivity.this.F4.l(0);
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.F4.l(2);
                MainActivity.this.f3982h6.postDelayed(new Runnable() { // from class: com.hy.syma.activity.z6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5397a.c();
                    }
                }, 1000L);
                t4.d0.e(MainActivity.this, R.string.ble_model);
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class f0 implements Runnable {
        f0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.p8();
        }
    }

    class g implements d.e {
        g() {
        }

        @Override // s3.d.e
        public void a(String str) {
            MainActivity.this.f3940b4.L0(str);
            MainActivity.this.N5(str);
            MainActivity.this.f3954d4.dismiss();
        }
    }

    class g0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4118b;

        g0(int i7, int i8) {
            this.f4117a = i7;
            this.f4118b = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int i7 = this.f4117a;
                if (i7 > 0) {
                    Thread.sleep(i7);
                }
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            MainActivity.this.Y3.g(t4.m.d(t3.c.CMD_CAMERA_RESO_FPS_GET, this.f4118b));
        }
    }

    class h implements Runnable {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MainActivity mainActivity = MainActivity.this;
                t4.d0.g(mainActivity, mainActivity.getString(R.string.conn_first));
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f4122a;

            b(String str) {
                this.f4122a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                t4.d0.g(MainActivity.this, this.f4122a);
            }
        }

        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            if (MainActivity.this.J4.e() == null) {
                MainActivity.this.runOnUiThread(new a());
                return;
            }
            try {
                String str = "SN:" + MainActivity.this.f4039r3;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(400, 80, Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawColor(-1);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setTypeface(Typeface.createFromAsset(MainActivity.this.getAssets(), "fonts/OPPOSans.ttf"));
                paint.setFakeBoldText(true);
                paint.setTextSize(25.0f);
                Log.d("MainActivity", "println_XML getTextSize:" + paint.getTextSize());
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                Rect rect = new Rect();
                Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                int i7 = fontMetricsInt.bottom - fontMetricsInt.top;
                paint.getTextBounds(str, 0, str.length(), rect);
                int i8 = (400 - (rect.right - rect.left)) / 2;
                int i9 = ((80 - i7) / 2) - fontMetricsInt.top;
                paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                canvas.drawText(str, i8 - 5, i9, paint);
                string = MainActivity.this.J4.e().f(s3.g.a(bitmapCreateBitmap, 50, 10)) ? MainActivity.this.getString(R.string.send_success) : MainActivity.this.getString(R.string.send_fail);
                if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
            } catch (IOException e8) {
                string = MainActivity.this.getString(R.string.status_error) + e8.getMessage();
            } catch (Exception e9) {
                string = MainActivity.this.getString(R.string.status_error) + e9.getMessage();
            }
            MainActivity.this.runOnUiThread(new b(string));
        }
    }

    class h0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4126c;

        h0(int i7, String str, int i8) {
            this.f4124a = i7;
            this.f4125b = str;
            this.f4126c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.Y3.g(t4.m.l(t3.c.CMD_CAMERA_RESO_FPS_SET, this.f4124a, this.f4125b, this.f4126c));
        }
    }

    class i implements b1.a {
        i() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.Q3.setCircleGpsLat(MainActivity.this.U3.getAirplaneLat());
                MainActivity.this.Q3.setCircleGpsLon(MainActivity.this.U3.getAirplaneLon());
                MainActivity.this.Q3.setCircleSpeed(MainActivity.this.Q4 ? MainActivity.this.G0 * (-10) : MainActivity.this.G0 * 10);
                MainActivity.this.Q3.setCircleAltitude(MainActivity.this.F0 * 10);
                MainActivity.this.Q3.setCircleRadius(MainActivity.this.H0 * 10);
                MainActivity.this.Q3.setCircleNumber(MainActivity.this.I0);
                MainActivity.this.W3.v(MainActivity.this.Q3);
                t4.d0.e(MainActivity.this, R.string.sending);
                if (MainActivity.this.O2.getVisibility() == 0) {
                    MainActivity.this.y7(2);
                }
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class i0 extends BroadcastReceiver {
        i0() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MainActivity mainActivity = MainActivity.this;
            mainActivity.I3 = com.hy.syma.helper.l.h(mainActivity.getApplicationContext()).l();
            String ssid = MainActivity.this.I3.getSSID();
            if (MainActivity.this.I3 != null) {
                MainActivity mainActivity2 = MainActivity.this;
                mainActivity2.C4 = WifiManager.calculateSignalLevel(mainActivity2.I3.getRssi(), 5);
                Log.i("MainActivity", "ssid=" + ssid + ",signalLevel=" + MainActivity.this.C4 + ",speed=" + MainActivity.this.I3.getLinkSpeed() + ",units=Mbps");
                MainActivity.this.f3982h6.sendEmptyMessage(81);
            }
        }
    }

    class j implements View.OnTouchListener {
        j() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (MainActivity.x7) {
                Log.d("MainActivity", "homeOnTouchLister；" + motionEvent.getAction());
            }
            if (motionEvent.getAction() == 1) {
                MainActivity.this.i8();
            }
            return true;
        }
    }

    class j0 implements SensorEventListener {
        j0() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i7) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent.sensor.getType() != 3) {
                return;
            }
            float f7 = (sensorEvent.values[0] * (-1.0f)) - 90.0f;
            float attitudeYaw = MainActivity.this.S3.getAttitudeYaw();
            MainActivity.this.f3971g1.setPhoneAngle(f7);
            MainActivity.this.f3971g1.setDroneAngle(attitudeYaw);
            MainActivity mainActivity = MainActivity.this;
            double dL0 = mainActivity.l0();
            double dM0 = MainActivity.this.m0();
            MainActivity mainActivity2 = MainActivity.this;
            float fU5 = (float) mainActivity.U5(dL0, dM0, mainActivity2.K, mainActivity2.L);
            float distance = MainActivity.this.U3.getDistance();
            float f8 = distance / 10.0f;
            float f9 = 1.0f;
            float f10 = 0.0f;
            if (f8 > 100.0f) {
                fU5 = 0.0f;
                f8 = 0.0f;
            } else if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            MainActivity.this.f3971g1.d(f7, attitudeYaw, fU5, f8);
            MainActivity.this.f3971g1.invalidate();
            float f11 = distance / 300.0f;
            if (f11 > 100.0f) {
                f9 = 0.0f;
            } else {
                f10 = fU5;
                if (f11 <= 1.0f) {
                    f9 = f11;
                }
            }
            MainActivity.this.D2.d(f7, attitudeYaw, f10, f9);
            MainActivity.this.D2.invalidate();
            MainActivity.this.F2.setRotation(f7);
        }
    }

    class k implements b1.a {

        class a implements Runnable {

            /* JADX INFO: renamed from: com.hy.syma.activity.MainActivity$k$a$a, reason: collision with other inner class name */
            class C0034a implements b1.a {

                /* JADX INFO: renamed from: com.hy.syma.activity.MainActivity$k$a$a$a, reason: collision with other inner class name */
                class RunnableC0035a implements Runnable {
                    RunnableC0035a() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        MainActivity.this.M3.setMagCor(0);
                        b4.a.n().J(MainActivity.this.M3);
                    }
                }

                C0034a() {
                }

                @Override // d4.b1.a
                public void a(View view, int i7, d4.b1 b1Var) {
                    if (i7 == R.id.submit_tv) {
                        MainActivity.this.M3.setMagCor(1);
                        b4.a.n().J(MainActivity.this.M3);
                        MainActivity.this.f3982h6.postDelayed(new RunnableC0035a(), 1000L);
                    }
                    com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
                    iVar.k(iVar.f5837c);
                    b1Var.dismiss();
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                lgPro lgpro;
                if (MainActivity.this.isFinishing() || MainActivity.this.isDestroyed() || MainActivity.this.getSupportFragmentManager().isStateSaved()) {
                    return;
                }
                if ((MainActivity.this.Y3.b() || (MainActivity.this.E4 && (lgpro = MainActivity.this.mPro) != null && lgpro.CntState() == 5 && MainActivity.this.mPro.PlayState() == 1)) && MainActivity.this.S3.getArmed() != 2) {
                    d4.b1.e(MainActivity.this, R.layout.dialog_calibrate_tips, new int[]{R.id.submit_tv, R.id.cancel_tv}).f(new C0034a()).i();
                }
            }
        }

        k() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.f3982h6.postDelayed(new a(), 1000L);
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class k0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4137b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4138c;

        k0(int i7, int i8, int i9) {
            this.f4136a = i7;
            this.f4137b = i8;
            this.f4138c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.Y3.g(t4.m.n(t3.c.CMD_MAINCAMERA_PIXEL_FPS_SET, this.f4136a, this.f4137b, this.f4138c));
        }
    }

    class l implements a.h {
        l() {
        }

        @Override // b4.a.h
        public void a() {
            if (MainActivity.this.f3982h6.hasMessages(68)) {
                MainActivity.this.f3982h6.removeMessages(68);
            }
            MainActivity.this.f3982h6.sendEmptyMessage(69);
        }
    }

    class l0 implements Runnable {
        l0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.Y3.g(t4.m.i(1, ""));
        }
    }

    class m implements b1.a {
        m() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                MainActivity.this.W3.t();
                MainActivity.this.M3.setFollowMe(1);
                MainActivity.this.w7();
                MainActivity.this.f3982h6.sendEmptyMessageDelayed(64, 1000L);
                com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                MainActivity.this.f3982h6.sendEmptyMessageDelayed(97, 2000L);
            }
            com.hy.syma.helper.i iVar2 = MainActivity.this.soundPoolHelper;
            iVar2.k(iVar2.f5837c);
            b1Var.dismiss();
        }
    }

    class m0 implements Handler.Callback {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.hy.syma.usb.g f4144a;

            a(com.hy.syma.usb.g gVar) {
                this.f4144a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f4144a.c() == 0) {
                    MainActivity.this.H5 = 0L;
                }
                if (MainActivity.this.f3947c4 != null) {
                    MainActivity.this.f3947c4.r(MainActivity.this.X0.g0());
                }
            }
        }

        m0() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == -8) {
                MainActivity.this.f3982h6.post(new a((com.hy.syma.usb.g) message.obj));
                return true;
            }
            if (i7 != -3) {
                return true;
            }
            MainActivity.this.H5 = 0L;
            return true;
        }
    }

    class n implements u.f {
        n() {
        }

        @Override // d4.u.f
        public void a(double d8, double d9) {
            MainActivity.this.r0(d8, d9, true, true);
            MainActivity.this.B0();
            MainActivity.this.d0();
        }

        @Override // d4.u.f
        public void b(int i7, int i8, boolean z7) {
            if (MainActivity.x7) {
                Log.i("MainActivity", "defWayPointResult:" + i7 + "," + i8);
            }
            MainActivity mainActivity = MainActivity.this;
            mainActivity.f5922x = i7;
            mainActivity.f5921w = i8;
            mainActivity.m8();
            MainActivity.this.P3.setMagDec(0);
            MainActivity.this.W3.u(MainActivity.this.P3);
            MainActivity.this.f3940b4.X0(MainActivity.this.f5922x);
            MainActivity.this.f3940b4.Y0(MainActivity.this.f5921w);
            MainActivity.this.f3940b4.G1(z7);
            MainActivity.this.s0();
            t4.d0.e(MainActivity.this, R.string.save_success);
            MainActivity.this.M3.setGpsMode(1);
            MainActivity.this.w7();
            MainActivity.this.f3982h6.sendEmptyMessageDelayed(65, 1000L);
        }
    }

    class n0 implements Runnable {
        n0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.M3.setGoaway(0);
            MainActivity.this.w7();
            MainActivity.this.W3.q();
        }
    }

    class o implements w0.b {
        o() {
        }

        @Override // d4.w0.b
        public void a() {
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5839e);
            MainActivity.this.x();
            MainActivity.this.M3.setAutoTakeoff(1);
            MainActivity.this.w7();
            MainActivity.this.f3982h6.sendEmptyMessageDelayed(4, 1000L);
        }
    }

    class o0 implements Runnable {
        o0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.N3.setFarFly(0);
            MainActivity.this.W3.H(MainActivity.this.N3);
        }
    }

    class p implements w0.b {
        p() {
        }

        @Override // d4.w0.b
        public void a() {
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5839e);
            MainActivity.this.x();
            MainActivity.this.M3.setAutoLand(1);
            MainActivity.this.w7();
            MainActivity.this.f3982h6.sendEmptyMessageDelayed(10, 1000L);
        }
    }

    class p0 implements View.OnTouchListener {
        p0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                MainActivity.this.M3.setPTZ_V(2);
            } else if (motionEvent.getAction() == 1) {
                MainActivity.this.M3.setPTZ_V(0);
            }
            return true;
        }
    }

    class q implements b1.a {
        q() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                if (MainActivity.this.K4) {
                    t4.d0.e(MainActivity.this, R.string.open_vison_follow_tips);
                } else {
                    MainActivity.A7 = 7;
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.T5(mainActivity.f3933a4, MainActivity.A7, MainActivity.this.V4);
                    MainActivity.this.K7(MainActivity.A7);
                    MainActivity.this.L7(true);
                    MainActivity.this.C0();
                    if (MainActivity.this.f3982h6.hasMessages(34)) {
                        MainActivity.this.f3982h6.removeMessages(34);
                        MainActivity.this.M1.setVisibility(4);
                    }
                    MainActivity.this.y7(5);
                    MainActivity.this.f4061v1.setText(MainActivity.this.getResources().getString(R.string.master_track_roll_tips));
                    MainActivity.this.f4061v1.g();
                }
            }
            com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class q0 implements Runnable {
        q0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.M3.setFastup(0);
            MainActivity.this.w7();
        }
    }

    class r implements b1.a {
        r() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                if (MainActivity.this.K4) {
                    t4.d0.e(MainActivity.this, R.string.open_vison_follow_tips);
                } else {
                    MainActivity.A7 = 5;
                    com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
                    iVar.k(iVar.f5837c);
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.T5(mainActivity.f3933a4, MainActivity.A7, MainActivity.this.V4);
                    MainActivity.this.K7(MainActivity.A7);
                    if (MainActivity.this.f3982h6.hasMessages(34)) {
                        MainActivity.this.f3982h6.removeMessages(34);
                        MainActivity.this.M1.setVisibility(4);
                    }
                    MainActivity.this.C0();
                    MainActivity.this.f3959e2.setDoubleHideMode(true);
                    MainActivity.this.f3959e2.setVisibility(0);
                    MainActivity.this.y7(5);
                    MainActivity.this.f4061v1.setText(MainActivity.this.getResources().getString(R.string.palm_track_roll_tips));
                    MainActivity.this.f4061v1.g();
                }
            }
            com.hy.syma.helper.i iVar2 = MainActivity.this.soundPoolHelper;
            iVar2.k(iVar2.f5837c);
            b1Var.dismiss();
        }
    }

    class r0 implements Runnable {
        r0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.N3.setSkyFly(0);
            MainActivity.this.W3.H(MainActivity.this.N3);
        }
    }

    class s extends Handler {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (MainActivity.x7) {
                    Log.i("MainActivity", "启动码流");
                }
                MainActivity.this.U7();
            }
        }

        class b extends TimerTask {
            b() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (MainActivity.this.j6()) {
                    int i7 = MainActivity.this.f4092z4;
                    int i8 = MainActivity.this.B4;
                    int i9 = (i8 * 8) / 1024;
                    Log.i("MainActivity", "dataCount:" + i8 + "; kbps:" + i9 + "; tmpFps:" + i7);
                    byte b8 = (byte) ((i9 >> 8) & 255);
                    byte b9 = (byte) (i9 & 255);
                    byte b10 = (byte) (i7 & 255);
                    MainActivity.this.W3.x(new byte[]{-120, 7, b8, b9, b10, (byte) ((b10 ^ (b8 ^ b9)) & 255), -103});
                }
            }
        }

        class c implements f1.c {
            c() {
            }

            @Override // f1.c
            public boolean a(o0.o oVar, Object obj, g1.h hVar, boolean z7) {
                return false;
            }

            @Override // f1.c
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean b(Bitmap bitmap, Object obj, g1.h hVar, l0.a aVar, boolean z7) {
                if (s.this.hasMessages(36)) {
                    MainActivity.this.N1.setVisibility(0);
                }
                return false;
            }
        }

        class d implements b1.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ArrayList f4160a;

            d(ArrayList arrayList) {
                this.f4160a = arrayList;
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.submit_tv) {
                    MainActivity.this.f3982h6.sendMessage(MainActivity.this.f3982h6.obtainMessage(116, 1, 0, this.f4160a));
                }
                b1Var.dismiss();
            }
        }

        class e implements b1.a {
            e() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
            }
        }

        class f implements b1.a {
            f() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.cancel_tv) {
                    t4.d0.e(MainActivity.this, R.string.tf_format_cancel);
                } else if (i7 == R.id.submit_tv) {
                    MainActivity.this.b8(t3.c.FORMAT, 0);
                    MainActivity.this.R7(SDLActivity.getContext().getResources().getString(R.string.tf_format_in));
                }
                com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
                MainActivity.this.V0 = null;
            }
        }

        s() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            lgPro lgpro;
            int i7 = message.what;
            if (i7 == 0) {
                MainActivity.this.B7();
            }
            if (i7 == 1) {
                MainActivity.this.H3++;
                if (MainActivity.this.P5 == null) {
                    String strM = t4.c0.m(MainActivity.this.H3);
                    if (MainActivity.this.f3940b4.j()) {
                        strM = "TF:" + strM;
                    }
                    MainActivity.this.P1.setText(strM);
                    MainActivity.this.Q1.setText(strM);
                    if (MainActivity.this.H3 == 300) {
                        sendEmptyMessage(41);
                        return;
                    } else {
                        MainActivity.this.f3982h6.sendEmptyMessageDelayed(1, 1000L);
                        return;
                    }
                }
                MainActivity.this.f4020o2.setText(MainActivity.this.H3 + "s");
                MainActivity.this.P1.setText(MainActivity.this.H3 + "s");
                MainActivity.this.Q1.setText(MainActivity.this.H3 + "s");
                if (MainActivity.this.H3 < MainActivity.this.P5.g()) {
                    MainActivity.this.f4014n2.setProgress(MainActivity.this.H3);
                }
                if (MainActivity.this.H3 <= MainActivity.this.P5.g()) {
                    MainActivity.this.f3982h6.sendEmptyMessageDelayed(1, 1000L);
                    return;
                } else {
                    MainActivity mainActivity = MainActivity.this;
                    mainActivity.E7(mainActivity.L4, true, true, false);
                    return;
                }
            }
            if (i7 == 3) {
                int frameCount = SDLActivity.getFrameCount();
                SDLActivity.getTrackFPS();
                if (frameCount >= 5) {
                    MainActivity.this.f4078x4 = 0;
                }
                if (MainActivity.this.f4092z4 < 10 || MainActivity.this.f4085y4 >= 10) {
                    if (MainActivity.this.f4092z4 < 10 && MainActivity.this.f4085y4 >= 10) {
                        if (MainActivity.this.f3982h6.hasMessages(265)) {
                            MainActivity.this.f3982h6.removeMessages(265);
                        }
                        MainActivity.this.R5();
                    }
                } else if (!MainActivity.this.f3982h6.hasMessages(265)) {
                    MainActivity.this.f3982h6.sendEmptyMessageDelayed(265, 5000L);
                }
                MainActivity.this.f4069w2.setText("wifiInfo:" + MainActivity.this.A3);
                t4.y.a(MainActivity.this.Y3, t3.c.CMD_RK_CPU_TEMP_REPORT, -1);
                MainActivity mainActivity2 = MainActivity.this;
                mainActivity2.f4092z4 = mainActivity2.f4085y4;
                MainActivity.this.f4085y4 = 0;
                MainActivity mainActivity3 = MainActivity.this;
                mainActivity3.B4 = mainActivity3.A4;
                MainActivity.this.A4 = 0;
                sendEmptyMessageDelayed(3, 1000L);
                return;
            }
            if (i7 == 4) {
                MainActivity.this.M3.setAutoTakeoff(0);
                MainActivity.this.w7();
                return;
            }
            if (i7 == 5) {
                MainActivity.this.M3.setStop(0);
                MainActivity.this.w7();
                return;
            }
            if (i7 == 6) {
                MainActivity.this.M3.setFlipMode(0);
                MainActivity.this.w7();
                return;
            }
            if (i7 == 48) {
                MainActivity.this.onBackPressed();
                return;
            }
            if (i7 == 49) {
                MainActivity.this.u7();
                MainActivity.this.t7();
                if (MainActivity.x7) {
                    Log.e("MainActivity", "MSG_LIVE_PLAY_FAIL:live555 fail");
                    return;
                }
                return;
            }
            switch (i7) {
                case 10:
                    MainActivity.this.M3.setAutoLand(0);
                    MainActivity.this.w7();
                    break;
                case 11:
                    MainActivity.this.M3.setLockUnlock(0);
                    MainActivity.this.w7();
                    break;
                case 12:
                    if (MainActivity.this.S3.getLowBat() == 1) {
                        MainActivity.this.Y1.setImageResource(R$drawable.feidianliang0);
                        if (MainActivity.this.f4055u1.getVisibility() != 0) {
                            MainActivity.this.f4055u1.setVisibility(0);
                            MainActivity.this.f4055u1.startAnimation(MainActivity.this.J3.g());
                            MainActivity.this.Y1.startAnimation(MainActivity.this.J3.g());
                        }
                        if (!MainActivity.this.f3982h6.hasMessages(85)) {
                            MainActivity.this.f3982h6.sendEmptyMessage(85);
                        }
                        MainActivity.this.f4061v1.setText(MainActivity.this.getResources().getString(R.string.lowbat_roll_tips));
                        MainActivity.this.f4061v1.g();
                        MainActivity.this.R5();
                    } else if (MainActivity.this.S3.getLowBat() == 2) {
                        MainActivity.this.Y1.setImageResource(R$drawable.hs790_control_r_electricquantity0r);
                        if (MainActivity.this.f4055u1.getVisibility() != 0) {
                            MainActivity.this.f4055u1.setVisibility(0);
                            MainActivity.this.f4055u1.startAnimation(MainActivity.this.J3.g());
                            MainActivity.this.Y1.startAnimation(MainActivity.this.J3.g());
                        }
                        if (MainActivity.this.f4091z3) {
                            MainActivity mainActivity4 = MainActivity.this;
                            mainActivity4.E7(mainActivity4.L4, true, false, false);
                        }
                        MainActivity.this.R5();
                    }
                    break;
                case 13:
                    if (MainActivity.this.S3.getFlyMode() == 1) {
                        if (MainActivity.this.f4043s1.getVisibility() != 0) {
                            MainActivity.this.f4043s1.clearAnimation();
                            MainActivity.this.f4043s1.setVisibility(0);
                            MainActivity.this.f4043s1.startAnimation(MainActivity.this.J3.g());
                            MainActivity.this.f3995k1.setImageResource(R$drawable.fanhang_pre);
                            MainActivity.this.f4031q1.setVisibility(8);
                            MainActivity.this.f4061v1.setText(MainActivity.this.getResources().getString(R.string.gohome_roll_tips));
                            MainActivity.this.f4061v1.g();
                        }
                        MainActivity.this.f4075x1.setImageResource(R$drawable.gengduo);
                    } else if (MainActivity.this.f4043s1.getVisibility() == 0) {
                        MainActivity.this.f4043s1.clearAnimation();
                        MainActivity.this.f4043s1.setVisibility(8);
                        MainActivity.this.f3995k1.setImageResource(R$drawable.fanhang);
                    }
                    if (MainActivity.this.S3.getFlyMode() == 2) {
                        MainActivity.this.f4075x1.setImageResource(R$drawable.zhurengensui_pre);
                        MainActivity.this.f4061v1.setText(MainActivity.this.getResources().getString(R.string.gps_track_roll_tips));
                        MainActivity.this.f4061v1.g();
                        if (MainActivity.this.f3982h6.hasMessages(97)) {
                            MainActivity.this.f3982h6.removeMessages(97);
                        }
                    }
                    if (MainActivity.this.S3.getFlyMode() == 3) {
                        MainActivity.this.f4075x1.setImageResource(R$drawable.circle_btn_pre);
                        MainActivity.this.f4061v1.setText(MainActivity.this.getResources().getString(R.string.round_roll_tips));
                        MainActivity.this.f4061v1.g();
                    } else if (MainActivity.this.f3946c3.isSelected()) {
                        MainActivity.this.f3946c3.setSelected(false);
                    }
                    if (MainActivity.this.S3.getFlyMode() == 4) {
                        MainActivity.this.f4075x1.setImageResource(R$drawable.guiji_pre);
                        MainActivity.this.f4061v1.setText(MainActivity.this.getResources().getString(R.string.waypoint_roll_tips));
                        MainActivity.this.f4061v1.g();
                    } else {
                        MainActivity.this.c0();
                    }
                    if (MainActivity.this.S3.getFlyMode() == 0) {
                        MainActivity.this.f4075x1.setImageResource(R$drawable.gengduo);
                    }
                    MainActivity.this.n8();
                    break;
                default:
                    switch (i7) {
                        case 18:
                            if (MainActivity.this.f3961e4 == null || MainActivity.this.f3961e4.i() != 1006) {
                                MainActivity mainActivity5 = MainActivity.this;
                                mainActivity5.q8(mainActivity5.S3.getBatVal(), MainActivity.this.S3.getLowBat() == 0);
                            }
                            break;
                        case 23:
                            if (MainActivity.x7) {
                                Log.e("MainActivity", "MSG_FLY_RECEIVE_LANDED tt");
                            }
                            if (MainActivity.this.S3.getAutoLand() == 1) {
                                MainActivity.this.D1.setSelected(true);
                                MainActivity.this.D1.setImageResource(R.drawable.src_landing);
                            } else {
                                MainActivity.this.D1.setSelected(false);
                            }
                            break;
                        case 31:
                            if (MainActivity.this.S3.getRcFastMode() == 0) {
                                MainActivity.this.f4040r4 = 38;
                                MainActivity.this.N2.setImageResource(R$drawable.b50);
                                if (MainActivity.this.f3982h6.hasMessages(276)) {
                                    MainActivity.this.f3982h6.removeMessages(276);
                                }
                                MainActivity.this.I1.setText(R.string.speed_l);
                                MainActivity.this.f3982h6.sendEmptyMessageDelayed(29, 2000L);
                            } else if (MainActivity.this.S3.getRcFastMode() == 1 || MainActivity.this.S3.getRcFastMode() == 2) {
                                MainActivity.this.f4040r4 = 128;
                                MainActivity.this.N2.setImageResource(R$drawable.b100);
                                if (MainActivity.this.f3982h6.hasMessages(276)) {
                                    MainActivity.this.f3982h6.removeMessages(276);
                                }
                                MainActivity.this.I1.setText(R.string.speed_h);
                                MainActivity.this.f3982h6.sendEmptyMessageDelayed(29, 2000L);
                            } else {
                                MainActivity.this.f3982h6.sendEmptyMessageDelayed(276, 5000L);
                            }
                            break;
                        case 32:
                            if (MainActivity.x7) {
                                Log.e("MainActivity", "MSG_FLY_RECEIVE_TAKEOFF xxx");
                            }
                            if (MainActivity.this.S3.getTakeoff() == 1) {
                                MainActivity.this.D1.setSelected(true);
                                MainActivity.this.D1.setImageResource(R.drawable.src_take_off);
                            } else {
                                MainActivity.this.D1.setSelected(false);
                                if (MainActivity.this.S3.getArmed() == 2) {
                                    MainActivity.this.D1.setImageResource(R.drawable.src_landing);
                                }
                            }
                            break;
                        case 33:
                            MainActivity mainActivity6 = MainActivity.this;
                            mainActivity6.f3961e4 = mainActivity6.f3940b4.h();
                            if (MainActivity.this.f3961e4 == null) {
                                WifiInfo wifiInfoL = com.hy.syma.helper.l.h(MainActivity.this.getApplicationContext()).l();
                                if (wifiInfoL != null && wifiInfoL.getSSID().startsWith("\"M8_")) {
                                    MainActivity.this.f3961e4 = new com.hy.syma.model.b(1, 1280, 720);
                                } else if (wifiInfoL != null && wifiInfoL.getSSID().startsWith("\"H8_")) {
                                    MainActivity.this.f3961e4 = new com.hy.syma.model.b(0, 1280, 720);
                                } else if (wifiInfoL != null && wifiInfoL.getSSID().startsWith("\"shoX_")) {
                                    MainActivity.this.f3961e4 = new com.hy.syma.model.b(0, 1280, 720);
                                }
                            }
                            if (MainActivity.this.f3961e4 != null) {
                                if (MainActivity.x7) {
                                    Log.i("MainActivity", "live555 MSG_TCP_CONNECTED: " + MainActivity.this.f3961e4.toString());
                                }
                                MainActivity mainActivity7 = MainActivity.this;
                                mainActivity7.f3998k4 = mainActivity7.f3961e4.h() != 0;
                                if (MainActivity.this.f3961e4.h() == 4 && MainActivity.this.f3961e4.c() == 3) {
                                    MainActivity.this.K0 = true;
                                }
                                MainActivity mainActivity8 = MainActivity.this;
                                mainActivity8.f4022o4 = mainActivity8.f3961e4.l();
                                MainActivity mainActivity9 = MainActivity.this;
                                mainActivity9.f4028p4 = mainActivity9.f3961e4.g();
                                SDLActivity.setPlatform(MainActivity.this.f3961e4.h(), MainActivity.this.f3961e4.l(), MainActivity.this.f3961e4.g());
                                MainActivity mainActivity10 = MainActivity.this;
                                mainActivity10.D4 = mainActivity10.f3940b4.y().equals("HS790");
                                if (MainActivity.this.X0.i0()) {
                                    MainActivity.this.K0 = true;
                                    MainActivity.this.U7();
                                } else if (MainActivity.this.f3961e4.h() == 7 || MainActivity.this.f3961e4.h() == 10 || MainActivity.this.f3961e4.h() == 9) {
                                    MainActivity mainActivity11 = MainActivity.this;
                                    mainActivity11.K0 = mainActivity11.f3940b4.E0();
                                    if (MainActivity.x7) {
                                        Log.i("MainActivity", "查询码流类型");
                                    }
                                    MainActivity.this.Z7();
                                    MainActivity.this.f3982h6.postDelayed(new a(), 1000L);
                                } else {
                                    MainActivity.this.U7();
                                }
                                if (MainActivity.this.f3961e4.h() == 7 || MainActivity.this.f3961e4.h() == 10 || MainActivity.this.f3961e4.h() == 9) {
                                    MainActivity.this.A0 = 100;
                                    MainActivity.this.f4088z0 = 500;
                                    if (MainActivity.this.f3961e4.h() == 7 && MainActivity.this.f3961e4.b() == 109 && MainActivity.this.f3940b4.u0().equals("1.2.36")) {
                                        MainActivity.this.f4088z0 = 350;
                                    }
                                } else if (MainActivity.this.f3961e4.b() == 118 || MainActivity.this.f3961e4.b() == 120) {
                                    MainActivity.this.A0 = 100;
                                    MainActivity.this.f4088z0 = 500;
                                } else if (MainActivity.this.f3961e4.b() == 104) {
                                    MainActivity.this.A0 = 100;
                                    MainActivity.this.f4088z0 = 350;
                                } else if (MainActivity.this.f3961e4.h() == 6) {
                                    MainActivity.this.f4088z0 = 500;
                                }
                                if (MainActivity.this.f3940b4.j()) {
                                    MainActivity.this.W2.setImageResource(R$drawable.sdk);
                                } else {
                                    MainActivity.this.W2.setImageResource(R$drawable.sdk1);
                                }
                                MainActivity.this.P3.setMagDec(0);
                                MainActivity.this.m8();
                                if (t4.h.b(MainActivity.this.f3961e4)) {
                                    MainActivity.this.W3.A(MainActivity.this.P3);
                                } else {
                                    MainActivity.this.W3.u(MainActivity.this.P3);
                                }
                                MainActivity.this.W3.j();
                                MainActivity.this.V7();
                                if (MainActivity.this.f3961e4.v()) {
                                    MainActivity.this.W5(0, 0);
                                }
                                if ((MainActivity.this.f3961e4.h() == 6 || MainActivity.this.f3961e4.h() == 7 || MainActivity.this.f3961e4.h() == 10 || MainActivity.this.f3961e4.h() == 9) && (MainActivity.this.f3961e4.h() == 7 || MainActivity.this.f3961e4.h() == 10 || MainActivity.this.f3961e4.h() == 9)) {
                                    MainActivity.this.f3968f4.schedule(new b(), 1000L, 1000L);
                                }
                                t4.d0.e(MainActivity.this, R.string.device_connect);
                                break;
                            }
                            break;
                        case 34:
                            if (MainActivity.x7) {
                                Log.d("MainActivity", "Android_JNI_OnTakePhoto MSG_TAKE_PHOTO_FROM_JNI");
                            }
                            MainActivity.this.f3980h4++;
                            if (MainActivity.this.f3980h4 == 1) {
                                MainActivity.this.M1.setVisibility(0);
                                MainActivity.this.M1.setImageResource(R$drawable.icon_1);
                                sendEmptyMessageDelayed(34, 800L);
                            } else if (MainActivity.this.f3980h4 == 2) {
                                MainActivity.this.M1.setImageResource(R$drawable.icon_2);
                                sendEmptyMessageDelayed(34, 800L);
                            } else if (MainActivity.this.f3980h4 == 3) {
                                MainActivity.this.M1.setImageResource(R$drawable.icon_3);
                                sendEmptyMessageDelayed(37, 800L);
                            }
                            break;
                        case 35:
                            i0.c.r(MainActivity.this).k().k((String) message.obj).i(new c()).g(MainActivity.this.N1);
                            if (hasMessages(36)) {
                                removeMessages(36);
                            }
                            sendEmptyMessageDelayed(36, 3000L);
                            break;
                        case 36:
                            MainActivity.this.N1.setVisibility(8);
                            break;
                        case 37:
                            MainActivity.this.M1.setVisibility(4);
                            MainActivity.this.Y7(false);
                            break;
                        case 38:
                            if (MainActivity.x7) {
                                Log.w("MainActivity", "MSG_TCP_BREAK");
                            }
                            MainActivity.this.f4039r3 = null;
                            if (MainActivity.this.j6()) {
                                MainActivity.this.f8();
                                MainActivity.this.a8();
                            }
                            MainActivity mainActivity12 = MainActivity.this;
                            mainActivity12.f4012m6 = 0;
                            mainActivity12.f4006l6 = 0;
                            break;
                        case 39:
                            t4.d0.e(SDLActivity.getContext(), R.string.no_enough_storage_to_record);
                            break;
                        case 40:
                            t4.d0.e(SDLActivity.getContext(), R.string.no_enough_storage_to_take_photo);
                            break;
                        case 41:
                            if (MainActivity.x7) {
                                Log.i("MainActivity", "MSG_RESTART_RECORD");
                            }
                            MainActivity mainActivity13 = MainActivity.this;
                            mainActivity13.E7(mainActivity13.L4, false, false, false);
                            t4.d0.e(SDLActivity.getContext(), R.string.saved_and_rerecord);
                            MainActivity mainActivity14 = MainActivity.this;
                            mainActivity14.D7(mainActivity14.L4, false);
                            break;
                        case 58:
                            if (MainActivity.A7 == 7) {
                                MainActivity mainActivity15 = MainActivity.this;
                                mainActivity15.T5(mainActivity15.f3933a4, MainActivity.A7, MainActivity.this.V4);
                                MainActivity.this.L7(true);
                            }
                            break;
                        case 103:
                            float altitude = MainActivity.this.D4 ? MainActivity.this.U3.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED : (MainActivity.this.U3.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) / 10.0f;
                            MainActivity.this.S1.setText(t4.z.c(MainActivity.this.Z5, altitude));
                            if (MainActivity.this.S3.getMode_gps() != 1 && altitude >= 15.0f && MainActivity.this.Z4 < 15.0f) {
                                t4.d0.f(MainActivity.this, R.string.not_gps_tips, 1);
                            }
                            MainActivity mainActivity16 = MainActivity.this;
                            int i8 = mainActivity16.f5922x;
                            if (mainActivity16.Z5 == 0) {
                                i8 = (int) (((double) i8) / 3.2808399200439453d);
                            }
                            float f7 = i8;
                            if (altitude - f7 >= -3.0f && MainActivity.this.Z4 - f7 < -3.0f) {
                                MainActivity.this.f3982h6.obtainMessage(277, Integer.valueOf(R.string.on_max_height)).sendToTarget();
                                MainActivity.this.f3982h6.sendEmptyMessageDelayed(278, 5000L);
                            }
                            MainActivity.this.Z4 = altitude;
                            break;
                        case 104:
                            float distance = MainActivity.this.U3.getDistance();
                            if (!MainActivity.this.D4) {
                                distance /= 10.0f;
                            }
                            MainActivity mainActivity17 = MainActivity.this;
                            int i9 = mainActivity17.f5921w;
                            if (mainActivity17.Z5 == 0) {
                                MainActivity.this.T1.setText(MainActivity.this.X3.format(((double) distance) * 3.2808399200439453d) + "ft");
                                i9 = (int) (((double) i9) / 3.2808399200439453d);
                            } else {
                                MainActivity.this.T1.setText(distance + "m");
                            }
                            float f8 = i9;
                            if (distance - f8 >= -3.0f && MainActivity.this.f3934a5 - f8 < -3.0f) {
                                MainActivity.this.f3982h6.obtainMessage(277, Integer.valueOf(R.string.on_max_distance)).sendToTarget();
                                MainActivity.this.f3982h6.sendEmptyMessageDelayed(278, 5000L);
                            }
                            MainActivity.this.f3934a5 = distance;
                            break;
                        case 105:
                            MainActivity.this.U1.setText(t4.z.d(MainActivity.this.Z5, MainActivity.this.U3.getVelocity() / 10.0f));
                            break;
                        case 112:
                            MainActivity.this.V1.setText(t4.z.d(MainActivity.this.Z5, MainActivity.this.U3.getSpeed() / 10.0f));
                            break;
                        case 113:
                            if (MainActivity.this.A2.getVisibility() != 0) {
                                MainActivity.this.A2.setVisibility(0);
                            }
                            MainActivity.this.A2.setProgress(message.arg1);
                            if (MainActivity.this.f3999k5 && message.arg1 == 100) {
                                MainActivity.this.f3999k5 = false;
                                MainActivity.this.A2.setVisibility(8);
                                MainActivity.this.f3986i4 = false;
                                if (message.obj != null) {
                                    t4.q.b(SDLActivity.getContext(), ((File) message.obj).getPath());
                                }
                                break;
                            }
                            break;
                        case 114:
                            if (MainActivity.this.X5 != null) {
                                Log.e("MainActivity", "GPUImageRenderer setAlpha:");
                                MainActivity.this.X5.setAlpha(1.0f);
                            }
                            break;
                        case 116:
                            if (message.arg1 == 1) {
                                Intent intent = new Intent(MainActivity.this, (Class<?>) PreviewActivity.class);
                                intent.putExtras(message.getData());
                                ArrayList<? extends Parcelable> arrayList = (ArrayList) message.obj;
                                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                    if (MainActivity.x7) {
                                        Log.i("MainActivity", "INTENT_EXTRA_IMAGE_URLS getBundle :" + ((GalleryInfo) arrayList.get(i10)).toString());
                                    }
                                }
                                intent.putParcelableArrayListExtra("image_urls", arrayList);
                                MainActivity.this.startActivity(intent);
                            }
                            break;
                        case 118:
                            MainActivity.this.x0(r0.S3.getAttitudeYaw() / (-1.0f));
                            break;
                        case 120:
                            if (MainActivity.this.f3940b4.j()) {
                                MainActivity.this.W2.setImageResource(R$drawable.sdk);
                            } else {
                                MainActivity.this.W2.setImageResource(R$drawable.sdk1);
                            }
                            break;
                        case 121:
                            if (MainActivity.this.f3961e4 != null || ((lgpro = MainActivity.this.mPro) != null && lgpro.CntState() == 5)) {
                                int[] iArr = (int[]) message.obj;
                                MainActivity.this.t8(iArr[0], iArr[1]);
                                if (!MainActivity.this.f3940b4.j() && MainActivity.this.V0 != null && MainActivity.this.V0.isAdded()) {
                                    MainActivity.this.V0.dismiss();
                                    MainActivity.this.V0 = null;
                                    break;
                                } else if (MainActivity.this.f3961e4 != null && iArr.length >= 3 && iArr[2] == 1) {
                                    MainActivity.this.V0 = d4.b1.e(SDLActivity.getContext(), R.layout.dialog_choice, new int[]{R.id.cancel_tv, R.id.submit_tv}).f(new f()).h(SDLActivity.getContext().getString(R.string.tf_format), R.id.content_tv);
                                    MainActivity.this.V0.i();
                                    break;
                                }
                            }
                            break;
                        case 128:
                            d4.k kVar = MainActivity.this.f4057u3;
                            if (kVar != null && kVar.isVisible()) {
                                MainActivity.this.f4057u3.dismiss();
                                MainActivity.this.f4057u3 = null;
                            }
                            t4.d0.e(MainActivity.this, R.string.tf_format_success);
                            MainActivity.this.b8(t3.c.CARD_INFO_GET, -1);
                            break;
                        case 129:
                            if (MainActivity.this.f3986i4) {
                                MainActivity.this.f3986i4 = false;
                            }
                            break;
                        case 130:
                            if (MainActivity.x7) {
                                Log.e("MainActivity", "MSG_IN_RECORD");
                            }
                            if (MainActivity.this.f4077x3) {
                                MainActivity.this.C1.setSelected(true);
                                MainActivity.this.f4077x3 = false;
                            }
                            MainActivity.this.D7(true, false);
                            break;
                        case 147:
                            if (MainActivity.this.S3.getArmed() == 0) {
                                if (((Integer) message.obj).intValue() == 1) {
                                    MainActivity mainActivity18 = MainActivity.this;
                                    if (mainActivity18.Y0 == null) {
                                        mainActivity18.Y0 = d4.b1.e(SDLActivity.getContext(), R.layout.dialog_calibrate_mag, new int[0]);
                                        MainActivity.this.Y0.i();
                                        ((pl.droidsonroids.gif.b) ((GifImageView) MainActivity.this.Y0.b(R.id.gif_view)).getDrawable()).start();
                                    }
                                    MainActivity.this.N7(R.string.compass_level_calibrate);
                                    MainActivity.this.Y0.h(SDLActivity.getContext().getString(R.string.step_1), R.id.step);
                                    MainActivity.this.Y0.h(SDLActivity.getContext().getString(R.string.c_cal_0, MainActivity.this.Z5 == 0 ? "4.9ft" : "1.5m"), R.id.tips1);
                                    MainActivity.this.Y0.b(R.id.item1).setBackgroundResource(R.drawable.bg_while_circle);
                                    MainActivity.this.Y0.b(R.id.item2).setBackgroundResource(R.drawable.bg_grey_circle);
                                    ((GifImageView) MainActivity.this.Y0.b(R.id.gif_view)).setImageResource(R.mipmap.jiaozhun_h);
                                } else if (((Integer) message.obj).intValue() == 2) {
                                    MainActivity.this.N7(R.string.compass_vertical_calibration);
                                    d4.b1 b1Var = MainActivity.this.Y0;
                                    if (b1Var != null) {
                                        b1Var.h(SDLActivity.getContext().getString(R.string.step_2), R.id.step);
                                        MainActivity.this.Y0.h(SDLActivity.getContext().getString(R.string.c_cal_1, MainActivity.this.Z5 == 0 ? "4.9ft" : "1.5m"), R.id.tips1);
                                        MainActivity.this.Y0.b(R.id.item1).setBackgroundResource(R.drawable.bg_grey_circle);
                                        MainActivity.this.Y0.b(R.id.item2).setBackgroundResource(R.drawable.bg_while_circle);
                                        ((GifImageView) MainActivity.this.Y0.b(R.id.gif_view)).setImageResource(R.mipmap.jiaozhuan_s);
                                    }
                                } else if (((Integer) message.obj).intValue() == 3) {
                                    MainActivity mainActivity19 = MainActivity.this;
                                    if (mainActivity19.Y0 != null) {
                                        mainActivity19.N7(R.string.calibration_okay);
                                        ((pl.droidsonroids.gif.b) ((GifImageView) MainActivity.this.Y0.b(R.id.gif_view)).getDrawable()).stop();
                                        MainActivity.this.Y0.dismiss();
                                        MainActivity.this.Y0 = null;
                                    }
                                }
                            }
                            break;
                        case 148:
                            if (MainActivity.this.S3.getMagError() == 1) {
                                MainActivity.this.N7(R.string.compass_is_interfered);
                            }
                            break;
                        case 149:
                            n4.d dVar = (n4.d) message.obj;
                            Log.i("MainActivity", "remoteID MSG_UPDATE_REMOTE_ID_LOCATEION_DATA " + dVar.toString());
                            if (MainActivity.this.W0.j() != dVar.j()) {
                                MainActivity.this.W0.z(dVar.j().ordinal());
                                int iOrdinal = MainActivity.this.W0.j().ordinal();
                                if (iOrdinal == 0) {
                                    MainActivity.this.f3973g3.setTextColor(-16711936);
                                    MainActivity.this.f3973g3.setText(R.string.rid_success);
                                    MainActivity.this.f3960e3.setSelected(true);
                                } else if (iOrdinal == 1) {
                                    MainActivity.this.f3973g3.setTextColor(-16711936);
                                    MainActivity.this.f3973g3.setText(R.string.on_the_ground);
                                    MainActivity.this.f3960e3.setSelected(true);
                                } else if (iOrdinal == 2) {
                                    MainActivity.this.f3973g3.setTextColor(-16711936);
                                    MainActivity.this.f3973g3.setText(R.string.airborne);
                                    MainActivity.this.f3960e3.setSelected(true);
                                } else if (iOrdinal == 3) {
                                    MainActivity.this.f3973g3.setTextColor(SupportMenu.CATEGORY_MASK);
                                    MainActivity.this.f3973g3.setText(R.string.emergency);
                                    MainActivity.this.f3960e3.setSelected(true);
                                } else if (iOrdinal == 4) {
                                    MainActivity.this.f3973g3.setTextColor(SupportMenu.CATEGORY_MASK);
                                    MainActivity.this.f3973g3.setText(R.string.remote_id_system_has_failed);
                                    MainActivity.this.f3960e3.setSelected(false);
                                }
                            }
                            if (MainActivity.this.W0.h() != dVar.h()) {
                                MainActivity.this.W0.t(dVar.h());
                                MainActivity.this.f3985i3.setText(MainActivity.this.W0.h() + "deg");
                            }
                            if (MainActivity.this.W0.i() != dVar.i()) {
                                MainActivity.this.W0.v(dVar.i());
                                MainActivity.this.f3991j3.setText(MainActivity.this.W0.i() + "deg");
                            }
                            if (MainActivity.this.W0.g() != dVar.g()) {
                                MainActivity.this.W0.l(dVar.g());
                                MainActivity.this.f3997k3.setText(MainActivity.this.W0.g() + "m");
                            }
                            break;
                        case 150:
                            String str = new String((byte[]) message.obj);
                            Log.i("MainActivity", "remoteID MSG_UPDATE_REMOTE_ID_UAS_ID UASID:" + str);
                            if (!str.equals(MainActivity.this.f3967f3.getText().toString())) {
                                MainActivity.this.f3967f3.setText(str);
                                MainActivity.this.f4039r3 = str;
                            }
                            break;
                        case 151:
                            if (MainActivity.this.S3.getRcFastMode() != 3) {
                                MainActivity.this.s8(MainActivity.this.S3.getRFval());
                            }
                            break;
                        case 152:
                            MainActivity.this.f4084y3 = (m4.b) message.obj;
                            if (MainActivity.this.C2.getVisibility() != 0) {
                                MainActivity.this.C2.setVisibility(0);
                            }
                            break;
                        case 153:
                            if (MainActivity.x7) {
                                Log.i("MainActivity", "MSG_SPECIAL_FLY");
                            }
                            if (MainActivity.this.S3.getSpecialfly() == 1) {
                                MainActivity.this.D7(true, false);
                            } else {
                                MainActivity.this.E7(true, false, false, false);
                            }
                            MainActivity.this.n8();
                            break;
                        case 260:
                            if (MainActivity.x7) {
                                Log.e("MainActivity", "live MSG_TCP_RESET");
                            }
                            MainActivity.this.Y3.m();
                            break;
                        case Optimizer.OPTIMIZATION_STANDARD /* 263 */:
                            MainActivity.this.f3935a6 = (ArrayList) message.obj;
                            MainActivity.this.f3942b6 = message.arg1;
                            break;
                        case 265:
                            MainActivity.this.T2.setVisibility(0);
                            MainActivity.this.U2.setText(R.string.low_signal_pre);
                            break;
                        case 272:
                            MainActivity.this.f3982h6.removeMessages(274);
                            MainActivity mainActivity20 = MainActivity.this;
                            if (mainActivity20.Z0 != null) {
                                t4.d0.e(mainActivity20, R.string.vertical_calibration_ok);
                                MainActivity.this.Z0.dismiss();
                                MainActivity.this.Z0 = null;
                            }
                            MainActivity.this.f3937b1 = false;
                            break;
                        case 273:
                            MainActivity mainActivity21 = MainActivity.this;
                            if (mainActivity21.Z0 == null) {
                                mainActivity21.Z0 = d4.b1.e(SDLActivity.getContext(), R.layout.dialog_calibrat, new int[]{R.id.calibrate_btn, R.id.cancel_btn});
                                MainActivity.this.Z0.b(R.id.step).setVisibility(4);
                                MainActivity.this.Z0.b(R.id.cancel_btn).setVisibility(8);
                                MainActivity.this.Z0.b(R.id.calibrate_btn).setVisibility(8);
                                MainActivity.this.Z0.b(R.id.item_layout).setVisibility(8);
                                MainActivity.this.Z0.b(R.id.content_tv).setVisibility(4);
                                MainActivity.this.Z0.b(R.id.tips1).setVisibility(4);
                                MainActivity mainActivity22 = MainActivity.this;
                                mainActivity22.Z0.h(mainActivity22.getResources().getString(R.string.g_cal_4), R.id.tips2);
                                MainActivity mainActivity23 = MainActivity.this;
                                mainActivity23.Z0.h(mainActivity23.getResources().getString(R.string.g_cal_5), R.id.tips3);
                                MainActivity.this.Z0.i();
                                MainActivity.this.f3982h6.sendEmptyMessageDelayed(274, 10000L);
                            }
                            break;
                        case 274:
                            d4.b1 b1Var2 = MainActivity.this.Z0;
                            if (b1Var2 != null) {
                                b1Var2.dismiss();
                                MainActivity.this.Z0 = null;
                            }
                            t4.d0.e(MainActivity.this, R.string.cali_fail);
                            MainActivity.this.f3937b1 = false;
                            break;
                        case 276:
                            MainActivity.this.I1.setText(R.string.rc_disconnect);
                            MainActivity.this.J1.setImageResource(R$drawable.hong);
                            MainActivity.this.f3982h6.sendEmptyMessageDelayed(29, 3000L);
                            break;
                        case 277:
                            MainActivity.this.I1.setText(((Integer) message.obj).intValue());
                            break;
                        case 278:
                            MainActivity.this.f3982h6.sendEmptyMessage(29);
                            break;
                        case 279:
                            MainActivity.this.s8(((Integer) message.obj).intValue());
                            break;
                        case 280:
                            Log.i("MainActivity", "MSG_FLY_RECEIVE_ZOOM_IN_OUT " + ((Integer) message.obj).intValue());
                            break;
                        case 281:
                            MainActivity.this.q8(((Integer) message.obj).intValue(), true);
                            break;
                        case 288:
                            if (((Integer) message.obj).intValue() == 1) {
                                MainActivity.this.T7(SDLActivity.getContext().getString(R.string.low_bat_return));
                            } else {
                                MainActivity.this.Y5();
                            }
                            break;
                        case 289:
                            if (((Integer) message.obj).intValue() == 1) {
                                MainActivity.this.T7(SDLActivity.getContext().getString(R.string.low_bat_land));
                            } else {
                                MainActivity.this.Y5();
                            }
                            break;
                        case 290:
                            if (((Integer) message.obj).intValue() == 1) {
                                MainActivity.this.T7(SDLActivity.getContext().getString(R.string.low_bat_extremely));
                            } else {
                                MainActivity.this.Y5();
                            }
                            break;
                        case 292:
                            MainActivity.this.M3.setCtrlPanel(MainActivity.this.f3959e2.getVisibility() != 0 ? 0 : 1);
                            MainActivity.this.w7();
                            break;
                        case 293:
                            float[] fArr = (float[]) message.obj;
                            if (MainActivity.this.S3.getArmed() != 2) {
                                fArr[0] = 0.0f;
                            }
                            MainActivity.this.T1.setText(t4.z.c(MainActivity.this.Z5, fArr[0]));
                            float f9 = fArr[0];
                            MainActivity mainActivity24 = MainActivity.this;
                            if (f9 >= mainActivity24.f5921w) {
                                float f10 = mainActivity24.f3934a5;
                                MainActivity mainActivity25 = MainActivity.this;
                                if (f10 < mainActivity25.f5921w) {
                                    mainActivity25.N7(R.string.distance_limited);
                                }
                            }
                            MainActivity.this.f3934a5 = fArr[0];
                            break;
                        case 294:
                            float f11 = MainActivity.this.S3.getArmed() != 2 ? 0.0f : ((float[]) message.obj)[0];
                            MainActivity.this.S1.setText(t4.z.c(MainActivity.this.Z5, f11));
                            MainActivity mainActivity26 = MainActivity.this;
                            if (f11 >= mainActivity26.f5922x) {
                                float f12 = mainActivity26.Z4;
                                MainActivity mainActivity27 = MainActivity.this;
                                if (f12 < mainActivity27.f5922x) {
                                    mainActivity27.N7(R.string.height_limited);
                                }
                            }
                            MainActivity.this.Z4 = f11;
                            break;
                        case 295:
                            Log.i("MainActivity", "resetBaseInfo MSG_RECORD_START " + message.arg1);
                            MainActivity.this.D7(true, message.arg1 == 0);
                            break;
                        case 296:
                            Log.i("MainActivity", "resetBaseInfo MSG_RECORD_STOP--- " + message.arg1);
                            MainActivity.this.E7(true, message.arg1 == 0, false, false);
                            break;
                        case 297:
                            if (MainActivity.this.C2.getVisibility() != 0) {
                                MainActivity.this.C2.setVisibility(0);
                            }
                            MainActivity.this.f3930a1 = (FlyRemoteIdInfo) message.obj;
                            MainActivity mainActivity28 = MainActivity.this;
                            mainActivity28.o8(mainActivity28.f3930a1.getOperationalStatus(), MainActivity.this.f3930a1.getLatitude() / 1.0E7f, MainActivity.this.f3930a1.getLongitude() / 1.0E7f, MainActivity.this.f3930a1.getAltitudeGeoDM() / 10.0f);
                            if (MainActivity.this.f3930a1.getRIDStatus() != 0) {
                                int rIDStatus = MainActivity.this.f3930a1.getRIDStatus();
                                MainActivity.this.f3973g3.setText(rIDStatus != 1 ? rIDStatus != 2 ? (rIDStatus == 3 || rIDStatus == 255) ? SDLActivity.getContext().getString(R.string.drone_receive_remote_id_system_error) : "" : SDLActivity.getContext().getString(R.string.remote_id_system_received_data_exception_error) : SDLActivity.getContext().getString(R.string.remote_id_system_has_failed));
                            }
                            break;
                        case 304:
                            MainActivity.this.M3.setVideo(0);
                            MainActivity.this.w7();
                            break;
                        case 4353:
                            MainActivity.this.T2.setVisibility(0);
                            MainActivity.this.U2.setText((CharSequence) message.obj);
                            break;
                        case 4354:
                            MainActivity.this.R5();
                            break;
                        case 4355:
                            t4.d0.f(MainActivity.this, ((Integer) message.obj).intValue(), 1);
                            break;
                        case 4356:
                            MainActivity.this.r8((int[]) message.obj);
                            break;
                        case 4357:
                            t4.d0.e(MainActivity.this, ((Integer) message.obj).intValue());
                            break;
                        default:
                            switch (i7) {
                                case 26:
                                    if (MainActivity.this.S3.getArmed() == 1) {
                                        com.hy.syma.helper.d.c().n(MainActivity.this.K);
                                        com.hy.syma.helper.d.c().o(MainActivity.this.L);
                                        if (MainActivity.this.S3.getMode_gps() != 1) {
                                            t4.d0.f(MainActivity.this, R.string.not_gps_takeoff, 1);
                                        } else if (MainActivity.this.V5) {
                                            t4.d0.e(MainActivity.this, R.string.gps_takeoff_update);
                                        } else {
                                            MainActivity.this.V5 = true;
                                            t4.d0.e(MainActivity.this, R.string.gps_takeoff_init);
                                        }
                                        MainActivity.this.f3974g4 = false;
                                        break;
                                    } else if (MainActivity.this.S3.getArmed() != 0) {
                                        MainActivity.this.f3974g4 = true;
                                        if (MainActivity.this.f3941b5 == null) {
                                            MainActivity.this.b0();
                                            MainActivity.this.f3941b5 = new v3.b();
                                            MainActivity.this.f3948c5 = System.currentTimeMillis();
                                            Calendar calendar = Calendar.getInstance();
                                            MainActivity.this.f3941b5.n(calendar.get(1) + "-" + (calendar.get(2) + 1) + "-" + calendar.get(5));
                                            MainActivity.this.f3969f5 = 0.0f;
                                            MainActivity.this.f3962e5 = 0.0f;
                                            MainActivity.this.f3975g5 = 0.0f;
                                            MainActivity.this.f3981h5 = 0;
                                            MainActivity.this.f3987i5 = 0;
                                        }
                                        break;
                                    } else {
                                        MainActivity.this.D1.setImageResource(R.drawable.src_take_off);
                                        MainActivity.this.f3974g4 = false;
                                        if (MainActivity.this.f3941b5 != null && MainActivity.this.f3948c5 > 0) {
                                            MainActivity.this.f3955d5 = System.currentTimeMillis();
                                            int i11 = (int) ((MainActivity.this.f3955d5 - MainActivity.this.f3948c5) / 1000);
                                            if (i11 >= 10) {
                                                DecimalFormat decimalFormat = new DecimalFormat("0.0000");
                                                MainActivity.this.f3941b5.r(decimalFormat.format(MainActivity.this.l0()) + "\n" + decimalFormat.format(MainActivity.this.m0()));
                                                int i12 = i11 / 60;
                                                MainActivity.this.W4.d(MainActivity.this.f3941b5, i12 > 0 ? "" + i12 : "1", MainActivity.this.f3962e5, MainActivity.this.f3969f5, MainActivity.this.f3975g5, MainActivity.this.f3987i5, MainActivity.this.f3981h5, MainActivity.this.f3940b4.b());
                                            }
                                            MainActivity.this.f3941b5 = null;
                                            MainActivity.this.f3948c5 = -1L;
                                            break;
                                        }
                                    }
                                    break;
                                case 27:
                                    if (MainActivity.this.S3.getArmed() == 2) {
                                        float distance2 = MainActivity.this.U3.getDistance() / 10.0f;
                                        if (distance2 > MainActivity.this.f3962e5) {
                                            MainActivity.this.f3962e5 = distance2;
                                        }
                                        float altitude2 = (MainActivity.this.U3.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) / 10.0f;
                                        if (altitude2 > MainActivity.this.f3969f5) {
                                            MainActivity.this.f3969f5 = altitude2;
                                        }
                                        float speed = MainActivity.this.U3.getSpeed() / 10.0f;
                                        if (speed > MainActivity.this.f3975g5) {
                                            MainActivity.this.f3975g5 = speed;
                                        }
                                    }
                                    MainActivity mainActivity29 = MainActivity.this;
                                    mainActivity29.r0(((double) mainActivity29.U3.getAirplaneLat()) / 1.0E7d, ((double) MainActivity.this.U3.getAirplaneLon()) / 1.0E7d, false, false);
                                    if (MainActivity.this.S3.getFlyMode() == 2) {
                                        MainActivity mainActivity30 = MainActivity.this;
                                        if (t4.n.a(mainActivity30.H, mainActivity30.I, mainActivity30.M, mainActivity30.N) > 30.0f) {
                                            MainActivity.this.W3.q();
                                            MainActivity.this.R4 = false;
                                            MainActivity.this.W3.E();
                                            MainActivity.this.M3.setGpsMode(1);
                                            MainActivity.this.w7();
                                            MainActivity.this.f3982h6.sendEmptyMessageDelayed(65, 1000L);
                                            t4.d0.e(MainActivity.this, R.string.cancel_gps_follow);
                                        }
                                    }
                                    Log.i("MainActivity", "MSG_FLY_RECEIVE_GPSDATA END");
                                    break;
                                case 28:
                                    if (MainActivity.this.S3.getGpsNum() >= 12) {
                                        MainActivity.this.H1.setImageResource(R$drawable.wifi4);
                                    } else if (MainActivity.this.S3.getGpsNum() >= 9) {
                                        MainActivity.this.H1.setImageResource(R$drawable.wifi3);
                                    } else if (MainActivity.this.S3.getGpsNum() >= 6) {
                                        MainActivity.this.H1.setImageResource(R$drawable.wifi2);
                                    } else if (MainActivity.this.S3.getGpsNum() >= 3) {
                                        MainActivity.this.H1.setImageResource(R$drawable.wifi1);
                                    } else {
                                        MainActivity.this.H1.setImageResource(R$drawable.wifi0);
                                    }
                                    break;
                                case 29:
                                    MainActivity.this.n8();
                                    break;
                                default:
                                    switch (i7) {
                                        case 51:
                                            if (MainActivity.this.j6()) {
                                                if (MainActivity.x7) {
                                                    Log.d("MainActivity", "startTcpThread " + message.arg1 + " " + message.arg2);
                                                }
                                                MainActivity.this.c8(t3.c.PALM, message.arg1, message.arg2);
                                            }
                                            break;
                                        case 52:
                                            MainActivity.this.B7();
                                            break;
                                        case 53:
                                            if (MainActivity.x7) {
                                                Log.d("MainActivity", "MSG_FLY_RECEIVE_CONTROL_CAMERA:" + MainActivity.this.f3986i4);
                                            }
                                            if (MainActivity.this.f3961e4 == null || !MainActivity.this.f4091z3) {
                                                if (!MainActivity.this.f4077x3) {
                                                    MainActivity.this.C1.setSelected(false);
                                                    MainActivity.this.f4077x3 = true;
                                                }
                                                if (!MainActivity.this.f3986i4) {
                                                    MainActivity.this.Y7(true);
                                                }
                                            }
                                            break;
                                        case 54:
                                            if (MainActivity.x7) {
                                                Log.d("MainActivity", "MSG_FLY_RECEIVE_CONTROL_RECORD controlRecordTime:" + MainActivity.this.f4091z3);
                                            }
                                            if (MainActivity.this.f4077x3) {
                                                MainActivity.this.C1.setSelected(true);
                                                MainActivity.this.f4077x3 = false;
                                            }
                                            boolean z7 = MainActivity.this.f3961e4 != null && (MainActivity.this.f3961e4.h() == 10 || MainActivity.this.f3961e4.h() == 8);
                                            if (MainActivity.this.f4091z3) {
                                                MainActivity.this.E7(true, z7, false, false);
                                            } else {
                                                MainActivity.this.D7(true, z7);
                                            }
                                            break;
                                        case 55:
                                            MainActivity.this.a8();
                                            break;
                                        case 56:
                                            d4.k kVar2 = MainActivity.this.f4057u3;
                                            if (kVar2 != null && kVar2.isVisible()) {
                                                int i13 = ((Integer) message.obj).intValue() != -1 ? R.string.adapt_phone_finished : R.string.adapt_phone_failed;
                                                MainActivity.this.f4057u3.m();
                                                MainActivity.this.f4057u3.k(i13);
                                                break;
                                            }
                                            break;
                                        default:
                                            switch (i7) {
                                                case 64:
                                                    MainActivity.this.M3.setFollowMe(0);
                                                    MainActivity.this.w7();
                                                    break;
                                                case 65:
                                                    MainActivity.this.M3.setGpsMode(0);
                                                    MainActivity.this.w7();
                                                    break;
                                                case 66:
                                                    MainActivity mainActivity31 = MainActivity.this;
                                                    mainActivity31.f5921w = mainActivity31.V3.getMaxdistance();
                                                    MainActivity mainActivity32 = MainActivity.this;
                                                    mainActivity32.f5922x = mainActivity32.V3.getMaxhigh();
                                                    t4.d0.e(MainActivity.this, R.string.save_success);
                                                    break;
                                                case 67:
                                                    MainActivity.this.M3.setCircleFly(0);
                                                    MainActivity.this.w7();
                                                    break;
                                                case 68:
                                                    MainActivity.this.R4 = false;
                                                    MainActivity.this.W3.E();
                                                    t4.d0.e(MainActivity.this, R.string.send_time_out);
                                                    break;
                                                case 69:
                                                    MainActivity.this.R4 = false;
                                                    MainActivity.this.M3.setPointFly(1);
                                                    MainActivity.this.w7();
                                                    MainActivity.this.f3982h6.sendEmptyMessageDelayed(70, 1000L);
                                                    break;
                                                case 70:
                                                    MainActivity.this.M3.setPointFly(0);
                                                    MainActivity.this.w7();
                                                    break;
                                                case 71:
                                                    MainActivity.this.M3.setGoHome(0);
                                                    MainActivity.this.w7();
                                                    break;
                                                case 72:
                                                    t4.d0.e(MainActivity.this, R.string.route_exceeds_max_distance);
                                                    break;
                                                case 73:
                                                    if (!t4.s.a() && MainActivity.this.Y3.b()) {
                                                        if (MainActivity.this.f3986i4) {
                                                            t4.d0.e(MainActivity.this, R.string.switch_camera_tips1);
                                                        } else if (MainActivity.this.f4091z3) {
                                                            t4.d0.e(MainActivity.this, R.string.switch_camera_tips);
                                                        } else if (MainActivity.A7 != 1) {
                                                            t4.d0.e(MainActivity.this, R.string.open_vison_follow_tips);
                                                        } else {
                                                            MainActivity mainActivity33 = MainActivity.this;
                                                            mainActivity33.j8(mainActivity33.f4079x5);
                                                        }
                                                        break;
                                                    }
                                                    break;
                                                case 74:
                                                    MainActivity.this.M3.setGoHome(1);
                                                    MainActivity.this.w7();
                                                    break;
                                                default:
                                                    switch (i7) {
                                                        case 82:
                                                            if (MainActivity.this.f3938b2.getVisibility() != 0) {
                                                                MainActivity.this.f3938b2.setVisibility(0);
                                                            }
                                                            MainActivity.this.f3982h6.sendEmptyMessageDelayed(83, 200L);
                                                            break;
                                                        case 83:
                                                            MainActivity.this.f3938b2.setVisibility(8);
                                                            break;
                                                        case 84:
                                                            MainActivity.this.M3.setPhoto(0);
                                                            MainActivity.this.w7();
                                                            break;
                                                        case 85:
                                                            MainActivity mainActivity34 = MainActivity.this;
                                                            if (mainActivity34.soundPoolHelper != null && mainActivity34.S3 != null && MainActivity.this.S3.getLowBat() > 0 && MainActivity.this.Y3.b()) {
                                                                try {
                                                                    com.hy.syma.helper.i iVar = MainActivity.this.soundPoolHelper;
                                                                    iVar.k(iVar.f5838d);
                                                                    MainActivity.this.f3982h6.sendEmptyMessageDelayed(85, 5000L);
                                                                } catch (Exception e8) {
                                                                    e8.printStackTrace();
                                                                    Log.e("MainActivity", "MSG_LOW_BAT_ALARM ERROR:" + e8.toString());
                                                                    return;
                                                                }
                                                                break;
                                                            }
                                                            break;
                                                        case 86:
                                                            if (MainActivity.this.f4059u5 != null) {
                                                                MainActivity.this.f4059u5.dismiss();
                                                            }
                                                            d4.b1.e(MainActivity.this, R.layout.dialog_choice, new int[]{R.id.cancel_tv, R.id.submit_tv}).f(new d((ArrayList) message.obj)).h(MainActivity.this.getString(R.string.record_end_tips), R.id.content_tv).i();
                                                            break;
                                                        case 87:
                                                            if (MainActivity.this.S3.getPTZadj() == 1) {
                                                                if (!MainActivity.this.K4) {
                                                                    if (MainActivity.this.f4091z3) {
                                                                        t4.d0.e(MainActivity.this, R.string.switch_camera_tips);
                                                                    } else if (MainActivity.A7 != 1) {
                                                                        t4.d0.e(MainActivity.this, R.string.open_vison_follow_tips);
                                                                    } else {
                                                                        MainActivity.this.j8(0);
                                                                    }
                                                                }
                                                                break;
                                                            } else if (MainActivity.this.S3.getPTZadj() == 2) {
                                                                if (MainActivity.this.f4079x5 != 0) {
                                                                    if (MainActivity.this.f4091z3) {
                                                                        t4.d0.e(MainActivity.this, R.string.switch_camera_tips);
                                                                    } else if (MainActivity.A7 != 1) {
                                                                        t4.d0.e(MainActivity.this, R.string.open_vison_follow_tips);
                                                                    } else {
                                                                        MainActivity.this.j8(3);
                                                                    }
                                                                    break;
                                                                } else if (MainActivity.this.f3961e4 != null && MainActivity.this.f3961e4.e() > 10007.0f && MainActivity.this.f3961e4.q()) {
                                                                    if (MainActivity.this.f4091z3) {
                                                                        t4.d0.e(MainActivity.this, R.string.switch_camera_tips);
                                                                    } else if (MainActivity.A7 != 1) {
                                                                        t4.d0.e(MainActivity.this, R.string.open_vison_follow_tips);
                                                                    } else {
                                                                        MainActivity.this.j8(1);
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                            break;
                                                        case 88:
                                                            MainActivity.this.L7(false);
                                                            if (MainActivity.this.V4) {
                                                                MainActivity.this.f3959e2.setDoubleHideMode(true);
                                                                MainActivity.this.f3959e2.setVisibility(0);
                                                            }
                                                            break;
                                                        case 89:
                                                            if (MainActivity.this.S3.getMode_gps() == 1) {
                                                                MainActivity.this.f4061v1.setText(MainActivity.this.getResources().getString(R.string.gps_roll_tips));
                                                                MainActivity.this.f4061v1.g();
                                                            }
                                                            break;
                                                        default:
                                                            switch (i7) {
                                                                case 96:
                                                                    MainActivity.this.f4001l1.setVisibility(8);
                                                                    break;
                                                                case 97:
                                                                    d4.b1.e(MainActivity.this, R.layout.dialog_chick, new int[]{R.id.submit_tv}).f(new e()).h(String.format(MainActivity.this.getResources().getString(R.string.gps_follow_distance_tips), MainActivity.this.Z5 == 0 ? MainActivity.this.X3.format(16.404199600219727d) + "ft" : "5m"), R.id.content_tv).i();
                                                                    break;
                                                                case 98:
                                                                    t4.d0.e(MainActivity.this.getApplicationContext(), R.string.sd_memory);
                                                                    break;
                                                                case 99:
                                                                    MainActivity.this.A2.setProgress(0);
                                                                    MainActivity.this.A2.setVisibility(0);
                                                                    break;
                                                                case 100:
                                                                    MainActivity.this.A2.setVisibility(8);
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    class s0 implements Runnable {
        s0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.M3.setTurnaround(0);
            MainActivity.this.w7();
        }
    }

    class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.M3.setGpsMode(0);
            MainActivity.this.w7();
        }
    }

    class t0 implements Runnable {
        t0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.N3.setSpiraFly(0);
            MainActivity.this.W3.H(MainActivity.this.N3);
        }
    }

    class u implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4167a;

        u(String str) {
            this.f4167a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.Y3.g(this.f4167a);
        }
    }

    class u0 implements s0.x {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MainActivity.this.M3.setMagCor(0);
                b4.a.n().J(MainActivity.this.M3);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MainActivity.this.M3.setLevelCor(0);
                b4.a.n().J(MainActivity.this.M3);
            }
        }

        u0() {
        }

        @Override // d4.s0.x
        public boolean a() {
            return false;
        }

        @Override // d4.s0.x
        public boolean b() {
            MainActivity.this.f3947c4.e();
            MainActivity.this.M3.setMagCor(1);
            b4.a.n().J(MainActivity.this.M3);
            new Handler().postDelayed(new a(), 1000L);
            return true;
        }

        @Override // d4.s0.x
        public boolean c(int i7, String str) {
            if (!MainActivity.this.j6()) {
                t4.d0.e(MainActivity.this, R.string.connect_device);
                return false;
            }
            if (MainActivity.this.f4091z3) {
                t4.d0.e(MainActivity.this, R.string.switch_record_tips);
                return false;
            }
            MainActivity.this.f3942b6 = i7;
            MainActivity.this.P5(str);
            return true;
        }

        @Override // d4.s0.x
        public void d() {
            MainActivity.this.p8();
        }

        @Override // d4.s0.x
        public boolean e() {
            MainActivity.this.f3947c4.e();
            MainActivity.this.M3.setLevelCor(1);
            b4.a.n().J(MainActivity.this.M3);
            new Handler().postDelayed(new b(), 1000L);
            return true;
        }

        @Override // d4.s0.x
        public boolean f(int i7, String str) {
            if (!MainActivity.this.j6()) {
                t4.d0.e(MainActivity.this, R.string.connect_device);
                return false;
            }
            if (MainActivity.this.f4091z3) {
                t4.d0.e(MainActivity.this, R.string.switch_record_tips);
                return false;
            }
            if (i7 == 0) {
                MainActivity.this.X7(1280, 720, 25);
            } else if (i7 == 1) {
                MainActivity.this.X7(1280, 720, 30);
            } else if (i7 == 2) {
                MainActivity.this.X7(1280, 720, 40);
            } else if (i7 == 3) {
                MainActivity.this.X7(2048, 1080, 25);
            }
            MainActivity.this.f3956d6 = i7;
            MainActivity.this.p8();
            return true;
        }
    }

    class v implements a.InterfaceC0155a {
        v() {
        }

        @Override // u3.a.InterfaceC0155a
        public void a(float f7, float f8, float f9) {
            if (MainActivity.x7) {
                Log.i("MainActivity", "onScale: " + f7 + "; x:" + f8 + "; y:" + f9);
            }
            MainActivity.this.O0().n(f7, f8, f9);
        }

        @Override // u3.a.InterfaceC0155a
        public void b() {
        }

        @Override // u3.a.InterfaceC0155a
        public void c(int i7, int i8) {
            MainActivity.this.C0();
            MainActivity.this.X5(true);
        }

        @Override // u3.a.InterfaceC0155a
        public void d() {
        }
    }

    class v0 implements e0.f {
        v0() {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
        @Override // d4.e0.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                r10 = this;
                com.hy.syma.activity.MainActivity r0 = com.hy.syma.activity.MainActivity.this
                d4.e0 r0 = com.hy.syma.activity.MainActivity.k3(r0)
                r0.e()
                com.hy.syma.activity.MainActivity r1 = com.hy.syma.activity.MainActivity.this
                double r2 = r1.K
                r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 > 0) goto L3e
                r6 = -4616189618054758400(0xbff0000000000000, double:-1.0)
                int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r0 < 0) goto L3e
                double r8 = r1.L
                int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r0 > 0) goto L3e
                int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r0 >= 0) goto L24
                goto L3e
            L24:
                com.hy.syma.helper.SettingHelper r0 = com.hy.syma.activity.MainActivity.K3(r1)
                float r0 = r0.D()
                double r2 = (double) r0
                com.hy.syma.activity.MainActivity r0 = com.hy.syma.activity.MainActivity.this
                com.hy.syma.helper.SettingHelper r0 = com.hy.syma.activity.MainActivity.K3(r0)
                float r0 = r0.E()
                double r4 = (double) r0
                r6 = 1
                r7 = 1
                r1.r0(r2, r4, r6, r7)
                goto L45
            L3e:
                double r4 = r1.L
                r6 = 1
                r7 = 1
                r1.r0(r2, r4, r6, r7)
            L45:
                com.hy.syma.activity.MainActivity r0 = com.hy.syma.activity.MainActivity.this
                r0.B0()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.MainActivity.v0.a():void");
        }

        @Override // d4.e0.f
        public void onClose() {
            MainActivity mainActivity = MainActivity.this;
            mainActivity.f5921w = mainActivity.f3940b4.s();
            MainActivity mainActivity2 = MainActivity.this;
            mainActivity2.f5922x = mainActivity2.f3940b4.r();
            MainActivity.this.c0();
        }
    }

    class w implements a4.b {
        w() {
        }

        @Override // a4.b
        public void a(int i7, int i8, int[] iArr) {
            Log.i("MainActivity", "TakePhotoThread onReadPixelRGBA:" + i7 + "," + i8);
            if (MainActivity.this.f3994j6 != null) {
                MainActivity.this.f3994j6.a(i7, i8, iArr);
            }
        }

        @Override // a4.b
        public void b() {
            MainActivity.this.O0().m(MainActivity.this.O5.a());
        }
    }

    static /* synthetic */ class w0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4175a;

        static {
            int[] iArr = new int[t3.c.values().length];
            f4175a = iArr;
            try {
                iArr[t3.c.MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4175a[t3.c.CMD_STREAM_FORMAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4175a[t3.c.FOLLOW_MODEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4175a[t3.c.CMD_RK_CPU_TEMP_REPORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4175a[t3.c.PALM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4175a[t3.c.CMD_MAINCAMERA_PIXEL_FPS_GET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4175a[t3.c.CMD_CAMERA_RESO_FPS_GET.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4175a[t3.c.CMD_GET_VIDEO_STATUS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4175a[t3.c.SYS_PARAM_GET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4175a[t3.c.DATE_TIME_SET.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4175a[t3.c.FORMAT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4175a[t3.c.CARD_INFO_GET.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f4175a[t3.c.PERSPECTIVE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f4175a[t3.c.VID_ENC_CAPTURE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    class x implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4176a;

        x(boolean z7) {
            this.f4176a = z7;
        }

        @Override // java.lang.Runnable
        public void run() {
            int width = (this.f4176a ? MainActivity.this.f5903e : MainActivity.this.G2).getWidth();
            ViewGroup.LayoutParams layoutParams = MainActivity.this.J2.getLayoutParams();
            layoutParams.width = width;
            MainActivity.this.J2.setLayoutParams(layoutParams);
        }
    }

    class x0 implements View.OnTouchListener {
        x0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                MainActivity.this.M3.setPTZ_V(1);
            } else if (motionEvent.getAction() == 1) {
                MainActivity.this.M3.setPTZ_V(0);
            }
            return true;
        }
    }

    class y implements k.b {
        y() {
        }

        @Override // d4.k.b
        public void a() {
            MainActivity.this.f4057u3 = null;
        }
    }

    class y0 implements u3.c {
        y0() {
        }

        @Override // u3.c
        public void a(int i7, float f7, float f8) {
            Log.i("MainActivity", "onMoveChange y:" + f8);
            if (i7 == 1) {
                MainActivity.this.M3.setPTZ_V(0);
            } else {
                MainActivity.this.M3.setPTZ_V(f8 > 128.0f ? 2 : 1);
            }
            MainActivity.this.w7();
        }
    }

    class z implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4182b;

        z(t3.c cVar, int i7) {
            this.f4181a = cVar;
            this.f4182b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            MainActivity.this.Y3.g(t4.m.e(this.f4181a, this.f4182b));
        }
    }

    private class z0 extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f4184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f4187d = new Object();

        public z0() {
        }

        public void a(int i7, int i8, int[] iArr) {
            this.f4184a = iArr;
            this.f4185b = i7;
            this.f4186c = i8;
            synchronized (this.f4187d) {
                this.f4187d.notify();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:68:0x02ae, code lost:
        
            if ("HS460".equals(r20.f4188e.f3940b4.y()) != false) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x02ba, code lost:
        
            if (r20.f4188e.f3961e4.h() == 6) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x02c6, code lost:
        
            if (r20.f4188e.f3961e4.h() == 7) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x02d2, code lost:
        
            if (r20.f4188e.f3961e4.h() == 10) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x02de, code lost:
        
            if (r20.f4188e.f3961e4.h() == 9) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x02e0, code lost:
        
            t4.i.a(r3 + "/" + r10, 2048, r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0300, code lost:
        
            t4.q.b(r20.f4188e.getApplicationContext(), r3 + "/" + r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x0323, code lost:
        
            if (r20.f4188e.f3982h6 == null) goto L83;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x0325, code lost:
        
            r20.f4188e.f3982h6.sendMessage(r20.f4188e.f3982h6.obtainMessage(35, r3 + "/" + r10));
         */
        /* JADX WARN: Code restructure failed: missing block: B:83:0x034e, code lost:
        
            r20.f4188e.f3940b4.x1(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0357, code lost:
        
            r16 = r10;
            r15 = true;
         */
        /* JADX WARN: Removed duplicated region for block: B:159:0x053c  */
        /* JADX WARN: Removed duplicated region for block: B:164:0x0583  */
        /* JADX WARN: Removed duplicated region for block: B:168:0x05a4  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0394  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x03ac  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 1518
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.MainActivity.z0.run():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B7() {
        this.f3982h6.sendEmptyMessage(3);
        if (x7) {
            Log.i("MainActivity", "mWakeLock previewStart ");
        }
        ViewGroup.LayoutParams layoutParamsA = t4.f0.a(this, this.f5908j);
        SDLActivity.setRect(0, 0, layoutParamsA.width, layoutParamsA.height);
        if (this.R5 == null) {
            if (this.f5908j.getChildCount() > 0) {
                Log.i("MainActivity", "live555 mainLayout.removeAllViews()");
                this.f5908j.removeAllViews();
            }
            w7();
            SDLMain sDLMain = new SDLMain(1);
            this.R5 = sDLMain;
            sDLMain.start();
            int i7 = this.f5910l;
            int i8 = this.f5911m;
            if (x7) {
                Log.d("MainActivity", "onSetYuvBuffer changeInputSize previewStart:" + this.f4065v5 + "; height:" + this.f4072w5 + " surfaceWidth:" + i7 + " " + i8);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, i8, 17);
            k.b bVar = new k.b();
            bVar.f8632c = 8;
            bVar.f8631b = 8;
            bVar.f8630a = 8;
            bVar.f8633d = 8;
            bVar.f8651v = true;
            View viewW0 = W0(new q3.a(this, null), bVar, new int[]{this.f4022o4, this.f4028p4, i7, i8});
            this.X5 = viewW0;
            viewW0.setLayoutParams(layoutParams);
            u3.a aVar = new u3.a(O0(), null, this.f5910l, this.f5911m);
            this.Y5 = aVar;
            aVar.b(new v());
            this.X5.setOnTouchListener(this.Y5);
            O0().J(new w());
            O0().Q(this.F5);
            this.X5.setAlpha(0.0f);
            if (!this.f5909k) {
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(new ViewGroup.MarginLayoutParams(this.f5908j.getLayoutParams()));
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.f5910l;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.f5911m;
                this.f5908j.setLayoutParams(layoutParams2);
                this.f5909k = true;
            }
            this.f5908j.addView(this.X5);
            if (O0() != null) {
                O0().I(this.M0);
            }
            this.N5 = true;
            this.S5.acquire();
            K7(4);
            b8(t3.c.CMD_GET_VIDEO_STATUS, 0);
        }
    }

    private void C7() {
        E7(this.L4, true, false, false);
        View view = this.X5;
        if (view != null) {
            this.f5908j.removeView(view);
            Z0(false);
            this.X5 = null;
        }
        if (this.R5 != null) {
            try {
                SDLActivity.quitSDL();
                this.R5.join();
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            this.R5 = null;
        }
        if (this.S5.isHeld()) {
            this.S5.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D7(boolean z8, boolean z9) {
        y3.c cVar;
        y3.c cVar2;
        int i7;
        lgPro lgpro;
        if ((!j6() && ((lgpro = this.mPro) == null || lgpro.CntState() != 5 || this.mPro.PlayState() != 1)) || this.f4091z3 || this.f3986i4) {
            return;
        }
        if (this.f3940b4.j() && (i7 = this.f4012m6) != 0 && (this.f4006l6 * 100.0f) / i7 <= 10.0f) {
            this.f3982h6.sendEmptyMessage(98);
            return;
        }
        this.f4091z3 = true;
        this.L4 = z8;
        this.M3.setVideo(1);
        w7();
        com.hy.syma.model.b bVar = this.f3961e4;
        if (bVar != null && bVar.h() != 0 && z9 && ((!this.X0.i0() || !z8) && (!z8 || this.f3961e4.h() == 8 || this.f3961e4.h() == 7 || this.f3961e4.h() == 10 || this.f3961e4.h() == 9))) {
            b8(t3.c.VID_ENC_START, -1);
        }
        if (this.S3.getArmed() == 2) {
            this.f3981h5++;
        }
        String strV = t4.f.p(getApplicationContext()).v(0);
        this.Y4 = strV;
        if (strV == null) {
            this.f3982h6.sendEmptyMessage(39);
            return;
        }
        lgPro lgpro2 = this.mPro;
        if (lgpro2 != null && lgpro2.CntState() == 5 && this.mPro.PlayState() == 1) {
            this.f3970f6.k(SDLActivity.getContext(), this.f3963e6, this.Y4);
            this.H3 = 0;
            this.f3982h6.sendEmptyMessageDelayed(1, 1000L);
            this.A1.setSelected(true);
            if (this.f3940b4.j()) {
                this.P1.setText("TF:" + t4.c0.m(this.H3));
            } else {
                this.P1.setText(t4.c0.m(this.H3));
            }
            this.P1.setVisibility(0);
            if (this.f4010m4) {
                y3.c cVar3 = new y3.c();
                this.f4016n4 = cVar3;
                cVar3.c(true);
            }
            if (!this.f4010m4 || (cVar2 = this.f4016n4) == null) {
                return;
            }
            cVar2.execute(new Void[0]);
            return;
        }
        int i8 = this.M0;
        com.hy.syma.model.b bVar2 = this.f3961e4;
        if (bVar2 != null && bVar2.k() == 4 && this.f3961e4.b() == 105) {
            i8 = 16;
        } else if (this.f3961e4.k() == 4 && this.f3961e4.b() == 109) {
            i8 = 30;
        }
        int i9 = i8;
        if (this.f3961e4 == null) {
            this.H3 = 0;
            this.f3982h6.sendEmptyMessageDelayed(1, 1000L);
            this.A1.setSelected(true);
            if (this.f3940b4.j()) {
                this.P1.setText("TF:" + t4.c0.m(this.H3));
            } else {
                this.P1.setText(t4.c0.m(this.H3));
            }
            this.P1.setVisibility(0);
            return;
        }
        if (i6()) {
            this.f4062v2.setImageResource(R$drawable.btn_video_suspended_pre);
            Context applicationContext = getApplicationContext();
            com.hy.syma.model.l lVar = this.P5;
            this.D5 = new x3.b(applicationContext, 1280, 720, lVar != null, lVar, null, i9);
            throw null;
        }
        if (this.K4) {
            this.D5 = new x3.b(getApplicationContext(), 1280, 720, false, null, null, i9);
        } else if (this.f3956d6 >= 0) {
            this.D5 = new x3.b(getApplicationContext(), this.f4022o4, this.f4028p4, false, null, null, this.M0);
        } else {
            this.D5 = new x3.b(getApplicationContext(), 1920, 1080, false, null, null, this.M0);
        }
        O0().u(this.D5);
        if (this.f4010m4) {
            this.f4016n4 = new y3.c();
        }
        if (this.f4010m4 && (cVar = this.f4016n4) != null) {
            cVar.execute(new Void[0]);
        }
        com.hy.syma.model.b bVar3 = this.f3961e4;
        this.f4061v1.setText(getString(R.string.record_roll_tips, (bVar3 == null || bVar3.e() < 10008.0f) ? "720P" : "2K"));
        this.f4061v1.g();
        this.H3 = 0;
        this.f3982h6.sendEmptyMessageDelayed(1, 1000L);
        this.A1.setSelected(true);
        if (this.f3940b4.j()) {
            this.P1.setText("TF:" + t4.c0.m(this.H3));
        } else {
            this.P1.setText(t4.c0.m(this.H3));
        }
        this.P1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E7(boolean z8, boolean z9, boolean z10, boolean z11) {
        com.hy.syma.model.b bVar;
        if (this.f4091z3) {
            this.M3.setVideo(0);
            w7();
            com.hy.syma.model.b bVar2 = this.f3961e4;
            if (bVar2 != null && bVar2.h() != 0 && z9 && ((!this.X0.i0() || !z8) && (bVar = this.f3961e4) != null && (!z8 || bVar.h() == 8 || this.f3961e4.h() == 7 || this.f3961e4.h() == 10 || this.f3961e4.h() == 9))) {
                b8(t3.c.VID_ENC_STOP, -1);
            }
            this.f4091z3 = false;
            this.C3 = false;
            lgPro lgpro = this.mPro;
            if (lgpro != null && lgpro.CntState() == 5 && this.mPro.PlayState() == 1) {
                this.f3970f6.l(SDLActivity.getContext(), this.f3963e6, this.Y4);
            } else {
                O0().v();
            }
            if (!i6()) {
                y3.c cVar = this.f4016n4;
                if (cVar != null && this.f4010m4) {
                    cVar.b(false);
                }
                this.f3982h6.removeMessages(1);
                this.A1.setSelected(false);
                this.P1.setText(t4.c0.m(this.H3));
                this.P1.setVisibility(4);
                SettingHelper.O(SDLActivity.getContext()).j1(new ArrayList());
                return;
            }
            this.f4062v2.setImageResource(R$drawable.btn_video_suspended);
            this.f3982h6.removeMessages(1);
            this.f4029p5.b();
            this.f4020o2.setText(t4.c0.m(0));
            this.f4026p2.setText(t4.c0.m(0));
            this.Q1.setText(t4.c0.m(this.H3));
            this.Q1.setVisibility(4);
            this.f4014n2.setProgress(0);
            if (z11) {
                return;
            }
            d4.t0 t0Var = new d4.t0();
            this.f4059u5 = t0Var;
            t0Var.m(z10);
            this.f4059u5.l(new d0());
            Bundle bundle = new Bundle();
            bundle.putString("extra_dialog_title_key", getResources().getString(R.string.saving));
            bundle.putBoolean("extra_dialog_cancelable", false);
            this.f4059u5.setArguments(bundle);
            this.f4059u5.show(getSupportFragmentManager(), d4.u0.class.getSimpleName());
        }
    }

    private void F7() {
        this.E3 = false;
        this.B1.setImageResource(R$drawable.btn_vr);
    }

    private void G7(int i7, Object obj) {
        Handler handler = this.f3982h6;
        handler.sendMessage(handler.obtainMessage(i7, obj));
    }

    private void H7(int i7) {
        this.f4025p1.clearAnimation();
        this.C1.clearAnimation();
        this.A1.clearAnimation();
        this.f4037r1.clearAnimation();
        this.L2.clearAnimation();
        k0().clearAnimation();
        if (i7 == 0) {
            this.f4025p1.setAnimation(this.J3.k());
            k0().startAnimation(this.J3.e());
            this.D1.clearAnimation();
            this.D1.startAnimation(this.J3.e());
            if (A7 == 1 && this.f3933a4 == 2 && this.V4) {
                this.F1.clearAnimation();
                this.F1.startAnimation(this.J3.b());
                this.F1.setVisibility(i7);
                this.G1.clearAnimation();
                this.G1.startAnimation(this.J3.b());
                this.G1.setVisibility(i7);
            }
            this.C1.startAnimation(this.J3.h());
            this.A1.startAnimation(this.J3.h());
            this.f4037r1.startAnimation(this.J3.e());
            this.f3995k1.startAnimation(this.J3.e());
            this.f4075x1.startAnimation(this.J3.e());
            Q5(true);
        } else {
            this.f4025p1.startAnimation(this.J3.l());
            if (this.T.getVisibility() == 0) {
                this.T.setVisibility(8);
            } else {
                this.G2.setVisibility(8);
            }
            k0().startAnimation(this.J3.e());
            this.L2.startAnimation(this.J3.i());
            this.D1.clearAnimation();
            this.D1.startAnimation(this.J3.f());
            if (A7 == 1 && this.f3933a4 == 2 && this.V4) {
                this.F1.clearAnimation();
                this.F1.startAnimation(this.J3.c());
                this.F1.setVisibility(i7);
                this.G1.clearAnimation();
                this.G1.startAnimation(this.J3.c());
                this.G1.setVisibility(i7);
            }
            this.C1.startAnimation(this.J3.i());
            this.A1.startAnimation(this.J3.i());
            this.f4037r1.startAnimation(this.J3.f());
            this.f3995k1.startAnimation(this.J3.f());
            this.f4075x1.startAnimation(this.J3.f());
            this.f4082y1.setVisibility(i7);
            this.f4038r2.setVisibility(8);
            this.f4032q2.setVisibility(8);
        }
        this.f4025p1.setVisibility(i7);
        k0().setVisibility(i7);
        this.D1.setVisibility(i7);
        this.C1.setVisibility(i7);
        this.A1.setVisibility(i7);
        if (this.D4) {
            this.P2.setVisibility(i7);
        } else {
            if (!this.E4) {
                this.L2.setVisibility(i7);
                this.N2.setVisibility(i7);
            }
            this.B2.setVisibility(i7);
        }
        this.f4037r1.setVisibility(i7);
        this.f3995k1.setVisibility(i7);
        this.f4075x1.setVisibility(i7);
        this.f4002l2.setVisibility(i7);
        this.f3971g1.setVisibility(i7);
        this.f3977h1.setVisibility(i7);
        this.Y2.setVisibility(i7);
    }

    private void I7(int i7, String str, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new h0(i7, str, i8)));
    }

    private void J7(int i7, boolean z8, boolean z9) {
        if (i7 == 0) {
            if (this.f3933a4 != 2) {
                return;
            }
            if (z9) {
                this.F1.clearAnimation();
                this.F1.startAnimation(this.J3.b());
                this.G1.clearAnimation();
                this.G1.startAnimation(this.J3.b());
            }
            this.F1.setVisibility(i7);
            this.G1.setVisibility(i7);
            return;
        }
        if (this.f3933a4 != 2) {
            return;
        }
        if (z9) {
            this.F1.clearAnimation();
            this.F1.startAnimation(this.J3.c());
            this.G1.clearAnimation();
            this.G1.startAnimation(this.J3.c());
        }
        this.F1.setVisibility(i7);
        this.G1.setVisibility(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K7(int i7) {
        if (x7) {
            Log.d("MainActivity", "setFollowState:" + i7);
        }
        if (j6()) {
            int iS5 = S5(i7);
            if (iS5 == 1) {
                iS5 = 4;
            }
            if (x7) {
                Log.d("MainActivity", "setFollowState:" + iS5);
            }
            SDLActivity.nativeOpencvKcf(iS5, 0, 0, 0, 0);
            w7();
        }
    }

    private void M7(int i7) {
        if (i7 == 0) {
            this.f4040r4 = 38;
            this.N2.setImageResource(R$drawable.b50);
            this.M3.setFastMode(0);
            w7();
            return;
        }
        if (i7 != 1) {
            return;
        }
        this.f4040r4 = 128;
        this.N2.setImageResource(R$drawable.b100);
        this.M3.setFastMode(1);
        w7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N5(String str) {
        if (x7) {
            Log.d("MainActivity", "autoConnectBlue:" + str);
        }
        if (this.J4.e() != null && this.J4.c()) {
            this.f3979h3.setText(R.string.rid);
            this.f3979h3.setEnabled(true);
        } else {
            this.J4.b(new a.b().t(this).s(e3.d.BLUETOOTH).u(str).r(e3.c.TSC).q(this).p());
            this.f3979h3.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N7(int i7) {
        O7(i7, true);
    }

    private void O5(View view) {
        this.f3944c1 = (ImageView) view.findViewById(R.id.iv_map_draw_btn);
        this.f3951d1 = (ImageView) view.findViewById(R.id.iv_map_clear_btn);
        this.f3958e1 = (ImageView) view.findViewById(R.id.iv_map_draw_layout_btn);
        this.f3965f1 = (ConstraintLayout) view.findViewById(R.id.mv_ar_layout);
        this.f3971g1 = (CompassView) view.findViewById(R.id.radar_view);
        this.f3977h1 = (ImageView) view.findViewById(R.id.radar_bg);
        this.f3983i1 = (TextView) view.findViewById(R.id.tv_map_draw_text);
        this.f3989j1 = (ImageView) view.findViewById(R.id.iv_draw_tips);
        this.f3995k1 = (ImageView) view.findViewById(R.id.map_gps_landing_layout);
        this.f4001l1 = (ConstraintLayout) view.findViewById(R.id.zoom_tips_layout);
        this.f4007m1 = (ImageView) view.findViewById(R.id.zoom_anim_iv);
        this.f4013n1 = (HelperGridsView) view.findViewById(R.id.helper_grids_view);
        this.f4019o1 = (HomeLayout) view.findViewById(R.id.home_layout);
        this.f4025p1 = (ConstraintLayout) view.findViewById(R.id.main_top_layout);
        this.f4031q1 = (ConstraintLayout) view.findViewById(R.id.iv_map_draw_layout);
        this.f4037r1 = (ConstraintLayout) view.findViewById(R.id.gps_info_layout);
        this.f4043s1 = (TextView) view.findViewById(R.id.gps_landing_tips);
        this.f4049t1 = (TextView) view.findViewById(R.id.landing_tips);
        this.f4055u1 = (TextView) view.findViewById(R.id.low_bat_tips);
        this.f4061v1 = (MarqueeTextView) view.findViewById(R.id.tv_bottom_tips);
        this.f4068w1 = (ImageView) view.findViewById(R.id.iv_gps_track_btn);
        this.f4075x1 = (ImageView) view.findViewById(R.id.menu_iv);
        this.f4082y1 = (ConstraintLayout) view.findViewById(R.id.menu_layout);
        this.f4089z1 = (Button) view.findViewById(R.id.bt_switch);
        this.A1 = (ImageView) view.findViewById(R.id.video_img);
        this.B1 = (ImageView) view.findViewById(R.id.vr_img);
        this.C1 = (ImageView) view.findViewById(R.id.take_photos_img);
        this.D1 = (ImageView) view.findViewById(R.id.take_off_and_landing_layout);
        this.E1 = (ImageView) view.findViewById(R.id.main_back_iv);
        this.F1 = (RockerControlView) view.findViewById(R.id.rocker_left_view);
        this.G1 = (RockerControlView) view.findViewById(R.id.rocker_right_view);
        this.H1 = (ImageView) view.findViewById(R.id.main_gps_info_btn);
        this.I1 = (TextView) view.findViewById(R.id.tv_mode_info);
        this.J1 = (ImageView) view.findViewById(R.id.top_bg);
        this.K1 = (ImageView) view.findViewById(R.id.palm_img);
        this.L1 = (ImageView) view.findViewById(R.id.iv_master_track_btn);
        this.M1 = (ImageView) view.findViewById(R.id.number_tv);
        this.N1 = (ImageView) view.findViewById(R.id.share_img);
        this.O1 = (TextView) view.findViewById(R.id.frame_tv);
        this.P1 = (TextView) view.findViewById(R.id.record_time_tv);
        this.Q1 = (TextView) view.findViewById(R.id.mv_record_time_tv);
        this.R1 = (TextView) view.findViewById(R.id.un_lock_text);
        this.S1 = (TextView) view.findViewById(R.id.tv_vertical);
        this.T1 = (TextView) view.findViewById(R.id.tv_horizontal);
        this.U1 = (TextView) view.findViewById(R.id.tv_sleep_v_text);
        this.V1 = (TextView) view.findViewById(R.id.tv_sleep_h_text);
        this.W1 = (TextView) view.findViewById(R.id.tv_sleep_v);
        this.X1 = (TextView) view.findViewById(R.id.tv_sleep_h);
        this.Y1 = (ImageView) view.findViewById(R.id.iv_bat);
        this.Z1 = (ImageView) view.findViewById(R.id.iv_rc_bat);
        this.f3931a2 = (TextView) view.findViewById(R.id.gps_data_text);
        this.f3938b2 = view.findViewById(R.id.camera_shade);
        this.f3945c2 = view.findViewById(R.id.v_select_master_layout);
        this.f3952d2 = (TextView) view.findViewById(R.id.tv_select_master_tips);
        this.f3959e2 = (RockerControlSuperView) view.findViewById(R.id.rocker_super_view);
        this.f3966f2 = (TextView) view.findViewById(R.id.mv_filter_name_tv);
        this.f3972g2 = (ImageView) view.findViewById(R.id.mv_filter_img);
        this.f3978h2 = (ImageView) view.findViewById(R.id.mv_rand_img);
        this.f3984i2 = (ImageView) view.findViewById(R.id.mv_cancel_img);
        this.f3990j2 = (Guideline) view.findViewById(R.id.mv_v_guide_line);
        this.f3996k2 = (ImageView) view.findViewById(R.id.mv_file_layout);
        this.f4002l2 = (ImageView) view.findViewById(R.id.folder_img);
        this.f4008m2 = (TextView) view.findViewById(R.id.mv_name_tv);
        this.f4014n2 = (SeekBar) view.findViewById(R.id.mv_seek_bar);
        this.f4020o2 = (TextView) view.findViewById(R.id.mv_current_time_tv);
        this.f4026p2 = (TextView) view.findViewById(R.id.mv_time_long_tv);
        this.f4032q2 = (RecyclerView) view.findViewById(R.id.mv_filter_view);
        this.f4038r2 = (RecyclerView) view.findViewById(R.id.mv_screen_view);
        this.f4044s2 = (ImageView) view.findViewById(R.id.mv_game_img);
        this.f4050t2 = (ImageView) view.findViewById(R.id.mv_line_img);
        this.f4056u2 = (ImageView) view.findViewById(R.id.mv_detect_img);
        this.f4062v2 = (ImageView) view.findViewById(R.id.mv_video_img);
        this.f4069w2 = (TextView) view.findViewById(R.id.test1);
        this.f4076x2 = (ImageView) view.findViewById(R.id.mv_img);
        this.f4083y2 = (ImageView) view.findViewById(R.id.mv_rotate_img);
        this.f4090z2 = (ConstraintLayout) view.findViewById(R.id.mv_layout);
        this.A2 = (ArcView) view.findViewById(R.id.download_progress);
        this.B2 = (SensoryLeftView) view.findViewById(R.id.sensory_left_view);
        this.C2 = (LinearLayout) view.findViewById(R.id.remote_id_layout);
        this.D2 = (CompassView) view.findViewById(R.id.radar_view2);
        this.E2 = (ImageView) view.findViewById(R.id.radar_xian);
        this.F2 = (ImageView) view.findViewById(R.id.radar_bg2);
        this.G2 = (ConstraintLayout) view.findViewById(R.id.radar_layout);
        this.H2 = (ConstraintLayout) view.findViewById(R.id.dialog_tips_layout);
        this.I2 = (TextView) view.findViewById(R.id.tips_dialog_tv);
        this.T = (ImageView) view.findViewById(R.id.show_radar_iv);
        this.J2 = view.findViewById(R.id.map_occupied);
        this.K2 = (RecyclerView) view.findViewById(R.id.mv_ar_view);
        this.L2 = (ImageView) view.findViewById(R.id.ptez_img);
        this.M2 = (ImageView) view.findViewById(R.id.switch_camera_img);
        this.N2 = (ImageView) view.findViewById(R.id.speed_img);
        this.O2 = (ConstraintLayout) view.findViewById(R.id.iv_map_round_layout);
        this.P2 = (ConstraintLayout) view.findViewById(R.id.ptz_layout);
        this.Q2 = (MainVerticalSeekBar) view.findViewById(R.id.ptz_view);
        this.R2 = (ImageView) view.findViewById(R.id.ptz_up);
        this.S2 = (ImageView) view.findViewById(R.id.ptz_down);
        this.T2 = (ConstraintLayout) view.findViewById(R.id.tips_layout);
        this.U2 = (TextView) view.findViewById(R.id.tips_tv);
        this.V2 = (ImageView) view.findViewById(R.id.iv_circle_tips);
        this.W2 = (ImageView) view.findViewById(R.id.sd_img);
        this.X2 = (TextView) view.findViewById(R.id.sd_info);
        this.Y2 = (LinearLayout) view.findViewById(R.id.sd_layout);
        this.Z2 = (TextView) view.findViewById(R.id.tv_map_round_text);
        this.f3932a3 = (ImageView) view.findViewById(R.id.iv_map_round_direction_btn);
        this.f3939b3 = (ImageView) view.findViewById(R.id.iv_clockwise_round_btn);
        this.f3946c3 = (ImageView) view.findViewById(R.id.circle_img);
        this.f3953d3 = (ConstraintLayout) view.findViewById(R.id.remote_id_info_layout);
        this.f3960e3 = (ImageView) view.findViewById(R.id.id_iv);
        this.f3967f3 = (TextView) view.findViewById(R.id.uas_tv);
        this.f3973g3 = (TextView) view.findViewById(R.id.status_tv);
        this.f3979h3 = (TextView) view.findViewById(R.id.rid_tv);
        this.f3985i3 = (TextView) view.findViewById(R.id.lat_tv);
        this.f3991j3 = (TextView) view.findViewById(R.id.lon_tv);
        this.f3997k3 = (TextView) view.findViewById(R.id.alt_tv);
        this.f4003l3 = (ImageView) view.findViewById(R.id.drone_iv);
        this.f4009m3 = (TextView) view.findViewById(R.id.lost_remote_tips);
        this.f4015n3 = (TextView) view.findViewById(R.id.osd_info);
        this.f4021o3 = (ImageView) view.findViewById(R.id.fly_truco1_img);
        this.f4027p3 = (ImageView) view.findViewById(R.id.fly_truco2_img);
        this.f4033q3 = (ImageView) view.findViewById(R.id.fly_truco3_img);
        this.f4066v6 = view.findViewById(R.id.main_back_iv);
        this.f4073w6 = view.findViewById(R.id.iv_map_draw_layout_btn);
        this.f4080x6 = view.findViewById(R.id.iv_map_draw_btn);
        this.f4087y6 = view.findViewById(R.id.iv_map_clear_btn);
        this.f4094z6 = view.findViewById(R.id.bt_switch);
        this.f5904f = (ConstraintLayout) view.findViewById(R.id.video_layout);
        this.A6 = view.findViewById(R.id.main_layout);
        this.B6 = view.findViewById(R.id.switch_camera_img);
        this.C6 = view.findViewById(R.id.iv_gps_track_btn);
        this.D6 = view.findViewById(R.id.vr_img);
        this.E6 = view.findViewById(R.id.main_gps_info_btn);
        this.F6 = view.findViewById(R.id.folder_img);
        this.G6 = view.findViewById(R.id.rid_tv);
        this.H6 = view.findViewById(R.id.tv_map_round_text);
        this.I6 = view.findViewById(R.id.take_off_and_landing_layout);
        this.J6 = view.findViewById(R.id.take_photos_img);
        this.K6 = view.findViewById(R.id.video_img);
        this.L6 = view.findViewById(R.id.palm_img);
        this.M6 = view.findViewById(R.id.iv_master_track_btn);
        this.N6 = view.findViewById(R.id.iv_map_send_btn);
        this.O6 = view.findViewById(R.id.flight_recorder_img);
        this.P6 = view.findViewById(R.id.tv_map_draw_text);
        this.Q6 = view.findViewById(R.id.speed_img);
        this.R6 = view.findViewById(R.id.iv_map_round_direction_btn);
        this.S6 = view.findViewById(R.id.map_gps_landing_layout);
        this.T6 = view.findViewById(R.id.main_set_img);
        this.U6 = view.findViewById(R.id.ptez_img);
        this.V6 = view.findViewById(R.id.circle_img);
        this.W6 = view.findViewById(R.id.iv_clockwise_round_btn);
        this.X6 = view.findViewById(R.id.zoom_tips_layout);
        this.Y6 = view.findViewById(R.id.zoom_tips_btn);
        this.Z6 = view.findViewById(R.id.mv_rotate_img);
        this.f3936a7 = view.findViewById(R.id.ar_img);
        this.f3943b7 = view.findViewById(R.id.iv_map_round_send_btn);
        this.f3950c7 = view.findViewById(R.id.mv_name_tv);
        this.f3957d7 = view.findViewById(R.id.mv_filter_img);
        this.f3964e7 = view.findViewById(R.id.mv_rand_img);
        this.f7 = view.findViewById(R.id.mv_cancel_img);
        this.g7 = view.findViewById(R.id.mv_video_img);
        this.h7 = view.findViewById(R.id.mv_photo_img);
        this.i7 = view.findViewById(R.id.mv_game_img);
        this.j7 = view.findViewById(R.id.mv_img);
        this.k7 = view.findViewById(R.id.mv_detect_img);
        this.l7 = view.findViewById(R.id.mv_file_layout);
        this.m7 = view.findViewById(R.id.menu_iv);
        this.n7 = view.findViewById(R.id.remote_id_layout);
        this.o7 = view.findViewById(R.id.ble_iv);
        this.p7 = view.findViewById(R.id.error_iv);
        this.q7 = view.findViewById(R.id.radar_view2);
        this.r7 = view.findViewById(R.id.show_radar_iv);
        this.s7 = view.findViewById(R.id.fly_truco1_img);
        this.t7 = view.findViewById(R.id.fly_truco2_img);
        this.u7 = view.findViewById(R.id.fly_truco3_img);
        this.v7 = view.findViewById(R.id.sd_layout);
        this.w7 = view.findViewById(R.id.gps_info_layout);
        this.Y1.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5183a.O6(view2);
            }
        });
        this.f4066v6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5334a.Z6(view2);
            }
        });
        this.f4073w6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5091a.k7(view2);
            }
        });
        this.f4080x6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5305a.l7(view2);
            }
        });
        this.f4087y6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5060a.m7(view2);
            }
        });
        this.f4094z6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5184a.n7(view2);
            }
        });
        this.f5904f.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5200a.k6(view2);
            }
        });
        this.A6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5216a.l6(view2);
            }
        });
        this.B6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5231a.m6(view2);
            }
        });
        this.C6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5246a.n6(view2);
            }
        });
        this.D6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5380a.o6(view2);
            }
        });
        this.E6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5123a.p6(view2);
            }
        });
        this.F6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5322a.q6(view2);
            }
        });
        this.G6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5336a.r6(view2);
            }
        });
        this.H6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5352a.s6(view2);
            }
        });
        this.I6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5366a.t6(view2);
            }
        });
        this.J6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5381a.u6(view2);
            }
        });
        this.K6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5290a.v6(view2);
            }
        });
        this.L6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5304a.w6(view2);
            }
        });
        this.M6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5320a.x6(view2);
            }
        });
        this.N6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5350a.y6(view2);
            }
        });
        this.O6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5364a.z6(view2);
            }
        });
        this.P6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5379a.A6(view2);
            }
        });
        this.Q6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5395a.B6(view2);
            }
        });
        this.R6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4980a.C6(view2);
            }
        });
        this.S6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4996a.D6(view2);
            }
        });
        this.T6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5028a.E6(view2);
            }
        });
        this.U6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5043a.F6(view2);
            }
        });
        this.V6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5059a.G6(view2);
            }
        });
        this.W6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5075a.H6(view2);
            }
        });
        this.X6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5107a.I6(view2);
            }
        });
        this.Y6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5122a.J6(view2);
            }
        });
        this.Z6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5136a.K6(view2);
            }
        });
        this.f3936a7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5151a.L6(view2);
            }
        });
        this.f3943b7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5167a.M6(view2);
            }
        });
        this.f3950c7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5199a.N6(view2);
            }
        });
        this.f3957d7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5215a.P6(view2);
            }
        });
        this.f3964e7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5230a.Q6(view2);
            }
        });
        this.f7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5245a.R6(view2);
            }
        });
        this.g7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5291a.S6(view2);
            }
        });
        this.h7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5321a.T6(view2);
            }
        });
        this.i7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5335a.U6(view2);
            }
        });
        this.j7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5351a.V6(view2);
            }
        });
        this.k7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5365a.W6(view2);
            }
        });
        this.l7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5396a.X6(view2);
            }
        });
        this.m7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4981a.Y6(view2);
            }
        });
        this.n7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f4997a.a7(view2);
            }
        });
        this.o7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5014a.b7(view2);
            }
        });
        this.p7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5029a.c7(view2);
            }
        });
        this.q7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5044a.d7(view2);
            }
        });
        this.r7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5076a.e7(view2);
            }
        });
        this.s7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5092a.f7(view2);
            }
        });
        this.t7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5108a.g7(view2);
            }
        });
        this.u7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5137a.h7(view2);
            }
        });
        this.v7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5152a.i7(view2);
            }
        });
        this.w7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f5168a.j7(view2);
            }
        });
    }

    private void O7(int i7, boolean z8) {
        t4.d0.e(this, i7);
    }

    private void Q7() {
        if (this.f3965f1.getVisibility() == 0) {
            this.f3965f1.setVisibility(8);
        } else {
            X5(false);
            this.f3965f1.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R5() {
        if (!this.Y3.b()) {
            this.T2.setVisibility(8);
            return;
        }
        if (this.S3.getLowBat() == 1) {
            this.T2.setVisibility(0);
            this.U2.setText(R.string.low_bat_tips1_pre);
        } else if (this.S3.getLowBat() != 2) {
            this.T2.setVisibility(8);
        } else {
            this.T2.setVisibility(0);
            this.U2.setText(R.string.low_bat_tips2_pre);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R7(String str) {
        this.f4057u3 = new d4.k();
        Bundle bundle = new Bundle();
        bundle.putString("extra_dialog_title_key", str);
        bundle.putBoolean("extra_dialog_cancelable", false);
        this.f4057u3.setArguments(bundle);
        this.f4057u3.l(new y());
        this.f4057u3.show(getSupportFragmentManager(), d4.k.class.getSimpleName());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int S5(int r8) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.MainActivity.S5(int):int");
    }

    private void S7(boolean z8) {
        this.A1.setVisibility(z8 ? 0 : 4);
        this.C1.setVisibility(z8 ? 0 : 4);
        if (!this.D4 && !this.E4) {
            this.L2.setVisibility(z8 ? 0 : 4);
        }
        this.f4002l2.setVisibility(z8 ? 0 : 4);
        if (this.D4) {
            this.P2.setVisibility(z8 ? 0 : 4);
        } else {
            this.B2.setVisibility(z8 ? 0 : 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T5(int i7, int i8, boolean z8) {
        if (x7) {
            Log.i("MainActivity", "chooseControlMode:" + i7 + " visible:" + i8);
        }
        if (i8 == 0 || i8 == 7) {
            this.f4075x1.setImageResource(R$drawable.xingren_pre);
        } else if (i8 == 5) {
            this.f4075x1.setImageResource(R$drawable.shouzhang_pre);
        } else if (i8 == 4) {
            L7(false);
        } else {
            i = z8 ? 0 : 4;
            if (this.S3.getFlyMode() < 2) {
                this.f4075x1.setImageResource(R$drawable.gengduo);
            }
            L7(false);
        }
        if (i7 != 2) {
            return;
        }
        if (i == 0) {
            this.f3959e2.setDoubleHideMode(false);
        }
        this.f3959e2.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double U5(double d8, double d9, double d10, double d11) {
        double d12 = (d8 / 180.0d) * 3.141592653589793d;
        double d13 = (d9 / 180.0d) * 3.141592653589793d;
        double d14 = (d10 / 180.0d) * 3.141592653589793d;
        double d15 = (d11 / 180.0d) * 3.141592653589793d;
        if (d13 == d15) {
            if (d12 > d14) {
                return 270.0d;
            }
            return d12 < d14 ? 90.0d : -1.0d;
        }
        double d16 = d13 - d15;
        double dAtan = (Math.atan(Math.sqrt((Math.pow(Math.sin((d12 - d14) / 2.0d), 2.0d) * 4.0d) - Math.pow(Math.sin(d16 / 2.0d) * (Math.cos(d12) - Math.cos(d14)), 2.0d)) / (Math.sin(Math.abs(d16) / 2.0d) * (Math.cos(d12) + Math.cos(d14)))) / 3.141592653589793d) * 180.0d;
        return d13 > d15 ? d12 > d14 ? dAtan + 180.0d : 180.0d - dAtan : d12 > d14 ? 360.0d - dAtan : dAtan;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U7() {
        if (this.f3998k4) {
            t7();
        } else {
            k8();
        }
    }

    private void V5(Bundle bundle) {
        if (bundle != null) {
            this.K3 = bundle;
        } else if (getIntent().getExtras() != null) {
            this.K3 = getIntent().getExtras();
        }
        Bundle bundle2 = this.K3;
        if (bundle2 != null) {
            A7 = !bundle2.getBoolean("extra_mode") ? 1 : 0;
        }
        if (x7) {
            Log.d("MainActivity", "followMode；" + A7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V7() {
        com.hy.syma.helper.k.a().b(new Thread(new a0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W5(int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new g0(i8, i7)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X5(boolean z8) {
        this.f3965f1.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X7(int i7, int i8, int i9) {
        com.hy.syma.helper.k.a().b(new Thread(new k0(i7, i8, i9)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y7(boolean z8) {
        int i7;
        if (x7) {
            Log.d("MainActivity", "startTakePhotoThread:" + this.f3986i4 + " / " + j6() + " / " + this.f4091z3);
        }
        if (this.f3986i4) {
            return;
        }
        if (this.f3961e4 == null || !this.f4091z3) {
            if (x7) {
                Log.d("MainActivity", "updateJsonInfo:" + this.f3940b4.j() + " / " + this.f4012m6 + " / " + this.f4006l6 + " / " + ((this.f4006l6 * 100.0f) / this.f4012m6));
            }
            if (this.f3940b4.j() && (i7 = this.f4012m6) != 0 && (this.f4006l6 * 100.0f) / i7 <= 10.0f) {
                this.f3982h6.sendEmptyMessage(98);
                return;
            }
            this.M3.setPhoto(1);
            w7();
            this.f3982h6.sendEmptyMessageDelayed(84, 1000L);
            if (this.S3.getArmed() == 2) {
                this.f3987i5++;
            }
            lgPro lgpro = this.mPro;
            if (lgpro != null && lgpro.CntState() == 5 && this.mPro.PlayState() == 1) {
                this.f3986i4 = true;
                this.f3970f6.j(this, this.f3963e6, t4.f.p(this).v(1));
                z0 z0Var = new z0();
                this.f3994j6 = z0Var;
                this.L3.b(z0Var);
                return;
            }
            if (j6()) {
                this.f3982h6.sendEmptyMessageDelayed(129, 3000L);
                this.f3986i4 = true;
                if (!this.X0.i0() || !z8 || (this.f3961e4.h() == 2 && this.f3961e4.e() == 100105.0f)) {
                    if (this.f3961e4.h() == 6) {
                        if (!z8 || !this.f3940b4.j() || !v7()) {
                            b8(t3.c.VID_ENC_CAPTURE, -1);
                        }
                    } else if (this.f3961e4.h() == 7 || this.f3961e4.h() == 10 || this.f3961e4.h() == 9 || this.f3961e4.h() == 8 || this.f3961e4.h() != 8) {
                        b8(t3.c.VID_ENC_CAPTURE, -1);
                    } else if (this.f3961e4.h() != 0 && (!z8 || !this.f3940b4.j() || !v7())) {
                        b8(t3.c.VID_ENC_CAPTURE, -1);
                    }
                }
                z0 z0Var2 = new z0();
                this.f3994j6 = z0Var2;
                this.L3.b(z0Var2);
            }
        }
    }

    private void Z5() {
        HandlerThread handlerThread = new HandlerThread("HeadPresenter.AccessoryHandlerThread");
        handlerThread.start();
        this.f4060u6 = new Handler(handlerThread.getLooper(), new m0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z7() {
        com.hy.syma.helper.k.a().b(new Thread(new l0()));
    }

    private void a6() {
        Supplier supplier = new Supplier() { // from class: com.hy.syma.activity.s6
            @Override // java.util.function.Supplier
            public final Object get() {
                return MainActivity.p7();
            }
        };
        com.hy.syma.helper.h hVar = this.G5;
        if (hVar != null) {
            hVar.b();
        }
        this.G5 = new com.hy.syma.helper.h(supplier, 5, 20, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a8() {
        if (x7) {
            Log.i("MainActivity", "startTcpInitThread " + this.f3992j4 + " " + isLandscape() + " " + j6() + " " + this.f4071w4);
        }
        if (!isLandscape() || j6()) {
            return;
        }
        if (x7) {
            Log.d("MainActivity", "startTcpInitThread stopControl");
        }
        a1 a1Var = this.Z3;
        if (a1Var != null) {
            if (a1Var.a()) {
                this.Z3.b(true);
                this.Z3 = null;
            }
            f8();
        }
        if (x7) {
            Log.i("MainActivity", "startTcpInitThread start");
        }
        a1 a1Var2 = new a1();
        this.Z3 = a1Var2;
        a1Var2.start();
    }

    private void b6() {
        this.M3.setAccelerate(128);
        this.M3.setYaw(128);
        this.M3.setPitch(128);
        this.M3.setRoll(128);
        this.M3.setSpeedLevel(0);
        T5(this.f3933a4, A7, this.V4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b8(t3.c cVar, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new z(cVar, i7)));
    }

    private void c6() {
        this.F1.u(0, 255);
        this.F1.v(0, 255);
        this.I4 = new u3.e(this.M3);
        this.G1.u(0, 255);
        this.G1.v(0, 255);
        u3.f fVar = new u3.f(this.M3);
        this.H4 = fVar;
        if (this.f4058u4) {
            this.F1.setOnMoveChangeListener(fVar);
            this.G1.setOnMoveChangeListener(this.I4);
        } else {
            this.F1.setOnMoveChangeListener(this.I4);
            this.G1.setOnMoveChangeListener(this.H4);
        }
        this.F1.setCanTouch(false);
        this.G1.setCanTouch(false);
        this.f3959e2.setLeftJoystickControlView(this.F1);
        this.f3959e2.setRightJoystickControlView(this.G1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c8(t3.c cVar, int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new c0(cVar, i7, i8)));
    }

    private void d6() {
        this.B2.o(0, 255);
        this.B2.setCanTouch(true);
        this.B2.setOnMoveChangeListener(new y0());
    }

    private void d8(t3.c cVar, String str, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new b0(cVar, str, i7)));
    }

    private void e6() {
        if (this.f3947c4 == null) {
            d4.e0 e0Var = new d4.e0(this);
            this.f3947c4 = e0Var;
            e0Var.i(this.f5905g);
            this.f3947c4.p(new u0());
            this.f3947c4.o(new v0());
        }
    }

    private void e8() {
        if (this.E3) {
            return;
        }
        if (A7 == 1 && this.f3982h6.hasMessages(34)) {
            this.f3982h6.removeMessages(34);
            this.M1.setVisibility(4);
        }
        this.E3 = true;
        SDLActivity.setSplitScreen(true);
        y7(7);
        H7(4);
        this.f4019o1.setIntercept(true);
        K7(3);
        if (O0() != null) {
            O0().H(1);
        }
    }

    private void f6() {
        int iG = this.f3940b4.g();
        this.f4079x5 = iG;
        this.K4 = iG == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void f8() {
        try {
            if (this.f3998k4) {
                u7();
            } else {
                l8();
            }
            C7();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void g6() {
        int iP0 = this.f3940b4.p0();
        this.Z5 = iP0;
        if (iP0 == 0) {
            this.T1.setText("N/A ft");
            this.S1.setText("N/A ft");
            this.U1.setText("N/A ft/s");
            this.V1.setText("N/A ft/s");
        }
    }

    private void h6() {
        this.f5905g = (ConstraintLayout) findViewById(R.id.main_set_layout);
        this.f5903e = (ConstraintLayout) findViewById(R.id.constraintLayout);
        this.f5904f = (ConstraintLayout) findViewById(R.id.video_layout);
        this.f5907i = (ConstraintLayout) findViewById(R.id.main_control_layout);
        this.f5908j = (FrameLayout) findViewById(R.id.main_layout);
        this.A = (ConstraintLayout.LayoutParams) this.f5903e.getLayoutParams();
        this.B = (ConstraintLayout.LayoutParams) this.f5904f.getLayoutParams();
        if (this.f3940b4.f()) {
            this.f4061v1.g();
        } else {
            this.f4061v1.setVisibility(8);
        }
        this.R2.setOnTouchListener(new p0());
        this.S2.setOnTouchListener(new x0());
        this.Q2.setMax(85);
    }

    private void h8() {
        if (this.Z3 == null) {
            if (x7) {
                Log.v("MainActivity", "stopTcpInitThread xxxx");
            }
        } else {
            if (x7) {
                Log.v("MainActivity", "stopTcpInitThread");
            }
            this.Z3.b(true);
            this.Z3 = null;
        }
    }

    private boolean i6() {
        return this.f4090z2.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i8() {
        if (this.E3) {
            this.E3 = false;
            SDLActivity.setSplitScreen(false);
            this.B1.setImageResource(R$drawable.btn_vr);
            H7(0);
            this.f4019o1.setIntercept(false);
            K7(A7);
            if (O0() != null) {
                O0().H(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j6() {
        return (this.f4063v3 == null && this.R5 == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j8(int i7) {
        if (i7 == 0) {
            this.U4 = true;
            this.K4 = true;
            this.f4079x5 = 1;
        } else if (i7 == 1) {
            com.hy.syma.model.b bVar = this.f3961e4;
            if (bVar == null || bVar.e() <= 10007.0f || !this.f3961e4.q()) {
                this.f4079x5 = 0;
            } else {
                this.B5 = true;
                this.f4079x5 = 2;
            }
            this.U4 = true;
            this.K4 = false;
        } else if (i7 == 2) {
            this.B5 = true;
            this.K4 = false;
            this.f4079x5 = 0;
        } else if (i7 == 3) {
            this.B5 = false;
            this.K4 = false;
            this.f4079x5 = 0;
        }
        d8(t3.c.PERSPECTIVE, "csi_num", this.f4079x5);
        this.f3940b4.N0(this.f4079x5);
        if (this.f3961e4.e() < 10007.0f) {
            this.H5 = -1L;
        }
    }

    private void k8() {
        if (x7) {
            Log.i("MainActivity", "udpStart");
        }
        s4.a aVar = new s4.a(this);
        this.f4070w3 = aVar;
        aVar.start();
    }

    private void l8() {
        if (this.f4070w3 != null) {
            if (x7) {
                Log.i("MainActivity", "udpStop");
            }
            this.f4070w3.b(null);
            this.f4070w3.c();
            this.f4070w3 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m8() {
        if (this.Z5 == 0) {
            this.P3.setLimhigh((int) (((double) this.f5922x) / 3.2808399200439453d));
            this.P3.setLimdistance((int) (((double) this.f5921w) / 3.2808399200439453d));
        } else {
            this.P3.setLimhigh(this.f5922x);
            this.P3.setLimdistance(this.f5921w);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n8() {
        String string;
        if (this.S3.getRcFastMode() == 3) {
            string = getString(R.string.rc_disconnect);
            this.J1.setImageResource(R$drawable.hong);
        } else if (this.S3.getMode_gps() == 1 && this.S3.getGpsFine() == 1) {
            string = getString(R.string.gps_mode);
            this.J1.setImageResource(R$drawable.lv);
            if (this.H1.isSelected()) {
                this.H1.setSelected(false);
                this.H1.clearAnimation();
            }
        } else if (this.S3.getMode_gps() == 1) {
            string = getString(R.string.gps_mode);
            this.J1.setImageResource(R$drawable.hong);
            if (!this.H1.isSelected()) {
                this.H1.setSelected(true);
                this.H1.startAnimation(this.J3.g());
            }
        } else if (this.S3.getMode_gps() == 2) {
            string = getString(R.string.optical_mode);
            this.J1.setImageResource(R$drawable.huang);
            if (!this.H1.isSelected()) {
                this.H1.setSelected(true);
                this.H1.startAnimation(this.J3.g());
            }
        } else {
            string = getString(R.string.optical_mode);
            this.J1.setImageResource(R$drawable.hong);
            if (!this.H1.isSelected()) {
                this.H1.setSelected(true);
                this.H1.startAnimation(this.J3.g());
            }
        }
        if (this.S3.getSpecialfly() == 1) {
            string = string + "(" + getString(R.string.specialfly) + ")";
        } else {
            int flyMode = this.S3.getFlyMode();
            if (flyMode == 2) {
                string = string + "(" + getString(R.string.gps_track) + ")";
            } else if (flyMode == 3) {
                string = string + "(" + getString(R.string.round) + ")";
            } else if (flyMode == 4) {
                string = string + "(" + getString(R.string.way) + ")";
            }
        }
        this.I1.setText(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] o7(int i7, int i8) {
        Log.i("MainActivity", "对象池 创建yuvFactory");
        return new byte[((i7 * i8) * 3) / 2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:210:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x05bc  */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z6(android.view.View r20) {
        /*
            Method dump skipped, instruction units count: 3194
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.MainActivity.z6(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] p7() {
        Log.i("MainActivity", "对象池 创建frameFactory");
        return new byte[819200];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p8() {
        int i7;
        if (this.f3940b4.B0() && (i7 = this.f3956d6) >= 0) {
            this.f4015n3.setText(((String) this.f3949c6.get(i7)).substring(0, ((String) this.f3949c6.get(this.f3956d6)).indexOf("(")));
            return;
        }
        int i8 = this.f3956d6;
        if (i8 == 1) {
            this.M0 = 30;
        } else if (i8 == 2) {
            this.M0 = 40;
        } else {
            this.M0 = 25;
        }
        this.f4015n3.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void q7(android.view.View r10) {
        /*
            r9 = this;
            double r1 = r9.K
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r10 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r10 > 0) goto L2e
            r5 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r10 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r10 < 0) goto L2e
            double r7 = r9.L
            int r10 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r10 > 0) goto L2e
            int r10 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r10 >= 0) goto L19
            goto L2e
        L19:
            com.hy.syma.helper.SettingHelper r10 = r9.f3940b4
            float r10 = r10.D()
            double r1 = (double) r10
            com.hy.syma.helper.SettingHelper r10 = r9.f3940b4
            float r10 = r10.E()
            double r3 = (double) r10
            r5 = 1
            r6 = 1
            r0 = r9
            r0.r0(r1, r3, r5, r6)
            goto L36
        L2e:
            double r3 = r9.L
            r5 = 1
            r6 = 1
            r0 = r9
            r0.r0(r1, r3, r5, r6)
        L36:
            r9.d0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.MainActivity.q7(android.view.View):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q8(int i7, boolean z8) {
        if (this.S3.getLowBat() == 0) {
            int batVal = this.S3.getBatVal();
            if (batVal >= 80) {
                this.Y1.setImageResource(R$drawable.feidianliang4);
                return;
            }
            if (batVal >= 60) {
                this.Y1.setImageResource(R$drawable.feidianliang3);
            } else if (batVal >= 40) {
                this.Y1.setImageResource(R$drawable.feidianliang2);
            } else {
                this.Y1.setImageResource(R$drawable.feidianliang1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r7() {
        this.F4.l(0);
    }

    private void s7(int i7, String str, boolean z8) {
        String str2;
        if (!this.X0.i0()) {
            SDLActivity.liveInit(i7, z8);
            return;
        }
        if (i7 == 0) {
            str2 = "rtsp://hy_syma:ls155633@" + str + ":19200/HYSymaH264VideoSMS";
        } else if (i7 == 1) {
            str2 = "rtsp://" + str + "/encavc0-stream";
        } else if (i7 != 3) {
            str2 = "";
        } else {
            str2 = "rtsp://hy_syma:ls155633@" + str + ":19200/HYSymaH265VideoSMS";
        }
        this.X0.b0(1, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s8(int i7) {
        if (this.Z1.getVisibility() != 0 && i7 > 0) {
            this.Z1.setVisibility(0);
        }
        if (i7 >= 40) {
            this.Z1.setImageResource(R$drawable.hs790_control_rocker_g_4);
            return;
        }
        if (i7 >= 38) {
            this.Z1.setImageResource(R$drawable.hs790_control_rocker_g_3);
        } else if (i7 >= 36) {
            this.Z1.setImageResource(R$drawable.hs790_control_rocker_g_2);
        } else {
            this.Z1.setImageResource(R$drawable.hs790_control_rocker_r_1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t7() {
        MediaFormat mediaFormatCreateVideoFormat;
        if (y7 != null) {
            if (x7) {
                Log.e("MainActivity", "mCodec not null");
                return;
            }
            return;
        }
        try {
            if (this.K0) {
                y7 = MediaCodec.createByCodecName("OMX.google.hevc.decoder");
                mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/hevc", this.f4022o4, this.f4028p4);
            } else {
                MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/avc", this.f4022o4, this.f4028p4);
                mediaFormatCreateVideoFormat2.setFeatureEnabled("low-latency", true);
                String strFindDecoderForFormat = new MediaCodecList(1).findDecoderForFormat(mediaFormatCreateVideoFormat2);
                if (strFindDecoderForFormat == null || strFindDecoderForFormat.isEmpty()) {
                    y7 = MediaCodec.createDecoderByType("video/avc");
                    mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.f4022o4, this.f4028p4);
                } else {
                    y7 = MediaCodec.createByCodecName(strFindDecoderForFormat);
                    mediaFormatCreateVideoFormat = mediaFormatCreateVideoFormat2;
                }
            }
            if (x7) {
                Log.i("MainActivity", "liveStart getSupportColorFormat " + y7.getCodecInfo().getName() + ";  Build.MODEL:" + Build.MODEL);
            }
            mediaFormatCreateVideoFormat.setInteger("color-format", 19);
            if (this.f3961e4.h() == 4 || this.f3961e4.d() != 0) {
                mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(t4.c.f("00000001674d001fe540780b62")));
            } else {
                mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(t4.c.f("00000001674d001fe5402802d880")));
            }
            mediaFormatCreateVideoFormat.setByteBuffer("csd-1", ByteBuffer.wrap(t4.c.f("0000000168ee3112")));
            y7.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 0);
            w3.a aVar = new w3.a(y7, this.f3961e4.h(), 52, this.f3982h6, this);
            this.f4045s3 = aVar;
            aVar.g(this.K0);
            this.f4045s3.f(this.G5);
            if (O0() != null) {
                O0().I(this.M0);
            }
            Thread thread = new Thread(this.f4045s3);
            this.f4051t3 = thread;
            thread.start();
            y7.setCallback(this.f4045s3);
            y7.start();
            if (x7) {
                Log.e("MainActivity", "mCodec.start()");
            }
        } catch (Exception e8) {
            e8.printStackTrace();
            if (x7) {
                Log.e("MainActivity", "不支持硬编码 error:" + e8.getMessage());
            }
        }
        com.hy.syma.model.b bVar = this.f3961e4;
        boolean z8 = bVar == null || !bVar.s();
        if (this.K0 && this.f3961e4.h() != 4) {
            s7(3, "192.168.100.1", z8);
            return;
        }
        com.hy.syma.model.b bVar2 = this.f3961e4;
        if (bVar2 == null || bVar2.h() != 4) {
            s7(0, "192.168.100.1", z8);
        } else {
            s7(1, "192.168.100.1", z8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u7() {
        if (y7 != null) {
            if (x7) {
                Log.d("MainActivity", "liveStop");
            }
            SDLActivity.liveShutDown();
            try {
                w3.a aVar = this.f4045s3;
                if (aVar != null) {
                    aVar.e();
                    this.f4045s3 = null;
                }
                Thread thread = this.f4051t3;
                if (thread != null) {
                    thread.interrupt();
                    this.f4051t3.join();
                    this.f4051t3 = null;
                }
                this.K5 = 0L;
                y7.stop();
                y7.release();
                y7 = null;
            } catch (Exception e8) {
                e8.printStackTrace();
                if (x7) {
                    Log.d("MainActivity", "top:" + e8.toString());
                }
                y7 = null;
            }
            if (x7) {
                Log.d("MainActivity", "liveStop end");
            }
        }
    }

    private boolean v7() {
        if (!O0().j() && this.O5.b() == 0 && this.Y5.a() == 1.0f) {
            throw null;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y7(int i7) {
        if (i7 == 1) {
            if (this.f4031q1.getVisibility() == 0) {
                this.f4031q1.setVisibility(8);
                this.f3944c1.setSelected(false);
                this.f5915q = false;
                return;
            } else {
                this.f4031q1.setVisibility(0);
                this.f3944c1.setSelected(true);
                this.O2.setVisibility(8);
                this.f5915q = true;
                c0();
                B0();
                return;
            }
        }
        if (i7 == 2) {
            if (this.O2.getVisibility() == 0) {
                this.O2.setVisibility(8);
                return;
            }
            this.O2.setVisibility(0);
            this.Q4 = true;
            this.f3932a3.setSelected(true);
            this.f3939b3.setSelected(false);
            this.f4031q1.setVisibility(8);
            c0();
            return;
        }
        if (i7 == 3) {
            this.f4031q1.setVisibility(8);
            this.O2.setVisibility(8);
        } else if (i7 == 4) {
            this.f4031q1.setVisibility(8);
            this.O2.setVisibility(8);
            c0();
        } else {
            if (i7 != 7) {
                return;
            }
            this.f4031q1.setVisibility(8);
            this.O2.setVisibility(8);
        }
    }

    @Override // j4.b
    public void A(FlyReceiveGPSInfo flyReceiveGPSInfo) {
        if (this.U3.equals(flyReceiveGPSInfo)) {
            return;
        }
        if (flyReceiveGPSInfo.getAirplaneLon() != this.U3.getAirplaneLon() || flyReceiveGPSInfo.getAirplaneLat() != this.U3.getAirplaneLat()) {
            this.U3.setAirplaneLon(flyReceiveGPSInfo.getAirplaneLon());
            this.U3.setAirplaneLat(flyReceiveGPSInfo.getAirplaneLat());
            com.hy.syma.helper.d.c().l(((double) flyReceiveGPSInfo.getAirplaneLat()) / 1.0E7d);
            com.hy.syma.helper.d.c().m(((double) flyReceiveGPSInfo.getAirplaneLon()) / 1.0E7d);
            this.f3982h6.sendEmptyMessage(27);
        }
        if (flyReceiveGPSInfo.getAltitude() != this.U3.getAltitude()) {
            this.U3.setAltitude(flyReceiveGPSInfo.getAltitude());
            com.hy.syma.helper.d.c().k((flyReceiveGPSInfo.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) / 10.0f);
            this.f3982h6.sendEmptyMessage(103);
        }
        if (flyReceiveGPSInfo.getDistance() != this.U3.getDistance()) {
            this.U3.setDistance(flyReceiveGPSInfo.getDistance());
            this.f3982h6.sendEmptyMessage(104);
        }
        if (flyReceiveGPSInfo.getSpeed() != this.U3.getSpeed()) {
            this.U3.setSpeed(flyReceiveGPSInfo.getSpeed());
            com.hy.syma.helper.d.c().j(flyReceiveGPSInfo.getSpeed() / 10.0f);
            this.f3982h6.sendEmptyMessage(112);
        }
        if (flyReceiveGPSInfo.getVelocity() != this.U3.getVelocity()) {
            this.U3.setVelocity(flyReceiveGPSInfo.getVelocity());
            com.hy.syma.helper.d.c().q(flyReceiveGPSInfo.getVelocity() / 10.0f);
            this.f3982h6.sendEmptyMessage(105);
        }
    }

    public void A7() {
        com.hy.syma.model.b bVar = this.f3961e4;
        if (bVar == null || bVar == null || bVar.i() == 1001 || this.f3961e4.i() == 1002) {
            this.M3.setTurnaround(1);
            w7();
            this.f3982h6.postDelayed(new s0(), 1000L);
        } else {
            this.N3.setSpiraFly(1);
            this.W3.H(this.N3);
            this.f3982h6.postDelayed(new t0(), 1500L);
        }
    }

    @Override // j4.c
    public void B(int i7, int i8) {
        if (x7) {
            Log.d("MainActivity", "onPalmResult " + i7 + " " + i8);
        }
        Handler handler = this.f3982h6;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(51, i7, i8));
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void B0() {
        if (!MapBaseActivity.f5897b0 || t4.s.a()) {
            return;
        }
        boolean z8 = !MapBaseActivity.f5897b0;
        MapBaseActivity.f5897b0 = z8;
        W(z8);
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void C0() {
        if (MapBaseActivity.f5897b0 || t4.s.a()) {
            return;
        }
        boolean z8 = !MapBaseActivity.f5897b0;
        MapBaseActivity.f5897b0 = z8;
        W(z8);
    }

    @Override // j4.d
    public void D(int i7) {
        this.f4041r5 += i7;
        this.f4047s5++;
        Handler handler = this.f3982h6;
        handler.sendMessage(handler.obtainMessage(117, Integer.valueOf(i7)));
    }

    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity
    public void D0() {
        this.f3982h6.sendEmptyMessage(118);
    }

    @Override // j4.b
    public void E(FlyReceiveInfo2 flyReceiveInfo2) {
        if (this.f3982h6 != null) {
            if (flyReceiveInfo2.getBatVal() == 0 && flyReceiveInfo2.getBatPer() > 0 && flyReceiveInfo2.getBatPer() != this.T3.getBatPer()) {
                G7(281, Integer.valueOf(flyReceiveInfo2.getBatPer()));
                this.T3.setBatPer(flyReceiveInfo2.getBatPer());
            } else if (flyReceiveInfo2.getBatVal() > 0 && flyReceiveInfo2.getBatVal() != this.T3.getBatVal()) {
                G7(281, Integer.valueOf(flyReceiveInfo2.getBatVal()));
                this.T3.setBatVal(flyReceiveInfo2.getBatVal());
            }
            if (flyReceiveInfo2.getUnlockFlowMode() != this.T3.getUnlockFlowMode()) {
                this.T3.setUnlockFlowMode(flyReceiveInfo2.getUnlockFlowMode());
                G7(29, 0);
            }
            if (this.T3.getLongDisMode() != flyReceiveInfo2.getLongDisMode()) {
                this.T3.setLongDisMode(flyReceiveInfo2.getLongDisMode());
                G7(43, 0);
            }
            if (this.T3.getRmoteVol() != flyReceiveInfo2.getRmoteVol()) {
                this.T3.setRmoteVol(flyReceiveInfo2.getRmoteVol());
                G7(279, Integer.valueOf(flyReceiveInfo2.getRmoteVol()));
            }
            if (flyReceiveInfo2.getIsUseLongDis() != this.T3.getIsUseLongDis()) {
                this.T3.setIsUseLongDis(flyReceiveInfo2.getIsUseLongDis());
            }
            if (flyReceiveInfo2.getIsSuperDisAndAlt() != this.T3.getIsSuperDisAndAlt()) {
                this.T3.setIsSuperDisAndAlt(flyReceiveInfo2.getIsSuperDisAndAlt());
            }
            if (this.T3.getIsUseLongDis() == 1 && this.T3.getIsSuperDisAndAlt() != 1 && flyReceiveInfo2.getDistance() != this.T3.getDistance()) {
                this.T3.setDistance(flyReceiveInfo2.getDistance());
                G7(293, new float[]{this.T3.getDistance() * 1.0f, this.U3.getSpeed() / 10.0f});
            }
            if (this.T3.getIsSuperDisAndAlt() == 1 && flyReceiveInfo2.getSuperDis() != this.T3.getSuperDis()) {
                this.T3.setSuperDis(flyReceiveInfo2.getSuperDis());
                G7(293, new float[]{this.T3.getSuperDis() * 1.0f, this.U3.getSpeed() / 10.0f});
            }
            if (this.T3.getIsSuperDisAndAlt() == 1 && flyReceiveInfo2.getSuperAlt() != this.T3.getSuperAlt()) {
                this.T3.setSuperAlt(flyReceiveInfo2.getSuperAlt());
                G7(294, new float[]{this.T3.getSuperAlt() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, this.U3.getVelocity() / 10.0f});
            }
            if (this.T3.getHeight() != flyReceiveInfo2.getHeight() && this.T3.getIsSuperDisAndAlt() != 1) {
                this.T3.setHeight(flyReceiveInfo2.getHeight());
                G7(294, new float[]{this.T3.getHeight() - 100, this.U3.getVelocity() / 10.0f});
            }
            if (this.T3.getGpsQuality() != flyReceiveInfo2.getGpsQuality()) {
                this.T3.setGpsQuality(flyReceiveInfo2.getGpsQuality());
            }
            if (this.T3.getMagInterference() != flyReceiveInfo2.getMagInterference()) {
                this.T3.setMagInterference(flyReceiveInfo2.getMagInterference());
            }
            if (this.T3.getOADis() != flyReceiveInfo2.getOADis()) {
                this.T3.setOADis(flyReceiveInfo2.getOADis());
            }
            if (flyReceiveInfo2.getSportMode() != this.T3.getSportMode()) {
                this.T3.setSportMode(flyReceiveInfo2.getSportMode());
                G7(291, Integer.valueOf(this.T3.getOAWarn()));
            }
            if (this.T3.getOAWarn() != flyReceiveInfo2.getOAWarn()) {
                this.T3.setOAWarn(flyReceiveInfo2.getOAWarn());
                G7(291, Integer.valueOf(this.T3.getOAWarn()));
            }
            if (flyReceiveInfo2.getFarFlySta() != this.T3.getFarFlySta()) {
                this.T3.setFarFlySta(flyReceiveInfo2.getFarFlySta());
                G7(13, 0);
                if (this.T3.getFarFlySta() == 1) {
                    G7(295, 0);
                } else {
                    G7(296, 0);
                }
            }
            if (flyReceiveInfo2.getSkyFlySta() != this.T3.getSkyFlySta()) {
                this.T3.setSkyFlySta(flyReceiveInfo2.getSkyFlySta());
                G7(13, 0);
                if (this.T3.getSkyFlySta() == 1) {
                    G7(295, 0);
                } else {
                    G7(296, 0);
                }
            }
            if (flyReceiveInfo2.getSpiralSta() != this.T3.getSpiralSta()) {
                this.T3.setSpiralSta(flyReceiveInfo2.getSpiralSta());
                G7(13, 0);
                if (this.T3.getSpiralSta() == 1) {
                    G7(295, 0);
                } else {
                    G7(296, 0);
                }
            }
            if (flyReceiveInfo2.getZoomInOut() != this.T3.getZoomInOut()) {
                this.T3.setZoomInOut(flyReceiveInfo2.getZoomInOut());
                G7(280, Integer.valueOf(flyReceiveInfo2.getZoomInOut()));
            }
            if (this.T3.getLow_bat_rtl() != flyReceiveInfo2.getLow_bat_rtl()) {
                this.T3.setLow_bat_rtl(flyReceiveInfo2.getLow_bat_rtl());
                G7(288, Integer.valueOf(this.T3.getLow_bat_rtl()));
            }
            if (this.T3.getLow_bat_land() != flyReceiveInfo2.getLow_bat_land()) {
                this.T3.setLow_bat_land(flyReceiveInfo2.getLow_bat_land());
                G7(289, Integer.valueOf(this.T3.getLow_bat_land()));
            }
            if (this.T3.getBat_extremely_low() != flyReceiveInfo2.getBat_extremely_low()) {
                this.T3.setBat_extremely_low(flyReceiveInfo2.getBat_extremely_low());
                G7(290, Integer.valueOf(this.T3.getBat_extremely_low()));
            }
        }
    }

    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity
    public void F0(double d8, double d9) {
    }

    @Override // j4.c
    public void G() {
        if (x7) {
            Log.i("MainActivity", "Android_JNI_OnTakePhoto onTakePhoto");
        }
    }

    @Override // j4.d
    public void I() {
        if (x7) {
            Log.w("MainActivity", "onStartFollow");
        }
        this.f3982h6.sendEmptyMessage(88);
    }

    @Override // j4.b
    public void J(int i7) {
        this.M3.setCircleFly(1);
        w7();
        this.f3982h6.sendEmptyMessageDelayed(67, 1000L);
    }

    @Override // j4.d
    public void K(int i7) {
        this.f3940b4.E1(false);
        this.f3940b4.F1(i7);
        Handler handler = this.f3982h6;
        handler.sendMessage(handler.obtainMessage(56, Integer.valueOf(i7)));
        if (x7) {
            Log.w("MainActivity", "onSetNetType netFirst:" + i7 + " " + this.f3940b4.b0());
        }
    }

    @Override // j4.d
    public void L(int i7, int i8, byte[] bArr) {
        byte[] bArr2;
        if (x7) {
            Log.i("MainActivity", "onSetYuvBuffer NEW outputBuffer");
        }
        System.currentTimeMillis();
        if (this.E5 != null) {
            bArr2 = (byte[]) this.F5.a();
            this.E5.get(bArr2);
            if (x7) {
                Log.i("MainActivity", "onSetYuvBuffer clear");
            }
            this.E5.clear();
        } else {
            byte[] bArr3 = (byte[]) this.F5.a();
            System.arraycopy(bArr, 0, bArr3, 0, bArr3.length);
            if (x7) {
                Log.w("onSetYuvBuffer", "changeInputSize width:" + i7 + "; height:" + i8 + "; bufferSize:" + bArr.length);
            }
            bArr2 = bArr3;
        }
        if (x7) {
            Log.w("onSetYuvBuffer", "changeInputSize width:" + i7 + "; height:" + i8);
        }
        if (O0() != null && (this.f4065v5 != i7 || this.f4072w5 != i8)) {
            O0().k(i7, i8);
            this.f4065v5 = i7;
            this.f4072w5 = i8;
        }
        P7(bArr2);
        System.currentTimeMillis();
    }

    public void L7(boolean z8) {
        if (z8) {
            if (this.f3945c2.getVisibility() != 0) {
                this.f3945c2.setVisibility(0);
                this.f3952d2.setVisibility(0);
                return;
            }
            return;
        }
        if (this.f3945c2.getVisibility() != 8) {
            this.f3945c2.setVisibility(8);
            this.f3952d2.setVisibility(8);
        }
    }

    @Override // j4.b
    public void M(FlyRemoteIdInfo flyRemoteIdInfo) {
        if (this.f3930a1.getLongitude() != flyRemoteIdInfo.getLongitude() || this.f3930a1.getLatitude() != flyRemoteIdInfo.getLatitude()) {
            this.f3930a1.setLongitude(flyRemoteIdInfo.getLongitude());
            this.f3930a1.setLatitude(flyRemoteIdInfo.getLatitude());
        }
        if (this.f3930a1.getAltitudeGeoDM() != flyRemoteIdInfo.getAltitudeGeoDM()) {
            this.f3930a1.setAltitudeGeoDM(flyRemoteIdInfo.getAltitudeGeoDM());
        }
        if (this.f3930a1.getOperationalStatus() != flyRemoteIdInfo.getOperationalStatus()) {
            this.f3930a1.setOperationalStatus(flyRemoteIdInfo.getOperationalStatus());
        }
        if (this.f3930a1.getRIDStatus() != flyRemoteIdInfo.getRIDStatus()) {
            this.f3930a1.setRIDStatus(flyRemoteIdInfo.getRIDStatus());
        }
        if (this.f3930a1.getUasID() != flyRemoteIdInfo.getUasID()) {
            this.f3930a1.setUasID(flyRemoteIdInfo.getUasID());
        }
        if (this.f3930a1.getRIDModel() != flyRemoteIdInfo.getRIDModel()) {
            this.f3930a1.setRIDModel(flyRemoteIdInfo.getRIDModel());
        }
        if (this.f3930a1.getRIDVersion() != flyRemoteIdInfo.getRIDVersion()) {
            this.f3930a1.setRIDVersion(flyRemoteIdInfo.getRIDVersion());
        }
        if (this.f3930a1.getRIDMAC() != flyRemoteIdInfo.getRIDMAC()) {
            this.f3930a1.setRIDMAC(flyRemoteIdInfo.getRIDMAC());
        }
        if (this.f3930a1.getRIDSta() != flyRemoteIdInfo.getRIDSta()) {
            this.f3930a1.setRIDSta(flyRemoteIdInfo.getRIDSta());
        }
        if (this.f3930a1.getRIDUpgradeMode() != flyRemoteIdInfo.getRIDUpgradeMode()) {
            this.f3930a1.setRIDUpgradeMode(flyRemoteIdInfo.getRIDUpgradeMode());
        }
        this.f3982h6.obtainMessage(297, this.f3930a1).sendToTarget();
    }

    @Override // j4.d
    public void N(int i7) {
        if (x7) {
            StringBuilder sb = new StringBuilder();
            sb.append("onGetResult:live555  /");
            sb.append(i7 == 0);
            Log.v("MainActivity", sb.toString());
        }
        Handler handler = this.f3982h6;
        if (handler != null) {
            if (i7 != 0) {
                handler.sendEmptyMessage(49);
                return;
            }
            if (handler.hasMessages(260)) {
                this.f3982h6.removeMessages(260);
            }
            this.f3982h6.sendEmptyMessageDelayed(260, 20000L);
        }
    }

    @Override // j4.f
    public void O() {
        this.f3982h6.sendEmptyMessage(0);
    }

    @Override // e3.b
    public void P() {
        if (isDestroyed()) {
            return;
        }
        this.f3979h3.setEnabled(true);
        this.f3979h3.setText(R.string.conn_first2);
        t4.d0.f(getApplicationContext(), R.string.disconnect, 0);
    }

    public void P5(String str) {
        if (j6()) {
            String[] strArrSplit = str.split(",");
            I7(0, strArrSplit[0], Integer.parseInt(strArrSplit[1].substring(0, r0.length() - 3)));
            W5(0, 100);
        }
    }

    public void P7(byte[] bArr) {
        if (O0() != null) {
            if (this.N5) {
                this.N5 = false;
                this.f3982h6.sendEmptyMessage(114);
            }
            O0().p(bArr);
        }
    }

    @Override // e3.b
    public void Q(byte[] bArr) {
    }

    public void Q5(boolean z8) {
        if (this.D4 || this.E4) {
            this.f5903e.setVisibility(z8 ? 0 : 4);
            this.T.setVisibility(z8 ? 0 : 4);
            if (z8) {
                this.T.bringToFront();
            }
            this.J2.post(new x(z8));
            this.G2.setVisibility(z8 ? 4 : 0);
        }
    }

    @Override // e3.b
    public void R() {
        if (isDestroyed()) {
            return;
        }
        t4.d0.h(getApplicationContext(), getString(R.string.checking), 0);
    }

    @Override // r4.d
    public void S(com.hy.syma.model.g gVar) {
        if (gVar.c() == 0) {
            try {
                JSONObject jSONObject = new JSONObject(gVar.b());
                int iOptInt = jSONObject.optInt("online", 0);
                this.f3940b4.P0(iOptInt == 1);
                this.f4012m6 = 0;
                this.f4006l6 = 0;
                if (iOptInt == 1) {
                    this.f4012m6 = jSONObject.getInt("totalSpace");
                    this.f4006l6 = jSONObject.getInt("freeSpace");
                    jSONObject.getInt("usedSpace");
                    if ((this.f4006l6 * 1.0f) / this.f4012m6 < 0.1d) {
                        this.f3982h6.sendEmptyMessage(98);
                    }
                    if (x7) {
                        Log.i("MainActivity", "updateJsonInfo totalSpace:" + this.f4012m6 + "; freeSpace:" + this.f4006l6 + "; freeSpace*1f/totalSpace:" + ((this.f4006l6 * 1.0f) / this.f4012m6));
                    }
                }
                int iOptInt2 = jSONObject.optInt("format", 0);
                this.f3982h6.sendEmptyMessage(120);
                Handler handler = this.f3982h6;
                handler.sendMessage(handler.obtainMessage(121, new int[]{this.f4006l6, this.f4012m6, iOptInt2}));
                return;
            } catch (JSONException e8) {
                e8.printStackTrace();
                return;
            }
        }
        switch (w0.f4175a[(gVar.a() == -1 ? t3.c.values()[gVar.c()] : t3.c.values()[gVar.a()]).ordinal()]) {
            case 1:
                this.f3982h6.sendEmptyMessage(38);
                break;
            case 2:
                if (x7) {
                    Log.i("MainActivity", "CMD_STREAM_FORMAT:" + gVar.toString());
                }
                try {
                    if ("H265".equals(new JSONObject(gVar.b()).getString("format"))) {
                        this.K0 = true;
                    } else {
                        this.K0 = false;
                    }
                    this.f3940b4.X1(this.K0);
                    U7();
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
                break;
            case 3:
                try {
                    if (!gVar.b().isEmpty()) {
                        JSONObject jSONObject2 = new JSONObject(gVar.b());
                        if (jSONObject2.getInt("Type") == 18) {
                            int i7 = jSONObject2.getInt(ExifInterface.LONGITUDE_WEST);
                            if (i7 == 5700) {
                                this.L0 = 2;
                            } else if (i7 == 4096) {
                                this.L0 = 1;
                            } else if (i7 == 3840) {
                                this.L0 = 0;
                            } else {
                                this.L0 = -1;
                            }
                        }
                    }
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    return;
                }
                break;
            case 4:
                try {
                    String strOptString = new JSONObject(gVar.b()).optString("data");
                    this.A3 = strOptString;
                    if (Float.valueOf(strOptString).floatValue() > 108.0f && this.f4091z3 && this.f3940b4.j()) {
                        this.f3982h6.obtainMessage(4357, Integer.valueOf(R.string.temp_height_stop_record));
                        E7(false, true, false, false);
                        break;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
                break;
            case 5:
                Handler handler2 = this.f3982h6;
                handler2.sendMessage(handler2.obtainMessage(50, Integer.valueOf(gVar.d())));
                break;
            case 6:
                if (x7) {
                    Log.i("MainActivity", "CMD_MAINCAMERA_PIXEL_FPS_GET:" + gVar.toString());
                }
                try {
                    JSONObject jSONObject3 = new JSONObject(gVar.b());
                    jSONObject3.optInt("width");
                    int iOptInt3 = jSONObject3.optInt("height");
                    int iOptInt4 = jSONObject3.optInt("fps");
                    if (iOptInt4 > 0) {
                        this.M0 = iOptInt4;
                    }
                    this.f3956d6 = 0;
                    if (iOptInt3 == 720) {
                        if (iOptInt4 == 25) {
                            this.f3956d6 = 0;
                        } else if (iOptInt4 == 30) {
                            this.f3956d6 = 1;
                        } else if (iOptInt4 == 40) {
                            this.f3956d6 = 2;
                        }
                    } else if (iOptInt3 >= 1080) {
                        this.f3956d6 = 3;
                    }
                    this.f3982h6.post(new f0());
                    if (O0() != null) {
                        O0().I(this.M0);
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                    return;
                }
                break;
            case 7:
                Log.i("MainActivity", "CMD_CAMERA_RESO_FPS_GET:" + gVar.toString());
                try {
                    JSONObject jSONObject4 = new JSONObject(gVar.b());
                    JSONArray jSONArray = jSONObject4.getJSONArray("reso");
                    if (jSONArray.length() > 0) {
                        String strOptString2 = jSONObject4.optString("cur_reso");
                        int iOptInt5 = jSONObject4.optInt("cur_fps");
                        ArrayList arrayList = new ArrayList();
                        int size = 0;
                        for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                            String string = jSONArray.getString(i8);
                            if (!string.contains("2K_V") && !string.equals("2K")) {
                                JSONArray jSONArray2 = jSONObject4.getJSONArray(string);
                                for (int i9 = 0; i9 < jSONArray2.length(); i9++) {
                                    int i10 = jSONArray2.getInt(i9);
                                    if (iOptInt5 == i10 && string.contains(strOptString2)) {
                                        size = arrayList.size();
                                    }
                                    arrayList.add(string + "," + i10 + "fps");
                                }
                            }
                        }
                        Handler handler3 = this.f3982h6;
                        handler3.sendMessage(handler3.obtainMessage(Optimizer.OPTIMIZATION_STANDARD, size, 0, arrayList));
                    }
                } catch (JSONException e13) {
                    e13.printStackTrace();
                    return;
                }
                break;
            case 8:
                try {
                    if (new JSONObject(gVar.b()).optInt("recording") == 1) {
                        this.f3982h6.sendEmptyMessage(130);
                    }
                } catch (JSONException e14) {
                    e14.printStackTrace();
                    return;
                }
                break;
            case 9:
                f6();
                this.f3961e4 = this.f3940b4.h();
                if (!j6()) {
                    this.f3982h6.sendEmptyMessage(33);
                }
                break;
            case 10:
                b8(t3.c.CARD_INFO_GET, -1);
                break;
            case 11:
                if (!this.U0 || gVar.d() == 0) {
                    Handler handler4 = this.f3982h6;
                    handler4.sendMessage(handler4.obtainMessage(128));
                } else {
                    this.U0 = false;
                    b8(t3.c.FORMAT, 1);
                }
                break;
            case 12:
                try {
                    JSONObject jSONObject5 = new JSONObject(gVar.b());
                    int iOptInt6 = jSONObject5.optInt("online", 0);
                    this.f3940b4.P0(iOptInt6 == 1);
                    this.f4012m6 = 0;
                    this.f4006l6 = 0;
                    if (iOptInt6 == 1) {
                        this.f4012m6 = jSONObject5.getInt("totalSpace");
                        this.f4006l6 = jSONObject5.getInt("freeSpace");
                        jSONObject5.getInt("usedSpace");
                        if (x7) {
                            Log.w("MainActivity", "updateJsonInfo totalSpace:" + this.f4012m6 + "; freeSpace:" + this.f4006l6 + "; freeSpace*1f/totalSpace:" + ((this.f4006l6 * 1.0f) / this.f4012m6));
                        }
                    }
                    int iOptInt7 = jSONObject5.optInt("format", 0);
                    Handler handler5 = this.f3982h6;
                    handler5.sendMessage(handler5.obtainMessage(121, new int[]{this.f4006l6, this.f4012m6, iOptInt7}));
                    this.f3982h6.sendEmptyMessage(120);
                } catch (JSONException e15) {
                    e15.printStackTrace();
                    return;
                }
                break;
            case 13:
                if (x7) {
                    Log.d("MainActivity", "updateJsonInfo PERSPECTIVE");
                }
                if (this.f3961e4 != null) {
                    try {
                        this.f3961e4.C(new JSONObject(gVar.b()).getInt("cur_csi"));
                        this.f3940b4.O0(this.f3961e4);
                    } catch (JSONException e16) {
                        e16.printStackTrace();
                    }
                    this.f3940b4.O0(this.f3961e4);
                    if (this.f3961e4.e() < 10007.0f) {
                        z7 = -1L;
                    }
                }
                break;
            case 14:
                if ((this.f3961e4.h() == 6 && this.f3961e4.e() > 10108.08d) || ((this.f3961e4.h() == 2 && this.f3961e4.e() > 10206.0f) || this.f3961e4.h() == 8 || this.f3961e4.h() == 7 || this.f3961e4.h() == 10 || this.f3961e4.h() == 9)) {
                    this.f3986i4 = false;
                    break;
                }
                break;
        }
    }

    @Override // j4.a
    public void T(ByteBuffer byteBuffer, final int i7, final int i8) {
        this.H5 = 4L;
        this.f4022o4 = i7;
        this.f4028p4 = i8;
        if (x7) {
            Log.i("MainActivity", "set mediaCodecWidth:" + this.f4022o4 + "," + this.f4028p4);
        }
        this.E5 = byteBuffer;
        Supplier supplier = new Supplier() { // from class: com.hy.syma.activity.c5
            @Override // java.util.function.Supplier
            public final Object get() {
                return MainActivity.o7(i7, i8);
            }
        };
        com.hy.syma.helper.h hVar = this.F5;
        if (hVar != null) {
            hVar.b();
        }
        this.F5 = new com.hy.syma.helper.h(supplier, 5, 20, ((i7 * i8) * 3) / 2);
        if (O0() != null) {
            O0().Q(this.F5);
        }
        B7 = false;
        this.f3982h6.sendEmptyMessage(52);
    }

    public void T7(String str) {
        if (this.H2.getVisibility() != 0) {
            this.H2.setVisibility(0);
        }
        this.I2.setText(str);
    }

    public void W7() {
        SensorManager sensorManager = this.W5;
        sensorManager.registerListener(this.f4054t6, sensorManager.getDefaultSensor(3), 1);
    }

    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity
    public void X(boolean z8) {
        S7(z8);
        if (this.D4 || this.E4) {
            this.T.setVisibility(z8 ? 0 : 4);
        }
    }

    public void Y5() {
        if (this.H2.getVisibility() != 8) {
            this.H2.startAnimation(this.J3.a());
            this.H2.setVisibility(8);
        }
    }

    public void g8() {
        this.W5.unregisterListener(this.f4054t6);
    }

    @Override // j4.c
    public void h() {
    }

    @Override // e3.b
    public void i() {
        if (isDestroyed()) {
            return;
        }
        t4.d0.h(getApplicationContext(), getString(R.string.conning), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    @Override // j4.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(byte[] r19) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.MainActivity.j(byte[]):void");
    }

    @Override // com.hy.syma.view.TrailLayoutView.i
    public void k(String str) {
        if (this.S3.getArmed() == 2) {
            com.hy.syma.helper.k.a().b(new Thread(new u(str)));
        }
    }

    @Override // j4.b
    public void l(FlyReceiveBaseInfo flyReceiveBaseInfo) {
        if (this.V3.equals(flyReceiveBaseInfo)) {
            return;
        }
        this.V3.setName(flyReceiveBaseInfo.getName());
        this.f3940b4.c1(this.V3.getName());
        this.V3.setVersion(flyReceiveBaseInfo.getVersion());
        this.f3940b4.e1(this.V3.getVersion());
        this.V3.setMaxdistance(flyReceiveBaseInfo.getMaxdistance());
        this.V3.setMaxhigh(flyReceiveBaseInfo.getMaxhigh());
        this.V3.setMaxpoint(flyReceiveBaseInfo.getMaxpoint());
        this.V3.setGohomehigh(flyReceiveBaseInfo.getGohomehigh());
    }

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
        if (this.S3.equals(flyReceiveInfo)) {
            return;
        }
        this.S3.setHexString(flyReceiveInfo.getHexString());
        if (this.S3.getInsCalib() != flyReceiveInfo.getInsCalib()) {
            if (flyReceiveInfo.getInsCalib() == 1) {
                this.f3982h6.sendEmptyMessage(272);
            } else if (flyReceiveInfo.getInsCalib() == 0) {
                this.f3982h6.sendEmptyMessage(273);
            }
            this.S3.setInsCalib(flyReceiveInfo.getInsCalib());
        }
        if (this.S3.getAttitudeRoll() != flyReceiveInfo.getAttitudeRoll() || this.S3.getAttitudePitch() != flyReceiveInfo.getAttitudePitch()) {
            this.S3.setAttitudeRoll(flyReceiveInfo.getAttitudeRoll());
            this.S3.setAttitudePitch(flyReceiveInfo.getAttitudePitch());
            this.f3982h6.sendEmptyMessage(119);
        }
        if (this.S3.getAttitudeYaw() != flyReceiveInfo.getAttitudeYaw()) {
            this.S3.setAttitudeYaw(flyReceiveInfo.getAttitudeYaw());
            this.f3982h6.sendEmptyMessage(118);
        }
        if (this.S3.getCurrOver() != flyReceiveInfo.getCurrOver()) {
            this.S3.setCurrOver(flyReceiveInfo.getCurrOver());
            this.f3982h6.sendEmptyMessage(20);
        }
        if (this.S3.getFlowInitOk() != flyReceiveInfo.getFlowInitOk()) {
            this.S3.setFlowInitOk(flyReceiveInfo.getFlowInitOk());
        }
        if (this.S3.getMagXYCalib() != flyReceiveInfo.getMagXYCalib()) {
            this.S3.setMagXYCalib(flyReceiveInfo.getMagXYCalib());
            if (this.E4) {
                if (flyReceiveInfo.getMagXYCalib() == 0) {
                    Handler handler = this.f3982h6;
                    handler.sendMessage(handler.obtainMessage(147, 1));
                } else if (flyReceiveInfo.getMagZCalib() == 0) {
                    Handler handler2 = this.f3982h6;
                    handler2.sendMessage(handler2.obtainMessage(147, 2));
                }
            }
        }
        if (this.S3.getMagZCalib() != flyReceiveInfo.getMagZCalib()) {
            this.S3.setMagZCalib(flyReceiveInfo.getMagZCalib());
            if (this.E4 && flyReceiveInfo.getMagZCalib() == 1) {
                Handler handler3 = this.f3982h6;
                handler3.sendMessage(handler3.obtainMessage(147, 3));
            }
        }
        if (this.S3.getPhoto() != flyReceiveInfo.getPhoto()) {
            if (flyReceiveInfo.getPhoto() == 1) {
                this.f3982h6.sendEmptyMessage(53);
            }
            this.S3.setPhoto(flyReceiveInfo.getPhoto());
        }
        if (this.S3.getCamera() != flyReceiveInfo.getCamera()) {
            if (flyReceiveInfo.getCamera() == 1) {
                this.f3982h6.sendEmptyMessage(54);
            }
            this.S3.setCamera(flyReceiveInfo.getCamera());
        }
        if (this.S3.getVideoOn() != flyReceiveInfo.getVideoOn()) {
            if (x7) {
                Log.i("MainActivity", "flyReceiveInfo.getVideoOn():" + this.S3.getVideoOn());
            }
            this.S3.setVideoOn(flyReceiveInfo.getVideoOn());
        }
        if (this.S3.getTakeoff() != flyReceiveInfo.getTakeoff()) {
            this.S3.setTakeoff(flyReceiveInfo.getTakeoff());
            this.f3982h6.sendEmptyMessage(32);
        }
        if (this.S3.getArmed() != flyReceiveInfo.getArmed()) {
            if (this.S3.getArmed() == 0 && flyReceiveInfo.getArmed() == 2) {
                this.f3982h6.sendEmptyMessage(32);
            }
            this.S3.setArmed(flyReceiveInfo.getArmed());
            this.f3982h6.sendEmptyMessage(26);
        }
        if (this.S3.getBatVal() != flyReceiveInfo.getBatVal()) {
            this.S3.setBatVal(flyReceiveInfo.getBatVal());
            this.f3982h6.sendEmptyMessage(18);
        }
        if (this.S3.getLowBat() != flyReceiveInfo.getLowBat()) {
            this.S3.setLowBat(flyReceiveInfo.getLowBat());
            this.f3982h6.sendEmptyMessage(12);
        }
        if (this.S3.getMode_gps() != flyReceiveInfo.getMode_gps()) {
            this.S3.setMode_gps(flyReceiveInfo.getMode_gps());
            this.f3982h6.sendEmptyMessage(29);
        }
        if (this.S3.getGpsFine() != flyReceiveInfo.getGpsFine()) {
            this.S3.setGpsFine(flyReceiveInfo.getGpsFine());
            this.f3982h6.sendEmptyMessage(29);
        }
        if (this.S3.getFlyMode() != flyReceiveInfo.getFlyMode()) {
            this.S3.setFlyMode(flyReceiveInfo.getFlyMode());
            this.f3982h6.sendEmptyMessage(13);
        }
        if (this.S3.getGpsQuality() != flyReceiveInfo.getGpsQuality()) {
            this.S3.setGpsQuality(flyReceiveInfo.getGpsQuality());
            this.f3982h6.sendEmptyMessage(30);
        }
        if (this.S3.getGpsNum() != flyReceiveInfo.getGpsNum()) {
            this.S3.setGpsNum(flyReceiveInfo.getGpsNum());
            this.f3982h6.sendEmptyMessage(28);
        }
        if (this.S3.getRcFastMode() != flyReceiveInfo.getRcFastMode()) {
            this.S3.setRcFastMode(flyReceiveInfo.getRcFastMode());
            this.f3982h6.sendEmptyMessage(31);
        }
        if (this.S3.getPTZadj() != flyReceiveInfo.getPTZadj()) {
            this.S3.setPTZadj(flyReceiveInfo.getPTZadj());
            com.hy.syma.model.b bVar = this.f3961e4;
            if (bVar != null && bVar.k() == 4 && this.f3961e4.b() == 101) {
                this.f3982h6.sendEmptyMessage(87);
            }
        }
        if (this.S3.getMagError() != flyReceiveInfo.getMagError()) {
            this.S3.setMagError(flyReceiveInfo.getMagError());
            this.f3982h6.sendEmptyMessage(148);
        }
        if (this.S3.getMagstatus() != flyReceiveInfo.getMagstatus()) {
            this.S3.setMagstatus(flyReceiveInfo.getMagstatus());
            Handler handler4 = this.f3982h6;
            handler4.sendMessage(handler4.obtainMessage(147, Integer.valueOf(this.S3.getMagstatus())));
        }
        if (this.S3.getRFval() != flyReceiveInfo.getRFval()) {
            this.S3.setRFval(flyReceiveInfo.getRFval());
            Handler handler5 = this.f3982h6;
            handler5.sendMessage(handler5.obtainMessage(151, Integer.valueOf(this.S3.getRFval())));
        }
        if (this.S3.getSpecialfly() != flyReceiveInfo.getSpecialfly()) {
            this.S3.setSpecialfly(flyReceiveInfo.getSpecialfly());
            this.f3982h6.sendEmptyMessage(153);
        }
        if (this.S3.getAutoLand() != flyReceiveInfo.getAutoLand()) {
            this.S3.setAutoLand(flyReceiveInfo.getAutoLand());
            this.f3982h6.sendEmptyMessage(23);
        }
    }

    @Override // g3.a
    public void o() {
        y0(true);
        this.f3944c1.setSelected(false);
    }

    public void o8(int i7, float f7, float f8, float f9) {
        if (i7 == 0) {
            this.f3973g3.setTextColor(-16711936);
            this.f3973g3.setText(R.string.rid_success);
            this.f3960e3.setSelected(true);
        } else if (i7 == 1) {
            this.f3973g3.setTextColor(-16711936);
            this.f3973g3.setText(R.string.on_the_ground);
            this.f3960e3.setSelected(true);
        } else if (i7 == 2) {
            this.f3973g3.setTextColor(-16711936);
            this.f3973g3.setText(R.string.airborne);
            this.f3960e3.setSelected(true);
        } else if (i7 == 3) {
            this.f3973g3.setTextColor(SupportMenu.CATEGORY_MASK);
            this.f3973g3.setText(R.string.emergency);
            this.f3960e3.setSelected(false);
        } else if (i7 == 4) {
            this.f3973g3.setTextColor(SupportMenu.CATEGORY_MASK);
            this.f3973g3.setText(R.string.remote_id_system_has_failed);
            this.f3960e3.setSelected(false);
        }
        this.f3985i3.setText(f7 + " deg");
        this.f3991j3.setText(f8 + " deg");
        this.f3997k3.setText(f9 + " m");
    }

    @Override // com.hy.syma.arBase.ARApplication, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        Log.i("MainActivity", "The selected resultCode is:" + i8 + "; requestCode:" + i7);
        if (i8 == -1 && i7 == 1000) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("paths");
            Log.i("MainActivity", "selected " + stringArrayListExtra.size());
            Log.i("MainActivity", "The selected paths is:" + intent.getStringExtra("path"));
            Log.i("MainActivity", "The selected path is:" + stringArrayListExtra.get(0));
            File file = new File(stringArrayListExtra.get(0));
            if (file.getAbsolutePath().contains(".aac")) {
                com.hy.syma.model.a aVar = new com.hy.syma.model.a(0, file.getAbsolutePath(), 20, file.getName().replace(".aac", ""), file.getName());
                if (x7) {
                    Log.i("MainActivity", "getAACListFrom aacInfo:" + aVar.toString());
                }
                p(new com.hy.syma.model.l(aVar));
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.E3) {
            i8();
        } else {
            super.onBackPressed();
        }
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
            this.f3940b4.d1("LG");
            lgpro.StPlay(-1);
            Log.i("测试1", "打开流: " + i7);
            if (this.f3940b4.z0()) {
                this.f5922x = 20;
                this.f5921w = 20;
                this.f3940b4.X0(20);
                this.f3940b4.Y0(this.f5921w);
            }
            m8();
            this.W3.u(this.P3);
        }
    }

    @Override // com.hy.syma.arBase.ARApplication, org.libsdl.app.SDLActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f4091z3) {
            E7(this.L4, true, false, false);
        }
        if (x7) {
            StringBuilder sb = new StringBuilder();
            sb.append("onConfigurationChanged ");
            sb.append(this.Z3 == null);
            Log.v("MainActivity", sb.toString());
        }
        if (isLandscape() && this.Z3 == null) {
            a8();
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        O5(getWindow().getDecorView());
        this.X0 = com.hy.syma.usb.a.e0();
        this.decodeDataUtil.k(this);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        this.f5910l = displayMetrics.widthPixels;
        this.f5911m = displayMetrics.heightPixels;
        Log.i("MainActivity", "尺寸 width: " + this.f5910l + "," + this.f5911m);
        this.S5 = ((PowerManager) getSystemService("power")).newWakeLock(536870922, "MainActivity");
        this.f3940b4 = SettingHelper.O(this);
        this.J4 = s3.h.d();
        h6();
        this.E = this;
        SDLActivity.setFromJNIInterface(this);
        SDLActivity.setLiveListener(this);
        SDLActivity.nativeSetStabilitation(this.f3940b4.n0());
        getWindow().setFormat(-3);
        this.J3 = t4.a.d(this);
        this.Y3 = r4.c.a(this);
        this.L3 = com.hy.syma.helper.k.a();
        this.f4053t5 = com.hy.syma.mv.h.a();
        this.O5 = z3.b.c(this);
        this.M3 = new FlySendInfo();
        this.N3 = new FlySendControl();
        this.O3 = new FlySendGPSInfo();
        this.P3 = new FlySendBaseInfo();
        this.Q3 = new FlySendCircleInfo();
        this.R3 = new FlySendWayPointInfo();
        this.S3 = new FlyReceiveInfo();
        this.T3 = new FlyReceiveInfo2();
        this.f3930a1 = new FlyRemoteIdInfo();
        this.U3 = new FlyReceiveGPSInfo();
        this.V3 = new FlyReceiveBaseInfo();
        this.W3 = b4.a.n();
        V5(bundle);
        this.f3933a4 = this.f3940b4.m();
        this.f4052t4 = this.f3940b4.v();
        this.f4064v4 = this.f3940b4.b0();
        this.f4058u4 = this.f3940b4.a();
        this.f4029p5 = com.hy.syma.helper.g.a(this);
        b6();
        c6();
        G0();
        this.f4019o1.setOnTouchListener(this.f3976g6);
        this.f5921w = this.f3940b4.s();
        this.f5922x = this.f3940b4.r();
        this.W4 = v3.a.c(this);
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
        this.f4010m4 = this.f3940b4.j0();
        this.D4 = this.f3940b4.y().equals("HS790");
        this.E4 = this.f3940b4.y().equals("LG");
        this.f3935a6.add("2.7K,25FPS");
        this.f3935a6.add("2K_L,50FPS");
        this.f3935a6.add("2.7K_L,50FPS");
        this.f3935a6.add("4K,25FPS");
        this.f3949c6.add("720P@25FPS" + getString(R.string.default_s));
        this.f3949c6.add("720P@30FPS" + getString(R.string.fluid));
        this.f3949c6.add("2K@25FPS" + getString(R.string.high_resolution));
        d4.b1.e(this, R.layout.dialog_chick, new int[]{R.id.submit_tv}).f(new k()).h(getString(R.string.open_tips), R.id.content_tv).i();
        this.f3982h6.sendEmptyMessage(29);
        d6();
        this.W5 = (SensorManager) getSystemService("sensor");
        g6();
        if (this.D4 || this.E4) {
            this.N2.setVisibility(8);
            this.L2.setVisibility(8);
            if (this.D4) {
                this.B2.setVisibility(8);
                this.P2.setVisibility(0);
            } else {
                this.B2.setVisibility(0);
            }
            Q5(false);
            this.D2.setStyle(1);
            this.D2.setDroneRes(R$drawable.hs790_control_gesture1);
            this.U1.setVisibility(0);
            this.V1.setVisibility(0);
            this.W1.setVisibility(0);
            this.X1.setVisibility(0);
        } else {
            this.G2.setVisibility(8);
            this.L2.setVisibility(0);
            this.N2.setVisibility(0);
            this.B2.setVisibility(0);
            this.f3977h1.setVisibility(0);
            this.f3971g1.setVisibility(0);
            this.B1.setVisibility(0);
        }
        this.F4 = m4.d.h();
        e0 e0Var = new e0();
        this.G4 = e0Var;
        this.F4.m(e0Var);
        TextView textView = (TextView) findViewById(R.id.find_btn);
        this.S = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5244a.q7(view);
            }
        });
        a6();
    }

    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        lgPro lgpro;
        super.onDestroy();
        if (x7) {
            Log.v("MainActivity", "onDestroy");
        }
        this.O5.d();
        this.f4029p5.d();
        this.f3982h6.removeMessages(85);
        C7();
        if (this.J4.e() != null) {
            this.J4.a();
        }
        if (this.S3.getFlyMode() > 1) {
            this.M3.setGpsMode(1);
            w7();
            this.f3982h6.postDelayed(new t(), 1000L);
        }
        com.hy.syma.helper.h hVar = this.G5;
        if (hVar != null) {
            hVar.b();
        }
        if (!HyApplication.f3367l || (lgpro = this.mPro) == null) {
            return;
        }
        lgpro.DisConnect();
        this.mPro = null;
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onDevInFoCbk(lgPro lgpro, lgPro.lgDevInFo lgdevinfo) {
        long j7 = lgdevinfo.SdCap;
        int i7 = (int) ((j7 / 1024) / 1024);
        this.f4012m6 = i7;
        this.f4006l6 = (int) (((j7 - lgdevinfo.SdUse) / 1024) / 1024);
        this.f3940b4.P0(i7 > 0);
        Handler handler = this.f3982h6;
        handler.sendMessage(handler.obtainMessage(121, new int[]{this.f4006l6, this.f4012m6, 0}));
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onDlStateCbk(lgPro lgpro, int i7, lgPro.lgDlState lgdlstate) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onFileListCbk(lgPro lgpro, int i7, int i8, lgPro.lgFileItem[] lgfileitemArr) {
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onHwInFoCbk(lgPro lgpro, lgPro.lgHwInFo lghwinfo) {
        this.f3940b4.f2("v" + ((lghwinfo.FmtVer >> 24) & 255) + "." + ((lghwinfo.FmtVer >> 16) & 255) + "." + ((lghwinfo.FmtVer >> 8) & 255) + "." + (lghwinfo.FmtVer & 255));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPause() {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.MainActivity.onPause():void");
    }

    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (x7) {
            Log.v("MainActivity", "onResume");
        }
        this.W3.s(this);
        Z5();
        this.X0.o0(this);
        this.X0.q0(this.f4060u6);
        this.X0.p0(this.G4);
        F7();
        this.Y3.f(this);
        this.f4053t5.b(this);
        this.f4046s4 = this.f3940b4.v();
        b8(t3.c.SYS_PARAM_GET, -1);
        a8();
        W7();
        if (HyApplication.f3367l) {
            if (this.mPro == null) {
                this.mPro = lxSigPro.getLogicInstance();
            }
            LgVideoView lgVideoView = new LgVideoView(this);
            this.f3963e6 = lgVideoView;
            this.f5908j.addView(lgVideoView);
            this.mPro.SetDevId();
            lgPro lgpro = this.mPro;
            lgpro.Interface = this;
            if (lgpro.CntState() == 5) {
                this.mPro.StPlay(-1);
            } else {
                this.mPro.Connect("172.16.11.1");
            }
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Bundle bundle2 = this.K3;
        if (bundle2 != null) {
            bundle = bundle2;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onSrlDataCbk(lgPro lgpro, byte[] bArr) {
        this.decodeDataUtil.c(bArr, bArr.length);
    }

    @Override // com.lgProLib.lgPro.Callback
    public void onStreamCbk(lgPro lgpro, lgPro.lgFrameInFo lgframeinfo) {
        LgVideoView lgVideoView;
        if (lgpro == null || lgframeinfo == null || this.f3963e6 == null) {
            return;
        }
        if (!this.E4) {
            this.E4 = true;
        }
        Log.d("onstreamcbk", "回传数据流" + lgframeinfo.toString());
        int i7 = lgframeinfo.FrameType;
        if (i7 == 0) {
            this.f3963e6.feedH264(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H, lgframeinfo.Pts);
            return;
        }
        if (i7 == 1) {
            LgVideoView lgVideoView2 = this.f3963e6;
            byte[] bArr = lgframeinfo.FrameBuf;
            lgVideoView2.feedJPEG(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } else if (i7 == 2) {
            this.f3963e6.feedYUV420(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H);
        } else {
            if (i7 != 3 || (lgVideoView = this.f3963e6) == null) {
                return;
            }
            lgVideoView.feedH265(lgframeinfo.FrameBuf, lgframeinfo.W, lgframeinfo.H, lgframeinfo.Pts);
        }
    }

    @Override // com.hy.syma.arBase.ARApplication, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z8) {
        super.onWindowFocusChanged(z8);
        if (x7) {
            Log.v("MainActivity", "onWindowFocusChanged:" + z8);
        }
    }

    @Override // com.hy.syma.mv.i
    public void p(com.hy.syma.model.l lVar) {
        this.P5 = lVar;
        this.f4005l5.dismiss();
        if (lVar != null) {
            this.f4008m2.setText(lVar.e());
            this.f4056u2.setImageResource(R$drawable.mv_music_delect);
        }
    }

    @Override // e3.b
    public void r(b3.a aVar) {
        if (isDestroyed()) {
            return;
        }
        this.f3979h3.setEnabled(true);
        this.f3979h3.setText(R.string.rid);
        t4.d0.h(getApplicationContext(), getString(R.string.conn_success), 0);
    }

    public void r8(int[] iArr) {
        MainVerticalSeekBar mainVerticalSeekBar = this.Q2;
        mainVerticalSeekBar.setProgress(mainVerticalSeekBar.getMax() - (iArr[1] / 100));
    }

    @Override // j4.c
    public void t(int i7) {
        if (x7) {
            Log.d("MainActivity", "onRecordFromJni：" + i7);
        }
    }

    public void t8(int i7, int i8) {
        String str;
        String str2;
        float f7 = (i7 * 1.0f) / 1024.0f;
        if (f7 > 1.0f) {
            str = String.format("%.2f", Float.valueOf(f7)) + "G";
        } else {
            str = i7 + "M";
        }
        float f8 = (i8 * 1.0f) / 1024.0f;
        if (f8 > 1.0f) {
            str2 = String.format("%.2f", Float.valueOf(f8)) + "G";
        } else {
            str2 = i8 + "M";
        }
        if (i7 == 0 && i8 == 0) {
            this.X2.setText(R.string.not_sd);
            this.W2.setImageResource(R$drawable.sdk1);
            return;
        }
        this.X2.setText(str + "/" + str2);
        this.W2.setImageResource(R$drawable.sdk);
    }

    @Override // j4.d
    public void u(boolean z8, boolean z9, int[] iArr) {
        if (O0() != null) {
            O0().q(new a4.e(z8, z9, iArr));
        }
    }

    @Override // r4.d
    public void update(byte[] bArr) {
        if (x7) {
            Log.i("MainActivity", "live555 checkEncData:" + t4.c.b(bArr) + " // " + bArr.length + " " + SDLActivity.isPassEnc());
        }
        if (SDLActivity.isPassEnc() || SDLActivity.checkEncData(bArr, bArr.length) != 0) {
            if (x7) {
                Log.w("MainActivity", " live555 checkEncData:oh that is wrong!!");
            }
            this.f3982h6.sendEmptyMessage(55);
            return;
        }
        h8();
        this.f3982h6.sendEmptyMessage(33);
        if (x7) {
            Log.i("MainActivity", " live555 checkEncData:" + t4.c.b(bArr));
        }
    }

    @Override // j4.b
    public void w(int i7) {
        if (x7) {
            Log.i("MainActivity", "receiveWayPointInfo：" + i7);
        }
        if (this.W3.o().indexOf(Integer.valueOf(i7)) == -1) {
            this.W3.h(i7);
        }
    }

    public void w7() {
        this.W3.J(this.M3);
    }

    @Override // j4.c
    public void x() {
        if (x7) {
            Log.d("MainActivity", "quitMaster");
        }
        Handler handler = this.f3982h6;
        if (handler != null) {
            handler.sendEmptyMessage(58);
        }
    }

    public void x7() {
        com.hy.syma.model.b bVar = this.f3961e4;
        if (bVar != null && bVar.i() != 1001 && this.f3961e4.i() != 1002) {
            this.N3.setFarFly(1);
            this.W3.H(this.N3);
            this.f3982h6.postDelayed(new o0(), 1500L);
        } else {
            this.M3.setGoaway(1);
            w7();
            this.W3.t();
            this.f3982h6.postDelayed(new n0(), 1000L);
        }
    }

    @Override // e3.b
    public void y() {
        if (isDestroyed()) {
            return;
        }
        this.f3979h3.setEnabled(true);
        this.f3979h3.setText(R.string.conn_first2);
        t4.d0.h(getApplicationContext(), getString(R.string.conn_fail), 0);
    }

    @Override // j4.b
    public void z(com.hy.syma.model.d dVar) {
        String str;
        if (this.f3988i6.toString().equals(dVar.toString())) {
            return;
        }
        if (!this.f3988i6.a().equals(dVar.a())) {
            dVar.c(this.f3988i6.a());
        }
        if (!this.f3988i6.b().isEmpty() && !this.f3988i6.b().equals(dVar.b())) {
            dVar.d(this.f3988i6.b());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.a());
        if (dVar.b().isEmpty()) {
            str = "";
        } else {
            str = "(" + dVar.b() + ")";
        }
        sb.append(str);
        G7(292, sb.toString());
    }

    public void z7() {
        com.hy.syma.model.b bVar = this.f3961e4;
        if (bVar == null || bVar.i() == 1001 || this.f3961e4.i() == 1002) {
            this.M3.setFastup(1);
            w7();
            this.f3982h6.postDelayed(new q0(), 1000L);
        } else {
            this.N3.setSkyFly(1);
            this.W3.H(this.N3);
            this.f3982h6.postDelayed(new r0(), 1500L);
        }
    }
}
