package com.jcraft.jsch.jce;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

/* JADX INFO: loaded from: classes.dex */
public class KeyPairGenRSA implements com.jcraft.jsch.KeyPairGenRSA {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f6742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    byte[] f6743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte[] f6744e;
    byte[] ep;
    byte[] eq;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    byte[] f6745n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    byte[] f6746p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    byte[] f6747q;

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getC() {
        return this.f6742c;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getD() {
        return this.f6743d;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getE() {
        return this.f6744e;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getEP() {
        return this.ep;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getEQ() {
        return this.eq;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getN() {
        return this.f6745n;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getP() {
        return this.f6746p;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public byte[] getQ() {
        return this.f6747q;
    }

    @Override // com.jcraft.jsch.KeyPairGenRSA
    public void init(int i7) throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(i7, new SecureRandom());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        RSAPrivateKey rSAPrivateKey = (RSAPrivateKey) privateKey;
        this.f6743d = rSAPrivateKey.getPrivateExponent().toByteArray();
        this.f6744e = ((RSAPublicKey) publicKey).getPublicExponent().toByteArray();
        this.f6745n = rSAPrivateKey.getModulus().toByteArray();
        RSAPrivateCrtKey rSAPrivateCrtKey = (RSAPrivateCrtKey) privateKey;
        this.f6742c = rSAPrivateCrtKey.getCrtCoefficient().toByteArray();
        this.ep = rSAPrivateCrtKey.getPrimeExponentP().toByteArray();
        this.eq = rSAPrivateCrtKey.getPrimeExponentQ().toByteArray();
        this.f6746p = rSAPrivateCrtKey.getPrimeP().toByteArray();
        this.f6747q = rSAPrivateCrtKey.getPrimeQ().toByteArray();
    }
}
