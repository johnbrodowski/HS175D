package com.jcraft.jsch;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class IO {
    InputStream in;
    OutputStream out;
    OutputStream out_ext;
    private boolean in_dontclose = false;
    private boolean out_dontclose = false;
    private boolean out_ext_dontclose = false;

    public void close() {
        try {
            InputStream inputStream = this.in;
            if (inputStream != null && !this.in_dontclose) {
                inputStream.close();
            }
            this.in = null;
        } catch (Exception unused) {
        }
        out_close();
        try {
            OutputStream outputStream = this.out_ext;
            if (outputStream != null && !this.out_ext_dontclose) {
                outputStream.close();
            }
            this.out_ext = null;
        } catch (Exception unused2) {
        }
    }

    int getByte() throws IOException {
        return this.in.read();
    }

    void out_close() {
        try {
            OutputStream outputStream = this.out;
            if (outputStream != null && !this.out_dontclose) {
                outputStream.close();
            }
            this.out = null;
        } catch (Exception unused) {
        }
    }

    public void put(Packet packet) throws IOException {
        OutputStream outputStream = this.out;
        Buffer buffer = packet.buffer;
        outputStream.write(buffer.buffer, 0, buffer.index);
        this.out.flush();
    }

    void put_ext(byte[] bArr, int i7, int i8) throws IOException {
        this.out_ext.write(bArr, i7, i8);
        this.out_ext.flush();
    }

    void setExtOutputStream(OutputStream outputStream) {
        this.out_ext = outputStream;
    }

    void setInputStream(InputStream inputStream) {
        this.in = inputStream;
    }

    void setOutputStream(OutputStream outputStream) {
        this.out = outputStream;
    }

    void getByte(byte[] bArr) throws IOException {
        getByte(bArr, 0, bArr.length);
    }

    void setExtOutputStream(OutputStream outputStream, boolean z7) {
        this.out_ext_dontclose = z7;
        setExtOutputStream(outputStream);
    }

    void setInputStream(InputStream inputStream, boolean z7) {
        this.in_dontclose = z7;
        setInputStream(inputStream);
    }

    void setOutputStream(OutputStream outputStream, boolean z7) {
        this.out_dontclose = z7;
        setOutputStream(outputStream);
    }

    void getByte(byte[] bArr, int i7, int i8) throws IOException {
        do {
            int i9 = this.in.read(bArr, i7, i8);
            if (i9 < 0) {
                throw new IOException("End of IO Stream Read");
            }
            i7 += i9;
            i8 -= i9;
        } while (i8 > 0);
    }

    void put(byte[] bArr, int i7, int i8) throws IOException {
        this.out.write(bArr, i7, i8);
        this.out.flush();
    }
}
