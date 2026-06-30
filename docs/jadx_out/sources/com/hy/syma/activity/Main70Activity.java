package com.hy.syma.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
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
import android.os.PowerManager;
import android.text.format.Time;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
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
import androidx.core.view.InputDeviceCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import b4.a;
import com.akexorcist.roundcornerprogressbar.RoundCornerProgressBar;
import com.hy.hs_fly2.R;
import com.hy.syma.HyApplication;
import com.hy.syma.R$drawable;
import com.hy.syma.arBase.ARApplication;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.map.MapBaseActivity;
import com.hy.syma.view.CompassView;
import com.hy.syma.view.HelperGridsView;
import com.hy.syma.view.HomeLayout;
import com.hy.syma.view.ImageLinearLayout;
import com.hy.syma.view.MainVerticalSeekBar;
import com.hy.syma.view.MainVerticalSeekBar2;
import com.hy.syma.view.MarqueeTextView;
import com.hy.syma.view.MyScrollView;
import com.hy.syma.view.RockerControlSuperView;
import com.hy.syma.view.RockerControlView;
import com.hy.syma.view.SensoryLeftView;
import com.hy.syma.view.TrailLayoutView;
import com.pl.wheelview.WheelView;
import d4.b1;
import d4.e0;
import d4.k;
import d4.s0;
import d4.t0;
import d4.w0;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.function.Supplier;
import m4.d;
import okhttp3.internal.http.StatusLine;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlySendBaseInfo;
import org.libsdl.app.FlySendCircleInfo;
import org.libsdl.app.FlySendControl;
import org.libsdl.app.FlySendGPSInfo;
import org.libsdl.app.FlySendInfo;
import org.libsdl.app.FlySendWayPointInfo;
import org.libsdl.app.SDLActivity;
import org.libsdl.app.SDLMain;
import org.libsdl.app.SDLSurface;
import u3.a;

/* JADX INFO: loaded from: classes.dex */
public class Main70Activity extends ARApplication implements g3.a, r4.d, j4.a, j4.f, j4.b, j4.c, j4.d, TrailLayoutView.i, com.hy.syma.mv.i {
    private static boolean V8 = true;
    private static MediaCodec W8 = null;
    private static long X8 = 0;
    public static int Y8 = 4;
    public static boolean Z8 = false;
    private ImageView A1;
    private TextView A2;
    private ConstraintLayout A3;
    private FlySendGPSInfo A4;
    private int A6;
    private View A7;
    private View A8;
    private ImageView B1;
    private TextView B2;
    private TextView B3;
    private FlySendBaseInfo B4;
    private int B6;
    private View B7;
    private View B8;
    private TextView C1;
    private TextView C2;
    private WheelView C3;
    private FlySendCircleInfo C4;
    private int C6;
    private View C7;
    private View C8;
    private TextView D1;
    private TextView D2;
    private ImageView D3;
    private FlySendWayPointInfo D4;
    private int D6;
    private View D7;
    private View D8;
    private TextView E1;
    private ImageView E2;
    private ImageView E3;
    private FlyReceiveInfo E4;
    private View E7;
    private View E8;
    private TextView F1;
    private ImageView F2;
    private ImageView F3;
    private FlyReceiveInfo2 F4;
    private z3.b F6;
    private View F7;
    private View F8;
    private TextView G1;
    private TextView G2;
    private ImageLinearLayout G3;
    private FlyReceiveGPSInfo G4;
    private v3.a G5;
    private com.hy.syma.model.l G6;
    private View G7;
    private View G8;
    private TextView H1;
    private TextView H2;
    private ImageLinearLayout H3;
    private FlyReceiveBaseInfo H4;
    private d4.w0 H5;
    private boolean H6;
    private View H7;
    private View H8;
    private TextView I1;
    private ImageView I2;
    private ConstraintLayout I3;
    private b4.a I4;
    private String I5;
    private View I7;
    private View I8;
    private TextView J1;
    private RoundCornerProgressBar J2;
    private HelperGridsView J3;
    private r4.c J4;
    private PowerManager.WakeLock J6;
    private View J7;
    private View J8;
    d4.e0 K0;
    private TextView K1;
    private TextView K2;
    private ConstraintLayout K3;
    private e1 K4;
    private float K5;
    private byte[] K6;
    private View K7;
    private View K8;
    private TextView L1;
    private View L2;
    private TextView L3;
    private v3.b L5;
    private byte[] L6;
    private View L7;
    private View L8;
    private m4.d M0;
    private TextView M1;
    private View M2;
    private TextView M3;
    private g4.a M5;
    private SensorManager M6;
    private View M7;
    private View M8;
    private d.b N0;
    private TextView N1;
    private TextView N2;
    private TextView N3;
    private SettingHelper N4;
    private String N5;
    private boolean N6;
    private View N7;
    private View N8;
    private ConstraintLayout O1;
    private RockerControlSuperView O2;
    private TextView O3;
    private com.hy.syma.model.b O4;
    private long O5;
    private View O6;
    private View O7;
    private View O8;
    private TextView P1;
    private TextView P2;
    private TextView P3;
    private long P5;
    private u3.a P6;
    private View P7;
    private View P8;
    private ConstraintLayout Q1;
    private ImageView Q2;
    private TextView Q3;
    private int[] Q4;
    private float Q5;
    private View Q7;
    private View Q8;
    private ConstraintLayout R1;
    private ImageView R2;
    private TextView R3;
    private d4.b1 R4;
    private float R5;
    private View R7;
    private View R8;
    private ConstraintLayout S1;
    private ImageView S2;
    private LinearLayout S3;
    private float S5;
    private View S7;
    private View S8;
    private ImageView T1;
    private Guideline T2;
    private ImageView T3;
    private int T5;
    private View T7;
    private View T8;
    private ImageView U1;
    private ImageView U2;
    private ImageView U3;
    private int U5;
    d4.b1 U6;
    private View U7;
    private View U8;
    private ImageView V1;
    private TextView V2;
    private ConstraintLayout V3;
    private boolean V4;
    d4.b1 V6;
    private View V7;
    d4.b1 W0;
    private TextView W1;
    private TextView W2;
    private MainVerticalSeekBar2 W3;
    private View W7;
    private TextView X1;
    private SeekBar X2;
    private com.hy.syma.mv.e X5;
    private View X7;
    private ImageView Y0;
    private TextView Y1;
    private TextView Y2;
    private m4.b Y3;
    private View Y7;
    private ImageView Z0;
    private ImageView Z1;
    private TextView Z2;
    private y3.c Z4;
    private View Z7;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private ImageLinearLayout f3663a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private MarqueeTextView f3664a2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private RecyclerView f3665a3;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    private w3.a f3666a4;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private int f3667a5;
    private View a8;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ImageView f3670b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private ImageView f3671b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private RecyclerView f3672b3;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    private Thread f3673b4;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private int f3674b5;

    /* JADX INFO: renamed from: b6, reason: collision with root package name */
    private com.hy.syma.helper.g f3675b6;
    private View b8;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private ConstraintLayout f3677c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private ImageLinearLayout f3678c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private ImageView f3679c3;

    /* JADX INFO: renamed from: c7, reason: collision with root package name */
    private com.hy.syma.usb.a f3683c7;
    private View c8;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private CompassView f3684d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private Button f3685d2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private ImageView f3686d3;

    /* JADX INFO: renamed from: d7, reason: collision with root package name */
    protected boolean f3690d7;
    private View d8;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private ImageView f3691e1;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private ImageView f3692e2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private ImageView f3693e3;

    /* JADX INFO: renamed from: e7, reason: collision with root package name */
    private int f3697e7;
    private View e8;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private ConstraintLayout f3698f1;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private TextView f3699f2;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private ImageView f3700f3;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    private d4.b1 f3701f4;

    /* JADX INFO: renamed from: f6, reason: collision with root package name */
    private com.hy.syma.mv.h f3703f6;
    private View f8;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private MyScrollView f3704g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private ImageView f3705g2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private ImageLinearLayout f3706g3;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    d4.k f3707g4;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    private int f3708g5;

    /* JADX INFO: renamed from: g6, reason: collision with root package name */
    private d4.t0 f3709g6;
    private Bundle g7;
    private View g8;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private LinearLayout f3710h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private ImageLinearLayout f3711h2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private TextView f3712h3;

    /* JADX INFO: renamed from: h6, reason: collision with root package name */
    private int f3715h6;
    private View h8;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private ConstraintLayout f3716i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private ImageView f3717i2;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private TextView f3718i3;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    private s4.a f3719i4;
    private View i8;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private MainVerticalSeekBar f3722j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private ImageView f3723j2;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private TextView f3724j3;
    private View j8;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private ImageView f3728k1;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private ImageView f3729k2;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private TextView f3730k3;
    private View k8;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private ImageView f3734l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private ImageLinearLayout f3735l2;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private TextView f3736l3;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    private String f3737l4;
    private d1 l7;
    private View l8;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private ImageView f3740m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private RockerControlView f3741m2;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private TextView f3742m3;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    private PackageInfo f3744m5;
    private View m8;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private ImageView f3746n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private RockerControlView f3747n2;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private ConstraintLayout f3748n3;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    private String f3750n5;
    private View n8;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private TextView f3752o1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private ImageView f3753o2;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private ImageView f3754o3;
    private View o8;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private TextView f3758p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private TextView f3759p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private ImageView f3760p3;

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    private x3.b f3763p6;
    private View p8;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private ImageView f3764q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private ImageView f3765q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private ConstraintLayout f3766q3;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    private u3.f f3768q5;

    /* JADX INFO: renamed from: q6, reason: collision with root package name */
    private ByteBuffer f3769q6;
    private View q8;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private ImageView f3770r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private TextView f3771r2;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private RoundCornerProgressBar f3772r3;

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    private u3.e f3774r5;

    /* JADX INFO: renamed from: r6, reason: collision with root package name */
    private com.hy.syma.helper.h f3775r6;
    private View r8;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private ConstraintLayout f3776s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private ImageView f3777s2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private SensoryLeftView f3778s3;

    /* JADX INFO: renamed from: s6, reason: collision with root package name */
    private com.hy.syma.helper.h f3781s6;
    private View s8;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private ImageView f3782t1;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private ImageView f3783t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private RecyclerView f3784t3;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int f3785t4;
    private View t8;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private HomeLayout f3788u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private TextView f3789u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private ConstraintLayout f3790u3;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private WifiInfo f3791u4;
    private Handler u7;
    private View u8;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private ConstraintLayout f3794v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private TextView f3795v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private ImageLinearLayout f3796v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private t4.a f3797v4;
    List v7;
    private View v8;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private ConstraintLayout f3801w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private TextView f3802w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private ImageLinearLayout f3803w3;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private Bundle f3804w4;
    private View w8;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private ConstraintLayout f3808x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private ImageLinearLayout f3809x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private ImageView f3810x3;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private com.hy.syma.helper.k f3811x4;
    private View x7;
    private View x8;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private ConstraintLayout f3815y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private ImageLinearLayout f3816y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    private ImageView f3817y3;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private FlySendInfo f3818y4;
    private View y7;
    private View y8;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private ConstraintLayout f3822z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private TextView f3823z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private ImageView f3824z3;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private FlySendControl f3825z4;
    private View z7;
    private View z8;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f3800w0 = 100;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f3807x0 = 10;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f3814y0 = 100;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f3821z0 = 350;
    private int A0 = 100;
    private int B0 = 100;
    private int C0 = 10;
    private int D0 = 50;
    private int E0 = 10;
    private int F0 = -1;
    private int G0 = 0;
    private int H0 = 5;
    private int I0 = 5;
    private int J0 = 0;
    private final int L0 = 4;
    DecimalFormat O0 = new DecimalFormat("0.00");
    private final int P0 = 1;
    private final int Q0 = 2;
    private final int R0 = 3;
    private final int S0 = 4;
    private final int T0 = 5;
    private final int U0 = 6;
    private final int V0 = 7;
    private boolean X0 = false;
    private n4.d X3 = new n4.d();
    private boolean Z3 = false;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    String f3680c4 = "2K,30fps";

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    String f3687d4 = "2K_V,30fps";

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    String f3694e4 = "4K,30fps";

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    private SDLSurface f3713h4 = null;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    private boolean f3725j4 = true;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    private boolean f3731k4 = false;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private boolean f3743m4 = false;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private boolean f3749n4 = false;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    private boolean f3755o4 = false;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private boolean f3761p4 = false;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private boolean f3767q4 = false;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private boolean f3773r4 = true;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private int f3779s4 = 0;
    boolean L4 = false;
    private int M4 = 0;
    private boolean P4 = false;
    private boolean S4 = false;
    private int T4 = 0;
    private boolean U4 = false;
    private boolean W4 = false;
    private boolean X4 = false;
    private boolean Y4 = false;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    private int f3681c5 = 0;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    private boolean f3688d5 = false;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    private int f3695e5 = 78;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    private int f3702f5 = 0;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    private boolean f3714h5 = false;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    private boolean f3720i5 = false;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    private boolean f3726j5 = false;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    private int f3732k5 = 0;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    private int f3738l5 = 0;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    private int f3756o5 = 0;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    private int f3762p5 = 2;

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    private boolean f3780s5 = false;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    private volatile boolean f3786t5 = false;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    private boolean f3792u5 = false;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    private long f3798v5 = 0;

    /* JADX INFO: renamed from: w5, reason: collision with root package name */
    private long f3805w5 = 0;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    private boolean f3812x5 = false;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    private boolean f3819y5 = false;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    private int f3826z5 = 0;
    private boolean A5 = true;
    private boolean B5 = false;
    private boolean C5 = false;
    private boolean D5 = false;
    private boolean E5 = false;
    private boolean F5 = false;
    private float J5 = 0.0f;
    private boolean V5 = false;
    private int W5 = 0;
    private boolean Y5 = false;
    private boolean Z5 = true;

    /* JADX INFO: renamed from: a6, reason: collision with root package name */
    private boolean f3668a6 = false;

    /* JADX INFO: renamed from: c6, reason: collision with root package name */
    private int f3682c6 = 0;

    /* JADX INFO: renamed from: d6, reason: collision with root package name */
    private int f3689d6 = 0;

    /* JADX INFO: renamed from: e6, reason: collision with root package name */
    private int f3696e6 = 0;

    /* JADX INFO: renamed from: i6, reason: collision with root package name */
    private int f3721i6 = 0;

    /* JADX INFO: renamed from: j6, reason: collision with root package name */
    private int f3727j6 = 0;

    /* JADX INFO: renamed from: k6, reason: collision with root package name */
    private int f3733k6 = -1;

    /* JADX INFO: renamed from: l6, reason: collision with root package name */
    private boolean f3739l6 = false;

    /* JADX INFO: renamed from: m6, reason: collision with root package name */
    private boolean f3745m6 = false;

    /* JADX INFO: renamed from: n6, reason: collision with root package name */
    private boolean f3751n6 = false;

    /* JADX INFO: renamed from: o6, reason: collision with root package name */
    private boolean f3757o6 = false;

    /* JADX INFO: renamed from: t6, reason: collision with root package name */
    private long f3787t6 = 0;

    /* JADX INFO: renamed from: u6, reason: collision with root package name */
    private String f3793u6 = "";

    /* JADX INFO: renamed from: v6, reason: collision with root package name */
    private long f3799v6 = 0;

    /* JADX INFO: renamed from: w6, reason: collision with root package name */
    private long f3806w6 = 0;

    /* JADX INFO: renamed from: x6, reason: collision with root package name */
    private long f3813x6 = 0;

    /* JADX INFO: renamed from: y6, reason: collision with root package name */
    private long f3820y6 = 0;

    /* JADX INFO: renamed from: z6, reason: collision with root package name */
    private long f3827z6 = 0;
    private boolean E6 = false;
    private SDLMain I6 = null;
    public float Q6 = 0.0f;
    public boolean R6 = false;
    public boolean S6 = false;
    private Timer T6 = new Timer();
    public boolean W6 = false;
    public boolean X6 = false;
    private ArrayList Y6 = new ArrayList();
    private int Z6 = -1;

    /* JADX INFO: renamed from: a7, reason: collision with root package name */
    private int f3669a7 = 0;

    /* JADX INFO: renamed from: b7, reason: collision with root package name */
    private int f3676b7 = 25;
    private View.OnTouchListener f7 = new g();
    private ArrayList h7 = new ArrayList();
    private int i7 = 0;
    private Handler j7 = new p();
    private boolean k7 = false;
    private com.hy.syma.model.d m7 = new com.hy.syma.model.d();
    private boolean n7 = false;
    private OutputStream o7 = null;
    private String p7 = "";
    public BroadcastReceiver q7 = new o0();
    private float[] r7 = new float[3];
    private float[] s7 = new float[3];
    private SensorEventListener t7 = new p0();
    int w7 = 0;

    class a implements View.OnLongClickListener {
        a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (Main70Activity.this.S3 == null) {
                return true;
            }
            if (Main70Activity.this.S3.getVisibility() != 0) {
                Main70Activity.this.S3.setVisibility(0);
                return true;
            }
            Main70Activity.this.S3.setVisibility(4);
            return true;
        }
    }

    class a0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r4.c f3829a;

        a0(r4.c cVar) {
            this.f3829a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3829a.g(t4.m.i(1, ""));
        }
    }

    class a1 implements View.OnLongClickListener {
        a1() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            Main70Activity.this.da(t3.c.CMD_RK_CPU_TEMP_REPORT, 0);
            return false;
        }
    }

    class b implements u3.c {
        b() {
        }

        @Override // u3.c
        public void a(int i7, float f7, float f8) {
            Log.i("Main70Activity", "onMoveChange y:" + f8);
            if (i7 == 1) {
                Main70Activity.this.f3818y4.setPTZ_V(0);
            } else {
                Main70Activity.this.f3818y4.setPTZ_V(f8 > 128.0f ? 2 : 1);
            }
            Main70Activity.this.i9();
        }
    }

    class b0 implements d.b {
        b0() {
        }

        @Override // m4.d.b
        public void a(n4.d dVar) {
            Main70Activity.this.j7.obtainMessage(272, 0, 0, dVar).sendToTarget();
        }

        @Override // m4.d.b
        public void b(m4.b bVar) {
            Main70Activity.this.j7.obtainMessage(274, bVar).sendToTarget();
        }

        @Override // m4.d.b
        public void c(String str) {
        }

        @Override // m4.d.b
        public void d(boolean z7) {
            if (Main70Activity.this.j7 != null) {
                Log.d("Main70Activity", "updateRemoteIdState: isUnLockTakeOffTag " + z7);
            }
        }

        @Override // m4.d.b
        public void e(byte[] bArr) {
            Main70Activity.this.j7.obtainMessage(273, 0, 0, bArr).sendToTarget();
        }
    }

    class b1 implements View.OnTouchListener {
        b1() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                Main70Activity.this.l9(100);
            } else if (motionEvent.getAction() == 1) {
                Main70Activity.this.l9(50);
            }
            return true;
        }
    }

    class c implements b1.a {
        c() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                Main70Activity.this.ya();
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class c0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f3835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3836b;

        c0(t3.c cVar, int i7) {
            this.f3835a = cVar;
            this.f3836b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.J4.g(t4.m.b(this.f3835a, this.f3836b));
        }
    }

    class c1 implements View.OnTouchListener {
        c1() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                Main70Activity.this.l9(0);
            } else if (motionEvent.getAction() == 1) {
                Main70Activity.this.l9(50);
            }
            return true;
        }
    }

    class d implements b1.a {
        d() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                Main70Activity.this.n9();
                Main70Activity.this.O9(R.string.get_away, false);
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class d0 implements Runnable {
        d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time();
            time.setToNow();
            Main70Activity.this.J4.g(t4.m.c(t3.c.DATE_TIME_SET, time.year, time.month + 1, time.monthDay, time.hour, time.minute, time.second));
        }
    }

    private class d1 extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f3841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3843c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3845e = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f3844d = new Object();

        public d1() {
        }

        public void a(int i7, int i8, int[] iArr) {
            this.f3841a = iArr;
            this.f3842b = i7;
            this.f3843c = i8;
            synchronized (this.f3844d) {
                this.f3844d.notify();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00e8, code lost:
        
            if (r14.f3846f.O4.h() == 6) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00f5, code lost:
        
            if (r14.f3846f.O4.h() == 7) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0103, code lost:
        
            if (r14.f3846f.O4.h() == 9) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0105, code lost:
        
            r0 = r14.f3846f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0109, code lost:
        
            if (r0.f3690d7 != false) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x010b, code lost:
        
            r0.d7(r8 + "/" + r2, 2048, 1080);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x012a, code lost:
        
            t4.q.b(r14.f3846f.getApplicationContext(), r8 + r2);
            r14.f3846f.N4.x1(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x014b, code lost:
        
            r0 = true;
         */
        /* JADX WARN: Removed duplicated region for block: B:50:0x018c  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01a4  */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instruction units count: 666
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.Main70Activity.d1.run():void");
        }
    }

    class e implements b1.a {
        e() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                Main70Activity.this.p9();
                Main70Activity.this.O9(R.string.cross_sky, false);
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class e0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3849b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3850c;

        e0(int i7, int i8, int i9) {
            this.f3848a = i7;
            this.f3849b = i8;
            this.f3850c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.J4.g(t4.m.n(t3.c.CMD_MAINCAMERA_PIXEL_FPS_SET, this.f3848a, this.f3849b, this.f3850c));
        }
    }

    private class e1 extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f3853b;

        public e1() {
            byte[] bArr = new byte[17];
            this.f3853b = bArr;
            this.f3853b = SDLActivity.getEncData(bArr, bArr.length);
            if (Main70Activity.V8) {
                Log.i("Main70Activity", "live555 TcpInitThread dst getEncData:" + t4.c.b(this.f3853b));
            }
        }

        public boolean a() {
            return this.f3852a;
        }

        public void b(boolean z7) {
            this.f3852a = z7;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            if (Main70Activity.V8) {
                Log.i("Main70Activity", "TcpInitThread；");
            }
            while (!this.f3852a) {
                if (Main70Activity.this.J4.b()) {
                    if (SDLActivity.isPassEnc()) {
                        if (Main70Activity.V8) {
                            Log.i("Main70Activity", "outputBufferIndex TcpInitThread live555 followMode；MSG_TCP_CONNECTED");
                        }
                        Main70Activity.this.j7.sendEmptyMessage(33);
                        this.f3852a = true;
                        return;
                    }
                    Main70Activity.this.J4.h(this.f3853b);
                }
                try {
                    Thread.sleep(800L);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }
    }

    class f implements b1.a {
        f() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                Main70Activity.this.q9();
                Main70Activity.this.O9(R.string.spiral, false);
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class f0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3856a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3857b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3858c;

        f0(int i7, int i8, int i9) {
            this.f3856a = i7;
            this.f3857b = i8;
            this.f3858c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.J4.g(t4.m.m(this.f3856a, this.f3857b, this.f3858c));
        }
    }

    class g implements View.OnTouchListener {
        g() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (Main70Activity.V8) {
                Log.d("Main70Activity", "homeOnTouchLister；" + motionEvent.getAction());
            }
            if (motionEvent.getAction() == 1) {
                Main70Activity.this.ua();
                Main70Activity.this.na();
            }
            return true;
        }
    }

    class g0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f3861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3863c;

        g0(t3.c cVar, String str, int i7) {
            this.f3861a = cVar;
            this.f3862b = str;
            this.f3863c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.J4.g(t4.m.k(this.f3861a, this.f3862b, this.f3863c));
        }
    }

    class h implements b1.a {
        h() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                Main70Activity.this.ga(t3.c.FORMAT, 0);
                Main70Activity.this.S9(SDLActivity.getContext().getResources().getString(R.string.tf_format_in));
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
            Main70Activity.this.f3701f4 = null;
        }
    }

    class h0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f3866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3868c;

        h0(t3.c cVar, int i7, int i8) {
            this.f3866a = cVar;
            this.f3867b = i7;
            this.f3868c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.J4.g(t4.m.j(this.f3866a, this.f3867b, this.f3868c));
        }
    }

    class i implements b1.a {
        i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            Main70Activity.this.M0.l(0);
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                Main70Activity.this.M0.l(2);
                Main70Activity.this.j7.postDelayed(new Runnable() { // from class: com.hy.syma.activity.q4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5229a.c();
                    }
                }, 1000L);
                t4.d0.e(Main70Activity.this, R.string.ble_model);
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class i0 implements t0.b {
        i0() {
        }

        @Override // d4.t0.b
        public void a(ArrayList arrayList, boolean z7) {
            Main70Activity.this.j7.sendMessage(Main70Activity.this.j7.obtainMessage(86, 0, 0, arrayList));
        }
    }

    class j implements b1.a {

        class a implements a.h {
            a() {
            }

            @Override // b4.a.h
            public void a() {
                if (Main70Activity.this.j7.hasMessages(68)) {
                    Main70Activity.this.j7.removeMessages(68);
                }
                Main70Activity.this.j7.sendEmptyMessage(69);
            }
        }

        j() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                Main70Activity.this.I4.C(new a());
                Main70Activity.this.I4.z(Main70Activity.this.n0(), Main70Activity.this.G4.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
                Main70Activity.this.B5 = true;
                t4.d0.e(Main70Activity.this, R.string.sending);
                if (Main70Activity.this.j7.hasMessages(68)) {
                    Main70Activity.this.j7.removeMessages(68);
                }
                Main70Activity.this.j7.sendEmptyMessageDelayed(68, 10000L);
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class j0 implements Runnable {
        j0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.za();
        }
    }

    class k implements b1.a {
        k() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                Main70Activity.this.soundPoolHelper.A();
                Main70Activity.this.O9(R.string.start_surround, false);
                Main70Activity.this.C4.setCircleGpsLat(Main70Activity.this.G4.getAirplaneLat());
                Main70Activity.this.C4.setCircleGpsLon(Main70Activity.this.G4.getAirplaneLon());
                Main70Activity.this.C4.setCircleSpeed(Main70Activity.this.A5 ? Main70Activity.this.H0 * (-10) : Main70Activity.this.H0 * 10);
                Main70Activity.this.C4.setCircleAltitude(Main70Activity.this.G0 * 10);
                Main70Activity.this.C4.setCircleRadius(Main70Activity.this.I0 * 10);
                Main70Activity.this.C4.setCircleNumber(Main70Activity.this.J0);
                Main70Activity.this.I4.v(Main70Activity.this.C4);
                t4.d0.e(Main70Activity.this, R.string.sending);
                if (Main70Activity.this.f3808x1.getVisibility() == 0) {
                    Main70Activity.this.o9(2);
                }
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class k0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3876a;

        k0(String str) {
            this.f3876a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f3876a.equals(Main70Activity.this.f3680c4)) {
                Main70Activity.this.G3.setSelected(true);
                Main70Activity.this.f3803w3.setSelected(false);
            } else {
                if (!this.f3876a.equals(Main70Activity.this.f3687d4)) {
                    Main70Activity.this.f3694e4 = this.f3876a;
                }
                Main70Activity.this.G3.setSelected(false);
            }
        }
    }

    class l implements w0.b {
        l() {
        }

        @Override // d4.w0.b
        public void a() {
            Main70Activity.this.x();
            Main70Activity.this.f3818y4.setAutoTakeoff(1);
            Main70Activity.this.i9();
            Main70Activity.this.j7.sendEmptyMessageDelayed(4, 1000L);
            Main70Activity.this.ma();
            Main70Activity main70Activity = Main70Activity.this;
            main70Activity.W.s(main70Activity.Q, main70Activity.R, main70Activity.l0(), Main70Activity.this.m0(), Main70Activity.this.J);
        }
    }

    class l0 implements Runnable {
        l0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity main70Activity = Main70Activity.this;
            main70Activity.U6(main70Activity.f3715h6, Main70Activity.this.f3721i6);
        }
    }

    class m implements w0.b {
        m() {
        }

        @Override // d4.w0.b
        public void a() {
            Main70Activity.this.f3818y4.setGpsMode(1);
            Main70Activity.this.i9();
            Main70Activity.this.j7.sendEmptyMessageDelayed(65, 500L);
            Main70Activity.this.j7.sendEmptyMessageDelayed(74, 600L);
            Main70Activity.this.j7.sendEmptyMessageDelayed(71, 1600L);
        }
    }

    class m0 implements e0.e {
        m0() {
        }

        @Override // d4.e0.e
        public boolean a(int i7, int i8) {
            if (!Main70Activity.this.J4.b()) {
                t4.d0.e(SDLActivity.getContext(), R.string.connect_device);
                return false;
            }
            if (Main70Activity.this.E4.getArmed() == 2) {
                t4.d0.e(SDLActivity.getContext(), R.string.flying_cant);
                return false;
            }
            t4.y.c(Main70Activity.this.J4, t3.c.CMD_CHANNEL_SET, "channel", i8);
            Main70Activity.this.S9(SDLActivity.getContext().getResources().getString(R.string.set_channel_ing));
            Main70Activity.this.j7.sendEmptyMessageDelayed(StatusLine.HTTP_PERM_REDIRECT, 5000L);
            return true;
        }
    }

    class n implements b1.a {
        n() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) throws Throwable {
            if (i7 == R.id.submit_tv) {
                if (Main70Activity.this.f3780s5) {
                    t4.d0.e(Main70Activity.this, R.string.open_vison_follow_tips);
                } else {
                    if (!Main70Activity.this.f3809x2.isSelected()) {
                        Main70Activity.this.f3809x2.setSelected(true);
                        Main70Activity.this.F5 = true;
                        Main70Activity.this.f3818y4.setCtrlPanel(1);
                        Main70Activity.this.i9();
                        if (Main70Activity.this.f3767q4) {
                            Main70Activity.this.ta();
                        }
                    }
                    Main70Activity main70Activity = Main70Activity.this;
                    t4.z.a(main70Activity, main70Activity.f3750n5, "开启主人模式");
                    Main70Activity.Y8 = 7;
                    Main70Activity main70Activity2 = Main70Activity.this;
                    main70Activity2.b7(main70Activity2.M4, Main70Activity.Y8, Main70Activity.this.F5);
                    Main70Activity.this.H9(Main70Activity.Y8);
                    Main70Activity.this.L9(true);
                    Main70Activity.this.C0();
                    if (Main70Activity.this.j7.hasMessages(34)) {
                        Main70Activity.this.j7.removeMessages(34);
                        Main70Activity.this.f3777s2.setVisibility(4);
                    }
                    Main70Activity.this.o9(5);
                    Main70Activity.this.f3664a2.setText(Main70Activity.this.getResources().getString(R.string.master_track_roll_tips));
                    Main70Activity.this.f3664a2.g();
                }
            }
            com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class n0 implements s0.x {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Main70Activity.this.f3818y4.setMagCor(0);
                b4.a.n().J(Main70Activity.this.f3818y4);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Main70Activity.this.f3818y4.setLevelCor(0);
                b4.a.n().J(Main70Activity.this.f3818y4);
            }
        }

        n0() {
        }

        @Override // d4.s0.x
        public boolean a() {
            Main70Activity.this.K0.e();
            Main70Activity.this.B0();
            Main70Activity.this.D9(4);
            Main70Activity.this.f3748n3.setVisibility(0);
            Main70Activity.this.Q1.setVisibility(4);
            Main70Activity.this.d0();
            Main70Activity.this.I9(1);
            return false;
        }

        @Override // d4.s0.x
        public boolean b() {
            Main70Activity.this.K0.e();
            Main70Activity.this.f3818y4.setMagCor(1);
            b4.a.n().J(Main70Activity.this.f3818y4);
            new Handler().postDelayed(new a(), 1000L);
            return true;
        }

        @Override // d4.s0.x
        public boolean c(int i7, String str) {
            if (!Main70Activity.this.z7()) {
                t4.d0.e(Main70Activity.this, R.string.connect_device);
                return false;
            }
            if (Main70Activity.this.f3731k4) {
                t4.d0.e(Main70Activity.this, R.string.switch_record_tips);
                return false;
            }
            Main70Activity.this.i7 = i7;
            Main70Activity.this.W6(str);
            return true;
        }

        @Override // d4.s0.x
        public void d() {
            Main70Activity.this.za();
        }

        @Override // d4.s0.x
        public boolean e() {
            Main70Activity.this.K0.e();
            Main70Activity.this.f3818y4.setLevelCor(1);
            b4.a.n().J(Main70Activity.this.f3818y4);
            new Handler().postDelayed(new b(), 1000L);
            return true;
        }

        @Override // d4.s0.x
        public boolean f(int i7, String str) {
            if (!Main70Activity.this.z7()) {
                t4.d0.e(Main70Activity.this, R.string.connect_device);
                return false;
            }
            if (Main70Activity.this.f3731k4) {
                t4.d0.e(Main70Activity.this, R.string.switch_record_tips);
                return false;
            }
            if (i7 == 0) {
                Main70Activity.this.ba(1280, 720, 25);
                Main70Activity.this.f3676b7 = 25;
            } else if (i7 == 1) {
                Main70Activity.this.ba(1280, 720, 30);
                Main70Activity.this.f3676b7 = 30;
            } else if (i7 == 2) {
                Main70Activity.this.ba(1280, 720, 40);
                Main70Activity.this.f3676b7 = 40;
            } else if (i7 == 3) {
                Main70Activity.this.ba(2048, 1080, 25);
                Main70Activity.this.f3676b7 = 25;
            }
            Main70Activity.this.Z6 = i7;
            Main70Activity.this.za();
            return true;
        }
    }

    class o implements b1.a {
        o() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) throws Throwable {
            if (i7 == R.id.submit_tv) {
                if (Main70Activity.this.f3780s5) {
                    t4.d0.e(Main70Activity.this, R.string.open_vison_follow_tips);
                } else {
                    if (!Main70Activity.this.f3809x2.isSelected()) {
                        Main70Activity.this.f3809x2.setSelected(true);
                        Main70Activity.this.F5 = true;
                        Main70Activity.this.f3818y4.setCtrlPanel(1);
                        Main70Activity.this.i9();
                        if (Main70Activity.this.f3767q4) {
                            Main70Activity.this.ta();
                        }
                    }
                    Main70Activity main70Activity = Main70Activity.this;
                    t4.z.a(main70Activity, main70Activity.f3750n5, "开启手掌控制模式");
                    Main70Activity.Y8 = 5;
                    com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
                    iVar.k(iVar.f5837c);
                    Main70Activity main70Activity2 = Main70Activity.this;
                    main70Activity2.b7(main70Activity2.M4, Main70Activity.Y8, Main70Activity.this.F5);
                    Main70Activity.this.H9(Main70Activity.Y8);
                    if (Main70Activity.this.j7.hasMessages(34)) {
                        Main70Activity.this.j7.removeMessages(34);
                        Main70Activity.this.f3777s2.setVisibility(4);
                    }
                    Main70Activity.this.C0();
                    Main70Activity.this.o9(5);
                    Main70Activity.this.f3664a2.setText(Main70Activity.this.getResources().getString(R.string.palm_track_roll_tips));
                    Main70Activity.this.f3664a2.g();
                }
            }
            com.hy.syma.helper.i iVar2 = Main70Activity.this.soundPoolHelper;
            iVar2.k(iVar2.f5837c);
            b1Var.dismiss();
        }
    }

    class o0 extends BroadcastReceiver {
        o0() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Main70Activity.this.Da();
        }
    }

    class p extends Handler {

        class a implements b1.a {
            a() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) throws Throwable {
                if (i7 != R.id.calibrate_btn) {
                    if (i7 != R.id.cancel_btn) {
                        return;
                    }
                    com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
                    iVar.k(iVar.f5837c);
                    b1Var.dismiss();
                    return;
                }
                Main70Activity main70Activity = Main70Activity.this;
                t4.z.a(main70Activity, main70Activity.f3750n5, "水平校准");
                Main70Activity.this.f3818y4.setLevelCor(1);
                Main70Activity.this.i9();
                Main70Activity.this.j7.sendEmptyMessageDelayed(16, 1000L);
                com.hy.syma.helper.i iVar2 = Main70Activity.this.soundPoolHelper;
                iVar2.k(iVar2.f5837c);
                b1Var.b(R.id.calibrate_btn).setEnabled(false);
            }
        }

        class b implements b1.a {
            b() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.cancel_tv) {
                    t4.d0.e(Main70Activity.this, R.string.tf_format_cancel);
                } else if (i7 == R.id.submit_tv) {
                    Main70Activity.this.ga(t3.c.FORMAT, 0);
                    Main70Activity.this.S9(SDLActivity.getContext().getResources().getString(R.string.tf_format_in));
                }
                com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
                Main70Activity.this.f3701f4 = null;
            }
        }

        class c implements b1.a {
            c() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.cancel_tv) {
                    Main70Activity.this.I4.i();
                    Main70Activity.this.S4 = true;
                } else if (i7 == R.id.submit_tv) {
                    Main70Activity.this.S4 = true;
                    Main70Activity.this.j7.sendEmptyMessage(74);
                    Main70Activity.this.j7.sendEmptyMessageDelayed(71, 1000L);
                }
                Main70Activity.this.R4.dismiss();
                Main70Activity.this.R4 = null;
            }
        }

        class d extends TimerTask {
            d() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (Main70Activity.this.z7()) {
                    int i7 = Main70Activity.this.B6;
                    int i8 = (Main70Activity.this.D6 * 8) / 1024;
                    byte b8 = (byte) ((i8 >> 8) & 255);
                    byte b9 = (byte) (i8 & 255);
                    byte b10 = (byte) (i7 & 255);
                    Main70Activity.this.I4.x(new byte[]{-120, 7, b8, b9, b10, (byte) ((b10 ^ (b9 ^ b8)) & 255), -103});
                }
            }
        }

        class e implements f1.c {
            e() {
            }

            @Override // f1.c
            public boolean a(o0.o oVar, Object obj, g1.h hVar, boolean z7) {
                return false;
            }

            @Override // f1.c
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean b(Bitmap bitmap, Object obj, g1.h hVar, l0.a aVar, boolean z7) {
                if (p.this.hasMessages(36)) {
                    Main70Activity.this.f3783t2.setVisibility(0);
                }
                return false;
            }
        }

        class f implements b1.a {
            f() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                switch (i7) {
                    case R.id.check_tv /* 2131296479 */:
                        Main70Activity.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                        break;
                    case R.id.select_iv /* 2131297524 */:
                        if (!view.isSelected()) {
                            view.setSelected(true);
                            Main70Activity.this.N4.T0(false);
                        } else {
                            view.setSelected(false);
                            Main70Activity.this.N4.T0(true);
                        }
                        break;
                    case R.id.select_tv /* 2131297525 */:
                        View viewB = b1Var.b(R.id.select_iv);
                        if (!viewB.isSelected()) {
                            viewB.setSelected(true);
                            Main70Activity.this.N4.T0(false);
                        } else {
                            viewB.setSelected(false);
                            Main70Activity.this.N4.T0(true);
                        }
                        break;
                    case R.id.submit_tv /* 2131297625 */:
                        b1Var.dismiss();
                        Main70Activity.this.W0 = null;
                        break;
                }
                com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
            }
        }

        class g implements b1.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ArrayList f3895a;

            g(ArrayList arrayList) {
                this.f3895a = arrayList;
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.submit_tv) {
                    Main70Activity.this.j7.sendMessage(Main70Activity.this.j7.obtainMessage(116, 1, 0, this.f3895a));
                }
                b1Var.dismiss();
            }
        }

        class h implements b1.a {
            h() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                com.hy.syma.helper.i iVar = Main70Activity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
            }
        }

        p() {
        }

        /* JADX WARN: Removed duplicated region for block: B:377:0x0eee  */
        /* JADX WARN: Removed duplicated region for block: B:643:0x1a64  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void handleMessage(android.os.Message r26) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 11201
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.Main70Activity.p.handleMessage(android.os.Message):void");
        }
    }

    class p0 implements SensorEventListener {
        p0() {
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
            float attitudeYaw = Main70Activity.this.E4.getAttitudeYaw() / 100.0f;
            Main70Activity main70Activity = Main70Activity.this;
            double dL0 = main70Activity.l0();
            double dM0 = Main70Activity.this.m0();
            Main70Activity main70Activity2 = Main70Activity.this;
            float fF7 = (float) main70Activity.f7(dL0, dM0, main70Activity2.K, main70Activity2.L);
            double dL02 = Main70Activity.this.l0();
            double dM02 = Main70Activity.this.m0();
            Main70Activity main70Activity3 = Main70Activity.this;
            float fA = t4.n.a(dL02, dM02, main70Activity3.K, main70Activity3.L) / 300.0f;
            if (fA > 100.0f) {
                fF7 = 0.0f;
                fA = 0.0f;
            } else if (fA > 1.0f) {
                fA = 1.0f;
            }
            Main70Activity.this.f3684d1.d(f7, attitudeYaw, fF7, fA);
            Main70Activity.this.f3684d1.invalidate();
            Main70Activity.this.f3670b1.setRotation(f7);
        }
    }

    class q extends BroadcastReceiver {
        q() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1) == 1) {
                Log.i("Main70Activity", "BroadcastReceiver onReceive");
            }
        }
    }

    class q0 implements Runnable {
        q0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.f3818y4.setGoaway(0);
            Main70Activity.this.i9();
            Main70Activity.this.I4.q();
        }
    }

    class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3902b;

        r(int i7, int i8) {
            this.f3901a = i7;
            this.f3902b = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int i7 = this.f3901a;
                if (i7 > 0) {
                    Thread.sleep(i7);
                }
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            Main70Activity.this.J4.g(t4.m.d(t3.c.CMD_CAMERA_RESO_FPS_GET, this.f3902b));
        }
    }

    class r0 implements Runnable {
        r0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.f3825z4.setFarFly(0);
            Main70Activity.this.f3825z4.setDis_setting(0);
            Main70Activity.this.I4.H(Main70Activity.this.f3825z4);
        }
    }

    class s implements Runnable {
        s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintLayout.LayoutParams layoutParams = Main70Activity.this.B;
            Main70Activity.this.O6.setLayoutParams(new FrameLayout.LayoutParams(((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height, 17));
        }
    }

    class s0 implements Runnable {
        s0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.f3818y4.setFastup(0);
            Main70Activity.this.i9();
        }
    }

    class t implements Runnable {
        t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.I3.setVisibility(8);
        }
    }

    class t0 implements Runnable {
        t0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.f3825z4.setSkyFly(0);
            Main70Activity.this.f3825z4.setDis_setting(0);
            Main70Activity.this.I4.H(Main70Activity.this.f3825z4);
        }
    }

    class u implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f3909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3911c;

        u(int i7, String str, int i8) {
            this.f3909a = i7;
            this.f3910b = str;
            this.f3911c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.J4.g(t4.m.l(t3.c.CMD_CAMERA_RESO_FPS_SET, this.f3909a, this.f3910b, this.f3911c));
        }
    }

    class u0 implements Runnable {
        u0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.f3818y4.setTurnaround(0);
            Main70Activity.this.i9();
        }
    }

    class v implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3914a;

        v(String str) {
            this.f3914a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.J4.g(this.f3914a);
        }
    }

    class v0 implements Runnable {
        v0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.f3825z4.setSpiraFly(0);
            Main70Activity.this.I4.H(Main70Activity.this.f3825z4);
        }
    }

    class w implements a.InterfaceC0155a {
        w() {
        }

        @Override // u3.a.InterfaceC0155a
        public void a(float f7, float f8, float f9) {
            if (Main70Activity.V8) {
                Log.i("Main70Activity", "onScale: " + f7 + "; x:" + f8 + "; y:" + f9);
            }
            Main70Activity.this.O0().n(f7, f8, f9);
        }

        @Override // u3.a.InterfaceC0155a
        public void b() {
            Main70Activity main70Activity = Main70Activity.this;
            if (main70Activity.f3690d7) {
                return;
            }
            main70Activity.na();
        }

        @Override // u3.a.InterfaceC0155a
        public void c(int i7, int i8) {
            Main70Activity.this.C0();
            Main70Activity.this.n7(true);
        }

        @Override // u3.a.InterfaceC0155a
        public void d() {
            Main70Activity main70Activity = Main70Activity.this;
            if (main70Activity.f3690d7) {
                return;
            }
            main70Activity.Y9();
        }
    }

    class w0 implements Handler.Callback {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.hy.syma.usb.g f3919a;

            a(com.hy.syma.usb.g gVar) {
                this.f3919a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f3919a.c() == 0) {
                    Main70Activity.this.f3787t6 = 0L;
                    if (!Main70Activity.this.f3724j3.getText().toString().equals(Main70Activity.this.getResources().getString(R.string.connect_device))) {
                        Main70Activity.this.O9(R.string.connect_device, false);
                    }
                } else {
                    Main70Activity.this.j7.sendEmptyMessage(151);
                }
                Main70Activity main70Activity = Main70Activity.this;
                d4.e0 e0Var = main70Activity.K0;
                if (e0Var != null) {
                    e0Var.r(main70Activity.f3683c7.g0());
                }
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Main70Activity.this.O9(R.string.aoa_disconnect1, false);
                t4.d0.e(Main70Activity.this, R.string.aoa_disconnect);
            }
        }

        w0() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i7 = message.what;
            if (i7 != -8) {
                if (i7 != -3) {
                    return true;
                }
                Main70Activity.this.f3787t6 = 0L;
                Main70Activity.this.j7.post(new b());
                return true;
            }
            com.hy.syma.usb.g gVar = (com.hy.syma.usb.g) message.obj;
            Main70Activity.this.j7.post(new a(gVar));
            Main70Activity.this.j7.obtainMessage(297, Integer.valueOf(gVar.e())).sendToTarget();
            return true;
        }
    }

    class x implements a4.b {
        x() {
        }

        @Override // a4.b
        public void a(int i7, int i8, int[] iArr) {
            Log.i("Main70Activity", "TakePhotoThread onReadPixelRGBA:" + i7 + "," + i8);
            if (Main70Activity.this.l7 != null) {
                Main70Activity.this.l7.a(i7, i8, iArr);
            }
        }

        @Override // a4.b
        public void b() {
            Main70Activity.this.O0().m(Main70Activity.this.F6.a());
        }
    }

    class x0 implements Runnable {
        x0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Main70Activity.this.f3683c7.i0()) {
                t4.y.c(Main70Activity.this.J4, t3.c.CMD_GET_WIFI_SIGNAL_CONF, "wifi_signal_config", 0);
                return;
            }
            try {
                if (l4.a.h(SDLActivity.getContext()).c(-1, "/tmp/", "acschan.conf", t4.f.j(), null, 113)) {
                    Main70Activity.this.S6(t4.i.e(t4.f.j() + "/acschan.conf"));
                } else {
                    t4.y.c(Main70Activity.this.J4, t3.c.CMD_GET_WIFI_SIGNAL_CONF, "wifi_signal_config", 0);
                }
            } catch (IOException e8) {
                e8.printStackTrace();
                t4.y.c(Main70Activity.this.J4, t3.c.CMD_GET_WIFI_SIGNAL_CONF, "wifi_signal_config", 0);
            }
        }
    }

    class y implements k.b {
        y() {
        }

        @Override // d4.k.b
        public void a() {
            Main70Activity.this.f3707g4 = null;
        }
    }

    static /* synthetic */ class y0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3925a;

        static {
            int[] iArr = new int[t3.c.values().length];
            f3925a = iArr;
            try {
                iArr[t3.c.MAX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3925a[t3.c.CMD_CAMERA_RESO_FPS_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3925a[t3.c.FOLLOW_MODEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3925a[t3.c.CMD_GET_WIFI_SIGNAL_CONF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3925a[t3.c.CMD_CHANNEL_SET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3925a[t3.c.PALM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3925a[t3.c.CMD_STREAM_FORMAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3925a[t3.c.CMD_GET_VIDEO_STATUS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3925a[t3.c.CMD_RK_CPU_TEMP_REPORT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3925a[t3.c.DATE_TIME_SET.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3925a[t3.c.FORMAT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3925a[t3.c.CMD_MAINCAMERA_PIXEL_FPS_GET.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3925a[t3.c.CMD_CAMERA_RESO_FPS_GET.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3925a[t3.c.CARD_INFO_GET.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3925a[t3.c.SYS_PARAM_GET.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3925a[t3.c.PERSPECTIVE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3925a[t3.c.VID_ENC_CAPTURE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    class z implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f3926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f3927b;

        z(t3.c cVar, int i7) {
            this.f3926a = cVar;
            this.f3927b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            Main70Activity.this.J4.g(t4.m.e(this.f3926a, this.f3927b));
        }
    }

    class z0 implements e0.f {
        z0() {
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
        @Override // d4.e0.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a() {
            /*
                r10 = this;
                com.hy.syma.activity.Main70Activity r0 = com.hy.syma.activity.Main70Activity.this
                d4.e0 r0 = r0.K0
                r0.e()
                com.hy.syma.activity.Main70Activity r1 = com.hy.syma.activity.Main70Activity.this
                double r2 = r1.K
                r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 > 0) goto L3c
                r6 = -4616189618054758400(0xbff0000000000000, double:-1.0)
                int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                if (r0 < 0) goto L3c
                double r8 = r1.L
                int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
                if (r0 > 0) goto L3c
                int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r0 >= 0) goto L22
                goto L3c
            L22:
                com.hy.syma.helper.SettingHelper r0 = com.hy.syma.activity.Main70Activity.n4(r1)
                float r0 = r0.D()
                double r2 = (double) r0
                com.hy.syma.activity.Main70Activity r0 = com.hy.syma.activity.Main70Activity.this
                com.hy.syma.helper.SettingHelper r0 = com.hy.syma.activity.Main70Activity.n4(r0)
                float r0 = r0.E()
                double r4 = (double) r0
                r6 = 1
                r7 = 1
                r1.r0(r2, r4, r6, r7)
                goto L43
            L3c:
                double r4 = r1.L
                r6 = 1
                r7 = 1
                r1.r0(r2, r4, r6, r7)
            L43:
                com.hy.syma.activity.Main70Activity r0 = com.hy.syma.activity.Main70Activity.this
                r0.B0()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.Main70Activity.z0.a():void");
        }

        @Override // d4.e0.f
        public void onClose() {
            Main70Activity main70Activity = Main70Activity.this;
            main70Activity.F0 = main70Activity.N4.p0();
            if (Main70Activity.this.N4.f()) {
                Main70Activity.this.f3664a2.setVisibility(0);
                Main70Activity.this.f3664a2.g();
            } else {
                Main70Activity.this.f3664a2.setVisibility(8);
            }
            Main70Activity main70Activity2 = Main70Activity.this;
            main70Activity2.f5921w = main70Activity2.N4.s();
            Main70Activity main70Activity3 = Main70Activity.this;
            main70Activity3.f5922x = main70Activity3.N4.r();
            Main70Activity main70Activity4 = Main70Activity.this;
            main70Activity4.w0(main70Activity4.f5921w);
            Main70Activity.this.w9();
            Main70Activity.this.v9();
            Main70Activity.this.c0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Aa(int i7) {
        this.f3771r2.setText((i7 / 10.0f) + ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
    }

    private void B9(int i7, Object obj) {
        Handler handler = this.j7;
        handler.sendMessage(handler.obtainMessage(i7, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ba(int i7, boolean z7) {
        this.G2.setText(i7 + "%");
        this.J2.setProgress((float) i7);
        if (z7) {
            if (i7 >= 80) {
                this.J2.setProgressColor(-16711936);
                this.F2.setImageResource(R$drawable.f7mini_caokong_dianliang4);
            } else if (i7 >= 60) {
                this.J2.setProgressColor(-16711936);
                this.F2.setImageResource(R$drawable.f7mini_caokong_dianliang3_1);
            } else if (i7 >= 40) {
                this.J2.setProgressColor(-16711936);
                this.F2.setImageResource(R$drawable.f7mini_caokong_dianliang2_1);
            } else {
                this.J2.setProgressColor(InputDeviceCompat.SOURCE_ANY);
                this.F2.setImageResource(R$drawable.dianchi_hu_1);
            }
        }
    }

    private void C9(int i7) {
        this.f3794v1.clearAnimation();
        this.f3740m1.clearAnimation();
        this.f3717i2.clearAnimation();
        this.f3705g2.clearAnimation();
        this.f3746n1.clearAnimation();
        this.f5906h.clearAnimation();
        this.Z1.clearAnimation();
        k0().clearAnimation();
        if (i7 == 0) {
            this.f3794v1.setAnimation(this.f3797v4.k());
            this.f3740m1.startAnimation(this.f3797v4.e());
            this.f3746n1.startAnimation(this.f3797v4.e());
            com.hy.syma.model.b bVar = this.O4;
            if (bVar != null && (bVar.h() != 2 || this.O4.e() >= 10008.0f)) {
                this.f3754o3.startAnimation(this.f3797v4.e());
            }
            k0().startAnimation(this.f3797v4.e());
            this.f3723j2.clearAnimation();
            this.f3723j2.startAnimation(this.f3797v4.e());
            if (Y8 == 1 && this.M4 == 2 && this.F5) {
                this.f3741m2.clearAnimation();
                this.f3741m2.startAnimation(this.f3797v4.b());
                this.f3741m2.setVisibility(i7);
                this.f3747n2.clearAnimation();
                this.f3747n2.startAnimation(this.f3797v4.b());
                this.f3747n2.setVisibility(i7);
            }
            this.f3717i2.startAnimation(this.f3797v4.h());
            this.f3705g2.startAnimation(this.f3797v4.h());
            this.f5906h.startAnimation(this.f3797v4.h());
            this.Z1.startAnimation(this.f3797v4.h());
        } else {
            this.f3794v1.startAnimation(this.f3797v4.l());
            k0().startAnimation(this.f3797v4.e());
            this.f3740m1.startAnimation(this.f3797v4.f());
            this.f3746n1.startAnimation(this.f3797v4.f());
            this.f3723j2.clearAnimation();
            this.f3723j2.startAnimation(this.f3797v4.f());
            if (Y8 == 1 && this.M4 == 2 && this.F5) {
                this.f3741m2.clearAnimation();
                this.f3741m2.startAnimation(this.f3797v4.c());
                this.f3741m2.setVisibility(i7);
                this.f3747n2.clearAnimation();
                this.f3747n2.startAnimation(this.f3797v4.c());
                this.f3747n2.setVisibility(i7);
            }
            this.f3717i2.startAnimation(this.f3797v4.i());
            this.f3705g2.startAnimation(this.f3797v4.i());
            this.f5906h.startAnimation(this.f3797v4.i());
            this.Z1.startAnimation(this.f3797v4.i());
        }
        this.f3794v1.setVisibility(i7);
        k0().setVisibility(i7);
        if (this.f3790u3.getVisibility() == 0 && i7 != 0) {
            this.f3790u3.setVisibility(i7);
        }
        this.Z1.setVisibility(i7);
        this.f3746n1.setVisibility(i7);
        this.T.setVisibility(i7);
        if (i7 == 0) {
            this.T.bringToFront();
        }
        this.f3740m1.setVisibility(i7);
        this.f3723j2.setVisibility(i7);
        this.f5906h.setVisibility(i7);
        this.f3815y1.setVisibility(i7);
        this.f3717i2.setVisibility(i7);
        this.f3705g2.setVisibility(i7);
        if (this.f3796v3.isSelected()) {
            this.f3722j1.setVisibility(i7);
        }
        this.V3.setVisibility(i7);
        this.f3684d1.setVisibility(i7);
        this.f3691e1.setVisibility(i7);
        this.f3670b1.setVisibility(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D9(int i7) {
        C9(i7);
        k0().setVisibility(0);
        this.T.setVisibility(0);
        this.T.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Da() {
        WifiInfo wifiInfoL = com.hy.syma.helper.l.h(getApplicationContext()).l();
        this.f3791u4 = wifiInfoL;
        String ssid = wifiInfoL.getSSID();
        WifiInfo wifiInfo = this.f3791u4;
        if (wifiInfo != null) {
            this.f3738l5 = WifiManager.calculateSignalLevel(wifiInfo.getRssi(), 5);
            Log.i("Main70Activity", "ssid=" + ssid + ",signalLevel=" + this.f3738l5 + ",speed=" + this.f3791u4.getLinkSpeed() + ",units=Mbps");
            this.j7.sendEmptyMessage(81);
        }
    }

    private void E9(int i7, String str, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new u(i7, str, i8)));
    }

    private void F9() {
        if (!this.f3690d7) {
            setContentView(R.layout.activity_new_main_70);
            T6(getWindow().getDecorView());
            q7(this.g7);
            X6(false);
            return;
        }
        setContentView(R.layout.activity_new_main_70_port);
        T6(getWindow().getDecorView());
        q7(this.g7);
        this.f5903e.setVisibility(4);
        this.T.setVisibility(4);
        this.f3698f1.setVisibility(4);
        K9(this.N4.j0(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fa(int i7) {
        if (i7 >= 75) {
            this.H2.setTextColor(-1);
            this.I2.setImageResource(R$drawable.dianliang4);
        } else if (i7 >= 50) {
            this.H2.setTextColor(-1);
            this.I2.setImageResource(R$drawable.dianliang3);
        } else if (i7 >= 25) {
            this.H2.setTextColor(-1);
            this.I2.setImageResource(R$drawable.dianliang2);
        } else {
            this.H2.setTextColor(SupportMenu.CATEGORY_MASK);
            this.I2.setImageResource(R$drawable.dianliang1_2);
            N9(R.string.rf_bat_low);
        }
        this.H2.setText(i7 + "%");
    }

    private void G9(int i7, boolean z7, boolean z8) {
        if (i7 == 0) {
            if (this.M4 != 2) {
                return;
            }
            if (z8) {
                this.f3741m2.clearAnimation();
                this.f3741m2.startAnimation(this.f3797v4.b());
                this.f3747n2.clearAnimation();
                this.f3747n2.startAnimation(this.f3797v4.b());
            }
            this.f3741m2.setVisibility(i7);
            this.f3747n2.setVisibility(i7);
            if (z7) {
                this.f3735l2.clearAnimation();
                this.f3735l2.startAnimation(this.f3797v4.h());
                this.f3735l2.setVisibility(i7);
                return;
            }
            return;
        }
        if (this.M4 != 2) {
            return;
        }
        if (z8) {
            this.f3741m2.clearAnimation();
            this.f3741m2.startAnimation(this.f3797v4.c());
            this.f3747n2.clearAnimation();
            this.f3747n2.startAnimation(this.f3797v4.c());
        }
        this.f3741m2.setVisibility(i7);
        this.f3747n2.setVisibility(i7);
        if (z7) {
            this.f3735l2.clearAnimation();
            this.f3735l2.startAnimation(this.f3797v4.i());
            this.f3735l2.setVisibility(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ga(int i7) {
        if (i7 >= 40) {
            this.H2.setTextColor(-1);
            this.I2.setImageResource(R$drawable.dianliang4);
        } else if (i7 >= 38) {
            this.H2.setTextColor(-1);
            this.I2.setImageResource(R$drawable.dianliang3);
        } else if (i7 >= 36) {
            this.H2.setTextColor(-1);
            this.I2.setImageResource(R$drawable.dianliang2);
        } else {
            this.H2.setTextColor(SupportMenu.CATEGORY_MASK);
            this.I2.setImageResource(R$drawable.dianliang1_2);
            N9(R.string.rf_bat_low);
        }
        this.H2.setText((i7 / 10.0f) + "v");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H9(int i7) {
        if (V8) {
            Log.d("Main70Activity", "setFollowState:" + i7);
        }
        if (z7()) {
            int iA7 = a7(i7);
            SDLActivity.nativeOpencvKcf(iA7, 0, 0, 0, 0);
            i9();
            if (iA7 == 10) {
                this.f3810x3.setVisibility(0);
                this.f3803w3.setSelected(true);
            } else {
                this.f3810x3.setVisibility(4);
                this.f3803w3.setSelected(false);
            }
        }
    }

    private void Ia() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        audioManager.setMode(3);
        audioManager.startBluetoothSco();
        audioManager.setBluetoothScoOn(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J9(float f7) {
        if (this.E4.getArmed() != 2) {
            f7 = 0.0f;
        }
        this.I1.setText(t4.z.c(this.F0, f7));
        this.B2.setText(t4.z.c(this.F0, f7));
        float f8 = this.f5921w - 2;
        if (f7 >= f8 && this.K5 < f8) {
            this.soundPoolHelper.y();
            N9(R.string.distance_limited);
        }
        this.K5 = f7;
    }

    private void K9(boolean z7, boolean z8) {
        this.H3.setSelected(z7);
        if (z8) {
            this.N4.P1(z7);
        }
    }

    private void M9(int i7) {
        if (i7 == 0) {
            this.f3695e5 = 38;
            this.f3735l2.setImageView(R.drawable.src_speed_60);
            this.f3818y4.setFastMode(0);
            i9();
            return;
        }
        if (i7 != 1) {
            return;
        }
        this.f3695e5 = 128;
        this.f3735l2.setImageView(R.drawable.src_speed_100);
        this.f3818y4.setFastMode(1);
        i9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N9(int i7) {
        O9(i7, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O9(int i7, boolean z7) {
        this.f3724j3.setText(i7);
        if (this.j7.hasMessages(151)) {
            this.j7.removeMessages(151);
        }
        if (z7) {
            this.j7.sendEmptyMessageDelayed(151, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P9(float f7) {
        if (this.E4.getArmed() != 2) {
            f7 = 0.0f;
        }
        this.A2.setText(t4.z.c(this.F0, f7));
        float f8 = this.f5922x - 2;
        if (f7 >= f8 && this.J5 < f8) {
            this.soundPoolHelper.z();
            N9(R.string.height_limited);
        }
        this.J5 = f7;
    }

    private void R9() {
        if (this.f3677c1.getVisibility() == 0) {
            this.f3677c1.setVisibility(4);
        } else {
            n7(false);
            this.f3677c1.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S6(String str) {
        if (V8) {
            Log.i("Main70Activity", "getWIFIChannelInfo str:" + str);
        }
        String[] strArrSplit = str.split("\n");
        this.v7 = new ArrayList();
        String str2 = "N/A";
        for (String str3 : strArrSplit) {
            if (V8) {
                Log.i("Main70Activity", "getWIFIChannelInfo lineText:" + str3);
            }
            if (!str3.isEmpty() && str3.length() >= 5 && !str3.contains("Ideal")) {
                if (str3.contains("current channel")) {
                    String[] strArrSplit2 = str3.split(" ");
                    if (strArrSplit2.length < 3) {
                        return;
                    } else {
                        str2 = strArrSplit2[2];
                    }
                } else {
                    String[] strArrSplit3 = str3.split(" ");
                    if (strArrSplit3.length >= 9) {
                        if (V8) {
                            Log.i("Main70Activity", "getWIFIChannelInfo channel:" + strArrSplit3[4] + " " + strArrSplit3[8]);
                        }
                        String strReplace = strArrSplit3[4].replace(":", "");
                        float f7 = strArrSplit3[8].contains("e-") ? 0.001f : Float.parseFloat(strArrSplit3[8]);
                        float f8 = ((double) f7) >= 0.001d ? f7 : 0.001f;
                        if (f8 > 0.1f) {
                            f8 = 0.1f;
                        }
                        com.hy.syma.model.c cVar = new com.hy.syma.model.c(Integer.parseInt(strReplace), f8);
                        this.v7.add(cVar);
                        if (V8) {
                            Log.i("Main70Activity", "getWIFIChannelInfo channelModel:" + cVar.toString());
                        }
                    }
                }
            }
        }
        int i7 = -1;
        for (int i8 = 0; i8 < this.v7.size(); i8++) {
            if ((((com.hy.syma.model.c) this.v7.get(i8)).a() + "").equals(str2)) {
                i7 = i8;
            }
        }
        this.w7 = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S9(String str) {
        this.f3707g4 = new d4.k();
        Bundle bundle = new Bundle();
        bundle.putString("extra_dialog_title_key", str);
        bundle.putBoolean("extra_dialog_cancelable", false);
        this.f3707g4.setArguments(bundle);
        this.f3707g4.l(new y());
        this.f3707g4.show(getSupportFragmentManager(), d4.k.class.getSimpleName());
    }

    private void T6(View view) {
        this.Y0 = (ImageView) view.findViewById(R.id.iv_map_draw_btn);
        this.Z0 = (ImageView) view.findViewById(R.id.iv_map_clear_btn);
        this.f3663a1 = (ImageLinearLayout) view.findViewById(R.id.iv_map_draw_layout_btn);
        this.f3670b1 = (ImageView) view.findViewById(R.id.radar_bg2);
        this.f3677c1 = (ConstraintLayout) view.findViewById(R.id.mv_ar_layout);
        this.f5905g = (ConstraintLayout) view.findViewById(R.id.main_set_layout);
        this.f3684d1 = (CompassView) view.findViewById(R.id.radar_view2);
        this.f3691e1 = (ImageView) view.findViewById(R.id.radar_xian);
        this.f3698f1 = (ConstraintLayout) view.findViewById(R.id.radar_layout);
        this.f3704g1 = (MyScrollView) view.findViewById(R.id.my_scroll_view);
        this.f3710h1 = (LinearLayout) view.findViewById(R.id.dialog_tips_layout);
        this.f3716i1 = (ConstraintLayout) view.findViewById(R.id.scale_layout);
        this.f3722j1 = (MainVerticalSeekBar) view.findViewById(R.id.sight_seek_bar);
        this.f3728k1 = (ImageView) view.findViewById(R.id.iv_map_round_direction_btn);
        this.f3734l1 = (ImageView) view.findViewById(R.id.iv_clockwise_round_btn);
        this.f3740m1 = (ImageView) view.findViewById(R.id.map_gps_landing_layout);
        this.f3746n1 = (ImageView) view.findViewById(R.id.menu_iv);
        this.f3752o1 = (TextView) view.findViewById(R.id.tv_map_round_text);
        this.f3758p1 = (TextView) view.findViewById(R.id.tv_map_draw_text);
        this.f3764q1 = (ImageView) view.findViewById(R.id.iv_draw_tips);
        this.f3770r1 = (ImageView) view.findViewById(R.id.iv_circle_tips);
        this.f3776s1 = (ConstraintLayout) view.findViewById(R.id.zoom_tips_layout);
        this.f3782t1 = (ImageView) view.findViewById(R.id.zoom_anim_iv);
        this.f3788u1 = (HomeLayout) view.findViewById(R.id.home_layout);
        this.f3794v1 = (ConstraintLayout) view.findViewById(R.id.main_top_layout);
        this.f3801w1 = (ConstraintLayout) view.findViewById(R.id.iv_map_draw_layout);
        this.f3808x1 = (ConstraintLayout) view.findViewById(R.id.iv_map_round_layout);
        this.f3815y1 = (ConstraintLayout) view.findViewById(R.id.gps_info_layout);
        this.f3822z1 = (ConstraintLayout) view.findViewById(R.id.remote_id_info_layout);
        this.A1 = (ImageView) view.findViewById(R.id.close_full);
        this.B1 = (ImageView) view.findViewById(R.id.id_iv);
        this.C1 = (TextView) view.findViewById(R.id.uas_tv);
        this.D1 = (TextView) view.findViewById(R.id.uas_type_tv);
        this.E1 = (TextView) view.findViewById(R.id.status_tv);
        this.F1 = (TextView) view.findViewById(R.id.lat_tv);
        this.G1 = (TextView) view.findViewById(R.id.lon_tv);
        this.H1 = (TextView) view.findViewById(R.id.alt_tv);
        this.I1 = (TextView) view.findViewById(R.id.dis_tv);
        this.J1 = (TextView) view.findViewById(R.id.dis_speed_tv);
        this.K1 = (TextView) view.findViewById(R.id.alt_speed_tv);
        this.L1 = (TextView) view.findViewById(R.id.dis_title);
        this.M1 = (TextView) view.findViewById(R.id.dis_speed_title);
        this.N1 = (TextView) view.findViewById(R.id.alt_speed_title);
        this.O1 = (ConstraintLayout) view.findViewById(R.id.tips_layout);
        this.P1 = (TextView) view.findViewById(R.id.tips_tv);
        this.Q1 = (ConstraintLayout) view.findViewById(R.id.map_right_layout);
        this.R1 = (ConstraintLayout) view.findViewById(R.id.map_position_layout);
        this.S1 = (ConstraintLayout) view.findViewById(R.id.map_mode_layout);
        this.T1 = (ImageView) view.findViewById(R.id.map_mode_standard_select_img);
        this.U1 = (ImageView) view.findViewById(R.id.map_mode_satellite_select_img);
        this.V1 = (ImageView) view.findViewById(R.id.map_mode_mix_select_img);
        this.W1 = (TextView) view.findViewById(R.id.gps_landing_tips);
        this.X1 = (TextView) view.findViewById(R.id.landing_tips);
        this.Y1 = (TextView) view.findViewById(R.id.low_bat_tips);
        this.Z1 = (ImageView) view.findViewById(R.id.folder_img);
        this.f3664a2 = (MarqueeTextView) view.findViewById(R.id.tv_bottom_tips);
        this.f3671b2 = (ImageView) view.findViewById(R.id.main_wifi_iv);
        this.f3678c2 = (ImageLinearLayout) view.findViewById(R.id.iv_gps_track_btn);
        this.f3685d2 = (Button) view.findViewById(R.id.bt_switch);
        this.f3692e2 = (ImageView) view.findViewById(R.id.iv_mag);
        this.f3699f2 = (TextView) view.findViewById(R.id.tv_mag);
        this.f3705g2 = (ImageView) view.findViewById(R.id.video_img);
        this.f3711h2 = (ImageLinearLayout) view.findViewById(R.id.vr_img);
        this.f3717i2 = (ImageView) view.findViewById(R.id.take_photos_img);
        this.f3723j2 = (ImageView) view.findViewById(R.id.take_off_and_landing_layout);
        this.f3729k2 = (ImageView) view.findViewById(R.id.main_back_iv);
        this.f3735l2 = (ImageLinearLayout) view.findViewById(R.id.speed_img);
        this.f3741m2 = (RockerControlView) view.findViewById(R.id.rocker_left_view);
        this.f3747n2 = (RockerControlView) view.findViewById(R.id.rocker_right_view);
        this.f3753o2 = (ImageView) view.findViewById(R.id.main_gps_info_btn);
        this.f3759p2 = (TextView) view.findViewById(R.id.tv_mode_info);
        this.f3765q2 = (ImageView) view.findViewById(R.id.palm_img);
        this.f3777s2 = (ImageView) view.findViewById(R.id.number_tv);
        this.f3783t2 = (ImageView) view.findViewById(R.id.share_img);
        this.f3789u2 = (TextView) view.findViewById(R.id.frame_tv);
        this.f3795v2 = (TextView) view.findViewById(R.id.record_time_tv);
        this.f3802w2 = (TextView) view.findViewById(R.id.mv_record_time_tv);
        this.f3809x2 = (ImageLinearLayout) view.findViewById(R.id.control_btn);
        this.f3816y2 = (ImageLinearLayout) view.findViewById(R.id.circle_img);
        this.f3823z2 = (TextView) view.findViewById(R.id.un_lock_text);
        this.A2 = (TextView) view.findViewById(R.id.tv_vertical);
        this.B2 = (TextView) view.findViewById(R.id.tv_horizontal);
        this.C2 = (TextView) view.findViewById(R.id.tv_speed_v_text);
        this.D2 = (TextView) view.findViewById(R.id.tv_speed_h_text);
        this.E2 = (ImageView) view.findViewById(R.id.rc_signal_iv);
        this.F2 = (ImageView) view.findViewById(R.id.iv_bat);
        this.f3771r2 = (TextView) view.findViewById(R.id.drone_bat_value);
        this.G2 = (TextView) view.findViewById(R.id.tv_bat);
        this.H2 = (TextView) view.findViewById(R.id.tv_rf_bat);
        this.I2 = (ImageView) view.findViewById(R.id.iv_rf_bat);
        this.J2 = (RoundCornerProgressBar) view.findViewById(R.id.bat_progress);
        this.K2 = (TextView) view.findViewById(R.id.gps_data_text);
        this.L2 = view.findViewById(R.id.camera_shade);
        this.M2 = view.findViewById(R.id.v_select_master_layout);
        this.N2 = (TextView) view.findViewById(R.id.tv_select_master_tips);
        this.O2 = (RockerControlSuperView) view.findViewById(R.id.rocker_super_view);
        this.P2 = (TextView) view.findViewById(R.id.mv_filter_name_tv);
        this.Q2 = (ImageView) view.findViewById(R.id.mv_filter_img);
        this.R2 = (ImageView) view.findViewById(R.id.mv_rand_img);
        this.S2 = (ImageView) view.findViewById(R.id.mv_cancel_img);
        this.T2 = (Guideline) view.findViewById(R.id.mv_v_guide_line);
        this.U2 = (ImageView) view.findViewById(R.id.mv_file_layout);
        this.V2 = (TextView) view.findViewById(R.id.osd_info);
        this.W2 = (TextView) view.findViewById(R.id.mv_name_tv);
        this.X2 = (SeekBar) view.findViewById(R.id.mv_seek_bar);
        this.Y2 = (TextView) view.findViewById(R.id.mv_current_time_tv);
        this.Z2 = (TextView) view.findViewById(R.id.mv_time_long_tv);
        this.f3665a3 = (RecyclerView) view.findViewById(R.id.mv_filter_view);
        this.f3672b3 = (RecyclerView) view.findViewById(R.id.mv_screen_view);
        this.f3679c3 = (ImageView) view.findViewById(R.id.mv_game_img);
        this.f3686d3 = (ImageView) view.findViewById(R.id.mv_line_img);
        this.f3693e3 = (ImageView) view.findViewById(R.id.mv_detect_img);
        this.f3700f3 = (ImageView) view.findViewById(R.id.mv_video_img);
        this.f3706g3 = (ImageLinearLayout) view.findViewById(R.id.stunt_fly);
        this.f3712h3 = (TextView) view.findViewById(R.id.test1);
        this.f3718i3 = (TextView) view.findViewById(R.id.sd_info);
        this.f3724j3 = (TextView) view.findViewById(R.id.tv_tips);
        this.f3730k3 = (TextView) view.findViewById(R.id.gps_tv);
        this.f3736l3 = (TextView) view.findViewById(R.id.gps_quality_tv);
        this.f3742m3 = (TextView) view.findViewById(R.id.location_info_tv);
        this.f3748n3 = (ConstraintLayout) view.findViewById(R.id.update_home_layout);
        this.f3754o3 = (ImageView) view.findViewById(R.id.mv_img);
        this.f3760p3 = (ImageView) view.findViewById(R.id.mv_rotate_img);
        this.f3766q3 = (ConstraintLayout) view.findViewById(R.id.mv_layout);
        this.f3772r3 = (RoundCornerProgressBar) view.findViewById(R.id.download_progress);
        this.f3778s3 = (SensoryLeftView) view.findViewById(R.id.sensory_left_view);
        this.f3784t3 = (RecyclerView) view.findViewById(R.id.mv_ar_view);
        this.f3790u3 = (ConstraintLayout) view.findViewById(R.id.menu_layout);
        this.f3796v3 = (ImageLinearLayout) view.findViewById(R.id.ptez_img);
        this.f3803w3 = (ImageLinearLayout) view.findViewById(R.id.port_layout);
        this.f3810x3 = (ImageView) view.findViewById(R.id.port_img);
        this.f3817y3 = (ImageView) view.findViewById(R.id.ptz_up);
        this.f3824z3 = (ImageView) view.findViewById(R.id.ptz_down);
        this.A3 = (ConstraintLayout) view.findViewById(R.id.trucol_layout);
        this.B3 = (TextView) view.findViewById(R.id.trucol_param);
        this.C3 = (WheelView) view.findViewById(R.id.param_wheel);
        this.D3 = (ImageView) view.findViewById(R.id.fly_truco1_img);
        this.E3 = (ImageView) view.findViewById(R.id.fly_truco2_img);
        this.F3 = (ImageView) view.findViewById(R.id.fly_truco3_img);
        this.G3 = (ImageLinearLayout) view.findViewById(R.id.night_model_img);
        this.H3 = (ImageLinearLayout) view.findViewById(R.id.record_voice_btn);
        this.I3 = (ConstraintLayout) view.findViewById(R.id.full_screen_tips);
        this.J3 = (HelperGridsView) view.findViewById(R.id.helper_grids_view);
        this.K3 = (ConstraintLayout) view.findViewById(R.id.voice_tv_layout);
        this.L3 = (TextView) view.findViewById(R.id.voice_forward);
        this.M3 = (TextView) view.findViewById(R.id.voice_backward);
        this.N3 = (TextView) view.findViewById(R.id.voice_left);
        this.O3 = (TextView) view.findViewById(R.id.voice_right);
        this.P3 = (TextView) view.findViewById(R.id.voice_take_off);
        this.Q3 = (TextView) view.findViewById(R.id.voice_landing);
        this.R3 = (TextView) view.findViewById(R.id.voice_stop);
        this.S3 = (LinearLayout) view.findViewById(R.id.eptz_roll_layout);
        this.T3 = (ImageView) view.findViewById(R.id.left_btn);
        this.U3 = (ImageView) view.findViewById(R.id.right_btn);
        this.V3 = (ConstraintLayout) view.findViewById(R.id.ptz_layout);
        this.W3 = (MainVerticalSeekBar2) view.findViewById(R.id.ptz_view);
        this.x7 = view.findViewById(R.id.main_back_iv);
        this.y7 = view.findViewById(R.id.iv_map_draw_layout_btn);
        this.z7 = view.findViewById(R.id.iv_map_draw_btn);
        this.A7 = view.findViewById(R.id.iv_map_clear_btn);
        this.B7 = view.findViewById(R.id.iv_map_round_direction_btn);
        this.C7 = view.findViewById(R.id.bt_switch);
        this.D7 = view.findViewById(R.id.main_layout);
        this.E7 = view.findViewById(R.id.switch_camera_img);
        this.F7 = view.findViewById(R.id.iv_gps_track_btn);
        this.G7 = view.findViewById(R.id.iv_clockwise_round_btn);
        this.H7 = view.findViewById(R.id.stunt_fly);
        this.I7 = view.findViewById(R.id.night_model_img);
        this.J7 = view.findViewById(R.id.take_off_and_landing_layout);
        this.K7 = view.findViewById(R.id.take_photos_img);
        this.L7 = view.findViewById(R.id.video_img);
        this.M7 = view.findViewById(R.id.palm_img);
        this.N7 = view.findViewById(R.id.iv_master_track_btn);
        this.O7 = view.findViewById(R.id.speed_img);
        this.P7 = view.findViewById(R.id.vr_img);
        this.Q7 = view.findViewById(R.id.main_gps_info_btn);
        this.R7 = view.findViewById(R.id.folder_img);
        this.S7 = view.findViewById(R.id.tv_tips);
        this.T7 = view.findViewById(R.id.iv_map_round_send_btn);
        this.U7 = view.findViewById(R.id.iv_map_send_btn);
        this.V7 = view.findViewById(R.id.flight_recorder_img);
        this.W7 = view.findViewById(R.id.tv_map_draw_text);
        this.X7 = view.findViewById(R.id.map_gps_landing_layout);
        this.Y7 = view.findViewById(R.id.control_btn);
        this.Z7 = view.findViewById(R.id.main_set_img);
        this.a8 = view.findViewById(R.id.zoom_tips_layout);
        this.b8 = view.findViewById(R.id.zoom_tips_btn);
        this.c8 = view.findViewById(R.id.mv_rotate_img);
        this.d8 = view.findViewById(R.id.find_btn);
        this.e8 = view.findViewById(R.id.ar_img);
        this.f8 = view.findViewById(R.id.iv_bat);
        this.g8 = view.findViewById(R.id.mv_name_tv);
        this.h8 = view.findViewById(R.id.mv_filter_img);
        this.i8 = view.findViewById(R.id.mv_rand_img);
        this.j8 = view.findViewById(R.id.mv_cancel_img);
        this.k8 = view.findViewById(R.id.mv_video_img);
        this.l8 = view.findViewById(R.id.mv_photo_img);
        this.m8 = view.findViewById(R.id.mv_game_img);
        this.n8 = view.findViewById(R.id.mv_img);
        this.o8 = view.findViewById(R.id.mv_detect_img);
        this.p8 = view.findViewById(R.id.mv_file_layout);
        this.q8 = view.findViewById(R.id.sight_close_img);
        this.r8 = view.findViewById(R.id.circle_img);
        this.s8 = view.findViewById(R.id.menu_iv);
        this.t8 = view.findViewById(R.id.ptez_img);
        this.u8 = view.findViewById(R.id.record_voice_btn);
        this.v8 = view.findViewById(R.id.radar_view2);
        this.w8 = view.findViewById(R.id.show_radar_iv);
        this.x8 = view.findViewById(R.id.sd_info_layout);
        this.y8 = view.findViewById(R.id.port_layout);
        this.z8 = view.findViewById(R.id.port_img);
        this.A8 = view.findViewById(R.id.fly_truco1_img);
        this.B8 = view.findViewById(R.id.fly_truco2_img);
        this.C8 = view.findViewById(R.id.fly_truco3_img);
        this.D8 = view.findViewById(R.id.start_fly_truco);
        this.E8 = view.findViewById(R.id.remote_id_layout);
        this.F8 = view.findViewById(R.id.ble_iv);
        this.G8 = view.findViewById(R.id.error_iv);
        this.H8 = view.findViewById(R.id.change_camera);
        this.I8 = view.findViewById(R.id.close_full);
        this.J8 = view.findViewById(R.id.map_mode_img);
        this.K8 = view.findViewById(R.id.map_mode_standard_img);
        this.L8 = view.findViewById(R.id.map_mode_satellite_img);
        this.M8 = view.findViewById(R.id.map_mode_mix_img);
        this.N8 = view.findViewById(R.id.map_position_img);
        this.O8 = view.findViewById(R.id.map_position_plane_img);
        this.P8 = view.findViewById(R.id.map_position_location_img);
        this.Q8 = view.findViewById(R.id.update_home_cancel_img);
        this.R8 = view.findViewById(R.id.update_position_tv);
        this.S8 = view.findViewById(R.id.search_drone_img);
        this.T8 = view.findViewById(R.id.search_rc_img);
        this.U8 = view.findViewById(R.id.search_home_img);
        this.x7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5288a.o8(view2);
            }
        });
        this.y7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5226a.z8(view2);
            }
        });
        this.z7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5009a.K8(view2);
            }
        });
        this.A7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5196a.V8(view2);
            }
        });
        this.B7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4978a.X8(view2);
            }
        });
        this.C7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5165a.A7(view2);
            }
        });
        this.D7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5378a.B7(view2);
            }
        });
        this.E7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5074a.C7(view2);
            }
        });
        this.F7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5090a.D7(view2);
            }
        });
        this.G7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5106a.E7(view2);
            }
        });
        this.H7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5026a.F7(view2);
            }
        });
        this.I7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5197a.G7(view2);
            }
        });
        this.J7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5394a.H7(view2);
            }
        });
        this.K7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5135a.I7(view2);
            }
        });
        this.L7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5198a.J7(view2);
            }
        });
        this.M7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5214a.K7(view2);
            }
        });
        this.N7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5163a.L7(view2);
            }
        });
        this.O7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5179a.M7(view2);
            }
        });
        this.P7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5195a.N7(view2);
            }
        });
        this.Q7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5211a.O7(view2);
            }
        });
        this.R7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5241a.P7(view2);
            }
        });
        this.S7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5287a.Q7(view2);
            }
        });
        this.T7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5301a.R7(view2);
            }
        });
        this.U7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5317a.S7(view2);
            }
        });
        this.V7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5331a.T7(view2);
            }
        });
        this.W7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5361a.U7(view2);
            }
        });
        this.X7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5376a.V7(view2);
            }
        });
        this.Y7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5392a.W7(view2);
            }
        });
        this.Z7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4977a.X7(view2);
            }
        });
        this.a8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4993a.Y7(view2);
            }
        });
        this.b8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5025a.Z7(view2);
            }
        });
        this.c8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5040a.a8(view2);
            }
        });
        this.d8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5056a.b8(view2);
            }
        });
        this.e8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5072a.c8(view2);
            }
        });
        this.f8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5104a.d8(view2);
            }
        });
        this.g8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5120a.e8(view2);
            }
        });
        this.h8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5133a.f8(view2);
            }
        });
        this.i8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5148a.g8(view2);
            }
        });
        this.j8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.m2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5164a.h8(view2);
            }
        });
        this.k8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5180a.i8(view2);
            }
        });
        this.l8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5212a.j8(view2);
            }
        });
        this.m8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5227a.k8(view2);
            }
        });
        this.n8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5242a.l8(view2);
            }
        });
        this.o8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5302a.m8(view2);
            }
        });
        this.p8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5318a.n8(view2);
            }
        });
        this.q8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5332a.p8(view2);
            }
        });
        this.r8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5348a.q8(view2);
            }
        });
        this.s8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5362a.r8(view2);
            }
        });
        this.t8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.y2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5377a.s8(view2);
            }
        });
        this.u8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.z2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5393a.t8(view2);
            }
        });
        this.v8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4994a.u8(view2);
            }
        });
        this.w8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5010a.v8(view2);
            }
        });
        this.x8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5041a.w8(view2);
            }
        });
        this.y8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5057a.x8(view2);
            }
        });
        this.z8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.g3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5073a.y8(view2);
            }
        });
        this.A8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.h3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5089a.A8(view2);
            }
        });
        this.B8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.i3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5105a.B8(view2);
            }
        });
        this.C8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.j3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5121a.C8(view2);
            }
        });
        this.D8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.k3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5134a.D8(view2);
            }
        });
        this.E8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.l3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5149a.E8(view2);
            }
        });
        this.F8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.n3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5181a.F8(view2);
            }
        });
        this.G8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.p3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5213a.G8(view2);
            }
        });
        this.H8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.q3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5228a.H8(view2);
            }
        });
        this.I8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.r3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5243a.I8(view2);
            }
        });
        this.J8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.s3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5289a.J8(view2);
            }
        });
        this.K8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.t3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5303a.L8(view2);
            }
        });
        this.L8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.u3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5319a.M8(view2);
            }
        });
        this.M8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.v3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5333a.N8(view2);
            }
        });
        this.N8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.w3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5349a.O8(view2);
            }
        });
        this.O8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.x3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5363a.P8(view2);
            }
        });
        this.P8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.a4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4979a.Q8(view2);
            }
        });
        this.Q8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.b4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4995a.R8(view2);
            }
        });
        this.R8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.c4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5011a.S8(view2);
            }
        });
        this.S8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.d4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5027a.T8(view2);
            }
        });
        this.T8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.e4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5042a.U8(view2);
            }
        });
        this.U8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.f4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5058a.W8(view2);
            }
        });
    }

    private void T9() {
        this.L1.setVisibility(0);
        this.I1.setVisibility(0);
        this.M1.setVisibility(0);
        this.J1.setVisibility(0);
        this.N1.setVisibility(0);
        this.K1.setVisibility(0);
    }

    private void V6(int i7) {
        if (i7 == 1) {
            this.T1.setVisibility(0);
            this.U1.setVisibility(4);
            this.V1.setVisibility(4);
        } else if (i7 == 2) {
            this.T1.setVisibility(4);
            this.U1.setVisibility(0);
            this.V1.setVisibility(4);
        } else if (i7 == 3) {
            this.T1.setVisibility(4);
            this.U1.setVisibility(4);
            this.V1.setVisibility(0);
        }
        this.N4.C1(i7);
    }

    private void V9() {
        MediaFormat mediaFormatCreateVideoFormat;
        MediaFormat mediaFormatCreateVideoFormat2;
        try {
            j7();
            if (this.Z3) {
                mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/hevc", this.f3667a5, this.f3674b5);
                mediaFormatCreateVideoFormat2.setFeatureEnabled("low-latency", true);
                String strFindDecoderForFormat = new MediaCodecList(1).findDecoderForFormat(mediaFormatCreateVideoFormat2);
                if (strFindDecoderForFormat == null || strFindDecoderForFormat.isEmpty()) {
                    W8 = MediaCodec.createDecoderByType("video/hevc");
                    mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/hevc", this.f3667a5, this.f3674b5);
                } else {
                    W8 = MediaCodec.createByCodecName(strFindDecoderForFormat);
                }
            } else {
                mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/avc", this.f3667a5, this.f3674b5);
                mediaFormatCreateVideoFormat2.setFeatureEnabled("low-latency", true);
                String strFindDecoderForFormat2 = new MediaCodecList(1).findDecoderForFormat(mediaFormatCreateVideoFormat2);
                if (strFindDecoderForFormat2 == null || strFindDecoderForFormat2.isEmpty()) {
                    W8 = MediaCodec.createDecoderByType("video/avc");
                    mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/avc", this.f3667a5, this.f3674b5);
                } else {
                    W8 = MediaCodec.createByCodecName(strFindDecoderForFormat2);
                }
            }
            if (V8) {
                Log.i("Main70Activity", " live555 Start mediaCodecWidth:" + this.f3667a5 + " " + this.f3674b5 + "; isH265:" + this.Z3 + "; " + W8.getCodecInfo().getName() + "; ");
            }
            mediaFormatCreateVideoFormat2.setInteger("color-format", 19);
            W8.configure(mediaFormatCreateVideoFormat2, (Surface) null, (MediaCrypto) null, 0);
            w3.a aVar = new w3.a(W8, this.O4.h(), 52, this.j7, this);
            this.f3666a4 = aVar;
            aVar.g(this.Z3);
            this.f3666a4.f(this.f3781s6);
            if (O0() != null) {
                O0().I(this.f3676b7);
            }
            Thread thread = new Thread(this.f3666a4);
            this.f3673b4 = thread;
            thread.start();
            W8.setCallback(this.f3666a4);
            W8.start();
            if (V8) {
                Log.e("Main70Activity", "mCodec.start()");
            }
        } catch (Exception e8) {
            e8.printStackTrace();
            if (V8) {
                Log.e("Main70Activity", "不支持硬解码 error:" + e8.toString());
            }
            try {
                if (this.Z3) {
                    W8 = MediaCodec.createByCodecName("OMX.google.hevc.decoder");
                    mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/hevc", this.f3667a5, this.f3674b5);
                } else {
                    W8 = MediaCodec.createByCodecName("OMX.google.h264.decoder");
                    mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.f3667a5, this.f3674b5);
                }
                mediaFormatCreateVideoFormat.setInteger("color-format", 19);
                if (this.O4.h() == 4 || this.O4.d() != 0) {
                    mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(t4.c.f("00000001674d001fe540780b62")));
                } else {
                    mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(t4.c.f("00000001674d001fe5402802d880")));
                }
                mediaFormatCreateVideoFormat.setByteBuffer("csd-1", ByteBuffer.wrap(t4.c.f("0000000168ee3112")));
                W8.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 0);
                this.f3666a4 = new w3.a(W8, this.O4.h(), 52, this.j7, this);
                this.f3673b4 = new Thread(this.f3666a4);
                this.f3666a4.g(this.Z3);
                this.f3673b4.start();
                W8.setCallback(this.f3666a4);
                if (V8) {
                    Log.i("Main70Activity", "mCodec：" + W8.getCodecInfo().getName());
                }
                W8.start();
            } catch (IOException e9) {
                e9.printStackTrace();
                if (V8) {
                    Log.e("Main70Activity", "软解码也不支持！ error:" + e8.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W9() {
        if (V8) {
            Log.i("Main70Activity", "startControl:");
        }
        synchronized (this) {
            try {
                if (this.W4) {
                    f9();
                } else {
                    wa();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X9() {
        com.hy.syma.helper.k.a().b(new Thread(new d0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y6() {
        if (!this.J4.b()) {
            this.O1.setVisibility(4);
            return;
        }
        if (this.E4.getLowBat() == 1) {
            if (this.E4.getArmed() == 2) {
                this.O1.setVisibility(0);
                this.P1.setText(R.string.low_bat_tips1_pre);
                return;
            }
            return;
        }
        if (this.E4.getLowBat() != 2) {
            this.O1.setVisibility(4);
        } else if (this.E4.getArmed() == 2) {
            this.O1.setVisibility(0);
            this.P1.setText(R.string.low_bat_tips2_pre);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] Y8(int i7, int i8) {
        Log.i("Main70Activity", "对象池 创建yuvFactory");
        return new byte[((i7 * i8) * 3) / 2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y9() {
        if (this.f3761p4) {
            return;
        }
        if (Y8 == 1 && this.j7.hasMessages(34)) {
            this.j7.removeMessages(34);
            this.f3777s2.setVisibility(4);
        }
        this.I3.setVisibility(0);
        this.j7.postDelayed(new t(), 2000L);
        this.f3761p4 = true;
        o9(7);
        C9(4);
        this.f3788u1.setIntercept(true);
        H9(3);
        this.A1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z8(int i7) {
        z9(i7, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int a7(int r6) {
        /*
            r5 = this;
            com.hy.syma.helper.SettingHelper r0 = r5.N4
            boolean r0 = r0.b0()
            com.hy.syma.helper.SettingHelper r1 = r5.N4
            int r1 = r1.c0()
            d4.k r2 = r5.f3707g4
            if (r2 == 0) goto L2b
            if (r0 == 0) goto L19
            r2.dismiss()
            r2 = 0
            r5.f3707g4 = r2
            goto L2b
        L19:
            r3 = -1
            if (r1 == r3) goto L20
            r3 = 2131820576(0x7f110020, float:1.927387E38)
            goto L23
        L20:
            r3 = 2131820575(0x7f11001f, float:1.9273869E38)
        L23:
            r2.m()
            d4.k r2 = r5.f3707g4
            r2.k(r3)
        L2b:
            com.hy.syma.helper.SettingHelper r2 = r5.N4
            com.hy.syma.model.b r2 = r2.h()
            r3 = 4
            if (r2 == 0) goto L65
            com.hy.syma.helper.SettingHelper r2 = r5.N4
            com.hy.syma.model.b r2 = r2.h()
            boolean r2 = r2.n()
            if (r2 == 0) goto L65
            com.hy.syma.helper.SettingHelper r2 = r5.N4
            com.hy.syma.model.b r2 = r2.h()
            boolean r2 = r2.p()
            r4 = 2131820574(0x7f11001e, float:1.9273867E38)
            if (r2 == 0) goto L67
            if (r6 == 0) goto L54
            r2 = 7
            if (r6 != r2) goto L67
        L54:
            if (r0 == 0) goto L62
            android.content.res.Resources r0 = r5.getResources()
            java.lang.String r0 = r0.getString(r4)
            r5.S9(r0)
            goto L92
        L62:
            if (r1 < 0) goto L65
            goto L92
        L65:
            r6 = r3
            goto L92
        L67:
            com.hy.syma.helper.SettingHelper r2 = r5.N4
            com.hy.syma.model.b r2 = r2.h()
            boolean r2 = r2.t()
            if (r2 == 0) goto L88
            r2 = 5
            if (r6 != r2) goto L88
            if (r0 == 0) goto L85
            android.content.res.Resources r6 = r5.getResources()
            java.lang.String r6 = r6.getString(r4)
            r5.S9(r6)
        L83:
            r6 = r2
            goto L92
        L85:
            if (r1 < 0) goto L65
            goto L83
        L88:
            r0 = 8
            if (r6 != r0) goto L8e
            r6 = r0
            goto L92
        L8e:
            r0 = 1
            if (r6 != r0) goto L92
            goto L65
        L92:
            boolean r0 = com.hy.syma.activity.Main70Activity.V8
            if (r0 == 0) goto Lac
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "followState:"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "Main70Activity"
            android.util.Log.w(r1, r0)
        Lac:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.Main70Activity.a7(int):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] a9() {
        return new byte[819200];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aa(int i7, int i8, int i9) {
        com.hy.syma.helper.k.a().b(new Thread(new f0(i7, i8, i9)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b7(int i7, int i8, boolean z7) {
        if (V8) {
            Log.i("Main70Activity", "chooseControlMode:" + i7 + " visible:" + i8);
        }
        int i9 = z7 ? 0 : 4;
        if (i7 != 2) {
            return;
        }
        if (i9 == 0) {
            this.O2.setDoubleHideMode(false);
        }
        this.O2.setVisibility(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b9(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            k9(0);
        } else if (motionEvent.getAction() == 1) {
            k9(50);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ba(int i7, int i8, int i9) {
        com.hy.syma.helper.k.a().b(new Thread(new e0(i7, i8, i9)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c9(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            k9(100);
        } else if (motionEvent.getAction() == 1) {
            k9(50);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ca(boolean z7) {
        if (V8) {
            Log.d("Main70Activity", "startTakePhotoThread:" + this.f3786t5 + " / " + this.N4.j() + " / " + z7);
        }
        if (this.f3786t5 || this.f3731k4 || t4.s.b()) {
            return;
        }
        this.f3818y4.setPhoto(1);
        i9();
        this.j7.sendEmptyMessageDelayed(84, 500L);
        if (this.E4.getArmed() == 2) {
            this.U5++;
        }
        if (z7()) {
            this.j7.sendEmptyMessageDelayed(130, 3000L);
            this.f3786t5 = true;
            if (!this.f3683c7.i0() || !z7 || (this.O4.h() == 2 && this.O4.e() == 100105.0f)) {
                if (this.O4.h() == 6) {
                    if (!z7 || !this.N4.j()) {
                        ga(t3.c.VID_ENC_CAPTURE, -1);
                    }
                } else if (this.O4.h() == 7 || this.O4.h() == 9) {
                    ga(t3.c.VID_ENC_CAPTURE, -1);
                } else if (this.O4.h() != 0 && !z7) {
                    ga(t3.c.VID_ENC_CAPTURE, -1);
                }
            }
            d1 d1Var = new d1();
            this.l7 = d1Var;
            this.f3811x4.b(d1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d9() {
        this.M0.l(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void da(t3.c cVar, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new c0(cVar, i7)));
    }

    private void e9(int i7, String str, boolean z7) {
        String str2;
        if (!this.f3683c7.i0()) {
            SDLActivity.liveInit(i7, z7);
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
        this.f3683c7.b0(1, str2);
    }

    public static void ea(r4.c cVar) {
        com.hy.syma.helper.k.a().b(new Thread(new a0(cVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double f7(double d8, double d9, double d10, double d11) {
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
    public void f9() {
        if (W8 != null || this.O4 == null) {
            if (V8) {
                Log.e("Main70Activity", "mCodec not null");
                return;
            }
            return;
        }
        V9();
        com.hy.syma.model.b bVar = this.O4;
        boolean z7 = bVar == null || !bVar.s();
        if (this.Z3 && this.O4.h() != 4) {
            e9(3, "192.168.100.1", z7);
            return;
        }
        com.hy.syma.model.b bVar2 = this.O4;
        if (bVar2 == null || bVar2.h() != 4) {
            e9(0, "192.168.100.1", z7);
        } else {
            e9(1, "192.168.100.1", z7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fa() {
        if (V8) {
            Log.i("Main70Activity", "startTcpInitThread " + this.V4 + " " + isLandscape() + " " + z7() + " " + this.f3726j5);
        }
        if (z7()) {
            return;
        }
        if (V8) {
            Log.d("Main70Activity", "startTcpInitThread stopControl");
        }
        e1 e1Var = this.K4;
        if (e1Var != null) {
            if (e1Var.a()) {
                this.K4.b(true);
                this.K4 = null;
            }
            la();
        }
        if (V8) {
            Log.i("Main70Activity", "startTcpInitThread start");
        }
        e1 e1Var2 = new e1();
        this.K4 = e1Var2;
        e1Var2.start();
    }

    private void g7(Bundle bundle) {
        if (bundle != null) {
            this.f3804w4 = bundle;
        } else if (getIntent().getExtras() != null) {
            this.f3804w4 = getIntent().getExtras();
        }
        Bundle bundle2 = this.f3804w4;
        if (bundle2 != null) {
            Y8 = !bundle2.getBoolean("extra_mode") ? 1 : 0;
        }
        if (V8) {
            Log.d("Main70Activity", "followMode；" + Y8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g9() {
        if (W8 != null) {
            if (V8) {
                Log.d("Main70Activity", "liveStop");
            }
            SDLActivity.liveShutDown();
            try {
                this.f3813x6 = 0L;
                ka();
            } catch (Exception e8) {
                e8.printStackTrace();
                if (V8) {
                    Log.d("Main70Activity", "top:" + e8.toString());
                }
                W8 = null;
            }
            if (V8) {
                Log.d("Main70Activity", "liveStop end");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ga(t3.c cVar, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new z(cVar, i7)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h7(int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new r(i8, i7)));
    }

    private void h9() throws Throwable {
        this.L4 = true;
        PackageInfo packageInfoB = t4.a0.b(this);
        String str = (((("APP名称：" + getString(packageInfoB.applicationInfo.labelRes) + "; 版本号：" + packageInfoB.versionName + "\n") + "手机型号：" + t4.a0.a() + " " + t4.a0.c() + "; 系统版本号：" + t4.a0.d() + "\n") + "WiFi名称：" + com.hy.syma.helper.l.h(this).l().getSSID() + "\n") + "飞机型号：" + this.N4.x() + "(" + this.N4.z() + ")\n") + "图传板版本号：" + this.N4.B() + "; 标示序列号：" + this.N4.f0() + "\n";
        Log.i("loadInitInfo", str);
        t4.z.b(t4.f.p(this).m(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ha(t3.c cVar, int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new h0(cVar, i7, i8)));
    }

    private void ia(t3.c cVar, String str, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new g0(cVar, str, i7)));
    }

    private List j7() {
        if (V8) {
            Log.i("Main70Activity", "getSupportColorFormat :" + MediaCodecList.getCodecCount());
        }
        int codecCount = MediaCodecList.getCodecCount();
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < codecCount; i7++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i7);
            if (!codecInfoAt.isEncoder()) {
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                for (int i8 = 0; i8 < supportedTypes.length; i8++) {
                    if (supportedTypes[i8].equals("video/hevc") || supportedTypes[i8].equals("video/avc")) {
                        arrayList.add(codecInfoAt.getName());
                        if (V8) {
                            Log.i("Main70Activity", " " + codecInfoAt.getName() + " supporting video/hevc");
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private void ja() {
        if (this.f3755o4) {
            return;
        }
        if (Y8 == 1 && this.j7.hasMessages(34)) {
            this.j7.removeMessages(34);
            this.f3777s2.setVisibility(4);
        }
        this.f3755o4 = true;
        SDLActivity.setSplitScreen(true);
        o9(7);
        C9(4);
        this.f3788u1.setIntercept(true);
        this.f3711h2.setSelected(true);
        H9(3);
        O0().H(1);
    }

    private void ka() {
        w3.a aVar = this.f3666a4;
        if (aVar != null) {
            aVar.e();
            this.f3666a4 = null;
        }
        Thread thread = this.f3673b4;
        if (thread != null) {
            thread.interrupt();
            try {
                this.f3673b4.join();
                this.f3673b4 = null;
            } catch (InterruptedException e8) {
                throw new RuntimeException(e8);
            }
        }
        MediaCodec mediaCodec = W8;
        if (mediaCodec != null) {
            mediaCodec.stop();
            W8.release();
            W8 = null;
        }
    }

    private int[] l7(int i7, int i8) {
        int i9;
        int i10;
        if (this.f3690d7 || !this.N6) {
            i9 = this.f5910l;
            i10 = this.f5911m;
        } else {
            i10 = this.f5911m;
            i9 = (int) (((i10 * i7) * 1.0f) / i8);
            int i11 = this.f5910l;
            if (i11 <= i9) {
                if (i11 < i9) {
                    i10 = (int) (((i8 * i11) / i7) * 1.0f);
                }
                i9 = i11;
            }
        }
        return new int[]{i9, i10};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void la() {
        try {
            if (this.W4) {
                g9();
            } else {
                xa();
            }
            s9();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m7() {
        new Thread(new x0()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ma() {
        Y8 = 1;
        b7(this.M4, 1, this.F5);
        H9(Y8);
        if (this.j7.hasMessages(34)) {
            this.j7.removeMessages(34);
            this.f3777s2.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n7(boolean z7) {
        this.f3677c1.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void na() {
        if (this.f3761p4) {
            this.f3761p4 = false;
            this.I3.setVisibility(8);
            C9(0);
            this.f3788u1.setIntercept(false);
            H9(Y8);
            this.A1.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o9(int i7) {
        if (i7 == 1) {
            if (this.f3801w1.getVisibility() == 0) {
                this.f3801w1.setVisibility(4);
                this.Y0.setSelected(false);
                this.f5915q = false;
                return;
            } else {
                this.f3801w1.setVisibility(0);
                this.Y0.setSelected(true);
                this.f3808x1.setVisibility(4);
                this.f5915q = true;
                return;
            }
        }
        if (i7 == 2) {
            if (this.f3808x1.getVisibility() == 0) {
                this.f3808x1.setVisibility(4);
                return;
            }
            this.f3808x1.setVisibility(0);
            this.A5 = true;
            this.f3728k1.setSelected(true);
            this.f3734l1.setSelected(false);
            this.f3801w1.setVisibility(4);
            return;
        }
        if (i7 == 3) {
            this.f3801w1.setVisibility(4);
            this.f3808x1.setVisibility(4);
        } else if (i7 == 4) {
            this.f3801w1.setVisibility(4);
            this.f3808x1.setVisibility(4);
        } else {
            if (i7 != 7) {
                return;
            }
            this.f3801w1.setVisibility(4);
            this.f3808x1.setVisibility(4);
        }
    }

    private void oa() {
        this.soundPoolHelper.o();
        N9(R.string.surround_exit);
        this.f3818y4.setGpsMode(1);
        i9();
        this.j7.sendEmptyMessageDelayed(65, 1000L);
        t4.d0.e(this, R.string.cancel_circle);
        this.f3746n1.setImageResource(R.drawable.src_790_menu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:364:0x09ad  */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z8(android.view.View r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.Main70Activity.z8(android.view.View):void");
    }

    private void p7() {
        HandlerThread handlerThread = new HandlerThread("HeadPresenter.AccessoryHandlerThread");
        handlerThread.start();
        this.u7 = new Handler(handlerThread.getLooper(), new w0());
    }

    private void pa() {
        if (this.E4.getFlyMode() == 4) {
            this.f3818y4.setGpsMode(1);
            i9();
            this.j7.sendEmptyMessageDelayed(65, 1000L);
        }
        if (this.f3801w1.getVisibility() == 0) {
            o9(1);
            this.X6 = false;
            this.f3663a1.setSelected(false);
            this.f3816y2.setEnabled(true);
            this.f3678c2.setEnabled(true);
            this.f3706g3.setEnabled(true);
        }
        this.f3746n1.setImageResource(R.drawable.src_790_menu);
    }

    private void q7(Bundle bundle) {
        x7();
        this.S = (TextView) findViewById(R.id.find_btn);
        G0();
        s7();
        t7();
        u7();
        this.f3788u1.setOnTouchListener(this.f7);
        MapBaseActivity.f5897b0 = true;
        this.f3722j1.setCanTouch(true);
        this.f3722j1.setOnSeekBarChangeListener(new MainVerticalSeekBar.b() { // from class: com.hy.syma.activity.h2
            @Override // com.hy.syma.view.MainVerticalSeekBar.b
            public final void a(int i7) {
                this.f5088a.Z8(i7);
            }
        });
    }

    private void qa() {
        this.f3746n1.setImageResource(R.drawable.src_790_menu);
        this.I4.q();
        this.B5 = false;
        this.I4.E();
        this.f3818y4.setGpsMode(1);
        i9();
        this.j7.sendEmptyMessageDelayed(65, 1000L);
        t4.d0.e(this, R.string.cancel_gps_follow);
    }

    private void r7() {
        Supplier supplier = new Supplier() { // from class: com.hy.syma.activity.j4
            @Override // java.util.function.Supplier
            public final Object get() {
                return Main70Activity.a9();
            }
        };
        com.hy.syma.helper.h hVar = this.f3781s6;
        if (hVar != null) {
            hVar.b();
        }
        this.f3781s6 = new com.hy.syma.helper.h(supplier, 5, 10, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r9() {
        if (V8) {
            Log.i("Main70Activity", "mWakeLock previewStart ");
        }
        ViewGroup.LayoutParams layoutParamsA = t4.f0.a(this, this.f5908j);
        SDLActivity.setRect(0, 0, layoutParamsA.width, layoutParamsA.height);
        if (this.I6 == null) {
            if (this.j7.hasMessages(3)) {
                this.j7.removeMessages(3);
            }
            this.j7.sendEmptyMessage(3);
            i9();
            SDLMain sDLMain = new SDLMain(Y8);
            this.I6 = sDLMain;
            sDLMain.start();
            this.f3715h6 = this.f3667a5;
            this.f3721i6 = this.f3674b5;
            if (V8) {
                Log.d("Main70Activity", "onSetYuvBuffer changeInputSize previewStart--------------");
            }
            int[] iArrL7 = l7(this.f3667a5, this.f3674b5);
            int i7 = iArrL7[0];
            int i8 = iArrL7[1];
            if (V8) {
                Log.d("Main70Activity", "onSetYuvBuffer changeInputSize previewStart:" + this.f3715h6 + "; height:" + this.f3721i6 + " surfaceWidth:" + i7 + " " + i8);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, i8, 17);
            if (this.N6 || this.f3690d7) {
                H9(10);
            } else {
                H9(Y8);
            }
            k.b bVar = new k.b();
            bVar.f8632c = 8;
            bVar.f8631b = 8;
            bVar.f8630a = 8;
            bVar.f8633d = 8;
            bVar.f8651v = true;
            this.O6 = W0(new q3.a(SDLActivity.getContext(), null), bVar, new int[]{this.f3667a5, this.f3674b5, i7, i8});
            Log.i("Main70Activity", "live555 surfaceWidth:" + i7 + "; width:" + layoutParamsA.width + " " + this.f3667a5);
            this.O6.setLayoutParams(layoutParams);
            u3.a aVar = new u3.a(O0(), null, this.f5910l, this.f5911m);
            this.P6 = aVar;
            aVar.b(new w());
            O0().J(new x());
            this.O6.setAlpha(0.0f);
            this.f5908j.addView(this.O6);
            if (!this.f5909k) {
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(new ViewGroup.MarginLayoutParams(this.f5908j.getLayoutParams()));
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.f5910l;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.f5911m;
                this.f5908j.setLayoutParams(layoutParams2);
                this.f5909k = true;
            }
            O0().Q(this.f3775r6);
            if (O0() != null) {
                O0().I(this.f3676b7);
            }
            this.E6 = true;
            this.J6.acquire();
            ga(t3.c.CMD_GET_VIDEO_STATUS, 0);
        }
        this.O6.setOnTouchListener(this.P6);
    }

    private void s7() {
        this.f3818y4.setAccelerate(128);
        this.f3818y4.setYaw(128);
        this.f3818y4.setPitch(128);
        this.f3818y4.setRoll(128);
        this.f3818y4.setSpeedLevel(0);
        b7(this.M4, Y8, this.F5);
    }

    private void s9() {
        u9(this.f3792u5, true, false, false);
        if (this.O6 != null) {
            Z0(false);
        }
        if (this.I6 != null) {
            try {
                SDLActivity.quitSDL();
                this.I6.join();
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            this.I6 = null;
        }
        if (this.J6.isHeld()) {
            this.J6.release();
        }
    }

    private void sa() {
        if (this.K4 == null) {
            if (V8) {
                Log.v("Main70Activity", "stopTcpInitThread xxxx");
            }
        } else {
            if (V8) {
                Log.v("Main70Activity", "stopTcpInitThread");
            }
            this.K4.b(true);
            this.K4 = null;
        }
    }

    private void t7() {
        this.f3741m2.u(0, 255);
        this.f3741m2.v(0, 255);
        this.f3774r5 = new u3.e(this.f3818y4);
        this.f3747n2.u(0, 255);
        this.f3747n2.v(0, 255);
        u3.f fVar = new u3.f(this.f3818y4);
        this.f3768q5 = fVar;
        if (this.f3714h5) {
            this.f3741m2.setOnMoveChangeListener(fVar);
            this.f3747n2.setOnMoveChangeListener(this.f3774r5);
        } else {
            this.f3741m2.setOnMoveChangeListener(this.f3774r5);
            this.f3747n2.setOnMoveChangeListener(this.f3768q5);
        }
        this.f3741m2.setCanTouch(false);
        this.f3747n2.setCanTouch(false);
        this.O2.setLeftJoystickControlView(this.f3741m2);
        this.O2.setRightJoystickControlView(this.f3747n2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t9(boolean z7, boolean z8) {
        int[] iArr;
        if (z7()) {
            if (this.N4.j() && ((iArr = this.Q4) == null || (iArr[0] * 1.0f) / iArr[1] < 0.1d)) {
                this.j7.sendEmptyMessage(39);
                return;
            }
            if (this.f3731k4 || this.f3786t5 || t4.s.b()) {
                return;
            }
            this.f3731k4 = true;
            this.f3792u5 = z7;
            this.f3818y4.setVideo(1);
            i9();
            if (z8 && ((!this.f3683c7.i0() || !z7) && (!z7 || this.O4.h() == 7 || this.O4.h() == 9))) {
                ga(t3.c.VID_ENC_START, -1);
            }
            if (this.E4.getArmed() == 2) {
                this.T5++;
            }
            String strV = t4.f.p(getApplicationContext()).v(0);
            this.I5 = strV;
            if (strV == null) {
                this.j7.sendEmptyMessage(39);
                return;
            }
            if (!y7()) {
                if (this.f3690d7 || this.N6) {
                    this.f3763p6 = new x3.b(SDLActivity.getContext(), 720, 1280, false, null, null, this.f3676b7);
                } else {
                    this.f3763p6 = new x3.b(getApplicationContext(), 1280, 720, false, null, null, this.f3676b7);
                }
                O0().u(this.f3763p6);
                if (this.Y4) {
                    y3.c cVar = new y3.c();
                    this.Z4 = cVar;
                    cVar.execute(new Void[0]);
                }
                com.hy.syma.model.b bVar = this.O4;
                this.f3664a2.setText(getString(R.string.record_roll_tips, (bVar == null || bVar.e() < 10008.0f) ? "720P" : "2K"));
                this.f3664a2.g();
                this.f3785t4 = 0;
                this.j7.sendEmptyMessageDelayed(1, 1000L);
                this.f3705g2.setSelected(true);
                if (this.N4.j()) {
                    this.f3795v2.setText("TF:" + t4.c0.m(this.f3785t4));
                } else {
                    this.f3795v2.setText(t4.c0.m(this.f3785t4));
                }
                this.f3795v2.setVisibility(0);
                return;
            }
            this.f3700f3.setImageResource(R$drawable.btn_video_suspended_pre);
            Context applicationContext = getApplicationContext();
            com.hy.syma.model.l lVar = this.G6;
            this.f3763p6 = new x3.b(applicationContext, 1280, 720, lVar != null, lVar, null, this.f3676b7);
            O0().u(this.f3763p6);
            this.f3785t4 = 0;
            this.j7.sendEmptyMessageDelayed(1, 1000L);
            if (this.N4.j()) {
                this.f3802w2.setText("TF:" + t4.c0.m(this.f3785t4));
            } else {
                this.f3802w2.setText(t4.c0.m(this.f3785t4));
            }
            this.f3802w2.setVisibility(0);
            if (this.G6 != null) {
                Log.e("Main70Activity", "mediaCodecManager:" + this.G6.toString());
                if (this.H6) {
                    this.Y2.setText(t4.c0.m(0));
                    this.Z2.setText(t4.c0.m(this.G6.c()));
                    this.X2.setMax(this.G6.c());
                } else {
                    this.Y2.setText(this.G6.g() + "s");
                    this.Z2.setText(this.G6.g() + "s");
                    this.X2.setMax(this.G6.g());
                }
                this.f3675b6.c(this.G6.b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ta() {
        this.f3767q4 = false;
        b7(this.M4, Y8, this.F5);
        H9(Y8);
        o9(7);
        this.I4.F(false);
    }

    private void u7() {
        this.f3778s3.o(0, 255);
        this.f3778s3.setCanTouch(true);
        this.f3778s3.setOnMoveChangeListener(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u9(boolean z7, boolean z8, boolean z9, boolean z10) {
        Log.i("Main70Activity", "recordStop:" + z8 + " " + z9 + " " + z10);
        if (this.f3731k4) {
            this.f3818y4.setVideo(0);
            i9();
            if (z8 && ((!this.f3683c7.i0() || !z7) && (!z7 || this.O4.h() == 7 || this.O4.h() == 9))) {
                ga(t3.c.VID_ENC_STOP, -1);
            }
            this.f3731k4 = false;
            this.f3749n4 = false;
            O0().v();
            if (!y7()) {
                y3.c cVar = this.Z4;
                if (cVar != null) {
                    cVar.b(false);
                }
                this.j7.removeMessages(1);
                this.f3705g2.setSelected(false);
                this.f3795v2.setText(t4.c0.m(this.f3785t4));
                this.f3795v2.setVisibility(4);
                SettingHelper.O(SDLActivity.getContext()).j1(new ArrayList());
                return;
            }
            this.f3700f3.setImageResource(R$drawable.btn_video_suspended);
            this.j7.removeMessages(1);
            this.f3675b6.b();
            this.Y2.setText(t4.c0.m(0));
            this.Z2.setText(t4.c0.m(0));
            this.f3802w2.setText(t4.c0.m(this.f3785t4));
            this.f3802w2.setVisibility(4);
            this.X2.setProgress(0);
            if (z10) {
                return;
            }
            d4.t0 t0Var = new d4.t0();
            this.f3709g6 = t0Var;
            t0Var.m(z9);
            this.f3709g6.l(new i0());
            Bundle bundle = new Bundle();
            bundle.putString("extra_dialog_title_key", getResources().getString(R.string.saving));
            bundle.putBoolean("extra_dialog_cancelable", false);
            this.f3709g6.setArguments(bundle);
            this.f3709g6.show(getSupportFragmentManager(), d4.u0.class.getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ua() {
        if (this.f3755o4) {
            this.f3755o4 = false;
            SDLActivity.setSplitScreen(false);
            this.f3711h2.setSelected(false);
            C9(0);
            this.f3788u1.setIntercept(false);
            H9(Y8);
            O0().H(0);
        }
    }

    private void v7() {
        if (this.K0 == null) {
            d4.e0 e0Var = new d4.e0(this);
            this.K0 = e0Var;
            e0Var.i(this.f5905g);
            this.K0.l(new m0());
            this.K0.p(new n0());
            this.K0.o(new z0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void va(int i7) {
        if (i7 == 0) {
            this.E5 = true;
            this.f3780s5 = true;
            this.f3727j6 = 1;
        } else if (i7 == 1) {
            com.hy.syma.model.b bVar = this.O4;
            if (bVar == null || bVar.e() <= 10007.0f || !this.O4.q()) {
                this.f3727j6 = 0;
            } else {
                this.f3751n6 = true;
                this.f3727j6 = 2;
            }
            this.E5 = true;
            this.f3780s5 = false;
        } else if (i7 == 2) {
            this.f3751n6 = true;
            this.f3780s5 = false;
            this.f3727j6 = 0;
        } else if (i7 == 3) {
            this.f3751n6 = false;
            this.f3780s5 = false;
            this.f3727j6 = 0;
        }
        ia(t3.c.PERSPECTIVE, "csi_num", this.f3727j6);
        this.N4.N0(this.f3727j6);
        if (this.O4.e() < 10007.0f) {
            this.f3787t6 = -1L;
        }
    }

    private void w7() {
        int iG = this.N4.g();
        this.f3727j6 = iG;
        this.f3780s5 = iG == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w9() {
        this.J3.setShowGrids(this.N4.J());
        this.J3.setShowX(this.N4.L());
        this.J3.setShowStar(this.N4.K());
        if (this.J3.b()) {
            this.J3.setVisibility(0);
        } else {
            this.J3.setVisibility(4);
        }
    }

    private void wa() {
        if (V8) {
            Log.i("Main70Activity", "udpStart");
        }
        s4.a aVar = new s4.a(this);
        this.f3719i4 = aVar;
        aVar.start();
    }

    private void x7() {
        this.f5903e = (ConstraintLayout) findViewById(R.id.map_parent_layout);
        this.f5904f = (ConstraintLayout) findViewById(R.id.video_layout);
        this.f5907i = (ConstraintLayout) findViewById(R.id.main_control_layout);
        this.f5908j = (FrameLayout) findViewById(R.id.main_layout);
        this.A = (ConstraintLayout.LayoutParams) this.f5903e.getLayoutParams();
        this.B = (ConstraintLayout.LayoutParams) this.f5904f.getLayoutParams();
        this.f5906h = (ConstraintLayout) findViewById(R.id.sd_info_layout);
        this.T = (ImageView) findViewById(R.id.show_radar_iv);
        if (this.N4.f()) {
            this.f3664a2.g();
        } else {
            this.f3664a2.setVisibility(8);
        }
        this.F2.setOnLongClickListener(new a1());
        this.f3684d1.setStyle(1);
        this.f3684d1.setDroneRes(R$drawable.hs790_control_gesture1);
        this.f3817y3.setOnTouchListener(new b1());
        this.f3824z3.setOnTouchListener(new c1());
        this.W3.setMax(85);
        this.f3796v3.setOnLongClickListener(new a());
        this.T3.setOnTouchListener(new View.OnTouchListener() { // from class: com.hy.syma.activity.m4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f5166a.b9(view, motionEvent);
            }
        });
        this.U3.setOnTouchListener(new View.OnTouchListener() { // from class: com.hy.syma.activity.n4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f5182a.c9(view, motionEvent);
            }
        });
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("30m");
        arrayList.add("40m");
        arrayList.add("50m");
        arrayList.add("60m");
        arrayList.add("70m");
        arrayList.add("80m");
        arrayList.add("90m");
        arrayList.add("100m");
        this.C3.setData(arrayList);
        this.C3.setDefault(0);
        this.C3.setItemNumber(3);
    }

    private void x9() {
        this.f3755o4 = false;
    }

    private void xa() {
        if (this.f3719i4 != null) {
            if (V8) {
                Log.i("Main70Activity", "udpStop");
            }
            this.f3719i4.b(null);
            this.f3719i4.c();
            this.f3719i4 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y7() {
        return this.f3766q3.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y9() {
        String str;
        if (this.L5 == null || this.O5 <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.P5 = jCurrentTimeMillis;
        int i7 = (int) ((jCurrentTimeMillis - this.O5) / 1000);
        if (i7 >= 10) {
            this.L5.r(l0() + "," + m0());
            this.L5.p(this.N5);
            new f4.i(this.N5).e(this.M5);
            v3.a aVar = this.G5;
            v3.b bVar = this.L5;
            int i8 = i7 / 60;
            if (i8 > 0) {
                str = "" + i8;
            } else {
                str = "1";
            }
            aVar.d(bVar, str, this.Q5, this.R5, this.S5, this.U5, this.T5, this.N4.b());
        }
        this.L5 = null;
        this.O5 = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z7() {
        return (this.f3713h4 == null && this.I6 == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void za() {
        int i7;
        if (!this.N4.B0() || (i7 = this.Z6) < 0) {
            this.V2.setText("");
        } else {
            this.V2.setText(((String) this.Y6.get(i7)).substring(0, ((String) this.Y6.get(this.Z6)).indexOf("(")));
        }
    }

    @Override // j4.b
    public void A(FlyReceiveGPSInfo flyReceiveGPSInfo) {
        if (this.G4.equals(flyReceiveGPSInfo)) {
            return;
        }
        if (flyReceiveGPSInfo.getAirplaneLon() != this.G4.getAirplaneLon() || flyReceiveGPSInfo.getAirplaneLat() != this.G4.getAirplaneLat()) {
            this.G4.setAirplaneLon(flyReceiveGPSInfo.getAirplaneLon());
            this.G4.setAirplaneLat(flyReceiveGPSInfo.getAirplaneLat());
            this.j7.sendEmptyMessage(27);
        }
        if (flyReceiveGPSInfo.getAirplaneHomeLon() != this.G4.getAirplaneHomeLon() || flyReceiveGPSInfo.getAirplaneHomeLat() != this.G4.getAirplaneHomeLat()) {
            this.G4.setAirplaneHomeLon(flyReceiveGPSInfo.getAirplaneHomeLon());
            this.G4.setAirplaneHomeLat(flyReceiveGPSInfo.getAirplaneHomeLat());
            this.j7.obtainMessage(StatusLine.HTTP_TEMP_REDIRECT, this.G4.getAirplaneHomeLat(), this.G4.getAirplaneHomeLon()).sendToTarget();
        }
        if (flyReceiveGPSInfo.getAltitude() != this.G4.getAltitude()) {
            this.G4.setAltitude(flyReceiveGPSInfo.getAltitude());
            FlyReceiveInfo2 flyReceiveInfo2 = this.F4;
            if (flyReceiveInfo2 != null && flyReceiveInfo2.getIsSuperDisAndAlt() != 1) {
                this.j7.sendEmptyMessage(103);
            }
        }
        if (flyReceiveGPSInfo.getVelocity() != this.G4.getVelocity()) {
            this.G4.setVelocity(flyReceiveGPSInfo.getVelocity());
            FlyReceiveInfo2 flyReceiveInfo22 = this.F4;
            if (flyReceiveInfo22 != null && flyReceiveInfo22.getIsSuperDisAndAlt() != 1) {
                this.j7.sendEmptyMessage(105);
            }
        }
        if (flyReceiveGPSInfo.getDistance() != this.G4.getDistance()) {
            this.G4.setDistance(flyReceiveGPSInfo.getDistance());
            FlyReceiveInfo2 flyReceiveInfo23 = this.F4;
            if (flyReceiveInfo23 != null && flyReceiveInfo23.getIsUseLongDis() != 1 && this.F4.getIsSuperDisAndAlt() != 1) {
                this.j7.sendEmptyMessage(104);
            }
        }
        if (flyReceiveGPSInfo.getSpeed() != this.G4.getSpeed()) {
            this.G4.setSpeed(flyReceiveGPSInfo.getSpeed());
            FlyReceiveInfo2 flyReceiveInfo24 = this.F4;
            if (flyReceiveInfo24 == null || flyReceiveInfo24.getIsUseLongDis() == 1 || this.F4.getIsSuperDisAndAlt() == 1) {
                return;
            }
            this.j7.sendEmptyMessage(112);
        }
    }

    public void A9(int i7) {
        k7(this.f3762p5).setSelected(false);
        k7(i7).setSelected(true);
        this.f3762p5 = i7;
        if (i7 == 1) {
            this.B3.setText(R.string.dis2);
            this.C3.setVisibility(0);
        } else if (i7 == 2) {
            this.B3.setText(R.string.height2);
            this.C3.setVisibility(0);
        } else {
            if (i7 != 3) {
                return;
            }
            this.B3.setText("");
            this.C3.setVisibility(4);
        }
    }

    @Override // j4.c
    public void B(int i7, int i8) {
        if (V8) {
            Log.d("Main70Activity", "onPalmResult " + i7 + " " + i8);
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void B0() {
        if (!MapBaseActivity.f5897b0 || t4.s.a()) {
            return;
        }
        boolean z7 = !MapBaseActivity.f5897b0;
        MapBaseActivity.f5897b0 = z7;
        W(z7);
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void C0() {
        Log.i("Main70Activity", "switchToMinMap: " + MapBaseActivity.f5897b0);
        if (MapBaseActivity.f5897b0 || t4.s.a()) {
            return;
        }
        boolean z7 = !MapBaseActivity.f5897b0;
        MapBaseActivity.f5897b0 = z7;
        W(z7);
        if (this.X6) {
            o9(7);
            this.f3663a1.setSelected(false);
            this.f3816y2.setEnabled(true);
            this.f3678c2.setEnabled(true);
            this.f3706g3.setEnabled(true);
        }
        C9(0);
    }

    public void Ca(int[] iArr) {
        MainVerticalSeekBar2 mainVerticalSeekBar2 = this.W3;
        mainVerticalSeekBar2.setProgress(mainVerticalSeekBar2.getMax() - (iArr[1] / 100));
    }

    @Override // j4.d
    public void D(int i7) {
    }

    @Override // j4.b
    public void E(FlyReceiveInfo2 flyReceiveInfo2) {
        if (this.j7 != null) {
            if (flyReceiveInfo2.getBatPer() > 0 && flyReceiveInfo2.getBatPer() != this.F4.getBatPer()) {
                B9(281, Integer.valueOf(flyReceiveInfo2.getBatPer()));
                this.F4.setBatPer(flyReceiveInfo2.getBatPer());
            }
            if (flyReceiveInfo2.getUnlockFlowMode() != this.F4.getUnlockFlowMode()) {
                this.F4.setUnlockFlowMode(flyReceiveInfo2.getUnlockFlowMode());
                B9(29, 0);
            }
            if (this.F4.getLongDisMode() != flyReceiveInfo2.getLongDisMode()) {
                this.F4.setLongDisMode(flyReceiveInfo2.getLongDisMode());
                B9(43, 0);
            }
            if (this.F4.getRtlStep() != flyReceiveInfo2.getRtlStep()) {
                this.F4.setRtlStep(flyReceiveInfo2.getRtlStep());
                B9(304, Integer.valueOf(flyReceiveInfo2.getRtlStep()));
            }
            if (this.F4.getRmoteVol() != flyReceiveInfo2.getRmoteVol()) {
                this.F4.setRmoteVol(flyReceiveInfo2.getRmoteVol());
                B9(275, Integer.valueOf(flyReceiveInfo2.getRmoteVol()));
            }
            if (flyReceiveInfo2.getIsUseLongDis() != this.F4.getIsUseLongDis()) {
                this.F4.setIsUseLongDis(flyReceiveInfo2.getIsUseLongDis());
            }
            if (flyReceiveInfo2.getIsSuperDisAndAlt() != this.F4.getIsSuperDisAndAlt()) {
                this.F4.setIsSuperDisAndAlt(flyReceiveInfo2.getIsSuperDisAndAlt());
            }
            if (this.F4.getIsUseLongDis() == 1 && this.F4.getIsSuperDisAndAlt() != 1 && flyReceiveInfo2.getDistance() != this.F4.getDistance()) {
                this.F4.setDistance(flyReceiveInfo2.getDistance());
                B9(276, new float[]{this.F4.getDistance() * 1.0f, this.G4.getSpeed() / 10.0f});
            }
            if (this.F4.getIsSuperDisAndAlt() == 1 && flyReceiveInfo2.getSuperDis() != this.F4.getSuperDis()) {
                this.F4.setSuperDis(flyReceiveInfo2.getSuperDis());
                B9(276, new float[]{this.F4.getSuperDis() * 1.0f, this.G4.getSpeed() / 10.0f});
            }
            if (this.F4.getIsSuperDisAndAlt() == 1 && flyReceiveInfo2.getSuperAlt() != this.F4.getSuperAlt()) {
                this.F4.setSuperAlt(flyReceiveInfo2.getSuperAlt());
                B9(277, new float[]{this.F4.getSuperAlt() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED, this.G4.getVelocity() / 10.0f});
            }
            if (this.F4.getHeight() != flyReceiveInfo2.getHeight() && this.F4.getIsSuperDisAndAlt() != 1) {
                this.F4.setHeight(flyReceiveInfo2.getHeight());
                B9(277, new float[]{this.F4.getHeight() - 100, this.G4.getVelocity() / 10.0f});
            }
            if (this.F4.getGpsQuality() != flyReceiveInfo2.getGpsQuality()) {
                this.F4.setGpsQuality(flyReceiveInfo2.getGpsQuality());
            }
            if (this.F4.getMagInterference() != flyReceiveInfo2.getMagInterference()) {
                int magInterference = flyReceiveInfo2.getMagInterference();
                if (magInterference >= 220) {
                    if (!this.j7.hasMessages(148)) {
                        this.j7.sendEmptyMessageDelayed(148, 5000L);
                    }
                } else if (this.j7.hasMessages(148)) {
                    this.j7.removeMessages(148);
                }
                B9(293, Integer.valueOf(magInterference));
                if (magInterference <= 100 || magInterference <= 200) {
                    B9(294, Integer.valueOf(R$drawable.mag_green));
                } else if (magInterference <= 300) {
                    B9(294, Integer.valueOf(R$drawable.mag_orange));
                } else if (magInterference > 300) {
                    B9(294, Integer.valueOf(R$drawable.mag_red));
                }
                this.F4.setMagInterference(magInterference);
            }
            if (this.F4.getOADis() != flyReceiveInfo2.getOADis()) {
                this.F4.setOADis(flyReceiveInfo2.getOADis());
            }
            if (flyReceiveInfo2.getSportMode() != this.F4.getSportMode()) {
                this.F4.setSportMode(flyReceiveInfo2.getSportMode());
                B9(291, Integer.valueOf(this.F4.getOAWarn()));
            }
            if (this.F4.getOAWarn() != flyReceiveInfo2.getOAWarn()) {
                this.F4.setOAWarn(flyReceiveInfo2.getOAWarn());
                B9(291, Integer.valueOf(this.F4.getOAWarn()));
            }
            if (flyReceiveInfo2.getFarFlySta() != this.F4.getFarFlySta()) {
                this.F4.setFarFlySta(flyReceiveInfo2.getFarFlySta());
                if (this.F4.getFarFlySta() == 1) {
                    B9(278, 0);
                } else {
                    B9(279, 0);
                    B9(151, 0);
                }
                this.j7.sendEmptyMessage(13);
            }
            if (flyReceiveInfo2.getSkyFlySta() != this.F4.getSkyFlySta()) {
                this.F4.setSkyFlySta(flyReceiveInfo2.getSkyFlySta());
                if (this.F4.getSkyFlySta() == 1) {
                    B9(278, 0);
                } else {
                    B9(279, 0);
                    B9(151, 0);
                }
                this.j7.sendEmptyMessage(13);
            }
            if (flyReceiveInfo2.getSpiralSta() != this.F4.getSpiralSta()) {
                this.F4.setSpiralSta(flyReceiveInfo2.getSpiralSta());
                if (this.F4.getSpiralSta() == 1) {
                    B9(278, 0);
                } else {
                    B9(279, 0);
                    B9(151, 0);
                }
                this.j7.sendEmptyMessage(13);
            }
            if (flyReceiveInfo2.getZoomInOut() != this.F4.getZoomInOut()) {
                this.F4.setZoomInOut(flyReceiveInfo2.getZoomInOut());
                B9(280, Integer.valueOf(flyReceiveInfo2.getZoomInOut()));
            }
            if (this.F4.getLow_bat_rtl() != flyReceiveInfo2.getLow_bat_rtl()) {
                this.F4.setLow_bat_rtl(flyReceiveInfo2.getLow_bat_rtl());
                B9(288, Integer.valueOf(this.F4.getLow_bat_rtl()));
            }
            if (this.F4.getLow_bat_land() != flyReceiveInfo2.getLow_bat_land()) {
                this.F4.setLow_bat_land(flyReceiveInfo2.getLow_bat_land());
                B9(289, Integer.valueOf(this.F4.getLow_bat_land()));
            }
            if (this.F4.getBat_extremely_low() != flyReceiveInfo2.getBat_extremely_low()) {
                this.F4.setBat_extremely_low(flyReceiveInfo2.getBat_extremely_low());
                B9(290, Integer.valueOf(this.F4.getBat_extremely_low()));
            }
        }
    }

    public void Ea(int i7) {
        if (i7 > -70) {
            this.E2.setImageResource(R$drawable.signal4g);
            return;
        }
        if (i7 > -85) {
            this.E2.setImageResource(R$drawable.signal3g);
            return;
        }
        if (i7 > -93) {
            this.E2.setImageResource(R$drawable.signal2y);
        } else if (i7 > -98) {
            this.E2.setImageResource(R$drawable.signal1r);
        } else {
            this.E2.setImageResource(R$drawable.signal0);
        }
    }

    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity
    public void F0(double d8, double d9) {
        String strE = t4.z.e(d8, 6);
        String strE2 = t4.z.e(d9, 6);
        int iA = (int) t4.n.a(d8, d9, h0(), i0());
        I9(4);
        this.f3742m3.setText("Lat:" + strE + " Lon:" + strE2 + " " + iA + "m");
    }

    @Override // j4.c
    public void G() {
        if (V8) {
            Log.i("Main70Activity", "Android_JNI_OnTakePhoto onTakePhoto " + this.U4 + " " + this.T4);
        }
    }

    @Override // j4.b
    public void H(byte[] bArr) {
        Handler handler = this.j7;
        if (handler != null) {
            handler.obtainMessage(273, 1, 0, bArr).sendToTarget();
        }
    }

    public void Ha(int i7, int i8) {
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
            this.f3718i3.setText(R.string.not_sd);
            return;
        }
        this.f3718i3.setText(str + "/" + str2);
    }

    @Override // j4.d
    public void I() {
        if (V8) {
            Log.w("Main70Activity", "onStartFollow");
        }
        this.j7.sendEmptyMessage(88);
    }

    public void I9(int i7) {
        this.f3697e7 = i7;
    }

    @Override // j4.b
    public void J(int i7) {
        this.f3818y4.setCircleFly(1);
        i9();
        this.j7.sendEmptyMessageDelayed(67, 1000L);
    }

    @Override // j4.d
    public void K(int i7) {
        this.N4.E1(false);
        this.N4.F1(i7);
        Handler handler = this.j7;
        handler.sendMessage(handler.obtainMessage(56, Integer.valueOf(i7)));
        if (V8) {
            Log.w("Main70Activity", "onSetNetType netFirst:" + i7 + " " + this.N4.b0());
        }
    }

    @Override // j4.d
    public void L(int i7, int i8, byte[] bArr) {
        byte[] bArr2;
        System.currentTimeMillis();
        ByteBuffer byteBuffer = this.f3769q6;
        if (byteBuffer != null) {
            if (byteBuffer.remaining() < ((i7 * i8) * 3) / 2) {
                return;
            }
            bArr2 = (byte[]) this.f3775r6.a();
            this.f3769q6.get(bArr2);
            this.f3769q6.clear();
        } else {
            if (bArr == null) {
                return;
            }
            byte[] bArr3 = (byte[]) this.f3775r6.a();
            System.arraycopy(bArr, 0, bArr3, 0, bArr3.length);
            bArr2 = bArr3;
        }
        if (O0() != null && (this.f3715h6 != i7 || this.f3721i6 != i8)) {
            O0().k(i7, i8);
            this.f3715h6 = i7;
            this.f3721i6 = i8;
            this.j7.post(new l0());
        }
        Q9(bArr2);
        System.currentTimeMillis();
    }

    public void L9(boolean z7) {
        if (z7) {
            if (this.M2.getVisibility() != 0) {
                this.M2.setVisibility(0);
                this.N2.setVisibility(0);
                return;
            }
            return;
        }
        if (this.M2.getVisibility() != 8) {
            this.M2.setVisibility(8);
            this.N2.setVisibility(8);
        }
    }

    @Override // j4.d
    public void N(int i7) {
        if (V8) {
            StringBuilder sb = new StringBuilder();
            sb.append("onGetResult:live555  /");
            sb.append(i7 == 0);
            Log.v("Main70Activity", sb.toString());
        }
        Handler handler = this.j7;
        if (handler == null || i7 == 0) {
            return;
        }
        handler.sendEmptyMessage(49);
    }

    @Override // j4.f
    public void O() {
        this.j7.sendEmptyMessage(0);
    }

    public void Q9(byte[] bArr) {
        if (O0() != null) {
            if (this.E6) {
                this.E6 = false;
                this.j7.sendEmptyMessage(114);
            }
            O0().p(bArr);
        }
    }

    @Override // r4.d
    public void S(com.hy.syma.model.g gVar) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 0;
        if (gVar.c() == 0) {
            try {
                JSONObject jSONObject = new JSONObject(gVar.b());
                int iOptInt = jSONObject.optInt("online", 0);
                this.N4.P0(iOptInt == 1);
                if (iOptInt == 1) {
                    i7 = jSONObject.getInt("totalSpace");
                    i8 = jSONObject.getInt("freeSpace");
                    jSONObject.getInt("usedSpace");
                    float f7 = (i8 * 1.0f) / i7;
                    if (f7 < 0.1d) {
                        this.j7.sendEmptyMessage(39);
                        this.j7.sendEmptyMessage(279);
                    }
                    if (V8) {
                        Log.i("Main70Activity", "updateJsonInfo totalSpace:" + i7 + "; freeSpace:" + i8 + "; freeSpace*1f/totalSpace:" + f7);
                    }
                } else {
                    i7 = 0;
                    i8 = 0;
                }
                int iOptInt2 = jSONObject.optInt("format", 0);
                Handler handler = this.j7;
                handler.sendMessage(handler.obtainMessage(120, new int[]{i8, i7, iOptInt2}));
                return;
            } catch (JSONException e8) {
                e8.printStackTrace();
                return;
            }
        }
        switch (y0.f3925a[(gVar.a() == -1 ? t3.c.values()[gVar.c()] : t3.c.values()[gVar.a()]).ordinal()]) {
            case 1:
                this.j7.sendEmptyMessage(38);
                break;
            case 2:
                h7(0, 0);
                break;
            case 3:
                try {
                    if (!gVar.b().isEmpty()) {
                        JSONObject jSONObject2 = new JSONObject(gVar.b());
                        if (jSONObject2.getInt("Type") == 18) {
                            int i12 = jSONObject2.getInt(ExifInterface.LONGITUDE_WEST);
                            if (i12 == 5700) {
                                this.f3669a7 = 2;
                            } else if (i12 == 4096) {
                                this.f3669a7 = 1;
                            } else {
                                this.f3669a7 = 0;
                            }
                        }
                    }
                } catch (JSONException e9) {
                    e9.printStackTrace();
                    return;
                }
                break;
            case 4:
                try {
                    S6(new JSONObject(gVar.b()).getString("wifi_signal_config"));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    return;
                }
                break;
            case 5:
                this.j7.sendEmptyMessage(StatusLine.HTTP_PERM_REDIRECT);
                m7();
                break;
            case 6:
                Handler handler2 = this.j7;
                handler2.sendMessage(handler2.obtainMessage(50, Integer.valueOf(gVar.d())));
                break;
            case 7:
                if (V8) {
                    Log.i("Main70Activity", "CMD_STREAM_FORMAT:" + gVar.toString());
                }
                try {
                    if (!gVar.b().isEmpty()) {
                        if ("H265".equals(new JSONObject(gVar.b()).getString("format"))) {
                            this.Z3 = true;
                        } else {
                            this.Z3 = false;
                        }
                        this.N4.X1(this.Z3);
                        W9();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
                break;
            case 8:
                try {
                    if (new JSONObject(gVar.b()).optInt("recording") == 1) {
                        this.j7.sendEmptyMessage(146);
                    }
                } catch (JSONException e12) {
                    e12.printStackTrace();
                    return;
                }
                break;
            case 9:
                try {
                    JSONObject jSONObject3 = new JSONObject(gVar.b());
                    this.f3737l4 = gVar.b();
                    if (Float.valueOf(jSONObject3.optString("data")).floatValue() > 108.0f && this.f3731k4 && this.N4.j()) {
                        this.j7.obtainMessage(4357, Integer.valueOf(R.string.temp_height_stop_record));
                        u9(false, true, false, false);
                    }
                    Handler handler3 = this.j7;
                    handler3.sendMessage(handler3.obtainMessage(48, jSONObject3.toString()));
                } catch (JSONException e13) {
                    e13.printStackTrace();
                    return;
                }
                break;
            case 10:
                ga(t3.c.CARD_INFO_GET, -1);
                break;
            case 11:
                Handler handler4 = this.j7;
                handler4.sendMessage(handler4.obtainMessage(121, Integer.valueOf(gVar.d())));
                break;
            case 12:
                if (V8) {
                    Log.i("Main70Activity", "CMD_MAINCAMERA_PIXEL_FPS_GET:" + gVar.toString());
                }
                try {
                    JSONObject jSONObject4 = new JSONObject(gVar.b());
                    jSONObject4.optInt("width");
                    int iOptInt3 = jSONObject4.optInt("height");
                    int iOptInt4 = jSONObject4.optInt("fps");
                    if (iOptInt4 > 0) {
                        this.f3676b7 = iOptInt4;
                    }
                    this.Z6 = 0;
                    if (iOptInt3 == 720) {
                        if (iOptInt4 == 25) {
                            this.Z6 = 0;
                        } else if (iOptInt4 == 30) {
                            this.Z6 = 1;
                        } else if (iOptInt4 == 40) {
                            this.Z6 = 2;
                        }
                    } else if (iOptInt3 >= 1080) {
                        this.Z6 = 3;
                    }
                    this.j7.post(new j0());
                    if (O0() != null) {
                        O0().I(this.f3676b7);
                    }
                } catch (Exception e14) {
                    e14.printStackTrace();
                    return;
                }
                break;
            case 13:
                this.P4 = true;
                Log.i("Main70Activity", "CMD_CAMERA_RESO_FPS_GET:" + gVar.toString());
                try {
                    JSONObject jSONObject5 = new JSONObject(gVar.b());
                    JSONArray jSONArray = jSONObject5.getJSONArray("reso");
                    if (jSONArray.length() > 0) {
                        String strOptString = jSONObject5.optString("cur_reso");
                        int iOptInt5 = jSONObject5.optInt("cur_fps");
                        ArrayList arrayList = new ArrayList();
                        String str = strOptString + "," + iOptInt5 + "fps";
                        int i13 = 0;
                        int size = 0;
                        while (i13 < jSONArray.length()) {
                            String string = jSONArray.getString(i13);
                            JSONArray jSONArray2 = jSONObject5.getJSONArray(string);
                            int i14 = i11;
                            while (true) {
                                if (i14 < jSONArray2.length()) {
                                    int i15 = jSONArray2.getInt(i14);
                                    if (string.contains("2K_V")) {
                                        this.f3687d4 = string + "," + i15 + "fps";
                                    } else if (string.equals("2K")) {
                                        this.f3680c4 = string + "," + i15 + "fps";
                                    } else {
                                        if (iOptInt5 == i15 && string.contains(strOptString)) {
                                            size = arrayList.size();
                                        }
                                        arrayList.add(string + "," + i15 + "fps");
                                        i14++;
                                    }
                                }
                            }
                            i13++;
                            i11 = 0;
                        }
                        if (!str.equals(this.f3680c4) && !str.equals(this.f3687d4)) {
                            this.f3694e4 = str;
                        }
                        this.j7.post(new k0(str));
                        Handler handler5 = this.j7;
                        handler5.sendMessage(handler5.obtainMessage(129, size, 0, arrayList));
                    }
                } catch (JSONException e15) {
                    e15.printStackTrace();
                    return;
                }
                break;
            case 14:
                try {
                    JSONObject jSONObject6 = new JSONObject(gVar.b());
                    int iOptInt6 = jSONObject6.optInt("online", 0);
                    this.N4.P0(iOptInt6 == 1);
                    if (iOptInt6 == 1) {
                        i9 = jSONObject6.getInt("totalSpace");
                        i10 = jSONObject6.getInt("freeSpace");
                        jSONObject6.getInt("usedSpace");
                        float f8 = (i10 * 1.0f) / i9;
                        if (f8 < 0.1d) {
                            this.j7.sendEmptyMessage(39);
                            this.j7.sendEmptyMessage(279);
                        }
                        if (V8) {
                            Log.i("Main70Activity", "updateJsonInfo totalSpace:" + i9 + "; freeSpace:" + i10 + "; freeSpace*1f/totalSpace:" + f8);
                        }
                    } else {
                        i9 = 0;
                        i10 = 0;
                    }
                    int iOptInt7 = jSONObject6.optInt("format", 0);
                    Handler handler6 = this.j7;
                    handler6.sendMessage(handler6.obtainMessage(120, new int[]{i10, i9, iOptInt7}));
                } catch (JSONException e16) {
                    e16.printStackTrace();
                    return;
                }
                break;
            case 15:
                w7();
                this.O4 = this.N4.h();
                if (!z7()) {
                    this.j7.sendEmptyMessage(33);
                }
                break;
            case 16:
                if (V8) {
                    Log.d("Main70Activity", "updateJsonInfo PERSPECTIVE");
                }
                if (this.O4 != null) {
                    try {
                        this.O4.C(new JSONObject(gVar.b()).getInt("cur_csi"));
                        this.N4.O0(this.O4);
                    } catch (JSONException e17) {
                        e17.printStackTrace();
                    }
                    this.N4.O0(this.O4);
                    if (this.O4.e() < 10007.0f) {
                        X8 = -1L;
                    }
                }
                break;
            case 17:
                if ((this.O4.h() == 6 && this.O4.e() > 10108.08d) || ((this.O4.h() == 2 && this.O4.e() > 10206.0f) || this.O4.h() == 7 || this.O4.h() == 9)) {
                    if (this.j7.hasMessages(130)) {
                        this.j7.removeMessages(130);
                    }
                    this.j7.sendEmptyMessageDelayed(130, 1500L);
                    break;
                }
                break;
        }
    }

    @Override // j4.a
    public void T(ByteBuffer byteBuffer, final int i7, final int i8) {
        this.f3787t6 = 4L;
        this.f3667a5 = i7;
        this.f3674b5 = i8;
        if (V8) {
            Log.i("Main70Activity", "set mediaCodecWidth:" + this.f3667a5 + "," + this.f3674b5);
        }
        this.f3769q6 = byteBuffer;
        Supplier supplier = new Supplier() { // from class: com.hy.syma.activity.w1
            @Override // java.util.function.Supplier
            public final Object get() {
                return Main70Activity.Y8(i7, i8);
            }
        };
        com.hy.syma.helper.h hVar = this.f3775r6;
        if (hVar != null) {
            hVar.b();
        }
        this.f3775r6 = new com.hy.syma.helper.h(supplier, 5, 20, ((i7 * i8) * 3) / 2);
        if (O0() != null) {
            O0().Q(this.f3775r6);
        }
        Z8 = false;
        this.j7.sendEmptyMessage(52);
    }

    public void U6(int i7, int i8) {
        if (z7()) {
            if (V8) {
                Log.i("Main70Activity", "onSetYuvBuffer changeInputSize ---------------changeAspectModel");
            }
            int[] iArrL7 = l7(i7, i8);
            int i9 = iArrL7[0];
            int i10 = iArrL7[1];
            if (V8) {
                Log.w("Main70Activity", "onSetYuvBuffer changeInputSize width:" + i7 + "; height:" + i8 + " surfaceWidth:" + i9 + " " + i10);
            }
            this.O6.setLayoutParams(new FrameLayout.LayoutParams(i9, i10, 17));
            if (i9 >= i10) {
                H9(Y8);
                return;
            }
            if (!this.f3690d7) {
                this.N6 = true;
            }
            H9(10);
        }
    }

    public void U9(String str, int i7, int i8) {
        if (this.f3704g1.getVisibility() != 0) {
            this.f3704g1.setVisibility(0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f3710h1.getChildCount() > 0) {
            for (int i9 = 0; i9 < this.f3710h1.getChildCount(); i9++) {
                View childAt = this.f3710h1.getChildAt(i9);
                if (childAt.getTag() != null && ((Integer) childAt.getTag()).intValue() == i8) {
                    childAt.findViewById(R.id.tips_dialog_tv).setTag(Long.valueOf(jCurrentTimeMillis));
                    childAt.findViewById(R.id.tips_dialog_img).setTag(Boolean.FALSE);
                    return;
                }
            }
        }
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.item_tips_dialog, (ViewGroup) null);
        viewInflate.setTag(Integer.valueOf(i8));
        viewInflate.findViewById(R.id.item_dialog_bg).setBackgroundResource(i7);
        if (i7 == R.drawable.bg_dialog_red) {
            viewInflate.findViewById(R.id.tips_dialog_img).setVisibility(0);
        } else {
            viewInflate.findViewById(R.id.tips_dialog_img).setVisibility(4);
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.tips_dialog_tv);
        textView.setText(str);
        textView.setTag(Long.valueOf(jCurrentTimeMillis));
        this.f3710h1.addView(viewInflate);
        Log.i("MYScrollview", "view height:" + viewInflate.getHeight());
        if (this.f3710h1.getChildCount() >= 4) {
            this.f3704g1.f();
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void W(boolean z7) {
        super.W(z7);
        this.Q1.setVisibility(z7 ? 4 : 0);
        if (z7 && this.f3748n3.getVisibility() == 0) {
            this.f3748n3.setVisibility(4);
        }
        if (!z7 && this.X6) {
            o9(1);
            this.f3663a1.setSelected(true);
            this.f3816y2.setEnabled(false);
            this.f3678c2.setEnabled(false);
            this.f3706g3.setEnabled(false);
        }
        if (this.O6 != null) {
            if (z7) {
                int[] iArrL7 = l7(this.f3667a5, this.f3674b5);
                int i7 = iArrL7[0];
                int i8 = iArrL7[1];
                if (V8) {
                    Log.d("Main70Activity", "onSetYuvBuffer changeInputSize previewStart:" + this.f3715h6 + "; height:" + this.f3721i6 + " surfaceWidth:" + i7 + " " + i8);
                }
                this.O6.setLayoutParams(new FrameLayout.LayoutParams(i7, i8, 17));
            } else {
                this.j7.postDelayed(new s(), 500L);
            }
        }
        if (this.N6) {
            this.f3810x3.setVisibility(z7 ? 0 : 4);
        }
    }

    public void W6(String str) {
        if (z7()) {
            String[] strArrSplit = str.split(",");
            E9(0, strArrSplit[0], Integer.parseInt(strArrSplit[1].substring(0, r0.length() - 3)));
        }
    }

    public void X6(boolean z7) {
        this.f5903e.setVisibility(z7 ? 0 : 4);
        this.T.setVisibility(z7 ? 0 : 4);
        if (z7) {
            this.T.bringToFront();
        }
        this.f3698f1.setVisibility(z7 ? 4 : 0);
    }

    public boolean Z6() {
        return this.H4.getEnable_home_position_modify() == 1;
    }

    public void Z9() {
        SensorManager sensorManager = this.M6;
        sensorManager.registerListener(this.t7, sensorManager.getDefaultSensor(3), 1);
    }

    public void c7() {
        d4.k kVar = this.f3707g4;
        if (kVar != null) {
            kVar.dismiss();
            this.f3707g4 = null;
        }
    }

    public void d7(String str, int i7, int i8) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(new File(str).getAbsolutePath());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeFile, (Rect) null, new RectF(0.0f, 0.0f, i7, i8), (Paint) null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            fileOutputStream.write(byteArrayOutputStream.toByteArray());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (FileNotFoundException e8) {
            e8.printStackTrace();
        } catch (IOException e9) {
            e9.printStackTrace();
        }
    }

    public void e7(int i7) {
        if (i7 == 50) {
            this.f3818y4.setPTZ_V(0);
        } else {
            this.f3818y4.setPTZ_V(i7 > 50 ? 2 : 1);
        }
        i9();
    }

    @Override // j4.c
    public void h() {
    }

    public FlySendInfo i7() {
        return this.f3818y4;
    }

    public void i9() {
        this.I4.J(this.f3818y4);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x010c  */
    @Override // j4.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(byte[] r19) {
        /*
            Method dump skipped, instruction units count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.Main70Activity.j(byte[]):void");
    }

    public void j9() {
        if (this.F4.getSkyFlySta() != 0 || this.F4.getFarFlySta() != 0 || this.F4.getSpiralSta() != 0 || this.E4.getSpecialfly() != 0) {
            this.f3818y4.setGpsMode(1);
            i9();
            this.j7.sendEmptyMessageDelayed(65, 1000L);
        } else {
            int i7 = this.A3.getVisibility() == 0 ? 4 : 0;
            this.A3.setVisibility(i7);
            if (i7 == 0) {
                A9(2);
            }
            ImageLinearLayout imageLinearLayout = this.f3706g3;
            imageLinearLayout.setSelected(true ^ imageLinearLayout.isSelected());
        }
    }

    @Override // com.hy.syma.view.TrailLayoutView.i
    public void k(String str) {
        if (this.E4.getArmed() == 2) {
            com.hy.syma.helper.k.a().b(new Thread(new v(str)));
        }
    }

    public ImageView k7(int i7) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? this.E3 : this.F3 : this.E3 : this.D3;
    }

    public void k9(int i7) {
        this.I4.m(i7, this.E4.getRcFastMode());
    }

    @Override // j4.b
    public void l(FlyReceiveBaseInfo flyReceiveBaseInfo) {
        if (this.H4.equals(flyReceiveBaseInfo)) {
            return;
        }
        this.H4.setName(flyReceiveBaseInfo.getName());
        if (this.H4.getName() != null) {
            this.N4.c1(this.H4.getName());
        }
        this.H4.setVersion(flyReceiveBaseInfo.getVersion());
        if (this.H4.getVersion() != null) {
            this.N4.e1(this.H4.getVersion());
        }
        this.H4.setMaxdistance(flyReceiveBaseInfo.getMaxdistance());
        this.H4.setMaxhigh(flyReceiveBaseInfo.getMaxhigh());
        this.H4.setMaxpoint(flyReceiveBaseInfo.getMaxpoint());
        this.H4.setGohomehigh(flyReceiveBaseInfo.getGohomehigh());
        this.H4.setEnable_home_position_modify(flyReceiveBaseInfo.getEnable_home_position_modify());
        this.H4.setTakeoff_lat(flyReceiveBaseInfo.getTakeoff_lat());
        this.H4.setTakeoff_lon(flyReceiveBaseInfo.getTakeoff_lon());
        z0(((double) flyReceiveBaseInfo.getTakeoff_lat()) / 1.0E7d, ((double) flyReceiveBaseInfo.getTakeoff_lon()) / 1.0E7d);
    }

    public void l9(int i7) {
        this.I4.l(i7, this.E4.getRcFastMode());
        e7(i7);
    }

    public void m9(String str) throws Throwable {
        String str2;
        String str3;
        if (this.E4.getBatVal() > 0) {
            if (!this.L4) {
                h9();
            }
            String str4 = (("电池电量：" + this.E4.getBatVal() + "%\n") + "电机状态：" + this.E4.getArmed() + "  ") + "飞行模式：";
            int flyMode = this.E4.getFlyMode();
            if (flyMode == 1) {
                str2 = str4 + "返航  ";
            } else if (flyMode == 2) {
                str2 = str4 + "跟随  ";
            } else if (flyMode == 3) {
                str2 = str4 + "环绕  ";
            } else if (flyMode != 4) {
                str2 = str4 + "手动操作  ";
            } else {
                str2 = str4 + "航点  ";
            }
            String str5 = str2 + "卫星颗数：" + this.E4.getGpsNum() + "  ";
            StringBuilder sb = new StringBuilder();
            sb.append(str5);
            sb.append("GPS定位：");
            sb.append(this.E4.getGpsFine() == 0 ? "GPS没有定位" : "GPS已经定位");
            sb.append("  ");
            String str6 = sb.toString() + "定点模式：";
            int mode_gps = this.E4.getMode_gps();
            if (mode_gps == 1) {
                str3 = str6 + "GPS定点\n";
            } else if (mode_gps != 2) {
                str3 = str6 + "非定点\n";
            } else {
                str3 = str6 + "光流定点\n";
            }
            t4.z.b(str, (((((str3 + "横滚角：" + (this.E4.getAttitudeRoll() / 100.0f) + "; ") + "俯仰角：" + (this.E4.getAttitudePitch() / 100.0f) + "; ") + "偏航角：" + (this.E4.getAttitudeYaw() / 100.0f) + "\n") + "距离起飞点高度：" + ((this.G4.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) / 10.0f) + "m; ") + "距离起飞点距离：" + (this.G4.getDistance() / 10.0f) + "m\n") + "飞机经纬度位置：" + (((double) this.G4.getAirplaneLat()) / 1.0E7d) + "," + (((double) this.G4.getAirplaneLon()) / 1.0E7d) + "\n\n");
        }
    }

    @Override // j4.b
    public void n(FlyReceiveInfo flyReceiveInfo) {
        if (this.E4.equals(flyReceiveInfo)) {
            return;
        }
        this.E4.setHexString(flyReceiveInfo.getHexString());
        if (this.E4.getRoll() != flyReceiveInfo.getRoll()) {
            this.E4.setRoll(flyReceiveInfo.getRoll());
        }
        if (this.E4.getPitch() != flyReceiveInfo.getPitch()) {
            this.E4.setPitch(flyReceiveInfo.getPitch());
        }
        if (this.E4.getInsCalib() != flyReceiveInfo.getInsCalib()) {
            if (flyReceiveInfo.getInsCalib() == 1) {
                this.j7.sendEmptyMessage(149);
            } else if (flyReceiveInfo.getInsCalib() == 0) {
                this.j7.sendEmptyMessage(295);
            }
            this.E4.setInsCalib(flyReceiveInfo.getInsCalib());
        }
        if (this.E4.getAttitudeRoll() != flyReceiveInfo.getAttitudeRoll() || this.E4.getAttitudePitch() != flyReceiveInfo.getAttitudePitch()) {
            this.E4.setAttitudeRoll(flyReceiveInfo.getAttitudeRoll());
            this.E4.setAttitudePitch(flyReceiveInfo.getAttitudePitch());
        }
        if (this.E4.getAttitudeYaw() != flyReceiveInfo.getAttitudeYaw()) {
            this.E4.setAttitudeYaw(flyReceiveInfo.getAttitudeYaw());
            this.j7.sendEmptyMessage(118);
        }
        this.j7.sendEmptyMessage(Optimizer.OPTIMIZATION_STANDARD);
        if (this.E4.getCurrOver() != flyReceiveInfo.getCurrOver()) {
            this.E4.setCurrOver(flyReceiveInfo.getCurrOver());
            this.j7.sendEmptyMessage(20);
        }
        if (this.E4.getTime_to_go() != flyReceiveInfo.getTime_to_go()) {
            this.E4.setTime_to_go(flyReceiveInfo.getTime_to_go());
        }
        if (this.E4.getFlowInitOk() != flyReceiveInfo.getFlowInitOk()) {
            this.E4.setFlowInitOk(flyReceiveInfo.getFlowInitOk());
        }
        if (this.E4.getPhoto() != flyReceiveInfo.getPhoto()) {
            if (flyReceiveInfo.getPhoto() == 1) {
                this.j7.sendEmptyMessage(53);
            }
            this.E4.setPhoto(flyReceiveInfo.getPhoto());
            if (V8) {
                Log.d("Main70Activity", "flyReceiveInfo.getPhoto():" + this.E4.getPhoto());
            }
        }
        if (this.E4.getCamera() != flyReceiveInfo.getCamera()) {
            if (flyReceiveInfo.getCamera() == 1) {
                this.j7.sendEmptyMessage(54);
            }
            if (V8) {
                Log.i("Main70Activity", "flyReceiveInfo.getCamera():" + this.E4.getCamera());
            }
            this.E4.setCamera(flyReceiveInfo.getCamera());
        }
        if (this.E4.getVideoOn() != flyReceiveInfo.getVideoOn()) {
            if (V8) {
                Log.i("Main70Activity", "flyReceiveInfo.getVideoOn():" + this.E4.getVideoOn());
            }
            this.E4.setVideoOn(flyReceiveInfo.getVideoOn());
        }
        if (this.E4.getArmed() != flyReceiveInfo.getArmed()) {
            this.E4.setArmed(flyReceiveInfo.getArmed());
            this.j7.sendEmptyMessage(26);
        }
        if (this.E4.getLowBat() != flyReceiveInfo.getLowBat()) {
            this.E4.setLowBat(flyReceiveInfo.getLowBat());
            this.j7.sendEmptyMessage(12);
        }
        if (this.E4.getHome_reset() != flyReceiveInfo.getHome_reset()) {
            this.E4.setHome_reset(flyReceiveInfo.getHome_reset());
            this.j7.sendEmptyMessage(306);
        }
        if (this.E4.getBatVal() != flyReceiveInfo.getBatVal()) {
            this.E4.setBatVal(flyReceiveInfo.getBatVal());
            this.j7.sendEmptyMessage(18);
        }
        if (this.E4.getIndoorMode() != flyReceiveInfo.getIndoorMode()) {
            this.E4.setIndoorMode(flyReceiveInfo.getIndoorMode());
            this.j7.sendEmptyMessage(89);
        }
        if (this.E4.getMode_gps() != flyReceiveInfo.getMode_gps()) {
            this.E4.setMode_gps(flyReceiveInfo.getMode_gps());
            this.j7.sendEmptyMessage(89);
        }
        if (this.E4.getGpsFine() != flyReceiveInfo.getGpsFine()) {
            this.E4.setGpsFine(flyReceiveInfo.getGpsFine());
            this.j7.sendEmptyMessage(29);
        }
        if (this.E4.getFlyMode() != flyReceiveInfo.getFlyMode()) {
            this.E4.setFlyMode(flyReceiveInfo.getFlyMode());
            this.j7.sendEmptyMessage(13);
        }
        if (this.E4.getGpsQuality() != flyReceiveInfo.getGpsQuality()) {
            this.E4.setGpsQuality(flyReceiveInfo.getGpsQuality());
            this.j7.sendEmptyMessage(30);
        }
        if (this.E4.getGpsNum() != flyReceiveInfo.getGpsNum()) {
            this.E4.setGpsNum(flyReceiveInfo.getGpsNum());
            this.j7.sendEmptyMessage(28);
        }
        if (this.E4.getRcFastMode() != flyReceiveInfo.getRcFastMode()) {
            this.E4.setRcFastMode(flyReceiveInfo.getRcFastMode());
            this.j7.sendEmptyMessage(31);
        }
        if (this.E4.getPTZadj() != flyReceiveInfo.getPTZadj()) {
            this.E4.setPTZadj(flyReceiveInfo.getPTZadj());
            if (t4.h.c(this.O4)) {
                this.j7.sendEmptyMessage(87);
            }
        }
        if (this.E4.getMagError() != flyReceiveInfo.getMagError()) {
            this.E4.setMagError(flyReceiveInfo.getMagError());
            this.j7.sendEmptyMessage(148);
        }
        if (this.E4.getMagstatus() != flyReceiveInfo.getMagstatus()) {
            this.E4.setMagstatus(flyReceiveInfo.getMagstatus());
            Handler handler = this.j7;
            handler.sendMessage(handler.obtainMessage(147, Integer.valueOf(this.E4.getMagstatus())));
        }
        if (this.E4.getRFval() != flyReceiveInfo.getRFval()) {
            this.E4.setRFval(flyReceiveInfo.getRFval());
            Handler handler2 = this.j7;
            handler2.sendMessage(handler2.obtainMessage(150, Integer.valueOf(this.E4.getRFval())));
        }
        if (this.E4.getAutoLand() != flyReceiveInfo.getAutoLand()) {
            this.E4.setAutoLand(flyReceiveInfo.getAutoLand());
            this.j7.sendEmptyMessage(23);
        }
        if (this.E4.getSpecialfly() != flyReceiveInfo.getSpecialfly()) {
            this.E4.setSpecialfly(flyReceiveInfo.getSpecialfly());
            this.j7.sendEmptyMessage(153);
        }
        if (this.E4.getTakeoff() != flyReceiveInfo.getTakeoff()) {
            this.E4.setTakeoff(flyReceiveInfo.getTakeoff());
            if (this.E4.getTakeoff() == 1) {
                this.j7.sendEmptyMessage(32);
            }
        }
        if (this.E4.getPower_overload() != flyReceiveInfo.getPower_overload()) {
            this.E4.setPower_overload(flyReceiveInfo.getPower_overload());
            this.j7.obtainMessage(311, Integer.valueOf(this.E4.getPower_overload())).sendToTarget();
        }
        if (this.E4.getPropeller_fail() != flyReceiveInfo.getPropeller_fail()) {
            this.E4.setPropeller_fail(flyReceiveInfo.getPropeller_fail());
            this.j7.obtainMessage(310, Integer.valueOf(this.E4.getPropeller_fail())).sendToTarget();
        }
    }

    public void n9() {
        if (this.O4.i() == 1001 || this.O4.i() == 1002) {
            this.f3818y4.setGoaway(1);
            i9();
            this.I4.t();
            this.j7.postDelayed(new q0(), 1000L);
            return;
        }
        this.f3825z4.setFarFly(1);
        this.f3825z4.setDis_setting((this.C3.getSelected() + 3) * 10);
        this.I4.H(this.f3825z4);
        this.j7.postDelayed(new r0(), 1500L);
    }

    @Override // g3.a
    public void o() {
        y0(true);
        this.Y0.setImageResource(R$drawable.hang_bi);
    }

    public long o7(int i7) {
        if (this.f3710h1.getChildCount() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i8 = 0;
            while (true) {
                if (i8 >= this.f3710h1.getChildCount()) {
                    break;
                }
                View childAt = this.f3710h1.getChildAt(i8);
                if (childAt.getTag() == null || ((Integer) childAt.getTag()).intValue() != i7) {
                    i8++;
                } else if (childAt.findViewById(R.id.tips_dialog_img).getTag() == null || !((Boolean) childAt.findViewById(R.id.tips_dialog_img).getTag()).booleanValue()) {
                    long jLongValue = jCurrentTimeMillis - ((Long) childAt.findViewById(R.id.tips_dialog_tv).getTag()).longValue();
                    if (jLongValue < 2000) {
                        childAt.findViewById(R.id.tips_dialog_img).setTag(Boolean.TRUE);
                        return 2000 - jLongValue;
                    }
                    this.f3710h1.removeView(childAt);
                } else {
                    this.f3710h1.removeView(childAt);
                }
            }
        }
        if (this.f3710h1.getChildCount() < 4) {
            this.f3704g1.g();
        }
        if (this.f3710h1.getChildCount() != 0 || this.f3704g1.getVisibility() == 4) {
            return -1L;
        }
        this.f3704g1.setVisibility(4);
        return -1L;
    }

    @Override // com.hy.syma.arBase.ARApplication, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i7, int i8, Intent intent) {
        super.onActivityResult(i7, i8, intent);
        Log.i("Main70Activity", "The selected resultCode is:" + i8 + "; requestCode:" + i7);
        if (i8 == -1 && i7 == 1000) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("paths");
            Log.i("Main70Activity", "selected " + stringArrayListExtra.size());
            Log.i("Main70Activity", "The selected paths is:" + intent.getStringExtra("path"));
            Log.i("Main70Activity", "The selected path is:" + stringArrayListExtra.get(0));
            File file = new File(stringArrayListExtra.get(0));
            if (file.getAbsolutePath().contains(".aac")) {
                com.hy.syma.model.a aVar = new com.hy.syma.model.a(0, file.getAbsolutePath(), 20, file.getName().replace(".aac", ""), file.getName());
                if (V8) {
                    Log.i("Main70Activity", "getAACListFrom aacInfo:" + aVar.toString());
                }
                p(new com.hy.syma.model.l(aVar));
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f3755o4) {
            ua();
            return;
        }
        if (this.f3761p4) {
            na();
            return;
        }
        if (this.N6 && z7() && getResources().getConfiguration().orientation == 1) {
            setRequestedOrientation(0);
            return;
        }
        if (!this.f3690d7) {
            this.k7 = true;
            super.onBackPressed();
            return;
        }
        d4.e0 e0Var = this.K0;
        if (e0Var != null) {
            e0Var.e();
        } else {
            this.k7 = true;
            super.onBackPressed();
        }
    }

    @Override // com.hy.syma.arBase.ARApplication, org.libsdl.app.SDLActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (V8) {
            Log.i("Main70Activity", "HYAPP- onConfigurationChanged " + getResources().getConfiguration().orientation + "; back:" + this.k7);
        }
        if (this.k7) {
            return;
        }
        if (this.f3731k4) {
            u9(this.f3792u5, true, false, false);
        }
        if (getResources().getConfiguration().orientation == 2) {
            this.f3690d7 = false;
        } else if (getResources().getConfiguration().orientation == 1) {
            this.f3690d7 = true;
        }
        F9();
        if (this.N6 && this.f3690d7) {
            this.f3729k2.setImageResource(getResources().getConfiguration().orientation == 1 ? R$drawable.guanbi : R$drawable.f7mini_caokong_fanhui);
        }
        if (this.f3690d7) {
            this.f3803w3.setSelected(true);
        }
        HyApplication.h().q(this.f3690d7);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i7 = displayMetrics.widthPixels;
        int i8 = displayMetrics.heightPixels;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(new ViewGroup.MarginLayoutParams(this.f5908j.getLayoutParams()));
        ((ViewGroup.MarginLayoutParams) layoutParams).width = i7;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = i8;
        this.f5908j.setLayoutParams(layoutParams);
        this.f5910l = i7;
        this.f5911m = i8;
        Log.i("Main70Activity", "getWindowManager3:" + this.f5910l + "," + this.f5911m);
        U6(i7, i8);
        if (z7()) {
            s9();
            r9();
        }
        v9();
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.N4 = SettingHelper.O(this);
        this.f3797v4 = t4.a.d(this);
        this.J4 = r4.c.a(this);
        this.f3683c7 = com.hy.syma.usb.a.e0();
        this.f3811x4 = com.hy.syma.helper.k.a();
        this.f3703f6 = com.hy.syma.mv.h.a();
        this.F6 = z3.b.c(this);
        this.f3818y4 = new FlySendInfo();
        this.f3825z4 = new FlySendControl();
        this.A4 = new FlySendGPSInfo();
        this.B4 = new FlySendBaseInfo();
        this.C4 = new FlySendCircleInfo();
        this.D4 = new FlySendWayPointInfo();
        this.E4 = new FlyReceiveInfo();
        this.F4 = new FlyReceiveInfo2();
        this.G4 = new FlyReceiveGPSInfo();
        this.H4 = new FlyReceiveBaseInfo();
        this.I4 = b4.a.n();
        this.f3675b6 = com.hy.syma.helper.g.a(this);
        this.G5 = v3.a.c(this);
        this.g7 = bundle;
        F9();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        this.f5910l = displayMetrics.widthPixels;
        this.f5911m = displayMetrics.heightPixels;
        Log.i("Main70Activity", "getWindowManager1:" + this.f5910l + "," + this.f5911m);
        this.J6 = ((PowerManager) getSystemService("power")).newWakeLock(536870922, "Main70Activity");
        this.E = this;
        SDLActivity.setFromJNIInterface(this);
        SDLActivity.setLiveListener(this);
        SDLActivity.nativeSetStabilitation(this.N4.n0());
        getWindow().setFormat(-3);
        g7(bundle);
        this.M4 = this.N4.m();
        this.f3708g5 = this.N4.v();
        this.f3720i5 = this.N4.b0();
        this.F0 = this.N4.p0();
        this.f3714h5 = this.N4.a();
        this.f5921w = this.N4.s();
        this.f5922x = this.N4.r();
        com.hy.syma.helper.i iVarE = com.hy.syma.helper.i.e(getApplicationContext());
        this.soundPoolHelper = iVarE;
        iVarE.h();
        this.j7.sendEmptyMessage(29);
        this.M6 = (SensorManager) getSystemService("sensor");
        this.h7.add("2.7K,25FPS");
        this.h7.add("2K_L,50FPS");
        this.h7.add("2.7K_L,50FPS");
        this.h7.add("4K,25FPS");
        this.Y6.add("720P@25FPS" + getString(R.string.default_s));
        this.Y6.add("720P@30FPS" + getString(R.string.fluid));
        this.Y6.add("2K@25FPS" + getString(R.string.high_resolution));
        q qVar = new q();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(qVar, intentFilter, 4);
        } else {
            registerReceiver(qVar, intentFilter);
        }
        Ia();
        this.M0 = m4.d.h();
        b0 b0Var = new b0();
        this.N0 = b0Var;
        this.M0.m(b0Var);
        X6(true);
        V6(this.N4.a0());
        V(this.N4.a0());
        w0(this.f5921w);
        T9();
        v9();
        r7();
    }

    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (V8) {
            Log.v("Main70Activity", "onDestroy");
        }
        if (this.E4.getFlyMode() == 4) {
            this.f3818y4.setGpsMode(1);
            i9();
            this.j7.sendEmptyMessageDelayed(65, 1000L);
        }
        y9();
        this.F6.d();
        this.f3675b6.d();
        this.j7.removeMessages(85);
        s9();
        com.hy.syma.helper.h hVar = this.f3775r6;
        if (hVar != null) {
            hVar.b();
        }
        com.hy.syma.helper.h hVar2 = this.f3781s6;
        if (hVar2 != null) {
            hVar2.b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPause() {
        /*
            r10 = this;
            boolean r0 = com.hy.syma.activity.Main70Activity.V8
            if (r0 == 0) goto Lb
            java.lang.String r0 = "Main70Activity"
            java.lang.String r1 = "onPause"
            android.util.Log.v(r0, r1)
        Lb:
            c4.a r0 = c4.a.g()
            r1 = 0
            r0.k(r1)
            c4.a r0 = c4.a.g()
            r0.m(r1)
            android.os.Handler r0 = r10.j7
            r2 = 134(0x86, float:1.88E-43)
            boolean r0 = r0.hasMessages(r2)
            if (r0 == 0) goto L29
            android.os.Handler r0 = r10.j7
            r0.removeMessages(r2)
        L29:
            com.hy.syma.usb.a r0 = r10.f3683c7
            r0.o0(r1)
            com.hy.syma.usb.a r0 = r10.f3683c7
            r0.q0(r1)
            r10.ra()
            double r2 = r10.K
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L4e
            r6 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 < 0) goto L4e
            double r8 = r10.L
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 > 0) goto L4e
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 >= 0) goto L5c
        L4e:
            com.hy.syma.helper.SettingHelper r0 = r10.N4
            float r2 = (float) r2
            r0.h1(r2)
            com.hy.syma.helper.SettingHelper r0 = r10.N4
            double r2 = r10.L
            float r2 = (float) r2
            r0.i1(r2)
        L5c:
            android.content.BroadcastReceiver r0 = r10.q7
            r10.unregisterReceiver(r0)
            b4.a r0 = r10.I4
            r0.p()
            r4.c r0 = r10.J4
            r0.n(r10)
            android.os.Handler r0 = r10.j7
            r0.removeCallbacksAndMessages(r1)
            r10.sa()
            r10.la()
            com.hy.syma.helper.SettingHelper r0 = r10.N4
            int r2 = com.hy.syma.activity.Main70Activity.Y8
            r3 = 0
            if (r2 != 0) goto L7f
            r2 = 1
            goto L80
        L7f:
            r2 = r3
        L80:
            r0.D1(r2)
            r10.U4 = r3
            android.widget.ImageView r0 = r10.f3777s2
            r2 = 4
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r10.f3783t2
            r2 = 8
            r0.setVisibility(r2)
            r10.ua()
            r10.na()
            r10.c7()
            d4.t0 r0 = r10.f3709g6
            if (r0 == 0) goto Lac
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto Lac
            d4.t0 r0 = r10.f3709g6
            r0.dismiss()
            r10.f3709g6 = r1
        Lac:
            r10.f3786t5 = r3
            super.onPause()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.Main70Activity.onPause():void");
    }

    @Override // com.hy.syma.arBase.ARApplication, com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        c4.a.g().k(this);
        c4.a.g().m(this.j7);
        this.f3787t6 = 0L;
        if (V8) {
            Log.v("Main70Activity", "onResume");
        }
        this.Z3 = this.N4.E0();
        this.I4.s(this);
        p7();
        this.f3683c7.o0(this);
        this.f3683c7.q0(this.u7);
        this.f3683c7.p0(this.N0);
        x9();
        this.J4.f(this);
        this.f3703f6.b(this);
        this.f3702f5 = this.N4.v();
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.q7, new IntentFilter("android.net.wifi.RSSI_CHANGED"), 4);
        } else {
            registerReceiver(this.q7, new IntentFilter("android.net.wifi.RSSI_CHANGED"));
        }
        ga(t3.c.SYS_PARAM_GET, -1);
        fa();
        Z9();
        this.T4 = -1;
        this.E4.setBatVal(-1);
        this.E4.setLowBat(-1);
        this.j7.sendEmptyMessage(134);
        w9();
    }

    @Override // com.hy.syma.map.MapBaseActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Bundle bundle2 = this.f3804w4;
        if (bundle2 != null) {
            bundle = bundle2;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.hy.syma.arBase.ARApplication, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z7) {
        super.onWindowFocusChanged(z7);
        if (V8) {
            Log.v("Main70Activity", "onWindowFocusChanged:" + z7);
        }
    }

    @Override // com.hy.syma.mv.i
    public void p(com.hy.syma.model.l lVar) {
        this.G6 = lVar;
        com.hy.syma.mv.e eVar = this.X5;
        if (eVar != null && eVar.isAdded()) {
            this.X5.dismiss();
        }
        if (lVar != null) {
            this.W2.setText(lVar.e());
            this.f3693e3.setImageResource(R$drawable.mv_music_delect);
        }
    }

    public void p9() {
        if (this.O4.i() == 1001 || this.O4.i() == 1002) {
            this.f3818y4.setFastup(1);
            i9();
            this.j7.postDelayed(new s0(), 1000L);
        } else {
            this.f3825z4.setSkyFly(1);
            this.f3825z4.setDis_setting((this.C3.getSelected() + 3) * 10);
            this.I4.H(this.f3825z4);
            this.j7.postDelayed(new t0(), 1500L);
        }
    }

    @Override // j4.b
    public void q(n4.d dVar) {
        Handler handler = this.j7;
        if (handler != null) {
            handler.obtainMessage(272, 1, 0, dVar).sendToTarget();
        }
    }

    public void q9() {
        if (this.O4.i() == 1001 || this.O4.i() == 1002) {
            this.f3818y4.setTurnaround(1);
            i9();
            this.j7.postDelayed(new u0(), 1000L);
        } else {
            this.f3825z4.setSpiraFly(1);
            this.I4.H(this.f3825z4);
            this.j7.postDelayed(new v0(), 1500L);
        }
    }

    public void ra() {
        this.M6.unregisterListener(this.t7);
    }

    @Override // j4.c
    public void t(int i7) {
        if (V8) {
            Log.d("Main70Activity", "onRecordFromJni：" + i7);
        }
        com.hy.syma.model.b bVar = this.O4;
        if (bVar != null) {
            if (!((i7 == 5 && bVar.r()) || ((i7 == 1 && this.O4.u()) || ((this.O4.r() && this.O4.k() == 9) || (this.O4.r() && this.O4.k() == 4 && this.O4.b() == 1)))) || this.j7.hasMessages(7) || this.T4 >= 0) {
                return;
            }
            Message messageObtainMessage = this.j7.obtainMessage();
            messageObtainMessage.arg1 = 1;
            messageObtainMessage.what = 59;
            this.j7.sendMessage(messageObtainMessage);
        }
    }

    @Override // j4.d
    public void u(boolean z7, boolean z8, int[] iArr) {
        if (O0() != null) {
            O0().q(new a4.e(z7, z8, iArr));
        }
    }

    @Override // r4.d
    public void update(byte[] bArr) {
        if (V8) {
            Log.i("Main70Activity", "live555 checkEncData:" + t4.c.b(bArr) + " // " + bArr.length + " " + SDLActivity.isPassEnc());
        }
        if (SDLActivity.isPassEnc() || SDLActivity.checkEncData(bArr, bArr.length) != 0) {
            if (V8) {
                Log.w("Main70Activity", " live555 checkEncData:oh that is wrong!!");
            }
            this.j7.sendEmptyMessage(55);
            return;
        }
        if (V8) {
            Log.d("Main70Activity", " outputBufferIndex TcpInitThread MSG_TCP_CONNECTED" + t4.c.b(bArr));
        }
        sa();
        this.j7.sendEmptyMessage(33);
    }

    public void v9() {
        this.j7.sendEmptyMessage(103);
        this.j7.sendEmptyMessage(104);
        this.j7.sendEmptyMessage(112);
        this.j7.sendEmptyMessage(105);
        int batPer = this.F4.getBatPer();
        if (batPer > 0) {
            B9(281, Integer.valueOf(batPer));
        } else {
            this.j7.sendEmptyMessage(18);
        }
        this.j7.sendEmptyMessage(28);
        if (this.F4.getRmoteVol() > 0) {
            B9(275, Integer.valueOf(this.F4.getRmoteVol()));
        } else if (this.E4.getRFval() > 0) {
            B9(150, Integer.valueOf(this.E4.getRFval()));
        }
    }

    @Override // j4.b
    public void w(int i7) {
        if (V8) {
            Log.i("Main70Activity", "receiveWayPointInfo：" + i7);
        }
        if (this.I4.o().indexOf(Integer.valueOf(i7)) == -1) {
            this.I4.h(i7);
        }
    }

    @Override // j4.c
    public void x() {
        if (V8) {
            Log.d("Main70Activity", "quitMaster");
        }
        Handler handler = this.j7;
        if (handler != null) {
            handler.sendEmptyMessage(58);
        }
    }

    public void ya() {
        this.I4.L(this.f3697e7, g0());
    }

    @Override // j4.b
    public void z(com.hy.syma.model.d dVar) {
        String str;
        Log.i("Main70Activity", "onFlyDevInfo " + dVar.toString() + "; " + this.m7.toString());
        if (this.m7.toString().equals(dVar.toString())) {
            return;
        }
        if (!this.m7.a().equals(dVar.a())) {
            this.m7.c(dVar.a());
            this.N4.c1(dVar.a());
        }
        if (!dVar.b().isEmpty() && !this.m7.b().equals(dVar.b())) {
            this.m7.d(dVar.b());
            this.N4.e1(dVar.b());
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.a());
        if (dVar.b().isEmpty()) {
            str = "";
        } else {
            str = "(" + dVar.b() + ")";
        }
        sb.append(str);
        B9(292, sb.toString());
    }

    public void z9(int i7, boolean z7) {
        u3.a aVar = this.P6;
        if (aVar != null) {
            aVar.c(((i7 / 2) * 0.1f) + 1.0f);
        }
    }
}
