package com.jcraft.jsch.jce;

import com.jcraft.jsch.JSchException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes.dex */
public class KeyPairGenECDSA implements com.jcraft.jsch.KeyPairGenECDSA {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte[] f6739d;
    ECParameterSpec params;
    ECPrivateKey prvKey;
    ECPublicKey pubKey;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    byte[] f6740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    byte[] f6741s;

    private void bzero(byte[] bArr) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr[i7] = 0;
        }
    }

    private byte[] chop0(byte[] bArr) {
        if (bArr[0] != 0 || (bArr[1] & 128) == 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        bzero(bArr);
        return bArr2;
    }

    private byte[] insert0(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        bzero(bArr);
        return bArr2;
    }

    @Override // com.jcraft.jsch.KeyPairGenECDSA
    public byte[] getD() {
        return this.f6739d;
    }

    ECPrivateKey getPrivateKey() {
        return this.prvKey;
    }

    ECPublicKey getPublicKey() {
        return this.pubKey;
    }

    @Override // com.jcraft.jsch.KeyPairGenECDSA
    public byte[] getR() {
        return this.f6740r;
    }

    @Override // com.jcraft.jsch.KeyPairGenECDSA
    public byte[] getS() {
        return this.f6741s;
    }

    @Override // com.jcraft.jsch.KeyPairGenECDSA
    public void init(int i7) throws Exception {
        String str;
        if (i7 == 256) {
            str = "secp256r1";
        } else if (i7 == 384) {
            str = "secp384r1";
        } else {
            if (i7 != 521) {
                throw new JSchException("unsupported key size: " + i7);
            }
            str = "secp521r1";
        }
        for (int i8 = 0; i8 < 1000; i8++) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
            keyPairGenerator.initialize(new ECGenParameterSpec(str));
            KeyPair keyPairGenKeyPair = keyPairGenerator.genKeyPair();
            this.prvKey = (ECPrivateKey) keyPairGenKeyPair.getPrivate();
            ECPublicKey eCPublicKey = (ECPublicKey) keyPairGenKeyPair.getPublic();
            this.pubKey = eCPublicKey;
            this.params = eCPublicKey.getParams();
            this.f6739d = this.prvKey.getS().toByteArray();
            ECPoint w7 = this.pubKey.getW();
            this.f6740r = w7.getAffineX().toByteArray();
            byte[] byteArray = w7.getAffineY().toByteArray();
            this.f6741s = byteArray;
            byte[] bArr = this.f6740r;
            if (bArr.length == byteArray.length && ((i7 == 256 && bArr.length == 32) || ((i7 == 384 && bArr.length == 48) || (i7 == 521 && bArr.length == 66)))) {
                break;
            }
        }
        byte[] bArr2 = this.f6739d;
        if (bArr2.length < this.f6740r.length) {
            this.f6739d = insert0(bArr2);
        }
    }
}
