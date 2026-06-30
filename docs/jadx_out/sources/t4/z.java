package t4;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    public static void a(Context context, String str, String str2) throws Throwable {
        BufferedWriter bufferedWriter;
        f fVarP = f.p(context);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                try {
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fVarP.m() + str, true)));
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                bufferedWriter.write(fVarP.n() + " " + str2);
                bufferedWriter.write("\n");
                bufferedWriter.close();
            } catch (Exception e9) {
                e = e9;
                bufferedWriter2 = bufferedWriter;
                e.printStackTrace();
                bufferedWriter2.close();
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                try {
                    bufferedWriter2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public static void b(String str, String str2) throws Throwable {
        BufferedWriter bufferedWriter;
        Calendar calendar = Calendar.getInstance();
        int i7 = calendar.get(1);
        int i8 = calendar.get(2) + 1;
        int i9 = calendar.get(5);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                try {
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str + i7 + "-" + i8 + "-" + i9 + ".txt", true)));
                } catch (Exception e8) {
                    e = e8;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                bufferedWriter.write(c0.d(System.currentTimeMillis()) + "--------------------------------------\n" + str2);
                bufferedWriter.write("\n");
                bufferedWriter.close();
            } catch (Exception e9) {
                e = e9;
                bufferedWriter2 = bufferedWriter;
                e.printStackTrace();
                bufferedWriter2.close();
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter2 = bufferedWriter;
                try {
                    bufferedWriter2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public static String c(int i7, float f7) {
        if (i7 == 0) {
            return String.format("%.0f", Double.valueOf(((double) f7) * 3.3d)) + " ft";
        }
        if (i7 != 1 && i7 != 2) {
            return "";
        }
        return String.format("%.1f", Float.valueOf(f7)) + " m";
    }

    public static String d(int i7, float f7) {
        if (i7 == 0) {
            return String.format("%.0f", Double.valueOf(((double) f7) * 2.2d)) + " MPH";
        }
        if (i7 == 1) {
            return String.format("%.1f", Float.valueOf(f7)) + " m/s";
        }
        if (i7 != 2) {
            return "";
        }
        return String.format("%.2f", Double.valueOf(((double) f7) * 3.6d)) + " km/h";
    }

    public static String e(double d8, int i7) {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(i7);
        return decimalFormat.format(d8);
    }

    public static float f(String str) {
        boolean z7;
        float f7;
        float f8;
        if (e5.f.d(str)) {
            return -1.0f;
        }
        if (str.charAt(str.length() - 1) == 'b') {
            str = str.substring(0, str.length() - 1);
            z7 = true;
        } else {
            z7 = false;
        }
        if (!g(str)) {
            return -1.0f;
        }
        String[] strArrSplit = str.split("\\.");
        int iIntValue = Integer.valueOf(strArrSplit[0]).intValue();
        int iIntValue2 = Integer.valueOf(strArrSplit[1]).intValue();
        int iIntValue3 = Integer.valueOf(strArrSplit[2]).intValue();
        int iIntValue4 = strArrSplit.length > 3 ? Integer.valueOf(strArrSplit[3]).intValue() : 0;
        if (z7) {
            f7 = (iIntValue * 10000) + (iIntValue2 * 100) + iIntValue3;
            f8 = 0.5f;
        } else {
            f7 = (iIntValue * 10000) + (iIntValue2 * 100) + iIntValue3;
            f8 = iIntValue4 / 100.0f;
        }
        return f7 + f8;
    }

    public static boolean g(String str) {
        return str.matches("\\d{1,2}\\.\\d{1,2}\\.\\d{1,2}") || str.matches("\\d{1,2}\\.\\d{1,2}\\.\\d{1,2}\\.\\d{1,2}");
    }

    public static byte[] h(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        for (byte b8 : bArr) {
            if (b8 != 0) {
                byteBufferWrap.put(b8);
            }
        }
        byte[] bArr2 = new byte[byteBufferWrap.position()];
        byteBufferWrap.flip();
        byteBufferWrap.get(bArr2);
        return bArr2;
    }
}
