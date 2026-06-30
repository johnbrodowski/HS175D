package com.jcraft.jsch;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ChannelDirectTCPIP extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private static final byte[] _type = Util.str2byte("direct-tcpip");
    String host;
    String originator_IP_address = "127.0.0.1";
    int originator_port = 0;
    int port;

    ChannelDirectTCPIP() {
        this.type = _type;
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
    }

    @Override // com.jcraft.jsch.Channel
    public void connect(int i7) throws JSchException {
        this.connectTimeout = i7;
        try {
            Session session = getSession();
            if (!session.isConnected()) {
                throw new JSchException("session is down");
            }
            if (this.io.in == null) {
                sendChannelOpen();
                return;
            }
            Thread thread = new Thread(this);
            this.thread = thread;
            thread.setName("DirectTCPIP thread " + session.getHost());
            boolean z7 = session.daemon_thread;
            if (z7) {
                this.thread.setDaemon(z7);
            }
            this.thread.start();
        } catch (Exception e8) {
            this.io.close();
            this.io = null;
            Channel.del(this);
            if (e8 instanceof JSchException) {
                throw ((JSchException) e8);
            }
        }
    }

    @Override // com.jcraft.jsch.Channel
    protected Packet genChannelOpenPacket() {
        Buffer buffer = new Buffer(this.host.length() + 50 + this.originator_IP_address.length() + 128);
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 90);
        buffer.putString(this.type);
        buffer.putInt(this.id);
        buffer.putInt(this.lwsize);
        buffer.putInt(this.lmpsize);
        buffer.putString(Util.str2byte(this.host));
        buffer.putInt(this.port);
        buffer.putString(Util.str2byte(this.originator_IP_address));
        buffer.putInt(this.originator_port);
        return packet;
    }

    @Override // com.jcraft.jsch.Channel
    void init() {
        this.io = new IO();
    }

    @Override // com.jcraft.jsch.Channel, java.lang.Runnable
    public void run() {
        IO io;
        InputStream inputStream;
        try {
            sendChannelOpen();
            Buffer buffer = new Buffer(this.rmpsize);
            Packet packet = new Packet(buffer);
            Session session = getSession();
            while (true) {
                if (!isConnected() || this.thread == null || (io = this.io) == null || (inputStream = io.in) == null) {
                    break;
                }
                int i7 = inputStream.read(buffer.buffer, 14, r4.length - 142);
                if (i7 <= 0) {
                    eof();
                    break;
                }
                packet.reset();
                buffer.putByte((byte) 94);
                buffer.putInt(this.recipient);
                buffer.putInt(i7);
                buffer.skip(i7);
                synchronized (this) {
                    try {
                        if (this.close) {
                            break;
                        } else {
                            session.write(packet, this, i7);
                        }
                    } finally {
                    }
                }
            }
            eof();
            disconnect();
        } catch (Exception unused) {
            if (!this.connected) {
                this.connected = true;
            }
            disconnect();
        }
    }

    public void setHost(String str) {
        this.host = str;
    }

    @Override // com.jcraft.jsch.Channel
    public void setInputStream(InputStream inputStream) {
        this.io.setInputStream(inputStream);
    }

    public void setOrgIPAddress(String str) {
        this.originator_IP_address = str;
    }

    public void setOrgPort(int i7) {
        this.originator_port = i7;
    }

    @Override // com.jcraft.jsch.Channel
    public void setOutputStream(OutputStream outputStream) {
        this.io.setOutputStream(outputStream);
    }

    public void setPort(int i7) {
        this.port = i7;
    }
}
