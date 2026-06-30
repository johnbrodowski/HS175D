package m4;

import android.location.Location;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    public static class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8984c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8985d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f8986e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final byte[] f8987f = new byte[362];

        public String toString() {
            return "Authentication{authType=" + this.f8982a + ", authDataPage=" + this.f8983b + ", authLastPageIndex=" + this.f8984c + ", authLength=" + this.f8985d + ", authTimestamp=" + this.f8986e + ", authData='" + Arrays.toString(this.f8987f) + "'}";
        }
    }

    public static class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final byte[] f8990c = new byte[20];

        public String toString() {
            return "BasicId{idType=" + this.f8988a + ", uaType=" + this.f8989b + ", uasId='" + Arrays.toString(this.f8990c) + "'}";
        }
    }

    /* JADX INFO: renamed from: m4.c$c, reason: collision with other inner class name */
    public static class C0089c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f8991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f8992b;

        public String toString() {
            return "Header{type=" + this.f8991a + ", version=" + this.f8992b + '}';
        }
    }

    public static class d implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8996d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f8997e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f8998f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f8999g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9000h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f9001i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9002j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f9003k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f9004l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f9005m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f9006n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f9007o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f9008p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f9009q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f9010r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        float f9011s;

        static double a(int i7) {
            return (((double) i7) / 2.0d) - 1000.0d;
        }

        static double b(int i7, int i8) {
            return i8 == 0 ? i7 : i7 + SubsamplingScaleImageView.ORIENTATION_180;
        }

        static double c(int i7, int i8) {
            return i8 == 0 ? ((double) i7) * 0.25d : (((double) i7) * 0.75d) + 63.75d;
        }

        double d() {
            return a(this.f9003k);
        }

        double e() {
            return a(this.f9002j);
        }

        double f() {
            return b(this.f8997e, this.f8995c);
        }

        double g() {
            return a(this.f9004l);
        }

        double h() {
            return ((double) this.f9000h) * 1.0E-7d;
        }

        double i() {
            return ((double) this.f9001i) * 1.0E-7d;
        }

        double j() {
            return c(this.f8998f, this.f8996d);
        }

        double k() {
            return ((double) this.f8999g) * 0.5d;
        }

        double l() {
            return ((double) this.f9010r) * 0.1d;
        }

        public String toString() {
            return "Location{status=" + this.f8993a + ", heightType=" + this.f8994b + ", EWDirection=" + this.f8995c + ", speedMult=" + this.f8996d + ", direction=" + this.f8997e + ", speedHori=" + this.f8998f + ", speedVert=" + this.f8999g + ", droneLat=" + this.f9000h + ", droneLon=" + this.f9001i + ", altitudePressure=" + this.f9002j + ", altitudeGeodetic=" + this.f9003k + ", height=" + this.f9004l + ", horizontalAccuracy=" + this.f9005m + ", verticalAccuracy=" + this.f9006n + ", baroAccuracy=" + this.f9007o + ", speedAccuracy=" + this.f9008p + ", timestamp=" + this.f9009q + ", timeAccuracy=" + this.f9010r + ", distance=" + this.f9011s + '}';
        }
    }

    public static class e implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f9012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f9013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0089c f9014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h f9015d;

        e(C0089c c0089c, h hVar, long j7, int i7) {
            this.f9012a = i7;
            this.f9014c = c0089c;
            this.f9015d = hVar;
            this.f9013b = j7;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            k kVar = this.f9014c.f8991a;
            k kVar2 = k.AUTH;
            if (kVar != kVar2 || eVar.f9014c.f8991a != kVar2) {
                return kVar.compareTo(eVar.f9014c.f8991a);
            }
            return ((a) this.f9015d).f8983b - ((a) eVar.f9015d).f8983b;
        }
    }

    public static class f implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final byte[] f9018c = new byte[225];

        public String toString() {
            return "MessagePack{messageSize=" + this.f9016a + ", messagesInPack=" + this.f9017b + ", messages='" + Arrays.toString(this.f9018c) + "'}";
        }
    }

    public static class g implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9019a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte[] f9020b = new byte[20];

        public String toString() {
            return "OperatorID{operatorIdType=" + this.f9019a + ", operatorId='" + Arrays.toString(this.f9020b) + "'}";
        }
    }

    public interface h {
    }

    public static class i implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final byte[] f9022b = new byte[23];

        public String toString() {
            return "SelfID{descriptionType=" + this.f9021a + ", operationDescription='" + Arrays.toString(this.f9022b) + "'}";
        }
    }

    public static class j implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f9028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9030h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f9031i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f9032j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f9033k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f9034l;

        static double a(int i7) {
            return (((double) i7) / 2.0d) - 1000.0d;
        }

        double b() {
            return a(this.f9029g);
        }

        double c() {
            return a(this.f9030h);
        }

        int d() {
            return this.f9028f * 10;
        }

        double e() {
            return ((double) this.f9025c) * 1.0E-7d;
        }

        double f() {
            return ((double) this.f9026d) * 1.0E-7d;
        }

        double g() {
            return a(this.f9033k);
        }

        public String toString() {
            return "PilotLocation{operatorLocationType=" + this.f9023a + ", classificationType=" + this.f9024b + ", operatorLatitude=" + this.f9025c + ", operatorLongitude=" + this.f9026d + ", areaCount=" + this.f9027e + ", areaRadius=" + this.f9028f + ", areaCeiling=" + this.f9029g + ", areaFloor=" + this.f9030h + ", category=" + this.f9031i + ", class=" + this.f9032j + ", operatorAltitudeGeo=" + this.f9033k + ", systemTimestamp=" + this.f9034l + '}';
        }
    }

    public enum k {
        BASIC_ID(0),
        LOCATION(1),
        AUTH(2),
        SELFID(3),
        SYSTEM(4),
        OPERATOR_ID(5),
        MESSAGE_PACK(15);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9043a;

        k(int i7) {
            this.f9043a = i7;
        }

        public static k b(int i7) {
            k kVar = BASIC_ID;
            if (i7 == kVar.f9043a) {
                return kVar;
            }
            k kVar2 = LOCATION;
            if (i7 == kVar2.f9043a) {
                return kVar2;
            }
            k kVar3 = AUTH;
            if (i7 == kVar3.f9043a) {
                return kVar3;
            }
            k kVar4 = SELFID;
            if (i7 == kVar4.f9043a) {
                return kVar4;
            }
            k kVar5 = SYSTEM;
            if (i7 == kVar5.f9043a) {
                return kVar5;
            }
            k kVar6 = OPERATOR_ID;
            if (i7 == kVar6.f9043a) {
                return kVar6;
            }
            k kVar7 = MESSAGE_PACK;
            if (i7 == kVar7.f9043a) {
                return kVar7;
            }
            return null;
        }
    }

    private static a a(ByteBuffer byteBuffer) {
        int i7;
        a aVar = new a();
        byte b8 = byteBuffer.get();
        aVar.f8982a = (b8 & 240) >> 4;
        int i8 = b8 & 15;
        aVar.f8983b = i8;
        int i9 = 17;
        if (i8 == 0) {
            aVar.f8984c = byteBuffer.get() & 255;
            aVar.f8985d = byteBuffer.get() & 255;
            aVar.f8986e = ((long) byteBuffer.getInt()) & 4294967295L;
            int i10 = aVar.f8984c;
            int i11 = (i10 * 23) + 17;
            i7 = 0;
            if (i10 >= 16 || aVar.f8985d > i11) {
                aVar.f8984c = 0;
                aVar.f8985d = 0;
                aVar.f8986e = 0L;
            } else {
                aVar.f8985d = i11;
            }
        } else {
            i7 = ((i8 - 1) * 23) + 17;
            i9 = 23;
        }
        int i12 = aVar.f8983b;
        if (i12 >= 0 && i12 < 16) {
            for (int i13 = i7; i13 < i7 + i9; i13++) {
                aVar.f8987f[i13] = byteBuffer.get();
            }
        }
        return aVar;
    }

    private static b b(ByteBuffer byteBuffer) {
        b bVar = new b();
        byte b8 = byteBuffer.get();
        bVar.f8988a = (b8 & 240) >> 4;
        bVar.f8989b = b8 & 15;
        byteBuffer.get(bVar.f8990c, 0, 20);
        return bVar;
    }

    public static e c(byte[] bArr, long j7, o4.a aVar, Location location) {
        return e(bArr, j7, aVar, location, bArr[0] & 255);
    }

    private static d d(ByteBuffer byteBuffer, Location location) {
        d dVar = new d();
        byte b8 = byteBuffer.get();
        dVar.f8993a = (b8 & 240) >> 4;
        dVar.f8994b = (b8 & 4) >> 2;
        dVar.f8995c = (b8 & 2) >> 1;
        dVar.f8996d = b8 & 1;
        dVar.f8997e = byteBuffer.get() & 255;
        dVar.f8998f = byteBuffer.get() & 255;
        dVar.f8999g = byteBuffer.get();
        dVar.f9000h = byteBuffer.getInt();
        dVar.f9001i = byteBuffer.getInt();
        dVar.f9002j = byteBuffer.getShort() & 65535;
        dVar.f9003k = byteBuffer.getShort() & 65535;
        dVar.f9004l = byteBuffer.getShort() & 65535;
        byte b9 = byteBuffer.get();
        dVar.f9005m = b9 & 15;
        dVar.f9006n = (b9 & 240) >> 4;
        byte b10 = byteBuffer.get();
        dVar.f9007o = (b10 & 240) >> 4;
        dVar.f9008p = b10 & 15;
        dVar.f9009q = byteBuffer.getShort() & 65535;
        dVar.f9010r = byteBuffer.get() & 15;
        if (dVar.f9000h != 0 && dVar.f9001i != 0) {
            Location location2 = new Location("");
            location2.setLatitude(dVar.h());
            location2.setLongitude(dVar.i());
            if (location != null) {
                dVar.f9011s = location.distanceTo(location2);
            }
        }
        return dVar;
    }

    public static e e(byte[] bArr, long j7, o4.a aVar, Location location, int i7) {
        h hVarB;
        h hVar;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, 25);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        C0089c c0089c = new C0089c();
        byte b8 = byteBufferWrap.get();
        int i8 = (b8 & 240) >> 4;
        k kVarB = k.b(i8);
        c0089c.f8991a = kVarB;
        if (kVarB == null) {
            System.out.println("Header type unknown");
            return null;
        }
        c0089c.f8992b = b8 & 15;
        switch (kVarB) {
            case BASIC_ID:
                hVarB = b(byteBufferWrap);
                hVar = hVarB;
                break;
            case LOCATION:
                hVarB = d(byteBufferWrap, location);
                hVar = hVarB;
                break;
            case AUTH:
                hVarB = a(byteBufferWrap);
                hVar = hVarB;
                break;
            case SELFID:
                hVarB = h(byteBufferWrap);
                hVar = hVarB;
                break;
            case SYSTEM:
                hVarB = i(byteBufferWrap);
                hVar = hVarB;
                break;
            case OPERATOR_ID:
                hVarB = g(byteBufferWrap);
                hVar = hVarB;
                break;
            case MESSAGE_PACK:
                hVarB = f(bArr, 0);
                hVar = hVarB;
                break;
            default:
                System.out.println("Received unhandled message type: id=" + i8);
                hVar = null;
                break;
        }
        e eVar = new e(c0089c, hVar, j7, i7);
        aVar.b(eVar.f9014c.f8992b);
        if (c0089c.f8991a != k.MESSAGE_PACK) {
            aVar.a(eVar);
        }
        return eVar;
    }

    private static f f(byte[] bArr, int i7) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i7 + 1, 2);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        f fVar = new f();
        fVar.f9016a = byteBufferWrap.get() & 255;
        int i8 = byteBufferWrap.get() & 255;
        fVar.f9017b = i8;
        int i9 = fVar.f9016a;
        if (i9 != 25 || i8 <= 0 || i8 > 9) {
            return null;
        }
        int i10 = i7 + 3;
        if (bArr.length < (i9 * i8) + i10) {
            return null;
        }
        ByteBuffer.wrap(bArr, i10, i9 * i8).get(fVar.f9018c, 0, fVar.f9016a * fVar.f9017b);
        return fVar;
    }

    private static g g(ByteBuffer byteBuffer) {
        g gVar = new g();
        gVar.f9019a = byteBuffer.get() & 255;
        byteBuffer.get(gVar.f9020b, 0, 20);
        return gVar;
    }

    private static i h(ByteBuffer byteBuffer) {
        i iVar = new i();
        iVar.f9021a = byteBuffer.get() & 255;
        byteBuffer.get(iVar.f9022b, 0, 23);
        return iVar;
    }

    private static j i(ByteBuffer byteBuffer) {
        j jVar = new j();
        byte b8 = byteBuffer.get();
        jVar.f9023a = b8 & 3;
        jVar.f9024b = (b8 & 28) >> 2;
        jVar.f9025c = byteBuffer.getInt();
        jVar.f9026d = byteBuffer.getInt();
        jVar.f9027e = byteBuffer.getShort() & 65535;
        jVar.f9028f = byteBuffer.get() & 255;
        jVar.f9029g = byteBuffer.getShort() & 65535;
        jVar.f9030h = byteBuffer.getShort() & 65535;
        byte b9 = byteBuffer.get();
        jVar.f9031i = (b9 & 240) >> 4;
        jVar.f9032j = b9 & 15;
        jVar.f9033k = byteBuffer.getShort() & 65535;
        jVar.f9034l = ((long) byteBuffer.getInt()) & 4294967295L;
        return jVar;
    }
}
