package com.jcraft.jsch.jce;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.RSAPrivateKeySpec;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class SignatureRSA implements com.jcraft.jsch.SignatureRSA {
    KeyFactory keyFactory;
    Signature signature;

    @Override // com.jcraft.jsch.Signature
    public void init() throws Exception {
        this.signature = Signature.getInstance("SHA1withRSA");
        this.keyFactory = KeyFactory.getInstance("RSA");
    }

    @Override // com.jcraft.jsch.SignatureRSA
    public void setPrvKey(byte[] bArr, byte[] bArr2) throws Exception {
        this.signature.initSign(this.keyFactory.generatePrivate(new RSAPrivateKeySpec(new BigInteger(bArr2), new BigInteger(bArr))));
    }

    @Override // com.jcraft.jsch.SignatureRSA
    public void setPubKey(byte[] bArr, byte[] bArr2) throws Exception {
        this.signature.initVerify(this.keyFactory.generatePublic(new RSAPublicKeySpec(new BigInteger(bArr2), new BigInteger(bArr))));
    }

    @Override // com.jcraft.jsch.Signature
    public byte[] sign() throws Exception {
        return this.signature.sign();
    }

    @Override // com.jcraft.jsch.Signature
    public void update(byte[] bArr) throws Exception {
        this.signature.update(bArr);
    }

    @Override // com.jcraft.jsch.Signature
    public boolean verify(byte[] bArr) throws Exception {
        byte b8;
        byte b9;
        byte b10 = bArr[0];
        if (b10 == 0 && (b8 = bArr[1]) == 0 && (b9 = bArr[2]) == 0) {
            int i7 = ((b10 << 24) & ViewCompat.MEASURED_STATE_MASK) | ((b8 << 16) & 16711680) | ((b9 << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr[3] & 255);
            int i8 = ((bArr[4 + i7] << 24) & ViewCompat.MEASURED_STATE_MASK) | (16711680 & (bArr[i7 + 5] << 16)) | (65280 & (bArr[i7 + 6] << 8)) | (bArr[i7 + 7] & 255);
            byte[] bArr2 = new byte[i8];
            System.arraycopy(bArr, i7 + 8, bArr2, 0, i8);
            bArr = bArr2;
        }
        return this.signature.verify(bArr);
    }
}
