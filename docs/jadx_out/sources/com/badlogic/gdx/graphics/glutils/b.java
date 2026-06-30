package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.glutils.ETC1;
import com.badlogic.gdx.utils.BufferUtils;
import f.f;
import f0.e0;
import f0.j;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.zip.GZIPInputStream;
import n.d;
import n.j;
import n.n;

/* JADX INFO: loaded from: classes.dex */
public class b implements n, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private m.a f686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f692g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f693h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f694i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ByteBuffer f699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f700o;

    public b(m.a aVar, boolean z7) {
        this.f686a = aVar;
        this.f700o = z7;
    }

    @Override // n.n
    public int a() {
        return this.f692g;
    }

    @Override // n.n
    public boolean b() {
        return true;
    }

    @Override // n.n
    public n.b c() {
        return n.b.Custom;
    }

    @Override // n.n
    public boolean d() {
        return this.f699n != null;
    }

    @Override // n.d
    public void e() {
        g(34067);
    }

    @Override // n.n
    public boolean f() {
        throw new j("This TextureData implementation does not return a Pixmap");
    }

    @Override // n.n
    public void g(int i7) {
        boolean z7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z8;
        if (this.f699n == null) {
            throw new j("Call prepare() before calling consumeCompressedData()");
        }
        IntBuffer intBufferD = BufferUtils.d(16);
        int i12 = this.f687b;
        int i13 = 1;
        if (i12 != 0 && this.f689d != 0) {
            z7 = false;
        } else {
            if (i12 + this.f689d != 0) {
                throw new j("either both or none of glType, glFormat must be zero");
            }
            z7 = true;
        }
        if (this.f693h > 0) {
            i9 = 3553;
            i8 = 2;
        } else {
            i8 = 1;
            i9 = 4660;
        }
        if (this.f694i > 0) {
            i8 = 3;
            i9 = 4660;
        }
        int i14 = this.f696k;
        if (i14 == 6) {
            if (i8 != 2) {
                throw new j("cube map needs 2D faces");
            }
            i9 = 34067;
        } else if (i14 != 1) {
            throw new j("numberOfFaces must be either 1 or 6");
        }
        if (this.f695j > 0) {
            if (i9 != 4660 && i9 != 3553) {
                throw new j("No API for 3D and cube arrays yet");
            }
            i8++;
            i9 = 4660;
        }
        if (i9 == 4660) {
            throw new j("Unsupported texture format (only 2D texture are supported in LibGdx for the time being)");
        }
        int i15 = 34069;
        if (i14 != 6 || i7 == 34067) {
            if (i14 != 6 || i7 != 34067) {
                if (i7 != i9 && (34069 > i7 || i7 > 34074 || i7 != 3553)) {
                    throw new j("Invalid target requested : 0x" + Integer.toHexString(i7) + ", expecting : 0x" + Integer.toHexString(i9));
                }
                i15 = i7;
            }
            i10 = -1;
        } else {
            if (34069 > i7 || i7 > 34074) {
                throw new j("You must specify either GL_TEXTURE_CUBE_MAP to bind all 6 faces of the cube or the requested face GL_TEXTURE_CUBE_MAP_POSITIVE_X and followings.");
            }
            i10 = i7 - 34069;
        }
        f.f7822f.C(3317, intBufferD);
        int i16 = intBufferD.get(0);
        int i17 = 4;
        if (i16 != 4) {
            f.f7822f.O(3317, 4);
        }
        int i18 = this.f690e;
        int i19 = this.f689d;
        int i20 = this.f698m;
        int i21 = 0;
        while (i21 < this.f697l) {
            int iMax = Math.max(i13, this.f692g >> i21);
            int iMax2 = Math.max(i13, this.f693h >> i21);
            Math.max(i13, this.f694i >> i21);
            this.f699n.position(i20);
            int i22 = this.f699n.getInt();
            int i23 = (i22 + 3) & (-4);
            i20 += i17;
            int i24 = 0;
            while (i24 < this.f696k) {
                this.f699n.position(i20);
                i20 += i23;
                if (i10 == -1 || i10 == i24) {
                    ByteBuffer byteBufferSlice = this.f699n.slice();
                    byteBufferSlice.limit(i23);
                    i11 = i10;
                    if (i8 != 1 && i8 == 2) {
                        int i25 = this.f695j;
                        if (i25 > 0) {
                            iMax2 = i25;
                        }
                        if (!z7) {
                            z8 = z7;
                            f.f7822f.G(i15 + i24, i21, i18, iMax, iMax2, 0, i19, this.f687b, byteBufferSlice);
                        } else if (i18 == ETC1.f675b) {
                            z8 = z7;
                            if (f.f7818b.h("GL_OES_compressed_ETC1_RGB8_texture")) {
                                f.f7822f.h(i15 + i24, i21, i18, iMax, iMax2, 0, i22, byteBufferSlice);
                            } else {
                                n.j jVarA = ETC1.a(new ETC1.a(iMax, iMax2, byteBufferSlice, 0), j.c.RGB888);
                                f.f7822f.G(i15 + i24, i21, jVarA.j(), jVarA.n(), jVarA.l(), 0, jVarA.i(), jVarA.k(), jVarA.m());
                                jVarA.dispose();
                            }
                        } else {
                            z8 = z7;
                            f.f7822f.h(i15 + i24, i21, i18, iMax, iMax2, 0, i22, byteBufferSlice);
                        }
                    }
                    i24++;
                    i10 = i11;
                    z7 = z8;
                } else {
                    i11 = i10;
                }
                z8 = z7;
                i24++;
                i10 = i11;
                z7 = z8;
            }
            i21++;
            z7 = z7;
            i13 = 1;
            i17 = 4;
        }
        if (i16 != i17) {
            f.f7822f.O(3317, i16);
        }
        if (i()) {
            f.f7822f.a(i15);
        }
        k();
    }

    @Override // n.n
    public int getHeight() {
        return this.f693h;
    }

    @Override // n.n
    public n.j h() {
        throw new f0.j("This TextureData implementation does not return a Pixmap");
    }

    @Override // n.n
    public boolean i() {
        return this.f700o;
    }

    @Override // n.n
    public j.c j() {
        throw new f0.j("This TextureData implementation directly handles texture formats.");
    }

    public void k() {
        ByteBuffer byteBuffer = this.f699n;
        if (byteBuffer != null) {
            BufferUtils.b(byteBuffer);
        }
        this.f699n = null;
    }

    @Override // n.n
    public void prepare() throws Throwable {
        DataInputStream dataInputStream;
        if (this.f699n != null) {
            throw new f0.j("Already prepared");
        }
        m.a aVar = this.f686a;
        if (aVar == null) {
            throw new f0.j("Need a file to load from");
        }
        if (aVar.g().endsWith(".zktx")) {
            byte[] bArr = new byte[10240];
            DataInputStream dataInputStream2 = null;
            try {
                try {
                    dataInputStream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(this.f686a.m())));
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.f699n = BufferUtils.e(dataInputStream.readInt());
                while (true) {
                    int i7 = dataInputStream.read(bArr);
                    if (i7 == -1) {
                        break;
                    } else {
                        this.f699n.put(bArr, 0, i7);
                    }
                }
                this.f699n.position(0);
                ByteBuffer byteBuffer = this.f699n;
                byteBuffer.limit(byteBuffer.capacity());
                e0.a(dataInputStream);
            } catch (Exception e9) {
                e = e9;
                dataInputStream2 = dataInputStream;
                throw new f0.j("Couldn't load zktx file '" + this.f686a + "'", e);
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                e0.a(dataInputStream2);
                throw th;
            }
        } else {
            this.f699n = ByteBuffer.wrap(this.f686a.n());
        }
        if (this.f699n.get() != -85) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 75) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 84) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 88) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 32) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 49) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 49) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != -69) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 13) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 10) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 26) {
            throw new f0.j("Invalid KTX Header");
        }
        if (this.f699n.get() != 10) {
            throw new f0.j("Invalid KTX Header");
        }
        int i8 = this.f699n.getInt();
        if (i8 != 67305985 && i8 != 16909060) {
            throw new f0.j("Invalid KTX Header");
        }
        if (i8 != 67305985) {
            ByteBuffer byteBuffer2 = this.f699n;
            ByteOrder byteOrderOrder = byteBuffer2.order();
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            if (byteOrderOrder == byteOrder) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer2.order(byteOrder);
        }
        this.f687b = this.f699n.getInt();
        this.f688c = this.f699n.getInt();
        this.f689d = this.f699n.getInt();
        this.f690e = this.f699n.getInt();
        this.f691f = this.f699n.getInt();
        this.f692g = this.f699n.getInt();
        this.f693h = this.f699n.getInt();
        this.f694i = this.f699n.getInt();
        this.f695j = this.f699n.getInt();
        this.f696k = this.f699n.getInt();
        int i9 = this.f699n.getInt();
        this.f697l = i9;
        if (i9 == 0) {
            this.f697l = 1;
            this.f700o = true;
        }
        this.f698m = this.f699n.position() + this.f699n.getInt();
        if (this.f699n.isDirect()) {
            return;
        }
        int i10 = this.f698m;
        for (int i11 = 0; i11 < this.f697l; i11++) {
            i10 += (((this.f699n.getInt(i10) + 3) & (-4)) * this.f696k) + 4;
        }
        this.f699n.limit(i10);
        this.f699n.position(0);
        ByteBuffer byteBufferE = BufferUtils.e(i10);
        byteBufferE.order(this.f699n.order());
        byteBufferE.put(this.f699n);
        this.f699n = byteBufferE;
    }
}
