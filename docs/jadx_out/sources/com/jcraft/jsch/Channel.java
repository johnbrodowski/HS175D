package com.jcraft.jsch;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public abstract class Channel implements Runnable {
    static final int SSH_MSG_CHANNEL_OPEN_CONFIRMATION = 91;
    static final int SSH_MSG_CHANNEL_OPEN_FAILURE = 92;
    static final int SSH_MSG_CHANNEL_WINDOW_ADJUST = 93;
    static final int SSH_OPEN_ADMINISTRATIVELY_PROHIBITED = 1;
    static final int SSH_OPEN_CONNECT_FAILED = 2;
    static final int SSH_OPEN_RESOURCE_SHORTAGE = 4;
    static final int SSH_OPEN_UNKNOWN_CHANNEL_TYPE = 3;
    static int index;
    private static Vector pool = new Vector();
    int id;
    private Session session;
    volatile int recipient = -1;
    protected byte[] type = Util.str2byte("foo");
    volatile int lwsize_max = 1048576;
    volatile int lwsize = this.lwsize_max;
    volatile int lmpsize = 16384;
    volatile long rwsize = 0;
    volatile int rmpsize = 0;
    IO io = null;
    Thread thread = null;
    volatile boolean eof_local = false;
    volatile boolean eof_remote = false;
    volatile boolean close = false;
    volatile boolean connected = false;
    volatile boolean open_confirmation = false;
    volatile int exitstatus = -1;
    volatile int reply = 0;
    volatile int connectTimeout = 0;
    int notifyme = 0;

    Channel() {
        synchronized (pool) {
            int i7 = index;
            index = i7 + 1;
            this.id = i7;
            pool.addElement(this);
        }
    }

    static void del(Channel channel) {
        synchronized (pool) {
            pool.removeElement(channel);
        }
    }

    static void disconnect(Session session) {
        Channel[] channelArr;
        int i7;
        int i8;
        synchronized (pool) {
            channelArr = new Channel[pool.size()];
            i8 = 0;
            for (int i9 = 0; i9 < pool.size(); i9++) {
                try {
                    Channel channel = (Channel) pool.elementAt(i9);
                    if (channel.session == session) {
                        int i10 = i8 + 1;
                        try {
                            channelArr[i8] = channel;
                        } catch (Exception unused) {
                        }
                        i8 = i10;
                    }
                } catch (Exception unused2) {
                }
            }
        }
        for (i7 = 0; i7 < i8; i7++) {
            channelArr[i7].disconnect();
        }
    }

    static Channel getChannel(String str) {
        if (str.equals("session")) {
            return new ChannelSession();
        }
        if (str.equals("shell")) {
            return new ChannelShell();
        }
        if (str.equals("exec")) {
            return new ChannelExec();
        }
        if (str.equals("x11")) {
            return new ChannelX11();
        }
        if (str.equals("auth-agent@openssh.com")) {
            return new ChannelAgentForwarding();
        }
        if (str.equals("direct-tcpip")) {
            return new ChannelDirectTCPIP();
        }
        if (str.equals("forwarded-tcpip")) {
            return new ChannelForwardedTCPIP();
        }
        if (str.equals("sftp")) {
            return new ChannelSftp();
        }
        if (str.equals("subsystem")) {
            return new ChannelSubsystem();
        }
        return null;
    }

    synchronized void addRemoteWindowSize(long j7) {
        this.rwsize += j7;
        if (this.notifyme > 0) {
            notifyAll();
        }
    }

    void close() {
        if (this.close) {
            return;
        }
        this.close = true;
        this.eof_remote = true;
        this.eof_local = true;
        int recipient = getRecipient();
        if (recipient == -1) {
            return;
        }
        try {
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            packet.reset();
            buffer.putByte((byte) 97);
            buffer.putInt(recipient);
            synchronized (this) {
                getSession().write(packet);
            }
        } catch (Exception unused) {
        }
    }

    public void connect() throws JSchException {
        connect(0);
    }

    void eof() {
        if (this.eof_local) {
            return;
        }
        this.eof_local = true;
        int recipient = getRecipient();
        if (recipient == -1) {
            return;
        }
        try {
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            packet.reset();
            buffer.putByte((byte) 96);
            buffer.putInt(recipient);
            synchronized (this) {
                try {
                    if (!this.close) {
                        getSession().write(packet);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    void eof_remote() {
        this.eof_remote = true;
        try {
            this.io.out_close();
        } catch (NullPointerException unused) {
        }
    }

    protected Packet genChannelOpenPacket() {
        Buffer buffer = new Buffer(100);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 90);
        buffer.putString(this.type);
        buffer.putInt(this.id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        return packet;
    }

    void getData(Buffer buffer) {
        setRecipient(buffer.getInt());
        setRemoteWindowSize(buffer.getUInt());
        setRemotePacketSize(buffer.getInt());
    }

    public int getExitStatus() {
        return this.exitstatus;
    }

    public InputStream getExtInputStream() throws IOException {
        int i7;
        try {
            i7 = Integer.parseInt(getSession().getConfig("max_input_buffer_size"));
        } catch (Exception unused) {
            i7 = 32768;
        }
        MyPipedInputStream myPipedInputStream = new MyPipedInputStream(this, 32768, i7);
        this.io.setExtOutputStream(new PassiveOutputStream(myPipedInputStream, 32768 < i7), false);
        return myPipedInputStream;
    }

    public int getId() {
        return this.id;
    }

    public InputStream getInputStream() throws IOException {
        int i7;
        try {
            i7 = Integer.parseInt(getSession().getConfig("max_input_buffer_size"));
        } catch (Exception unused) {
            i7 = 32768;
        }
        MyPipedInputStream myPipedInputStream = new MyPipedInputStream(this, 32768, i7);
        this.io.setOutputStream(new PassiveOutputStream(myPipedInputStream, 32768 < i7), false);
        return myPipedInputStream;
    }

    public OutputStream getOutputStream() throws IOException {
        return new OutputStream() { // from class: com.jcraft.jsch.Channel.1
            private int dataLen = 0;
            private Buffer buffer = null;
            private Packet packet = null;
            private boolean closed = false;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            byte[] f6719b = new byte[1];

            private synchronized void init() throws IOException {
                this.buffer = new Buffer(Channel.this.rmpsize);
                this.packet = new Packet(this.buffer);
                if (this.buffer.buffer.length - 142 <= 0) {
                    this.buffer = null;
                    this.packet = null;
                    throw new IOException("failed to initialize the channel.");
                }
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                if (this.packet == null) {
                    try {
                        init();
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (this.closed) {
                    return;
                }
                if (this.dataLen > 0) {
                    flush();
                }
                this.eof();
                this.closed = true;
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() throws IOException {
                if (this.closed) {
                    throw new IOException("Already closed");
                }
                if (this.dataLen == 0) {
                    return;
                }
                this.packet.reset();
                this.buffer.putByte((byte) 94);
                this.buffer.putInt(Channel.this.recipient);
                this.buffer.putInt(this.dataLen);
                this.buffer.skip(this.dataLen);
                try {
                    int i7 = this.dataLen;
                    this.dataLen = 0;
                    synchronized (this) {
                        try {
                            if (!this.close) {
                                Channel.this.getSession().write(this.packet, this, i7);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Exception e8) {
                    close();
                    throw new IOException(e8.toString());
                }
            }

            @Override // java.io.OutputStream
            public void write(int i7) throws IOException {
                byte[] bArr = this.f6719b;
                bArr[0] = (byte) i7;
                write(bArr, 0, 1);
            }

            @Override // java.io.OutputStream
            public void write(byte[] bArr, int i7, int i8) throws IOException {
                if (this.packet == null) {
                    init();
                }
                if (!this.closed) {
                    byte[] bArr2 = this.buffer.buffer;
                    int length = bArr2.length;
                    while (i8 > 0) {
                        int i9 = this.dataLen;
                        int i10 = i8 > (length - (i9 + 14)) + (-128) ? (length - (i9 + 14)) - 128 : i8;
                        if (i10 <= 0) {
                            flush();
                        } else {
                            System.arraycopy(bArr, i7, bArr2, i9 + 14, i10);
                            this.dataLen += i10;
                            i7 += i10;
                            i8 -= i10;
                        }
                    }
                    return;
                }
                throw new IOException("Already closed");
            }
        };
    }

    int getRecipient() {
        return this.recipient;
    }

    public Session getSession() throws JSchException {
        Session session = this.session;
        if (session != null) {
            return session;
        }
        throw new JSchException("session is not available");
    }

    void init() throws JSchException {
    }

    public boolean isClosed() {
        return this.close;
    }

    public boolean isConnected() {
        Session session = this.session;
        return session != null && session.isConnected() && this.connected;
    }

    public boolean isEOF() {
        return this.eof_remote;
    }

    @Override // java.lang.Runnable
    public void run() {
    }

    protected void sendChannelOpen() throws Exception {
        Session session = getSession();
        if (!session.isConnected()) {
            throw new JSchException("session is down");
        }
        session.write(genChannelOpenPacket());
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j7 = this.connectTimeout;
        int i7 = j7 != 0 ? 1 : 2000;
        synchronized (this) {
            while (getRecipient() == -1 && session.isConnected() && i7 > 0) {
                if (j7 <= 0 || System.currentTimeMillis() - jCurrentTimeMillis <= j7) {
                    long j8 = j7 == 0 ? 10L : j7;
                    try {
                        this.notifyme = 1;
                        wait(j8);
                    } catch (InterruptedException unused) {
                    } catch (Throwable th) {
                        this.notifyme = 0;
                        throw th;
                    }
                    this.notifyme = 0;
                    i7--;
                } else {
                    i7 = 0;
                }
            }
        }
        if (!session.isConnected()) {
            throw new JSchException("session is down");
        }
        if (getRecipient() == -1) {
            throw new JSchException("channel is not opened.");
        }
        if (!this.open_confirmation) {
            throw new JSchException("channel is not opened.");
        }
        this.connected = true;
    }

    protected void sendOpenConfirmation() throws Exception {
        Buffer buffer = new Buffer(100);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 91);
        buffer.putInt(getRecipient());
        buffer.putInt(this.id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        getSession().write(packet);
    }

    protected void sendOpenFailure(int i7) {
        try {
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            packet.reset();
            buffer.putByte((byte) 92);
            buffer.putInt(getRecipient());
            buffer.putInt(i7);
            buffer.putString(Util.str2byte("open failed"));
            buffer.putString(Util.empty);
            getSession().write(packet);
        } catch (Exception unused) {
        }
    }

    public void sendSignal(String str) throws Exception {
        RequestSignal requestSignal = new RequestSignal();
        requestSignal.setSignal(str);
        requestSignal.request(getSession(), this);
    }

    void setExitStatus(int i7) {
        this.exitstatus = i7;
    }

    public void setExtOutputStream(OutputStream outputStream) {
        this.io.setExtOutputStream(outputStream, false);
    }

    public void setInputStream(InputStream inputStream) {
        this.io.setInputStream(inputStream, false);
    }

    void setLocalPacketSize(int i7) {
        this.lmpsize = i7;
    }

    void setLocalWindowSize(int i7) {
        this.lwsize = i7;
    }

    void setLocalWindowSizeMax(int i7) {
        this.lwsize_max = i7;
    }

    public void setOutputStream(OutputStream outputStream) {
        this.io.setOutputStream(outputStream, false);
    }

    synchronized void setRecipient(int i7) {
        this.recipient = i7;
        if (this.notifyme > 0) {
            notifyAll();
        }
    }

    void setRemotePacketSize(int i7) {
        this.rmpsize = i7;
    }

    synchronized void setRemoteWindowSize(long j7) {
        this.rwsize = j7;
    }

    void setSession(Session session) {
        this.session = session;
    }

    public void setXForwarding(boolean z7) {
    }

    public void start() throws JSchException {
    }

    void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    void write_ext(byte[] bArr, int i7, int i8) throws IOException {
        try {
            this.io.put_ext(bArr, i7, i8);
        } catch (NullPointerException unused) {
        }
    }

    public void connect(int i7) throws JSchException {
        this.connectTimeout = i7;
        try {
            sendChannelOpen();
            start();
        } catch (Exception e8) {
            this.connected = false;
            disconnect();
            if (!(e8 instanceof JSchException)) {
                throw new JSchException(e8.toString(), e8);
            }
            throw ((JSchException) e8);
        }
    }

    public void setExtOutputStream(OutputStream outputStream, boolean z7) {
        this.io.setExtOutputStream(outputStream, z7);
    }

    public void setInputStream(InputStream inputStream, boolean z7) {
        this.io.setInputStream(inputStream, z7);
    }

    public void setOutputStream(OutputStream outputStream, boolean z7) {
        this.io.setOutputStream(outputStream, z7);
    }

    void write(byte[] bArr, int i7, int i8) throws IOException {
        try {
            this.io.put(bArr, i7, i8);
        } catch (NullPointerException unused) {
        }
    }

    class MyPipedInputStream extends PipedInputStream {
        private int BUFFER_SIZE;
        private int max_buffer_size;

        MyPipedInputStream() throws IOException {
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
        }

        private int freeSpace() {
            int length = ((PipedInputStream) this).out;
            int i7 = ((PipedInputStream) this).in;
            if (length < i7) {
                length = ((PipedInputStream) this).buffer.length;
            } else {
                if (i7 >= length) {
                    return 0;
                }
                if (i7 == -1) {
                    return ((PipedInputStream) this).buffer.length;
                }
            }
            return length - i7;
        }

        synchronized void checkSpace(int i7) throws IOException {
            int i8;
            try {
                int iFreeSpace = freeSpace();
                if (iFreeSpace < i7) {
                    byte[] bArr = ((PipedInputStream) this).buffer;
                    int length = bArr.length - iFreeSpace;
                    int length2 = bArr.length;
                    while (length2 - length < i7) {
                        length2 *= 2;
                    }
                    int i9 = this.max_buffer_size;
                    if (length2 > i9) {
                        length2 = i9;
                    }
                    if (length2 - length < i7) {
                        return;
                    }
                    byte[] bArr2 = new byte[length2];
                    int i10 = ((PipedInputStream) this).out;
                    int i11 = ((PipedInputStream) this).in;
                    if (i10 < i11) {
                        byte[] bArr3 = ((PipedInputStream) this).buffer;
                        System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
                    } else if (i11 < i10) {
                        if (i11 != -1) {
                            System.arraycopy(((PipedInputStream) this).buffer, 0, bArr2, 0, i11);
                            byte[] bArr4 = ((PipedInputStream) this).buffer;
                            int i12 = ((PipedInputStream) this).out;
                            System.arraycopy(bArr4, i12, bArr2, length2 - (bArr4.length - i12), bArr4.length - i12);
                            ((PipedInputStream) this).out = length2 - (((PipedInputStream) this).buffer.length - ((PipedInputStream) this).out);
                        }
                    } else if (i11 == i10) {
                        byte[] bArr5 = ((PipedInputStream) this).buffer;
                        System.arraycopy(bArr5, 0, bArr2, 0, bArr5.length);
                        ((PipedInputStream) this).in = ((PipedInputStream) this).buffer.length;
                    }
                    ((PipedInputStream) this).buffer = bArr2;
                } else if (((PipedInputStream) this).buffer.length == iFreeSpace && iFreeSpace > (i8 = this.BUFFER_SIZE)) {
                    int i13 = iFreeSpace / 2;
                    if (i13 >= i8) {
                        i8 = i13;
                    }
                    ((PipedInputStream) this).buffer = new byte[i8];
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void updateReadSide() throws IOException {
            if (available() != 0) {
                return;
            }
            ((PipedInputStream) this).out = 0;
            byte[] bArr = ((PipedInputStream) this).buffer;
            ((PipedInputStream) this).in = 1;
            bArr[0] = 0;
            read();
        }

        MyPipedInputStream(int i7) throws IOException {
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
            ((PipedInputStream) this).buffer = new byte[i7];
            this.BUFFER_SIZE = i7;
            this.max_buffer_size = i7;
        }

        MyPipedInputStream(Channel channel, int i7, int i8) throws IOException {
            this(i7);
            this.max_buffer_size = i8;
        }

        MyPipedInputStream(PipedOutputStream pipedOutputStream) throws IOException {
            super(pipedOutputStream);
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
        }

        MyPipedInputStream(PipedOutputStream pipedOutputStream, int i7) throws IOException {
            super(pipedOutputStream);
            this.BUFFER_SIZE = 1024;
            this.max_buffer_size = 1024;
            ((PipedInputStream) this).buffer = new byte[i7];
            this.BUFFER_SIZE = i7;
        }
    }

    class PassiveInputStream extends MyPipedInputStream {
        PipedOutputStream out;

        PassiveInputStream(PipedOutputStream pipedOutputStream, int i7) throws IOException {
            super(pipedOutputStream, i7);
            this.out = pipedOutputStream;
        }

        @Override // java.io.PipedInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            PipedOutputStream pipedOutputStream = this.out;
            if (pipedOutputStream != null) {
                pipedOutputStream.close();
            }
            this.out = null;
        }

        PassiveInputStream(PipedOutputStream pipedOutputStream) throws IOException {
            super(pipedOutputStream);
            this.out = pipedOutputStream;
        }
    }

    class PassiveOutputStream extends PipedOutputStream {
        private MyPipedInputStream _sink;

        PassiveOutputStream(PipedInputStream pipedInputStream, boolean z7) throws IOException {
            super(pipedInputStream);
            this._sink = null;
            if (z7 && (pipedInputStream instanceof MyPipedInputStream)) {
                this._sink = (MyPipedInputStream) pipedInputStream;
            }
        }

        @Override // java.io.PipedOutputStream, java.io.OutputStream
        public void write(int i7) throws IOException {
            MyPipedInputStream myPipedInputStream = this._sink;
            if (myPipedInputStream != null) {
                myPipedInputStream.checkSpace(1);
            }
            super.write(i7);
        }

        @Override // java.io.PipedOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i7, int i8) throws IOException {
            MyPipedInputStream myPipedInputStream = this._sink;
            if (myPipedInputStream != null) {
                myPipedInputStream.checkSpace(i8);
            }
            super.write(bArr, i7, i8);
        }
    }

    public void disconnect() {
        try {
            synchronized (this) {
                if (this.connected) {
                    this.connected = false;
                    close();
                    this.eof_local = true;
                    this.eof_remote = true;
                    this.thread = null;
                    try {
                        IO io = this.io;
                        if (io != null) {
                            io.close();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } finally {
            del(this);
        }
    }

    static Channel getChannel(int i7, Session session) {
        synchronized (pool) {
            for (int i8 = 0; i8 < pool.size(); i8++) {
                try {
                    Channel channel = (Channel) pool.elementAt(i8);
                    if (channel.id == i7 && channel.session == session) {
                        return channel;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }
}
