package com.jcraft.jsch;

import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
class ChannelSession extends Channel {
    private static byte[] _session = Util.str2byte("session");
    protected boolean agent_forwarding = false;
    protected boolean xforwading = false;
    protected Hashtable env = null;
    protected boolean pty = false;
    protected String ttype = "vt100";
    protected int tcol = 80;
    protected int trow = 24;
    protected int twp = 640;
    protected int thp = 480;
    protected byte[] terminal_mode = null;

    ChannelSession() {
        this.type = _session;
        this.io = new IO();
    }

    private Hashtable getEnv() {
        if (this.env == null) {
            this.env = new Hashtable();
        }
        return this.env;
    }

    private byte[] toByteArray(Object obj) {
        return obj instanceof String ? Util.str2byte((String) obj) : (byte[]) obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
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
            com.jcraft.jsch.Buffer r0 = new com.jcraft.jsch.Buffer
            int r1 = r6.rmpsize
            r0.<init>(r1)
            com.jcraft.jsch.Packet r1 = new com.jcraft.jsch.Packet
            r1.<init>(r0)
        Lc:
            boolean r2 = r6.isConnected()     // Catch: java.lang.Exception -> L53
            if (r2 == 0) goto L53
            java.lang.Thread r2 = r6.thread     // Catch: java.lang.Exception -> L53
            if (r2 == 0) goto L53
            com.jcraft.jsch.IO r2 = r6.io     // Catch: java.lang.Exception -> L53
            if (r2 == 0) goto L53
            java.io.InputStream r2 = r2.in     // Catch: java.lang.Exception -> L53
            if (r2 == 0) goto L53
            byte[] r3 = r0.buffer     // Catch: java.lang.Exception -> L53
            int r4 = r3.length     // Catch: java.lang.Exception -> L53
            int r4 = r4 + (-142)
            r5 = 14
            int r2 = r2.read(r3, r5, r4)     // Catch: java.lang.Exception -> L53
            if (r2 != 0) goto L2c
            goto Lc
        L2c:
            r3 = -1
            if (r2 != r3) goto L33
            r6.eof()     // Catch: java.lang.Exception -> L53
            goto L53
        L33:
            boolean r3 = r6.close     // Catch: java.lang.Exception -> L53
            if (r3 == 0) goto L38
            goto L53
        L38:
            r1.reset()     // Catch: java.lang.Exception -> L53
            r3 = 94
            r0.putByte(r3)     // Catch: java.lang.Exception -> L53
            int r3 = r6.recipient     // Catch: java.lang.Exception -> L53
            r0.putInt(r3)     // Catch: java.lang.Exception -> L53
            r0.putInt(r2)     // Catch: java.lang.Exception -> L53
            r0.skip(r2)     // Catch: java.lang.Exception -> L53
            com.jcraft.jsch.Session r3 = r6.getSession()     // Catch: java.lang.Exception -> L53
            r3.write(r1, r6, r2)     // Catch: java.lang.Exception -> L53
            goto Lc
        L53:
            java.lang.Thread r0 = r6.thread
            if (r0 == 0) goto L60
            monitor-enter(r0)
            r0.notifyAll()     // Catch: java.lang.Throwable -> L5d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5d
            goto L60
        L5d:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5d
            throw r1
        L60:
            r0 = 0
            r6.thread = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSession.run():void");
    }

    protected void sendRequests() throws Exception {
        Session session = getSession();
        if (this.agent_forwarding) {
            new RequestAgentForwarding().request(session, this);
        }
        if (this.xforwading) {
            new RequestX11().request(session, this);
        }
        if (this.pty) {
            RequestPtyReq requestPtyReq = new RequestPtyReq();
            requestPtyReq.setTType(this.ttype);
            requestPtyReq.setTSize(this.tcol, this.trow, this.twp, this.thp);
            byte[] bArr = this.terminal_mode;
            if (bArr != null) {
                requestPtyReq.setTerminalMode(bArr);
            }
            requestPtyReq.request(session, this);
        }
        Hashtable hashtable = this.env;
        if (hashtable != null) {
            Enumeration enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                Object objNextElement = enumerationKeys.nextElement();
                Object obj = this.env.get(objNextElement);
                RequestEnv requestEnv = new RequestEnv();
                requestEnv.setEnv(toByteArray(objNextElement), toByteArray(obj));
                requestEnv.request(session, this);
            }
        }
    }

    public void setAgentForwarding(boolean z7) {
        this.agent_forwarding = z7;
    }

    public void setEnv(Hashtable hashtable) {
        synchronized (this) {
            this.env = hashtable;
        }
    }

    public void setPty(boolean z7) {
        this.pty = z7;
    }

    public void setPtySize(int i7, int i8, int i9, int i10) {
        setPtyType(this.ttype, i7, i8, i9, i10);
        if (this.pty && isConnected()) {
            try {
                RequestWindowChange requestWindowChange = new RequestWindowChange();
                requestWindowChange.setSize(i7, i8, i9, i10);
                requestWindowChange.request(getSession(), this);
            } catch (Exception unused) {
            }
        }
    }

    public void setPtyType(String str) {
        setPtyType(str, 80, 24, 640, 480);
    }

    public void setTerminalMode(byte[] bArr) {
        this.terminal_mode = bArr;
    }

    @Override // com.jcraft.jsch.Channel
    public void setXForwarding(boolean z7) {
        this.xforwading = z7;
    }

    public void setPtyType(String str, int i7, int i8, int i9, int i10) {
        this.ttype = str;
        this.tcol = i7;
        this.trow = i8;
        this.twp = i9;
        this.thp = i10;
    }

    public void setEnv(String str, String str2) {
        setEnv(Util.str2byte(str), Util.str2byte(str2));
    }

    public void setEnv(byte[] bArr, byte[] bArr2) {
        synchronized (this) {
            getEnv().put(bArr, bArr2);
        }
    }
}
