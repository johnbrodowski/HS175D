package c4;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.hy.hs_fly2.R;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.model.d;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import m4.a;
import n4.c;
import org.libsdl.app.FlyHYReceiveInfo;
import org.libsdl.app.FlyReceiveBaseInfo;
import org.libsdl.app.FlyReceiveGPSInfo;
import org.libsdl.app.FlyReceiveHYInfo;
import org.libsdl.app.FlyReceiveInfo;
import org.libsdl.app.FlyReceiveInfo2;
import org.libsdl.app.FlyRemoteIdInfo;
import org.libsdl.app.SDLActivity;
import t4.c0;
import t4.f;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static a f465v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j4.b f466a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private com.hy.syma.model.b f479n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Context f483r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Handler f484s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private OutputStream f485t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FlyReceiveInfo2 f467b = new FlyReceiveInfo2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f468c = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FlyHYReceiveInfo f471f = new FlyHYReceiveInfo();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FlyRemoteIdInfo f472g = new FlyRemoteIdInfo();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f476k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f480o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object f481p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f482q = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    SettingHelper f477l = SettingHelper.O(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FlyReceiveInfo f470e = new FlyReceiveInfo();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m4.b f474i = new m4.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FlyReceiveHYInfo f469d = new FlyReceiveHYInfo();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FlyReceiveGPSInfo f473h = new FlyReceiveGPSInfo();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private FlyReceiveBaseInfo f478m = new FlyReceiveBaseInfo();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private m4.a f475j = new m4.a(new C0009a());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    String f486u = f.p(null).m() + c0.g() + "_RawData.logbin";

    /* JADX INFO: renamed from: c4.a$a, reason: collision with other inner class name */
    class C0009a implements a.b {
        C0009a() {
        }

        @Override // m4.a.b
        public void a(n4.d dVar) {
            if (a.this.f466a != null) {
                a.this.f466a.q(dVar);
            }
        }

        @Override // m4.a.b
        public void b(c cVar) {
            if (a.this.f466a != null) {
                a.this.f466a.H(cVar.h());
            }
        }
    }

    public a() {
        File parentFile = new File(this.f486u).getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        try {
            this.f485t = new FileOutputStream(this.f486u);
        } catch (FileNotFoundException e8) {
            Log.w("TAG", "rawDataName outFile error:" + e8.toString());
            e8.printStackTrace();
        }
    }

    private void b(byte[] bArr, boolean z7, boolean z8) {
        e(bArr);
        byte b8 = bArr[55];
        byte b9 = bArr[54];
        byte b10 = bArr[53];
        byte b11 = bArr[52];
        byte b12 = bArr[56];
    }

    private void d(byte[] bArr, int i7) {
        j4.b bVar;
        byte b8 = bArr[1];
        if ((b8 & 255) == 80) {
            SDLActivity.getFlyHYReceiveData(this.f471f, bArr, (bArr[2] & 255) + 4);
            FlyHYReceiveInfo flyHYReceiveInfo = this.f471f;
            if (flyHYReceiveInfo != null) {
                this.f470e = flyHYReceiveInfo.getFlyReceiveInfo(this.f470e);
                this.f473h = this.f471f.getFlyReceiveGPSInfo(this.f473h);
                this.f467b = this.f471f.getFlyReceiveInfo2(this.f467b);
            }
            synchronized (this.f481p) {
                try {
                    j4.b bVar2 = this.f466a;
                    if (bVar2 != null) {
                        bVar2.n(this.f470e);
                        this.f466a.A(this.f473h);
                        this.f466a.E(this.f467b);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 139) {
            com.hy.syma.model.b bVar3 = this.f479n;
            if (bVar3 != null && bVar3.i() == 1006) {
                SDLActivity.getFlyReceiveDataHY(this.f469d, bArr, (bArr[2] & 255) + 4);
                com.hy.syma.helper.b.a(this.f469d, this.f470e);
            } else if (this.f479n != null) {
                SDLActivity.getFlyReceiveData(this.f470e, bArr, (bArr[2] & 255) + 4);
            } else {
                SDLActivity.getFlyReceivePackedData(this.f470e, bArr, (bArr[2] & 255) + 4);
                if (this.f470e.getMode_gps() == 1) {
                    this.f470e.setGpsFine(1);
                } else if (this.f470e.getMode_gps() == 1 || this.f470e.getFirstlock() != 0) {
                    this.f470e.setMode_gps(2);
                } else {
                    this.f470e.setMode_gps(1);
                    this.f470e.setGpsFine(0);
                }
            }
            if (this.f476k || this.f470e.getAttitudeYaw() > 360 || this.f470e.getAttitudeYaw() < -360) {
                this.f476k = true;
                FlyReceiveInfo flyReceiveInfo = this.f470e;
                flyReceiveInfo.setAttitudePitch(flyReceiveInfo.getAttitudePitch() / 100);
                FlyReceiveInfo flyReceiveInfo2 = this.f470e;
                flyReceiveInfo2.setAttitudeRoll(flyReceiveInfo2.getAttitudeRoll() / 100);
                FlyReceiveInfo flyReceiveInfo3 = this.f470e;
                flyReceiveInfo3.setAttitudeYaw(flyReceiveInfo3.getAttitudeYaw() / 100);
            }
            if (this.f470e != null) {
                synchronized (this.f481p) {
                    try {
                        j4.b bVar4 = this.f466a;
                        if (bVar4 != null) {
                            bVar4.n(this.f470e);
                        }
                    } finally {
                    }
                }
                return;
            }
            return;
        }
        if ((b8 & 255) == 138) {
            String str = new String(this.f478m.getName());
            SDLActivity.getFlyReceiveBaseData(this.f478m, bArr, (bArr[2] & 255) + 4);
            synchronized (this.f481p) {
                try {
                    if (this.f478m != null && this.f466a != null) {
                        byte[] bArr2 = new byte[8];
                        System.arraycopy(bArr, 3, bArr2, 0, 8);
                        this.f478m.setName(new String(bArr2));
                        if (!str.equals(this.f478m.getName())) {
                            this.f477l.c1(this.f478m.getName());
                        }
                        this.f466a.l(this.f478m);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 142) {
            synchronized (this.f481p) {
                try {
                    if (this.f478m != null && this.f466a != null) {
                        byte[] bArr3 = new byte[8];
                        System.arraycopy(bArr, 3, bArr3, 0, 8);
                        String str2 = new String(bArr3);
                        String version = this.f478m.getVersion();
                        this.f478m.setVersion(str2);
                        if (!version.equals(this.f478m.getVersion())) {
                            this.f477l.e1(this.f478m.getVersion());
                        }
                        this.f466a.l(this.f478m);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 140) {
            if (this.f480o) {
                return;
            }
            if (this.f479n == null) {
                SDLActivity.nativeGetFlyReceiveGPSLuoGData(this.f473h, bArr, bArr[2] + 4);
            } else {
                SDLActivity.getFlyReceiveGPSData(this.f473h, bArr, bArr[2] + 4);
            }
            synchronized (this.f481p) {
                try {
                    FlyReceiveGPSInfo flyReceiveGPSInfo = this.f473h;
                    if (flyReceiveGPSInfo != null && (bVar = this.f466a) != null) {
                        bVar.A(flyReceiveGPSInfo);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 132) {
            synchronized (this.f481p) {
                try {
                    j4.b bVar5 = this.f466a;
                    if (bVar5 != null) {
                        bVar5.w(bArr[3] & 255);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 15) {
            this.f470e.setPropeller_fail(bArr[4] & 3);
            synchronized (this.f481p) {
                try {
                    j4.b bVar6 = this.f466a;
                    if (bVar6 != null) {
                        bVar6.n(this.f470e);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 131) {
            synchronized (this.f481p) {
                try {
                    j4.b bVar7 = this.f466a;
                    if (bVar7 != null) {
                        bVar7.J(bArr[3] & 255);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 141) {
            return;
        }
        if ((b8 & 255) == 161) {
            this.f474i.c(bArr);
            this.f475j.j("xxx", 0L, this.f474i.a());
            j4.b bVar8 = this.f466a;
            if (bVar8 != null) {
                bVar8.b(true);
                return;
            }
            return;
        }
        if ((b8 & 255) == 156) {
            SDLActivity.getFlyReceiveData3C(this.f467b, bArr, (bArr[2] & 255) + 4);
            if ((bArr[2] & 255) == 12) {
                this.f467b.setIsSuperDisAndAlt(0);
            }
            synchronized (this.f481p) {
                try {
                    j4.b bVar9 = this.f466a;
                    if (bVar9 != null) {
                        bVar9.E(this.f467b);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 192) {
            SDLActivity.nativeGetFlyRemoteIdInfo(this.f472g, bArr, (bArr[2] & 255) + 4);
            synchronized (this.f481p) {
                try {
                    j4.b bVar10 = this.f466a;
                    if (bVar10 != null) {
                        bVar10.M(this.f472g);
                    }
                } finally {
                }
            }
            return;
        }
        if ((b8 & 255) == 171) {
            if (i7 <= 36) {
                SDLActivity.getFlyReceiveXLBaseData(this.f478m, bArr, i7);
            } else {
                SDLActivity.nativeGetFlyReceiveABBaseData(this.f478m, bArr, i7);
            }
            synchronized (this.f481p) {
                try {
                    if (this.f478m != null && this.f466a != null) {
                        byte[] bArr4 = new byte[12];
                        System.arraycopy(bArr, 3, bArr4, 0, 12);
                        String str3 = new String(bArr4);
                        this.f478m.setName(str3);
                        byte[] bArr5 = new byte[12];
                        System.arraycopy(bArr, 15, bArr5, 0, 12);
                        String str4 = new String(bArr5);
                        this.f478m.setUavVersion(str4);
                        this.f466a.l(this.f478m);
                        this.f468c.c(str3);
                        this.f468c.d(str4);
                        this.f466a.z(this.f468c);
                    }
                } finally {
                }
            }
        }
    }

    private void e(byte[] bArr) {
        if (bArr.length < 52) {
            return;
        }
        byte[] bArr2 = new byte[12];
        byte[] bArr3 = new byte[12];
        byte[] bArr4 = new byte[12];
        byte[] bArr5 = new byte[12];
        byte[] bArr6 = new byte[12];
        byte[] bArr7 = new byte[100];
        System.arraycopy(bArr, 4, bArr2, 0, 12);
        System.arraycopy(bArr, 16, bArr3, 0, 12);
        System.arraycopy(bArr, 28, bArr4, 0, 12);
        System.arraycopy(bArr, 40, bArr5, 0, 12);
        String str = new String(bArr2);
        String str2 = new String(bArr3);
        String str3 = new String(bArr4);
        String str4 = new String(bArr5);
        SettingHelper settingHelperO = SettingHelper.O(null);
        if (bArr.length > 169) {
            System.arraycopy(bArr, 57, bArr6, 0, 12);
            System.arraycopy(bArr, 69, bArr7, 0, 100);
            t4.c.b(bArr6);
            new String(bArr7);
        }
        settingHelperO.g1(str);
        settingHelperO.n1(str2);
        settingHelperO.T1(str3);
        settingHelperO.K0(str4);
    }

    private void f(byte[] bArr) {
        byte b8 = bArr[0];
        if ((b8 & 255) != 85 || (bArr[1] & 255) != 10) {
            if ((b8 & 255) == 85 && (bArr[1] & 255) == 163) {
                b(bArr, false, true);
                return;
            }
            if ((b8 & 255) != 85 || (bArr[1] & 255) != 8) {
                if ((b8 & 255) == 85 && (bArr[1] & 255) == 172) {
                    byte b9 = bArr[56];
                    e(bArr);
                    return;
                }
                return;
            }
            int[] iArr = {(bArr[5] << 8) | (bArr[4] & 255), (bArr[7] << 8) | (bArr[6] & 255), (bArr[8] & 255) | (bArr[9] << 8)};
            synchronized (this) {
                try {
                    if (h() != null) {
                        h().sendMessage(h().obtainMessage(4356, iArr));
                    }
                } finally {
                }
            }
            return;
        }
        int i7 = bArr[4] & 255;
        synchronized (this) {
            try {
                if (this.f483r != null && h() != null) {
                    if (i7 == 1) {
                        h().sendMessage(h().obtainMessage(4355, Integer.valueOf(R.string.eptz_init_ok)));
                        h().sendEmptyMessage(4354);
                    } else if (i7 == 2) {
                        h().sendMessage(h().obtainMessage(4353, this.f483r.getString(R.string.eptz_init)));
                    } else if (i7 == 3) {
                        h().sendMessage(h().obtainMessage(4353, this.f483r.getString(R.string.eptz_check_error1)));
                    } else if (i7 == 4) {
                        h().sendMessage(h().obtainMessage(4353, this.f483r.getString(R.string.eptz_check_error1_2)));
                    } else if (i7 == 5) {
                        h().sendMessage(h().obtainMessage(4353, this.f483r.getString(R.string.eptz_check_error2)));
                    } else if (i7 == 16) {
                        h().sendMessage(h().obtainMessage(4353, this.f483r.getString(R.string.ptz_calibrating)));
                    } else if (i7 == 17) {
                        h().sendMessage(h().obtainMessage(4353, this.f483r.getString(R.string.ptz_calibrate_ok)));
                        h().sendEmptyMessageDelayed(4354, 1000L);
                    }
                }
            } finally {
            }
        }
        i();
    }

    public static synchronized a g() {
        try {
            if (f465v == null) {
                f465v = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f465v;
    }

    private Handler h() {
        return this.f484s;
    }

    private void i() {
        byte[] bArr = {-86, 1, (byte) 1, (byte) 0, 1, 1, 0, 0, 0, 0};
        for (int i7 = 2; i7 < 10; i7++) {
            bArr[5] = (byte) (bArr[5] ^ bArr[i7]);
        }
        b4.a.n().y(bArr);
    }

    public void c(byte[] bArr, int i7) {
        int i8;
        int i9;
        if (bArr.length == 0) {
            return;
        }
        Log.i("DecodeDataUtil", " data：" + bArr.length + "  16进制:" + t4.c.b(bArr));
        byte b8 = bArr[0];
        int i10 = 3;
        if ((b8 & 255) == 88) {
            int i11 = bArr[2] & 255;
            if (i7 < i11 + 4) {
                return;
            }
            byte b9 = bArr[1];
            int i12 = 2;
            while (true) {
                i9 = i11 + 3;
                if (i12 >= i9) {
                    break;
                }
                b9 = (byte) (b9 ^ bArr[i12]);
                i12++;
            }
            if (b9 != ((byte) (bArr[i9] & 255))) {
                return;
            }
            if ((bArr[1] & 255) == 80 && i11 > 63) {
                byte b10 = (byte) (bArr[64] & 255);
                byte b11 = (byte) (bArr[65] & 255);
                if (b10 != 0 || b11 != 0 || this.f482q) {
                    this.f482q = true;
                    byte[] bArr2 = new byte[i11];
                    bArr[64] = 0;
                    bArr[65] = 0;
                    System.arraycopy(bArr, 3, bArr2, 0, i11);
                    if (t4.b.a(bArr2) != (((b10 << 8) | (b11 & 255)) & 65535)) {
                        return;
                    }
                } else if (b10 == 0 && b11 == 0 && b9 == 0) {
                    return;
                }
            }
            OutputStream outputStream = this.f485t;
            if (outputStream != null) {
                byte[] bArr3 = new byte[i7 + 8];
                bArr3[0] = 18;
                bArr3[1] = 52;
                bArr3[2] = 86;
                bArr3[3] = 120;
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                bArr3[4] = (byte) (jCurrentTimeMillis & 255);
                bArr3[5] = (byte) ((jCurrentTimeMillis >> 8) & 255);
                bArr3[6] = (byte) ((jCurrentTimeMillis >> 16) & 255);
                bArr3[7] = (byte) ((jCurrentTimeMillis >> 24) & 255);
                System.arraycopy(bArr, 0, bArr3, 8, i7);
                try {
                    outputStream.write(bArr3);
                    outputStream.flush();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
        } else if ((b8 & 255) == 165) {
            int i13 = bArr[1] & 255;
            if (i7 < i13 || i13 < 3 || (bArr[i13 - 1] & 255) != 90) {
                return;
            }
            byte b12 = bArr[2];
            while (true) {
                i8 = i13 - 2;
                if (i10 >= i8) {
                    break;
                }
                b12 = (byte) (b12 ^ bArr[i10]);
                i10++;
            }
            if (b12 != ((byte) (bArr[i8] & 255))) {
                return;
            }
        }
        if ((bArr[0] & 255) == 88) {
            byte b13 = bArr[1];
            if ((b13 & 255) != 160 && (b13 & 255) != 172) {
                d(bArr, i7);
                return;
            }
        }
        f(bArr);
    }

    public void j(com.hy.syma.model.b bVar) {
        this.f479n = bVar;
    }

    public void k(Context context) {
        synchronized (this) {
            this.f483r = context;
        }
    }

    public void l(j4.b bVar) {
        synchronized (this.f481p) {
            this.f466a = bVar;
        }
    }

    public void m(Handler handler) {
        synchronized (this) {
            this.f484s = handler;
        }
    }
}
