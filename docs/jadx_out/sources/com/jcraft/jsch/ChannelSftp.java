package com.jcraft.jsch;

import androidx.exifinterface.media.ExifInterface;
import com.jcraft.jsch.Channel;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PipedOutputStream;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class ChannelSftp extends ChannelSession {
    public static final int APPEND = 2;
    private static final int LOCAL_MAXIMUM_PACKET_SIZE = 32768;
    private static final int LOCAL_WINDOW_SIZE_MAX = 2097152;
    private static final int MAX_MSG_LENGTH = 262144;
    public static final int OVERWRITE = 0;
    public static final int RESUME = 1;
    private static final int SSH_FILEXFER_ATTR_ACMODTIME = 8;
    private static final int SSH_FILEXFER_ATTR_EXTENDED = Integer.MIN_VALUE;
    private static final int SSH_FILEXFER_ATTR_PERMISSIONS = 4;
    private static final int SSH_FILEXFER_ATTR_SIZE = 1;
    private static final int SSH_FILEXFER_ATTR_UIDGID = 2;
    private static final int SSH_FXF_APPEND = 4;
    private static final int SSH_FXF_CREAT = 8;
    private static final int SSH_FXF_EXCL = 32;
    private static final int SSH_FXF_READ = 1;
    private static final int SSH_FXF_TRUNC = 16;
    private static final int SSH_FXF_WRITE = 2;
    private static final byte SSH_FXP_ATTRS = 105;
    private static final byte SSH_FXP_CLOSE = 4;
    private static final byte SSH_FXP_DATA = 103;
    private static final byte SSH_FXP_EXTENDED = -56;
    private static final byte SSH_FXP_EXTENDED_REPLY = -55;
    private static final byte SSH_FXP_FSETSTAT = 10;
    private static final byte SSH_FXP_FSTAT = 8;
    private static final byte SSH_FXP_HANDLE = 102;
    private static final byte SSH_FXP_INIT = 1;
    private static final byte SSH_FXP_LSTAT = 7;
    private static final byte SSH_FXP_MKDIR = 14;
    private static final byte SSH_FXP_NAME = 104;
    private static final byte SSH_FXP_OPEN = 3;
    private static final byte SSH_FXP_OPENDIR = 11;
    private static final byte SSH_FXP_READ = 5;
    private static final byte SSH_FXP_READDIR = 12;
    private static final byte SSH_FXP_READLINK = 19;
    private static final byte SSH_FXP_REALPATH = 16;
    private static final byte SSH_FXP_REMOVE = 13;
    private static final byte SSH_FXP_RENAME = 18;
    private static final byte SSH_FXP_RMDIR = 15;
    private static final byte SSH_FXP_SETSTAT = 9;
    private static final byte SSH_FXP_STAT = 17;
    private static final byte SSH_FXP_STATUS = 101;
    private static final byte SSH_FXP_SYMLINK = 20;
    private static final byte SSH_FXP_VERSION = 2;
    private static final byte SSH_FXP_WRITE = 6;
    public static final int SSH_FX_BAD_MESSAGE = 5;
    public static final int SSH_FX_CONNECTION_LOST = 7;
    public static final int SSH_FX_EOF = 1;
    public static final int SSH_FX_FAILURE = 4;
    public static final int SSH_FX_NO_CONNECTION = 6;
    public static final int SSH_FX_NO_SUCH_FILE = 2;
    public static final int SSH_FX_OK = 0;
    public static final int SSH_FX_OP_UNSUPPORTED = 8;
    public static final int SSH_FX_PERMISSION_DENIED = 3;
    private static final String UTF8 = "UTF-8";
    private static final String file_separator = File.separator;
    private static final char file_separatorc;
    private static boolean fs_is_bs;
    private Buffer buf;
    private String cwd;
    private String home;
    private String lcwd;
    private Buffer obuf;
    private Packet opacket;
    private Packet packet;
    private boolean interactive = false;
    private int seq = 1;
    private int[] ackid = new int[1];
    private int client_version = 3;
    private int server_version = 3;
    private String version = String.valueOf(3);
    private Hashtable extensions = null;
    private InputStream io_in = null;
    private boolean extension_posix_rename = false;
    private boolean extension_statvfs = false;
    private boolean extension_hardlink = false;
    private String fEncoding = UTF8;
    private boolean fEncoding_is_utf8 = true;
    private RequestQueue rq = new RequestQueue(16);

    class Header {
        int length;
        int rid;
        int type;

        Header() {
        }
    }

    public class LsEntry implements Comparable {
        private SftpATTRS attrs;
        private String filename;
        private String longname;

        LsEntry(String str, String str2, SftpATTRS sftpATTRS) {
            setFilename(str);
            setLongname(str2);
            setAttrs(sftpATTRS);
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) throws ClassCastException {
            if (obj instanceof LsEntry) {
                return this.filename.compareTo(((LsEntry) obj).getFilename());
            }
            throw new ClassCastException("a decendent of LsEntry must be given.");
        }

        public SftpATTRS getAttrs() {
            return this.attrs;
        }

        public String getFilename() {
            return this.filename;
        }

        public String getLongname() {
            return this.longname;
        }

        void setAttrs(SftpATTRS sftpATTRS) {
            this.attrs = sftpATTRS;
        }

        void setFilename(String str) {
            this.filename = str;
        }

        void setLongname(String str) {
            this.longname = str;
        }

        public String toString() {
            return this.longname;
        }
    }

    public interface LsEntrySelector {
        public static final int BREAK = 1;
        public static final int CONTINUE = 0;

        int select(LsEntry lsEntry);
    }

    private class RequestQueue {
        int count;
        int head;
        Request[] rrq;

        class OutOfOrderException extends Exception {
            long offset;

            OutOfOrderException(long j7) {
                this.offset = j7;
            }
        }

        class Request {
            int id;
            long length;
            long offset;

            Request() {
            }
        }

        RequestQueue(int i7) {
            this.rrq = null;
            this.rrq = new Request[i7];
            int i8 = 0;
            while (true) {
                Request[] requestArr = this.rrq;
                if (i8 >= requestArr.length) {
                    init();
                    return;
                } else {
                    requestArr[i8] = new Request();
                    i8++;
                }
            }
        }

        void add(int i7, long j7, int i8) {
            int i9 = this.count;
            if (i9 == 0) {
                this.head = 0;
            }
            int length = this.head + i9;
            Request[] requestArr = this.rrq;
            if (length >= requestArr.length) {
                length -= requestArr.length;
            }
            Request request = requestArr[length];
            request.id = i7;
            request.offset = j7;
            request.length = i8;
            this.count = i9 + 1;
        }

        void cancel(Header header, Buffer buffer) throws IOException {
            int i7 = this.count;
            for (int i8 = 0; i8 < i7; i8++) {
                header = ChannelSftp.this.header(buffer, header);
                int i9 = header.length;
                int i10 = 0;
                while (true) {
                    Request[] requestArr = this.rrq;
                    if (i10 < requestArr.length) {
                        Request request = requestArr[i10];
                        if (request.id == header.rid) {
                            request.id = 0;
                            break;
                        }
                        i10++;
                    }
                }
                ChannelSftp.this.skip(i9);
            }
            init();
        }

        int count() {
            return this.count;
        }

        Request get(int i7) throws OutOfOrderException, SftpException {
            this.count--;
            int i8 = this.head;
            int i9 = i8 + 1;
            this.head = i9;
            Request[] requestArr = this.rrq;
            if (i9 == requestArr.length) {
                this.head = 0;
            }
            Request request = requestArr[i8];
            if (request.id == i7) {
                request.id = 0;
                return request;
            }
            long offset = getOffset();
            int i10 = 0;
            while (true) {
                Request[] requestArr2 = this.rrq;
                if (i10 >= requestArr2.length) {
                    throw new SftpException(4, "RequestQueue: unknown request id " + i7);
                }
                Request request2 = requestArr2[i10];
                if (request2.id == i7) {
                    request2.id = 0;
                    throw new OutOfOrderException(offset);
                }
                i10++;
            }
        }

        long getOffset() {
            long j7 = Long.MAX_VALUE;
            int i7 = 0;
            while (true) {
                Request[] requestArr = this.rrq;
                if (i7 >= requestArr.length) {
                    return j7;
                }
                Request request = requestArr[i7];
                if (request.id != 0) {
                    long j8 = request.offset;
                    if (j7 > j8) {
                        j7 = j8;
                    }
                }
                i7++;
            }
        }

        void init() {
            this.count = 0;
            this.head = 0;
        }

        int size() {
            return this.rrq.length;
        }
    }

    static {
        char c8 = File.separatorChar;
        file_separatorc = c8;
        fs_is_bs = ((byte) c8) == 92;
    }

    public ChannelSftp() {
        setLocalWindowSizeMax(2097152);
        setLocalWindowSize(2097152);
        setLocalPacketSize(32768);
    }

    private void _get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor, int i7, long j7) throws SftpException {
        Header header;
        RequestQueue.Request request;
        Header header2;
        try {
            sendOPENR(Util.str2byte(str, this.fEncoding));
            Header header3 = header(this.buf, new Header());
            int i8 = header3.length;
            int i9 = header3.type;
            fill(this.buf, i8);
            int i10 = 101;
            if (i9 != 101 && i9 != 102) {
                throw new SftpException(4, "");
            }
            if (i9 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            int i11 = 1;
            long j8 = i7 == 1 ? j7 : 0L;
            this.rq.init();
            int length = this.buf.buffer.length - 13;
            if (this.server_version == 0) {
                length = 1024;
            }
            long j9 = j8;
            int i12 = length;
            int i13 = 1;
            loop0: while (true) {
                if (this.rq.count() < i13) {
                    int i14 = i12;
                    sendREAD(string, j9, i12, this.rq);
                    j9 += (long) i14;
                    i12 = i14;
                    i13 = i13;
                } else {
                    int i15 = i13;
                    int i16 = i12;
                    header = header(this.buf, header3);
                    int i17 = header.length;
                    int i18 = header.type;
                    try {
                        request = this.rq.get(header.rid);
                        if (i18 == i10) {
                            fill(this.buf, i17);
                            int i19 = this.buf.getInt();
                            if (i19 == i11) {
                                break;
                            } else {
                                throwStatusError(this.buf, i19);
                            }
                        }
                    } catch (RequestQueue.OutOfOrderException e8) {
                        j9 = e8.offset;
                        skip(header.length);
                        this.rq.cancel(header, this.buf);
                        i12 = i16;
                        header3 = header;
                        i13 = i15;
                    }
                    if (i18 != 103) {
                        break;
                    }
                    this.buf.rewind();
                    fill(this.buf.buffer, 0, 4);
                    int i20 = this.buf.getInt();
                    int i21 = (i17 - 4) - i20;
                    int i22 = i20;
                    while (i22 > 0) {
                        byte[] bArr = this.buf.buffer;
                        int i23 = this.io_in.read(bArr, 0, i22 > bArr.length ? bArr.length : i22);
                        if (i23 < 0) {
                            break loop0;
                        }
                        outputStream.write(this.buf.buffer, 0, i23);
                        int i24 = i16;
                        long j10 = i23;
                        i22 -= i23;
                        if (sftpProgressMonitor == null || sftpProgressMonitor.count(j10)) {
                            i16 = i24;
                        } else {
                            skip(i22);
                            if (i21 > 0) {
                                skip(i21);
                            }
                        }
                    }
                    int i25 = i16;
                    if (i21 > 0) {
                        skip(i21);
                    }
                    long j11 = i20;
                    if (j11 < request.length) {
                        this.rq.cancel(header, this.buf);
                        sendREAD(string, request.offset + j11, (int) (request.length - j11), this.rq);
                        header2 = header;
                        j9 = request.offset + request.length;
                    } else {
                        header2 = header;
                    }
                    i13 = i15 < this.rq.size() ? i15 + 1 : i15;
                    i12 = i25;
                    header3 = header2;
                    i10 = 101;
                    i11 = 1;
                }
            }
            outputStream.flush();
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.end();
            }
            this.rq.cancel(header, this.buf);
            _sendCLOSE(string, header);
        } catch (Exception e9) {
            if (!(e9 instanceof SftpException)) {
                throw new SftpException(4, "", e9);
            }
            throw ((SftpException) e9);
        }
    }

    private SftpATTRS _lstat(String str) throws SftpException {
        try {
            sendLSTAT(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 == 105) {
                return SftpATTRS.getATTR(this.buf);
            }
            if (i8 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e8) {
            if (e8 instanceof SftpException) {
                throw ((SftpException) e8);
            }
            throw new SftpException(4, "", e8);
        }
    }

    private byte[] _realpath(String str) throws Exception {
        sendREALPATH(Util.str2byte(str, this.fEncoding));
        Header header = header(this.buf, new Header());
        int i7 = header.length;
        int i8 = header.type;
        fill(this.buf, i7);
        if (i8 != 101 && i8 != 104) {
            throw new SftpException(4, "");
        }
        if (i8 == 101) {
            throwStatusError(this.buf, this.buf.getInt());
        }
        int i9 = this.buf.getInt();
        byte[] string = null;
        while (true) {
            int i10 = i9 - 1;
            if (i9 <= 0) {
                return string;
            }
            string = this.buf.getString();
            if (this.server_version <= 3) {
                this.buf.getString();
            }
            SftpATTRS.getATTR(this.buf);
            i9 = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean _sendCLOSE(byte[] bArr, Header header) throws Exception {
        sendCLOSE(bArr);
        return checkStatus(null, header);
    }

    private void _setStat(String str, SftpATTRS sftpATTRS) throws SftpException {
        try {
            sendSETSTAT(Util.str2byte(str, this.fEncoding), sftpATTRS);
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 != 101) {
                throw new SftpException(4, "");
            }
            int i9 = this.buf.getInt();
            if (i9 != 0) {
                throwStatusError(this.buf, i9);
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    private SftpATTRS _stat(byte[] bArr) throws SftpException {
        try {
            sendSTAT(bArr);
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 == 105) {
                return SftpATTRS.getATTR(this.buf);
            }
            if (i8 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e8) {
            if (e8 instanceof SftpException) {
                throw ((SftpException) e8);
            }
            throw new SftpException(4, "", e8);
        }
    }

    private SftpStatVFS _statVFS(byte[] bArr) throws SftpException {
        if (!this.extension_statvfs) {
            throw new SftpException(8, "statvfs@openssh.com is not supported");
        }
        try {
            sendSTATVFS(bArr);
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 == 201) {
                return SftpStatVFS.getStatVFS(this.buf);
            }
            if (i8 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            throw new SftpException(4, "");
        } catch (Exception e8) {
            if (e8 instanceof SftpException) {
                throw ((SftpException) e8);
            }
            throw new SftpException(4, "", e8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkStatus(int[] iArr, Header header) throws SftpException, IOException {
        Header header2 = header(this.buf, header);
        int i7 = header2.length;
        int i8 = header2.type;
        if (iArr != null) {
            iArr[0] = header2.rid;
        }
        fill(this.buf, i7);
        if (i8 != 101) {
            throw new SftpException(4, "");
        }
        int i9 = this.buf.getInt();
        if (i9 == 0) {
            return true;
        }
        throwStatusError(this.buf, i9);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fill(Buffer buffer, int i7) throws IOException {
        buffer.reset();
        fill(buffer.buffer, 0, i7);
        buffer.skip(i7);
    }

    private String getCwd() throws SftpException {
        if (this.cwd == null) {
            this.cwd = getHome();
        }
        return this.cwd;
    }

    private Vector glob_local(String str) throws Exception {
        byte[] bArr;
        Vector vector = new Vector();
        byte[] bArrStr2byte = Util.str2byte(str, UTF8);
        int length = bArrStr2byte.length - 1;
        while (length >= 0) {
            byte b8 = bArrStr2byte[length];
            if (b8 == 42 || b8 == 63) {
                if (fs_is_bs || length <= 0 || bArrStr2byte[length - 1] != 92) {
                    break;
                }
                int i7 = length - 1;
                if (i7 <= 0 || bArrStr2byte[length - 2] != 92) {
                    length = i7;
                    break;
                }
                length -= 3;
            } else {
                length--;
            }
        }
        if (length < 0) {
            if (!fs_is_bs) {
                str = Util.unquote(str);
            }
            vector.addElement(str);
            return vector;
        }
        while (length >= 0) {
            byte b9 = bArrStr2byte[length];
            if (b9 == file_separatorc || (fs_is_bs && b9 == 47)) {
                break;
            }
            length--;
        }
        if (length < 0) {
            if (!fs_is_bs) {
                str = Util.unquote(str);
            }
            vector.addElement(str);
            return vector;
        }
        if (length == 0) {
            bArr = new byte[]{(byte) file_separatorc};
        } else {
            bArr = new byte[length];
            System.arraycopy(bArrStr2byte, 0, bArr, 0, length);
        }
        int length2 = (bArrStr2byte.length - length) - 1;
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArrStr2byte, length + 1, bArr2, 0, length2);
        try {
            String[] list = new File(Util.byte2str(bArr, UTF8)).list();
            String str2 = Util.byte2str(bArr) + file_separator;
            for (int i8 = 0; i8 < list.length; i8++) {
                if (Util.glob(bArr2, Util.str2byte(list[i8], UTF8))) {
                    vector.addElement(str2 + list[i8]);
                }
            }
        } catch (Exception unused) {
        }
        return vector;
    }

    private Vector glob_remote(String str) throws Exception {
        byte[] bArrStr2byte;
        String strByte2str;
        Vector vector = new Vector();
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf < 0) {
            vector.addElement(Util.unquote(str));
            return vector;
        }
        int i7 = 0;
        String strSubstring = str.substring(0, iLastIndexOf == 0 ? 1 : iLastIndexOf);
        String strSubstring2 = str.substring(iLastIndexOf + 1);
        String strUnquote = Util.unquote(strSubstring);
        byte[][] bArr = new byte[1][];
        if (!isPattern(strSubstring2, bArr)) {
            if (!strUnquote.equals("/")) {
                strUnquote = strUnquote + "/";
            }
            vector.addElement(strUnquote + Util.unquote(strSubstring2));
            return vector;
        }
        byte[] bArr2 = bArr[0];
        sendOPENDIR(Util.str2byte(strUnquote, this.fEncoding));
        Header header = header(this.buf, new Header());
        int i8 = header.length;
        int i9 = header.type;
        fill(this.buf, i8);
        int i10 = 4;
        int i11 = 101;
        if (i9 != 101 && i9 != 102) {
            throw new SftpException(4, "");
        }
        if (i9 == 101) {
            throwStatusError(this.buf, this.buf.getInt());
        }
        byte[] string = this.buf.getString();
        String str2 = null;
        while (true) {
            sendREADDIR(string);
            header = header(this.buf, header);
            int i12 = header.length;
            int i13 = header.type;
            if (i13 != i11 && i13 != 104) {
                throw new SftpException(i10, "");
            }
            if (i13 == i11) {
                fill(this.buf, i12);
                if (_sendCLOSE(string, header)) {
                    return vector;
                }
                return null;
            }
            this.buf.rewind();
            fill(this.buf.buffer, i7, i10);
            int i14 = i12 - 4;
            this.buf.reset();
            for (int i15 = this.buf.getInt(); i15 > 0; i15--) {
                if (i14 > 0) {
                    this.buf.shift();
                    Buffer buffer = this.buf;
                    byte[] bArr3 = buffer.buffer;
                    int length = bArr3.length;
                    int i16 = buffer.index;
                    int i17 = this.io_in.read(bArr3, i16, length > i16 + i14 ? i14 : bArr3.length - i16);
                    if (i17 <= 0) {
                        break;
                    }
                    this.buf.index += i17;
                    i14 -= i17;
                }
                byte[] string2 = this.buf.getString();
                if (this.server_version <= 3) {
                    this.buf.getString();
                }
                SftpATTRS.getATTR(this.buf);
                if (this.fEncoding_is_utf8) {
                    bArrStr2byte = string2;
                    strByte2str = null;
                } else {
                    strByte2str = Util.byte2str(string2, this.fEncoding);
                    bArrStr2byte = Util.str2byte(strByte2str, UTF8);
                }
                if (Util.glob(bArr2, bArrStr2byte)) {
                    if (strByte2str == null) {
                        strByte2str = Util.byte2str(string2, this.fEncoding);
                    }
                    if (str2 == null) {
                        str2 = strUnquote.endsWith("/") ? strUnquote : strUnquote + "/";
                    }
                    vector.addElement(str2 + strByte2str);
                }
            }
            i7 = 0;
            i10 = 4;
            i11 = 101;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Header header(Buffer buffer, Header header) throws IOException {
        buffer.rewind();
        fill(buffer.buffer, 0, 9);
        header.length = buffer.getInt() - 5;
        header.type = buffer.getByte() & 255;
        header.rid = buffer.getInt();
        return header;
    }

    private static boolean isLocalAbsolutePath(String str) {
        return new File(str).isAbsolute();
    }

    private boolean isPattern(byte[] bArr) {
        int i7;
        int length = bArr.length;
        int i8 = 0;
        while (i8 < length) {
            byte b8 = bArr[i8];
            if (b8 == 42 || b8 == 63) {
                return true;
            }
            if (b8 == 92 && (i7 = i8 + 1) < length) {
                i8 = i7;
            }
            i8++;
        }
        return false;
    }

    private boolean isRemoteDir(String str) {
        try {
            sendSTAT(Util.str2byte(str, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 != 105) {
                return false;
            }
            return SftpATTRS.getATTR(this.buf).isDir();
        } catch (Exception unused) {
            return false;
        }
    }

    private String isUnique(String str) throws Exception {
        Vector vectorGlob_remote = glob_remote(str);
        if (vectorGlob_remote.size() == 1) {
            return (String) vectorGlob_remote.elementAt(0);
        }
        throw new SftpException(4, str + " is not unique: " + vectorGlob_remote.toString());
    }

    private String localAbsolutePath(String str) {
        if (isLocalAbsolutePath(str)) {
            return str;
        }
        String str2 = this.lcwd;
        String str3 = file_separator;
        if (str2.endsWith(str3)) {
            return this.lcwd + str;
        }
        return this.lcwd + str3 + str;
    }

    private void putHEAD(Buffer buffer, byte b8, int i7) throws Exception {
        buffer.putByte((byte) 94);
        buffer.putInt(this.recipient);
        buffer.putInt(i7 + 4);
        buffer.putInt(i7);
        buffer.putByte(b8);
    }

    private void read(byte[] bArr, int i7, int i8) throws SftpException, IOException {
        while (i8 > 0) {
            int i9 = this.io_in.read(bArr, i7, i8);
            if (i9 <= 0) {
                throw new SftpException(4, "");
            }
            i7 += i9;
            i8 -= i9;
        }
    }

    private String remoteAbsolutePath(String str) throws SftpException {
        if (str.charAt(0) == '/') {
            return str;
        }
        String cwd = getCwd();
        if (cwd.endsWith("/")) {
            return cwd + str;
        }
        return cwd + "/" + str;
    }

    private void sendCLOSE(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_CLOSE, bArr);
    }

    private void sendFSTAT(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_FSTAT, bArr);
    }

    private void sendHARDLINK(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath((byte) 0, bArr, bArr2, "hardlink@openssh.com");
    }

    private void sendINIT() throws Exception {
        this.packet.reset();
        putHEAD(SSH_FXP_INIT, 5);
        this.buf.putInt(3);
        getSession().write(this.packet, this, 9);
    }

    private void sendLSTAT(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_LSTAT, bArr);
    }

    private void sendMKDIR(byte[] bArr, SftpATTRS sftpATTRS) throws Exception {
        this.packet.reset();
        putHEAD(SSH_FXP_MKDIR, bArr.length + 9 + (sftpATTRS != null ? sftpATTRS.length() : 4));
        Buffer buffer = this.buf;
        int i7 = this.seq;
        this.seq = i7 + 1;
        buffer.putInt(i7);
        this.buf.putString(bArr);
        if (sftpATTRS != null) {
            sftpATTRS.dump(this.buf);
        } else {
            this.buf.putInt(0);
        }
        getSession().write(this.packet, this, bArr.length + 9 + (sftpATTRS != null ? sftpATTRS.length() : 4) + 4);
    }

    private void sendOPEN(byte[] bArr, int i7) throws Exception {
        this.packet.reset();
        putHEAD(SSH_FXP_OPEN, bArr.length + 17);
        Buffer buffer = this.buf;
        int i8 = this.seq;
        this.seq = i8 + 1;
        buffer.putInt(i8);
        this.buf.putString(bArr);
        this.buf.putInt(i7);
        this.buf.putInt(0);
        getSession().write(this.packet, this, bArr.length + 21);
    }

    private void sendOPENA(byte[] bArr) throws Exception {
        sendOPEN(bArr, 10);
    }

    private void sendOPENDIR(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_OPENDIR, bArr);
    }

    private void sendOPENR(byte[] bArr) throws Exception {
        sendOPEN(bArr, 1);
    }

    private void sendOPENW(byte[] bArr) throws Exception {
        sendOPEN(bArr, 26);
    }

    private void sendPacketPath(byte b8, byte[] bArr) throws Exception {
        sendPacketPath(b8, bArr, (String) null);
    }

    private void sendREAD(byte[] bArr, long j7, int i7) throws Exception {
        sendREAD(bArr, j7, i7, null);
    }

    private void sendREADDIR(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_READDIR, bArr);
    }

    private void sendREADLINK(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_READLINK, bArr);
    }

    private void sendREALPATH(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_REALPATH, bArr);
    }

    private void sendREMOVE(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_REMOVE, bArr);
    }

    private void sendRENAME(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath(SSH_FXP_RENAME, bArr, bArr2, this.extension_posix_rename ? "posix-rename@openssh.com" : null);
    }

    private void sendRMDIR(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_RMDIR, bArr);
    }

    private void sendSETSTAT(byte[] bArr, SftpATTRS sftpATTRS) throws Exception {
        this.packet.reset();
        putHEAD(SSH_FXP_SETSTAT, bArr.length + 9 + sftpATTRS.length());
        Buffer buffer = this.buf;
        int i7 = this.seq;
        this.seq = i7 + 1;
        buffer.putInt(i7);
        this.buf.putString(bArr);
        sftpATTRS.dump(this.buf);
        getSession().write(this.packet, this, bArr.length + 9 + sftpATTRS.length() + 4);
    }

    private void sendSTAT(byte[] bArr) throws Exception {
        sendPacketPath(SSH_FXP_STAT, bArr);
    }

    private void sendSTATVFS(byte[] bArr) throws Exception {
        sendPacketPath((byte) 0, bArr, "statvfs@openssh.com");
    }

    private void sendSYMLINK(byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath(SSH_FXP_SYMLINK, bArr, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int sendWRITE(byte[] bArr, long j7, byte[] bArr2, int i7, int i8) throws Exception {
        this.opacket.reset();
        Buffer buffer = this.obuf;
        byte[] bArr3 = buffer.buffer;
        int length = bArr3.length;
        int i9 = buffer.index;
        if (length < i9 + 34 + bArr.length + i8 + 128) {
            i8 = bArr3.length - (((i9 + 34) + bArr.length) + 128);
        }
        putHEAD(buffer, SSH_FXP_WRITE, bArr.length + 21 + i8);
        Buffer buffer2 = this.obuf;
        int i10 = this.seq;
        this.seq = i10 + 1;
        buffer2.putInt(i10);
        this.obuf.putString(bArr);
        this.obuf.putLong(j7);
        Buffer buffer3 = this.obuf;
        if (buffer3.buffer != bArr2) {
            buffer3.putString(bArr2, i7, i8);
        } else {
            buffer3.putInt(i8);
            this.obuf.skip(i8);
        }
        getSession().write(this.opacket, this, bArr.length + 21 + i8 + 4);
        return i8;
    }

    private void setCwd(String str) {
        this.cwd = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void skip(long j7) throws IOException {
        while (j7 > 0) {
            long jSkip = this.io_in.skip(j7);
            if (jSkip <= 0) {
                return;
            } else {
                j7 -= jSkip;
            }
        }
    }

    private void throwStatusError(Buffer buffer, int i7) throws SftpException {
        if (this.server_version >= 3 && buffer.getLength() >= 4) {
            throw new SftpException(i7, Util.byte2str(buffer.getString(), UTF8));
        }
        throw new SftpException(i7, "Failure");
    }

    public void _put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor, int i7) throws SftpException {
        long size;
        int i8;
        InputStream inputStream2 = inputStream;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            byte[] bArrStr2byte = Util.str2byte(str, this.fEncoding);
            int i9 = 1;
            if (i7 == 1 || i7 == 2) {
                try {
                    size = _stat(bArrStr2byte).getSize();
                } catch (Exception unused) {
                    size = 0;
                }
            } else {
                size = 0;
            }
            if (i7 == 1 && size > 0 && inputStream2.skip(size) < size) {
                throw new SftpException(4, "failed to resume for " + str);
            }
            if (i7 == 0) {
                sendOPENW(bArrStr2byte);
            } else {
                sendOPENA(bArrStr2byte);
            }
            Header header = header(this.buf, new Header());
            int i10 = header.length;
            int i11 = header.type;
            fill(this.buf, i10);
            if (i11 != 101 && i11 != 102) {
                throw new SftpException(4, "invalid type=" + i11);
            }
            if (i11 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            long j7 = (i7 == 1 || i7 == 2) ? size : 0L;
            int i12 = this.seq;
            byte[] bArr = this.obuf.buffer;
            int length = string.length + 39;
            int length2 = (bArr.length - length) - 128;
            int size2 = this.rq.size();
            long j8 = j7;
            int i13 = 0;
            while (true) {
                int i14 = length2;
                int i15 = length;
                int i16 = 0;
                do {
                    i8 = inputStream2.read(bArr, i15, i14);
                    if (i8 > 0) {
                        i15 += i8;
                        i14 -= i8;
                        i16 += i8;
                    }
                    if (i14 <= 0) {
                        break;
                    }
                } while (i8 > 0);
                if (i16 > 0) {
                    int length3 = length2;
                    int iSendWRITE = i16;
                    int i17 = i13;
                    byte[] bArr2 = bArr;
                    int i18 = i17;
                    while (iSendWRITE > 0) {
                        int i19 = this.seq;
                        if (i19 - 1 == i12 || (i19 - i12) - i18 >= size2) {
                            while ((this.seq - i12) - i18 >= size2 && checkStatus(this.ackid, header)) {
                                int i20 = this.ackid[0];
                                if (i12 > i20 || i20 > this.seq - i9) {
                                    if (i20 != this.seq) {
                                        throw new SftpException(4, "ack error: startid=" + i12 + " seq=" + this.seq + " _ackid=" + i20);
                                    }
                                    System.err.println("ack error: startid=" + i12 + " seq=" + this.seq + " _ackid=" + i20);
                                }
                                i18++;
                                i9 = 1;
                            }
                        }
                        int i21 = i18;
                        byte[] bArr3 = bArr2;
                        int i22 = i16;
                        int i23 = size2;
                        iSendWRITE -= sendWRITE(string, j8, bArr3, 0, iSendWRITE);
                        bArr2 = this.obuf.buffer;
                        if (bArr3 != bArr2) {
                            length3 = (bArr2.length - length) - 128;
                            i18 = i21;
                            i16 = i22;
                            size2 = i23;
                        } else {
                            i18 = i21;
                            i16 = i22;
                            size2 = i23;
                            bArr2 = bArr3;
                        }
                        i9 = 1;
                    }
                    byte[] bArr4 = bArr2;
                    int i24 = size2;
                    long j9 = i16;
                    j8 += j9;
                    if (sftpProgressMonitor != null && !sftpProgressMonitor.count(j9)) {
                        i13 = i18;
                        break;
                    }
                    inputStream2 = inputStream;
                    i13 = i18;
                    size2 = i24;
                    bArr = bArr4;
                    length2 = length3;
                    i9 = 1;
                } else {
                    break;
                }
            }
            int i25 = this.seq - i12;
            while (i25 > i13 && checkStatus(null, header)) {
                i13++;
            }
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.end();
            }
            _sendCLOSE(string, header);
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, e8.toString(), e8);
            }
            throw ((SftpException) e8);
        }
    }

    public void cd(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            byte[] bArr_realpath = _realpath(strIsUnique);
            SftpATTRS sftpATTRS_stat = _stat(bArr_realpath);
            if ((sftpATTRS_stat.getFlags() & 4) == 0) {
                throw new SftpException(4, "Can't change directory: " + strIsUnique);
            }
            if (sftpATTRS_stat.isDir()) {
                setCwd(Util.byte2str(bArr_realpath, this.fEncoding));
                return;
            }
            throw new SftpException(4, "Can't change directory: " + strIsUnique);
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public void chgrp(int i7, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i8 = 0; i8 < size; i8++) {
                String str2 = (String) vectorGlob_remote.elementAt(i8);
                SftpATTRS sftpATTRS_stat = _stat(str2);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setUIDGID(sftpATTRS_stat.uid, i7);
                _setStat(str2, sftpATTRS_stat);
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public void chmod(int i7, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i8 = 0; i8 < size; i8++) {
                String str2 = (String) vectorGlob_remote.elementAt(i8);
                SftpATTRS sftpATTRS_stat = _stat(str2);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setPERMISSIONS(i7);
                _setStat(str2, sftpATTRS_stat);
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public void chown(int i7, String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i8 = 0; i8 < size; i8++) {
                String str2 = (String) vectorGlob_remote.elementAt(i8);
                SftpATTRS sftpATTRS_stat = _stat(str2);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setUIDGID(i7, sftpATTRS_stat.gid);
                _setStat(str2, sftpATTRS_stat);
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    @Override // com.jcraft.jsch.Channel
    public void disconnect() {
        super.disconnect();
    }

    public void exit() {
        disconnect();
    }

    public void get(String str, String str2) throws Throwable {
        get(str, str2, null, 0);
    }

    public int getBulkRequests() {
        return this.rq.size();
    }

    public String getExtension(String str) {
        Hashtable hashtable = this.extensions;
        if (hashtable == null) {
            return null;
        }
        return (String) hashtable.get(str);
    }

    public String getHome() throws SftpException {
        if (this.home == null) {
            try {
                ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
                this.home = Util.byte2str(_realpath(""), this.fEncoding);
            } catch (Exception e8) {
                if (e8 instanceof SftpException) {
                    throw ((SftpException) e8);
                }
                throw new SftpException(4, "", e8);
            }
        }
        return this.home;
    }

    public int getServerVersion() throws SftpException {
        if (isConnected()) {
            return this.server_version;
        }
        throw new SftpException(4, "The channel is not connected.");
    }

    public void hardlink(String str, String str2) throws SftpException {
        if (!this.extension_hardlink) {
            throw new SftpException(8, "hardlink@openssh.com is not supported");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            if (str.charAt(0) != '/') {
                strIsUnique = strIsUnique.substring(getCwd().length() + (!r6.endsWith("/")));
            }
            if (isPattern(strRemoteAbsolutePath2)) {
                throw new SftpException(4, strRemoteAbsolutePath2);
            }
            sendHARDLINK(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(Util.unquote(strRemoteAbsolutePath2), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 != 101) {
                throw new SftpException(4, "");
            }
            int i9 = this.buf.getInt();
            if (i9 == 0) {
                return;
            }
            throwStatusError(this.buf, i9);
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    @Override // com.jcraft.jsch.Channel
    void init() {
    }

    public void lcd(String str) throws SftpException {
        String strLocalAbsolutePath = localAbsolutePath(str);
        if (!new File(strLocalAbsolutePath).isDirectory()) {
            throw new SftpException(2, "No such directory");
        }
        try {
            strLocalAbsolutePath = new File(strLocalAbsolutePath).getCanonicalPath();
        } catch (Exception unused) {
        }
        this.lcwd = strLocalAbsolutePath;
    }

    public String lpwd() {
        return this.lcwd;
    }

    public Vector ls(String str) throws SftpException {
        final Vector vector = new Vector();
        ls(str, new LsEntrySelector() { // from class: com.jcraft.jsch.ChannelSftp.3
            @Override // com.jcraft.jsch.ChannelSftp.LsEntrySelector
            public int select(LsEntry lsEntry) {
                vector.addElement(lsEntry);
                return 0;
            }
        });
        return vector;
    }

    public SftpATTRS lstat(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _lstat(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e8) {
            if (e8 instanceof SftpException) {
                throw ((SftpException) e8);
            }
            throw new SftpException(4, "", e8);
        }
    }

    public void mkdir(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            sendMKDIR(Util.str2byte(remoteAbsolutePath(str), this.fEncoding), null);
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 != 101) {
                throw new SftpException(4, "");
            }
            int i9 = this.buf.getInt();
            if (i9 == 0) {
                return;
            }
            throwStatusError(this.buf, i9);
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public void put(String str, String str2) throws Throwable {
        put(str, str2, (SftpProgressMonitor) null, 0);
    }

    public String pwd() throws SftpException {
        return getCwd();
    }

    public void quit() {
        disconnect();
    }

    public String readlink(String str) throws SftpException {
        try {
            if (this.server_version < 3) {
                throw new SftpException(8, "The remote sshd is too old to support symlink operation.");
            }
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            sendREADLINK(Util.str2byte(isUnique(remoteAbsolutePath(str)), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 != 101 && i8 != 104) {
                throw new SftpException(4, "");
            }
            byte[] string = null;
            if (i8 != 104) {
                throwStatusError(this.buf, this.buf.getInt());
                return null;
            }
            int i9 = this.buf.getInt();
            for (int i10 = 0; i10 < i9; i10++) {
                string = this.buf.getString();
                if (this.server_version <= 3) {
                    this.buf.getString();
                }
                SftpATTRS.getATTR(this.buf);
            }
            return Util.byte2str(string, this.fEncoding);
        } catch (Exception e8) {
            if (e8 instanceof SftpException) {
                throw ((SftpException) e8);
            }
            throw new SftpException(4, "", e8);
        }
    }

    public String realpath(String str) throws SftpException {
        try {
            return Util.byte2str(_realpath(remoteAbsolutePath(str)), this.fEncoding);
        } catch (Exception e8) {
            if (e8 instanceof SftpException) {
                throw ((SftpException) e8);
            }
            throw new SftpException(4, "", e8);
        }
    }

    public void rename(String str, String str2) throws SftpException {
        String strUnquote;
        if (this.server_version < 2) {
            throw new SftpException(8, "The remote sshd is too old to support rename operation.");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            Vector vectorGlob_remote = glob_remote(strRemoteAbsolutePath2);
            int size = vectorGlob_remote.size();
            if (size >= 2) {
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            if (size == 1) {
                strUnquote = (String) vectorGlob_remote.elementAt(0);
            } else {
                if (isPattern(strRemoteAbsolutePath2)) {
                    throw new SftpException(4, strRemoteAbsolutePath2);
                }
                strUnquote = Util.unquote(strRemoteAbsolutePath2);
            }
            sendRENAME(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(strUnquote, this.fEncoding));
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 != 101) {
                throw new SftpException(4, "");
            }
            int i9 = this.buf.getInt();
            if (i9 == 0) {
                return;
            }
            throwStatusError(this.buf, i9);
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public void rm(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            Header header = new Header();
            for (int i7 = 0; i7 < size; i7++) {
                sendREMOVE(Util.str2byte((String) vectorGlob_remote.elementAt(i7), this.fEncoding));
                header = header(this.buf, header);
                int i8 = header.length;
                int i9 = header.type;
                fill(this.buf, i8);
                if (i9 != 101) {
                    throw new SftpException(4, "");
                }
                int i10 = this.buf.getInt();
                if (i10 != 0) {
                    throwStatusError(this.buf, i10);
                }
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public void rmdir(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            Header header = new Header();
            for (int i7 = 0; i7 < size; i7++) {
                sendRMDIR(Util.str2byte((String) vectorGlob_remote.elementAt(i7), this.fEncoding));
                header = header(this.buf, header);
                int i8 = header.length;
                int i9 = header.type;
                fill(this.buf, i8);
                if (i9 != 101) {
                    throw new SftpException(4, "");
                }
                int i10 = this.buf.getInt();
                if (i10 != 0) {
                    throwStatusError(this.buf, i10);
                }
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession, com.jcraft.jsch.Channel, java.lang.Runnable
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setAgentForwarding(boolean z7) {
        super.setAgentForwarding(z7);
    }

    public void setBulkRequests(int i7) throws JSchException {
        if (i7 > 0) {
            this.rq = new RequestQueue(i7);
            return;
        }
        throw new JSchException("setBulkRequests: " + i7 + " must be greater than 0.");
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setEnv(String str, String str2) {
        super.setEnv(str, str2);
    }

    public void setFilenameEncoding(String str) throws SftpException {
        int serverVersion = getServerVersion();
        if (3 <= serverVersion && serverVersion <= 5 && !str.equals(UTF8)) {
            throw new SftpException(4, "The encoding can not be changed for this sftp server.");
        }
        if (str.equals(UTF8)) {
            str = UTF8;
        }
        this.fEncoding = str;
        this.fEncoding_is_utf8 = str.equals(UTF8);
    }

    public void setMtime(String str, int i7) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i8 = 0; i8 < size; i8++) {
                String str2 = (String) vectorGlob_remote.elementAt(i8);
                SftpATTRS sftpATTRS_stat = _stat(str2);
                sftpATTRS_stat.setFLAGS(0);
                sftpATTRS_stat.setACMODTIME(sftpATTRS_stat.getATime(), i7);
                _setStat(str2, sftpATTRS_stat);
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPty(boolean z7) {
        super.setPty(z7);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtySize(int i7, int i8, int i9, int i10) {
        super.setPtySize(i7, i8, i9, i10);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtyType(String str) {
        super.setPtyType(str);
    }

    public void setStat(String str, SftpATTRS sftpATTRS) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            Vector vectorGlob_remote = glob_remote(remoteAbsolutePath(str));
            int size = vectorGlob_remote.size();
            for (int i7 = 0; i7 < size; i7++) {
                _setStat((String) vectorGlob_remote.elementAt(i7), sftpATTRS);
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setTerminalMode(byte[] bArr) {
        super.setTerminalMode(bArr);
    }

    @Override // com.jcraft.jsch.ChannelSession, com.jcraft.jsch.Channel
    public /* bridge */ /* synthetic */ void setXForwarding(boolean z7) {
        super.setXForwarding(z7);
    }

    @Override // com.jcraft.jsch.Channel
    public void start() throws JSchException {
        try {
            PipedOutputStream pipedOutputStream = new PipedOutputStream();
            this.io.setOutputStream(pipedOutputStream);
            this.io.setInputStream(new Channel.MyPipedInputStream(pipedOutputStream, this.rmpsize));
            InputStream inputStream = this.io.in;
            this.io_in = inputStream;
            if (inputStream == null) {
                throw new JSchException("channel is down");
            }
            new RequestSftp().request(getSession(), this);
            this.buf = new Buffer(this.lmpsize);
            this.packet = new Packet(this.buf);
            this.obuf = new Buffer(this.rmpsize);
            this.opacket = new Packet(this.obuf);
            sendINIT();
            Header header = header(this.buf, new Header());
            int length = header.length;
            if (length > 262144) {
                throw new SftpException(4, "Received message is too long: " + length);
            }
            this.server_version = header.rid;
            this.extensions = new Hashtable();
            if (length > 0) {
                fill(this.buf, length);
                while (length > 0) {
                    byte[] string = this.buf.getString();
                    int length2 = length - (string.length + 4);
                    byte[] string2 = this.buf.getString();
                    length = length2 - (string2.length + 4);
                    this.extensions.put(Util.byte2str(string), Util.byte2str(string2));
                }
            }
            if (this.extensions.get("posix-rename@openssh.com") != null && this.extensions.get("posix-rename@openssh.com").equals("1")) {
                this.extension_posix_rename = true;
            }
            if (this.extensions.get("statvfs@openssh.com") != null && this.extensions.get("statvfs@openssh.com").equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                this.extension_statvfs = true;
            }
            if (this.extensions.get("hardlink@openssh.com") != null && this.extensions.get("hardlink@openssh.com").equals("1")) {
                this.extension_hardlink = true;
            }
            this.lcwd = new File(".").getCanonicalPath();
        } catch (Exception e8) {
            if (!(e8 instanceof JSchException)) {
                throw new JSchException(e8.toString(), e8);
            }
            throw ((JSchException) e8);
        }
    }

    public SftpATTRS stat(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _stat(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e8) {
            if (e8 instanceof SftpException) {
                throw ((SftpException) e8);
            }
            throw new SftpException(4, "", e8);
        }
    }

    public SftpStatVFS statVFS(String str) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            return _statVFS(isUnique(remoteAbsolutePath(str)));
        } catch (Exception e8) {
            if (e8 instanceof SftpException) {
                throw ((SftpException) e8);
            }
            throw new SftpException(4, "", e8);
        }
    }

    public void symlink(String str, String str2) throws SftpException {
        if (this.server_version < 3) {
            throw new SftpException(8, "The remote sshd is too old to support symlink operation.");
        }
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            String strRemoteAbsolutePath2 = remoteAbsolutePath(str2);
            String strIsUnique = isUnique(strRemoteAbsolutePath);
            if (str.charAt(0) != '/') {
                strIsUnique = strIsUnique.substring(getCwd().length() + (!r6.endsWith("/")));
            }
            if (isPattern(strRemoteAbsolutePath2)) {
                throw new SftpException(4, strRemoteAbsolutePath2);
            }
            sendSYMLINK(Util.str2byte(strIsUnique, this.fEncoding), Util.str2byte(Util.unquote(strRemoteAbsolutePath2), this.fEncoding));
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 != 101) {
                throw new SftpException(4, "");
            }
            int i9 = this.buf.getInt();
            if (i9 == 0) {
                return;
            }
            throwStatusError(this.buf, i9);
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public String version() {
        return this.version;
    }

    private void sendPacketPath(byte b8, byte[] bArr, String str) throws Exception {
        this.packet.reset();
        int length = bArr.length + 9;
        if (str == null) {
            putHEAD(b8, length);
            Buffer buffer = this.buf;
            int i7 = this.seq;
            this.seq = i7 + 1;
            buffer.putInt(i7);
        } else {
            length += str.length() + 4;
            putHEAD(SSH_FXP_EXTENDED, length);
            Buffer buffer2 = this.buf;
            int i8 = this.seq;
            this.seq = i8 + 1;
            buffer2.putInt(i8);
            this.buf.putString(Util.str2byte(str));
        }
        this.buf.putString(bArr);
        getSession().write(this.packet, this, length + 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendREAD(byte[] bArr, long j7, int i7, RequestQueue requestQueue) throws Exception {
        this.packet.reset();
        putHEAD(SSH_FXP_READ, bArr.length + 21);
        Buffer buffer = this.buf;
        int i8 = this.seq;
        this.seq = i8 + 1;
        buffer.putInt(i8);
        this.buf.putString(bArr);
        this.buf.putLong(j7);
        this.buf.putInt(i7);
        getSession().write(this.packet, this, bArr.length + 25);
        if (requestQueue != null) {
            requestQueue.add(this.seq - 1, j7, i7);
        }
    }

    public void get(String str, String str2, SftpProgressMonitor sftpProgressMonitor) throws Throwable {
        get(str, str2, sftpProgressMonitor, 0);
    }

    public void put(String str, String str2, int i7) throws Throwable {
        put(str, str2, (SftpProgressMonitor) null, i7);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setEnv(Hashtable hashtable) {
        super.setEnv(hashtable);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setPtyType(String str, int i7, int i8, int i9, int i10) {
        super.setPtyType(str, i7, i8, i9, i10);
    }

    private boolean isPattern(String str, byte[][] bArr) {
        byte[] bArrStr2byte = Util.str2byte(str, UTF8);
        if (bArr != null) {
            bArr[0] = bArrStr2byte;
        }
        return isPattern(bArrStr2byte);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01a0 A[Catch: Exception -> 0x0131, TryCatch #6 {Exception -> 0x0131, blocks: (B:46:0x0102, B:48:0x010a, B:52:0x0119, B:53:0x0130, B:57:0x0136, B:59:0x014d, B:61:0x015c, B:69:0x018e, B:73:0x01a0, B:74:0x01a3), top: B:109:0x0102 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void get(java.lang.String r26, java.lang.String r27, com.jcraft.jsch.SftpProgressMonitor r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.get(java.lang.String, java.lang.String, com.jcraft.jsch.SftpProgressMonitor, int):void");
    }

    public void put(String str, String str2, SftpProgressMonitor sftpProgressMonitor) throws Throwable {
        put(str, str2, sftpProgressMonitor, 0);
    }

    @Override // com.jcraft.jsch.ChannelSession
    public /* bridge */ /* synthetic */ void setEnv(byte[] bArr, byte[] bArr2) {
        super.setEnv(bArr, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int fill(byte[] bArr, int i7, int i8) throws IOException {
        int i9 = i7;
        while (i8 > 0) {
            int i10 = this.io_in.read(bArr, i9, i8);
            if (i10 <= 0) {
                throw new IOException("inputstream is closed");
            }
            i9 += i10;
            i8 -= i10;
        }
        return i9 - i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0194  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void ls(java.lang.String r18, com.jcraft.jsch.ChannelSftp.LsEntrySelector r19) throws com.jcraft.jsch.SftpException {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.ChannelSftp.ls(java.lang.String, com.jcraft.jsch.ChannelSftp$LsEntrySelector):void");
    }

    public void put(String str, String str2, SftpProgressMonitor sftpProgressMonitor, int i7) throws Throwable {
        String str3;
        StringBuffer stringBuffer;
        String str4;
        String str5;
        int i8;
        String str6;
        StringBuffer stringBuffer2;
        FileInputStream fileInputStream;
        int iLastIndexOf;
        int i9 = 4;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strLocalAbsolutePath = localAbsolutePath(str);
            String strRemoteAbsolutePath = remoteAbsolutePath(str2);
            Vector vectorGlob_remote = glob_remote(strRemoteAbsolutePath);
            int size = vectorGlob_remote.size();
            if (size != 1) {
                if (size == 0) {
                    if (isPattern(strRemoteAbsolutePath)) {
                        throw new SftpException(4, strRemoteAbsolutePath);
                    }
                    Util.unquote(strRemoteAbsolutePath);
                }
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            String str7 = (String) vectorGlob_remote.elementAt(0);
            boolean zIsRemoteDir = isRemoteDir(str7);
            Vector vectorGlob_local = glob_local(strLocalAbsolutePath);
            int size2 = vectorGlob_local.size();
            if (zIsRemoteDir) {
                if (!str7.endsWith("/")) {
                    str7 = str7 + "/";
                }
                stringBuffer = new StringBuffer(str7);
                str3 = str7;
            } else {
                if (size2 > 1) {
                    throw new SftpException(4, "Copying multiple files, but the destination is missing or a file.");
                }
                str3 = str7;
                stringBuffer = null;
            }
            int i10 = 0;
            while (i10 < size2) {
                String str8 = (String) vectorGlob_local.elementAt(i10);
                if (zIsRemoteDir) {
                    int iLastIndexOf2 = str8.lastIndexOf(file_separatorc);
                    if (fs_is_bs && (iLastIndexOf = str8.lastIndexOf(47)) != -1 && iLastIndexOf > iLastIndexOf2) {
                        iLastIndexOf2 = iLastIndexOf;
                    }
                    if (iLastIndexOf2 == -1) {
                        stringBuffer.append(str8);
                    } else {
                        stringBuffer.append(str8.substring(iLastIndexOf2 + 1));
                    }
                    String string = stringBuffer.toString();
                    stringBuffer.delete(str3.length(), string.length());
                    str4 = string;
                } else {
                    str4 = str3;
                }
                long size3 = 0;
                if (i7 == 1) {
                    try {
                        size3 = _stat(str4).getSize();
                    } catch (Exception unused) {
                    }
                    long length = new File(str8).length();
                    if (length < size3) {
                        throw new SftpException(i9, "failed to resume for " + str4);
                    }
                    if (length == size3) {
                        return;
                    }
                }
                long j7 = size3;
                if (sftpProgressMonitor != null) {
                    stringBuffer2 = stringBuffer;
                    str5 = str4;
                    i8 = i10;
                    str6 = str8;
                    sftpProgressMonitor.init(0, str8, str4, new File(str8).length());
                    if (i7 == 1) {
                        sftpProgressMonitor.count(j7);
                    }
                } else {
                    str5 = str4;
                    i8 = i10;
                    str6 = str8;
                    stringBuffer2 = stringBuffer;
                }
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(str6);
                    try {
                        _put(fileInputStream2, str5, sftpProgressMonitor, i7);
                        fileInputStream2.close();
                        i10 = i8 + 1;
                        stringBuffer = stringBuffer2;
                        i9 = 4;
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = null;
                }
            }
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, e8.toString(), e8);
            }
            throw ((SftpException) e8);
        }
    }

    private boolean isPattern(String str) {
        return isPattern(str, null);
    }

    private void putHEAD(byte b8, int i7) throws Exception {
        putHEAD(this.buf, b8, i7);
    }

    private void sendPacketPath(byte b8, byte[] bArr, byte[] bArr2) throws Exception {
        sendPacketPath(b8, bArr, bArr2, null);
    }

    private void sendPacketPath(byte b8, byte[] bArr, byte[] bArr2, String str) throws Exception {
        this.packet.reset();
        int length = bArr.length + 13 + bArr2.length;
        if (str == null) {
            putHEAD(b8, length);
            Buffer buffer = this.buf;
            int i7 = this.seq;
            this.seq = i7 + 1;
            buffer.putInt(i7);
        } else {
            length += str.length() + 4;
            putHEAD(SSH_FXP_EXTENDED, length);
            Buffer buffer2 = this.buf;
            int i8 = this.seq;
            this.seq = i8 + 1;
            buffer2.putInt(i8);
            this.buf.putString(Util.str2byte(str));
        }
        this.buf.putString(bArr);
        this.buf.putString(bArr2);
        getSession().write(this.packet, this, length + 4);
    }

    private SftpATTRS _stat(String str) throws SftpException {
        return _stat(Util.str2byte(str, this.fEncoding));
    }

    private SftpStatVFS _statVFS(String str) throws SftpException {
        return _statVFS(Util.str2byte(str, this.fEncoding));
    }

    public void put(InputStream inputStream, String str) throws SftpException {
        put(inputStream, str, (SftpProgressMonitor) null, 0);
    }

    public void put(InputStream inputStream, String str, int i7) throws SftpException {
        put(inputStream, str, (SftpProgressMonitor) null, i7);
    }

    public void put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        put(inputStream, str, sftpProgressMonitor, 0);
    }

    public void put(InputStream inputStream, String str, SftpProgressMonitor sftpProgressMonitor, int i7) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strRemoteAbsolutePath = remoteAbsolutePath(str);
            Vector vectorGlob_remote = glob_remote(strRemoteAbsolutePath);
            int size = vectorGlob_remote.size();
            if (size != 1) {
                if (size == 0) {
                    if (isPattern(strRemoteAbsolutePath)) {
                        throw new SftpException(4, strRemoteAbsolutePath);
                    }
                    Util.unquote(strRemoteAbsolutePath);
                }
                throw new SftpException(4, vectorGlob_remote.toString());
            }
            String str2 = (String) vectorGlob_remote.elementAt(0);
            if (sftpProgressMonitor != null) {
                try {
                    sftpProgressMonitor.init(0, "-", str2, -1L);
                } catch (Exception e8) {
                    e = e8;
                    str = str2;
                    if (e instanceof SftpException) {
                        SftpException sftpException = (SftpException) e;
                        if (sftpException.id == 4 && isRemoteDir(str)) {
                            throw new SftpException(4, str + " is a directory");
                        }
                        throw sftpException;
                    }
                    throw new SftpException(4, e.toString(), e);
                }
            }
            _put(inputStream, str2, sftpProgressMonitor, i7);
        } catch (Exception e9) {
            e = e9;
        }
    }

    public void get(String str, OutputStream outputStream) throws SftpException {
        get(str, outputStream, null, 0, 0L);
    }

    public void get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        get(str, outputStream, sftpProgressMonitor, 0, 0L);
    }

    public void get(String str, OutputStream outputStream, SftpProgressMonitor sftpProgressMonitor, int i7, long j7) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(1, strIsUnique, "??", _stat(strIsUnique).getSize());
                if (i7 == 1) {
                    sftpProgressMonitor.count(j7);
                }
            }
            _get(strIsUnique, outputStream, sftpProgressMonitor, i7, j7);
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public InputStream get(String str) throws SftpException {
        return get(str, (SftpProgressMonitor) null, 0L);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor) throws SftpException {
        return get(str, sftpProgressMonitor, 0L);
    }

    public InputStream get(String str, int i7) throws SftpException {
        return get(str, (SftpProgressMonitor) null, 0L);
    }

    public OutputStream put(String str) throws SftpException {
        return put(str, (SftpProgressMonitor) null, 0);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor, int i7) throws SftpException {
        return get(str, sftpProgressMonitor, 0L);
    }

    public OutputStream put(String str, int i7) throws SftpException {
        return put(str, (SftpProgressMonitor) null, i7);
    }

    public InputStream get(String str, SftpProgressMonitor sftpProgressMonitor, long j7) throws SftpException {
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            byte[] bArrStr2byte = Util.str2byte(strIsUnique, this.fEncoding);
            SftpATTRS sftpATTRS_stat = _stat(bArrStr2byte);
            if (sftpProgressMonitor != null) {
                sftpProgressMonitor.init(1, strIsUnique, "??", sftpATTRS_stat.getSize());
            }
            sendOPENR(bArrStr2byte);
            Header header = header(this.buf, new Header());
            int i7 = header.length;
            int i8 = header.type;
            fill(this.buf, i7);
            if (i8 != 101 && i8 != 102) {
                throw new SftpException(4, "");
            }
            if (i8 == 101) {
                throwStatusError(this.buf, this.buf.getInt());
            }
            byte[] string = this.buf.getString();
            this.rq.init();
            return new InputStream(j7, sftpProgressMonitor, string) { // from class: com.jcraft.jsch.ChannelSftp.2
                Header header;
                long offset;
                long request_offset;
                final /* synthetic */ byte[] val$handle;
                final /* synthetic */ SftpProgressMonitor val$monitor;
                final /* synthetic */ long val$skip;
                boolean closed = false;
                int rest_length = 0;
                byte[] _data = new byte[1];
                byte[] rest_byte = new byte[1024];
                int request_max = 1;

                {
                    this.val$skip = j7;
                    this.val$monitor = sftpProgressMonitor;
                    this.val$handle = string;
                    this.offset = j7;
                    this.header = ChannelSftp.this.new Header();
                    this.request_offset = this.offset;
                }

                @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    if (this.closed) {
                        return;
                    }
                    this.closed = true;
                    SftpProgressMonitor sftpProgressMonitor2 = this.val$monitor;
                    if (sftpProgressMonitor2 != null) {
                        sftpProgressMonitor2.end();
                    }
                    ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                    try {
                        ChannelSftp.this._sendCLOSE(this.val$handle, this.header);
                    } catch (Exception unused) {
                        throw new IOException("error");
                    }
                }

                @Override // java.io.InputStream
                public int read() throws IOException {
                    if (this.closed || read(this._data, 0, 1) == -1) {
                        return -1;
                    }
                    return this._data[0] & 255;
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr) throws IOException {
                    if (this.closed) {
                        return -1;
                    }
                    return read(bArr, 0, bArr.length);
                }

                @Override // java.io.InputStream
                public int read(byte[] bArr, int i9, int i10) throws IOException {
                    int length = i10;
                    if (this.closed) {
                        return -1;
                    }
                    bArr.getClass();
                    if (i9 < 0 || length < 0 || i9 + length > bArr.length) {
                        throw new IndexOutOfBoundsException();
                    }
                    int i11 = 0;
                    if (length == 0) {
                        return 0;
                    }
                    int i12 = this.rest_length;
                    if (i12 <= 0) {
                        if (ChannelSftp.this.buf.buffer.length - 13 < length) {
                            length = ChannelSftp.this.buf.buffer.length - 13;
                        }
                        if (ChannelSftp.this.server_version == 0 && length > 1024) {
                            length = 1024;
                        }
                        ChannelSftp.this.rq.count();
                        int length2 = ChannelSftp.this.server_version != 0 ? ChannelSftp.this.buf.buffer.length - 13 : 1024;
                        while (ChannelSftp.this.rq.count() < this.request_max) {
                            try {
                                ChannelSftp channelSftp = ChannelSftp.this;
                                channelSftp.sendREAD(this.val$handle, this.request_offset, length2, channelSftp.rq);
                                this.request_offset += (long) length2;
                            } catch (Exception unused) {
                                throw new IOException("error");
                            }
                        }
                        ChannelSftp channelSftp2 = ChannelSftp.this;
                        Header header2 = channelSftp2.header(channelSftp2.buf, this.header);
                        this.header = header2;
                        this.rest_length = header2.length;
                        int i13 = header2.type;
                        int i14 = header2.rid;
                        try {
                            RequestQueue.Request request = ChannelSftp.this.rq.get(this.header.rid);
                            if (i13 != 101 && i13 != 103) {
                                throw new IOException("error");
                            }
                            if (i13 != 101) {
                                ChannelSftp.this.buf.rewind();
                                ChannelSftp channelSftp3 = ChannelSftp.this;
                                channelSftp3.fill(channelSftp3.buf.buffer, 0, 4);
                                int i15 = ChannelSftp.this.buf.getInt();
                                int i16 = this.rest_length - 4;
                                this.rest_length = i16;
                                int i17 = i16 - i15;
                                long j8 = i15;
                                this.offset += j8;
                                if (i15 <= 0) {
                                    return 0;
                                }
                                if (i15 <= length) {
                                    length = i15;
                                }
                                int i18 = ChannelSftp.this.io_in.read(bArr, i9, length);
                                if (i18 < 0) {
                                    return -1;
                                }
                                int i19 = i15 - i18;
                                this.rest_length = i19;
                                if (i19 > 0) {
                                    if (this.rest_byte.length < i19) {
                                        this.rest_byte = new byte[i19];
                                    }
                                    while (i19 > 0) {
                                        int i20 = ChannelSftp.this.io_in.read(this.rest_byte, i11, i19);
                                        if (i20 <= 0) {
                                            break;
                                        }
                                        i11 += i20;
                                        i19 -= i20;
                                    }
                                }
                                if (i17 > 0) {
                                    ChannelSftp.this.io_in.skip(i17);
                                }
                                if (j8 < request.length) {
                                    ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                                    try {
                                        ChannelSftp channelSftp4 = ChannelSftp.this;
                                        channelSftp4.sendREAD(this.val$handle, request.offset + j8, (int) (request.length - j8), channelSftp4.rq);
                                        this.request_offset = request.offset + request.length;
                                    } catch (Exception unused2) {
                                        throw new IOException("error");
                                    }
                                }
                                if (this.request_max < ChannelSftp.this.rq.size()) {
                                    this.request_max++;
                                }
                                SftpProgressMonitor sftpProgressMonitor2 = this.val$monitor;
                                if (sftpProgressMonitor2 == null || sftpProgressMonitor2.count(i18)) {
                                    return i18;
                                }
                                close();
                                return -1;
                            }
                            ChannelSftp channelSftp5 = ChannelSftp.this;
                            channelSftp5.fill(channelSftp5.buf, this.rest_length);
                            int i21 = ChannelSftp.this.buf.getInt();
                            this.rest_length = 0;
                            if (i21 == 1) {
                                close();
                                return -1;
                            }
                            throw new IOException("error");
                        } catch (RequestQueue.OutOfOrderException e8) {
                            this.request_offset = e8.offset;
                            skip(this.header.length);
                            ChannelSftp.this.rq.cancel(this.header, ChannelSftp.this.buf);
                            return 0;
                        } catch (SftpException e9) {
                            throw new IOException("error: " + e9.toString());
                        }
                    }
                    if (i12 <= length) {
                        length = i12;
                    }
                    System.arraycopy(this.rest_byte, 0, bArr, i9, length);
                    int i22 = this.rest_length;
                    if (length != i22) {
                        byte[] bArr2 = this.rest_byte;
                        System.arraycopy(bArr2, length, bArr2, 0, i22 - length);
                    }
                    SftpProgressMonitor sftpProgressMonitor3 = this.val$monitor;
                    if (sftpProgressMonitor3 != null && !sftpProgressMonitor3.count(length)) {
                        close();
                        return -1;
                    }
                    this.rest_length -= length;
                    return length;
                }
            };
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }

    public OutputStream put(String str, SftpProgressMonitor sftpProgressMonitor, int i7) throws SftpException {
        return put(str, sftpProgressMonitor, i7, 0L);
    }

    public OutputStream put(String str, final SftpProgressMonitor sftpProgressMonitor, int i7, long j7) throws SftpException {
        long size;
        try {
            ((Channel.MyPipedInputStream) this.io_in).updateReadSide();
            String strIsUnique = isUnique(remoteAbsolutePath(str));
            if (!isRemoteDir(strIsUnique)) {
                byte[] bArrStr2byte = Util.str2byte(strIsUnique, this.fEncoding);
                if (i7 == 1 || i7 == 2) {
                    try {
                        size = _stat(bArrStr2byte).getSize();
                    } catch (Exception unused) {
                        size = 0;
                    }
                } else {
                    size = 0;
                }
                long j8 = size;
                if (sftpProgressMonitor != null) {
                    sftpProgressMonitor.init(0, "-", strIsUnique, -1L);
                }
                if (i7 == 0) {
                    sendOPENW(bArrStr2byte);
                } else {
                    sendOPENA(bArrStr2byte);
                }
                Header header = header(this.buf, new Header());
                int i8 = header.length;
                int i9 = header.type;
                fill(this.buf, i8);
                if (i9 != 101 && i9 != 102) {
                    throw new SftpException(4, "");
                }
                if (i9 == 101) {
                    throwStatusError(this.buf, this.buf.getInt());
                }
                final byte[] string = this.buf.getString();
                final long[] jArr = {(i7 == 1 || i7 == 2) ? j7 + j8 : j7};
                return new OutputStream() { // from class: com.jcraft.jsch.ChannelSftp.1
                    private Header header;
                    private boolean init = true;
                    private boolean isClosed = false;
                    private int[] ackid = new int[1];
                    private int startid = 0;
                    private int _ackid = 0;
                    private int ackcount = 0;
                    private int writecount = 0;
                    byte[] _data = new byte[1];

                    {
                        this.header = ChannelSftp.this.new Header();
                    }

                    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() throws IOException {
                        if (this.isClosed) {
                            return;
                        }
                        flush();
                        SftpProgressMonitor sftpProgressMonitor2 = sftpProgressMonitor;
                        if (sftpProgressMonitor2 != null) {
                            sftpProgressMonitor2.end();
                        }
                        try {
                            ChannelSftp.this._sendCLOSE(string, this.header);
                            this.isClosed = true;
                        } catch (IOException e8) {
                            throw e8;
                        } catch (Exception e9) {
                            throw new IOException(e9.toString());
                        }
                    }

                    @Override // java.io.OutputStream, java.io.Flushable
                    public void flush() throws IOException {
                        if (this.isClosed) {
                            throw new IOException("stream already closed");
                        }
                        if (this.init) {
                            return;
                        }
                        while (this.writecount > this.ackcount && ChannelSftp.this.checkStatus(null, this.header)) {
                            try {
                                this.ackcount++;
                            } catch (SftpException e8) {
                                throw new IOException(e8.toString());
                            }
                        }
                    }

                    @Override // java.io.OutputStream
                    public void write(byte[] bArr) throws IOException {
                        write(bArr, 0, bArr.length);
                    }

                    @Override // java.io.OutputStream
                    public void write(byte[] bArr, int i10, int i11) throws IOException {
                        if (this.init) {
                            this.startid = ChannelSftp.this.seq;
                            this._ackid = ChannelSftp.this.seq;
                            this.init = false;
                        }
                        if (this.isClosed) {
                            throw new IOException("stream already closed");
                        }
                        int i12 = i11;
                        while (i12 > 0) {
                            try {
                                int iSendWRITE = ChannelSftp.this.sendWRITE(string, jArr[0], bArr, i10, i12);
                                this.writecount++;
                                long[] jArr2 = jArr;
                                jArr2[0] = jArr2[0] + ((long) iSendWRITE);
                                i10 += iSendWRITE;
                                i12 -= iSendWRITE;
                                if (ChannelSftp.this.seq - 1 == this.startid || ChannelSftp.this.io_in.available() >= 1024) {
                                    while (ChannelSftp.this.io_in.available() > 0 && ChannelSftp.this.checkStatus(this.ackid, this.header)) {
                                        int i13 = this.ackid[0];
                                        this._ackid = i13;
                                        if (this.startid > i13 || i13 > ChannelSftp.this.seq - 1) {
                                            throw new SftpException(4, "");
                                        }
                                        this.ackcount++;
                                    }
                                }
                            } catch (IOException e8) {
                                throw e8;
                            } catch (Exception e9) {
                                throw new IOException(e9.toString());
                            }
                        }
                        SftpProgressMonitor sftpProgressMonitor2 = sftpProgressMonitor;
                        if (sftpProgressMonitor2 != null && !sftpProgressMonitor2.count(i11)) {
                            close();
                            throw new IOException("canceled");
                        }
                    }

                    @Override // java.io.OutputStream
                    public void write(int i10) throws IOException {
                        byte[] bArr = this._data;
                        bArr[0] = (byte) i10;
                        write(bArr, 0, 1);
                    }
                };
            }
            throw new SftpException(4, strIsUnique + " is a directory");
        } catch (Exception e8) {
            if (!(e8 instanceof SftpException)) {
                throw new SftpException(4, "", e8);
            }
            throw ((SftpException) e8);
        }
    }
}
