package com.jcraft.jsch;

import com.jcraft.jsch.Channel;
import java.io.InputStream;
import java.io.PipedOutputStream;
import java.net.Socket;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class ChannelForwardedTCPIP extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private static final int TIMEOUT = 10000;
    private static Vector pool = new Vector();
    private Socket socket = null;
    private ForwardedTCPIPDaemon daemon = null;
    private Config config = null;

    static abstract class Config {
        String address_to_bind;
        int allocated_rport;
        int rport;
        Session session;
        String target;

        Config() {
        }
    }

    static class ConfigDaemon extends Config {
        Object[] arg;

        ConfigDaemon() {
        }
    }

    static class ConfigLHost extends Config {
        SocketFactory factory;
        int lport;

        ConfigLHost() {
        }
    }

    ChannelForwardedTCPIP() {
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
        this.io = new IO();
        this.connected = true;
    }

    static void addPort(Session session, String str, int i7, int i8, String str2, int i9, SocketFactory socketFactory) throws JSchException {
        String strNormalize = normalize(str);
        synchronized (pool) {
            try {
                if (getPort(session, strNormalize, i7) != null) {
                    throw new JSchException("PortForwardingR: remote port " + i7 + " is already registered.");
                }
                ConfigLHost configLHost = new ConfigLHost();
                configLHost.session = session;
                configLHost.rport = i7;
                configLHost.allocated_rport = i8;
                configLHost.target = str2;
                configLHost.lport = i9;
                configLHost.address_to_bind = strNormalize;
                configLHost.factory = socketFactory;
                pool.addElement(configLHost);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void delPort(ChannelForwardedTCPIP channelForwardedTCPIP) {
        Session session;
        Config config;
        try {
            session = channelForwardedTCPIP.getSession();
        } catch (JSchException unused) {
            session = null;
        }
        if (session == null || (config = channelForwardedTCPIP.config) == null) {
            return;
        }
        delPort(session, config.rport);
    }

    private static Config getPort(Session session, String str, int i7) {
        int i8;
        synchronized (pool) {
            for (int i9 = 0; i9 < pool.size(); i9++) {
                try {
                    Config config = (Config) pool.elementAt(i9);
                    if (config.session == session && (((i8 = config.rport) == i7 || (i8 == 0 && config.allocated_rport == i7)) && (str == null || config.address_to_bind.equals(str)))) {
                        return config;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return null;
        }
    }

    static String[] getPortForwarding(Session session) {
        int i7;
        Vector vector = new Vector();
        synchronized (pool) {
            for (int i8 = 0; i8 < pool.size(); i8++) {
                try {
                    Config config = (Config) pool.elementAt(i8);
                    if (config instanceof ConfigDaemon) {
                        vector.addElement(config.allocated_rport + ":" + config.target + ":");
                    } else {
                        vector.addElement(config.allocated_rport + ":" + config.target + ":" + ((ConfigLHost) config).lport);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        String[] strArr = new String[vector.size()];
        for (i7 = 0; i7 < vector.size(); i7++) {
            strArr[i7] = (String) vector.elementAt(i7);
        }
        return strArr;
    }

    static String normalize(String str) {
        return str == null ? "localhost" : (str.length() == 0 || str.equals("*")) ? "" : str;
    }

    private void setSocketFactory(SocketFactory socketFactory) {
        Config config = this.config;
        if (config == null || !(config instanceof ConfigLHost)) {
            return;
        }
        ((ConfigLHost) config).factory = socketFactory;
    }

    @Override // com.jcraft.jsch.Channel
    void getData(Buffer buffer) {
        Session session;
        setRecipient(buffer.getInt());
        setRemoteWindowSize(buffer.getUInt());
        setRemotePacketSize(buffer.getInt());
        byte[] string = buffer.getString();
        int i7 = buffer.getInt();
        buffer.getString();
        buffer.getInt();
        try {
            session = getSession();
        } catch (JSchException unused) {
            session = null;
        }
        Config port = getPort(session, Util.byte2str(string), i7);
        this.config = port;
        if (port == null) {
            this.config = getPort(session, null, i7);
        }
        if (this.config == null && JSch.getLogger().isEnabled(3)) {
            JSch.getLogger().log(3, "ChannelForwardedTCPIP: " + Util.byte2str(string) + ":" + i7 + " is not registered.");
        }
    }

    public int getRemotePort() {
        Config config = this.config;
        if (config != null) {
            return config.rport;
        }
        return 0;
    }

    @Override // com.jcraft.jsch.Channel, java.lang.Runnable
    public void run() {
        IO io;
        InputStream inputStream;
        try {
            Config config = this.config;
            if (config instanceof ConfigDaemon) {
                ConfigDaemon configDaemon = (ConfigDaemon) config;
                this.daemon = (ForwardedTCPIPDaemon) Class.forName(configDaemon.target).newInstance();
                PipedOutputStream pipedOutputStream = new PipedOutputStream();
                this.io.setInputStream(new Channel.PassiveInputStream(pipedOutputStream, 32768), false);
                this.daemon.setChannel(this, getInputStream(), pipedOutputStream);
                this.daemon.setArg(configDaemon.arg);
                new Thread(this.daemon).start();
            } else {
                ConfigLHost configLHost = (ConfigLHost) config;
                SocketFactory socketFactory = configLHost.factory;
                Socket socketCreateSocket = socketFactory == null ? Util.createSocket(configLHost.target, configLHost.lport, TIMEOUT) : socketFactory.createSocket(configLHost.target, configLHost.lport);
                this.socket = socketCreateSocket;
                socketCreateSocket.setTcpNoDelay(true);
                this.io.setInputStream(this.socket.getInputStream());
                this.io.setOutputStream(this.socket.getOutputStream());
            }
            sendOpenConfirmation();
            this.thread = Thread.currentThread();
            Buffer buffer = new Buffer(this.rmpsize);
            Packet packet = new Packet(buffer);
            try {
                Session session = getSession();
                while (true) {
                    if (this.thread == null || (io = this.io) == null || (inputStream = io.in) == null) {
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
            } catch (Exception unused) {
            }
            disconnect();
        } catch (Exception unused2) {
            sendOpenFailure(1);
            this.close = true;
            disconnect();
        }
    }

    static void delPort(Session session, int i7) {
        delPort(session, null, i7);
    }

    static void delPort(Session session, String str, int i7) {
        synchronized (pool) {
            try {
                Config port = getPort(session, normalize(str), i7);
                if (port == null) {
                    port = getPort(session, null, i7);
                }
                if (port == null) {
                    return;
                }
                pool.removeElement(port);
                if (str == null) {
                    str = port.address_to_bind;
                }
                if (str == null) {
                    str = "0.0.0.0";
                }
                Buffer buffer = new Buffer(100);
                Packet packet = new Packet(buffer);
                try {
                    packet.reset();
                    buffer.putByte((byte) 80);
                    buffer.putString(Util.str2byte("cancel-tcpip-forward"));
                    buffer.putByte((byte) 0);
                    buffer.putString(Util.str2byte(str));
                    buffer.putInt(i7);
                    session.write(packet);
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void addPort(Session session, String str, int i7, int i8, String str2, Object[] objArr) throws JSchException {
        String strNormalize = normalize(str);
        synchronized (pool) {
            try {
                if (getPort(session, strNormalize, i7) == null) {
                    ConfigDaemon configDaemon = new ConfigDaemon();
                    configDaemon.session = session;
                    configDaemon.rport = i7;
                    configDaemon.allocated_rport = i7;
                    configDaemon.target = str2;
                    configDaemon.arg = objArr;
                    configDaemon.address_to_bind = strNormalize;
                    pool.addElement(configDaemon);
                } else {
                    throw new JSchException("PortForwardingR: remote port " + i7 + " is already registered.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static void delPort(Session session) {
        int[] iArr;
        int i7;
        int i8;
        synchronized (pool) {
            try {
                iArr = new int[pool.size()];
                i8 = 0;
                for (int i9 = 0; i9 < pool.size(); i9++) {
                    Config config = (Config) pool.elementAt(i9);
                    if (config.session == session) {
                        iArr[i8] = config.rport;
                        i8++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (i7 = 0; i7 < i8; i7++) {
            delPort(session, iArr[i7]);
        }
    }
}
