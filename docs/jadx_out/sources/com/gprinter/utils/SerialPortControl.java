package com.gprinter.utils;

import android.util.Log;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class SerialPortControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FileDescriptor f3348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileInputStream f3349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FileOutputStream f3350c;

    static {
        System.loadLibrary("serial_port");
    }

    public SerialPortControl(File file, int i7, int i8) throws IOException {
        if (file == null) {
            return;
        }
        if (!file.canRead() || !file.canWrite()) {
            try {
                Process processExec = Runtime.getRuntime().exec("/system/bin/su");
                processExec.getOutputStream().write(("chmod 666 " + file.getAbsolutePath() + "\nexit\n").getBytes());
                if (processExec.waitFor() != 0 || !file.canRead() || !file.canWrite()) {
                    throw new SecurityException();
                }
            } catch (Exception e8) {
                Log.e("SerialPortControl", "SerialPortControl.class use shell command error", e8);
            }
        }
        FileDescriptor fileDescriptorOpen = open(file.getAbsolutePath(), i7, i8);
        this.f3348a = fileDescriptorOpen;
        if (fileDescriptorOpen == null) {
            Log.e("SerialPortControl", "native open returns null");
            throw new IOException();
        }
        this.f3349b = new FileInputStream(this.f3348a);
        this.f3350c = new FileOutputStream(this.f3348a);
    }

    private native FileDescriptor open(String str, int i7, int i8);

    public InputStream a() {
        return this.f3349b;
    }

    public OutputStream b() {
        return this.f3350c;
    }

    public native void close();
}
