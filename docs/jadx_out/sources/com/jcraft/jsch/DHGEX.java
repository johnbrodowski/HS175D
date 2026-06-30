package com.jcraft.jsch;

import androidx.core.view.InputDeviceCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class DHGEX extends KeyExchange {
    private static final int SSH_MSG_KEX_DH_GEX_GROUP = 31;
    private static final int SSH_MSG_KEX_DH_GEX_INIT = 32;
    private static final int SSH_MSG_KEX_DH_GEX_REPLY = 33;
    private static final int SSH_MSG_KEX_DH_GEX_REQUEST = 34;
    static int min = 1024;
    static int preferred = 1024;
    byte[] I_C;
    byte[] I_S;
    byte[] V_C;
    byte[] V_S;
    private Buffer buf;
    DH dh;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f6727e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f6728g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte[] f6729p;
    private Packet packet;
    private int state;
    int max = 1024;
    protected String hash = "sha-1";

    protected int check2048(Class cls, int i7) throws Exception {
        DH dh = (DH) cls.newInstance();
        dh.init();
        byte[] bArr = new byte[InputDeviceCompat.SOURCE_KEYBOARD];
        bArr[1] = -35;
        bArr[256] = 115;
        dh.setP(bArr);
        dh.setG(new byte[]{2});
        try {
            dh.getE();
            return 2048;
        } catch (Exception unused) {
            return i7;
        }
    }

    @Override // com.jcraft.jsch.KeyExchange
    public int getState() {
        return this.state;
    }

    @Override // com.jcraft.jsch.KeyExchange
    public void init(Session session, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.session = session;
        this.V_S = bArr;
        this.V_C = bArr2;
        this.I_S = bArr3;
        this.I_C = bArr4;
        try {
            HASH hash = (HASH) Class.forName(session.getConfig(this.hash)).newInstance();
            this.sha = hash;
            hash.init();
        } catch (Exception e8) {
            System.err.println(e8);
        }
        this.buf = new Buffer();
        this.packet = new Packet(this.buf);
        Class<?> cls = Class.forName(session.getConfig("dh"));
        int iCheck2048 = check2048(cls, this.max);
        this.max = iCheck2048;
        preferred = iCheck2048;
        DH dh = (DH) cls.newInstance();
        this.dh = dh;
        dh.init();
        this.packet.reset();
        this.buf.putByte((byte) 34);
        this.buf.putInt(min);
        this.buf.putInt(preferred);
        this.buf.putInt(this.max);
        session.write(this.packet);
        if (JSch.getLogger().isEnabled(1)) {
            JSch.getLogger().log(1, "SSH_MSG_KEX_DH_GEX_REQUEST(" + min + "<" + preferred + "<" + this.max + ") sent");
            JSch.getLogger().log(1, "expecting SSH_MSG_KEX_DH_GEX_GROUP");
        }
        this.state = 31;
    }

    @Override // com.jcraft.jsch.KeyExchange
    public boolean next(Buffer buffer) throws Exception {
        int i7 = this.state;
        if (i7 == 31) {
            buffer.getInt();
            buffer.getByte();
            int i8 = buffer.getByte();
            if (i8 != 31) {
                System.err.println("type: must be SSH_MSG_KEX_DH_GEX_GROUP " + i8);
                return false;
            }
            this.f6729p = buffer.getMPInt();
            this.f6728g = buffer.getMPInt();
            this.dh.setP(this.f6729p);
            this.dh.setG(this.f6728g);
            this.f6727e = this.dh.getE();
            this.packet.reset();
            this.buf.putByte((byte) 32);
            this.buf.putMPInt(this.f6727e);
            this.session.write(this.packet);
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "SSH_MSG_KEX_DH_GEX_INIT sent");
                JSch.getLogger().log(1, "expecting SSH_MSG_KEX_DH_GEX_REPLY");
            }
            this.state = 33;
            return true;
        }
        if (i7 != 33) {
            return false;
        }
        buffer.getInt();
        buffer.getByte();
        int i9 = buffer.getByte();
        if (i9 != 33) {
            System.err.println("type: must be SSH_MSG_KEX_DH_GEX_REPLY " + i9);
            return false;
        }
        this.K_S = buffer.getString();
        byte[] mPInt = buffer.getMPInt();
        byte[] string = buffer.getString();
        this.dh.setF(mPInt);
        this.dh.checkRange();
        this.K = normalize(this.dh.getK());
        this.buf.reset();
        this.buf.putString(this.V_C);
        this.buf.putString(this.V_S);
        this.buf.putString(this.I_C);
        this.buf.putString(this.I_S);
        this.buf.putString(this.K_S);
        this.buf.putInt(min);
        this.buf.putInt(preferred);
        this.buf.putInt(this.max);
        this.buf.putMPInt(this.f6729p);
        this.buf.putMPInt(this.f6728g);
        this.buf.putMPInt(this.f6727e);
        this.buf.putMPInt(mPInt);
        this.buf.putMPInt(this.K);
        int length = this.buf.getLength();
        byte[] bArr = new byte[length];
        this.buf.getByte(bArr);
        this.sha.update(bArr, 0, length);
        this.H = this.sha.digest();
        byte[] bArr2 = this.K_S;
        int i10 = ((bArr2[0] << 24) & ViewCompat.MEASURED_STATE_MASK) | ((bArr2[1] << 16) & 16711680) | ((bArr2[2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr2[3] & 255);
        boolean zVerify = verify(Util.byte2str(bArr2, 4, i10), this.K_S, 4 + i10, string);
        this.state = 0;
        return zVerify;
    }
}
