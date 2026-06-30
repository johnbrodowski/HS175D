package com.jcraft.jsch.jce;

import com.jcraft.jsch.JSchException;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import javax.crypto.KeyAgreement;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class DH implements com.jcraft.jsch.DH {
    BigInteger K;
    byte[] K_array;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    BigInteger f6730e;
    byte[] e_array;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    BigInteger f6731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    BigInteger f6732g;
    private KeyAgreement myKeyAgree;
    private KeyPairGenerator myKpairGen;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    BigInteger f6733p;

    @Override // com.jcraft.jsch.DH
    public void checkRange() throws Exception {
    }

    @Override // com.jcraft.jsch.DH
    public byte[] getE() throws Exception {
        if (this.f6730e == null) {
            this.myKpairGen.initialize(new DHParameterSpec(this.f6733p, this.f6732g));
            KeyPair keyPairGenerateKeyPair = this.myKpairGen.generateKeyPair();
            this.myKeyAgree.init(keyPairGenerateKeyPair.getPrivate());
            BigInteger y7 = ((DHPublicKey) keyPairGenerateKeyPair.getPublic()).getY();
            this.f6730e = y7;
            this.e_array = y7.toByteArray();
        }
        return this.e_array;
    }

    @Override // com.jcraft.jsch.DH
    public byte[] getK() throws Exception {
        if (this.K == null) {
            this.myKeyAgree.doPhase(KeyFactory.getInstance("DH").generatePublic(new DHPublicKeySpec(this.f6731f, this.f6733p, this.f6732g)), true);
            byte[] bArrGenerateSecret = this.myKeyAgree.generateSecret();
            BigInteger bigInteger = new BigInteger(1, bArrGenerateSecret);
            this.K = bigInteger;
            bigInteger.toByteArray();
            this.K_array = bArrGenerateSecret;
        }
        return this.K_array;
    }

    @Override // com.jcraft.jsch.DH
    public void init() throws Exception {
        this.myKpairGen = KeyPairGenerator.getInstance("DH");
        this.myKeyAgree = KeyAgreement.getInstance("DH");
    }

    @Override // com.jcraft.jsch.DH
    public void setF(byte[] bArr) {
        setF(new BigInteger(1, bArr));
    }

    @Override // com.jcraft.jsch.DH
    public void setG(byte[] bArr) {
        setG(new BigInteger(1, bArr));
    }

    @Override // com.jcraft.jsch.DH
    public void setP(byte[] bArr) {
        setP(new BigInteger(1, bArr));
    }

    private void checkRange(BigInteger bigInteger) throws Exception {
        BigInteger bigInteger2 = BigInteger.ONE;
        BigInteger bigIntegerSubtract = this.f6733p.subtract(bigInteger2);
        if (bigInteger2.compareTo(bigInteger) >= 0 || bigInteger.compareTo(bigIntegerSubtract) >= 0) {
            throw new JSchException("invalid DH value");
        }
    }

    void setF(BigInteger bigInteger) {
        this.f6731f = bigInteger;
    }

    void setG(BigInteger bigInteger) {
        this.f6732g = bigInteger;
    }

    void setP(BigInteger bigInteger) {
        this.f6733p = bigInteger;
    }
}
