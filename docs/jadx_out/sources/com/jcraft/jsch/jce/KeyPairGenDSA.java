package com.jcraft.jsch.jce;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.DSAKey;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;

/* JADX INFO: loaded from: classes.dex */
public class KeyPairGenDSA implements com.jcraft.jsch.KeyPairGenDSA {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f6734g;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    byte[] f6735p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    byte[] f6736q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    byte[] f6737x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    byte[] f6738y;

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getG() {
        return this.f6734g;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getP() {
        return this.f6735p;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getQ() {
        return this.f6736q;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getX() {
        return this.f6737x;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public byte[] getY() {
        return this.f6738y;
    }

    @Override // com.jcraft.jsch.KeyPairGenDSA
    public void init(int i7) throws Exception {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("DSA");
        keyPairGenerator.initialize(i7, new SecureRandom());
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        this.f6737x = ((DSAPrivateKey) privateKey).getX().toByteArray();
        this.f6738y = ((DSAPublicKey) publicKey).getY().toByteArray();
        DSAParams params = ((DSAKey) privateKey).getParams();
        this.f6735p = params.getP().toByteArray();
        this.f6736q = params.getQ().toByteArray();
        this.f6734g = params.getG().toByteArray();
    }
}
