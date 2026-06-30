package com.hy.syma.usb;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6241f;

    public g() {
        this.f6238c = -1;
        this.f6241f = 0;
    }

    public static boolean f(String str) {
        return str != null && Pattern.matches("^[-+]?\\d+$", str);
    }

    public int a() {
        return this.f6239d;
    }

    public String b() {
        return this.f6236a;
    }

    public int c() {
        return this.f6238c;
    }

    public String d() {
        return this.f6237b;
    }

    public int e() {
        return this.f6241f;
    }

    public String toString() {
        return "USBAoaHeart{hwver='" + this.f6236a + "', swver='" + this.f6237b + "', pairflag=" + this.f6238c + "', channel=" + this.f6239d + "', wifissid='" + this.f6240e + "', wifirssi='" + this.f6241f + "'}";
    }

    public g(byte[] bArr) {
        this.f6238c = -1;
        this.f6241f = 0;
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, 0, bArr2, 0, 8);
        this.f6236a = new String(bArr2);
        byte[] bArr3 = new byte[8];
        System.arraycopy(bArr, 8, bArr3, 0, 8);
        this.f6237b = new String(bArr3);
        this.f6238c = bArr[16] & 255;
        this.f6239d = bArr[17] & 255;
        byte[] bArr4 = new byte[15];
        System.arraycopy(bArr, 18, bArr4, 0, 15);
        this.f6240e = new String(bArr4);
        byte[] bArr5 = new byte[4];
        System.arraycopy(bArr, 33, bArr5, 0, 4);
        String strReplaceAll = new String(bArr5, StandardCharsets.UTF_8).replaceAll("[^\\p{Print}]", "");
        if (f(strReplaceAll)) {
            this.f6241f = Integer.parseInt(strReplaceAll);
        }
    }
}
