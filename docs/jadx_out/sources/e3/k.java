package e3;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import x4.o;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static byte[] a(byte[] bArr, int i7) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            o oVar = new o(byteArrayOutputStream, i7);
            DataOutputStream dataOutputStream = new DataOutputStream(oVar);
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
            oVar.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e8) {
            e8.printStackTrace();
            throw e8;
        }
    }
}
