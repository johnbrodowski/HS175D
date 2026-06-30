package com.jcraft.jsch;

import com.jcraft.jsch.ConfigRepository;
import com.jcraft.jsch.IdentityRepository;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class Session implements Runnable {
    private static final int PACKET_MAX_SIZE = 262144;
    static final int SSH_MSG_CHANNEL_CLOSE = 97;
    static final int SSH_MSG_CHANNEL_DATA = 94;
    static final int SSH_MSG_CHANNEL_EOF = 96;
    static final int SSH_MSG_CHANNEL_EXTENDED_DATA = 95;
    static final int SSH_MSG_CHANNEL_FAILURE = 100;
    static final int SSH_MSG_CHANNEL_OPEN = 90;
    static final int SSH_MSG_CHANNEL_OPEN_CONFIRMATION = 91;
    static final int SSH_MSG_CHANNEL_OPEN_FAILURE = 92;
    static final int SSH_MSG_CHANNEL_REQUEST = 98;
    static final int SSH_MSG_CHANNEL_SUCCESS = 99;
    static final int SSH_MSG_CHANNEL_WINDOW_ADJUST = 93;
    static final int SSH_MSG_DEBUG = 4;
    static final int SSH_MSG_DISCONNECT = 1;
    static final int SSH_MSG_GLOBAL_REQUEST = 80;
    static final int SSH_MSG_IGNORE = 2;
    static final int SSH_MSG_KEXDH_INIT = 30;
    static final int SSH_MSG_KEXDH_REPLY = 31;
    static final int SSH_MSG_KEXINIT = 20;
    static final int SSH_MSG_KEX_DH_GEX_GROUP = 31;
    static final int SSH_MSG_KEX_DH_GEX_INIT = 32;
    static final int SSH_MSG_KEX_DH_GEX_REPLY = 33;
    static final int SSH_MSG_KEX_DH_GEX_REQUEST = 34;
    static final int SSH_MSG_NEWKEYS = 21;
    static final int SSH_MSG_REQUEST_FAILURE = 82;
    static final int SSH_MSG_REQUEST_SUCCESS = 81;
    static final int SSH_MSG_SERVICE_ACCEPT = 6;
    static final int SSH_MSG_SERVICE_REQUEST = 5;
    static final int SSH_MSG_UNIMPLEMENTED = 3;
    static final int buffer_margin = 128;
    private static final byte[] keepalivemsg = Util.str2byte("keepalive@jcraft.com");
    private static final byte[] nomoresessions = Util.str2byte("no-more-sessions@openssh.com");
    static Random random;
    private byte[] Ec2s;
    private byte[] Es2c;
    private byte[] IVc2s;
    private byte[] IVs2c;
    private byte[] I_C;
    private byte[] I_S;
    private byte[] K_S;
    private byte[] MACc2s;
    private byte[] MACs2c;
    private byte[] V_S;
    private Cipher c2scipher;
    private MAC c2smac;
    private Compression deflater;
    String host;
    private Compression inflater;
    private IO io;
    JSch jsch;
    String org_host;
    int port;
    private Cipher s2ccipher;
    private MAC s2cmac;
    private byte[] s2cmac_result1;
    private byte[] s2cmac_result2;
    private byte[] session_id;
    private Socket socket;
    Runnable thread;
    private UserInfo userinfo;
    String username;
    private byte[] V_C = Util.str2byte("SSH-2.0-JSCH-0.1.54");
    private int seqi = 0;
    private int seqo = 0;
    String[] guess = null;
    private int timeout = 0;
    private volatile boolean isConnected = false;
    private boolean isAuthed = false;
    private Thread connectThread = null;
    private Object lock = new Object();
    boolean x11_forwarding = false;
    boolean agent_forwarding = false;
    InputStream in = null;
    OutputStream out = null;
    SocketFactory socket_factory = null;
    private Hashtable config = null;
    private Proxy proxy = null;
    private String hostKeyAlias = null;
    private int serverAliveInterval = 0;
    private int serverAliveCountMax = 1;
    private IdentityRepository identityRepository = null;
    private HostKeyRepository hostkeyRepository = null;
    protected boolean daemon_thread = false;
    private long kex_start_time = 0;
    int max_auth_tries = 6;
    int auth_failures = 0;
    byte[] password = null;
    private volatile boolean in_kex = false;
    private volatile boolean in_prompt = false;
    int[] uncompress_len = new int[1];
    int[] compress_len = new int[1];
    private int s2ccipher_size = 8;
    private int c2scipher_size = 8;
    private GlobalRequestReply grr = new GlobalRequestReply();
    private HostKey hostkey = null;
    Buffer buf = new Buffer();
    Packet packet = new Packet(this.buf);

    private class Forwarding {
        String bind_address;
        String host;
        int hostport;
        int port;

        private Forwarding() {
            this.bind_address = null;
            this.port = -1;
            this.host = null;
            this.hostport = -1;
        }
    }

    private class GlobalRequestReply {
        private int port;
        private int reply;
        private Thread thread;

        private GlobalRequestReply() {
            this.thread = null;
            this.reply = -1;
            this.port = 0;
        }

        int getPort() {
            return this.port;
        }

        int getReply() {
            return this.reply;
        }

        Thread getThread() {
            return this.thread;
        }

        void setPort(int i7) {
            this.port = i7;
        }

        void setReply(int i7) {
            this.reply = i7;
        }

        void setThread(Thread thread) {
            this.thread = thread;
            this.reply = -1;
        }
    }

    Session(JSch jSch, String str, String str2, int i7) throws Throwable {
        this.host = "127.0.0.1";
        this.org_host = "127.0.0.1";
        this.port = 22;
        this.username = null;
        this.jsch = jSch;
        this.username = str;
        this.host = str2;
        this.org_host = str2;
        this.port = i7;
        applyConfig();
        if (this.username == null) {
            try {
                this.username = (String) System.getProperties().get("user.name");
            } catch (SecurityException unused) {
            }
        }
        if (this.username == null) {
            throw new JSchException("username is not given.");
        }
    }

    private int _setPortForwardingR(String str, int i7) throws JSchException {
        int port;
        synchronized (this.grr) {
            Buffer buffer = new Buffer(100);
            Packet packet = new Packet(buffer);
            String strNormalize = ChannelForwardedTCPIP.normalize(str);
            this.grr.setThread(Thread.currentThread());
            this.grr.setPort(i7);
            try {
                packet.reset();
                buffer.putByte((byte) 80);
                buffer.putString(Util.str2byte("tcpip-forward"));
                buffer.putByte((byte) 1);
                buffer.putString(Util.str2byte(strNormalize));
                buffer.putInt(i7);
                write(packet);
                int reply = this.grr.getReply();
                int i8 = 0;
                while (i8 < 10 && reply == -1) {
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception unused) {
                    }
                    i8++;
                    reply = this.grr.getReply();
                }
                this.grr.setThread(null);
                if (reply != 1) {
                    throw new JSchException("remote port forwarding failed for listen port " + i7);
                }
                port = this.grr.getPort();
            } catch (Exception e8) {
                this.grr.setThread(null);
                throw new JSchException(e8.toString(), e8);
            }
        }
        return port;
    }

    private void _write(Packet packet) throws Exception {
        synchronized (this.lock) {
            try {
                encode(packet);
                IO io = this.io;
                if (io != null) {
                    io.put(packet);
                    this.seqo++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void applyConfig() throws Throwable {
        ConfigRepository configRepository = this.jsch.getConfigRepository();
        if (configRepository == null) {
            return;
        }
        ConfigRepository.Config config = configRepository.getConfig(this.org_host);
        String user = config.getUser();
        if (user != null) {
            this.username = user;
        }
        String hostname = config.getHostname();
        if (hostname != null) {
            this.host = hostname;
        }
        int port = config.getPort();
        if (port != -1) {
            this.port = port;
        }
        checkConfig(config, "kex");
        checkConfig(config, "server_host_key");
        checkConfig(config, "cipher.c2s");
        checkConfig(config, "cipher.s2c");
        checkConfig(config, "mac.c2s");
        checkConfig(config, "mac.s2c");
        checkConfig(config, "compression.c2s");
        checkConfig(config, "compression.s2c");
        checkConfig(config, "compression_level");
        checkConfig(config, "StrictHostKeyChecking");
        checkConfig(config, "HashKnownHosts");
        checkConfig(config, "PreferredAuthentications");
        checkConfig(config, "MaxAuthTries");
        checkConfig(config, "ClearAllForwardings");
        String value = config.getValue("HostKeyAlias");
        if (value != null) {
            setHostKeyAlias(value);
        }
        String value2 = config.getValue("UserKnownHostsFile");
        if (value2 != null) {
            KnownHosts knownHosts = new KnownHosts(this.jsch);
            knownHosts.setKnownHosts(value2);
            setHostKeyRepository(knownHosts);
        }
        String[] values = config.getValues("IdentityFile");
        if (values != null) {
            String[] values2 = configRepository.getConfig("").getValues("IdentityFile");
            if (values2 != null) {
                for (String str : values2) {
                    this.jsch.addIdentity(str);
                }
            } else {
                values2 = new String[0];
            }
            if (values.length - values2.length > 0) {
                IdentityRepository.Wrapper wrapper = new IdentityRepository.Wrapper(this.jsch.getIdentityRepository(), true);
                for (String str2 : values) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= values2.length) {
                            break;
                        }
                        if (str2.equals(values2[i7])) {
                            str2 = null;
                            break;
                        }
                        i7++;
                    }
                    if (str2 != null) {
                        wrapper.add(IdentityFile.newInstance(str2, null, this.jsch));
                    }
                }
                setIdentityRepository(wrapper);
            }
        }
        String value3 = config.getValue("ServerAliveInterval");
        if (value3 != null) {
            try {
                setServerAliveInterval(Integer.parseInt(value3));
            } catch (NumberFormatException unused) {
            }
        }
        String value4 = config.getValue("ConnectTimeout");
        if (value4 != null) {
            try {
                setTimeout(Integer.parseInt(value4));
            } catch (NumberFormatException unused2) {
            }
        }
        String value5 = config.getValue("MaxAuthTries");
        if (value5 != null) {
            setConfig("MaxAuthTries", value5);
        }
        String value6 = config.getValue("ClearAllForwardings");
        if (value6 != null) {
            setConfig("ClearAllForwardings", value6);
        }
    }

    private void applyConfigChannel(ChannelSession channelSession) throws JSchException {
        ConfigRepository configRepository = this.jsch.getConfigRepository();
        if (configRepository == null) {
            return;
        }
        ConfigRepository.Config config = configRepository.getConfig(this.org_host);
        String value = config.getValue("ForwardAgent");
        if (value != null) {
            channelSession.setAgentForwarding(value.equals("yes"));
        }
        String value2 = config.getValue("RequestTTY");
        if (value2 != null) {
            channelSession.setPty(value2.equals("yes"));
        }
    }

    static boolean checkCipher(String str) {
        try {
            Cipher cipher = (Cipher) Class.forName(str).newInstance();
            cipher.init(0, new byte[cipher.getBlockSize()], new byte[cipher.getIVSize()]);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private String[] checkCiphers(String str) {
        String[] strArr = null;
        if (str != null && str.length() != 0) {
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "CheckCiphers: " + str);
            }
            String config = getConfig("cipher.c2s");
            String config2 = getConfig("cipher.s2c");
            Vector vector = new Vector();
            for (String str2 : Util.split(str, ",")) {
                if ((config2.indexOf(str2) != -1 || config.indexOf(str2) != -1) && !checkCipher(getConfig(str2))) {
                    vector.addElement(str2);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (JSch.getLogger().isEnabled(1)) {
                for (int i7 = 0; i7 < size; i7++) {
                    JSch.getLogger().log(1, strArr[i7] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private void checkConfig(ConfigRepository.Config config, String str) {
        String value = config.getValue(str);
        if (value != null) {
            setConfig(str, value);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void checkHost(java.lang.String r12, int r13, com.jcraft.jsch.KeyExchange r14) throws com.jcraft.jsch.JSchException {
        /*
            Method dump skipped, instruction units count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.checkHost(java.lang.String, int, com.jcraft.jsch.KeyExchange):void");
    }

    static boolean checkKex(Session session, String str) {
        try {
            ((KeyExchange) Class.forName(str).newInstance()).init(session, null, null, null, null);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private String[] checkKexes(String str) {
        String[] strArr = null;
        if (str != null && str.length() != 0) {
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "CheckKexes: " + str);
            }
            Vector vector = new Vector();
            String[] strArrSplit = Util.split(str, ",");
            for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                if (!checkKex(this, getConfig(strArrSplit[i7]))) {
                    vector.addElement(strArrSplit[i7]);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (JSch.getLogger().isEnabled(1)) {
                for (int i8 = 0; i8 < size; i8++) {
                    JSch.getLogger().log(1, strArr[i8] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private String[] checkSignatures(String str) {
        String[] strArr = null;
        if (str != null && str.length() != 0) {
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "CheckSignatures: " + str);
            }
            Vector vector = new Vector();
            String[] strArrSplit = Util.split(str, ",");
            for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                try {
                    ((Signature) Class.forName(JSch.getConfig(strArrSplit[i7])).newInstance()).init();
                } catch (Exception unused) {
                    vector.addElement(strArrSplit[i7]);
                }
            }
            if (vector.size() == 0) {
                return null;
            }
            int size = vector.size();
            strArr = new String[size];
            System.arraycopy(vector.toArray(), 0, strArr, 0, vector.size());
            if (JSch.getLogger().isEnabled(1)) {
                for (int i8 = 0; i8 < size; i8++) {
                    JSch.getLogger().log(1, strArr[i8] + " is not available.");
                }
            }
        }
        return strArr;
    }

    private byte[] expandKey(Buffer buffer, byte[] bArr, byte[] bArr2, byte[] bArr3, HASH hash, int i7) throws Exception {
        int blockSize = hash.getBlockSize();
        while (bArr3.length < i7) {
            buffer.reset();
            buffer.putMPInt(bArr);
            buffer.putByte(bArr2);
            buffer.putByte(bArr3);
            hash.update(buffer.buffer, 0, buffer.index);
            byte[] bArr4 = new byte[bArr3.length + blockSize];
            System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
            System.arraycopy(hash.digest(), 0, bArr4, bArr3.length, blockSize);
            Util.bzero(bArr3);
            bArr3 = bArr4;
        }
        return bArr3;
    }

    private void initDeflater(String str) throws JSchException {
        int i7;
        if (str.equals("none")) {
            this.deflater = null;
            return;
        }
        String config = getConfig(str);
        if (config != null) {
            if (str.equals("zlib") || (this.isAuthed && str.equals("zlib@openssh.com"))) {
                try {
                    try {
                        this.deflater = (Compression) Class.forName(config).newInstance();
                        try {
                            i7 = Integer.parseInt(getConfig("compression_level"));
                        } catch (Exception unused) {
                            i7 = 6;
                        }
                        this.deflater.init(1, i7);
                    } catch (NoClassDefFoundError e8) {
                        throw new JSchException(e8.toString(), e8);
                    }
                } catch (Exception e9) {
                    throw new JSchException(e9.toString(), e9);
                }
            }
        }
    }

    private void initInflater(String str) throws JSchException {
        if (str.equals("none")) {
            this.inflater = null;
            return;
        }
        String config = getConfig(str);
        if (config != null) {
            if (str.equals("zlib") || (this.isAuthed && str.equals("zlib@openssh.com"))) {
                try {
                    Compression compression = (Compression) Class.forName(config).newInstance();
                    this.inflater = compression;
                    compression.init(0, 0);
                } catch (Exception e8) {
                    throw new JSchException(e8.toString(), e8);
                }
            }
        }
    }

    private Forwarding parseForwarding(String str) throws JSchException {
        String[] strArrSplit = str.split(" ");
        if (strArrSplit.length > 1) {
            Vector vector = new Vector();
            for (int i7 = 0; i7 < strArrSplit.length; i7++) {
                if (strArrSplit[i7].length() != 0) {
                    vector.addElement(strArrSplit[i7].trim());
                }
            }
            StringBuffer stringBuffer = new StringBuffer();
            int i8 = 0;
            while (i8 < vector.size()) {
                stringBuffer.append((String) vector.elementAt(i8));
                i8++;
                if (i8 < vector.size()) {
                    stringBuffer.append(":");
                }
            }
            str = stringBuffer.toString();
        }
        Forwarding forwarding = new Forwarding();
        try {
            if (str.lastIndexOf(":") == -1) {
                throw new JSchException("parseForwarding: " + str);
            }
            forwarding.hostport = Integer.parseInt(str.substring(str.lastIndexOf(":") + 1));
            String strSubstring = str.substring(0, str.lastIndexOf(":"));
            if (strSubstring.lastIndexOf(":") == -1) {
                throw new JSchException("parseForwarding: " + str);
            }
            forwarding.host = strSubstring.substring(strSubstring.lastIndexOf(":") + 1);
            String strSubstring2 = strSubstring.substring(0, strSubstring.lastIndexOf(":"));
            String str2 = "127.0.0.1";
            if (strSubstring2.lastIndexOf(":") != -1) {
                forwarding.port = Integer.parseInt(strSubstring2.substring(strSubstring2.lastIndexOf(":") + 1));
                String strSubstring3 = strSubstring2.substring(0, strSubstring2.lastIndexOf(":"));
                if (strSubstring3.length() == 0 || strSubstring3.equals("*")) {
                    strSubstring3 = "0.0.0.0";
                }
                if (!strSubstring3.equals("localhost")) {
                    str2 = strSubstring3;
                }
                forwarding.bind_address = str2;
            } else {
                forwarding.port = Integer.parseInt(strSubstring2);
                forwarding.bind_address = "127.0.0.1";
            }
            return forwarding;
        } catch (NumberFormatException e8) {
            throw new JSchException("parseForwarding: " + e8.toString());
        }
    }

    private KeyExchange receive_kexinit(Buffer buffer) throws Exception {
        int i7 = buffer.getInt();
        if (i7 != buffer.getLength()) {
            buffer.getByte();
            this.I_S = new byte[buffer.index - 5];
        } else {
            this.I_S = new byte[(i7 - 1) - buffer.getByte()];
        }
        byte[] bArr = buffer.buffer;
        int i8 = buffer.f6718s;
        byte[] bArr2 = this.I_S;
        System.arraycopy(bArr, i8, bArr2, 0, bArr2.length);
        if (!this.in_kex) {
            send_kexinit();
        }
        String[] strArrGuess = KeyExchange.guess(this.I_S, this.I_C);
        this.guess = strArrGuess;
        if (strArrGuess == null) {
            throw new JSchException("Algorithm negotiation fail");
        }
        if (!this.isAuthed && (strArrGuess[2].equals("none") || this.guess[3].equals("none"))) {
            throw new JSchException("NONE Cipher should not be chosen before authentification is successed.");
        }
        try {
            KeyExchange keyExchange = (KeyExchange) Class.forName(getConfig(this.guess[0])).newInstance();
            keyExchange.init(this, this.V_S, this.V_C, this.I_S, this.I_C);
            return keyExchange;
        } catch (Exception e8) {
            throw new JSchException(e8.toString(), e8);
        }
    }

    private void receive_newkeys(Buffer buffer, KeyExchange keyExchange) throws Exception {
        updateKeys(keyExchange);
        this.in_kex = false;
    }

    private void requestPortForwarding() throws JSchException {
        ConfigRepository configRepository;
        if (getConfig("ClearAllForwardings").equals("yes") || (configRepository = this.jsch.getConfigRepository()) == null) {
            return;
        }
        ConfigRepository.Config config = configRepository.getConfig(this.org_host);
        String[] values = config.getValues("LocalForward");
        if (values != null) {
            for (String str : values) {
                setPortForwardingL(str);
            }
        }
        String[] values2 = config.getValues("RemoteForward");
        if (values2 != null) {
            for (String str2 : values2) {
                setPortForwardingR(str2);
            }
        }
    }

    private void send_kexinit() throws Exception {
        if (this.in_kex) {
            return;
        }
        String config = getConfig("cipher.c2s");
        String config2 = getConfig("cipher.s2c");
        String[] strArrCheckCiphers = checkCiphers(getConfig("CheckCiphers"));
        if (strArrCheckCiphers != null && strArrCheckCiphers.length > 0) {
            config = Util.diffString(config, strArrCheckCiphers);
            config2 = Util.diffString(config2, strArrCheckCiphers);
            if (config == null || config2 == null) {
                throw new JSchException("There are not any available ciphers.");
            }
        }
        String config3 = getConfig("kex");
        String[] strArrCheckKexes = checkKexes(getConfig("CheckKexes"));
        if (strArrCheckKexes != null && strArrCheckKexes.length > 0 && (config3 = Util.diffString(config3, strArrCheckKexes)) == null) {
            throw new JSchException("There are not any available kexes.");
        }
        String config4 = getConfig("server_host_key");
        String[] strArrCheckSignatures = checkSignatures(getConfig("CheckSignatures"));
        if (strArrCheckSignatures != null && strArrCheckSignatures.length > 0 && (config4 = Util.diffString(config4, strArrCheckSignatures)) == null) {
            throw new JSchException("There are not any available sig algorithm.");
        }
        this.in_kex = true;
        this.kex_start_time = System.currentTimeMillis();
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 20);
        synchronized (random) {
            random.fill(buffer.buffer, buffer.index, 16);
            buffer.skip(16);
        }
        buffer.putString(Util.str2byte(config3));
        buffer.putString(Util.str2byte(config4));
        buffer.putString(Util.str2byte(config));
        buffer.putString(Util.str2byte(config2));
        buffer.putString(Util.str2byte(getConfig("mac.c2s")));
        buffer.putString(Util.str2byte(getConfig("mac.s2c")));
        buffer.putString(Util.str2byte(getConfig("compression.c2s")));
        buffer.putString(Util.str2byte(getConfig("compression.s2c")));
        buffer.putString(Util.str2byte(getConfig("lang.c2s")));
        buffer.putString(Util.str2byte(getConfig("lang.s2c")));
        buffer.putByte((byte) 0);
        buffer.putInt(0);
        buffer.setOffSet(5);
        byte[] bArr = new byte[buffer.getLength()];
        this.I_C = bArr;
        buffer.getByte(bArr);
        write(packet);
        if (JSch.getLogger().isEnabled(1)) {
            JSch.getLogger().log(1, "SSH_MSG_KEXINIT sent");
        }
    }

    private void send_newkeys() throws Exception {
        this.packet.reset();
        this.buf.putByte((byte) 21);
        write(this.packet);
        if (JSch.getLogger().isEnabled(1)) {
            JSch.getLogger().log(1, "SSH_MSG_NEWKEYS sent");
        }
    }

    private void start_discard(Buffer buffer, Cipher cipher, MAC mac, int i7, int i8) throws IOException, JSchException {
        if (!cipher.isCBC()) {
            throw new JSchException("Packet corrupt");
        }
        if (i7 == 262144 || mac == null) {
            mac = null;
        }
        int i9 = i8 - buffer.index;
        while (i9 > 0) {
            buffer.reset();
            byte[] bArr = buffer.buffer;
            int length = i9 > bArr.length ? bArr.length : i9;
            this.io.getByte(bArr, 0, length);
            if (mac != null) {
                mac.update(buffer.buffer, 0, length);
            }
            i9 -= length;
        }
        if (mac != null) {
            mac.doFinal(buffer.buffer, 0);
        }
        throw new JSchException("Packet corrupt");
    }

    private void updateKeys(KeyExchange keyExchange) throws Exception {
        byte[] bArr;
        byte[] k7 = keyExchange.getK();
        byte[] h7 = keyExchange.getH();
        HASH hash = keyExchange.getHash();
        if (this.session_id == null) {
            byte[] bArr2 = new byte[h7.length];
            this.session_id = bArr2;
            System.arraycopy(h7, 0, bArr2, 0, h7.length);
        }
        this.buf.reset();
        this.buf.putMPInt(k7);
        this.buf.putByte(h7);
        this.buf.putByte((byte) 65);
        this.buf.putByte(this.session_id);
        Buffer buffer = this.buf;
        hash.update(buffer.buffer, 0, buffer.index);
        this.IVc2s = hash.digest();
        Buffer buffer2 = this.buf;
        int i7 = buffer2.index;
        int length = (i7 - this.session_id.length) - 1;
        byte[] bArr3 = buffer2.buffer;
        bArr3[length] = (byte) (bArr3[length] + 1);
        hash.update(bArr3, 0, i7);
        this.IVs2c = hash.digest();
        Buffer buffer3 = this.buf;
        byte[] bArr4 = buffer3.buffer;
        bArr4[length] = (byte) (bArr4[length] + 1);
        hash.update(bArr4, 0, buffer3.index);
        this.Ec2s = hash.digest();
        Buffer buffer4 = this.buf;
        byte[] bArr5 = buffer4.buffer;
        bArr5[length] = (byte) (bArr5[length] + 1);
        hash.update(bArr5, 0, buffer4.index);
        this.Es2c = hash.digest();
        Buffer buffer5 = this.buf;
        byte[] bArr6 = buffer5.buffer;
        bArr6[length] = (byte) (bArr6[length] + 1);
        hash.update(bArr6, 0, buffer5.index);
        this.MACc2s = hash.digest();
        Buffer buffer6 = this.buf;
        byte[] bArr7 = buffer6.buffer;
        bArr7[length] = (byte) (bArr7[length] + 1);
        hash.update(bArr7, 0, buffer6.index);
        this.MACs2c = hash.digest();
        try {
            this.s2ccipher = (Cipher) Class.forName(getConfig(this.guess[3])).newInstance();
            while (true) {
                int blockSize = this.s2ccipher.getBlockSize();
                bArr = this.Es2c;
                if (blockSize <= bArr.length) {
                    break;
                }
                this.buf.reset();
                this.buf.putMPInt(k7);
                this.buf.putByte(h7);
                this.buf.putByte(this.Es2c);
                Buffer buffer7 = this.buf;
                hash.update(buffer7.buffer, 0, buffer7.index);
                byte[] bArrDigest = hash.digest();
                byte[] bArr8 = this.Es2c;
                byte[] bArr9 = new byte[bArr8.length + bArrDigest.length];
                System.arraycopy(bArr8, 0, bArr9, 0, bArr8.length);
                System.arraycopy(bArrDigest, 0, bArr9, this.Es2c.length, bArrDigest.length);
                this.Es2c = bArr9;
            }
            this.s2ccipher.init(1, bArr, this.IVs2c);
            this.s2ccipher_size = this.s2ccipher.getIVSize();
            MAC mac = (MAC) Class.forName(getConfig(this.guess[5])).newInstance();
            this.s2cmac = mac;
            byte[] bArrExpandKey = expandKey(this.buf, k7, h7, this.MACs2c, hash, mac.getBlockSize());
            this.MACs2c = bArrExpandKey;
            this.s2cmac.init(bArrExpandKey);
            this.s2cmac_result1 = new byte[this.s2cmac.getBlockSize()];
            this.s2cmac_result2 = new byte[this.s2cmac.getBlockSize()];
            this.c2scipher = (Cipher) Class.forName(getConfig(this.guess[2])).newInstance();
            while (true) {
                int blockSize2 = this.c2scipher.getBlockSize();
                byte[] bArr10 = this.Ec2s;
                if (blockSize2 <= bArr10.length) {
                    this.c2scipher.init(0, bArr10, this.IVc2s);
                    this.c2scipher_size = this.c2scipher.getIVSize();
                    MAC mac2 = (MAC) Class.forName(getConfig(this.guess[4])).newInstance();
                    this.c2smac = mac2;
                    byte[] bArrExpandKey2 = expandKey(this.buf, k7, h7, this.MACc2s, hash, mac2.getBlockSize());
                    this.MACc2s = bArrExpandKey2;
                    this.c2smac.init(bArrExpandKey2);
                    initDeflater(this.guess[6]);
                    initInflater(this.guess[7]);
                    return;
                }
                this.buf.reset();
                this.buf.putMPInt(k7);
                this.buf.putByte(h7);
                this.buf.putByte(this.Ec2s);
                Buffer buffer8 = this.buf;
                hash.update(buffer8.buffer, 0, buffer8.index);
                byte[] bArrDigest2 = hash.digest();
                byte[] bArr11 = this.Ec2s;
                byte[] bArr12 = new byte[bArr11.length + bArrDigest2.length];
                System.arraycopy(bArr11, 0, bArr12, 0, bArr11.length);
                System.arraycopy(bArrDigest2, 0, bArr12, this.Ec2s.length, bArrDigest2.length);
                this.Ec2s = bArr12;
            }
        } catch (Exception e8) {
            if (!(e8 instanceof JSchException)) {
                throw new JSchException(e8.toString(), e8);
            }
            throw e8;
        }
    }

    void addChannel(Channel channel) {
        channel.setSession(this);
    }

    public void connect() throws JSchException {
        connect(this.timeout);
    }

    public void delPortForwardingL(int i7) throws JSchException {
        delPortForwardingL("127.0.0.1", i7);
    }

    public void delPortForwardingR(int i7) throws JSchException {
        delPortForwardingR(null, i7);
    }

    public void disconnect() {
        if (this.isConnected) {
            if (JSch.getLogger().isEnabled(1)) {
                JSch.getLogger().log(1, "Disconnecting from " + this.host + " port " + this.port);
            }
            Channel.disconnect(this);
            this.isConnected = false;
            PortWatcher.delPort(this);
            ChannelForwardedTCPIP.delPort(this);
            ChannelX11.removeFakedCookie(this);
            synchronized (this.lock) {
                try {
                    if (this.connectThread != null) {
                        Thread.yield();
                        this.connectThread.interrupt();
                        this.connectThread = null;
                    }
                } finally {
                }
            }
            this.thread = null;
            try {
                IO io = this.io;
                if (io != null) {
                    InputStream inputStream = io.in;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    OutputStream outputStream = this.io.out;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    OutputStream outputStream2 = this.io.out_ext;
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                }
                Proxy proxy = this.proxy;
                if (proxy == null) {
                    Socket socket = this.socket;
                    if (socket != null) {
                        socket.close();
                    }
                } else {
                    synchronized (proxy) {
                        this.proxy.close();
                    }
                    this.proxy = null;
                }
            } catch (Exception unused) {
            }
            this.io = null;
            this.socket = null;
            this.jsch.removeSession(this);
        }
    }

    public void encode(Packet packet) throws Exception {
        Compression compression = this.deflater;
        if (compression != null) {
            int[] iArr = this.compress_len;
            Buffer buffer = packet.buffer;
            iArr[0] = buffer.index;
            buffer.buffer = compression.compress(buffer.buffer, 5, iArr);
            packet.buffer.index = this.compress_len[0];
        }
        if (this.c2scipher != null) {
            packet.padding(this.c2scipher_size);
            byte b8 = packet.buffer.buffer[4];
            synchronized (random) {
                Random random2 = random;
                Buffer buffer2 = packet.buffer;
                random2.fill(buffer2.buffer, buffer2.index - b8, b8);
            }
        } else {
            packet.padding(8);
        }
        MAC mac = this.c2smac;
        if (mac != null) {
            mac.update(this.seqo);
            MAC mac2 = this.c2smac;
            Buffer buffer3 = packet.buffer;
            mac2.update(buffer3.buffer, 0, buffer3.index);
            MAC mac3 = this.c2smac;
            Buffer buffer4 = packet.buffer;
            mac3.doFinal(buffer4.buffer, buffer4.index);
        }
        Cipher cipher = this.c2scipher;
        if (cipher != null) {
            Buffer buffer5 = packet.buffer;
            byte[] bArr = buffer5.buffer;
            cipher.update(bArr, 0, buffer5.index, bArr, 0);
        }
        MAC mac4 = this.c2smac;
        if (mac4 != null) {
            packet.buffer.skip(mac4.getBlockSize());
        }
    }

    public String getClientVersion() {
        return Util.byte2str(this.V_C);
    }

    public String getConfig(String str) {
        Hashtable hashtable = this.config;
        if (hashtable != null) {
            Object obj = hashtable.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        String config = JSch.getConfig(str);
        if (config instanceof String) {
            return config;
        }
        return null;
    }

    public String getHost() {
        return this.host;
    }

    public HostKey getHostKey() {
        return this.hostkey;
    }

    public String getHostKeyAlias() {
        return this.hostKeyAlias;
    }

    public HostKeyRepository getHostKeyRepository() {
        HostKeyRepository hostKeyRepository = this.hostkeyRepository;
        return hostKeyRepository == null ? this.jsch.getHostKeyRepository() : hostKeyRepository;
    }

    IdentityRepository getIdentityRepository() {
        IdentityRepository identityRepository = this.identityRepository;
        return identityRepository == null ? this.jsch.getIdentityRepository() : identityRepository;
    }

    public int getPort() {
        return this.port;
    }

    public String[] getPortForwardingL() throws JSchException {
        return PortWatcher.getPortForwarding(this);
    }

    public String[] getPortForwardingR() throws JSchException {
        return ChannelForwardedTCPIP.getPortForwarding(this);
    }

    public int getServerAliveCountMax() {
        return this.serverAliveCountMax;
    }

    public int getServerAliveInterval() {
        return this.serverAliveInterval;
    }

    public String getServerVersion() {
        return Util.byte2str(this.V_S);
    }

    byte[] getSessionId() {
        return this.session_id;
    }

    public Channel getStreamForwarder(String str, int i7) throws JSchException {
        ChannelDirectTCPIP channelDirectTCPIP = new ChannelDirectTCPIP();
        channelDirectTCPIP.init();
        addChannel(channelDirectTCPIP);
        channelDirectTCPIP.setHost(str);
        channelDirectTCPIP.setPort(i7);
        return channelDirectTCPIP;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public UserInfo getUserInfo() {
        return this.userinfo;
    }

    public String getUserName() {
        return this.username;
    }

    public boolean isConnected() {
        return this.isConnected;
    }

    public void noMoreSessionChannels() throws Exception {
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 80);
        buffer.putString(nomoresessions);
        buffer.putByte((byte) 0);
        write(packet);
    }

    public Channel openChannel(String str) throws JSchException {
        if (!this.isConnected) {
            throw new JSchException("session is down");
        }
        try {
            Channel channel = Channel.getChannel(str);
            addChannel(channel);
            channel.init();
            if (channel instanceof ChannelSession) {
                applyConfigChannel((ChannelSession) channel);
            }
            return channel;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.jcraft.jsch.Buffer read(com.jcraft.jsch.Buffer r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.read(com.jcraft.jsch.Buffer):com.jcraft.jsch.Buffer");
    }

    public void rekey() throws Exception {
        send_kexinit();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i7;
        int i8;
        byte b8;
        this.thread = this;
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        while (true) {
            KeyExchange keyExchangeReceive_kexinit = null;
            while (true) {
                int i9 = 0;
                while (this.isConnected && this.thread != null) {
                    try {
                        try {
                            buffer = read(buffer);
                            int command = buffer.getCommand() & 255;
                            if (keyExchangeReceive_kexinit == null || keyExchangeReceive_kexinit.getState() != command) {
                                if (command != 20) {
                                    if (command != 21) {
                                        switch (command) {
                                            case 80:
                                                buffer.getInt();
                                                buffer.getShort();
                                                buffer.getString();
                                                if (buffer.getByte() != 0) {
                                                    packet.reset();
                                                    buffer.putByte((byte) 82);
                                                    write(packet);
                                                }
                                                break;
                                            case 81:
                                            case 82:
                                                Thread thread = this.grr.getThread();
                                                if (thread != null) {
                                                    this.grr.setReply(command == 81 ? 1 : 0);
                                                    if (command == 81 && this.grr.getPort() == 0) {
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        this.grr.setPort(buffer.getInt());
                                                    }
                                                    thread.interrupt();
                                                }
                                                break;
                                            default:
                                                switch (command) {
                                                    case 90:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        String strByte2str = Util.byte2str(buffer.getString());
                                                        if ("forwarded-tcpip".equals(strByte2str) || (("x11".equals(strByte2str) && this.x11_forwarding) || ("auth-agent@openssh.com".equals(strByte2str) && this.agent_forwarding))) {
                                                            Channel channel = Channel.getChannel(strByte2str);
                                                            addChannel(channel);
                                                            channel.getData(buffer);
                                                            channel.init();
                                                            Thread thread2 = new Thread(channel);
                                                            thread2.setName("Channel " + strByte2str + " " + this.host);
                                                            boolean z7 = this.daemon_thread;
                                                            if (z7) {
                                                                thread2.setDaemon(z7);
                                                            }
                                                            thread2.start();
                                                        } else {
                                                            packet.reset();
                                                            buffer.putByte((byte) 92);
                                                            buffer.putInt(buffer.getInt());
                                                            buffer.putInt(1);
                                                            byte[] bArr = Util.empty;
                                                            buffer.putString(bArr);
                                                            buffer.putString(bArr);
                                                            write(packet);
                                                        }
                                                        break;
                                                    case 91:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        Channel channel2 = Channel.getChannel(buffer.getInt(), this);
                                                        int i10 = buffer.getInt();
                                                        long uInt = buffer.getUInt();
                                                        int i11 = buffer.getInt();
                                                        if (channel2 != null) {
                                                            channel2.setRemoteWindowSize(uInt);
                                                            channel2.setRemotePacketSize(i11);
                                                            channel2.open_confirmation = true;
                                                            channel2.setRecipient(i10);
                                                        }
                                                        break;
                                                    case 92:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        Channel channel3 = Channel.getChannel(buffer.getInt(), this);
                                                        if (channel3 != null) {
                                                            channel3.setExitStatus(buffer.getInt());
                                                            channel3.close = true;
                                                            channel3.eof_remote = true;
                                                            channel3.setRecipient(0);
                                                        }
                                                        break;
                                                    case 93:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        Channel channel4 = Channel.getChannel(buffer.getInt(), this);
                                                        if (channel4 != null) {
                                                            channel4.addRemoteWindowSize(buffer.getUInt());
                                                        }
                                                        break;
                                                    case 94:
                                                        buffer.getInt();
                                                        buffer.getByte();
                                                        buffer.getByte();
                                                        Channel channel5 = Channel.getChannel(buffer.getInt(), this);
                                                        byte[] string = buffer.getString(iArr, iArr2);
                                                        if (channel5 != null && (i7 = iArr2[0]) != 0) {
                                                            try {
                                                                try {
                                                                    channel5.write(string, iArr[0], i7);
                                                                    channel5.setLocalWindowSize(channel5.lwsize - iArr2[0]);
                                                                    if (channel5.lwsize >= channel5.lwsize_max / 2) {
                                                                        continue;
                                                                    } else {
                                                                        packet.reset();
                                                                        buffer.putByte((byte) 93);
                                                                        buffer.putInt(channel5.getRecipient());
                                                                        buffer.putInt(channel5.lwsize_max - channel5.lwsize);
                                                                        synchronized (channel5) {
                                                                            try {
                                                                                if (!channel5.close) {
                                                                                    write(packet);
                                                                                }
                                                                            } finally {
                                                                            }
                                                                        }
                                                                        channel5.setLocalWindowSize(channel5.lwsize_max);
                                                                    }
                                                                } catch (Exception unused) {
                                                                    channel5.disconnect();
                                                                }
                                                            } catch (Exception unused2) {
                                                                continue;
                                                            }
                                                        }
                                                        break;
                                                    case 95:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        Channel channel6 = Channel.getChannel(buffer.getInt(), this);
                                                        buffer.getInt();
                                                        byte[] string2 = buffer.getString(iArr, iArr2);
                                                        if (channel6 != null && (i8 = iArr2[0]) != 0) {
                                                            channel6.write_ext(string2, iArr[0], i8);
                                                            channel6.setLocalWindowSize(channel6.lwsize - iArr2[0]);
                                                            if (channel6.lwsize >= channel6.lwsize_max / 2) {
                                                                continue;
                                                            } else {
                                                                packet.reset();
                                                                buffer.putByte((byte) 93);
                                                                buffer.putInt(channel6.getRecipient());
                                                                buffer.putInt(channel6.lwsize_max - channel6.lwsize);
                                                                synchronized (channel6) {
                                                                    try {
                                                                        if (!channel6.close) {
                                                                            write(packet);
                                                                        }
                                                                    } finally {
                                                                    }
                                                                }
                                                                channel6.setLocalWindowSize(channel6.lwsize_max);
                                                            }
                                                        }
                                                        break;
                                                    case 96:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        Channel channel7 = Channel.getChannel(buffer.getInt(), this);
                                                        if (channel7 != null) {
                                                            channel7.eof_remote();
                                                        }
                                                        break;
                                                    case 97:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        Channel channel8 = Channel.getChannel(buffer.getInt(), this);
                                                        if (channel8 != null) {
                                                            channel8.disconnect();
                                                        }
                                                        break;
                                                    case 98:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        int i12 = buffer.getInt();
                                                        byte[] string3 = buffer.getString();
                                                        boolean z8 = buffer.getByte() != 0;
                                                        Channel channel9 = Channel.getChannel(i12, this);
                                                        if (channel9 != null) {
                                                            if (Util.byte2str(string3).equals("exit-status")) {
                                                                channel9.setExitStatus(buffer.getInt());
                                                                b8 = 99;
                                                            } else {
                                                                b8 = 100;
                                                            }
                                                            if (z8) {
                                                                packet.reset();
                                                                buffer.putByte(b8);
                                                                buffer.putInt(channel9.getRecipient());
                                                                write(packet);
                                                            }
                                                        }
                                                        break;
                                                    case 99:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        Channel channel10 = Channel.getChannel(buffer.getInt(), this);
                                                        if (channel10 != null) {
                                                            channel10.reply = 1;
                                                        }
                                                        break;
                                                    case 100:
                                                        buffer.getInt();
                                                        buffer.getShort();
                                                        Channel channel11 = Channel.getChannel(buffer.getInt(), this);
                                                        if (channel11 != null) {
                                                            channel11.reply = 0;
                                                        }
                                                        break;
                                                    default:
                                                        throw new IOException("Unknown SSH message type " + command);
                                                }
                                                break;
                                        }
                                    }
                                } else {
                                    keyExchangeReceive_kexinit = receive_kexinit(buffer);
                                }
                            } else {
                                this.kex_start_time = System.currentTimeMillis();
                                boolean next = keyExchangeReceive_kexinit.next(buffer);
                                if (!next) {
                                    throw new JSchException("verify: " + next);
                                }
                            }
                        } catch (InterruptedIOException e8) {
                            if (!this.in_kex && i9 < this.serverAliveCountMax) {
                                sendKeepAliveMsg();
                            } else if (!this.in_kex || i9 >= this.serverAliveCountMax) {
                                throw e8;
                            }
                            i9++;
                        }
                    } catch (Exception e9) {
                        this.in_kex = false;
                        if (JSch.getLogger().isEnabled(1)) {
                            JSch.getLogger().log(1, "Caught an exception, leaving main loop due to " + e9.getMessage());
                        }
                    }
                }
                try {
                    disconnect();
                } catch (NullPointerException | Exception unused3) {
                }
                this.isConnected = false;
                return;
            }
            send_newkeys();
            receive_newkeys(buffer, keyExchangeReceive_kexinit);
        }
        throw e8;
    }

    public void sendIgnore() throws Exception {
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 2);
        write(packet);
    }

    public void sendKeepAliveMsg() throws Exception {
        Buffer buffer = new Buffer();
        Packet packet = new Packet(buffer);
        packet.reset();
        buffer.putByte((byte) 80);
        buffer.putString(keepalivemsg);
        buffer.putByte((byte) 1);
        write(packet);
    }

    public void setClientVersion(String str) {
        this.V_C = Util.str2byte(str);
    }

    public void setConfig(Properties properties) {
        setConfig((Hashtable) properties);
    }

    public void setDaemonThread(boolean z7) {
        this.daemon_thread = z7;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setHostKeyAlias(String str) {
        this.hostKeyAlias = str;
    }

    public void setHostKeyRepository(HostKeyRepository hostKeyRepository) {
        this.hostkeyRepository = hostKeyRepository;
    }

    public void setIdentityRepository(IdentityRepository identityRepository) {
        this.identityRepository = identityRepository;
    }

    public void setInputStream(InputStream inputStream) {
        this.in = inputStream;
    }

    public void setOutputStream(OutputStream outputStream) {
        this.out = outputStream;
    }

    public void setPassword(String str) {
        if (str != null) {
            this.password = Util.str2byte(str);
        }
    }

    public void setPort(int i7) {
        this.port = i7;
    }

    public int setPortForwardingL(int i7, String str, int i8) throws JSchException {
        return setPortForwardingL("127.0.0.1", i7, str, i8);
    }

    public void setPortForwardingR(int i7, String str, int i8) throws JSchException {
        setPortForwardingR(null, i7, str, i8, null);
    }

    public void setProxy(Proxy proxy) {
        this.proxy = proxy;
    }

    public void setServerAliveCountMax(int i7) {
        this.serverAliveCountMax = i7;
    }

    public void setServerAliveInterval(int i7) throws JSchException {
        setTimeout(i7);
        this.serverAliveInterval = i7;
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.socket_factory = socketFactory;
    }

    public void setTimeout(int i7) throws JSchException {
        Socket socket = this.socket;
        if (socket == null) {
            if (i7 < 0) {
                throw new JSchException("invalid timeout value");
            }
            this.timeout = i7;
        } else {
            try {
                socket.setSoTimeout(i7);
                this.timeout = i7;
            } catch (Exception e8) {
                throw new JSchException(e8.toString(), e8);
            }
        }
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userinfo = userInfo;
    }

    void setUserName(String str) {
        this.username = str;
    }

    public void setX11Cookie(String str) {
        ChannelX11.setCookie(str);
    }

    public void setX11Host(String str) {
        ChannelX11.setHost(str);
    }

    public void setX11Port(int i7) {
        ChannelX11.setPort(i7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0066, code lost:
    
        if (r14.close != false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006c, code lost:
    
        if (r14.isConnected() == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006e, code lost:
    
        monitor-enter(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006f, code lost:
    
        r3 = 0;
        r3 = 0;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0074, code lost:
    
        if (r14.rwsize <= 0) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0076, code lost:
    
        r9 = r14.rwsize;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007a, code lost:
    
        if (r9 <= r7) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x007c, code lost:
    
        r9 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x007f, code lost:
    
        if (r9 == r7) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0081, code lost:
    
        r15 = (int) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0084, code lost:
    
        if (r12.c2scipher == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0086, code lost:
    
        r2 = r12.c2scipher_size;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0089, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x008b, code lost:
    
        r2 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x008d, code lost:
    
        r4 = r12.c2smac;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x008f, code lost:
    
        if (r4 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0091, code lost:
    
        r3 = r4.getBlockSize();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0095, code lost:
    
        r3 = r13.shift(r15, r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0099, code lost:
    
        r15 = r13.buffer.getCommand();
        r2 = r14.getRecipient();
        r14.rwsize -= r9;
        r11 = r3;
        r3 = r15;
        r15 = (int) (r7 - r9);
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00af, code lost:
    
        r2 = -1;
        r4 = 0;
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b2, code lost:
    
        monitor-exit(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b3, code lost:
    
        if (r5 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b5, code lost:
    
        _write(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b8, code lost:
    
        if (r15 != 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ba, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00bb, code lost:
    
        r13.unshift(r3, r2, r4, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00be, code lost:
    
        monitor-enter(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c1, code lost:
    
        if (r12.in_kex == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c3, code lost:
    
        monitor-exit(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00c6, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00c8, code lost:
    
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00cd, code lost:
    
        if (r14.rwsize < r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00cf, code lost:
    
        r14.rwsize -= r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00d4, code lost:
    
        monitor-exit(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00d9, code lost:
    
        monitor-exit(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00dd, code lost:
    
        throw r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00df, code lost:
    
        throw r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00e7, code lost:
    
        throw new java.io.IOException("channel is broken");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void write(com.jcraft.jsch.Packet r13, com.jcraft.jsch.Channel r14, int r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.write(com.jcraft.jsch.Packet, com.jcraft.jsch.Channel, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x02d2, code lost:
    
        if (com.jcraft.jsch.JSch.getLogger().isEnabled(1) == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02d4, code lost:
    
        r3 = "Authentications that can continue: ";
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02d7, code lost:
    
        if (r12 >= r10.length) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02d9, code lost:
    
        r3 = r3 + r10[r12];
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02ed, code lost:
    
        if (r12 >= r10.length) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02ef, code lost:
    
        r3 = r3 + ",";
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0306, code lost:
    
        com.jcraft.jsch.JSch.getLogger().log(1, r3);
        com.jcraft.jsch.JSch.getLogger().log(1, "Next authentication method: " + r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x033a, code lost:
    
        if (getConfig("userauth." + r15) == null) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x033c, code lost:
    
        r3 = (com.jcraft.jsch.UserAuth) java.lang.Class.forName(getConfig("userauth." + r15)).newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0364, code lost:
    
        if (com.jcraft.jsch.JSch.getLogger().isEnabled(2) != false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0366, code lost:
    
        com.jcraft.jsch.JSch.getLogger().log(2, "failed to load " + r15 + " method");
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0383, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0384, code lost:
    
        if (r3 == null) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0386, code lost:
    
        r8 = r3.start(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x038a, code lost:
    
        if (r8 == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0394, code lost:
    
        if (com.jcraft.jsch.JSch.getLogger().isEnabled(1) == false) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0396, code lost:
    
        com.jcraft.jsch.JSch.getLogger().log(1, "Authentication succeeded (" + r15 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x03b4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03b7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x03ba, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x03bd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x03c0, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x03ca, code lost:
    
        if (com.jcraft.jsch.JSch.getLogger().isEnabled(2) != false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03cc, code lost:
    
        com.jcraft.jsch.JSch.getLogger().log(2, "an exception during authentication\n" + r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x03e8, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03ea, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x03eb, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03ec, code lost:
    
        r3 = r0.getMethods();
        r7 = com.jcraft.jsch.Util.split(r3, ",");
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03fa, code lost:
    
        if (r9.equals(r3) == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03fc, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x03fe, code lost:
    
        r12 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03ff, code lost:
    
        r9 = r3;
        r6 = 0;
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0405, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x04f0, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x04f1, code lost:
    
        r16.in_kex = false;
        r16.in_prompt = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x04f7, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void connect(int r17) throws com.jcraft.jsch.JSchException {
        /*
            Method dump skipped, instruction units count: 1503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.Session.connect(int):void");
    }

    public void delPortForwardingL(String str, int i7) throws JSchException {
        PortWatcher.delPort(this, str, i7);
    }

    public void delPortForwardingR(String str, int i7) throws JSchException {
        ChannelForwardedTCPIP.delPort(this, str, i7);
    }

    public void setConfig(Hashtable hashtable) {
        synchronized (this.lock) {
            try {
                if (this.config == null) {
                    this.config = new Hashtable();
                }
                Enumeration enumerationKeys = hashtable.keys();
                while (enumerationKeys.hasMoreElements()) {
                    String str = (String) enumerationKeys.nextElement();
                    this.config.put(str, (String) hashtable.get(str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setPassword(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            this.password = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public int setPortForwardingL(String str, int i7, String str2, int i8) throws JSchException {
        return setPortForwardingL(str, i7, str2, i8, null);
    }

    public void setPortForwardingR(String str, int i7, String str2, int i8) throws JSchException {
        setPortForwardingR(str, i7, str2, i8, null);
    }

    public int setPortForwardingL(String str, int i7, String str2, int i8, ServerSocketFactory serverSocketFactory) throws JSchException {
        return setPortForwardingL(str, i7, str2, i8, serverSocketFactory, 0);
    }

    public void setPortForwardingR(int i7, String str, int i8, SocketFactory socketFactory) throws JSchException {
        setPortForwardingR(null, i7, str, i8, socketFactory);
    }

    public int setPortForwardingL(String str, int i7, String str2, int i8, ServerSocketFactory serverSocketFactory, int i9) throws JSchException {
        PortWatcher portWatcherAddPort = PortWatcher.addPort(this, str, i7, str2, i8, serverSocketFactory);
        portWatcherAddPort.setConnectTimeout(i9);
        Thread thread = new Thread(portWatcherAddPort);
        thread.setName("PortWatcher Thread for " + str2);
        boolean z7 = this.daemon_thread;
        if (z7) {
            thread.setDaemon(z7);
        }
        thread.start();
        return portWatcherAddPort.lport;
    }

    public void setPortForwardingR(String str, int i7, String str2, int i8, SocketFactory socketFactory) throws JSchException {
        ChannelForwardedTCPIP.addPort(this, str, i7, _setPortForwardingR(str, i7), str2, i8, socketFactory);
    }

    public void setPortForwardingR(int i7, String str) throws JSchException {
        setPortForwardingR((String) null, i7, str, (Object[]) null);
    }

    public void setPortForwardingR(int i7, String str, Object[] objArr) throws JSchException {
        setPortForwardingR((String) null, i7, str, objArr);
    }

    public void setPortForwardingR(String str, int i7, String str2, Object[] objArr) throws JSchException {
        ChannelForwardedTCPIP.addPort(this, str, i7, _setPortForwardingR(str, i7), str2, objArr);
    }

    public void setConfig(String str, String str2) {
        synchronized (this.lock) {
            try {
                if (this.config == null) {
                    this.config = new Hashtable();
                }
                this.config.put(str, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int setPortForwardingR(String str) throws JSchException {
        Forwarding forwarding = parseForwarding(str);
        int i_setPortForwardingR = _setPortForwardingR(forwarding.bind_address, forwarding.port);
        ChannelForwardedTCPIP.addPort(this, forwarding.bind_address, forwarding.port, i_setPortForwardingR, forwarding.host, forwarding.hostport, null);
        return i_setPortForwardingR;
    }

    public int setPortForwardingL(String str) throws JSchException {
        Forwarding forwarding = parseForwarding(str);
        return setPortForwardingL(forwarding.bind_address, forwarding.port, forwarding.host, forwarding.hostport);
    }

    public void write(Packet packet) throws Exception {
        long timeout = getTimeout();
        while (this.in_kex) {
            if (timeout > 0 && System.currentTimeMillis() - this.kex_start_time > timeout && !this.in_prompt) {
                throw new JSchException("timeout in waiting for rekeying process.");
            }
            byte command = packet.buffer.getCommand();
            if (command == 20 || command == 21 || command == 30 || command == 31 || command == 31 || command == 32 || command == 33 || command == 34 || command == 1) {
                break;
            } else {
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException unused) {
                }
            }
        }
        _write(packet);
    }
}
