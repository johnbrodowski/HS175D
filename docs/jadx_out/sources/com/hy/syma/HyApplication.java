package com.hy.syma;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.multidex.MultiDex;
import com.hy.hs_fly2.R;
import com.hy.syma.activity.LauncherActivity;
import com.hy.syma.helper.SettingHelper;
import com.hy.syma.helper.a;
import com.hy.syma.helper.i;
import com.hy.syma.location.MyLocationService;
import com.hy.syma.tcp.TcpManager;
import d5.f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t4.c0;
import t4.d;
import t4.d0;
import zendesk.core.AnonymousIdentity;
import zendesk.core.Zendesk;
import zendesk.support.ProviderStore;
import zendesk.support.RequestProvider;
import zendesk.support.RequestUpdates;
import zendesk.support.Support;

/* JADX INFO: loaded from: classes.dex */
public class HyApplication extends Application {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f3362g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Context f3363h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f3364i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static HyApplication f3365j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f3366k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f3367l = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f3368a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3369b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List f3370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f3372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Thread f3373f;

    class a implements a.b {
        a() {
        }

        @Override // com.hy.syma.helper.a.b
        public void a() {
            HyApplication.f3366k = 0;
        }

        @Override // com.hy.syma.helper.a.b
        public void b() {
            HyApplication.f3366k = 1;
            r4.c.a(HyApplication.g()).m();
            i.e(HyApplication.g()).d();
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f3375a;

        b(String str) {
            this.f3375a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file;
            long j7 = 0;
            while (HyApplication.this.f3373f != null && !HyApplication.this.f3373f.isInterrupted()) {
                try {
                    String strA = c0.a(System.currentTimeMillis());
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.f3375a);
                    sb.append(strA);
                    sb.append("_test_");
                    long j8 = j7 + 1;
                    sb.append(j7);
                    sb.append(".log");
                    String string = sb.toString();
                    while (true) {
                        file = new File(string);
                        if (!file.exists()) {
                            break;
                        }
                        string = this.f3375a + strA + "_test_" + j8 + ".log";
                        j8++;
                    }
                    Runtime.getRuntime().exec("logcat -f " + string);
                    while (file.length() < 18874368) {
                        try {
                            Thread.sleep(1000L);
                        } catch (InterruptedException unused) {
                            return;
                        }
                    }
                    j7 = j8;
                } catch (IOException e8) {
                    throw new RuntimeException(e8);
                }
            }
        }
    }

    private class c extends Handler {

        class a extends f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ RequestProvider f3378a;

            /* JADX INFO: renamed from: com.hy.syma.HyApplication$c$a$a, reason: collision with other inner class name */
            class C0032a extends f {
                C0032a() {
                }

                @Override // d5.f
                public void onError(d5.a aVar) {
                    Log.i("Support", "errorResponse" + aVar.toString());
                }

                @Override // d5.f
                public void onSuccess(RequestUpdates requestUpdates) {
                    Intent intent = new Intent(HyApplication.this.getPackageName() + ".UnreadMessageCount");
                    intent.putExtra("UnreadMessageCount", requestUpdates.totalUpdates());
                    HyApplication.this.sendBroadcast(intent);
                }
            }

            a(RequestProvider requestProvider) {
                this.f3378a = requestProvider;
            }

            @Override // d5.f
            public void onError(d5.a aVar) {
                Log.e("requestUpdates", "ErrorResponse requestUpdates:" + aVar);
            }

            @Override // d5.f
            public void onSuccess(List list) {
                this.f3378a.getUpdatesForDevice(new C0032a());
            }
        }

        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 0) {
                return;
            }
            HyApplication.this.f3372e.sendEmptyMessageDelayed(0, 1000L);
            ProviderStore providerStoreProvider = Support.INSTANCE.provider();
            if (providerStoreProvider == null) {
                return;
            }
            RequestProvider requestProvider = providerStoreProvider.requestProvider();
            requestProvider.getAllRequests(new a(requestProvider));
        }
    }

    static {
        try {
            for (String str : i()) {
                System.loadLibrary(str);
            }
        } catch (Exception e8) {
            System.err.println(e8.getMessage());
            f3362g = true;
            f3364i = e8.getMessage();
        } catch (UnsatisfiedLinkError e9) {
            System.err.println(e9.getMessage());
            f3362g = true;
            f3364i = e9.getMessage();
        }
    }

    public static Context g() {
        return f3363h;
    }

    public static HyApplication h() {
        return f3365j;
    }

    protected static String[] i() {
        return new String[]{"gnustl_shared", "SDL2", "opencv_java3", "jpeg", "mp4v2", "live555", "main"};
    }

    private void k() {
        if (f3362g) {
            d0.e(f3363h, R.string.crash);
            f();
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        MultiDex.install(this);
    }

    public void c(Activity activity) {
        this.f3370c.add(activity);
    }

    public void d() {
        Intent intent = new Intent();
        intent.setClass(this, LauncherActivity.class);
        intent.setFlags(268468224);
        startActivity(intent);
    }

    public void e() {
        if (this.f3369b) {
            stopService(new Intent(getApplicationContext(), (Class<?>) TcpManager.class));
            stopService(new Intent(getApplicationContext(), (Class<?>) MyLocationService.class));
            this.f3369b = false;
        }
    }

    public void f() {
        Iterator it = this.f3370c.iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
        }
        this.f3372e.removeCallbacksAndMessages(null);
        Thread thread = this.f3373f;
        if (thread != null) {
            thread.interrupt();
            try {
                this.f3373f.join();
                this.f3373f = null;
            } catch (InterruptedException e8) {
                throw new RuntimeException(e8);
            }
        }
        System.exit(0);
    }

    public boolean j() {
        return this.f3370c.size() > 0;
    }

    public void l(Activity activity) {
        this.f3370c.remove(activity);
    }

    public void m(String str) {
        Iterator it = this.f3370c.iterator();
        while (it.hasNext()) {
            if (((Activity) it.next()).getClass().getName().equals(str)) {
                it.remove();
            }
        }
    }

    public void n() {
        Iterator it = this.f3370c.iterator();
        while (it.hasNext()) {
            ((Activity) it.next()).finish();
        }
    }

    public void o() {
        for (int size = this.f3370c.size() - 1; size > 0; size--) {
            ((Activity) this.f3370c.get(size)).finish();
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        Log.i("HYAPP-", "onCreate");
        super.onCreate();
        f3365j = this;
        f3363h = getApplicationContext();
        d.c().e(f3363h);
        this.f3370c = new ArrayList();
        k();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("appid=ee4e4fcc");
        stringBuffer.append(",");
        new com.hy.syma.helper.a().b(this, new a());
        Thread thread = new Thread(new b(t4.f.p(this).q()));
        this.f3373f = thread;
        thread.start();
        Zendesk zendesk2 = Zendesk.INSTANCE;
        zendesk2.init(f3363h, "https://holystone.zendesk.com", "1a14e7bbf65aae107c631d186d1f89eb248476f528720b4e", "mobile_sdk_client_5fcbd966f9434f46da59");
        String strA = SettingHelper.O(this).A();
        zendesk2.setIdentity(strA.length() > 0 ? new AnonymousIdentity.Builder().withNameIdentifier(strA).withEmailIdentifier(strA).build() : new AnonymousIdentity.Builder().build());
        Support.INSTANCE.init(zendesk2);
        c cVar = new c(Looper.getMainLooper());
        this.f3372e = cVar;
        cVar.sendEmptyMessage(0);
    }

    public void p(boolean z7) {
        this.f3368a = z7;
    }

    public void q(boolean z7) {
        Log.i("HYAPP-", "setPortrait:" + z7);
        this.f3371d = z7;
    }

    public void r() {
        if (this.f3369b) {
            return;
        }
        startService(new Intent(getApplicationContext(), (Class<?>) TcpManager.class));
        startService(new Intent(getApplicationContext(), (Class<?>) MyLocationService.class));
        this.f3369b = true;
    }
}
