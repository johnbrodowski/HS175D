package com.hy.syma.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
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
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.map.MapActivity;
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
import com.pl.wheelview.WheelView;
import d4.b1;
import d4.e0;
import d4.k;
import d4.s0;
import d4.t0;
import d4.w0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import okhttp3.internal.http.StatusLine;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlySendBaseInfo;
import org.libsdl.app.FlySendCircleInfo;
import org.libsdl.app.FlySendControl;
import org.libsdl.app.FlySendInfo;
import org.libsdl.app.SDLActivity;
import org.libsdl.app.SDLMain;
import org.libsdl.app.SDLSurface;
import u3.a;

/* JADX INFO: loaded from: classes.dex */
public class TMPActivity extends MapActivity {
    private static boolean q8 = true;
    private static MediaCodec r8 = null;
    public static int s8 = 4;
    private ImageView A1;
    private ImageView A2;
    private ImageView A3;
    private int A6;
    private View A7;
    private ImageView B1;
    private TextView B2;
    private ConstraintLayout B3;
    private com.hy.syma.helper.g B5;
    private View B7;
    d4.b1 C0;
    private TextView C1;
    private TextView C2;
    private MainVerticalSeekBar2 C3;
    private y3.c C4;
    private Bundle C6;
    private View C7;
    private TextView D1;
    private SeekBar D2;
    private int D4;
    private View D7;
    private ImageView E0;
    private TextView E1;
    private TextView E2;
    private m4.b E3;
    private int E4;
    private View E7;
    private ImageView F0;
    private ImageView F1;
    private TextView F2;
    private d4.t0 F5;
    private View F7;
    private ImageLinearLayout G0;
    private MarqueeTextView G1;
    private RecyclerView G2;
    private w3.a G3;
    private int G5;
    private View G7;
    private ImageView H0;
    private ImageView H1;
    private RecyclerView H2;
    private Thread H3;
    private q0 H6;
    private View H7;
    private ConstraintLayout I0;
    private ImageLinearLayout I1;
    private ImageView I2;
    private View I7;
    private CompassView J0;
    private Button J1;
    private ImageView J2;
    private View J7;
    private ImageView K0;
    private ImageView K1;
    private ImageView K2;
    private View K7;
    private ConstraintLayout L0;
    private TextView L1;
    private ImageView L2;
    private d4.b1 L3;
    private View L7;
    private MyScrollView M0;
    private ImageView M1;
    private ImageLinearLayout M2;
    d4.k M3;
    private View M7;
    private LinearLayout N0;
    private ImageLinearLayout N1;
    private TextView N2;
    private View N7;
    private ConstraintLayout O0;
    private ImageView O1;
    private TextView O2;
    private s4.a O3;
    private PackageInfo O4;
    private x3.b O5;
    private View O7;
    private MainVerticalSeekBar P0;
    private ImageView P1;
    private TextView P2;
    private String P4;
    private com.hy.syma.helper.h P5;
    private View P7;
    private ImageView Q0;
    private ImageView Q1;
    private TextView Q2;
    private com.hy.syma.helper.h Q5;
    List Q6;
    private View Q7;
    private ImageView R0;
    private ImageLinearLayout R1;
    private TextView R2;
    private View R7;
    private ImageView S0;
    private RockerControlView S1;
    private TextView S2;
    private View S6;
    private View S7;
    private ImageView T0;
    private RockerControlView T1;
    private ConstraintLayout T2;
    private View T6;
    private View T7;
    private TextView U0;
    private ImageView U1;
    private ImageView U2;
    private View U6;
    private View U7;
    private TextView V0;
    private TextView V1;
    private ImageView V2;
    private View V6;
    private View V7;
    private ImageView W0;
    private ImageView W1;
    private ConstraintLayout W2;
    private View W6;
    private View W7;
    private ImageView X0;
    private TextView X1;
    private RoundCornerProgressBar X2;
    private View X6;
    private View X7;
    private ConstraintLayout Y0;
    private ImageView Y1;
    private SensoryLeftView Y2;
    private int Y3;
    private int Y5;
    private View Y6;
    private View Y7;
    private ImageView Z0;
    private ImageView Z1;
    private RecyclerView Z2;
    private WifiInfo Z3;
    private int Z5;
    private View Z6;
    private View Z7;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private HomeLayout f4680a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private TextView f4681a2;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    private ConstraintLayout f4682a3;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    private t4.a f4683a4;

    /* JADX INFO: renamed from: a6, reason: collision with root package name */
    private int f4685a6;

    /* JADX INFO: renamed from: a7, reason: collision with root package name */
    private View f4686a7;
    private View a8;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private ConstraintLayout f4687b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private TextView f4688b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    private ImageLinearLayout f4689b3;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    private Bundle f4690b4;

    /* JADX INFO: renamed from: b6, reason: collision with root package name */
    private int f4692b6;

    /* JADX INFO: renamed from: b7, reason: collision with root package name */
    private View f4693b7;
    private View b8;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private ConstraintLayout f4694c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private TextView f4695c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    private ImageLinearLayout f4696c3;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    private com.hy.syma.helper.k f4697c4;

    /* JADX INFO: renamed from: c7, reason: collision with root package name */
    private View f4700c7;
    private View c8;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private ConstraintLayout f4702d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private ImageLinearLayout f4703d2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    private ImageView f4704d3;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    private FlySendInfo f4705d4;

    /* JADX INFO: renamed from: d6, reason: collision with root package name */
    private z3.b f4707d6;

    /* JADX INFO: renamed from: d7, reason: collision with root package name */
    private View f4708d7;
    private View d8;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private ConstraintLayout f4710e1;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private ImageLinearLayout f4711e2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    private ImageView f4712e3;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    private FlySendControl f4713e4;

    /* JADX INFO: renamed from: e6, reason: collision with root package name */
    private com.hy.syma.model.l f4715e6;

    /* JADX INFO: renamed from: e7, reason: collision with root package name */
    private View f4716e7;
    private View e8;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private ConstraintLayout f4718f1;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private TextView f4719f2;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    private ImageView f4720f3;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    private FlySendBaseInfo f4721f4;

    /* JADX INFO: renamed from: f6, reason: collision with root package name */
    private boolean f4723f6;
    private View f7;
    private View f8;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private ImageView f4725g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private TextView f4726g2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    private ConstraintLayout f4727g3;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    private FlySendCircleInfo f4728g4;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    private v3.a f4729g5;
    private View g7;
    private View g8;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private ImageView f4732h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private TextView f4733h2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    private TextView f4734h3;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    private FlyReceiveInfo f4735h4;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    private d4.w0 f4736h5;

    /* JADX INFO: renamed from: h6, reason: collision with root package name */
    private PowerManager.WakeLock f4737h6;
    private View h7;
    private View h8;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TextView f4739i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private TextView f4740i2;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    private WheelView f4741i3;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    private FlyReceiveInfo2 f4742i4;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    private String f4743i5;

    /* JADX INFO: renamed from: i6, reason: collision with root package name */
    private SensorManager f4744i6;
    private View i7;
    private View i8;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private TextView f4746j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private TextView f4747j2;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    private ImageView f4748j3;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    private FlyReceiveGPSInfo f4749j4;

    /* JADX INFO: renamed from: j6, reason: collision with root package name */
    private boolean f4751j6;
    private View j7;
    private View j8;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private TextView f4753k1;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private ImageView f4754k2;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    private ImageView f4755k3;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    private FlyReceiveBaseInfo f4756k4;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    private float f4757k5;

    /* JADX INFO: renamed from: k6, reason: collision with root package name */
    private View f4758k6;
    private View k7;
    private View k8;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private TextView f4760l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private ImageView f4761l2;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    private ImageView f4762l3;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    private b4.a f4763l4;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    private v3.b f4764l5;

    /* JADX INFO: renamed from: l6, reason: collision with root package name */
    private u3.a f4765l6;
    private View l7;
    private View l8;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private TextView f4767m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private TextView f4768m2;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    private ImageLinearLayout f4769m3;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private r4.c f4770m4;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    private g4.a f4771m5;
    private View m7;
    private View m8;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private TextView f4774n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private TextView f4775n2;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    private ImageLinearLayout f4776n3;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    private r0 f4777n4;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    private String f4778n5;
    private View n7;
    private View n8;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private TextView f4781o1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private ImageView f4782o2;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    private ConstraintLayout f4783o3;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    private long f4785o5;
    private View o7;
    private View o8;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private TextView f4788p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private RoundCornerProgressBar f4789p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    private HelperGridsView f4790p3;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    private long f4792p5;
    private View p7;
    private View p8;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private TextView f4795q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    private TextView f4796q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    private ConstraintLayout f4797q3;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    private SettingHelper f4798q4;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    private float f4799q5;

    /* JADX INFO: renamed from: q6, reason: collision with root package name */
    d4.b1 f4800q6;
    private View q7;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    d4.e0 f4801r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private TextView f4802r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    private View f4803r2;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    private TextView f4804r3;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    private com.hy.syma.model.b f4805r4;

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    private float f4806r5;

    /* JADX INFO: renamed from: r6, reason: collision with root package name */
    d4.b1 f4807r6;
    private View r7;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private TextView f4809s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    private View f4810s2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    private TextView f4811s3;

    /* JADX INFO: renamed from: s5, reason: collision with root package name */
    private float f4813s5;
    private View s7;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private m4.d f4815t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private TextView f4816t1;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    private TextView f4817t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    private TextView f4818t3;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    private int[] f4819t4;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    private int f4820t5;
    private View t7;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private ConstraintLayout f4823u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    private RockerControlSuperView f4824u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    private TextView f4825u3;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    private d4.b1 f4826u4;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    private int f4827u5;
    private View u7;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private TextView f4830v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private TextView f4831v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    private TextView f4832v3;
    private View v7;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private ConstraintLayout f4837w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private ImageView f4838w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    private TextView f4839w3;
    private View w7;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private ConstraintLayout f4844x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private ImageView f4845x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private TextView f4846x3;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    private com.hy.syma.mv.e f4848x5;
    private View x7;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private ConstraintLayout f4851y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private ImageView f4852y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    private LinearLayout f4853y3;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private boolean f4854y4;

    /* JADX INFO: renamed from: y6, reason: collision with root package name */
    private com.hy.syma.usb.a f4856y6;
    private View y7;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private ImageView f4858z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private Guideline f4859z2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    private ImageView f4860z3;

    /* JADX INFO: renamed from: z6, reason: collision with root package name */
    protected boolean f4863z6;
    private View z7;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f4701d0 = 100;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f4709e0 = 10;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f4717f0 = 100;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f4724g0 = 350;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private int f4731h0 = 100;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f4738i0 = 100;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f4745j0 = 10;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f4752k0 = 50;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private int f4759l0 = 10;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private int f4766m0 = -1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f4773n0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f4780o0 = 5;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f4787p0 = 5;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f4794q0 = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private final int f4808s0 = 4;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    DecimalFormat f4822u0 = new DecimalFormat("0.00");

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final int f4829v0 = 1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final int f4836w0 = 2;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final int f4843x0 = 3;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final int f4850y0 = 4;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final int f4857z0 = 5;
    private final int A0 = 6;
    private final int B0 = 7;
    private boolean D0 = false;
    private n4.d D3 = new n4.d();
    private boolean F3 = false;
    String I3 = "2K,30fps";
    String J3 = "2K_V,30fps";
    String K3 = "4K,30fps";
    private SDLSurface N3 = null;
    private boolean P3 = true;
    private boolean Q3 = false;
    private boolean R3 = false;
    private boolean S3 = false;
    private boolean T3 = false;
    private boolean U3 = false;
    private boolean V3 = false;
    private boolean W3 = true;
    private int X3 = 0;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    boolean f4784o4 = false;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    private int f4791p4 = 0;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    private boolean f4812s4 = false;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    private boolean f4833v4 = false;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    private int f4840w4 = 0;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private boolean f4847x4 = false;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private boolean f4861z4 = false;
    private boolean A4 = false;
    private boolean B4 = false;
    private int F4 = 0;
    private boolean G4 = false;
    private int H4 = 78;
    private int I4 = 0;
    private boolean J4 = false;
    private boolean K4 = false;
    private boolean L4 = false;
    private int M4 = 0;
    private int N4 = 0;
    private int Q4 = 0;
    private int R4 = 2;
    private boolean S4 = false;
    private volatile boolean T4 = false;
    private boolean U4 = false;
    private long V4 = 0;
    private long W4 = 0;
    private boolean X4 = false;
    private boolean Y4 = false;
    private int Z4 = 0;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    private boolean f4684a5 = true;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    private boolean f4691b5 = false;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    private boolean f4698c5 = false;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    private boolean f4706d5 = false;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    private boolean f4714e5 = false;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    private boolean f4722f5 = false;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    private float f4750j5 = 0.0f;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    private boolean f4834v5 = false;

    /* JADX INFO: renamed from: w5, reason: collision with root package name */
    private int f4841w5 = 0;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    private boolean f4855y5 = false;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    private boolean f4862z5 = true;
    private boolean A5 = false;
    private int C5 = 0;
    private int D5 = 0;
    private int E5 = 0;
    private int H5 = 0;
    private int I5 = 0;
    private int J5 = -1;
    private boolean K5 = false;
    private boolean L5 = false;
    private boolean M5 = false;
    private boolean N5 = false;
    private long R5 = 0;
    private String S5 = "";
    private long T5 = 0;
    private long U5 = 0;
    private long V5 = 0;
    private long W5 = 0;
    private long X5 = 0;

    /* JADX INFO: renamed from: c6, reason: collision with root package name */
    private boolean f4699c6 = false;

    /* JADX INFO: renamed from: g6, reason: collision with root package name */
    private SDLMain f4730g6 = null;

    /* JADX INFO: renamed from: m6, reason: collision with root package name */
    public float f4772m6 = 0.0f;

    /* JADX INFO: renamed from: n6, reason: collision with root package name */
    public boolean f4779n6 = false;

    /* JADX INFO: renamed from: o6, reason: collision with root package name */
    public boolean f4786o6 = false;

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    private Timer f4793p6 = new Timer();

    /* JADX INFO: renamed from: s6, reason: collision with root package name */
    public boolean f4814s6 = false;

    /* JADX INFO: renamed from: t6, reason: collision with root package name */
    public boolean f4821t6 = false;

    /* JADX INFO: renamed from: u6, reason: collision with root package name */
    private ArrayList f4828u6 = new ArrayList();

    /* JADX INFO: renamed from: v6, reason: collision with root package name */
    private int f4835v6 = -1;

    /* JADX INFO: renamed from: w6, reason: collision with root package name */
    private int f4842w6 = 0;

    /* JADX INFO: renamed from: x6, reason: collision with root package name */
    private int f4849x6 = 25;
    private View.OnTouchListener B6 = new k();
    private ArrayList D6 = new ArrayList();
    private int E6 = 0;
    private Handler F6 = new n();
    private boolean G6 = false;
    private com.hy.syma.model.d I6 = new com.hy.syma.model.d();
    private boolean J6 = false;
    private OutputStream K6 = null;
    private String L6 = "";
    public BroadcastReceiver M6 = new g0();
    private float[] N6 = new float[3];
    private float[] O6 = new float[3];
    private SensorEventListener P6 = new h0();
    int R6 = 0;

    class a implements b1.a {
        a() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                TMPActivity.this.C9();
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class a0 implements Runnable {
        a0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time();
            time.setToNow();
            TMPActivity.this.f4770m4.g(t4.m.c(t3.c.DATE_TIME_SET, time.year, time.month + 1, time.monthDay, time.hour, time.minute, time.second));
        }
    }

    class b implements b1.a {
        b() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                TMPActivity.this.w8();
                TMPActivity.this.V8(R.string.get_away, false);
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class b0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4869c;

        b0(int i7, int i8, int i9) {
            this.f4867a = i7;
            this.f4868b = i8;
            this.f4869c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4770m4.g(t4.m.n(t3.c.CMD_MAINCAMERA_PIXEL_FPS_SET, this.f4867a, this.f4868b, this.f4869c));
        }
    }

    class c implements b1.a {
        c() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                TMPActivity.this.y8();
                TMPActivity.this.V8(R.string.cross_sky, false);
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class c0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4874c;

        c0(int i7, int i8, int i9) {
            this.f4872a = i7;
            this.f4873b = i8;
            this.f4874c = i9;
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4770m4.g(t4.m.m(this.f4872a, this.f4873b, this.f4874c));
        }
    }

    class d implements b1.a {
        d() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                TMPActivity.this.z8();
                TMPActivity.this.V8(R.string.spiral, false);
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class d0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4879c;

        d0(t3.c cVar, String str, int i7) {
            this.f4877a = cVar;
            this.f4878b = str;
            this.f4879c = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4770m4.g(t4.m.k(this.f4877a, this.f4878b, this.f4879c));
        }
    }

    class e implements b1.a {
        e() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                TMPActivity.this.k9(t3.c.FORMAT, 0);
                TMPActivity.this.Y8(SDLActivity.getContext().getResources().getString(R.string.tf_format_in));
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
            TMPActivity.this.L3 = null;
        }
    }

    class e0 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4884c;

        e0(t3.c cVar, int i7, int i8) {
            this.f4882a = cVar;
            this.f4883b = i7;
            this.f4884c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4770m4.g(t4.m.j(this.f4882a, this.f4883b, this.f4884c));
        }
    }

    class f implements b1.a {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            TMPActivity.this.f4815t0.l(0);
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                TMPActivity.this.f4815t0.l(2);
                TMPActivity.this.F6.postDelayed(new Runnable() { // from class: com.hy.syma.activity.je
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5129a.c();
                    }
                }, 1000L);
                t4.d0.e(TMPActivity.this, R.string.ble_model);
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class f0 implements t0.b {
        f0() {
        }

        @Override // d4.t0.b
        public void a(ArrayList arrayList, boolean z7) {
            TMPActivity.this.F6.sendMessage(TMPActivity.this.F6.obtainMessage(86, 0, 0, arrayList));
        }
    }

    class g implements b1.a {

        class a implements a.h {
            a() {
            }

            @Override // b4.a.h
            public void a() {
                if (TMPActivity.this.F6.hasMessages(68)) {
                    TMPActivity.this.F6.removeMessages(68);
                }
                TMPActivity.this.F6.sendEmptyMessage(69);
            }
        }

        g() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                TMPActivity.this.f4763l4.C(new a());
                TMPActivity.this.f4763l4.z(TMPActivity.this.n0(), TMPActivity.this.f4749j4.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED);
                TMPActivity.this.f4691b5 = true;
                t4.d0.e(TMPActivity.this, R.string.sending);
                if (TMPActivity.this.F6.hasMessages(68)) {
                    TMPActivity.this.F6.removeMessages(68);
                }
                TMPActivity.this.F6.sendEmptyMessageDelayed(68, 10000L);
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class g0 extends BroadcastReceiver {
        g0() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            TMPActivity.this.H9();
        }
    }

    class h implements b1.a {
        h() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) {
            if (i7 == R.id.submit_tv) {
                TMPActivity.this.soundPoolHelper.A();
                TMPActivity.this.V8(R.string.start_surround, false);
                TMPActivity.this.f4728g4.setCircleGpsLat(TMPActivity.this.f4749j4.getAirplaneLat());
                TMPActivity.this.f4728g4.setCircleGpsLon(TMPActivity.this.f4749j4.getAirplaneLon());
                TMPActivity.this.f4728g4.setCircleSpeed(TMPActivity.this.f4684a5 ? TMPActivity.this.f4780o0 * (-10) : TMPActivity.this.f4780o0 * 10);
                TMPActivity.this.f4728g4.setCircleAltitude(TMPActivity.this.f4773n0 * 10);
                TMPActivity.this.f4728g4.setCircleRadius(TMPActivity.this.f4787p0 * 10);
                TMPActivity.this.f4728g4.setCircleNumber(TMPActivity.this.f4794q0);
                TMPActivity.this.f4763l4.v(TMPActivity.this.f4728g4);
                t4.d0.e(TMPActivity.this, R.string.sending);
                if (TMPActivity.this.f4702d1.getVisibility() == 0) {
                    TMPActivity.this.x8(2);
                }
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class h0 implements SensorEventListener {
        h0() {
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
            float attitudeYaw = TMPActivity.this.f4735h4.getAttitudeYaw() / 100.0f;
            TMPActivity tMPActivity = TMPActivity.this;
            double dL0 = tMPActivity.l0();
            double dM0 = TMPActivity.this.m0();
            TMPActivity tMPActivity2 = TMPActivity.this;
            float fA6 = (float) tMPActivity.A6(dL0, dM0, tMPActivity2.K, tMPActivity2.L);
            double dL02 = TMPActivity.this.l0();
            double dM02 = TMPActivity.this.m0();
            TMPActivity tMPActivity3 = TMPActivity.this;
            float fA = t4.n.a(dL02, dM02, tMPActivity3.K, tMPActivity3.L) / 300.0f;
            if (fA > 100.0f) {
                fA6 = 0.0f;
                fA = 0.0f;
            } else if (fA > 1.0f) {
                fA = 1.0f;
            }
            TMPActivity.this.J0.d(f7, attitudeYaw, fA6, fA);
            TMPActivity.this.J0.invalidate();
            TMPActivity.this.H0.setRotation(f7);
        }
    }

    class i implements w0.b {
        i() {
        }

        @Override // d4.w0.b
        public void a() {
            TMPActivity.this.x();
            TMPActivity.this.f4705d4.setAutoTakeoff(1);
            TMPActivity.this.s8();
            TMPActivity.this.F6.sendEmptyMessageDelayed(4, 1000L);
            TMPActivity.this.q9();
            TMPActivity tMPActivity = TMPActivity.this;
            tMPActivity.W.s(tMPActivity.Q, tMPActivity.R, tMPActivity.l0(), TMPActivity.this.m0(), TMPActivity.this.J);
        }
    }

    class i0 implements Runnable {
        i0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4705d4.setGoaway(0);
            TMPActivity.this.s8();
            TMPActivity.this.f4763l4.q();
        }
    }

    class j implements w0.b {
        j() {
        }

        @Override // d4.w0.b
        public void a() {
            TMPActivity.this.f4705d4.setGpsMode(1);
            TMPActivity.this.s8();
            TMPActivity.this.F6.sendEmptyMessageDelayed(65, 500L);
            TMPActivity.this.F6.sendEmptyMessageDelayed(74, 600L);
            TMPActivity.this.F6.sendEmptyMessageDelayed(71, 1600L);
        }
    }

    class j0 implements Runnable {
        j0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4713e4.setFarFly(0);
            TMPActivity.this.f4713e4.setDis_setting(0);
            TMPActivity.this.f4763l4.H(TMPActivity.this.f4713e4);
        }
    }

    class k implements View.OnTouchListener {
        k() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (TMPActivity.q8) {
                Log.d("Main70Activity", "homeOnTouchLister；" + motionEvent.getAction());
            }
            if (motionEvent.getAction() == 1) {
                TMPActivity.this.y9();
                TMPActivity.this.r9();
            }
            return true;
        }
    }

    class k0 implements Runnable {
        k0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4705d4.setFastup(0);
            TMPActivity.this.s8();
        }
    }

    class l implements b1.a {
        l() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) throws Throwable {
            if (i7 == R.id.submit_tv) {
                if (TMPActivity.this.S4) {
                    t4.d0.e(TMPActivity.this, R.string.open_vison_follow_tips);
                } else {
                    if (!TMPActivity.this.f4703d2.isSelected()) {
                        TMPActivity.this.f4703d2.setSelected(true);
                        TMPActivity.this.f4722f5 = true;
                        TMPActivity.this.f4705d4.setCtrlPanel(1);
                        TMPActivity.this.s8();
                        if (TMPActivity.this.V3) {
                            TMPActivity.this.x9();
                        }
                    }
                    TMPActivity tMPActivity = TMPActivity.this;
                    t4.z.a(tMPActivity, tMPActivity.P4, "开启主人模式");
                    TMPActivity.s8 = 7;
                    TMPActivity tMPActivity2 = TMPActivity.this;
                    tMPActivity2.x6(tMPActivity2.f4791p4, TMPActivity.s8, TMPActivity.this.f4722f5);
                    TMPActivity.this.O8(TMPActivity.s8);
                    TMPActivity.this.S8(true);
                    TMPActivity.this.C0();
                    if (TMPActivity.this.F6.hasMessages(34)) {
                        TMPActivity.this.F6.removeMessages(34);
                        TMPActivity.this.Y1.setVisibility(4);
                    }
                    TMPActivity.this.x8(5);
                    TMPActivity.this.G1.setText(TMPActivity.this.getResources().getString(R.string.master_track_roll_tips));
                    TMPActivity.this.G1.g();
                }
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5837c);
            b1Var.dismiss();
        }
    }

    class l0 implements Runnable {
        l0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4713e4.setSkyFly(0);
            TMPActivity.this.f4713e4.setDis_setting(0);
            TMPActivity.this.f4763l4.H(TMPActivity.this.f4713e4);
        }
    }

    class m implements b1.a {
        m() {
        }

        @Override // d4.b1.a
        public void a(View view, int i7, d4.b1 b1Var) throws Throwable {
            if (i7 == R.id.submit_tv) {
                if (TMPActivity.this.S4) {
                    t4.d0.e(TMPActivity.this, R.string.open_vison_follow_tips);
                } else {
                    if (!TMPActivity.this.f4703d2.isSelected()) {
                        TMPActivity.this.f4703d2.setSelected(true);
                        TMPActivity.this.f4722f5 = true;
                        TMPActivity.this.f4705d4.setCtrlPanel(1);
                        TMPActivity.this.s8();
                        if (TMPActivity.this.V3) {
                            TMPActivity.this.x9();
                        }
                    }
                    TMPActivity tMPActivity = TMPActivity.this;
                    t4.z.a(tMPActivity, tMPActivity.P4, "开启手掌控制模式");
                    TMPActivity.s8 = 5;
                    com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
                    iVar.k(iVar.f5837c);
                    TMPActivity tMPActivity2 = TMPActivity.this;
                    tMPActivity2.x6(tMPActivity2.f4791p4, TMPActivity.s8, TMPActivity.this.f4722f5);
                    TMPActivity.this.O8(TMPActivity.s8);
                    if (TMPActivity.this.F6.hasMessages(34)) {
                        TMPActivity.this.F6.removeMessages(34);
                        TMPActivity.this.Y1.setVisibility(4);
                    }
                    TMPActivity.this.C0();
                    TMPActivity.this.x8(5);
                    TMPActivity.this.G1.setText(TMPActivity.this.getResources().getString(R.string.palm_track_roll_tips));
                    TMPActivity.this.G1.g();
                }
            }
            com.hy.syma.helper.i iVar2 = TMPActivity.this.soundPoolHelper;
            iVar2.k(iVar2.f5837c);
            b1Var.dismiss();
        }
    }

    class m0 implements e0.f {
        m0() {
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
                com.hy.syma.activity.TMPActivity r0 = com.hy.syma.activity.TMPActivity.this
                d4.e0 r0 = r0.f4801r0
                r0.e()
                com.hy.syma.activity.TMPActivity r1 = com.hy.syma.activity.TMPActivity.this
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
                com.hy.syma.helper.SettingHelper r0 = com.hy.syma.activity.TMPActivity.N3(r1)
                float r0 = r0.D()
                double r2 = (double) r0
                com.hy.syma.activity.TMPActivity r0 = com.hy.syma.activity.TMPActivity.this
                com.hy.syma.helper.SettingHelper r0 = com.hy.syma.activity.TMPActivity.N3(r0)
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
                com.hy.syma.activity.TMPActivity r0 = com.hy.syma.activity.TMPActivity.this
                r0.B0()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.TMPActivity.m0.a():void");
        }

        @Override // d4.e0.f
        public void onClose() {
            TMPActivity tMPActivity = TMPActivity.this;
            tMPActivity.f4766m0 = tMPActivity.f4798q4.p0();
            if (TMPActivity.this.f4798q4.f()) {
                TMPActivity.this.G1.setVisibility(0);
                TMPActivity.this.G1.g();
            } else {
                TMPActivity.this.G1.setVisibility(8);
            }
            TMPActivity tMPActivity2 = TMPActivity.this;
            tMPActivity2.f5921w = tMPActivity2.f4798q4.s();
            TMPActivity tMPActivity3 = TMPActivity.this;
            tMPActivity3.f5922x = tMPActivity3.f4798q4.r();
            TMPActivity tMPActivity4 = TMPActivity.this;
            tMPActivity4.w0(tMPActivity4.f5921w);
            TMPActivity.this.F8();
            TMPActivity.this.E8();
            TMPActivity.this.c0();
        }
    }

    class n extends Handler {

        class a implements b1.a {
            a() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) throws Throwable {
                if (i7 != R.id.calibrate_btn) {
                    if (i7 != R.id.cancel_btn) {
                        return;
                    }
                    com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
                    iVar.k(iVar.f5837c);
                    b1Var.dismiss();
                    return;
                }
                TMPActivity tMPActivity = TMPActivity.this;
                t4.z.a(tMPActivity, tMPActivity.P4, "水平校准");
                TMPActivity.this.f4705d4.setLevelCor(1);
                TMPActivity.this.s8();
                TMPActivity.this.F6.sendEmptyMessageDelayed(16, 1000L);
                com.hy.syma.helper.i iVar2 = TMPActivity.this.soundPoolHelper;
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
                    TMPActivity.this.f4798q4.Y1(false);
                } else if (i7 == R.id.submit_tv) {
                    TMPActivity.this.k9(t3.c.FORMAT, 2);
                    TMPActivity.this.Y8(SDLActivity.getContext().getResources().getString(R.string.tf_format_in));
                }
                com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
                TMPActivity.this.L3 = null;
            }
        }

        class c implements b1.a {
            c() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.cancel_tv) {
                    t4.d0.e(TMPActivity.this, R.string.tf_format_cancel);
                } else if (i7 == R.id.submit_tv) {
                    TMPActivity.this.k9(t3.c.FORMAT, 0);
                    TMPActivity.this.Y8(SDLActivity.getContext().getResources().getString(R.string.tf_format_in));
                }
                com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
                TMPActivity.this.L3 = null;
            }
        }

        class d implements b1.a {
            d() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.cancel_tv) {
                    TMPActivity.this.f4763l4.i();
                    TMPActivity.this.f4833v4 = true;
                } else if (i7 == R.id.submit_tv) {
                    TMPActivity.this.f4833v4 = true;
                    TMPActivity.this.F6.sendEmptyMessage(74);
                    TMPActivity.this.F6.sendEmptyMessageDelayed(71, 1000L);
                }
                TMPActivity.this.f4826u4.dismiss();
                TMPActivity.this.f4826u4 = null;
            }
        }

        class e extends TimerTask {
            e() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (TMPActivity.this.O6()) {
                    int i7 = TMPActivity.this.Z5;
                    int i8 = (TMPActivity.this.f4692b6 * 8) / 1024;
                    byte b8 = (byte) ((i8 >> 8) & 255);
                    byte b9 = (byte) (i8 & 255);
                    byte b10 = (byte) (i7 & 255);
                    TMPActivity.this.f4763l4.x(new byte[]{-120, 7, b8, b9, b10, (byte) ((b10 ^ (b9 ^ b8)) & 255), -103});
                }
            }
        }

        class f implements f1.c {
            f() {
            }

            @Override // f1.c
            public boolean a(o0.o oVar, Object obj, g1.h hVar, boolean z7) {
                return false;
            }

            @Override // f1.c
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean b(Bitmap bitmap, Object obj, g1.h hVar, l0.a aVar, boolean z7) {
                if (n.this.hasMessages(36)) {
                    TMPActivity.this.Z1.setVisibility(0);
                }
                return false;
            }
        }

        class g implements b1.a {
            g() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                switch (i7) {
                    case R.id.check_tv /* 2131296479 */:
                        TMPActivity.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
                        break;
                    case R.id.select_iv /* 2131297524 */:
                        if (!view.isSelected()) {
                            view.setSelected(true);
                            TMPActivity.this.f4798q4.T0(false);
                        } else {
                            view.setSelected(false);
                            TMPActivity.this.f4798q4.T0(true);
                        }
                        break;
                    case R.id.select_tv /* 2131297525 */:
                        View viewB = b1Var.b(R.id.select_iv);
                        if (!viewB.isSelected()) {
                            viewB.setSelected(true);
                            TMPActivity.this.f4798q4.T0(false);
                        } else {
                            viewB.setSelected(false);
                            TMPActivity.this.f4798q4.T0(true);
                        }
                        break;
                    case R.id.submit_tv /* 2131297625 */:
                        b1Var.dismiss();
                        TMPActivity.this.C0 = null;
                        break;
                }
                com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
            }
        }

        class h implements b1.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ArrayList f4911a;

            h(ArrayList arrayList) {
                this.f4911a = arrayList;
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                if (i7 == R.id.submit_tv) {
                    TMPActivity.this.F6.sendMessage(TMPActivity.this.F6.obtainMessage(116, 1, 0, this.f4911a));
                }
                b1Var.dismiss();
            }
        }

        class i implements b1.a {
            i() {
            }

            @Override // d4.b1.a
            public void a(View view, int i7, d4.b1 b1Var) {
                com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
                iVar.k(iVar.f5837c);
                b1Var.dismiss();
            }
        }

        n() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:365:0x0e43  */
        /* JADX WARN: Removed duplicated region for block: B:366:0x0e45  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void handleMessage(android.os.Message r26) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 11185
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.TMPActivity.n.handleMessage(android.os.Message):void");
        }
    }

    class n0 implements Runnable {
        n0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4705d4.setTurnaround(0);
            TMPActivity.this.s8();
        }
    }

    class o implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4916b;

        o(int i7, int i8) {
            this.f4915a = i7;
            this.f4916b = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                int i7 = this.f4915a;
                if (i7 > 0) {
                    Thread.sleep(i7);
                }
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            TMPActivity.this.f4770m4.g(t4.m.d(t3.c.CMD_CAMERA_RESO_FPS_GET, this.f4916b));
        }
    }

    class o0 implements Runnable {
        o0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4713e4.setSpiraFly(0);
            TMPActivity.this.f4763l4.H(TMPActivity.this.f4713e4);
        }
    }

    class p implements Runnable {
        p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintLayout.LayoutParams layoutParams = TMPActivity.this.B;
            TMPActivity.this.f4758k6.setLayoutParams(new FrameLayout.LayoutParams(((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height, 17));
        }
    }

    class p0 implements Runnable {
        p0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TMPActivity.this.f4856y6.i0()) {
                t4.y.c(TMPActivity.this.f4770m4, t3.c.CMD_GET_WIFI_SIGNAL_CONF, "wifi_signal_config", 0);
                return;
            }
            try {
                if (l4.a.h(SDLActivity.getContext()).c(-1, "/tmp/", "acschan.conf", t4.f.j(), null, 113)) {
                    TMPActivity.this.o6(t4.i.e(t4.f.j() + "/acschan.conf"));
                } else {
                    t4.y.c(TMPActivity.this.f4770m4, t3.c.CMD_GET_WIFI_SIGNAL_CONF, "wifi_signal_config", 0);
                }
            } catch (IOException e8) {
                e8.printStackTrace();
                t4.y.c(TMPActivity.this.f4770m4, t3.c.CMD_GET_WIFI_SIGNAL_CONF, "wifi_signal_config", 0);
            }
        }
    }

    class q implements Runnable {
        q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4783o3.setVisibility(8);
        }
    }

    private class q0 extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int[] f4922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4924c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f4926e = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Object f4925d = new Object();

        public q0() {
        }

        public void a(int i7, int i8, int[] iArr) {
            this.f4922a = iArr;
            this.f4923b = i7;
            this.f4924c = i8;
            synchronized (this.f4925d) {
                this.f4925d.notify();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (TMPActivity.q8) {
                Log.i("Main70Activity", "TakePhotoThread start");
            }
            com.hy.syma.helper.i iVar = TMPActivity.this.soundPoolHelper;
            iVar.k(iVar.f5836b);
            TMPActivity.this.f4847x4 = true;
            TMPActivity.this.f4798q4.T();
            t4.f.p(SDLActivity.getContext());
            t4.f.o(1);
            if (!TMPActivity.this.S4 && TMPActivity.this.f4798q4.o0() && !TMPActivity.this.D6().j() && TMPActivity.this.f4707d6.b() == 0 && TMPActivity.this.E4 != 800 && !TMPActivity.this.N6()) {
                TMPActivity.B3(TMPActivity.this);
                throw null;
            }
            if (TMPActivity.q8) {
                Log.i("Main70Activity", "TakePhotoThread result:false");
            }
            String strV = t4.f.p(TMPActivity.this).v(1);
            if (TMPActivity.q8) {
                Log.i("Main70Activity", "TakePhotoThread jpegPath:" + strV);
            }
            if (strV != null) {
                if (TMPActivity.this.D6() == null) {
                    return;
                }
                if (TMPActivity.q8) {
                    Log.i("Main70Activity", "TakePhotoThread take data");
                }
                if (TMPActivity.this.S4) {
                    TMPActivity.this.D6().r(1280, 720);
                } else {
                    TMPActivity.this.D6().r(1280, 720);
                }
                try {
                    synchronized (this.f4925d) {
                        this.f4925d.wait();
                    }
                    if (TMPActivity.q8) {
                        Log.i("Main70Activity", "TakePhotoThread create photo start");
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f4923b, this.f4924c, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.copyPixelsFromBuffer(IntBuffer.wrap(this.f4922a));
                    try {
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(new File(strV)));
                        t4.q.b(TMPActivity.this.getApplicationContext(), strV);
                    } catch (FileNotFoundException e8) {
                        e8.printStackTrace();
                    }
                    if (TMPActivity.q8) {
                        Log.i("Main70Activity", "TakePhotoThread create photo end");
                    }
                } catch (InterruptedException e9) {
                    e9.printStackTrace();
                    if (TMPActivity.this.F6 != null) {
                        TMPActivity.this.F6.sendEmptyMessage(40);
                    }
                }
            } else if (TMPActivity.this.F6 != null) {
                TMPActivity.this.F6.sendEmptyMessage(40);
            }
            TMPActivity.this.f4847x4 = false;
            TMPActivity.this.T4 = false;
        }
    }

    class r implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4930c;

        r(int i7, String str, int i8) {
            this.f4928a = i7;
            this.f4929b = str;
            this.f4930c = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4770m4.g(t4.m.l(t3.c.CMD_CAMERA_RESO_FPS_SET, this.f4928a, this.f4929b, this.f4930c));
        }
    }

    private class r0 extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f4932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f4933b;

        public r0() {
            byte[] bArr = new byte[17];
            this.f4933b = bArr;
            this.f4933b = SDLActivity.getEncData(bArr, bArr.length);
            if (TMPActivity.q8) {
                Log.i("Main70Activity", "live555 TcpInitThread dst getEncData:" + t4.c.b(this.f4933b));
            }
        }

        public boolean a() {
            return this.f4932a;
        }

        public void b(boolean z7) {
            this.f4932a = z7;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            if (TMPActivity.q8) {
                Log.i("Main70Activity", "TcpInitThread；");
            }
            while (!this.f4932a) {
                if (TMPActivity.this.f4770m4.b()) {
                    if (SDLActivity.isPassEnc()) {
                        if (TMPActivity.q8) {
                            Log.i("Main70Activity", "outputBufferIndex TcpInitThread live555 followMode；MSG_TCP_CONNECTED");
                        }
                        TMPActivity.this.F6.sendEmptyMessage(33);
                        this.f4932a = true;
                        return;
                    }
                    TMPActivity.this.f4770m4.h(this.f4933b);
                }
                try {
                    Thread.sleep(800L);
                } catch (InterruptedException e8) {
                    e8.printStackTrace();
                }
            }
        }
    }

    class s implements a.InterfaceC0155a {
        s() {
        }

        @Override // u3.a.InterfaceC0155a
        public void a(float f7, float f8, float f9) {
            if (TMPActivity.q8) {
                Log.i("Main70Activity", "onScale: " + f7 + "; x:" + f8 + "; y:" + f9);
            }
            TMPActivity.this.D6().n(f7, f8, f9);
        }

        @Override // u3.a.InterfaceC0155a
        public void b() {
            TMPActivity tMPActivity = TMPActivity.this;
            if (tMPActivity.f4863z6) {
                return;
            }
            tMPActivity.r9();
        }

        @Override // u3.a.InterfaceC0155a
        public void c(int i7, int i8) {
            TMPActivity.this.C0();
            TMPActivity.this.I6(true);
        }

        @Override // u3.a.InterfaceC0155a
        public void d() {
            TMPActivity tMPActivity = TMPActivity.this;
            if (tMPActivity.f4863z6) {
                return;
            }
            tMPActivity.d9();
        }
    }

    class t implements e0.e {
        t() {
        }

        @Override // d4.e0.e
        public boolean a(int i7, int i8) {
            t4.y.c(TMPActivity.this.f4770m4, t3.c.CMD_CHANNEL_SET, "channel", i8);
            TMPActivity.this.Y8(SDLActivity.getContext().getResources().getString(R.string.set_channel_ing));
            TMPActivity.this.F6.sendEmptyMessageDelayed(StatusLine.HTTP_PERM_REDIRECT, 5000L);
            return true;
        }
    }

    class u implements s0.x {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TMPActivity.this.f4705d4.setMagCor(0);
                b4.a.n().J(TMPActivity.this.f4705d4);
            }
        }

        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TMPActivity.this.f4705d4.setLevelCor(0);
                b4.a.n().J(TMPActivity.this.f4705d4);
            }
        }

        u() {
        }

        @Override // d4.s0.x
        public boolean a() {
            TMPActivity.this.f4801r0.e();
            TMPActivity.this.B0();
            TMPActivity.this.K8(4);
            TMPActivity.this.T2.setVisibility(0);
            TMPActivity.this.f4837w1.setVisibility(4);
            TMPActivity.this.d0();
            TMPActivity.this.P8(1);
            return false;
        }

        @Override // d4.s0.x
        public boolean b() {
            TMPActivity.this.f4801r0.e();
            TMPActivity.this.f4705d4.setMagCor(1);
            b4.a.n().J(TMPActivity.this.f4705d4);
            new Handler().postDelayed(new a(), 1000L);
            return true;
        }

        @Override // d4.s0.x
        public boolean c(int i7, String str) {
            if (!TMPActivity.this.O6()) {
                t4.d0.e(TMPActivity.this, R.string.connect_device);
                return false;
            }
            if (TMPActivity.this.Q3) {
                t4.d0.e(TMPActivity.this, R.string.switch_record_tips);
                return false;
            }
            TMPActivity.this.E6 = i7;
            TMPActivity.this.s6(str);
            return true;
        }

        @Override // d4.s0.x
        public void d() {
            TMPActivity.this.D9();
        }

        @Override // d4.s0.x
        public boolean e() {
            TMPActivity.this.f4801r0.e();
            TMPActivity.this.f4705d4.setLevelCor(1);
            b4.a.n().J(TMPActivity.this.f4705d4);
            new Handler().postDelayed(new b(), 1000L);
            return true;
        }

        @Override // d4.s0.x
        public boolean f(int i7, String str) {
            if (!TMPActivity.this.O6()) {
                t4.d0.e(TMPActivity.this, R.string.connect_device);
                return false;
            }
            if (TMPActivity.this.Q3) {
                t4.d0.e(TMPActivity.this, R.string.switch_record_tips);
                return false;
            }
            if (i7 == 0) {
                TMPActivity.this.f9(1280, 720, 25);
                TMPActivity.this.f4849x6 = 25;
            } else if (i7 == 1) {
                TMPActivity.this.f9(1280, 720, 30);
                TMPActivity.this.f4849x6 = 30;
            } else if (i7 == 2) {
                TMPActivity.this.f9(1280, 720, 40);
                TMPActivity.this.f4849x6 = 40;
            } else if (i7 == 3) {
                TMPActivity.this.f9(2048, 1080, 25);
                TMPActivity.this.f4849x6 = 25;
            }
            TMPActivity.this.f4835v6 = i7;
            TMPActivity.this.D9();
            return true;
        }
    }

    class v implements a4.b {
        v() {
        }

        @Override // a4.b
        public void a(int i7, int i8, int[] iArr) {
            Log.i("Main70Activity", "TakePhotoThread onReadPixelRGBA:" + i7 + "," + i8);
            if (TMPActivity.this.H6 != null) {
                TMPActivity.this.H6.a(i7, i8, iArr);
            }
        }

        @Override // a4.b
        public void b() {
            TMPActivity.this.D6().m(TMPActivity.this.f4707d6.a());
        }
    }

    class w implements k.b {
        w() {
        }

        @Override // d4.k.b
        public void a() {
            TMPActivity.this.M3 = null;
        }
    }

    class x implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4943b;

        x(t3.c cVar, int i7) {
            this.f4942a = cVar;
            this.f4943b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4770m4.g(t4.m.e(this.f4942a, this.f4943b));
        }
    }

    class y implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r4.c f4945a;

        y(r4.c cVar) {
            this.f4945a = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4945a.g(t4.m.i(1, ""));
        }
    }

    class z implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t3.c f4946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4947b;

        z(t3.c cVar, int i7) {
            this.f4946a = cVar;
            this.f4947b = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            TMPActivity.this.f4770m4.g(t4.m.b(this.f4946a, this.f4947b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double A6(double d8, double d9, double d10, double d11) {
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
    public void A8() {
        if (q8) {
            Log.i("Main70Activity", "mWakeLock previewStart ");
        }
        ViewGroup.LayoutParams layoutParamsA = t4.f0.a(this, this.f5908j);
        SDLActivity.setRect(0, 0, layoutParamsA.width, layoutParamsA.height);
        if (this.f4730g6 == null) {
            if (this.F6.hasMessages(3)) {
                this.F6.removeMessages(3);
            }
            this.F6.sendEmptyMessage(3);
            s8();
            SDLMain sDLMain = new SDLMain(s8);
            this.f4730g6 = sDLMain;
            sDLMain.start();
            this.G5 = this.D4;
            this.H5 = this.E4;
            if (q8) {
                Log.d("Main70Activity", "onSetYuvBuffer changeInputSize previewStart--------------");
            }
            int[] iArrG6 = G6(this.D4, this.E4);
            int i7 = iArrG6[0];
            int i8 = iArrG6[1];
            if (q8) {
                Log.d("Main70Activity", "onSetYuvBuffer changeInputSize previewStart:" + this.G5 + "; height:" + this.H5 + " surfaceWidth:" + i7 + " " + i8);
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i7, i8, 17);
            if (this.f4751j6 || this.f4863z6) {
                O8(10);
            } else {
                O8(s8);
            }
            k.b bVar = new k.b();
            bVar.f8632c = 8;
            bVar.f8631b = 8;
            bVar.f8630a = 8;
            bVar.f8633d = 8;
            bVar.f8651v = true;
            Log.i("Main70Activity", "live555 surfaceWidth:" + i7 + "; width:" + layoutParamsA.width + " " + this.D4);
            this.f4758k6.setLayoutParams(layoutParams);
            u3.a aVar = new u3.a(D6(), null, this.f5910l, this.f5911m);
            this.f4765l6 = aVar;
            aVar.b(new s());
            D6().J(new v());
            this.f4758k6.setAlpha(0.0f);
            this.f5908j.addView(this.f4758k6);
            if (!this.f5909k) {
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(new ViewGroup.MarginLayoutParams(this.f5908j.getLayoutParams()));
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = this.f5910l;
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.f5911m;
                this.f5908j.setLayoutParams(layoutParams2);
                this.f5909k = true;
            }
            D6().Q(this.P5);
            if (D6() != null) {
                D6().I(this.f4849x6);
            }
            this.f4699c6 = true;
            this.f4737h6.acquire();
            k9(t3.c.CMD_GET_VIDEO_STATUS, 0);
        }
        this.f4758k6.setOnTouchListener(this.f4765l6);
    }

    private void A9() {
        if (q8) {
            Log.i("Main70Activity", "udpStart");
        }
        this.O3.start();
    }

    static /* bridge */ /* synthetic */ o3.h B3(TMPActivity tMPActivity) {
        tMPActivity.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B6(int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new o(i8, i7)));
    }

    private void B8() {
        D8(this.U4, true, false, false);
        if (this.f4730g6 != null) {
            try {
                SDLActivity.quitSDL();
                this.f4730g6.join();
            } catch (InterruptedException e8) {
                e8.printStackTrace();
            }
            this.f4730g6 = null;
        }
        if (this.f4737h6.isHeld()) {
            this.f4737h6.release();
        }
    }

    private void B9() {
        if (this.O3 != null) {
            if (q8) {
                Log.i("Main70Activity", "udpStop");
            }
            this.O3.b(null);
            this.O3.c();
            this.O3 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C8(boolean z7, boolean z8) {
        int[] iArr;
        if (O6()) {
            if (this.f4798q4.j() && ((iArr = this.f4819t4) == null || (iArr[0] * 1.0f) / iArr[1] < 0.1d)) {
                this.F6.sendEmptyMessage(39);
                return;
            }
            if (this.Q3 || this.T4 || t4.s.b()) {
                return;
            }
            this.Q3 = true;
            this.U4 = z7;
            this.f4705d4.setVideo(1);
            s8();
            if (z8 && ((!this.f4856y6.i0() || !z7) && (!z7 || this.f4805r4.h() == 7 || this.f4805r4.h() == 9))) {
                k9(t3.c.VID_ENC_START, -1);
            }
            if (this.f4735h4.getArmed() == 2) {
                this.f4820t5++;
            }
            String strV = t4.f.p(getApplicationContext()).v(0);
            this.f4743i5 = strV;
            if (strV == null) {
                this.F6.sendEmptyMessage(39);
                return;
            }
            if (!N6()) {
                if (this.f4863z6 || this.f4751j6) {
                    this.O5 = new x3.b(SDLActivity.getContext(), 720, 1280, false, null, null, this.f4849x6);
                } else {
                    this.O5 = new x3.b(getApplicationContext(), 1280, 720, false, null, null, this.f4849x6);
                }
                D6().u(this.O5);
                if (this.B4) {
                    y3.c cVar = new y3.c();
                    this.C4 = cVar;
                    cVar.execute(new Void[0]);
                }
                com.hy.syma.model.b bVar = this.f4805r4;
                this.G1.setText(getString(R.string.record_roll_tips, (bVar == null || bVar.e() < 10008.0f) ? "720P" : "2K"));
                this.G1.g();
                this.Y3 = 0;
                this.F6.sendEmptyMessageDelayed(1, 1000L);
                this.M1.setSelected(true);
                if (this.f4798q4.j()) {
                    this.f4688b2.setText("TF:" + t4.c0.m(this.Y3));
                } else {
                    this.f4688b2.setText(t4.c0.m(this.Y3));
                }
                this.f4688b2.setVisibility(0);
                return;
            }
            this.L2.setImageResource(R$drawable.btn_video_suspended_pre);
            Context applicationContext = getApplicationContext();
            com.hy.syma.model.l lVar = this.f4715e6;
            this.O5 = new x3.b(applicationContext, 1280, 720, lVar != null, lVar, null, this.f4849x6);
            D6().u(this.O5);
            this.Y3 = 0;
            this.F6.sendEmptyMessageDelayed(1, 1000L);
            if (this.f4798q4.j()) {
                this.f4695c2.setText("TF:" + t4.c0.m(this.Y3));
            } else {
                this.f4695c2.setText(t4.c0.m(this.Y3));
            }
            this.f4695c2.setVisibility(0);
            if (this.f4715e6 != null) {
                Log.e("Main70Activity", "mediaCodecManager:" + this.f4715e6.toString());
                if (this.f4723f6) {
                    this.E2.setText(t4.c0.m(0));
                    this.F2.setText(t4.c0.m(this.f4715e6.c()));
                    this.D2.setMax(this.f4715e6.c());
                } else {
                    this.E2.setText(this.f4715e6.g() + "s");
                    this.F2.setText(this.f4715e6.g() + "s");
                    this.D2.setMax(this.f4715e6.g());
                }
                this.B5.c(this.f4715e6.b());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D8(boolean z7, boolean z8, boolean z9, boolean z10) {
        Log.i("Main70Activity", "recordStop:" + z8 + " " + z9 + " " + z10);
        if (this.Q3) {
            this.f4705d4.setVideo(0);
            s8();
            if (z8 && ((!this.f4856y6.i0() || !z7) && (!z7 || this.f4805r4.h() == 7 || this.f4805r4.h() == 9))) {
                k9(t3.c.VID_ENC_STOP, -1);
            }
            this.Q3 = false;
            this.S3 = false;
            D6().v();
            if (!N6()) {
                y3.c cVar = this.C4;
                if (cVar != null) {
                    cVar.b(false);
                }
                this.F6.removeMessages(1);
                this.M1.setSelected(false);
                this.f4688b2.setText(t4.c0.m(this.Y3));
                this.f4688b2.setVisibility(4);
                SettingHelper.O(SDLActivity.getContext()).j1(new ArrayList());
                return;
            }
            this.L2.setImageResource(R$drawable.btn_video_suspended);
            this.F6.removeMessages(1);
            this.B5.b();
            this.E2.setText(t4.c0.m(0));
            this.F2.setText(t4.c0.m(0));
            this.f4695c2.setText(t4.c0.m(this.Y3));
            this.f4695c2.setVisibility(4);
            this.D2.setProgress(0);
            if (z10) {
                return;
            }
            d4.t0 t0Var = new d4.t0();
            this.F5 = t0Var;
            t0Var.m(z9);
            this.F5.l(new f0());
            Bundle bundle = new Bundle();
            bundle.putString("extra_dialog_title_key", getResources().getString(R.string.saving));
            bundle.putBoolean("extra_dialog_cancelable", false);
            this.F5.setArguments(bundle);
            this.F5.show(getSupportFragmentManager(), d4.u0.class.getSimpleName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D9() {
        int i7;
        if (!this.f4798q4.B0() || (i7 = this.f4835v6) < 0) {
            this.B2.setText("");
        } else {
            this.B2.setText(((String) this.f4828u6.get(i7)).substring(0, ((String) this.f4828u6.get(this.f4835v6)).indexOf("(")));
        }
    }

    private List E6() {
        if (q8) {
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
                        if (q8) {
                            Log.i("Main70Activity", " " + codecInfoAt.getName() + " supporting video/hevc");
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E9(int i7) {
        this.X1.setText((i7 / 10.0f) + ExifInterface.GPS_MEASUREMENT_INTERRUPTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8() {
        this.f4790p3.setShowGrids(this.f4798q4.J());
        this.f4790p3.setShowX(this.f4798q4.L());
        this.f4790p3.setShowStar(this.f4798q4.K());
        if (this.f4790p3.b()) {
            this.f4790p3.setVisibility(0);
        } else {
            this.f4790p3.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F9(int i7, boolean z7) {
        this.f4768m2.setText(i7 + "%");
        this.f4789p2.setProgress((float) i7);
        if (z7) {
            if (i7 >= 80) {
                this.f4789p2.setProgressColor(-16711936);
                this.f4761l2.setImageResource(R$drawable.f7mini_caokong_dianliang4);
            } else if (i7 >= 60) {
                this.f4789p2.setProgressColor(-16711936);
                this.f4761l2.setImageResource(R$drawable.f7mini_caokong_dianliang3_1);
            } else if (i7 >= 40) {
                this.f4789p2.setProgressColor(-16711936);
                this.f4761l2.setImageResource(R$drawable.f7mini_caokong_dianliang2_1);
            } else {
                this.f4789p2.setProgressColor(InputDeviceCompat.SOURCE_ANY);
                this.f4761l2.setImageResource(R$drawable.dianchi_hu_1);
            }
        }
    }

    private int[] G6(int i7, int i8) {
        int i9;
        int i10;
        if (this.f4863z6 || !this.f4751j6) {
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
    public void G8() {
        String str;
        if (this.f4764l5 == null || this.f4785o5 <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f4792p5 = jCurrentTimeMillis;
        int i7 = (int) ((jCurrentTimeMillis - this.f4785o5) / 1000);
        if (i7 >= 10) {
            this.f4764l5.r(l0() + "," + m0());
            this.f4764l5.p(this.f4778n5);
            new f4.i(this.f4778n5).e(this.f4771m5);
            v3.a aVar = this.f4729g5;
            v3.b bVar = this.f4764l5;
            int i8 = i7 / 60;
            if (i8 > 0) {
                str = "" + i8;
            } else {
                str = "1";
            }
            aVar.d(bVar, str, this.f4799q5, this.f4806r5, this.f4813s5, this.f4827u5, this.f4820t5, this.f4798q4.b());
        }
        this.f4764l5 = null;
        this.f4785o5 = -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H6() {
        new Thread(new p0()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H9() {
        WifiInfo wifiInfoL = com.hy.syma.helper.l.h(getApplicationContext()).l();
        this.Z3 = wifiInfoL;
        String ssid = wifiInfoL.getSSID();
        WifiInfo wifiInfo = this.Z3;
        if (wifiInfo != null) {
            this.N4 = WifiManager.calculateSignalLevel(wifiInfo.getRssi(), 5);
            Log.i("Main70Activity", "ssid=" + ssid + ",signalLevel=" + this.N4 + ",speed=" + this.Z3.getLinkSpeed() + ",units=Mbps");
            this.F6.sendEmptyMessage(81);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I6(boolean z7) {
        this.I0.setVisibility(4);
    }

    private void I8(int i7, Object obj) {
        Handler handler = this.F6;
        handler.sendMessage(handler.obtainMessage(i7, obj));
    }

    private void J8(int i7) {
        this.f4687b1.clearAnimation();
        this.S0.clearAnimation();
        this.O1.clearAnimation();
        this.M1.clearAnimation();
        this.T0.clearAnimation();
        this.f5906h.clearAnimation();
        this.F1.clearAnimation();
        k0().clearAnimation();
        if (i7 == 0) {
            this.f4687b1.setAnimation(this.f4683a4.k());
            this.S0.startAnimation(this.f4683a4.e());
            this.T0.startAnimation(this.f4683a4.e());
            com.hy.syma.model.b bVar = this.f4805r4;
            if (bVar != null && (bVar.h() != 2 || this.f4805r4.e() >= 10008.0f)) {
                this.U2.startAnimation(this.f4683a4.e());
            }
            k0().startAnimation(this.f4683a4.e());
            this.P1.clearAnimation();
            this.P1.startAnimation(this.f4683a4.e());
            if (s8 == 1 && this.f4791p4 == 2 && this.f4722f5) {
                this.S1.clearAnimation();
                this.S1.startAnimation(this.f4683a4.b());
                this.S1.setVisibility(i7);
                this.T1.clearAnimation();
                this.T1.startAnimation(this.f4683a4.b());
                this.T1.setVisibility(i7);
            }
            this.O1.startAnimation(this.f4683a4.h());
            this.M1.startAnimation(this.f4683a4.h());
            this.f5906h.startAnimation(this.f4683a4.h());
            this.F1.startAnimation(this.f4683a4.h());
        } else {
            this.f4687b1.startAnimation(this.f4683a4.l());
            k0().startAnimation(this.f4683a4.e());
            this.S0.startAnimation(this.f4683a4.f());
            this.T0.startAnimation(this.f4683a4.f());
            this.P1.clearAnimation();
            this.P1.startAnimation(this.f4683a4.f());
            if (s8 == 1 && this.f4791p4 == 2 && this.f4722f5) {
                this.S1.clearAnimation();
                this.S1.startAnimation(this.f4683a4.c());
                this.S1.setVisibility(i7);
                this.T1.clearAnimation();
                this.T1.startAnimation(this.f4683a4.c());
                this.T1.setVisibility(i7);
            }
            this.O1.startAnimation(this.f4683a4.i());
            this.M1.startAnimation(this.f4683a4.i());
            this.f5906h.startAnimation(this.f4683a4.i());
            this.F1.startAnimation(this.f4683a4.i());
        }
        this.f4687b1.setVisibility(i7);
        k0().setVisibility(i7);
        if (this.f4682a3.getVisibility() == 0 && i7 != 0) {
            this.f4682a3.setVisibility(i7);
        }
        this.F1.setVisibility(i7);
        this.T0.setVisibility(i7);
        this.T.setVisibility(i7);
        if (i7 == 0) {
            this.T.bringToFront();
        }
        this.S0.setVisibility(i7);
        this.P1.setVisibility(i7);
        this.f5906h.setVisibility(i7);
        this.f4710e1.setVisibility(i7);
        this.O1.setVisibility(i7);
        this.M1.setVisibility(i7);
        if (this.f4689b3.isSelected()) {
            this.P0.setVisibility(i7);
        }
        this.B3.setVisibility(i7);
        this.J0.setVisibility(i7);
        this.K0.setVisibility(i7);
        this.H0.setVisibility(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J9(int i7) {
        if (i7 >= 75) {
            this.f4775n2.setTextColor(-1);
            this.f4782o2.setImageResource(R$drawable.dianliang4);
        } else if (i7 >= 50) {
            this.f4775n2.setTextColor(-1);
            this.f4782o2.setImageResource(R$drawable.dianliang3);
        } else if (i7 >= 25) {
            this.f4775n2.setTextColor(-1);
            this.f4782o2.setImageResource(R$drawable.dianliang2);
        } else {
            this.f4775n2.setTextColor(SupportMenu.CATEGORY_MASK);
            this.f4782o2.setImageResource(R$drawable.dianliang1_2);
            U8(R.string.rf_bat_low);
        }
        this.f4775n2.setText(i7 + "%");
    }

    private void K6(Bundle bundle) {
        M6();
        this.S = (TextView) findViewById(R.id.find_btn);
        G0();
        MapBaseActivity.f5897b0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(int i7) {
        J8(i7);
        k0().setVisibility(0);
        this.T.setVisibility(0);
        this.T.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K9(int i7) {
        if (i7 >= 40) {
            this.f4775n2.setTextColor(-1);
            this.f4782o2.setImageResource(R$drawable.dianliang4);
        } else if (i7 >= 38) {
            this.f4775n2.setTextColor(-1);
            this.f4782o2.setImageResource(R$drawable.dianliang3);
        } else if (i7 >= 36) {
            this.f4775n2.setTextColor(-1);
            this.f4782o2.setImageResource(R$drawable.dianliang2);
        } else {
            this.f4775n2.setTextColor(SupportMenu.CATEGORY_MASK);
            this.f4782o2.setImageResource(R$drawable.dianliang1_2);
            U8(R.string.rf_bat_low);
        }
        this.f4775n2.setText((i7 / 10.0f) + "v");
    }

    private void L6() {
        if (this.f4801r0 == null) {
            d4.e0 e0Var = new d4.e0(this);
            this.f4801r0 = e0Var;
            e0Var.i(this.f5905g);
            this.f4801r0.l(new t());
            this.f4801r0.p(new u());
            this.f4801r0.o(new m0());
        }
    }

    private void L8(int i7, String str, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new r(i7, str, i8)));
    }

    private void M6() {
        this.f5905g = (ConstraintLayout) findViewById(R.id.main_set_layout);
        this.f5903e = (ConstraintLayout) findViewById(R.id.map_parent_layout);
        this.f5904f = (ConstraintLayout) findViewById(R.id.video_layout);
        this.f5907i = (ConstraintLayout) findViewById(R.id.main_control_layout);
        this.f5908j = (FrameLayout) findViewById(R.id.main_layout);
        this.A = (ConstraintLayout.LayoutParams) this.f5903e.getLayoutParams();
        this.B = (ConstraintLayout.LayoutParams) this.f5904f.getLayoutParams();
        this.f5906h = (ConstraintLayout) findViewById(R.id.sd_info_layout);
        this.T = (ImageView) findViewById(R.id.show_radar_iv);
    }

    private void M8() {
        if (!this.f4863z6) {
            setContentView(R.layout.activity_new_main_70);
            p6(getWindow().getDecorView());
            K6(this.C6);
            return;
        }
        setContentView(R.layout.activity_new_main_70_port);
        p6(getWindow().getDecorView());
        K6(this.C6);
        this.f5903e.setVisibility(4);
        this.T.setVisibility(4);
        this.L0.setVisibility(4);
        R8(this.f4798q4.j0(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean N6() {
        return this.W2.getVisibility() == 0;
    }

    private void N8(int i7, boolean z7, boolean z8) {
        if (i7 == 0) {
            if (this.f4791p4 != 2) {
                return;
            }
            if (z8) {
                this.S1.clearAnimation();
                this.S1.startAnimation(this.f4683a4.b());
                this.T1.clearAnimation();
                this.T1.startAnimation(this.f4683a4.b());
            }
            this.S1.setVisibility(i7);
            this.T1.setVisibility(i7);
            if (z7) {
                this.R1.clearAnimation();
                this.R1.startAnimation(this.f4683a4.h());
                this.R1.setVisibility(i7);
                return;
            }
            return;
        }
        if (this.f4791p4 != 2) {
            return;
        }
        if (z8) {
            this.S1.clearAnimation();
            this.S1.startAnimation(this.f4683a4.c());
            this.T1.clearAnimation();
            this.T1.startAnimation(this.f4683a4.c());
        }
        this.S1.setVisibility(i7);
        this.T1.setVisibility(i7);
        if (z7) {
            this.R1.clearAnimation();
            this.R1.startAnimation(this.f4683a4.i());
            this.R1.setVisibility(i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O6() {
        return (this.N3 == null && this.f4730g6 == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O8(int i7) {
        if (q8) {
            Log.d("Main70Activity", "setFollowState:" + i7);
        }
        if (O6()) {
            int iW6 = w6(i7);
            SDLActivity.nativeOpencvKcf(iW6, 0, 0, 0, 0);
            s8();
            if (iW6 == 10) {
                this.f4704d3.setVisibility(0);
                this.f4696c3.setSelected(true);
            } else {
                this.f4704d3.setVisibility(4);
                this.f4696c3.setSelected(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q8(float f7) {
        if (this.f4735h4.getArmed() != 2) {
            f7 = 0.0f;
        }
        this.f4781o1.setText(t4.z.c(this.f4766m0, f7));
        this.f4733h2.setText(t4.z.c(this.f4766m0, f7));
        float f8 = this.f5921w - 2;
        if (f7 >= f8 && this.f4757k5 < f8) {
            this.soundPoolHelper.y();
            U8(R.string.distance_limited);
        }
        this.f4757k5 = f7;
    }

    private void R8(boolean z7, boolean z8) {
        this.f4776n3.setSelected(z7);
        if (z8) {
            this.f4798q4.P1(z7);
        }
    }

    private void T8(int i7) {
        if (i7 == 0) {
            this.H4 = 38;
            this.R1.setImageView(R.drawable.src_speed_60);
            this.f4705d4.setFastMode(0);
            s8();
            return;
        }
        if (i7 != 1) {
            return;
        }
        this.H4 = 128;
        this.R1.setImageView(R.drawable.src_speed_100);
        this.f4705d4.setFastMode(1);
        s8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U8(int i7) {
        V8(i7, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V8(int i7, boolean z7) {
        this.P2.setText(i7);
        if (this.F6.hasMessages(151)) {
            this.F6.removeMessages(151);
        }
        if (z7) {
            this.F6.sendEmptyMessageDelayed(151, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W8(float f7) {
        if (this.f4735h4.getArmed() != 2) {
            f7 = 0.0f;
        }
        this.f4726g2.setText(t4.z.c(this.f4766m0, f7));
        float f8 = this.f5922x - 2;
        if (f7 >= f8 && this.f4750j5 < f8) {
            this.soundPoolHelper.z();
            U8(R.string.height_limited);
        }
        this.f4750j5 = f7;
    }

    private void X8() {
        if (this.I0.getVisibility() == 0) {
            this.I0.setVisibility(4);
        } else {
            I6(false);
            this.I0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y8(String str) {
        this.M3 = new d4.k();
        Bundle bundle = new Bundle();
        bundle.putString("extra_dialog_title_key", str);
        bundle.putBoolean("extra_dialog_cancelable", false);
        this.M3.setArguments(bundle);
        this.M3.l(new w());
        this.M3.show(getSupportFragmentManager(), d4.k.class.getSimpleName());
    }

    private void a9() {
        MediaFormat mediaFormatCreateVideoFormat;
        MediaFormat mediaFormatCreateVideoFormat2;
        try {
            E6();
            if (this.F3) {
                mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/hevc", this.D4, this.E4);
                mediaFormatCreateVideoFormat2.setFeatureEnabled("low-latency", true);
                String strFindDecoderForFormat = new MediaCodecList(1).findDecoderForFormat(mediaFormatCreateVideoFormat2);
                if (strFindDecoderForFormat == null || strFindDecoderForFormat.isEmpty()) {
                    r8 = MediaCodec.createDecoderByType("video/hevc");
                    mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/hevc", this.D4, this.E4);
                } else {
                    r8 = MediaCodec.createByCodecName(strFindDecoderForFormat);
                }
            } else {
                mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/avc", this.D4, this.E4);
                mediaFormatCreateVideoFormat2.setFeatureEnabled("low-latency", true);
                String strFindDecoderForFormat2 = new MediaCodecList(1).findDecoderForFormat(mediaFormatCreateVideoFormat2);
                if (strFindDecoderForFormat2 == null || strFindDecoderForFormat2.isEmpty()) {
                    r8 = MediaCodec.createDecoderByType("video/avc");
                    mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat("video/avc", this.D4, this.E4);
                } else {
                    r8 = MediaCodec.createByCodecName(strFindDecoderForFormat2);
                }
            }
            if (q8) {
                Log.i("Main70Activity", " live555 Start mediaCodecWidth:" + this.D4 + " " + this.E4 + "; isH265:" + this.F3 + "; " + r8.getCodecInfo().getName() + "; ");
            }
            mediaFormatCreateVideoFormat2.setInteger("color-format", 19);
            r8.configure(mediaFormatCreateVideoFormat2, (Surface) null, (MediaCrypto) null, 0);
            this.G3.g(this.F3);
            this.G3.f(this.Q5);
            if (D6() != null) {
                D6().I(this.f4849x6);
            }
            Thread thread = new Thread(this.G3);
            this.H3 = thread;
            thread.start();
            r8.setCallback(this.G3);
            r8.start();
            if (q8) {
                Log.e("Main70Activity", "mCodec.start()");
            }
        } catch (Exception e8) {
            e8.printStackTrace();
            if (q8) {
                Log.e("Main70Activity", "不支持硬解码 error:" + e8.toString());
            }
            try {
                if (this.F3) {
                    r8 = MediaCodec.createByCodecName("OMX.google.hevc.decoder");
                    mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/hevc", this.D4, this.E4);
                } else {
                    r8 = MediaCodec.createByCodecName("OMX.google.h264.decoder");
                    mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", this.D4, this.E4);
                }
                mediaFormatCreateVideoFormat.setInteger("color-format", 19);
                if (this.f4805r4.h() == 4 || this.f4805r4.d() != 0) {
                    mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(t4.c.f("00000001674d001fe540780b62")));
                } else {
                    mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(t4.c.f("00000001674d001fe5402802d880")));
                }
                mediaFormatCreateVideoFormat.setByteBuffer("csd-1", ByteBuffer.wrap(t4.c.f("0000000168ee3112")));
                r8.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 0);
                this.H3 = new Thread(this.G3);
                this.G3.g(this.F3);
                this.H3.start();
                r8.setCallback(this.G3);
                if (q8) {
                    Log.i("Main70Activity", "mCodec：" + r8.getCodecInfo().getName());
                }
                r8.start();
            } catch (IOException e9) {
                e9.printStackTrace();
                if (q8) {
                    Log.e("Main70Activity", "软解码也不支持！ error:" + e8.getMessage());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b9() {
        if (q8) {
            Log.i("Main70Activity", "startControl:");
        }
        synchronized (this) {
            try {
                if (this.f4861z4) {
                    p8();
                } else {
                    A9();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c9() {
        com.hy.syma.helper.k.a().b(new Thread(new a0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d9() {
        if (this.U3) {
            return;
        }
        if (s8 == 1 && this.F6.hasMessages(34)) {
            this.F6.removeMessages(34);
            this.Y1.setVisibility(4);
        }
        this.f4783o3.setVisibility(0);
        this.F6.postDelayed(new q(), 2000L);
        this.U3 = true;
        x8(7);
        J8(4);
        this.f4680a1.setIntercept(true);
        O8(3);
        this.f4725g1.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e9(int i7, int i8, int i9) {
        com.hy.syma.helper.k.a().b(new Thread(new c0(i7, i8, i9)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f9(int i7, int i8, int i9) {
        com.hy.syma.helper.k.a().b(new Thread(new b0(i7, i8, i9)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g9(boolean z7) {
        if (q8) {
            Log.d("Main70Activity", "startTakePhotoThread:" + this.T4 + " / " + this.f4798q4.j() + " / " + z7);
        }
        if (this.T4 || this.Q3 || t4.s.b()) {
            return;
        }
        this.f4705d4.setPhoto(1);
        s8();
        this.F6.sendEmptyMessageDelayed(84, 500L);
        if (this.f4735h4.getArmed() == 2) {
            this.f4827u5++;
        }
        if (O6()) {
            this.F6.sendEmptyMessageDelayed(130, 3000L);
            this.T4 = true;
            if (!this.f4856y6.i0() || !z7 || (this.f4805r4.h() == 2 && this.f4805r4.e() == 100105.0f)) {
                if (this.f4805r4.h() == 6) {
                    if (!z7 || !this.f4798q4.j()) {
                        k9(t3.c.VID_ENC_CAPTURE, -1);
                    }
                } else if (this.f4805r4.h() == 7 || this.f4805r4.h() == 9) {
                    k9(t3.c.VID_ENC_CAPTURE, -1);
                } else if (this.f4805r4.h() != 0 && !z7) {
                    k9(t3.c.VID_ENC_CAPTURE, -1);
                }
            }
            q0 q0Var = new q0();
            this.H6 = q0Var;
            this.f4697c4.b(q0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h9(t3.c cVar, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new z(cVar, i7)));
    }

    public static void i9(r4.c cVar) {
        com.hy.syma.helper.k.a().b(new Thread(new y(cVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j9() {
        if (q8) {
            Log.i("Main70Activity", "startTcpInitThread " + this.f4854y4 + " " + isLandscape() + " " + O6() + " " + this.L4);
        }
        if (O6()) {
            return;
        }
        if (q8) {
            Log.d("Main70Activity", "startTcpInitThread stopControl");
        }
        r0 r0Var = this.f4777n4;
        if (r0Var != null) {
            if (r0Var.a()) {
                this.f4777n4.b(true);
                this.f4777n4 = null;
            }
            p9();
        }
        if (q8) {
            Log.i("Main70Activity", "startTcpInitThread start");
        }
        r0 r0Var2 = new r0();
        this.f4777n4 = r0Var2;
        r0Var2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k9(t3.c cVar, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new x(cVar, i7)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l9(t3.c cVar, int i7, int i8) {
        com.hy.syma.helper.k.a().b(new Thread(new e0(cVar, i7, i8)));
    }

    private void m9(t3.c cVar, String str, int i7) {
        com.hy.syma.helper.k.a().b(new Thread(new d0(cVar, str, i7)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n8() {
        this.f4815t0.l(0);
    }

    private void n9() {
        if (this.T3) {
            return;
        }
        if (s8 == 1 && this.F6.hasMessages(34)) {
            this.F6.removeMessages(34);
            this.Y1.setVisibility(4);
        }
        this.T3 = true;
        SDLActivity.setSplitScreen(true);
        x8(7);
        J8(4);
        this.f4680a1.setIntercept(true);
        this.N1.setSelected(true);
        O8(3);
        D6().H(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o6(String str) {
        if (q8) {
            Log.i("Main70Activity", "getWIFIChannelInfo str:" + str);
        }
        String[] strArrSplit = str.split("\n");
        this.Q6 = new ArrayList();
        String str2 = "N/A";
        for (String str3 : strArrSplit) {
            if (q8) {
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
                        if (q8) {
                            Log.i("Main70Activity", "getWIFIChannelInfo channel:" + strArrSplit3[4] + " " + strArrSplit3[8]);
                        }
                        String strReplace = strArrSplit3[4].replace(":", "");
                        float f7 = strArrSplit3[8].contains("e-") ? 0.001f : Float.parseFloat(strArrSplit3[8]);
                        float f8 = ((double) f7) >= 0.001d ? f7 : 0.001f;
                        if (f8 > 0.1f) {
                            f8 = 0.1f;
                        }
                        com.hy.syma.model.c cVar = new com.hy.syma.model.c(Integer.parseInt(strReplace), f8);
                        this.Q6.add(cVar);
                        if (q8) {
                            Log.i("Main70Activity", "getWIFIChannelInfo channelModel:" + cVar.toString());
                        }
                    }
                }
            }
        }
        int i7 = -1;
        for (int i8 = 0; i8 < this.Q6.size(); i8++) {
            if ((((com.hy.syma.model.c) this.Q6.get(i8)).a() + "").equals(str2)) {
                i7 = i8;
            }
        }
        this.R6 = i7;
    }

    private void o8(int i7, String str, boolean z7) {
        String str2;
        if (!this.f4856y6.i0()) {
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
        this.f4856y6.b0(1, str2);
    }

    private void o9() {
        w3.a aVar = this.G3;
        if (aVar != null) {
            aVar.e();
            this.G3 = null;
        }
        Thread thread = this.H3;
        if (thread != null) {
            thread.interrupt();
            try {
                this.H3.join();
                this.H3 = null;
            } catch (InterruptedException e8) {
                throw new RuntimeException(e8);
            }
        }
        MediaCodec mediaCodec = r8;
        if (mediaCodec != null) {
            mediaCodec.stop();
            r8.release();
            r8 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:364:0x09ad  */
    /* JADX INFO: renamed from: onViewClicked, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z7(android.view.View r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.TMPActivity.z7(android.view.View):void");
    }

    private void p6(View view) {
        this.E0 = (ImageView) view.findViewById(R.id.iv_map_draw_btn);
        this.F0 = (ImageView) view.findViewById(R.id.iv_map_clear_btn);
        this.G0 = (ImageLinearLayout) view.findViewById(R.id.iv_map_draw_layout_btn);
        this.H0 = (ImageView) view.findViewById(R.id.radar_bg2);
        this.I0 = (ConstraintLayout) view.findViewById(R.id.mv_ar_layout);
        this.J0 = (CompassView) view.findViewById(R.id.radar_view2);
        this.K0 = (ImageView) view.findViewById(R.id.radar_xian);
        this.L0 = (ConstraintLayout) view.findViewById(R.id.radar_layout);
        this.M0 = (MyScrollView) view.findViewById(R.id.my_scroll_view);
        this.N0 = (LinearLayout) view.findViewById(R.id.dialog_tips_layout);
        this.O0 = (ConstraintLayout) view.findViewById(R.id.scale_layout);
        this.P0 = (MainVerticalSeekBar) view.findViewById(R.id.sight_seek_bar);
        this.Q0 = (ImageView) view.findViewById(R.id.iv_map_round_direction_btn);
        this.R0 = (ImageView) view.findViewById(R.id.iv_clockwise_round_btn);
        this.S0 = (ImageView) view.findViewById(R.id.map_gps_landing_layout);
        this.T0 = (ImageView) view.findViewById(R.id.menu_iv);
        this.U0 = (TextView) view.findViewById(R.id.tv_map_round_text);
        this.V0 = (TextView) view.findViewById(R.id.tv_map_draw_text);
        this.W0 = (ImageView) view.findViewById(R.id.iv_draw_tips);
        this.X0 = (ImageView) view.findViewById(R.id.iv_circle_tips);
        this.Y0 = (ConstraintLayout) view.findViewById(R.id.zoom_tips_layout);
        this.Z0 = (ImageView) view.findViewById(R.id.zoom_anim_iv);
        this.f4680a1 = (HomeLayout) view.findViewById(R.id.home_layout);
        this.f4687b1 = (ConstraintLayout) view.findViewById(R.id.main_top_layout);
        this.f4694c1 = (ConstraintLayout) view.findViewById(R.id.iv_map_draw_layout);
        this.f4702d1 = (ConstraintLayout) view.findViewById(R.id.iv_map_round_layout);
        this.f4710e1 = (ConstraintLayout) view.findViewById(R.id.gps_info_layout);
        this.f4718f1 = (ConstraintLayout) view.findViewById(R.id.remote_id_info_layout);
        this.f4725g1 = (ImageView) view.findViewById(R.id.close_full);
        this.f4732h1 = (ImageView) view.findViewById(R.id.id_iv);
        this.f4739i1 = (TextView) view.findViewById(R.id.uas_tv);
        this.f4746j1 = (TextView) view.findViewById(R.id.uas_type_tv);
        this.f4753k1 = (TextView) view.findViewById(R.id.status_tv);
        this.f4760l1 = (TextView) view.findViewById(R.id.lat_tv);
        this.f4767m1 = (TextView) view.findViewById(R.id.lon_tv);
        this.f4774n1 = (TextView) view.findViewById(R.id.alt_tv);
        this.f4781o1 = (TextView) view.findViewById(R.id.dis_tv);
        this.f4788p1 = (TextView) view.findViewById(R.id.dis_speed_tv);
        this.f4795q1 = (TextView) view.findViewById(R.id.alt_speed_tv);
        this.f4802r1 = (TextView) view.findViewById(R.id.dis_title);
        this.f4809s1 = (TextView) view.findViewById(R.id.dis_speed_title);
        this.f4816t1 = (TextView) view.findViewById(R.id.alt_speed_title);
        this.f4823u1 = (ConstraintLayout) view.findViewById(R.id.tips_layout);
        this.f4830v1 = (TextView) view.findViewById(R.id.tips_tv);
        this.f4837w1 = (ConstraintLayout) view.findViewById(R.id.map_right_layout);
        this.f4844x1 = (ConstraintLayout) view.findViewById(R.id.map_position_layout);
        this.f4851y1 = (ConstraintLayout) view.findViewById(R.id.map_mode_layout);
        this.f4858z1 = (ImageView) view.findViewById(R.id.map_mode_standard_select_img);
        this.A1 = (ImageView) view.findViewById(R.id.map_mode_satellite_select_img);
        this.B1 = (ImageView) view.findViewById(R.id.map_mode_mix_select_img);
        this.C1 = (TextView) view.findViewById(R.id.gps_landing_tips);
        this.D1 = (TextView) view.findViewById(R.id.landing_tips);
        this.E1 = (TextView) view.findViewById(R.id.low_bat_tips);
        this.F1 = (ImageView) view.findViewById(R.id.folder_img);
        this.G1 = (MarqueeTextView) view.findViewById(R.id.tv_bottom_tips);
        this.H1 = (ImageView) view.findViewById(R.id.main_wifi_iv);
        this.I1 = (ImageLinearLayout) view.findViewById(R.id.iv_gps_track_btn);
        this.J1 = (Button) view.findViewById(R.id.bt_switch);
        this.K1 = (ImageView) view.findViewById(R.id.iv_mag);
        this.L1 = (TextView) view.findViewById(R.id.tv_mag);
        this.M1 = (ImageView) view.findViewById(R.id.video_img);
        this.N1 = (ImageLinearLayout) view.findViewById(R.id.vr_img);
        this.O1 = (ImageView) view.findViewById(R.id.take_photos_img);
        this.P1 = (ImageView) view.findViewById(R.id.take_off_and_landing_layout);
        this.Q1 = (ImageView) view.findViewById(R.id.main_back_iv);
        this.R1 = (ImageLinearLayout) view.findViewById(R.id.speed_img);
        this.S1 = (RockerControlView) view.findViewById(R.id.rocker_left_view);
        this.T1 = (RockerControlView) view.findViewById(R.id.rocker_right_view);
        this.U1 = (ImageView) view.findViewById(R.id.main_gps_info_btn);
        this.V1 = (TextView) view.findViewById(R.id.tv_mode_info);
        this.W1 = (ImageView) view.findViewById(R.id.palm_img);
        this.Y1 = (ImageView) view.findViewById(R.id.number_tv);
        this.Z1 = (ImageView) view.findViewById(R.id.share_img);
        this.f4681a2 = (TextView) view.findViewById(R.id.frame_tv);
        this.f4688b2 = (TextView) view.findViewById(R.id.record_time_tv);
        this.f4695c2 = (TextView) view.findViewById(R.id.mv_record_time_tv);
        this.f4703d2 = (ImageLinearLayout) view.findViewById(R.id.control_btn);
        this.f4711e2 = (ImageLinearLayout) view.findViewById(R.id.circle_img);
        this.f4719f2 = (TextView) view.findViewById(R.id.un_lock_text);
        this.f4726g2 = (TextView) view.findViewById(R.id.tv_vertical);
        this.f4733h2 = (TextView) view.findViewById(R.id.tv_horizontal);
        this.f4740i2 = (TextView) view.findViewById(R.id.tv_speed_v_text);
        this.f4747j2 = (TextView) view.findViewById(R.id.tv_speed_h_text);
        this.f4754k2 = (ImageView) view.findViewById(R.id.rc_signal_iv);
        this.f4761l2 = (ImageView) view.findViewById(R.id.iv_bat);
        this.X1 = (TextView) view.findViewById(R.id.drone_bat_value);
        this.f4768m2 = (TextView) view.findViewById(R.id.tv_bat);
        this.f4775n2 = (TextView) view.findViewById(R.id.tv_rf_bat);
        this.f4782o2 = (ImageView) view.findViewById(R.id.iv_rf_bat);
        this.f4789p2 = (RoundCornerProgressBar) view.findViewById(R.id.bat_progress);
        this.f4796q2 = (TextView) view.findViewById(R.id.gps_data_text);
        this.f4803r2 = view.findViewById(R.id.camera_shade);
        this.f4810s2 = view.findViewById(R.id.v_select_master_layout);
        this.f4817t2 = (TextView) view.findViewById(R.id.tv_select_master_tips);
        this.f4824u2 = (RockerControlSuperView) view.findViewById(R.id.rocker_super_view);
        this.f4831v2 = (TextView) view.findViewById(R.id.mv_filter_name_tv);
        this.f4838w2 = (ImageView) view.findViewById(R.id.mv_filter_img);
        this.f4845x2 = (ImageView) view.findViewById(R.id.mv_rand_img);
        this.f4852y2 = (ImageView) view.findViewById(R.id.mv_cancel_img);
        this.f4859z2 = (Guideline) view.findViewById(R.id.mv_v_guide_line);
        this.A2 = (ImageView) view.findViewById(R.id.mv_file_layout);
        this.B2 = (TextView) view.findViewById(R.id.osd_info);
        this.C2 = (TextView) view.findViewById(R.id.mv_name_tv);
        this.D2 = (SeekBar) view.findViewById(R.id.mv_seek_bar);
        this.E2 = (TextView) view.findViewById(R.id.mv_current_time_tv);
        this.F2 = (TextView) view.findViewById(R.id.mv_time_long_tv);
        this.G2 = (RecyclerView) view.findViewById(R.id.mv_filter_view);
        this.H2 = (RecyclerView) view.findViewById(R.id.mv_screen_view);
        this.I2 = (ImageView) view.findViewById(R.id.mv_game_img);
        this.J2 = (ImageView) view.findViewById(R.id.mv_line_img);
        this.K2 = (ImageView) view.findViewById(R.id.mv_detect_img);
        this.L2 = (ImageView) view.findViewById(R.id.mv_video_img);
        this.M2 = (ImageLinearLayout) view.findViewById(R.id.stunt_fly);
        this.N2 = (TextView) view.findViewById(R.id.test1);
        this.O2 = (TextView) view.findViewById(R.id.sd_info);
        this.P2 = (TextView) view.findViewById(R.id.tv_tips);
        this.Q2 = (TextView) view.findViewById(R.id.gps_tv);
        this.R2 = (TextView) view.findViewById(R.id.gps_quality_tv);
        this.S2 = (TextView) view.findViewById(R.id.location_info_tv);
        this.T2 = (ConstraintLayout) view.findViewById(R.id.update_home_layout);
        this.U2 = (ImageView) view.findViewById(R.id.mv_img);
        this.V2 = (ImageView) view.findViewById(R.id.mv_rotate_img);
        this.W2 = (ConstraintLayout) view.findViewById(R.id.mv_layout);
        this.X2 = (RoundCornerProgressBar) view.findViewById(R.id.download_progress);
        this.Y2 = (SensoryLeftView) view.findViewById(R.id.sensory_left_view);
        this.Z2 = (RecyclerView) view.findViewById(R.id.mv_ar_view);
        this.f4682a3 = (ConstraintLayout) view.findViewById(R.id.menu_layout);
        this.f4689b3 = (ImageLinearLayout) view.findViewById(R.id.ptez_img);
        this.f4696c3 = (ImageLinearLayout) view.findViewById(R.id.port_layout);
        this.f4704d3 = (ImageView) view.findViewById(R.id.port_img);
        this.f4712e3 = (ImageView) view.findViewById(R.id.ptz_up);
        this.f4720f3 = (ImageView) view.findViewById(R.id.ptz_down);
        this.f4727g3 = (ConstraintLayout) view.findViewById(R.id.trucol_layout);
        this.f4734h3 = (TextView) view.findViewById(R.id.trucol_param);
        this.f4741i3 = (WheelView) view.findViewById(R.id.param_wheel);
        this.f4748j3 = (ImageView) view.findViewById(R.id.fly_truco1_img);
        this.f4755k3 = (ImageView) view.findViewById(R.id.fly_truco2_img);
        this.f4762l3 = (ImageView) view.findViewById(R.id.fly_truco3_img);
        this.f4769m3 = (ImageLinearLayout) view.findViewById(R.id.night_model_img);
        this.f4776n3 = (ImageLinearLayout) view.findViewById(R.id.record_voice_btn);
        this.f4783o3 = (ConstraintLayout) view.findViewById(R.id.full_screen_tips);
        this.f4790p3 = (HelperGridsView) view.findViewById(R.id.helper_grids_view);
        this.f4797q3 = (ConstraintLayout) view.findViewById(R.id.voice_tv_layout);
        this.f4804r3 = (TextView) view.findViewById(R.id.voice_forward);
        this.f4811s3 = (TextView) view.findViewById(R.id.voice_backward);
        this.f4818t3 = (TextView) view.findViewById(R.id.voice_left);
        this.f4825u3 = (TextView) view.findViewById(R.id.voice_right);
        this.f4832v3 = (TextView) view.findViewById(R.id.voice_take_off);
        this.f4839w3 = (TextView) view.findViewById(R.id.voice_landing);
        this.f4846x3 = (TextView) view.findViewById(R.id.voice_stop);
        this.f4853y3 = (LinearLayout) view.findViewById(R.id.eptz_roll_layout);
        this.f4860z3 = (ImageView) view.findViewById(R.id.left_btn);
        this.A3 = (ImageView) view.findViewById(R.id.right_btn);
        this.B3 = (ConstraintLayout) view.findViewById(R.id.ptz_layout);
        this.C3 = (MainVerticalSeekBar2) view.findViewById(R.id.ptz_view);
        this.S6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.kb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5142a.Z6(view2);
            }
        });
        this.T6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.mb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5173a.k7(view2);
            }
        });
        this.U6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.yb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5387a.v7(view2);
            }
        });
        this.V6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.kc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5143a.G7(view2);
            }
        });
        this.W6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.wc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5357a.R7(view2);
            }
        });
        this.X6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.id
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5115a.c8(view2);
            }
        });
        this.Y6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ud
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5328a.l8(view2);
            }
        });
        this.Z6.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ce
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5022a.m8(view2);
            }
        });
        this.f4686a7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.de
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5037a.P6(view2);
            }
        });
        this.f4693b7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ee
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5052a.Q6(view2);
            }
        });
        this.f4700c7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.vb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5341a.R6(view2);
            }
        });
        this.f4708d7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.gc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5082a.S6(view2);
            }
        });
        this.f4716e7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.rc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5252a.T6(view2);
            }
        });
        this.f7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.cd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5021a.U6(view2);
            }
        });
        this.g7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.nd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5191a.V6(view2);
            }
        });
        this.h7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.yd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5389a.W6(view2);
            }
        });
        this.i7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ge
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5084a.X6(view2);
            }
        });
        this.j7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.he
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5100a.Y6(view2);
            }
        });
        this.k7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ie
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5116a.a7(view2);
            }
        });
        this.l7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.lb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5157a.b7(view2);
            }
        });
        this.m7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.nb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5189a.c7(view2);
            }
        });
        this.n7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ob
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5205a.d7(view2);
            }
        });
        this.o7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.pb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5221a.e7(view2);
            }
        });
        this.p7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.qb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5236a.f7(view2);
            }
        });
        this.q7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.rb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5251a.g7(view2);
            }
        });
        this.r7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.sb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5296a.h7(view2);
            }
        });
        this.s7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.tb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5312a.i7(view2);
            }
        });
        this.t7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ub
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5326a.j7(view2);
            }
        });
        this.u7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.wb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5356a.l7(view2);
            }
        });
        this.v7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.xb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5371a.m7(view2);
            }
        });
        this.w7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.zb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5402a.n7(view2);
            }
        });
        this.x7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ac
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4987a.o7(view2);
            }
        });
        this.y7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.bc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5003a.p7(view2);
            }
        });
        this.z7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.cc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5020a.q7(view2);
            }
        });
        this.A7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.dc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5035a.r7(view2);
            }
        });
        this.B7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ec
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5050a.s7(view2);
            }
        });
        this.C7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.fc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5066a.t7(view2);
            }
        });
        this.D7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.hc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5098a.u7(view2);
            }
        });
        this.E7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ic
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5114a.w7(view2);
            }
        });
        this.F7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.jc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5127a.x7(view2);
            }
        });
        this.G7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.lc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5158a.y7(view2);
            }
        });
        this.H7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.mc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5174a.z7(view2);
            }
        });
        this.I7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.nc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5190a.A7(view2);
            }
        });
        this.J7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.oc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5206a.B7(view2);
            }
        });
        this.K7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.pc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5222a.C7(view2);
            }
        });
        this.L7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.qc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5237a.D7(view2);
            }
        });
        this.M7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.sc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5297a.E7(view2);
            }
        });
        this.N7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.tc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5313a.F7(view2);
            }
        });
        this.O7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.uc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5327a.H7(view2);
            }
        });
        this.P7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.vc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5342a.I7(view2);
            }
        });
        this.Q7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.xc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5372a.J7(view2);
            }
        });
        this.R7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.yc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5388a.K7(view2);
            }
        });
        this.S7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.zc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5403a.L7(view2);
            }
        });
        this.T7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ad
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4988a.M7(view2);
            }
        });
        this.U7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.bd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5004a.N7(view2);
            }
        });
        this.V7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.dd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5036a.O7(view2);
            }
        });
        this.W7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ed
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5051a.P7(view2);
            }
        });
        this.X7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.fd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5067a.Q7(view2);
            }
        });
        this.Y7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.gd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5083a.S7(view2);
            }
        });
        this.Z7.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.hd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5099a.T7(view2);
            }
        });
        this.a8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.jd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5128a.U7(view2);
            }
        });
        this.b8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.kd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5144a.V7(view2);
            }
        });
        this.c8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ld
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5159a.W7(view2);
            }
        });
        this.d8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.md
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5175a.X7(view2);
            }
        });
        this.e8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.od
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5207a.Y7(view2);
            }
        });
        this.f8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.pd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5223a.Z7(view2);
            }
        });
        this.g8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.qd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5238a.a8(view2);
            }
        });
        this.h8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.rd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5253a.b8(view2);
            }
        });
        this.i8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.sd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5298a.d8(view2);
            }
        });
        this.j8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.td
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5314a.e8(view2);
            }
        });
        this.k8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.vd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5343a.f8(view2);
            }
        });
        this.l8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.wd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5358a.g8(view2);
            }
        });
        this.m8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.xd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5373a.h8(view2);
            }
        });
        this.n8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.zd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5404a.i8(view2);
            }
        });
        this.o8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.ae
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f4989a.j8(view2);
            }
        });
        this.p8.setOnClickListener(new View.OnClickListener() { // from class: com.hy.syma.activity.be
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws Throwable {
                this.f5005a.k8(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p8() {
        if (r8 != null || this.f4805r4 == null) {
            if (q8) {
                Log.e("Main70Activity", "mCodec not null");
                return;
            }
            return;
        }
        a9();
        com.hy.syma.model.b bVar = this.f4805r4;
        boolean z7 = bVar == null || !bVar.s();
        if (this.F3 && this.f4805r4.h() != 4) {
            o8(3, "192.168.100.1", z7);
            return;
        }
        com.hy.syma.model.b bVar2 = this.f4805r4;
        if (bVar2 == null || bVar2.h() != 4) {
            o8(0, "192.168.100.1", z7);
        } else {
            o8(1, "192.168.100.1", z7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void p9() {
        try {
            if (this.f4861z4) {
                q8();
            } else {
                B9();
            }
            B8();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q8() {
        if (r8 != null) {
            if (q8) {
                Log.d("Main70Activity", "liveStop");
            }
            SDLActivity.liveShutDown();
            try {
                this.V5 = 0L;
                o9();
            } catch (Exception e8) {
                e8.printStackTrace();
                if (q8) {
                    Log.d("Main70Activity", "top:" + e8.toString());
                }
                r8 = null;
            }
            if (q8) {
                Log.d("Main70Activity", "liveStop end");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q9() {
        s8 = 1;
        x6(this.f4791p4, 1, this.f4722f5);
        O8(s8);
        if (this.F6.hasMessages(34)) {
            this.F6.removeMessages(34);
            this.Y1.setVisibility(4);
        }
    }

    private void r6(int i7) {
        if (i7 == 1) {
            this.f4858z1.setVisibility(0);
            this.A1.setVisibility(4);
            this.B1.setVisibility(4);
        } else if (i7 == 2) {
            this.f4858z1.setVisibility(4);
            this.A1.setVisibility(0);
            this.B1.setVisibility(4);
        } else if (i7 == 3) {
            this.f4858z1.setVisibility(4);
            this.A1.setVisibility(4);
            this.B1.setVisibility(0);
        }
        this.f4798q4.C1(i7);
    }

    private void r8() throws Throwable {
        this.f4784o4 = true;
        PackageInfo packageInfoB = t4.a0.b(this);
        String str = (((("APP名称：" + getString(packageInfoB.applicationInfo.labelRes) + "; 版本号：" + packageInfoB.versionName + "\n") + "手机型号：" + t4.a0.a() + " " + t4.a0.c() + "; 系统版本号：" + t4.a0.d() + "\n") + "WiFi名称：" + com.hy.syma.helper.l.h(this).l().getSSID() + "\n") + "飞机型号：" + this.f4798q4.x() + "(" + this.f4798q4.z() + ")\n") + "图传板版本号：" + this.f4798q4.B() + "; 标示序列号：" + this.f4798q4.f0() + "\n";
        Log.i("loadInitInfo", str);
        t4.z.b(t4.f.p(this).m(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r9() {
        if (this.U3) {
            this.U3 = false;
            this.f4783o3.setVisibility(8);
            J8(0);
            this.f4680a1.setIntercept(false);
            O8(s8);
            this.f4725g1.setVisibility(8);
        }
    }

    private void s9() {
        this.soundPoolHelper.o();
        U8(R.string.surround_exit);
        this.f4705d4.setGpsMode(1);
        s8();
        this.F6.sendEmptyMessageDelayed(65, 1000L);
        t4.d0.e(this, R.string.cancel_circle);
        this.T0.setImageResource(R.drawable.src_790_menu);
    }

    private void t9() {
        if (this.f4735h4.getFlyMode() == 4) {
            this.f4705d4.setGpsMode(1);
            s8();
            this.F6.sendEmptyMessageDelayed(65, 1000L);
            if (this.f4694c1.getVisibility() == 0) {
                x8(1);
                this.f4821t6 = false;
                this.G0.setSelected(false);
                this.f4711e2.setEnabled(true);
                this.I1.setEnabled(true);
                this.M2.setEnabled(true);
            }
        } else if (this.f4694c1.getVisibility() == 4) {
            x8(1);
            this.f4821t6 = false;
            this.G0.setSelected(false);
            this.f4711e2.setEnabled(true);
            this.I1.setEnabled(true);
            this.M2.setEnabled(true);
        }
        this.T0.setImageResource(R.drawable.src_790_menu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u6() {
        if (!this.f4770m4.b()) {
            this.f4823u1.setVisibility(4);
            return;
        }
        if (this.f4735h4.getLowBat() == 1) {
            if (this.f4735h4.getArmed() == 2) {
                this.f4823u1.setVisibility(0);
                this.f4830v1.setText(R.string.low_bat_tips1_pre);
                return;
            }
            return;
        }
        if (this.f4735h4.getLowBat() != 2) {
            this.f4823u1.setVisibility(4);
        } else if (this.f4735h4.getArmed() == 2) {
            this.f4823u1.setVisibility(0);
            this.f4830v1.setText(R.string.low_bat_tips2_pre);
        }
    }

    private void u9() {
        this.T0.setImageResource(R.drawable.src_790_menu);
        this.f4763l4.q();
        this.f4691b5 = false;
        this.f4763l4.E();
        this.f4705d4.setGpsMode(1);
        s8();
        this.F6.sendEmptyMessageDelayed(65, 1000L);
        t4.d0.e(this, R.string.cancel_gps_follow);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int w6(int r6) {
        /*
            r5 = this;
            com.hy.syma.helper.SettingHelper r0 = r5.f4798q4
            boolean r0 = r0.b0()
            com.hy.syma.helper.SettingHelper r1 = r5.f4798q4
            int r1 = r1.c0()
            d4.k r2 = r5.M3
            if (r2 == 0) goto L2b
            if (r0 == 0) goto L19
            r2.dismiss()
            r2 = 0
            r5.M3 = r2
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
            d4.k r2 = r5.M3
            r2.k(r3)
        L2b:
            com.hy.syma.helper.SettingHelper r2 = r5.f4798q4
            com.hy.syma.model.b r2 = r2.h()
            r3 = 4
            if (r2 == 0) goto L65
            com.hy.syma.helper.SettingHelper r2 = r5.f4798q4
            com.hy.syma.model.b r2 = r2.h()
            boolean r2 = r2.n()
            if (r2 == 0) goto L65
            com.hy.syma.helper.SettingHelper r2 = r5.f4798q4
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
            r5.Y8(r0)
            goto L92
        L62:
            if (r1 < 0) goto L65
            goto L92
        L65:
            r6 = r3
            goto L92
        L67:
            com.hy.syma.helper.SettingHelper r2 = r5.f4798q4
            com.hy.syma.model.b r2 = r2.h()
            boolean r2 = r2.t()
            if (r2 == 0) goto L88
            r2 = 5
            if (r6 != r2) goto L88
            if (r0 == 0) goto L85
            android.content.res.Resources r6 = r5.getResources()
            java.lang.String r6 = r6.getString(r4)
            r5.Y8(r6)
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
            boolean r0 = com.hy.syma.activity.TMPActivity.q8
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
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.TMPActivity.w6(int):int");
    }

    private void w9() {
        if (this.f4777n4 == null) {
            if (q8) {
                Log.v("Main70Activity", "stopTcpInitThread xxxx");
            }
        } else {
            if (q8) {
                Log.v("Main70Activity", "stopTcpInitThread");
            }
            this.f4777n4.b(true);
            this.f4777n4 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x6(int i7, int i8, boolean z7) {
        if (q8) {
            Log.i("Main70Activity", "chooseControlMode:" + i7 + " visible:" + i8);
        }
        int i9 = z7 ? 0 : 4;
        if (i7 != 2) {
            return;
        }
        if (i9 == 0) {
            this.f4824u2.setDoubleHideMode(false);
        }
        this.f4824u2.setVisibility(i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x8(int i7) {
        if (i7 == 1) {
            if (this.f4694c1.getVisibility() == 0) {
                this.f4694c1.setVisibility(4);
                this.E0.setSelected(false);
                this.f5915q = false;
                return;
            } else {
                this.f4694c1.setVisibility(0);
                this.E0.setSelected(true);
                this.f4702d1.setVisibility(4);
                this.f5915q = true;
                return;
            }
        }
        if (i7 == 2) {
            if (this.f4702d1.getVisibility() == 0) {
                this.f4702d1.setVisibility(4);
                return;
            }
            this.f4702d1.setVisibility(0);
            this.f4684a5 = true;
            this.Q0.setSelected(true);
            this.R0.setSelected(false);
            this.f4694c1.setVisibility(4);
            return;
        }
        if (i7 == 3) {
            this.f4694c1.setVisibility(4);
            this.f4702d1.setVisibility(4);
        } else if (i7 == 4) {
            this.f4694c1.setVisibility(4);
            this.f4702d1.setVisibility(4);
        } else {
            if (i7 != 7) {
                return;
            }
            this.f4694c1.setVisibility(4);
            this.f4702d1.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x9() {
        this.V3 = false;
        x6(this.f4791p4, s8, this.f4722f5);
        O8(s8);
        x8(7);
        this.f4763l4.F(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y9() {
        if (this.T3) {
            this.T3 = false;
            SDLActivity.setSplitScreen(false);
            this.N1.setSelected(false);
            J8(0);
            this.f4680a1.setIntercept(false);
            O8(s8);
            D6().H(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z9(int i7) {
        if (i7 == 0) {
            this.f4714e5 = true;
            this.S4 = true;
            this.I5 = 1;
        } else if (i7 == 1) {
            com.hy.syma.model.b bVar = this.f4805r4;
            if (bVar == null || bVar.e() <= 10007.0f || !this.f4805r4.q()) {
                this.I5 = 0;
            } else {
                this.M5 = true;
                this.I5 = 2;
            }
            this.f4714e5 = true;
            this.S4 = false;
        } else if (i7 == 2) {
            this.M5 = true;
            this.S4 = false;
            this.I5 = 0;
        } else if (i7 == 3) {
            this.M5 = false;
            this.S4 = false;
            this.I5 = 0;
        }
        m9(t3.c.PERSPECTIVE, "csi_num", this.I5);
        this.f4798q4.N0(this.I5);
        if (this.f4805r4.e() < 10007.0f) {
            this.R5 = -1L;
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
        if (this.f4821t6) {
            x8(7);
            this.G0.setSelected(false);
            this.f4711e2.setEnabled(true);
            this.I1.setEnabled(true);
            this.M2.setEnabled(true);
        }
        J8(0);
    }

    public FlySendInfo C6() {
        return this.f4705d4;
    }

    public void C9() {
        this.f4763l4.L(this.A6, g0());
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void D0() {
    }

    public q3.c D6() {
        return null;
    }

    public void E8() {
        this.F6.sendEmptyMessage(103);
        this.F6.sendEmptyMessage(104);
        this.F6.sendEmptyMessage(112);
        this.F6.sendEmptyMessage(105);
        int batPer = this.f4742i4.getBatPer();
        if (batPer > 0) {
            I8(281, Integer.valueOf(batPer));
        } else {
            this.F6.sendEmptyMessage(18);
        }
        this.F6.sendEmptyMessage(28);
        if (this.f4742i4.getRmoteVol() > 0) {
            I8(275, Integer.valueOf(this.f4742i4.getRmoteVol()));
        } else if (this.f4735h4.getRFval() > 0) {
            I8(150, Integer.valueOf(this.f4735h4.getRFval()));
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void F0(double d8, double d9) {
        String strE = t4.z.e(d8, 6);
        String strE2 = t4.z.e(d9, 6);
        int iA = (int) t4.n.a(d8, d9, h0(), i0());
        P8(4);
        this.S2.setText("Lat:" + strE + " Lon:" + strE2 + " " + iA + "m");
    }

    public ImageView F6(int i7) {
        return i7 != 1 ? i7 != 2 ? i7 != 3 ? this.f4755k3 : this.f4762l3 : this.f4755k3 : this.f4748j3;
    }

    public void G9(int[] iArr) {
        MainVerticalSeekBar2 mainVerticalSeekBar2 = this.C3;
        mainVerticalSeekBar2.setProgress(mainVerticalSeekBar2.getMax() - (iArr[1] / 100));
    }

    public void H8(int i7) {
        F6(this.R4).setSelected(false);
        F6(i7).setSelected(true);
        this.R4 = i7;
        if (i7 == 1) {
            this.f4734h3.setText(R.string.dis2);
            this.f4741i3.setVisibility(0);
        } else if (i7 == 2) {
            this.f4734h3.setText(R.string.height2);
            this.f4741i3.setVisibility(0);
        } else {
            if (i7 != 3) {
                return;
            }
            this.f4734h3.setText("");
            this.f4741i3.setVisibility(4);
        }
    }

    public void I9(int i7) {
        if (i7 > -70) {
            this.f4754k2.setImageResource(R$drawable.signal4g);
            return;
        }
        if (i7 > -85) {
            this.f4754k2.setImageResource(R$drawable.signal3g);
            return;
        }
        if (i7 > -93) {
            this.f4754k2.setImageResource(R$drawable.signal2y);
        } else if (i7 > -98) {
            this.f4754k2.setImageResource(R$drawable.signal1r);
        } else {
            this.f4754k2.setImageResource(R$drawable.signal0);
        }
    }

    public long J6(int i7) {
        if (this.N0.getChildCount() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i8 = 0;
            while (true) {
                if (i8 >= this.N0.getChildCount()) {
                    break;
                }
                View childAt = this.N0.getChildAt(i8);
                if (childAt.getTag() == null || ((Integer) childAt.getTag()).intValue() != i7) {
                    i8++;
                } else if (childAt.findViewById(R.id.tips_dialog_img).getTag() == null || !((Boolean) childAt.findViewById(R.id.tips_dialog_img).getTag()).booleanValue()) {
                    long jLongValue = jCurrentTimeMillis - ((Long) childAt.findViewById(R.id.tips_dialog_tv).getTag()).longValue();
                    if (jLongValue < 2000) {
                        childAt.findViewById(R.id.tips_dialog_img).setTag(Boolean.TRUE);
                        return 2000 - jLongValue;
                    }
                    this.N0.removeView(childAt);
                } else {
                    this.N0.removeView(childAt);
                }
            }
        }
        if (this.N0.getChildCount() < 4) {
            this.M0.g();
        }
        if (this.N0.getChildCount() != 0 || this.M0.getVisibility() == 4) {
            return -1L;
        }
        this.M0.setVisibility(4);
        return -1L;
    }

    public void L9(int i7, int i8) {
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
            this.O2.setText(R.string.not_sd);
            return;
        }
        this.O2.setText(str + "/" + str2);
    }

    public void P8(int i7) {
        this.A6 = i7;
    }

    public void S8(boolean z7) {
        if (z7) {
            if (this.f4810s2.getVisibility() != 0) {
                this.f4810s2.setVisibility(0);
                this.f4817t2.setVisibility(0);
                return;
            }
            return;
        }
        if (this.f4810s2.getVisibility() != 8) {
            this.f4810s2.setVisibility(8);
            this.f4817t2.setVisibility(8);
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void W(boolean z7) {
        super.W(z7);
        this.f4837w1.setVisibility(z7 ? 4 : 0);
        if (z7 && this.T2.getVisibility() == 0) {
            this.T2.setVisibility(4);
        }
        if (!z7 && this.f4821t6) {
            x8(1);
            this.G0.setSelected(true);
            this.f4711e2.setEnabled(false);
            this.I1.setEnabled(false);
            this.M2.setEnabled(false);
        }
        if (this.f4758k6 != null) {
            if (z7) {
                int[] iArrG6 = G6(this.D4, this.E4);
                int i7 = iArrG6[0];
                int i8 = iArrG6[1];
                if (q8) {
                    Log.d("Main70Activity", "onSetYuvBuffer changeInputSize previewStart:" + this.G5 + "; height:" + this.H5 + " surfaceWidth:" + i7 + " " + i8);
                }
                this.f4758k6.setLayoutParams(new FrameLayout.LayoutParams(i7, i8, 17));
            } else {
                this.F6.postDelayed(new p(), 500L);
            }
        }
        if (this.f4751j6) {
            this.f4704d3.setVisibility(z7 ? 0 : 4);
        }
    }

    @Override // com.hy.syma.map.MapBaseActivity
    public void X(boolean z7) {
    }

    public void Z8(String str, int i7, int i8) {
        if (this.M0.getVisibility() != 0) {
            this.M0.setVisibility(0);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.N0.getChildCount() > 0) {
            for (int i9 = 0; i9 < this.N0.getChildCount(); i9++) {
                View childAt = this.N0.getChildAt(i9);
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
        this.N0.addView(viewInflate);
        Log.i("MYScrollview", "view height:" + viewInflate.getHeight());
        if (this.N0.getChildCount() >= 4) {
            this.M0.f();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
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
                if (q8) {
                    Log.i("Main70Activity", "getAACListFrom aacInfo:" + aVar.toString());
                }
                p(new com.hy.syma.model.l(aVar));
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.T3) {
            y9();
            return;
        }
        if (this.U3) {
            r9();
            return;
        }
        if (this.f4751j6 && O6() && getResources().getConfiguration().orientation == 1) {
            setRequestedOrientation(0);
            return;
        }
        if (!this.f4863z6) {
            this.G6 = true;
            super.onBackPressed();
            return;
        }
        d4.e0 e0Var = this.f4801r0;
        if (e0Var != null) {
            e0Var.e();
        } else {
            this.G6 = true;
            super.onBackPressed();
        }
    }

    @Override // org.libsdl.app.SDLActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (q8) {
            Log.i("Main70Activity", "HYAPP- onConfigurationChanged " + getResources().getConfiguration().orientation + "; back:" + this.G6);
        }
        if (this.G6) {
            return;
        }
        if (this.Q3) {
            D8(this.U4, true, false, false);
        }
        if (getResources().getConfiguration().orientation == 2) {
            this.f4863z6 = false;
        } else if (getResources().getConfiguration().orientation == 1) {
            this.f4863z6 = true;
        }
        M8();
        if (this.f4751j6 && this.f4863z6) {
            this.Q1.setImageResource(getResources().getConfiguration().orientation == 1 ? R$drawable.guanbi : R$drawable.f7mini_caokong_fanhui);
        }
        if (this.f4863z6) {
            this.f4696c3.setSelected(true);
        }
        HyApplication.h().q(this.f4863z6);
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
        q6(i7, i8);
        if (O6()) {
            B8();
            A8();
        }
        E8();
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        M8();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        this.f5910l = displayMetrics.widthPixels;
        this.f5911m = displayMetrics.heightPixels;
        Log.i("Main70Activity", "getWindowManager1:" + this.f5910l + "," + this.f5911m);
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (q8) {
            Log.v("Main70Activity", "onDestroy");
        }
        if (this.f4735h4.getFlyMode() == 4) {
            this.f4705d4.setGpsMode(1);
            s8();
            this.F6.sendEmptyMessageDelayed(65, 1000L);
        }
        G8();
        this.f4707d6.d();
        this.B5.d();
        this.F6.removeMessages(85);
        B8();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPause() {
        /*
            r10 = this;
            boolean r0 = com.hy.syma.activity.TMPActivity.q8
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
            android.os.Handler r0 = r10.F6
            r2 = 134(0x86, float:1.88E-43)
            boolean r0 = r0.hasMessages(r2)
            if (r0 == 0) goto L29
            android.os.Handler r0 = r10.F6
            r0.removeMessages(r2)
        L29:
            com.hy.syma.usb.a r0 = r10.f4856y6
            r0.o0(r1)
            com.hy.syma.usb.a r0 = r10.f4856y6
            r0.q0(r1)
            r10.v9()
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
            com.hy.syma.helper.SettingHelper r0 = r10.f4798q4
            float r2 = (float) r2
            r0.h1(r2)
            com.hy.syma.helper.SettingHelper r0 = r10.f4798q4
            double r2 = r10.L
            float r2 = (float) r2
            r0.i1(r2)
        L5c:
            android.content.BroadcastReceiver r0 = r10.M6
            r10.unregisterReceiver(r0)
            b4.a r0 = r10.f4763l4
            r0.p()
            android.os.Handler r0 = r10.F6
            r0.removeCallbacksAndMessages(r1)
            r10.w9()
            r10.p9()
            com.hy.syma.helper.SettingHelper r0 = r10.f4798q4
            int r2 = com.hy.syma.activity.TMPActivity.s8
            r3 = 0
            if (r2 != 0) goto L7a
            r2 = 1
            goto L7b
        L7a:
            r2 = r3
        L7b:
            r0.D1(r2)
            r10.f4847x4 = r3
            android.widget.ImageView r0 = r10.Y1
            r2 = 4
            r0.setVisibility(r2)
            android.widget.ImageView r0 = r10.Z1
            r2 = 8
            r0.setVisibility(r2)
            r10.y9()
            r10.r9()
            r10.y6()
            d4.t0 r0 = r10.F5
            if (r0 == 0) goto La7
            boolean r0 = r0.isVisible()
            if (r0 == 0) goto La7
            d4.t0 r0 = r10.F5
            r0.dismiss()
            r10.F5 = r1
        La7:
            r10.T4 = r3
            super.onPause()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.activity.TMPActivity.onPause():void");
    }

    @Override // com.hy.syma.map.MapBaseActivity, org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.hy.syma.map.MapBaseActivity, com.hy.syma.activity.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        Bundle bundle2 = this.f4690b4;
        if (bundle2 != null) {
            bundle = bundle2;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // org.libsdl.app.SDLActivity, com.hy.syma.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z7) {
        super.onWindowFocusChanged(z7);
        if (q8) {
            Log.v("Main70Activity", "onWindowFocusChanged:" + z7);
        }
    }

    public void p(com.hy.syma.model.l lVar) {
        this.f4715e6 = lVar;
        com.hy.syma.mv.e eVar = this.f4848x5;
        if (eVar != null && eVar.isAdded()) {
            this.f4848x5.dismiss();
        }
        if (lVar != null) {
            this.C2.setText(lVar.e());
            this.K2.setImageResource(R$drawable.mv_music_delect);
        }
    }

    public void q6(int i7, int i8) {
        if (O6()) {
            if (q8) {
                Log.i("Main70Activity", "onSetYuvBuffer changeInputSize ---------------changeAspectModel");
            }
            int[] iArrG6 = G6(i7, i8);
            int i9 = iArrG6[0];
            int i10 = iArrG6[1];
            if (q8) {
                Log.w("Main70Activity", "onSetYuvBuffer changeInputSize width:" + i7 + "; height:" + i8 + " surfaceWidth:" + i9 + " " + i10);
            }
            this.f4758k6.setLayoutParams(new FrameLayout.LayoutParams(i9, i10, 17));
            if (i9 >= i10) {
                O8(s8);
                return;
            }
            if (!this.f4863z6) {
                this.f4751j6 = true;
            }
            O8(10);
        }
    }

    public void s6(String str) {
        if (O6()) {
            String[] strArrSplit = str.split(",");
            L8(0, strArrSplit[0], Integer.parseInt(strArrSplit[1].substring(0, r0.length() - 3)));
        }
    }

    public void s8() {
        this.f4763l4.J(this.f4705d4);
    }

    public void t6(boolean z7) {
        this.f5903e.setVisibility(z7 ? 0 : 4);
        this.T.setVisibility(z7 ? 0 : 4);
        if (z7) {
            this.T.bringToFront();
        }
        this.L0.setVisibility(z7 ? 4 : 0);
    }

    public void t8() {
        if (this.f4742i4.getSkyFlySta() != 0 || this.f4742i4.getFarFlySta() != 0 || this.f4742i4.getSpiralSta() != 0 || this.f4735h4.getSpecialfly() != 0) {
            this.f4705d4.setGpsMode(1);
            s8();
            this.F6.sendEmptyMessageDelayed(65, 1000L);
        } else {
            int i7 = this.f4727g3.getVisibility() == 0 ? 4 : 0;
            this.f4727g3.setVisibility(i7);
            if (i7 == 0) {
                H8(2);
            }
            ImageLinearLayout imageLinearLayout = this.M2;
            imageLinearLayout.setSelected(true ^ imageLinearLayout.isSelected());
        }
    }

    public void u8(int i7) {
        this.f4763l4.l(i7, this.f4735h4.getRcFastMode());
        z6(i7);
    }

    public boolean v6() {
        return this.f4756k4.getEnable_home_position_modify() == 1;
    }

    public void v8(String str) throws Throwable {
        String str2;
        String str3;
        if (this.f4735h4.getBatVal() > 0) {
            if (!this.f4784o4) {
                r8();
            }
            String str4 = (("电池电量：" + this.f4735h4.getBatVal() + "%\n") + "电机状态：" + this.f4735h4.getArmed() + "  ") + "飞行模式：";
            int flyMode = this.f4735h4.getFlyMode();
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
            String str5 = str2 + "卫星颗数：" + this.f4735h4.getGpsNum() + "  ";
            StringBuilder sb = new StringBuilder();
            sb.append(str5);
            sb.append("GPS定位：");
            sb.append(this.f4735h4.getGpsFine() == 0 ? "GPS没有定位" : "GPS已经定位");
            sb.append("  ");
            String str6 = sb.toString() + "定点模式：";
            int mode_gps = this.f4735h4.getMode_gps();
            if (mode_gps == 1) {
                str3 = str6 + "GPS定点\n";
            } else if (mode_gps != 2) {
                str3 = str6 + "非定点\n";
            } else {
                str3 = str6 + "光流定点\n";
            }
            t4.z.b(str, (((((str3 + "横滚角：" + (this.f4735h4.getAttitudeRoll() / 100.0f) + "; ") + "俯仰角：" + (this.f4735h4.getAttitudePitch() / 100.0f) + "; ") + "偏航角：" + (this.f4735h4.getAttitudeYaw() / 100.0f) + "\n") + "距离起飞点高度：" + ((this.f4749j4.getAltitude() + NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) / 10.0f) + "m; ") + "距离起飞点距离：" + (this.f4749j4.getDistance() / 10.0f) + "m\n") + "飞机经纬度位置：" + (((double) this.f4749j4.getAirplaneLat()) / 1.0E7d) + "," + (((double) this.f4749j4.getAirplaneLon()) / 1.0E7d) + "\n\n");
        }
    }

    public void v9() {
        this.f4744i6.unregisterListener(this.P6);
    }

    public void w8() {
        if (this.f4805r4.i() == 1001 || this.f4805r4.i() == 1002) {
            this.f4705d4.setGoaway(1);
            s8();
            this.f4763l4.t();
            this.F6.postDelayed(new i0(), 1000L);
            return;
        }
        this.f4713e4.setFarFly(1);
        this.f4713e4.setDis_setting((this.f4741i3.getSelected() + 3) * 10);
        this.f4763l4.H(this.f4713e4);
        this.F6.postDelayed(new j0(), 1500L);
    }

    public void x() {
        if (q8) {
            Log.d("Main70Activity", "quitMaster");
        }
        Handler handler = this.F6;
        if (handler != null) {
            handler.sendEmptyMessage(58);
        }
    }

    public void y6() {
        d4.k kVar = this.M3;
        if (kVar != null) {
            kVar.dismiss();
            this.M3 = null;
        }
    }

    public void y8() {
        if (this.f4805r4.i() == 1001 || this.f4805r4.i() == 1002) {
            this.f4705d4.setFastup(1);
            s8();
            this.F6.postDelayed(new k0(), 1000L);
        } else {
            this.f4713e4.setSkyFly(1);
            this.f4713e4.setDis_setting((this.f4741i3.getSelected() + 3) * 10);
            this.f4763l4.H(this.f4713e4);
            this.F6.postDelayed(new l0(), 1500L);
        }
    }

    public void z6(int i7) {
        if (i7 == 50) {
            this.f4705d4.setPTZ_V(0);
        } else {
            this.f4705d4.setPTZ_V(i7 > 50 ? 2 : 1);
        }
        s8();
    }

    public void z8() {
        if (this.f4805r4.i() == 1001 || this.f4805r4.i() == 1002) {
            this.f4705d4.setTurnaround(1);
            s8();
            this.F6.postDelayed(new n0(), 1000L);
        } else {
            this.f4713e4.setSpiraFly(1);
            this.f4763l4.H(this.f4713e4);
            this.F6.postDelayed(new o0(), 1500L);
        }
    }
}
