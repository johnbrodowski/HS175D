package l4;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.hy.syma.model.m;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import t4.f;
import x6.d;
import x6.g;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static a f8901i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f8907f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8909h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8903b = 21;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8904c = "HY819";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f8905d = "1663819";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8902a = "192.168.100.1";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x6.c f8906e = new x6.c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.hy.syma.usb.a f8908g = com.hy.syma.usb.a.e0();

    /* JADX INFO: renamed from: l4.a$a, reason: collision with other inner class name */
    public enum EnumC0085a {
        Remote_File_Noexist,
        Local_Bigger_Remote,
        Download_From_Break_Success,
        Download_From_Break_Failed,
        Download_New_Success,
        Download_New_Failed
    }

    public a(Context context) {
        this.f8907f = context;
    }

    public static synchronized a h(Context context) {
        try {
            if (f8901i == null) {
                f8901i = new a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8901i;
    }

    private void l(c cVar) {
        b();
        cVar.a(0, null);
    }

    private void m(String str, c cVar) {
        try {
            k();
            cVar.a(2, null);
            this.f8906e.A0(10);
            this.f8906e.x0(str);
            this.f8906e.e0(str);
        } catch (IOException e8) {
            e8.printStackTrace();
            cVar.a(1, null);
        }
    }

    private boolean p(File file, String str, c cVar, m mVar) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        boolean zC0 = this.f8906e.C0(str, new b(bufferedInputStream, cVar, mVar));
        bufferedInputStream.close();
        return zC0;
    }

    public void a() {
        if (this.f8908g.i0()) {
            this.f8908g.Z();
        }
    }

    public void b() {
        x6.c cVar = this.f8906e;
        if (cVar != null) {
            cVar.w0();
            this.f8906e.g();
        }
    }

    public boolean c(int i7, String str, String str2, String str3, Handler handler, int i8) {
        boolean zE;
        synchronized (this) {
            try {
                Log.i("FtpManager", "download id:" + i7 + "; remotePath:" + str + "; localPath:" + str3 + "; fileName:" + str2);
                if (this.f8908g.i0()) {
                    zE = e(i7, str, str2, str3, handler, i8);
                } else {
                    k();
                    Log.i("FtpManager", "remotePath:" + str + "; localPath:" + str3);
                    this.f8906e.e0(str);
                    g[] gVarArrT0 = this.f8906e.t0();
                    int length = gVarArrT0.length;
                    boolean z7 = false;
                    for (int i9 = 0; i9 < length; i9++) {
                        g gVar = gVarArrT0[i9];
                        if (gVar.a().equals(str2)) {
                            f.b(new File(f.k()));
                            File file = new File(f.k() + "/" + str2);
                            if (!gVar.e()) {
                                z7 = gVar.c() > 100 && d(i7, file, gVar, handler, i8) == EnumC0085a.Download_New_Success;
                            }
                            if (z7) {
                                f.d(file.getAbsolutePath(), str3 + "/" + str2);
                            }
                        }
                    }
                    b();
                    zE = z7;
                }
                Log.i("FtpManager", "download end");
            } catch (Throwable th) {
                throw th;
            }
        }
        return zE;
    }

    public EnumC0085a d(int i7, File file, g gVar, Handler handler, int i8) {
        long j7;
        long j8;
        long j9;
        FileOutputStream fileOutputStream;
        InputStream inputStreamZ0;
        long j10;
        long j11;
        this.f8906e.g0();
        this.f8906e.B0(2);
        long jC = gVar.c();
        if (file.exists()) {
            if (handler != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = i8;
                messageObtain.arg1 = 100;
                messageObtain.arg2 = i7;
                messageObtain.obj = file;
                handler.sendMessage(messageObtain);
            }
            return EnumC0085a.Download_New_Success;
        }
        byte[] bArr = new byte[102400];
        long j12 = jC / 100;
        try {
            fileOutputStream = new FileOutputStream(file);
            inputStreamZ0 = this.f8906e.z0(new String(gVar.a().getBytes("GBK"), "iso-8859-1"));
            j10 = 0;
            j11 = 0;
        } catch (Exception e8) {
            e = e8;
            j7 = jC;
            j8 = 0;
        }
        while (true) {
            try {
                int i9 = inputStreamZ0.read(bArr);
                if (i9 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i9);
                j7 = jC;
                j11 += (long) i9;
                try {
                    long j13 = j11 / j12;
                    if (j13 > j10) {
                        Log.i("FtpManager", "download 下载进度：" + j13);
                        if (handler != null) {
                            Message messageObtain2 = Message.obtain();
                            messageObtain2.what = i8;
                            messageObtain2.arg1 = (int) j13;
                            messageObtain2.arg2 = i7;
                            messageObtain2.obj = file;
                            handler.sendMessage(messageObtain2);
                        }
                        j10 = j13;
                    }
                    jC = j7;
                } catch (Exception e9) {
                    e = e9;
                }
                e = e9;
            } catch (Exception e10) {
                e = e10;
                j7 = jC;
            }
            j8 = j11;
            e.printStackTrace();
            StringBuilder sb = new StringBuilder();
            sb.append("download localSize：");
            sb.append(j8);
            sb.append("; lRemoteSize:");
            j9 = j7;
            sb.append(j9);
            Log.i("FtpManager", sb.toString());
            if (j8 < j9 || !file.exists()) {
                return (this.f8906e.f0() || j8 < j9) ? EnumC0085a.Download_New_Failed : EnumC0085a.Download_New_Success;
            }
            file.delete();
            return EnumC0085a.Download_New_Failed;
        }
        j7 = jC;
        inputStreamZ0.close();
        fileOutputStream.close();
        j8 = j11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("download localSize：");
        sb2.append(j8);
        sb2.append("; lRemoteSize:");
        j9 = j7;
        sb2.append(j9);
        Log.i("FtpManager", sb2.toString());
        if (j8 < j9) {
        }
        if (this.f8906e.f0()) {
        }
    }

    public synchronized boolean e(int i7, String str, String str2, String str3, Handler handler, int i8) {
        try {
            Log.i("FtpManager", "downloadByUSB remotePath:" + str + "; localPath:" + str3);
            if (!this.f8908g.i0()) {
                return false;
            }
            if (i7 < 0) {
                int i9 = this.f8909h + 1;
                this.f8909h = i9;
                if (i9 > 255) {
                    this.f8909h = 0;
                }
                i7 = this.f8909h;
            }
            int i10 = i7;
            return this.f8908g.c0(i10, this.f8904c, this.f8905d, str + "/" + str2, str3 + "/" + str2, str2, handler, i8);
        } catch (Throwable th) {
            throw th;
        }
    }

    public String f(String str, String str2, String str3, Handler handler, int i7) {
        synchronized (this) {
            try {
                Log.i("FtpManager", "downloadLast remotePath:" + str2 + "; localPath:" + str3);
                if (this.f8908g.i0()) {
                    return g(str, str2, str3, handler, i7);
                }
                k();
                Log.i("FtpManager", "remotePath:" + str2 + "; localPath:" + str3);
                this.f8906e.e0(str2);
                g[] gVarArrT0 = this.f8906e.t0();
                boolean z7 = true;
                int length = gVarArrT0.length - 1;
                while (true) {
                    if (length < 0) {
                        length = -1;
                        break;
                    }
                    String strA = gVarArrT0[length].a();
                    Log.i("FtpManager", "ftp File:" + strA);
                    if (strA.contains(".jpg") || strA.contains(".JPG")) {
                        break;
                    }
                    length--;
                }
                if (length >= 0) {
                    Log.i("FtpManager", "lastName:" + str + "; name:" + gVarArrT0[length].a());
                    if (str != null && str.equals(gVarArrT0[length].a())) {
                        return "";
                    }
                    File file = new File(str3 + "/" + gVarArrT0[length].a());
                    boolean z8 = false;
                    if (gVarArrT0[length].c() > 0) {
                        if (d(0, file, gVarArrT0[length], handler, i7) != EnumC0085a.Download_New_Success) {
                            z7 = false;
                        }
                        z8 = z7;
                    }
                    b();
                    if (z8) {
                        return file.getName();
                    }
                } else {
                    b();
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized String g(String str, String str2, String str3, Handler handler, int i7) {
        try {
            Log.i("FtpManager", "remotePath:" + str2 + "; localPath:" + str3);
            if (this.f8908g.i0()) {
                int i8 = this.f8909h + 1;
                this.f8909h = i8;
                if (i8 > 255) {
                    this.f8909h = 0;
                }
                List listD0 = this.f8908g.d0(this.f8909h, this.f8904c, this.f8905d, str2);
                int size = listD0.size() - 1;
                while (true) {
                    if (size < 0) {
                        size = -1;
                        break;
                    }
                    String strA = ((g) listD0.get(size)).a();
                    Log.i("FtpManager", "ftp File:" + strA);
                    if (strA.contains(".jpg") || strA.contains(".JPG")) {
                        break;
                    }
                    size--;
                }
                if (size >= 0) {
                    Log.i("FtpManager", "lastName:" + str + "; name:" + ((g) listD0.get(size)).a());
                    if (str != null && str.equals(((g) listD0.get(size)).a())) {
                        return "";
                    }
                    File file = new File(str3 + "/" + ((g) listD0.get(size)).a());
                    if (e(-1, str2, ((g) listD0.get(size)).a(), str3, handler, i7)) {
                        return file.getName();
                    }
                }
            }
            return "";
        } catch (Throwable th) {
            throw th;
        }
    }

    public List i(String str) {
        List listJ;
        synchronized (this) {
            try {
                Log.i("FtpManager", "listFiles remotePath:" + str);
                if (this.f8908g.i0()) {
                    listJ = j(str);
                } else {
                    k();
                    ArrayList arrayList = new ArrayList();
                    for (g gVar : this.f8906e.u0(str)) {
                        Log.i("FtpManager", "remotePath:" + str + ";   file:" + gVar.a());
                        arrayList.add(gVar);
                    }
                    b();
                    listJ = arrayList;
                }
                Log.i("FtpManager", "listFiles end");
            } catch (Throwable th) {
                throw th;
            }
        }
        return listJ;
    }

    public synchronized List j(String str) {
        List listD0;
        try {
            if (this.f8908g.i0()) {
                int i7 = this.f8909h + 1;
                this.f8909h = i7;
                if (i7 > 255) {
                    this.f8909h = 0;
                }
                listD0 = this.f8908g.d0(this.f8909h, this.f8904c, this.f8905d, str);
            } else {
                listD0 = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return listD0;
    }

    public void k() throws IOException {
        this.f8906e.U("UTF-8");
        this.f8906e.o(2000);
        this.f8906e.e(this.f8902a, this.f8903b);
        int iG = this.f8906e.G();
        Log.i("FtpManager", "connect reply:" + iG);
        if (!x6.m.a(iG)) {
            this.f8906e.g();
            throw new IOException("connect fail: " + iG);
        }
        this.f8906e.v0(this.f8904c, this.f8905d);
        int iG2 = this.f8906e.G();
        if (!x6.m.a(iG2)) {
            this.f8906e.g();
            throw new IOException("connect fail: " + iG2);
        }
        d dVar = new d(this.f8906e.n0().split(" ")[0]);
        dVar.l("zh");
        this.f8906e.a(dVar);
        this.f8906e.g0();
        this.f8906e.B0(2);
    }

    public void n(File file, String str, String str2, c cVar) {
        if (this.f8908g.i0()) {
            o(file, str, str2, cVar);
            return;
        }
        m(str, cVar);
        m mVar = new m(file);
        if (p(file, str2, cVar, mVar)) {
            cVar.a(4, mVar);
        } else {
            cVar.a(3, mVar);
        }
        l(cVar);
    }

    public void o(File file, String str, String str2, c cVar) throws Throwable {
        m mVar = new m(file);
        if (this.f8908g.i0()) {
            int i7 = this.f8909h + 1;
            this.f8909h = i7;
            if (i7 > 255) {
                this.f8909h = 0;
            }
            int i8 = this.f8909h;
            this.f8908g.u0(i8, this.f8904c, this.f8905d, str + "/" + str2, file.getAbsolutePath(), cVar, mVar);
        }
    }
}
