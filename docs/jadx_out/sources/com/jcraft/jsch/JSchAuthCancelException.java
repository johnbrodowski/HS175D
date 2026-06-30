package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
class JSchAuthCancelException extends JSchException {
    String method;

    JSchAuthCancelException() {
    }

    public String getMethod() {
        return this.method;
    }

    JSchAuthCancelException(String str) {
        super(str);
        this.method = str;
    }
}
