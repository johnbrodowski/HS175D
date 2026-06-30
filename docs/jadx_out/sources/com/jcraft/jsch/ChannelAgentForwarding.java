package com.jcraft.jsch;

import java.io.IOException;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class ChannelAgentForwarding extends Channel {
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 16384;
    private static final int LOCAL_WINDOW_SIZE_MAX = 131072;
    private Buffer mbuf;
    private Buffer rbuf;
    private final byte SSH_AGENTC_REQUEST_RSA_IDENTITIES = 1;
    private final byte SSH_AGENT_RSA_IDENTITIES_ANSWER = 2;
    private final byte SSH_AGENTC_RSA_CHALLENGE = 3;
    private final byte SSH_AGENT_RSA_RESPONSE = 4;
    private final byte SSH_AGENT_FAILURE = 5;
    private final byte SSH_AGENT_SUCCESS = 6;
    private final byte SSH_AGENTC_ADD_RSA_IDENTITY = 7;
    private final byte SSH_AGENTC_REMOVE_RSA_IDENTITY = 8;
    private final byte SSH_AGENTC_REMOVE_ALL_RSA_IDENTITIES = 9;
    private final byte SSH2_AGENTC_REQUEST_IDENTITIES = 11;
    private final byte SSH2_AGENT_IDENTITIES_ANSWER = 12;
    private final byte SSH2_AGENTC_SIGN_REQUEST = 13;
    private final byte SSH2_AGENT_SIGN_RESPONSE = 14;
    private final byte SSH2_AGENTC_ADD_IDENTITY = 17;
    private final byte SSH2_AGENTC_REMOVE_IDENTITY = 18;
    private final byte SSH2_AGENTC_REMOVE_ALL_IDENTITIES = 19;
    private final byte SSH2_AGENT_FAILURE = 30;
    boolean init = true;
    private Buffer wbuf = null;
    private Packet packet = null;

    ChannelAgentForwarding() {
        this.rbuf = null;
        this.mbuf = null;
        setLocalWindowSizeMax(131072);
        setLocalWindowSize(131072);
        setLocalPacketSize(16384);
        this.type = Util.str2byte("auth-agent@openssh.com");
        Buffer buffer = new Buffer();
        this.rbuf = buffer;
        buffer.reset();
        this.mbuf = new Buffer();
        this.connected = true;
    }

    private void send(byte[] bArr) {
        this.packet.reset();
        this.wbuf.putByte((byte) 94);
        this.wbuf.putInt(this.recipient);
        this.wbuf.putInt(bArr.length + 4);
        this.wbuf.putString(bArr);
        try {
            getSession().write(this.packet, this, bArr.length + 4);
        } catch (Exception unused) {
        }
    }

    @Override // com.jcraft.jsch.Channel
    void eof_remote() {
        super.eof_remote();
        eof();
    }

    @Override // com.jcraft.jsch.Channel, java.lang.Runnable
    public void run() {
        try {
            sendOpenConfirmation();
        } catch (Exception unused) {
            this.close = true;
            disconnect();
        }
    }

    @Override // com.jcraft.jsch.Channel
    void write(byte[] bArr, int i7, int i8) throws IOException {
        Identity identity;
        String passphrase;
        if (this.packet == null) {
            this.wbuf = new Buffer(this.rmpsize);
            this.packet = new Packet(this.wbuf);
        }
        this.rbuf.shift();
        Buffer buffer = this.rbuf;
        byte[] bArr2 = buffer.buffer;
        int i9 = 0;
        if (bArr2.length < buffer.index + i8) {
            byte[] bArr3 = new byte[buffer.f6718s + i8];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            this.rbuf.buffer = bArr3;
        }
        this.rbuf.putByte(bArr, i7, i8);
        if (this.rbuf.getInt() > this.rbuf.getLength()) {
            Buffer buffer2 = this.rbuf;
            buffer2.f6718s -= 4;
            return;
        }
        int i10 = this.rbuf.getByte();
        try {
            Session session = getSession();
            IdentityRepository identityRepository = session.getIdentityRepository();
            UserInfo userInfo = session.getUserInfo();
            this.mbuf.reset();
            if (i10 == 11) {
                this.mbuf.putByte((byte) 12);
                Vector identities = identityRepository.getIdentities();
                synchronized (identities) {
                    int i11 = 0;
                    for (int i12 = 0; i12 < identities.size(); i12++) {
                        try {
                            if (((Identity) identities.elementAt(i12)).getPublicKeyBlob() != null) {
                                i11++;
                            }
                        } finally {
                        }
                    }
                    this.mbuf.putInt(i11);
                    while (i9 < identities.size()) {
                        byte[] publicKeyBlob = ((Identity) identities.elementAt(i9)).getPublicKeyBlob();
                        if (publicKeyBlob != null) {
                            this.mbuf.putString(publicKeyBlob);
                            this.mbuf.putString(Util.empty);
                        }
                        i9++;
                    }
                }
            } else if (i10 == 1) {
                this.mbuf.putByte((byte) 2);
                this.mbuf.putInt(0);
            } else if (i10 == 13) {
                byte[] string = this.rbuf.getString();
                byte[] string2 = this.rbuf.getString();
                this.rbuf.getInt();
                Vector identities2 = identityRepository.getIdentities();
                synchronized (identities2) {
                    while (true) {
                        if (i9 >= identities2.size()) {
                            identity = null;
                            break;
                        }
                        identity = (Identity) identities2.elementAt(i9);
                        if (identity.getPublicKeyBlob() != null && Util.array_equals(string, identity.getPublicKeyBlob())) {
                            if (identity.isEncrypted()) {
                                if (userInfo != null) {
                                    while (identity.isEncrypted()) {
                                        if (userInfo.promptPassphrase("Passphrase for " + identity.getName()) && (passphrase = userInfo.getPassphrase()) != null) {
                                            try {
                                                if (identity.setPassphrase(Util.str2byte(passphrase))) {
                                                    break;
                                                }
                                            } catch (JSchException unused) {
                                            }
                                        }
                                    }
                                }
                            }
                            if (!identity.isEncrypted()) {
                                break;
                            }
                        }
                        i9++;
                    }
                }
                byte[] signature = identity != null ? identity.getSignature(string2) : null;
                if (signature == null) {
                    this.mbuf.putByte((byte) 30);
                } else {
                    this.mbuf.putByte((byte) 14);
                    this.mbuf.putString(signature);
                }
            } else if (i10 == 18) {
                identityRepository.remove(this.rbuf.getString());
                this.mbuf.putByte((byte) 6);
            } else if (i10 == 9) {
                this.mbuf.putByte((byte) 6);
            } else if (i10 == 19) {
                identityRepository.removeAll();
                this.mbuf.putByte((byte) 6);
            } else if (i10 == 17) {
                byte[] bArr4 = new byte[this.rbuf.getLength()];
                this.rbuf.getByte(bArr4);
                this.mbuf.putByte(identityRepository.add(bArr4) ? (byte) 6 : (byte) 5);
            } else {
                Buffer buffer3 = this.rbuf;
                buffer3.skip(buffer3.getLength() - 1);
                this.mbuf.putByte((byte) 5);
            }
            byte[] bArr5 = new byte[this.mbuf.getLength()];
            this.mbuf.getByte(bArr5);
            send(bArr5);
        } catch (JSchException e8) {
            throw new IOException(e8.toString());
        }
    }
}
