package com.jcraft.jsch.jce;

import com.jcraft.jsch.Buffer;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.Signature;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;

/* JADX INFO: loaded from: classes.dex */
public class SignatureECDSA implements com.jcraft.jsch.SignatureECDSA {
    KeyFactory keyFactory;
    Signature signature;

    private void bzero(byte[] bArr) {
        for (int i7 = 0; i7 < bArr.length; i7++) {
            bArr[i7] = 0;
        }
    }

    private byte[] chop0(byte[] bArr) {
        if (bArr[0] != 0) {
            return bArr;
        }
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        bzero(bArr);
        return bArr2;
    }

    private byte[] insert0(byte[] bArr) {
        if ((bArr[0] & 128) == 0) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, bArr.length);
        bzero(bArr);
        return bArr2;
    }

    @Override // com.jcraft.jsch.Signature
    public void init() throws Exception {
        this.signature = Signature.getInstance("SHA256withECDSA");
        this.keyFactory = KeyFactory.getInstance("EC");
    }

    @Override // com.jcraft.jsch.SignatureECDSA
    public void setPrvKey(byte[] bArr) throws Exception {
        byte[] bArrInsert0 = insert0(bArr);
        String str = bArrInsert0.length >= 64 ? "secp521r1" : bArrInsert0.length >= 48 ? "secp384r1" : "secp256r1";
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("EC");
        algorithmParameters.init(new ECGenParameterSpec(str));
        this.signature.initSign(this.keyFactory.generatePrivate(new ECPrivateKeySpec(new BigInteger(1, bArrInsert0), (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class))));
    }

    @Override // com.jcraft.jsch.SignatureECDSA
    public void setPubKey(byte[] bArr, byte[] bArr2) throws Exception {
        byte[] bArrInsert0 = insert0(bArr);
        byte[] bArrInsert02 = insert0(bArr2);
        String str = bArrInsert0.length >= 64 ? "secp521r1" : bArrInsert0.length >= 48 ? "secp384r1" : "secp256r1";
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("EC");
        algorithmParameters.init(new ECGenParameterSpec(str));
        this.signature.initVerify(this.keyFactory.generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, bArrInsert0), new BigInteger(1, bArrInsert02)), (ECParameterSpec) algorithmParameters.getParameterSpec(ECParameterSpec.class))));
    }

    @Override // com.jcraft.jsch.Signature
    public byte[] sign() throws Exception {
        byte[] bArrSign = this.signature.sign();
        if (bArrSign[0] != '0') {
            return bArrSign;
        }
        int i7 = bArrSign[1];
        int i8 = 3;
        if (i7 + 2 != bArrSign.length && ((i7 & 128) == 0 || (bArrSign[2] & 255) + 3 != bArrSign.length)) {
            return bArrSign;
        }
        if ((i7 & 128) != 0 && (bArrSign[2] & 255) + 3 == bArrSign.length) {
            i8 = 4;
        }
        int i9 = bArrSign[i8];
        byte[] bArr = new byte[i9];
        int i10 = bArrSign[i8 + 2 + i9];
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArrSign, i8 + 1, bArr, 0, i9);
        System.arraycopy(bArrSign, i8 + 3 + bArrSign[i8], bArr2, 0, i10);
        byte[] bArrChop0 = chop0(bArr);
        byte[] bArrChop02 = chop0(bArr2);
        Buffer buffer = new Buffer();
        buffer.putMPInt(bArrChop0);
        buffer.putMPInt(bArrChop02);
        byte[] bArr3 = new byte[buffer.getLength()];
        buffer.setOffSet(0);
        buffer.getByte(bArr3);
        return bArr3;
    }

    @Override // com.jcraft.jsch.Signature
    public void update(byte[] bArr) throws Exception {
        this.signature.update(bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // com.jcraft.jsch.Signature
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean verify(byte[] r11) throws java.lang.Exception {
        /*
            r10 = this;
            r0 = 0
            r1 = r11[r0]
            r2 = 3
            r3 = 1
            r4 = 2
            r5 = 48
            if (r1 != r5) goto L1d
            r1 = r11[r3]
            int r6 = r1 + 2
            int r7 = r11.length
            if (r6 == r7) goto L9e
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1d
            r1 = r11[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 + r2
            int r6 = r11.length
            if (r1 == r6) goto L9e
        L1d:
            com.jcraft.jsch.Buffer r1 = new com.jcraft.jsch.Buffer
            r1.<init>(r11)
            r1.getString()
            r1.getInt()
            byte[] r11 = r1.getMPInt()
            byte[] r1 = r1.getMPInt()
            byte[] r11 = r10.insert0(r11)
            byte[] r1 = r10.insert0(r1)
            int r6 = r11.length
            r7 = 64
            r8 = 5
            r9 = 4
            if (r6 >= r7) goto L6c
            int r6 = r11.length
            int r6 = r6 + 6
            int r7 = r1.length
            int r6 = r6 + r7
            byte[] r6 = new byte[r6]
            r6[r0] = r5
            int r5 = r11.length
            int r5 = r5 + r9
            int r7 = r1.length
            int r5 = r5 + r7
            byte r5 = (byte) r5
            r6[r3] = r5
            r6[r4] = r4
            int r3 = r11.length
            byte r3 = (byte) r3
            r6[r2] = r3
            int r2 = r11.length
            java.lang.System.arraycopy(r11, r0, r6, r9, r2)
            int r2 = r11.length
            int r2 = r2 + r9
            r6[r2] = r4
            int r2 = r11.length
            int r2 = r2 + r8
            int r3 = r1.length
            byte r3 = (byte) r3
            r6[r2] = r3
            int r11 = r11.length
            int r11 = r11 + 6
            int r2 = r1.length
            java.lang.System.arraycopy(r1, r0, r6, r11, r2)
        L6a:
            r11 = r6
            goto L9e
        L6c:
            int r6 = r11.length
            int r6 = r6 + 6
            int r7 = r1.length
            int r6 = r6 + r7
            int r6 = r6 + r3
            byte[] r6 = new byte[r6]
            r6[r0] = r5
            r5 = -127(0xffffffffffffff81, float:NaN)
            r6[r3] = r5
            int r3 = r11.length
            int r3 = r3 + r9
            int r5 = r1.length
            int r3 = r3 + r5
            byte r3 = (byte) r3
            r6[r4] = r3
            r6[r2] = r4
            int r2 = r11.length
            byte r2 = (byte) r2
            r6[r9] = r2
            int r2 = r11.length
            java.lang.System.arraycopy(r11, r0, r6, r8, r2)
            int r2 = r11.length
            int r2 = r2 + r8
            r6[r2] = r4
            int r2 = r11.length
            int r2 = r2 + 6
            int r3 = r1.length
            byte r3 = (byte) r3
            r6[r2] = r3
            int r11 = r11.length
            int r11 = r11 + 7
            int r2 = r1.length
            java.lang.System.arraycopy(r1, r0, r6, r11, r2)
            goto L6a
        L9e:
            java.security.Signature r0 = r10.signature
            boolean r11 = r0.verify(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jcraft.jsch.jce.SignatureECDSA.verify(byte[]):boolean");
    }
}
