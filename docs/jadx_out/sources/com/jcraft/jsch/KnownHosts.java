package com.jcraft.jsch;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class KnownHosts implements HostKeyRepository {
    private static final String _known_hosts = "known_hosts";
    private MAC hmacsha1;
    private JSch jsch;
    private String known_hosts = null;
    private Vector pool;
    private static final byte[] space = {32};
    private static final byte[] cr = Util.str2byte("\n");

    class HashedHostKey extends HostKey {
        private static final String HASH_DELIM = "|";
        private static final String HASH_MAGIC = "|1|";
        byte[] hash;
        private boolean hashed;
        byte[] salt;

        HashedHostKey(KnownHosts knownHosts, String str, byte[] bArr) throws JSchException {
            this(knownHosts, str, 0, bArr);
        }

        void hash() {
            if (this.hashed) {
                return;
            }
            MAC hmacsha1 = KnownHosts.this.getHMACSHA1();
            if (this.salt == null) {
                Random random = Session.random;
                synchronized (random) {
                    byte[] bArr = new byte[hmacsha1.getBlockSize()];
                    this.salt = bArr;
                    random.fill(bArr, 0, bArr.length);
                }
            }
            try {
                synchronized (hmacsha1) {
                    hmacsha1.init(this.salt);
                    byte[] bArrStr2byte = Util.str2byte(this.host);
                    hmacsha1.update(bArrStr2byte, 0, bArrStr2byte.length);
                    byte[] bArr2 = new byte[hmacsha1.getBlockSize()];
                    this.hash = bArr2;
                    hmacsha1.doFinal(bArr2, 0);
                }
            } catch (Exception unused) {
            }
            StringBuilder sb = new StringBuilder();
            sb.append(HASH_MAGIC);
            byte[] bArr3 = this.salt;
            sb.append(Util.byte2str(Util.toBase64(bArr3, 0, bArr3.length)));
            sb.append(HASH_DELIM);
            byte[] bArr4 = this.hash;
            sb.append(Util.byte2str(Util.toBase64(bArr4, 0, bArr4.length)));
            this.host = sb.toString();
            this.hashed = true;
        }

        boolean isHashed() {
            return this.hashed;
        }

        @Override // com.jcraft.jsch.HostKey
        boolean isMatched(String str) {
            boolean zArray_equals;
            if (!this.hashed) {
                return super.isMatched(str);
            }
            MAC hmacsha1 = KnownHosts.this.getHMACSHA1();
            try {
                synchronized (hmacsha1) {
                    hmacsha1.init(this.salt);
                    byte[] bArrStr2byte = Util.str2byte(str);
                    hmacsha1.update(bArrStr2byte, 0, bArrStr2byte.length);
                    byte[] bArr = new byte[hmacsha1.getBlockSize()];
                    hmacsha1.doFinal(bArr, 0);
                    zArray_equals = Util.array_equals(this.hash, bArr);
                }
                return zArray_equals;
            } catch (Exception e8) {
                System.out.println(e8);
                return false;
            }
        }

        HashedHostKey(KnownHosts knownHosts, String str, int i7, byte[] bArr) throws JSchException {
            this("", str, i7, bArr, null);
        }

        HashedHostKey(String str, String str2, int i7, byte[] bArr, String str3) throws JSchException {
            super(str, str2, i7, bArr, str3);
            this.hashed = false;
            this.salt = null;
            this.hash = null;
            if (!this.host.startsWith(HASH_MAGIC) || this.host.substring(3).indexOf(HASH_DELIM) <= 0) {
                return;
            }
            String strSubstring = this.host.substring(3);
            String strSubstring2 = strSubstring.substring(0, strSubstring.indexOf(HASH_DELIM));
            String strSubstring3 = strSubstring.substring(strSubstring.indexOf(HASH_DELIM) + 1);
            this.salt = Util.fromBase64(Util.str2byte(strSubstring2), 0, strSubstring2.length());
            byte[] bArrFromBase64 = Util.fromBase64(Util.str2byte(strSubstring3), 0, strSubstring3.length());
            this.hash = bArrFromBase64;
            if (this.salt.length == 20 && bArrFromBase64.length == 20) {
                this.hashed = true;
            } else {
                this.salt = null;
                this.hash = null;
            }
        }
    }

    KnownHosts(JSch jSch) {
        this.pool = null;
        this.hmacsha1 = null;
        this.jsch = jSch;
        this.hmacsha1 = getHMACSHA1();
        this.pool = new Vector();
    }

    private void addInvalidLine(String str) throws JSchException {
        this.pool.addElement(new HostKey(str, 6, null));
    }

    private String deleteSubString(String str, String str2) {
        int length = str2.length();
        int length2 = str.length();
        int i7 = 0;
        while (i7 < length2) {
            int iIndexOf = str.indexOf(44, i7);
            if (iIndexOf == -1) {
                break;
            }
            if (str2.equals(str.substring(i7, iIndexOf))) {
                return str.substring(0, i7) + str.substring(iIndexOf + 1);
            }
            i7 = iIndexOf + 1;
        }
        if (str.endsWith(str2) && length2 - i7 == length) {
            return str.substring(0, length == length2 ? 0 : (length2 - length) - 1);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MAC getHMACSHA1() {
        if (this.hmacsha1 == null) {
            try {
                this.hmacsha1 = (MAC) Class.forName(JSch.getConfig("hmac-sha1")).newInstance();
            } catch (Exception e8) {
                System.err.println("hmacsha1: " + e8);
            }
        }
        return this.hmacsha1;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void add(HostKey hostKey, UserInfo userInfo) {
        boolean z7;
        int i7 = hostKey.type;
        String host = hostKey.getHost();
        synchronized (this.pool) {
            z7 = false;
            for (int i8 = 0; i8 < this.pool.size(); i8++) {
                try {
                    ((HostKey) this.pool.elementAt(i8)).isMatched(host);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.pool.addElement(hostKey);
        String knownHostsRepositoryID = getKnownHostsRepositoryID();
        if (knownHostsRepositoryID != null) {
            File file = new File(Util.checkTilde(knownHostsRepositoryID));
            if (file.exists()) {
                z7 = true;
            } else if (userInfo != null) {
                boolean zPromptYesNo = userInfo.promptYesNo(knownHostsRepositoryID + " does not exist.\nAre you sure you want to create it?");
                File parentFile = file.getParentFile();
                if (zPromptYesNo && parentFile != null && !parentFile.exists()) {
                    zPromptYesNo = userInfo.promptYesNo("The parent directory " + parentFile + " does not exist.\nAre you sure you want to create it?");
                    if (zPromptYesNo) {
                        if (parentFile.mkdirs()) {
                            userInfo.showMessage(parentFile + " has been succesfully created.\nPlease check its access permission.");
                        } else {
                            userInfo.showMessage(parentFile + " has not been created.");
                            zPromptYesNo = false;
                        }
                    }
                }
                if (parentFile != null) {
                    z7 = zPromptYesNo;
                }
            }
            if (z7) {
                try {
                    sync(knownHostsRepositoryID);
                } catch (Exception e8) {
                    System.err.println("sync known_hosts: " + e8);
                }
            }
        }
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public int check(String str, byte[] bArr) {
        if (str == null) {
            return 1;
        }
        try {
            HostKey hostKey = new HostKey(str, 0, bArr);
            synchronized (this.pool) {
                int i7 = 1;
                for (int i8 = 0; i8 < this.pool.size(); i8++) {
                    try {
                        HostKey hostKey2 = (HostKey) this.pool.elementAt(i8);
                        if (hostKey2.isMatched(str) && hostKey2.type == hostKey.type) {
                            if (Util.array_equals(hostKey2.key, bArr)) {
                                return 0;
                            }
                            i7 = 2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return (i7 == 1 && str.startsWith("[") && str.indexOf("]:") > 1) ? check(str.substring(1, str.indexOf("]:")), bArr) : i7;
            }
        } catch (JSchException unused) {
            return 1;
        }
    }

    HostKey createHashedHostKey(String str, byte[] bArr) throws JSchException {
        HashedHostKey hashedHostKey = new HashedHostKey(this, str, bArr);
        hashedHostKey.hash();
        return hashedHostKey;
    }

    void dump(OutputStream outputStream) throws IOException {
        try {
            synchronized (this.pool) {
                for (int i7 = 0; i7 < this.pool.size(); i7++) {
                    try {
                        HostKey hostKey = (HostKey) this.pool.elementAt(i7);
                        String marker = hostKey.getMarker();
                        String host = hostKey.getHost();
                        String type = hostKey.getType();
                        String comment = hostKey.getComment();
                        if (type.equals("UNKNOWN")) {
                            outputStream.write(Util.str2byte(host));
                            outputStream.write(cr);
                        } else {
                            if (marker.length() != 0) {
                                outputStream.write(Util.str2byte(marker));
                                outputStream.write(space);
                            }
                            outputStream.write(Util.str2byte(host));
                            byte[] bArr = space;
                            outputStream.write(bArr);
                            outputStream.write(Util.str2byte(type));
                            outputStream.write(bArr);
                            outputStream.write(Util.str2byte(hostKey.getKey()));
                            if (comment != null) {
                                outputStream.write(bArr);
                                outputStream.write(Util.str2byte(comment));
                            }
                            outputStream.write(cr);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Exception e8) {
            System.err.println(e8);
        }
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public HostKey[] getHostKey() {
        return getHostKey(null, null);
    }

    String getKnownHostsFile() {
        return this.known_hosts;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public String getKnownHostsRepositoryID() {
        return this.known_hosts;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void remove(String str, String str2) {
        remove(str, str2, null);
    }

    void setKnownHosts(String str) throws JSchException {
        try {
            this.known_hosts = str;
            setKnownHosts(new FileInputStream(Util.checkTilde(str)));
        } catch (FileNotFoundException unused) {
        }
    }

    protected void sync() throws IOException {
        String str = this.known_hosts;
        if (str != null) {
            sync(str);
        }
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public HostKey[] getHostKey(String str, String str2) {
        HostKey[] hostKeyArr;
        synchronized (this.pool) {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i7 = 0; i7 < this.pool.size(); i7++) {
                    HostKey hostKey = (HostKey) this.pool.elementAt(i7);
                    if (hostKey.type != 6 && (str == null || (hostKey.isMatched(str) && (str2 == null || hostKey.getType().equals(str2))))) {
                        arrayList.add(hostKey);
                    }
                }
                int size = arrayList.size();
                hostKeyArr = new HostKey[size];
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    hostKeyArr[i8] = (HostKey) arrayList.get(i8);
                }
                if (str != null && str.startsWith("[") && str.indexOf("]:") > 1) {
                    HostKey[] hostKey2 = getHostKey(str.substring(1, str.indexOf("]:")), str2);
                    if (hostKey2.length > 0) {
                        HostKey[] hostKeyArr2 = new HostKey[hostKey2.length + size];
                        System.arraycopy(hostKeyArr, 0, hostKeyArr2, 0, size);
                        System.arraycopy(hostKey2, 0, hostKeyArr2, size, hostKey2.length);
                        hostKeyArr = hostKeyArr2;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hostKeyArr;
    }

    @Override // com.jcraft.jsch.HostKeyRepository
    public void remove(String str, String str2, byte[] bArr) {
        boolean z7;
        synchronized (this.pool) {
            z7 = false;
            for (int i7 = 0; i7 < this.pool.size(); i7++) {
                try {
                    HostKey hostKey = (HostKey) this.pool.elementAt(i7);
                    if (str == null || (hostKey.isMatched(str) && (str2 == null || (hostKey.getType().equals(str2) && (bArr == null || Util.array_equals(bArr, hostKey.key)))))) {
                        String host = hostKey.getHost();
                        if (host.equals(str) || ((hostKey instanceof HashedHostKey) && ((HashedHostKey) hostKey).isHashed())) {
                            this.pool.removeElement(hostKey);
                        } else {
                            hostKey.host = deleteSubString(host, str);
                        }
                        z7 = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z7) {
            try {
                sync();
            } catch (Exception unused) {
            }
        }
    }

    protected synchronized void sync(String str) throws IOException {
        if (str == null) {
            return;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(Util.checkTilde(str));
        dump(fileOutputStream);
        fileOutputStream.close();
    }

    void setKnownHosts(InputStream inputStream) throws JSchException {
        int iName2type;
        String string;
        String string2;
        this.pool.removeAllElements();
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    byte[] bArr2 = bArr;
                    int i7 = 0;
                    while (true) {
                        int i8 = inputStream.read();
                        iName2type = -1;
                        if (i8 == -1) {
                            if (i7 == 0) {
                                try {
                                    inputStream.close();
                                    return;
                                } catch (IOException e8) {
                                    throw new JSchException(e8.toString(), e8);
                                }
                            }
                        } else if (i8 != 13) {
                            if (i8 == 10) {
                                break;
                            }
                            if (bArr2.length <= i7) {
                                if (i7 > 10240) {
                                    break;
                                }
                                byte[] bArr3 = new byte[bArr2.length * 2];
                                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                                bArr2 = bArr3;
                            }
                            int i9 = i7 + 1;
                            bArr2[i7] = (byte) i8;
                            i7 = i9;
                        }
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 >= i7) {
                            break;
                        }
                        byte b8 = bArr2[i10];
                        if (b8 != 32 && b8 != 9) {
                            if (b8 == 35) {
                                addInvalidLine(Util.byte2str(bArr2, 0, i7));
                            }
                        }
                        i10++;
                    }
                    if (i10 >= i7) {
                        addInvalidLine(Util.byte2str(bArr2, 0, i7));
                    } else {
                        stringBuffer.setLength(0);
                        while (i10 < i7) {
                            int i11 = i10 + 1;
                            byte b9 = bArr2[i10];
                            if (b9 != 32 && b9 != 9) {
                                stringBuffer.append((char) b9);
                                i10 = i11;
                            }
                            i10 = i11;
                            break;
                        }
                        String string3 = stringBuffer.toString();
                        if (i10 < i7 && string3.length() != 0) {
                            while (i10 < i7) {
                                byte b10 = bArr2[i10];
                                if (b10 != 32 && b10 != 9) {
                                    break;
                                } else {
                                    i10++;
                                }
                            }
                            if (string3.charAt(0) != '@') {
                                string = string3;
                                string3 = "";
                            } else {
                                stringBuffer.setLength(0);
                                while (i10 < i7) {
                                    int i12 = i10 + 1;
                                    byte b11 = bArr2[i10];
                                    if (b11 != 32 && b11 != 9) {
                                        stringBuffer.append((char) b11);
                                        i10 = i12;
                                    }
                                    i10 = i12;
                                    break;
                                }
                                string = stringBuffer.toString();
                                if (i10 < i7 && string.length() != 0) {
                                    while (i10 < i7) {
                                        byte b12 = bArr2[i10];
                                        if (b12 != 32 && b12 != 9) {
                                            break;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                addInvalidLine(Util.byte2str(bArr2, 0, i7));
                            }
                            stringBuffer.setLength(0);
                            while (i10 < i7) {
                                int i13 = i10 + 1;
                                byte b13 = bArr2[i10];
                                if (b13 != 32 && b13 != 9) {
                                    stringBuffer.append((char) b13);
                                    i10 = i13;
                                }
                                i10 = i13;
                                break;
                            }
                            String string4 = stringBuffer.toString();
                            if (HostKey.name2type(string4) != 6) {
                                iName2type = HostKey.name2type(string4);
                            } else {
                                i10 = i7;
                            }
                            int i14 = iName2type;
                            if (i10 >= i7) {
                                addInvalidLine(Util.byte2str(bArr2, 0, i7));
                            } else {
                                while (i10 < i7) {
                                    byte b14 = bArr2[i10];
                                    if (b14 != 32 && b14 != 9) {
                                        break;
                                    } else {
                                        i10++;
                                    }
                                }
                                stringBuffer.setLength(0);
                                while (i10 < i7) {
                                    int i15 = i10 + 1;
                                    byte b15 = bArr2[i10];
                                    if (b15 != 13) {
                                        if (b15 != 10 && b15 != 32 && b15 != 9) {
                                            stringBuffer.append((char) b15);
                                        }
                                        i10 = i15;
                                        break;
                                    }
                                    i10 = i15;
                                }
                                String string5 = stringBuffer.toString();
                                if (string5.length() == 0) {
                                    addInvalidLine(Util.byte2str(bArr2, 0, i7));
                                } else {
                                    while (i10 < i7) {
                                        byte b16 = bArr2[i10];
                                        if (b16 != 32 && b16 != 9) {
                                            break;
                                        } else {
                                            i10++;
                                        }
                                    }
                                    if (i10 < i7) {
                                        stringBuffer.setLength(0);
                                        while (i10 < i7) {
                                            int i16 = i10 + 1;
                                            byte b17 = bArr2[i10];
                                            if (b17 != 13) {
                                                if (b17 == 10) {
                                                    break;
                                                } else {
                                                    stringBuffer.append((char) b17);
                                                }
                                            }
                                            i10 = i16;
                                        }
                                        string2 = stringBuffer.toString();
                                    } else {
                                        string2 = null;
                                    }
                                    this.pool.addElement(new HashedHostKey(string3, string, i14, Util.fromBase64(Util.str2byte(string5), 0, string5.length()), string2));
                                }
                            }
                        } else {
                            addInvalidLine(Util.byte2str(bArr2, 0, i7));
                        }
                    }
                    bArr = bArr2;
                }
            } catch (Exception e9) {
                if (!(e9 instanceof JSchException)) {
                    throw new JSchException(e9.toString(), e9);
                }
                throw ((JSchException) e9);
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
                throw th;
            } catch (IOException e10) {
                throw new JSchException(e10.toString(), e10);
            }
        }
    }
}
