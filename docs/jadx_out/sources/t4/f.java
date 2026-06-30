package t4;

import android.content.Context;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private static String A = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f10924j = "/videos/";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f10925k = "/photos/";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f10926l = "/.videoTmp/";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f10927m = "/.aacs/";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f10928n = "/.videoAac/";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f10929o = "/.photoAac/";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f10930p = "/music/";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f10931q = "/system/";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f10932r = "/thumb/photo";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static String f10933s = "/thumb/video";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static String f10934t = "/SD/photo";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static String f10935u = "/SD/video";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static String f10936v = "/start";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static String f10937w = "/log/";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static String f10938x = "/db/";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f10939y = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static f f10940z;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SimpleDateFormat f10943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f10944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f10945e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f10941a = "-";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10942b = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f10946f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f10947g = new int[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f10948h = {"s15_1_n0_Despacito", "s15_2_n1_HandClap", "s15_3_n2_haicaowu", "s20_4_n3_Faded", "s20_5_n0_Not only like", "s20_6_n5_yuanzougaofei", "s20_7_n0_zuimeideqidai", "s20_8_n4_aidegushishangji", "s30_9_n5_Deve", "s30_10_n0_Friendships", "s30_11_n4_That girl", "s30_12_n3_Time", "s30_13_n2_aiyutongdebianyuan", "s30_14_n2_zhuiguangzhe", "s30_15_n4_kongkongriye", "s30_16_n1_lirenchou", "s30_17_n3_woduizijikaileyiqiang", "s30_18_n2_dainiqulvxing", "s30_19_n1_buyaowangjiwoxiangni"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String[] f10949i = {"Despacito", "HandClap", "海草舞", "Faded", "不仅仅是喜欢", "远走高飞", "最美的期待", "爱的故事上集", "Deve", "Friendships", "That girl", "Time", "爱与痛的边缘", "追光者", "空空如也", "离人愁", "我对自己开了一枪", "带你去旅行", "不要忘记我想你"};

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f10951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10952c;

        public a(String str) {
            this.f10950a = str;
        }

        public boolean a() {
            return "mounted".equals(this.f10951b);
        }
    }

    private f(Context context) {
        this.f10945e = context;
        A = context.getExternalFilesDir("").getAbsolutePath();
        z(context);
        this.f10944d = new Date();
        this.f10943c = new SimpleDateFormat("yyyyMMdd_hhmmss_SSS");
    }

    public static boolean B(String str, int i7) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return i7 != 1 ? i7 != 3 ? a(i()) >= 150.0f : a(i()) >= 100.0f : a(i()) >= 1.0f;
    }

    private static float a(long j7) {
        if (f10939y) {
            Log.d("DevMountUtil", "bigDecimal:" + j7 + " setScale:" + new BigDecimal((j7 / 1024) / 1024).setScale(2, 4).floatValue());
        }
        return new BigDecimal((j7 / 1024) / 1024).setScale(2, 4).floatValue();
    }

    public static boolean b(File file) {
        if (f10939y) {
            Log.i("DevMountUtil", "cleanLocalDirectory:" + file.getAbsolutePath());
        }
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            file.delete();
            return true;
        }
        if (!file.isDirectory()) {
            return true;
        }
        for (File file2 : file.listFiles()) {
            h(file2);
        }
        return true;
    }

    public static boolean d(String str, String str2) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[102400];
            while (true) {
                int i7 = fileInputStream.read(bArr);
                if (i7 <= 0) {
                    fileInputStream.close();
                    fileOutputStream.close();
                    return true;
                }
                fileOutputStream.write(bArr, 0, i7);
            }
        } catch (Exception e8) {
            e8.printStackTrace();
            return false;
        }
    }

    public static void f(String str) {
        File file = new File(str);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    private void g(String str) {
        f(str + r() + f10924j);
        f(str + r() + f10925k);
        f(str + r() + f10926l);
        f(str + r() + f10927m);
        f(str + r() + f10928n);
        f(str + r() + f10929o);
        f(str + r() + f10930p);
        f(str + r() + f10931q);
        f(str + r() + f10932r);
        f(str + r() + f10933s);
        f(str + r() + f10934t);
        f(str + r() + f10935u);
        f(str + r() + f10936v);
        f(str + r() + f10937w);
        f(str + r() + f10938x);
        f(l());
    }

    public static boolean h(File file) {
        if (!file.exists()) {
            return false;
        }
        if (file.isFile()) {
            file.delete();
        } else if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                h(file2);
            }
        }
        file.delete();
        return true;
    }

    public static long i() {
        if (TextUtils.isEmpty(A)) {
            return -1L;
        }
        StatFs statFs = new StatFs(A);
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static String j() {
        return A;
    }

    public static String k() {
        return j() + File.separator + "SYMA" + f10926l;
    }

    public static String o(int i7) {
        boolean z7 = i7 == 1;
        StringBuilder sb = new StringBuilder();
        sb.append(A);
        sb.append(File.separator);
        sb.append("SYMA");
        sb.append(z7 ? f10925k : f10924j);
        return sb.toString();
    }

    public static f p(Context context) {
        f fVar;
        synchronized (f.class) {
            try {
                if (f10940z == null) {
                    f10940z = new f(context);
                }
                fVar = f10940z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public static String w(int i7) {
        boolean z7 = i7 == 1;
        StringBuilder sb = new StringBuilder();
        sb.append(j());
        sb.append(File.separator);
        sb.append("SYMA");
        sb.append(z7 ? f10934t : f10935u);
        return sb.toString();
    }

    public static String y(int i7) {
        boolean z7 = i7 == 1;
        StringBuilder sb = new StringBuilder();
        sb.append(j());
        sb.append(File.separator);
        sb.append("SYMA");
        sb.append(z7 ? f10932r : f10933s);
        return sb.toString();
    }

    public ArrayList A(Context context) {
        ArrayList arrayList = new ArrayList();
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        try {
            Method method = StorageManager.class.getMethod("getVolumeList", null);
            method.setAccessible(true);
            Object[] objArr = (Object[]) method.invoke(storageManager, null);
            if (objArr != null) {
                for (Object obj : objArr) {
                    a aVar = new a((String) obj.getClass().getMethod("getPath", null).invoke(obj, null));
                    if (f10939y) {
                        Log.i("DevMountUtil", "info.path = " + aVar.f10950a);
                    }
                    File file = new File(aVar.f10950a);
                    if (file.exists() && file.isDirectory() && file.canWrite()) {
                        Method method2 = obj.getClass().getMethod("isRemovable", null);
                        try {
                            aVar.f10951b = (String) StorageManager.class.getMethod("getVolumeState", String.class).invoke(storageManager, aVar.f10950a);
                            if (f10939y) {
                                Log.i("DevMountUtil", "info.path11 = " + aVar.f10950a + " info.state = " + aVar.f10951b);
                            }
                        } catch (Exception e8) {
                            e8.printStackTrace();
                        }
                        if (aVar.a()) {
                            aVar.f10952c = ((Boolean) method2.invoke(obj, null)).booleanValue();
                            arrayList.add(aVar);
                        }
                    }
                }
            }
        } catch (IllegalAccessException e9) {
            e9.printStackTrace();
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        } catch (NoSuchMethodException e11) {
            e11.printStackTrace();
        } catch (InvocationTargetException e12) {
            e12.printStackTrace();
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public boolean c() {
        try {
            String[] list = this.f10945e.getAssets().list("aacFolder");
            for (int i7 = 0; i7 < list.length; i7++) {
                if (list[i7].contains(".aac")) {
                    File file = new File(u() + list[i7]);
                    if (f10939y) {
                        Log.i("DevMountUtil", i7 + "-----files--" + list[i7] + " exists:" + file.exists());
                    }
                    if (!file.exists()) {
                        String str = list[i7];
                        InputStream inputStreamOpen = this.f10945e.getAssets().open("aacFolder/" + str);
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i8 = inputStreamOpen.read(bArr);
                            if (i8 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i8);
                        }
                        fileOutputStream.flush();
                        inputStreamOpen.close();
                        fileOutputStream.close();
                    }
                }
            }
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            if (f10939y) {
                Log.d("DevMountUtil", "Exception:" + e8.toString());
            }
            return false;
        }
    }

    public boolean e(String str) {
        if (f10939y) {
            Log.i("DevMountUtil", "copyMVModelFromAssets:" + str);
        }
        try {
            String[] list = this.f10945e.getAssets().list(str);
            if (f10939y) {
                Log.i("DevMountUtil", "assetsFileNames size:" + list.length);
            }
            for (int i7 = 0; i7 < list.length; i7++) {
                String[] list2 = this.f10945e.getAssets().list(str + "/" + list[i7]);
                if (f10939y) {
                    Log.i("DevMountUtil", i7 + "-----files--path:" + str + "; name:" + list[i7]);
                }
                if (list2.length > 0) {
                    e(str + "/" + list[i7]);
                } else {
                    File file = new File(this.f10945e.getFilesDir().toString() + "/" + str + "/" + list[i7]);
                    if (f10939y) {
                        Log.i("DevMountUtil", i7 + "-----files--" + list[i7] + " exists:" + file.exists() + "; locationFile.path:" + file.toString());
                    }
                    if (!file.exists()) {
                        File parentFile = file.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        String str2 = list[i7];
                        InputStream inputStreamOpen = this.f10945e.getAssets().open(str + "/" + str2);
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i8 = inputStreamOpen.read(bArr);
                            if (i8 == -1) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i8);
                        }
                        fileOutputStream.flush();
                        inputStreamOpen.close();
                        fileOutputStream.close();
                    }
                }
            }
            return true;
        } catch (Exception e8) {
            e8.printStackTrace();
            if (f10939y) {
                Log.d("DevMountUtil", "Exception:" + e8.toString());
            }
            return false;
        }
    }

    public String l() {
        return this.f10945e.getCacheDir().getAbsolutePath().concat("/.tmp/");
    }

    public String m() {
        return j() + r() + f10938x;
    }

    public String n() {
        this.f10944d.setTime(System.currentTimeMillis());
        return this.f10943c.format(this.f10944d);
    }

    public String q() {
        return j() + r() + f10937w;
    }

    public String r() {
        return File.separator + "SYMA";
    }

    public List s(boolean z7) {
        int i7;
        int i8;
        File file = new File(u());
        if (f10939y) {
            Log.i("DevMountUtil", "getAACListFrom:" + file.getPath());
        }
        ArrayList arrayList = new ArrayList();
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                if (file2.getAbsolutePath().contains(".aac")) {
                    String name = file2.getName();
                    String[] strArrSplit = name.split("_");
                    if (strArrSplit.length >= 2) {
                        try {
                            i7 = Integer.parseInt(strArrSplit[0]);
                        } catch (Exception unused) {
                            i7 = 10;
                        }
                        i8 = i7;
                        name = strArrSplit[1];
                    } else {
                        i8 = 0;
                    }
                    com.hy.syma.model.a aVar = new com.hy.syma.model.a(0, file2.getAbsolutePath(), i8, name.replace(".aac", ""), file2.getName());
                    if (f10939y) {
                        Log.i("DevMountUtil", "getAACListFrom aacInfo:" + aVar.toString());
                    }
                    arrayList.add(new com.hy.syma.model.l(aVar));
                }
            }
        }
        return arrayList;
    }

    public String t() {
        return j() + r() + f10930p;
    }

    public String u() {
        return j() + r() + f10930p;
    }

    public String v(int i7) {
        String str;
        String str2;
        StringBuffer stringBuffer = new StringBuffer();
        if (i7 == 1) {
            str = f10925k;
            str2 = ".jpg";
        } else if (i7 != 3) {
            str = f10924j;
            str2 = ".mp4";
        } else {
            str = f10926l;
            str2 = ".h264";
        }
        String strJ = j();
        Log.d("DevMountUtil", "path:" + strJ);
        if (!B(strJ, i7)) {
            return null;
        }
        stringBuffer.append(strJ);
        stringBuffer.append(r());
        stringBuffer.append(str);
        stringBuffer.append(n());
        stringBuffer.append(str2);
        return stringBuffer.toString();
    }

    public String x() {
        return j() + r() + f10931q;
    }

    public boolean z(Context context) {
        this.f10946f = A(context);
        String str = A;
        if (str == null) {
            return true;
        }
        g(str);
        return true;
    }
}
