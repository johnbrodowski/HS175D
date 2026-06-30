package com.jcraft.jsch;

import androidx.core.view.MotionEventCompat;
import java.io.IOException;
import java.net.Socket;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
class ChannelX11 extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private static final int TIMEOUT = 10000;
    static byte[] cookie = null;
    private static byte[] cookie_hex = null;
    private static String host = "127.0.0.1";
    private static int port = 6000;
    private static Hashtable faked_cookie_pool = new Hashtable();
    private static Hashtable faked_cookie_hex_pool = new Hashtable();
    private static byte[] table = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    private boolean init = true;
    private Socket socket = null;
    private byte[] cache = new byte[0];

    ChannelX11() {
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
        this.type = Util.str2byte("x11");
        this.connected = true;
    }

    private byte[] addCache(byte[] bArr, int i7, int i8) {
        byte[] bArr2 = this.cache;
        byte[] bArr3 = new byte[bArr2.length + i8];
        System.arraycopy(bArr, i7, bArr3, bArr2.length, i8);
        byte[] bArr4 = this.cache;
        if (bArr4.length > 0) {
            System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
        }
        this.cache = bArr3;
        return bArr3;
    }

    private static boolean equals(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 < bArr.length; i7++) {
            if (bArr[i7] != bArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    static byte[] getFakedCookie(Session session) {
        byte[] bArr;
        int i7;
        synchronized (faked_cookie_hex_pool) {
            try {
                bArr = (byte[]) faked_cookie_hex_pool.get(session);
                if (bArr == null) {
                    Random random = Session.random;
                    byte[] bArr2 = new byte[16];
                    synchronized (random) {
                        random.fill(bArr2, 0, 16);
                    }
                    faked_cookie_pool.put(session, bArr2);
                    bArr = new byte[32];
                    for (i7 = 0; i7 < 16; i7++) {
                        int i8 = i7 * 2;
                        byte[] bArr3 = table;
                        bArr[i8] = bArr3[(bArr2[i7] >>> 4) & 15];
                        bArr[i8 + 1] = bArr3[bArr2[i7] & 15];
                    }
                    faked_cookie_hex_pool.put(session, bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArr;
    }

    static void removeFakedCookie(Session session) {
        synchronized (faked_cookie_hex_pool) {
            faked_cookie_hex_pool.remove(session);
            faked_cookie_pool.remove(session);
        }
    }

    static int revtable(byte b8) {
        int i7 = 0;
        while (true) {
            byte[] bArr = table;
            if (i7 >= bArr.length) {
                return 0;
            }
            if (bArr[i7] == b8) {
                return i7;
            }
            i7++;
        }
    }

    static void setCookie(String str) {
        cookie_hex = Util.str2byte(str);
        cookie = new byte[16];
        for (int i7 = 0; i7 < 16; i7++) {
            int i8 = i7 * 2;
            cookie[i7] = (byte) (((revtable(cookie_hex[i8]) << 4) & 240) | (revtable(cookie_hex[i8 + 1]) & 15));
        }
    }

    static void setHost(String str) {
        host = str;
    }

    static void setPort(int i7) {
        port = i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
    
        eof();
     */
    @Override // com.jcraft.jsch.Channel, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r6 = this;
            r0 = 1
            java.lang.String r1 = com.jcraft.jsch.ChannelX11.host     // Catch: java.lang.Exception -> L81
            int r2 = com.jcraft.jsch.ChannelX11.port     // Catch: java.lang.Exception -> L81
            r3 = 10000(0x2710, float:1.4013E-41)
            java.net.Socket r1 = com.jcraft.jsch.Util.createSocket(r1, r2, r3)     // Catch: java.lang.Exception -> L81
            r6.socket = r1     // Catch: java.lang.Exception -> L81
            r1.setTcpNoDelay(r0)     // Catch: java.lang.Exception -> L81
            com.jcraft.jsch.IO r1 = new com.jcraft.jsch.IO     // Catch: java.lang.Exception -> L81
            r1.<init>()     // Catch: java.lang.Exception -> L81
            r6.io = r1     // Catch: java.lang.Exception -> L81
            java.net.Socket r2 = r6.socket     // Catch: java.lang.Exception -> L81
            java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Exception -> L81
            r1.setInputStream(r2)     // Catch: java.lang.Exception -> L81
            com.jcraft.jsch.IO r1 = r6.io     // Catch: java.lang.Exception -> L81
            java.net.Socket r2 = r6.socket     // Catch: java.lang.Exception -> L81
            java.io.OutputStream r2 = r2.getOutputStream()     // Catch: java.lang.Exception -> L81
            r1.setOutputStream(r2)     // Catch: java.lang.Exception -> L81
            r6.sendOpenConfirmation()     // Catch: java.lang.Exception -> L81
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r6.thread = r0
            com.jcraft.jsch.Buffer r0 = new com.jcraft.jsch.Buffer
            int r1 = r6.rmpsize
            r0.<init>(r1)
            com.jcraft.jsch.Packet r1 = new com.jcraft.jsch.Packet
            r1.<init>(r0)
        L40:
            java.lang.Thread r2 = r6.thread     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L7d
            com.jcraft.jsch.IO r2 = r6.io     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L7d
            java.io.InputStream r2 = r2.in     // Catch: java.lang.Exception -> L7d
            if (r2 == 0) goto L7d
            byte[] r3 = r0.buffer     // Catch: java.lang.Exception -> L7d
            int r4 = r3.length     // Catch: java.lang.Exception -> L7d
            int r4 = r4 + (-142)
            r5 = 14
            int r2 = r2.read(r3, r5, r4)     // Catch: java.lang.Exception -> L7d
            if (r2 > 0) goto L5d
            r6.eof()     // Catch: java.lang.Exception -> L7d
            goto L7d
        L5d:
            boolean r3 = r6.close     // Catch: java.lang.Exception -> L7d
            if (r3 == 0) goto L62
            goto L7d
        L62:
            r1.reset()     // Catch: java.lang.Exception -> L7d
            r3 = 94
            r0.putByte(r3)     // Catch: java.lang.Exception -> L7d
            int r3 = r6.recipient     // Catch: java.lang.Exception -> L7d
            r0.putInt(r3)     // Catch: java.lang.Exception -> L7d
            r0.putInt(r2)     // Catch: java.lang.Exception -> L7d
            r0.skip(r2)     // Catch: java.lang.Exception -> L7d
            com.jcraft.jsch.Session r3 = r6.getSession()     // Catch: java.lang.Exception -> L7d
            r3.write(r1, r6, r2)     // Catch: java.lang.Exception -> L7d
            goto L40
        L7d:
            r6.disconnect()
            return
        L81:
            r6.sendOpenFailure(r0)
            r6.close = r0
            r6.disconnect()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelX11.run():void");
    }

    @Override // com.jcraft.jsch.Channel
    void write(byte[] bArr, int i7, int i8) throws IOException {
        byte[] bArr2;
        if (!this.init) {
            this.io.put(bArr, i7, i8);
            return;
        }
        try {
            Session session = getSession();
            byte[] bArrAddCache = addCache(bArr, i7, i8);
            int length = bArrAddCache.length;
            if (length < 9) {
                return;
            }
            int i9 = ((bArrAddCache[6] & 255) * 256) + (bArrAddCache[7] & 255);
            int i10 = ((bArrAddCache[8] & 255) * 256) + (bArrAddCache[9] & 255);
            byte b8 = bArrAddCache[0];
            if ((b8 & 255) != 66 && (b8 & 255) == 108) {
                i9 = ((i9 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((i9 >>> 8) & 255);
                i10 = ((i10 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | ((i10 >>> 8) & 255);
            }
            int i11 = (-i9) & 3;
            if (length < i9 + 12 + i11 + i10) {
                return;
            }
            byte[] bArr3 = new byte[i10];
            int i12 = 12 + i9 + i11;
            System.arraycopy(bArrAddCache, i12, bArr3, 0, i10);
            synchronized (faked_cookie_pool) {
                bArr2 = (byte[]) faked_cookie_pool.get(session);
            }
            if (equals(bArr3, bArr2)) {
                byte[] bArr4 = cookie;
                if (bArr4 != null) {
                    System.arraycopy(bArr4, 0, bArrAddCache, i12, i10);
                }
            } else {
                this.thread = null;
                eof();
                this.io.close();
                disconnect();
            }
            this.init = false;
            this.io.put(bArrAddCache, 0, length);
            this.cache = null;
        } catch (JSchException e8) {
            throw new IOException(e8.toString());
        }
    }
}
