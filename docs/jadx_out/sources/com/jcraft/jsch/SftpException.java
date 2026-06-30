package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public class SftpException extends Exception {
    private Throwable cause;
    public int id;

    public SftpException(int i7, String str) {
        super(str);
        this.cause = null;
        this.id = i7;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.id + ": " + getMessage();
    }

    public SftpException(int i7, String str, Throwable th) {
        super(str);
        this.id = i7;
        this.cause = th;
    }
}
