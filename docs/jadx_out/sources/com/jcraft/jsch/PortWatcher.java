package com.jcraft.jsch;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class PortWatcher implements Runnable {
    private static InetAddress anyLocalAddress;
    private static Vector pool = new Vector();
    InetAddress boundaddress;
    int connectTimeout = 0;
    String host;
    int lport;
    int rport;
    Session session;
    ServerSocket ss;
    Runnable thread;

    static {
        anyLocalAddress = null;
        try {
            anyLocalAddress = InetAddress.getByName("0.0.0.0");
        } catch (UnknownHostException unused) {
        }
    }

    PortWatcher(Session session, String str, int i7, String str2, int i8, ServerSocketFactory serverSocketFactory) throws JSchException {
        int localPort;
        this.session = session;
        this.lport = i7;
        this.host = str2;
        this.rport = i8;
        try {
            InetAddress byName = InetAddress.getByName(str);
            this.boundaddress = byName;
            ServerSocket serverSocket = serverSocketFactory == null ? new ServerSocket(i7, 0, this.boundaddress) : serverSocketFactory.createServerSocket(i7, 0, byName);
            this.ss = serverSocket;
            if (i7 != 0 || (localPort = serverSocket.getLocalPort()) == -1) {
                return;
            }
            this.lport = localPort;
        } catch (Exception e8) {
            throw new JSchException("PortForwardingL: local port " + str + ":" + i7 + " cannot be bound.", e8);
        }
    }

    static PortWatcher addPort(Session session, String str, int i7, String str2, int i8, ServerSocketFactory serverSocketFactory) throws JSchException {
        String strNormalize = normalize(str);
        if (getPort(session, strNormalize, i7) == null) {
            PortWatcher portWatcher = new PortWatcher(session, strNormalize, i7, str2, i8, serverSocketFactory);
            pool.addElement(portWatcher);
            return portWatcher;
        }
        throw new JSchException("PortForwardingL: local port " + strNormalize + ":" + i7 + " is already registered.");
    }

    static void delPort(Session session, String str, int i7) throws JSchException {
        String strNormalize = normalize(str);
        PortWatcher port = getPort(session, strNormalize, i7);
        if (port != null) {
            port.delete();
            pool.removeElement(port);
            return;
        }
        throw new JSchException("PortForwardingL: local port " + strNormalize + ":" + i7 + " is not registered.");
    }

    static PortWatcher getPort(Session session, String str, int i7) throws JSchException {
        try {
            InetAddress byName = InetAddress.getByName(str);
            synchronized (pool) {
                for (int i8 = 0; i8 < pool.size(); i8++) {
                    try {
                        PortWatcher portWatcher = (PortWatcher) pool.elementAt(i8);
                        if (portWatcher.session == session && portWatcher.lport == i7) {
                            InetAddress inetAddress = anyLocalAddress;
                            if (inetAddress == null || !portWatcher.boundaddress.equals(inetAddress)) {
                                if (portWatcher.boundaddress.equals(byName)) {
                                }
                            }
                            return portWatcher;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            }
        } catch (UnknownHostException e8) {
            throw new JSchException("PortForwardingL: invalid address " + str + " specified.", e8);
        }
    }

    static String[] getPortForwarding(Session session) {
        int i7;
        Vector vector = new Vector();
        synchronized (pool) {
            for (int i8 = 0; i8 < pool.size(); i8++) {
                try {
                    PortWatcher portWatcher = (PortWatcher) pool.elementAt(i8);
                    if (portWatcher.session == session) {
                        vector.addElement(portWatcher.lport + ":" + portWatcher.host + ":" + portWatcher.rport);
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

    private static String normalize(String str) {
        return str != null ? (str.length() == 0 || str.equals("*")) ? "0.0.0.0" : str.equals("localhost") ? "127.0.0.1" : str : str;
    }

    void delete() {
        this.thread = null;
        try {
            ServerSocket serverSocket = this.ss;
            if (serverSocket != null) {
                serverSocket.close();
            }
            this.ss = null;
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        this.thread = this;
        while (this.thread != null) {
            try {
                Socket socketAccept = this.ss.accept();
                socketAccept.setTcpNoDelay(true);
                InputStream inputStream = socketAccept.getInputStream();
                OutputStream outputStream = socketAccept.getOutputStream();
                ChannelDirectTCPIP channelDirectTCPIP = new ChannelDirectTCPIP();
                channelDirectTCPIP.init();
                channelDirectTCPIP.setInputStream(inputStream);
                channelDirectTCPIP.setOutputStream(outputStream);
                this.session.addChannel(channelDirectTCPIP);
                channelDirectTCPIP.setHost(this.host);
                channelDirectTCPIP.setPort(this.rport);
                channelDirectTCPIP.setOrgIPAddress(socketAccept.getInetAddress().getHostAddress());
                channelDirectTCPIP.setOrgPort(socketAccept.getPort());
                channelDirectTCPIP.connect(this.connectTimeout);
            } catch (Exception unused) {
            }
        }
        delete();
    }

    void setConnectTimeout(int i7) {
        this.connectTimeout = i7;
    }

    static void delPort(Session session) {
        synchronized (pool) {
            try {
                PortWatcher[] portWatcherArr = new PortWatcher[pool.size()];
                int i7 = 0;
                for (int i8 = 0; i8 < pool.size(); i8++) {
                    PortWatcher portWatcher = (PortWatcher) pool.elementAt(i8);
                    if (portWatcher.session == session) {
                        portWatcher.delete();
                        portWatcherArr[i7] = portWatcher;
                        i7++;
                    }
                }
                for (int i9 = 0; i9 < i7; i9++) {
                    pool.removeElement(portWatcherArr[i9]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
