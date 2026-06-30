package c3;

import android.graphics.Bitmap;
import e3.e;
import java.io.UnsupportedEncodingException;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Vector f433a;

    /* JADX INFO: renamed from: c3.a$a, reason: collision with other inner class name */
    public enum EnumC0008a {
        DNESITY0(0),
        DNESITY1(1),
        DNESITY2(2),
        DNESITY3(3),
        DNESITY4(4),
        DNESITY5(5),
        DNESITY6(6),
        DNESITY7(7),
        DNESITY8(8),
        DNESITY9(9),
        DNESITY10(10),
        DNESITY11(11),
        DNESITY12(12),
        DNESITY13(13),
        DNESITY14(14),
        DNESITY15(15);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f451a;

        EnumC0008a(int i7) {
            this.f451a = i7;
        }

        public int a() {
            return this.f451a;
        }
    }

    public enum b {
        FORWARD(0),
        BACKWARD(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f455a;

        b(int i7) {
            this.f455a = i7;
        }

        public int a() {
            return this.f455a;
        }
    }

    public enum c {
        NORMAL(0),
        MIRROR(1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f459a;

        c(int i7) {
            this.f459a = i7;
        }

        public int a() {
            return this.f459a;
        }
    }

    public enum d {
        ON("ON"),
        OFF("OFF"),
        BATCH("BATCH");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f464a;

        d(String str) {
            this.f464a = str;
        }

        public String a() {
            return this.f464a;
        }
    }

    public a() {
        this.f433a = null;
        this.f433a = new Vector();
    }

    private void h(String str) {
        byte[] bytes;
        if (str.equals("")) {
            return;
        }
        try {
            bytes = str.getBytes("GB18030");
        } catch (UnsupportedEncodingException e8) {
            e8.printStackTrace();
            bytes = null;
        }
        for (byte b8 : bytes) {
            this.f433a.add(Byte.valueOf(b8));
        }
    }

    public void a() {
        h("CLS\r\n");
    }

    public void b(EnumC0008a enumC0008a) {
        h("DENSITY " + enumC0008a.a() + "\r\n");
    }

    public void c(b bVar, c cVar) {
        h("DIRECTION " + bVar.a() + ',' + cVar.a() + "\r\n");
    }

    public void d(int i7) {
        h("GAP " + i7 + " mm,0 mm\r\n");
    }

    public void e(int i7, int i8) {
        h("PRINT " + i7 + "," + i8 + "\r\n");
    }

    public void f(int i7, int i8) {
        h("REFERENCE " + i7 + "," + i8 + "\r\n");
    }

    public void g(int i7, int i8) {
        h("SIZE " + i7 + " mm," + i8 + " mm\r\n");
    }

    public void i(d dVar) {
        h("SET TEAR " + dVar.a() + "\r\n");
    }

    public void j(String str) {
        h(str);
    }

    public void k(int i7, int i8, int i9, Bitmap bitmap) {
        int i10 = ((i9 + 7) / 8) * 8;
        int height = (bitmap.getHeight() * i10) / bitmap.getWidth();
        Bitmap bitmapA = e.a(bitmap, i10, height);
        h("BITMAP " + i7 + "," + i8 + "," + (i10 / 8) + "," + height + ",0,");
        byte[] bArrC = e3.a.c(bitmapA, false);
        int width = bitmapA.getWidth() % 8;
        if (width != 0) {
            int i11 = 0;
            while (i11 < bArrC.length) {
                i11 += i10;
                int i12 = i11 - 1;
                bArrC[i12] = (byte) (bArrC[i12] | ((byte) (255 >> width)));
            }
        }
        for (byte b8 : bArrC) {
            this.f433a.add(Byte.valueOf(b8));
        }
    }

    public Vector l() {
        return this.f433a;
    }
}
