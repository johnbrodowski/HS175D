package com.hy.syma.model;

import android.util.Log;
import java.io.Serializable;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements Serializable {
    protected static String A = "height";
    protected static String B = "platform";
    protected static String C = "resolution";
    protected static String D = "function";
    protected static String E = "descVersion";
    protected static String F = "wifiMode";
    protected static String G = "cameraNumber";
    protected static String H = "cameraDesc";
    protected static String I = "norVersion";
    protected static String J = "protoVersion";
    protected static String K = "encVersion";
    protected static String L = "userDesc";
    protected static String M = "isHaveDesc";
    protected static String N = "isHasSwitch";
    protected static String O = "isWideCamera";
    protected static String P = "child";
    protected static String Q = "platformData";
    protected static String R = "region";
    protected static String S = "cur_csi";
    protected static String T = "codeModel";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected static String f5971x = "firmwareVersion";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected static String f5972y = "protocolVersion";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected static String f5973z = "width";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f5974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5981h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5982i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5983j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int[] f5984k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5985l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5986m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f5987n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5988o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5989p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f5990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5991r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5992s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f5993t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5994u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f5995v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f5996w;

    public b(float f7, String str, int i7, int i8) {
        this.f5976c = 1280;
        this.f5977d = 720;
        this.f5984k = null;
        this.f5974a = f7;
        this.f5975b = str;
        if (str.length() > 10) {
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length > 15) {
                this.f5990q = 2.0d;
                S(strArrSplit[1]);
                this.f5980g = Integer.parseInt(strArrSplit[2]);
                this.f5981h = Integer.parseInt(strArrSplit[3]);
                this.f5982i = Integer.parseInt(strArrSplit[5]);
                int i9 = Integer.parseInt(strArrSplit[6]);
                this.f5983j = i9;
                x(i9, strArrSplit[7]);
                this.f5985l = Integer.parseInt(strArrSplit[8]);
                this.f5986m = Integer.parseInt(strArrSplit[9]);
                this.f5987n = Integer.parseInt(strArrSplit[10]);
                this.f5988o = Integer.parseInt(strArrSplit[11]);
                this.f5992s = Integer.parseInt(strArrSplit[12]);
                this.f5991r = Integer.parseInt(strArrSplit[15]) == 1;
                M(strArrSplit[0], this.f5985l);
                this.f5996w = Integer.parseInt(strArrSplit[14]);
            } else {
                this.f5990q = 1.1d;
                S(strArrSplit[1]);
                this.f5980g = Integer.parseInt(strArrSplit[2]);
                if (str.equals("A7-720P-6-1-1-2-00020003-2-1-1-4")) {
                    this.f5980g = 398;
                }
                this.f5981h = Integer.parseInt(strArrSplit[3]);
                this.f5982i = Integer.parseInt(strArrSplit[4]);
                int i10 = Integer.parseInt(strArrSplit[5]);
                this.f5983j = i10;
                x(i10, strArrSplit[6]);
                this.f5985l = Integer.parseInt(strArrSplit[7]);
                this.f5986m = Integer.parseInt(strArrSplit[8]);
                this.f5987n = Integer.parseInt(strArrSplit[9]);
                this.f5988o = Integer.parseInt(strArrSplit[10]);
                M(strArrSplit[0], this.f5985l);
            }
            this.f5989p = true;
            f();
        } else {
            this.f5990q = 1.0d;
            String strSubstring = str.substring(0, 2);
            if (strSubstring.equals("H8")) {
                this.f5978e = 0;
            } else if (strSubstring.equals("M8")) {
                this.f5978e = 1;
            } else if (strSubstring.equals("A7")) {
                this.f5978e = 2;
            }
            if (str.substring(2, str.length()).equals("720P")) {
                this.f5976c = 1280;
                this.f5977d = 720;
            } else {
                this.f5976c = 640;
                this.f5977d = 480;
            }
            this.f5989p = false;
        }
        this.f5994u = i7;
        this.f5995v = i8;
    }

    private void M(String str, int i7) {
        str.hashCode();
        switch (str) {
            case "A6":
                this.f5978e = 5;
                break;
            case "A7":
                this.f5978e = 2;
                break;
            case "A9":
            case "A9s":
                this.f5978e = 4;
                break;
            case "H8":
                this.f5978e = 0;
                break;
            case "M8":
                this.f5978e = 1;
                break;
            case "A15":
                this.f5978e = 6;
                break;
            case "A17":
                this.f5978e = 7;
                break;
            case "A18":
            case "A18T":
                this.f5978e = 9;
                break;
            case "A7S":
            case "A7s":
                this.f5978e = 8;
                break;
            case "A17S":
            case "A18P":
            case "A17s":
                this.f5978e = 10;
                break;
            default:
                this.f5978e = 1;
                break;
        }
    }

    private void S(String str) {
        str.hashCode();
        switch (str) {
            case "2K":
                this.f5979f = 2;
                this.f5976c = 2048;
                this.f5977d = 1088;
                break;
            case "4K":
                break;
            case "VGA":
                this.f5979f = 0;
                this.f5976c = 640;
                this.f5977d = 480;
                return;
            case "720P":
                this.f5979f = 1;
                this.f5976c = 1280;
                this.f5977d = 720;
                return;
            case "1080P":
                this.f5979f = 2;
                this.f5976c = 1920;
                this.f5977d = 1080;
                return;
            default:
                return;
        }
        this.f5979f = 2;
        this.f5976c = 2048;
        this.f5977d = 1088;
    }

    private int a(int i7) {
        if (this.f5978e == 5) {
            return 3;
        }
        if (i7 == 14) {
            return 2;
        }
        return (i7 == 4 || i7 == 9 || i7 == 14 || i7 == 16) ? 1 : 0;
    }

    public static b w(String str) {
        JSONObject jSONObject = new JSONObject(str);
        b bVar = new b();
        bVar.F((float) jSONObject.getDouble(f5971x));
        bVar.P(jSONObject.getDouble(f5972y));
        bVar.V(jSONObject.getInt(f5973z));
        bVar.J(jSONObject.getInt(A));
        bVar.L(jSONObject.getInt(B));
        bVar.R(jSONObject.getInt(C));
        bVar.G(jSONObject.getInt(D));
        bVar.D(jSONObject.getInt(E));
        bVar.W(jSONObject.getInt(F));
        bVar.z(jSONObject.getInt(G));
        bVar.y(jSONObject.get(H));
        bVar.K(jSONObject.getInt(I));
        bVar.O(jSONObject.getInt(J));
        bVar.E(jSONObject.getInt(K));
        bVar.T(jSONObject.getInt(L));
        bVar.I(jSONObject.getBoolean(M));
        bVar.H(jSONObject.getBoolean(N));
        bVar.A(jSONObject.getInt(P));
        bVar.U(jSONObject.getInt(O));
        bVar.N(jSONObject.getString(Q));
        bVar.Q(jSONObject.getInt(R));
        bVar.C(jSONObject.getInt(S));
        bVar.B(jSONObject.getInt(T));
        return bVar;
    }

    private void x(int i7, String str) {
        Log.e("CameraInfo", "cameraDesc[" + i7 + "]:" + str);
        this.f5984k = new int[i7];
        int i8 = 0;
        int i9 = 4;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f5984k[i10] = Integer.parseInt(str.substring(i8, i9));
            i8 += 4;
            i9 += 4;
            Log.i("CameraInfo", "cameraDesc[" + i10 + "]:" + this.f5984k[i10]);
            this.f5993t = a(this.f5984k[i10]);
        }
    }

    public void A(int i7) {
        this.f5992s = i7;
    }

    public void B(int i7) {
        this.f5996w = i7;
    }

    public void C(int i7) {
        this.f5995v = i7;
    }

    public void D(int i7) {
        this.f5981h = i7;
    }

    public void E(int i7) {
        this.f5987n = i7;
    }

    public void F(float f7) {
        this.f5974a = f7;
    }

    public void G(int i7) {
        this.f5980g = i7;
    }

    public void H(boolean z7) {
        this.f5991r = z7;
    }

    public void I(boolean z7) {
        this.f5989p = z7;
    }

    public void J(int i7) {
        this.f5977d = i7;
    }

    public void K(int i7) {
        this.f5985l = i7;
    }

    public void L(int i7) {
        this.f5978e = i7;
    }

    public void N(String str) {
        this.f5975b = str;
    }

    public void O(int i7) {
        this.f5986m = i7;
    }

    public void P(double d8) {
        this.f5990q = d8;
    }

    public void Q(int i7) {
        this.f5994u = i7;
    }

    public void R(int i7) {
        this.f5979f = i7;
    }

    public void T(int i7) {
        this.f5988o = i7;
    }

    public void U(int i7) {
        this.f5993t = i7;
    }

    public void V(int i7) {
        this.f5976c = i7;
    }

    public void W(int i7) {
        this.f5982i = i7;
    }

    public JSONObject X() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(f5971x, this.f5974a);
        jSONObject.put(f5972y, this.f5990q);
        jSONObject.put(f5973z, this.f5976c);
        jSONObject.put(A, this.f5977d);
        jSONObject.put(B, this.f5978e);
        jSONObject.put(C, this.f5979f);
        jSONObject.put(D, this.f5980g);
        jSONObject.put(E, this.f5981h);
        jSONObject.put(F, this.f5982i);
        jSONObject.put(G, this.f5983j);
        JSONArray jSONArray = new JSONArray();
        if (this.f5984k == null) {
            jSONObject.put(H, -1);
        } else {
            int i7 = 0;
            while (true) {
                int[] iArr = this.f5984k;
                if (i7 >= iArr.length) {
                    break;
                }
                jSONArray.put(i7, iArr[i7]);
                i7++;
            }
            jSONObject.put(H, jSONArray);
        }
        jSONObject.put(I, this.f5985l);
        jSONObject.put(J, this.f5986m);
        jSONObject.put(K, this.f5987n);
        jSONObject.put(L, this.f5988o);
        jSONObject.put(P, this.f5992s);
        jSONObject.put(M, this.f5989p);
        jSONObject.put(N, this.f5991r);
        jSONObject.put(O, this.f5993t);
        jSONObject.put(Q, this.f5975b);
        jSONObject.put(R, this.f5994u);
        jSONObject.put(S, this.f5995v);
        jSONObject.put(T, this.f5996w);
        return jSONObject;
    }

    public int b() {
        return this.f5992s;
    }

    public int c() {
        return this.f5996w;
    }

    public int d() {
        return this.f5995v;
    }

    public float e() {
        return this.f5974a;
    }

    public void f() {
    }

    public int g() {
        return this.f5977d;
    }

    public int h() {
        return this.f5978e;
    }

    public int i() {
        return this.f5986m;
    }

    public int j() {
        return this.f5994u;
    }

    public int k() {
        return this.f5988o;
    }

    public int l() {
        return this.f5976c;
    }

    public int m() {
        return this.f5982i;
    }

    public boolean n() {
        return this.f5989p;
    }

    public boolean o() {
        return (this.f5980g & 524288) != 0;
    }

    public boolean p() {
        return (this.f5980g & 2) != 0;
    }

    public boolean q() {
        return (this.f5980g & 32) != 0;
    }

    public boolean r() {
        return (this.f5980g & 128) != 0;
    }

    public boolean s() {
        return (this.f5980g & 262144) != 0;
    }

    public boolean t() {
        return (this.f5980g & 16) != 0;
    }

    public String toString() {
        return "CameraInfo{firmwareVersion=" + this.f5974a + ", protocolVersion=" + this.f5990q + ", width=" + this.f5976c + ", height=" + this.f5977d + ", platform=" + this.f5978e + ", resolution=" + this.f5979f + ", function=" + this.f5980g + ", descVersion=" + this.f5981h + ", wifiMode=" + this.f5982i + ", cameraNumber=" + this.f5983j + ", cameraDesc=" + Arrays.toString(this.f5984k) + ", norVersion=" + this.f5985l + ", protoVersion=" + this.f5986m + ", encVersion=" + this.f5987n + ", userDesc=" + this.f5988o + ", child=" + this.f5992s + ", isHaveDesc=" + this.f5989p + ", isHasSwitch=" + this.f5991r + ", isWide=" + this.f5993t + ", platformData=" + this.f5975b + ", region=" + this.f5994u + ", cur_csi=" + this.f5995v + ", codeModel=" + this.f5996w + '}';
    }

    public boolean u() {
        return (this.f5980g & 256) != 0;
    }

    public boolean v() {
        return (this.f5980g & 134217728) != 0;
    }

    public void y(Object obj) {
        if (obj == null || obj.equals(-1)) {
            this.f5984k = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(String.valueOf(obj));
            int length = jSONArray.length();
            this.f5984k = new int[length];
            for (int i7 = 0; i7 < length; i7++) {
                try {
                    this.f5984k[i7] = ((Integer) jSONArray.get(i7)).intValue();
                } catch (JSONException e8) {
                    e8.printStackTrace();
                }
            }
        } catch (JSONException e9) {
            e9.printStackTrace();
            this.f5984k = null;
        }
    }

    public void z(int i7) {
        this.f5983j = i7;
    }

    public b() {
        this.f5976c = 1280;
        this.f5977d = 720;
        this.f5984k = null;
    }

    public b(int i7, int i8, int i9) {
        this.f5984k = null;
        this.f5978e = i7;
        this.f5976c = i8;
        this.f5977d = i9;
        this.f5989p = false;
    }
}
