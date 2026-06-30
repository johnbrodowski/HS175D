package com.jcraft.jsch.jce;

import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.DSAPrivateKeySpec;
import java.security.spec.DSAPublicKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class SignatureDSA implements com.jcraft.jsch.SignatureDSA {
    KeyFactory keyFactory;
    Signature signature;

    @Override // com.jcraft.jsch.Signature
    public void init() throws Exception {
        this.signature = Signature.getInstance("SHA1withDSA");
        this.keyFactory = KeyFactory.getInstance("DSA");
    }

    @Override // com.jcraft.jsch.SignatureDSA
    public void setPrvKey(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.signature.initSign(this.keyFactory.generatePrivate(new DSAPrivateKeySpec(new BigInteger(bArr), new BigInteger(bArr2), new BigInteger(bArr3), new BigInteger(bArr4))));
    }

    @Override // com.jcraft.jsch.SignatureDSA
    public void setPubKey(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws Exception {
        this.signature.initVerify(this.keyFactory.generatePublic(new DSAPublicKeySpec(new BigInteger(bArr), new BigInteger(bArr2), new BigInteger(bArr3), new BigInteger(bArr4))));
    }

    @Override // com.jcraft.jsch.Signature
    public byte[] sign() throws Exception {
        byte[] bArrSign = this.signature.sign();
        int i7 = bArrSign[3] & 255;
        byte[] bArr = new byte[i7];
        System.arraycopy(bArrSign, 4, bArr, 0, i7);
        int i8 = bArrSign[i7 + 5] & 255;
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArrSign, i7 + 6, bArr2, 0, i8);
        byte[] bArr3 = new byte[40];
        int i9 = i7 > 20 ? 1 : 0;
        int i10 = i7 > 20 ? 0 : 20 - i7;
        if (i7 > 20) {
            i7 = 20;
        }
        System.arraycopy(bArr, i9, bArr3, i10, i7);
        int i11 = i8 > 20 ? 1 : 0;
        int i12 = i8 > 20 ? 20 : 40 - i8;
        if (i8 > 20) {
            i8 = 20;
        }
        System.arraycopy(bArr2, i11, bArr3, i12, i8);
        return bArr3;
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
        int i9 = (bArr[0] & 128) != 0 ? 1 : 0;
        byte b11 = (bArr[20] & 128) != 0 ? (byte) 1 : (byte) 0;
        byte[] bArr3 = new byte[bArr.length + 6 + i9 + b11];
        bArr3[0] = 48;
        bArr3[1] = 44;
        byte b12 = (byte) (44 + i9);
        bArr3[1] = b12;
        bArr3[1] = (byte) (b12 + b11);
        bArr3[2] = 2;
        bArr3[3] = 20;
        bArr3[3] = (byte) (20 + i9);
        System.arraycopy(bArr, 0, bArr3, i9 + 4, 20);
        bArr3[bArr3[3] + 4] = 2;
        bArr3[bArr3[3] + 5] = 20;
        int i10 = bArr3[3] + 5;
        bArr3[i10] = (byte) (bArr3[i10] + b11);
        System.arraycopy(bArr, 20, bArr3, bArr3[3] + 6 + b11, 20);
        return this.signature.verify(bArr3);
    }
}
