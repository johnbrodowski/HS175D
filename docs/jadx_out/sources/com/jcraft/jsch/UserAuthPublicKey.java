package com.jcraft.jsch;

import com.jcraft.jsch.IdentityRepository;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
class UserAuthPublicKey extends UserAuth {
    UserAuthPublicKey() {
    }

    @Override // com.jcraft.jsch.UserAuth
    public boolean start(Session session) throws Exception {
        byte[] bArrStr2byte;
        byte[] bArr;
        int command;
        super.start(session);
        Vector identities = session.getIdentityRepository().getIdentities();
        synchronized (identities) {
            try {
                if (identities.size() <= 0) {
                    return false;
                }
                byte[] bArrStr2byte2 = Util.str2byte(this.username);
                for (int i7 = 0; i7 < identities.size(); i7++) {
                    if (session.auth_failures >= session.max_auth_tries) {
                        return false;
                    }
                    Identity identity = (Identity) identities.elementAt(i7);
                    byte[] publicKeyBlob = identity.getPublicKeyBlob();
                    if (publicKeyBlob != null) {
                        this.packet.reset();
                        this.buf.putByte((byte) 50);
                        this.buf.putString(bArrStr2byte2);
                        this.buf.putString(Util.str2byte("ssh-connection"));
                        this.buf.putString(Util.str2byte("publickey"));
                        this.buf.putByte((byte) 0);
                        this.buf.putString(Util.str2byte(identity.getAlgName()));
                        this.buf.putString(publicKeyBlob);
                        session.write(this.packet);
                        while (true) {
                            Buffer buffer = session.read(this.buf);
                            this.buf = buffer;
                            command = buffer.getCommand() & 255;
                            if (command == 60 || command == 51 || command != 53) {
                                break;
                            }
                            this.buf.getInt();
                            this.buf.getByte();
                            this.buf.getByte();
                            byte[] string = this.buf.getString();
                            this.buf.getString();
                            String strByte2str = Util.byte2str(string);
                            UserInfo userInfo = this.userinfo;
                            if (userInfo != null) {
                                userInfo.showMessage(strByte2str);
                            }
                        }
                        if (command != 60) {
                        }
                    }
                    int i8 = 5;
                    while (true) {
                        if (identity.isEncrypted()) {
                            if (this.userinfo == null) {
                                throw new JSchException("USERAUTH fail");
                            }
                            if (identity.isEncrypted()) {
                                if (!this.userinfo.promptPassphrase("Passphrase for " + identity.getName())) {
                                    throw new JSchAuthCancelException("publickey");
                                }
                            }
                            String passphrase = this.userinfo.getPassphrase();
                            bArrStr2byte = passphrase != null ? Util.str2byte(passphrase) : null;
                            if ((!identity.isEncrypted() && bArrStr2byte == null) || !identity.setPassphrase(bArrStr2byte)) {
                                Util.bzero(bArrStr2byte);
                                i8--;
                                if (i8 == 0) {
                                    bArr = null;
                                    break;
                                }
                            } else {
                                if (bArrStr2byte != null && (session.getIdentityRepository() instanceof IdentityRepository.Wrapper)) {
                                    ((IdentityRepository.Wrapper) session.getIdentityRepository()).check();
                                }
                                bArr = bArrStr2byte;
                            }
                        }
                        if (!identity.isEncrypted()) {
                        }
                        if (bArrStr2byte != null) {
                            ((IdentityRepository.Wrapper) session.getIdentityRepository()).check();
                        }
                        bArr = bArrStr2byte;
                    }
                    Util.bzero(bArr);
                    if (!identity.isEncrypted()) {
                        if (publicKeyBlob == null) {
                            publicKeyBlob = identity.getPublicKeyBlob();
                        }
                        if (publicKeyBlob != null) {
                            this.packet.reset();
                            this.buf.putByte((byte) 50);
                            this.buf.putString(bArrStr2byte2);
                            this.buf.putString(Util.str2byte("ssh-connection"));
                            this.buf.putString(Util.str2byte("publickey"));
                            this.buf.putByte((byte) 1);
                            this.buf.putString(Util.str2byte(identity.getAlgName()));
                            this.buf.putString(publicKeyBlob);
                            byte[] sessionId = session.getSessionId();
                            int length = sessionId.length;
                            int i9 = length + 4;
                            byte[] bArr2 = new byte[(this.buf.index + i9) - 5];
                            bArr2[0] = (byte) (length >>> 24);
                            bArr2[1] = (byte) (length >>> 16);
                            bArr2[2] = (byte) (length >>> 8);
                            bArr2[3] = (byte) length;
                            System.arraycopy(sessionId, 0, bArr2, 4, length);
                            Buffer buffer2 = this.buf;
                            System.arraycopy(buffer2.buffer, 5, bArr2, i9, buffer2.index - 5);
                            byte[] signature = identity.getSignature(bArr2);
                            if (signature != null) {
                                this.buf.putString(signature);
                                session.write(this.packet);
                                while (true) {
                                    Buffer buffer3 = session.read(this.buf);
                                    this.buf = buffer3;
                                    int command2 = buffer3.getCommand() & 255;
                                    if (command2 == 52) {
                                        return true;
                                    }
                                    if (command2 == 53) {
                                        this.buf.getInt();
                                        this.buf.getByte();
                                        this.buf.getByte();
                                        byte[] string2 = this.buf.getString();
                                        this.buf.getString();
                                        String strByte2str2 = Util.byte2str(string2);
                                        UserInfo userInfo2 = this.userinfo;
                                        if (userInfo2 != null) {
                                            userInfo2.showMessage(strByte2str2);
                                        }
                                    } else if (command2 == 51) {
                                        this.buf.getInt();
                                        this.buf.getByte();
                                        this.buf.getByte();
                                        byte[] string3 = this.buf.getString();
                                        if (this.buf.getByte() != 0) {
                                            throw new JSchPartialAuthException(Util.byte2str(string3));
                                        }
                                        session.auth_failures++;
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                    }
                }
                return false;
            } finally {
            }
        }
    }
}
