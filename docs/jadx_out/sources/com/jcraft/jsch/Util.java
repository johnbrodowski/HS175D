package com.jcraft.jsch;

import androidx.exifinterface.media.ExifInterface;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import java.util.Vector;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
class Util {
    private static final byte[] b64 = str2byte("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=");
    private static String[] chars = {"0", "1", ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "a", "b", "c", "d", "e", "f"};
    static final byte[] empty = str2byte("");

    Util() {
    }

    static boolean array_equals(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        if (length != bArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 < length; i7++) {
            if (bArr[i7] != bArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    static String byte2str(byte[] bArr, String str) {
        return byte2str(bArr, 0, bArr.length, str);
    }

    static void bzero(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr[i7] = 0;
        }
    }

    static String checkTilde(String str) {
        try {
            return str.startsWith("~") ? str.replace("~", System.getProperty("user.home")) : str;
        } catch (SecurityException unused) {
            return str;
        }
    }

    static Socket createSocket(final String str, final int i7, int i8) throws JSchException {
        String str2;
        if (i8 == 0) {
            try {
                return new Socket(str, i7);
            } catch (Exception e8) {
                throw new JSchException(e8.toString(), e8);
            }
        }
        final Socket[] socketArr = new Socket[1];
        final Exception[] excArr = new Exception[1];
        Thread thread = new Thread(new Runnable() { // from class: com.jcraft.jsch.Util.1
            @Override // java.lang.Runnable
            public void run() {
                Socket[] socketArr2 = socketArr;
                socketArr2[0] = null;
                try {
                    socketArr2[0] = new Socket(str, i7);
                } catch (Exception e9) {
                    excArr[0] = e9;
                    Socket socket = socketArr[0];
                    if (socket != null && socket.isConnected()) {
                        try {
                            socketArr[0].close();
                        } catch (Exception unused) {
                        }
                    }
                    socketArr[0] = null;
                }
            }
        });
        thread.setName("Opening Socket " + str);
        thread.start();
        try {
            thread.join(i8);
            str2 = "timeout: ";
        } catch (InterruptedException unused) {
            str2 = "";
        }
        Socket socket = socketArr[0];
        if (socket != null && socket.isConnected()) {
            return socketArr[0];
        }
        String string = str2 + "socket is not established";
        Exception exc = excArr[0];
        if (exc != null) {
            string = exc.toString();
        }
        thread.interrupt();
        throw new JSchException(string, excArr[0]);
    }

    static String diffString(String str, String[] strArr) {
        String[] strArrSplit = split(str, ",");
        String str2 = null;
        for (int i7 = 0; i7 < strArrSplit.length; i7++) {
            int i8 = 0;
            while (true) {
                if (i8 < strArr.length) {
                    if (strArrSplit[i7].equals(strArr[i8])) {
                        break;
                    }
                    i8++;
                } else if (str2 == null) {
                    str2 = strArrSplit[i7];
                } else {
                    str2 = str2 + "," + strArrSplit[i7];
                }
            }
        }
        return str2;
    }

    static byte[] fromBase64(byte[] bArr, int i7, int i8) throws JSchException {
        try {
            byte[] bArr2 = new byte[i8];
            int i9 = i7;
            int i10 = 0;
            while (true) {
                if (i9 >= i7 + i8) {
                    break;
                }
                int i11 = i9 + 1;
                bArr2[i10] = (byte) ((val(bArr[i9]) << 2) | ((val(bArr[i11]) & 48) >>> 4));
                int i12 = i9 + 2;
                if (bArr[i12] == 61) {
                    i10++;
                    break;
                }
                bArr2[i10 + 1] = (byte) (((val(bArr[i11]) & 15) << 4) | ((val(bArr[i12]) & 60) >>> 2));
                int i13 = i9 + 3;
                if (bArr[i13] == 61) {
                    i10 += 2;
                    break;
                }
                bArr2[i10 + 2] = (byte) (((val(bArr[i12]) & 3) << 6) | (val(bArr[i13]) & Utf8.REPLACEMENT_BYTE));
                i10 += 3;
                i9 += 4;
            }
            byte[] bArr3 = new byte[i10];
            System.arraycopy(bArr2, 0, bArr3, 0, i10);
            return bArr3;
        } catch (ArrayIndexOutOfBoundsException e8) {
            throw new JSchException("fromBase64: invalid base64 data", e8);
        }
    }

    static byte[] fromFile(String str) throws IOException {
        String strCheckTilde = checkTilde(str);
        File file = new File(strCheckTilde);
        FileInputStream fileInputStream = new FileInputStream(strCheckTilde);
        try {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            int i7 = 0;
            while (true) {
                int i8 = fileInputStream.read(bArr, i7, length - i7);
                if (i8 <= 0) {
                    fileInputStream.close();
                    return bArr;
                }
                i7 += i8;
            }
        } finally {
            fileInputStream.close();
        }
    }

    static String getFingerPrint(HASH hash, byte[] bArr) {
        try {
            hash.init();
            int i7 = 0;
            hash.update(bArr, 0, bArr.length);
            byte[] bArrDigest = hash.digest();
            StringBuffer stringBuffer = new StringBuffer();
            while (i7 < bArrDigest.length) {
                byte b8 = bArrDigest[i7];
                stringBuffer.append(chars[((b8 & 255) >>> 4) & 15]);
                stringBuffer.append(chars[b8 & 15]);
                i7++;
                if (i7 < bArrDigest.length) {
                    stringBuffer.append(":");
                }
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "???";
        }
    }

    static boolean glob(byte[] bArr, byte[] bArr2) {
        return glob0(bArr, 0, bArr2, 0);
    }

    private static boolean glob0(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (bArr2.length <= 0 || bArr2[0] != 46) {
            return glob(bArr, i7, bArr2, i8);
        }
        if (bArr.length <= 0 || bArr[0] != 46) {
            return false;
        }
        if (bArr.length == 2 && bArr[1] == 42) {
            return true;
        }
        return glob(bArr, i7 + 1, bArr2, i8 + 1);
    }

    static String quote(String str) {
        byte[] bArrStr2byte = str2byte(str);
        int i7 = 0;
        int i8 = 0;
        for (byte b8 : bArrStr2byte) {
            if (b8 == 92 || b8 == 63 || b8 == 42) {
                i8++;
            }
        }
        if (i8 == 0) {
            return str;
        }
        byte[] bArr = new byte[bArrStr2byte.length + i8];
        int i9 = 0;
        while (i7 < bArrStr2byte.length) {
            byte b9 = bArrStr2byte[i7];
            if (b9 == 92 || b9 == 63 || b9 == 42) {
                bArr[i9] = 92;
                i9++;
            }
            bArr[i9] = b9;
            i7++;
            i9++;
        }
        return byte2str(bArr);
    }

    private static int skipUTF8Char(byte b8) {
        if (((byte) (b8 & 128)) == 0) {
            return 1;
        }
        if (((byte) (b8 & 224)) == -64) {
            return 2;
        }
        return ((byte) (b8 & 240)) == -32 ? 3 : 1;
    }

    static String[] split(String str, String str2) {
        if (str == null) {
            return null;
        }
        byte[] bArrStr2byte = str2byte(str);
        Vector vector = new Vector();
        int i7 = 0;
        while (true) {
            int iIndexOf = str.indexOf(str2, i7);
            if (iIndexOf < 0) {
                break;
            }
            vector.addElement(byte2str(bArrStr2byte, i7, iIndexOf - i7));
            i7 = iIndexOf + 1;
        }
        vector.addElement(byte2str(bArrStr2byte, i7, bArrStr2byte.length - i7));
        int size = vector.size();
        String[] strArr = new String[size];
        for (int i8 = 0; i8 < size; i8++) {
            strArr[i8] = (String) vector.elementAt(i8);
        }
        return strArr;
    }

    static byte[] str2byte(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }

    static byte[] toBase64(byte[] bArr, int i7, int i8) {
        byte[] bArr2 = new byte[i8 * 2];
        int i9 = ((i8 / 3) * 3) + i7;
        int i10 = i7;
        int i11 = 0;
        while (i10 < i9) {
            int i12 = (bArr[i10] >>> 2) & 63;
            byte[] bArr3 = b64;
            bArr2[i11] = bArr3[i12];
            int i13 = i10 + 1;
            bArr2[i11 + 1] = bArr3[((bArr[i10] & 3) << 4) | ((bArr[i13] >>> 4) & 15)];
            int i14 = i10 + 2;
            int i15 = i11 + 3;
            bArr2[i11 + 2] = bArr3[((bArr[i13] & 15) << 2) | ((bArr[i14] >>> 6) & 3)];
            i11 += 4;
            bArr2[i15] = bArr3[bArr[i14] & Utf8.REPLACEMENT_BYTE];
            i10 += 3;
        }
        int i16 = (i7 + i8) - i9;
        if (i16 == 1) {
            int i17 = (bArr[i10] >>> 2) & 63;
            byte[] bArr4 = b64;
            bArr2[i11] = bArr4[i17];
            bArr2[i11 + 1] = bArr4[((bArr[i10] & 3) << 4) & 63];
            int i18 = i11 + 3;
            bArr2[i11 + 2] = 61;
            i11 += 4;
            bArr2[i18] = 61;
        } else if (i16 == 2) {
            int i19 = (bArr[i10] >>> 2) & 63;
            byte[] bArr5 = b64;
            bArr2[i11] = bArr5[i19];
            int i20 = (bArr[i10] & 3) << 4;
            int i21 = i10 + 1;
            bArr2[i11 + 1] = bArr5[i20 | ((bArr[i21] >>> 4) & 15)];
            int i22 = i11 + 3;
            bArr2[i11 + 2] = bArr5[((bArr[i21] & 15) << 2) & 63];
            i11 += 4;
            bArr2[i22] = 61;
        }
        byte[] bArr6 = new byte[i11];
        System.arraycopy(bArr2, 0, bArr6, 0, i11);
        return bArr6;
    }

    static String toHex(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        int i7 = 0;
        while (i7 < bArr.length) {
            String hexString = Integer.toHexString(bArr[i7] & 255);
            StringBuilder sb = new StringBuilder();
            sb.append("0x");
            sb.append(hexString.length() == 1 ? "0" : "");
            sb.append(hexString);
            stringBuffer.append(sb.toString());
            i7++;
            if (i7 < bArr.length) {
                stringBuffer.append(":");
            }
        }
        return stringBuffer.toString();
    }

    static String unquote(String str) {
        byte[] bArrStr2byte = str2byte(str);
        byte[] bArrUnquote = unquote(bArrStr2byte);
        return bArrStr2byte.length == bArrUnquote.length ? str : byte2str(bArrUnquote);
    }

    private static byte val(byte b8) {
        if (b8 == 61) {
            return (byte) 0;
        }
        int i7 = 0;
        while (true) {
            byte[] bArr = b64;
            if (i7 >= bArr.length) {
                return (byte) 0;
            }
            if (b8 == bArr[i7]) {
                return (byte) i7;
            }
            i7++;
        }
    }

    static String byte2str(byte[] bArr, int i7, int i8, String str) {
        try {
            return new String(bArr, i7, i8, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr, i7, i8);
        }
    }

    private static boolean glob(byte[] bArr, int i7, byte[] bArr2, int i8) {
        byte b8;
        int iSkipUTF8Char;
        int length = bArr.length;
        if (length == 0) {
            return false;
        }
        int length2 = bArr2.length;
        while (i7 < length && i8 < length2) {
            byte b9 = bArr[i7];
            if (b9 == 92) {
                int i9 = i7 + 1;
                if (i9 == length || (b8 = bArr[i9]) != bArr2[i8]) {
                    return false;
                }
                i7 = i9 + skipUTF8Char(b8);
                iSkipUTF8Char = skipUTF8Char(bArr2[i8]);
            } else {
                if (b9 == 42) {
                    while (i7 < length && bArr[i7] == 42) {
                        i7++;
                    }
                    if (length == i7) {
                        return true;
                    }
                    byte b10 = bArr[i7];
                    if (b10 == 63) {
                        while (i8 < length2) {
                            if (glob(bArr, i7, bArr2, i8)) {
                                return true;
                            }
                            i8 += skipUTF8Char(bArr2[i8]);
                        }
                        return false;
                    }
                    if (b10 != 92) {
                        while (i8 < length2) {
                            if (b10 == bArr2[i8] && glob(bArr, i7, bArr2, i8)) {
                                return true;
                            }
                            i8 += skipUTF8Char(bArr2[i8]);
                        }
                        return false;
                    }
                    int i10 = i7 + 1;
                    if (i10 == length) {
                        return false;
                    }
                    byte b11 = bArr[i10];
                    while (i8 < length2) {
                        if (b11 == bArr2[i8] && glob(bArr, skipUTF8Char(b11) + i10, bArr2, skipUTF8Char(bArr2[i8]) + i8)) {
                            return true;
                        }
                        i8 += skipUTF8Char(bArr2[i8]);
                    }
                    return false;
                }
                if (b9 == 63) {
                    i7++;
                    iSkipUTF8Char = skipUTF8Char(bArr2[i8]);
                } else {
                    if (b9 != bArr2[i8]) {
                        return false;
                    }
                    i7 += skipUTF8Char(b9);
                    i8 += skipUTF8Char(bArr2[i8]);
                    if (i8 < length2) {
                        continue;
                    } else {
                        if (i7 >= length) {
                            return true;
                        }
                        if (bArr[i7] == 42) {
                            break;
                        }
                    }
                }
            }
            i8 += iSkipUTF8Char;
        }
        if (i7 == length && i8 == length2) {
            return true;
        }
        if (i8 < length2 || bArr[i7] != 42) {
            return false;
        }
        while (i7 < length) {
            int i11 = i7 + 1;
            if (bArr[i7] != 42) {
                return false;
            }
            i7 = i11;
        }
        return true;
    }

    static byte[] str2byte(String str) {
        return str2byte(str, "UTF-8");
    }

    static String byte2str(byte[] bArr) {
        return byte2str(bArr, 0, bArr.length, "UTF-8");
    }

    static String byte2str(byte[] bArr, int i7, int i8) {
        return byte2str(bArr, i7, i8, "UTF-8");
    }

    static byte[] unquote(byte[] bArr) {
        int length = bArr.length;
        int i7 = 0;
        while (i7 < length) {
            if (bArr[i7] == 92) {
                int i8 = i7 + 1;
                if (i8 == length) {
                    break;
                }
                System.arraycopy(bArr, i8, bArr, i7, bArr.length - i8);
                length--;
                i7 = i8;
            } else {
                i7++;
            }
        }
        if (length == bArr.length) {
            return bArr;
        }
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }
}
