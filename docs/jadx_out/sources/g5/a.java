package g5;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.ContentProvider;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import h5.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(Activity activity) {
        d.c(activity, "activity");
        ComponentCallbacks2 application = activity.getApplication();
        if (!(application instanceof c)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), c.class.getCanonicalName()));
        }
        e(activity, (c) application);
    }

    public static void b(Service service) {
        d.c(service, NotificationCompat.CATEGORY_SERVICE);
        ComponentCallbacks2 application = service.getApplication();
        if (!(application instanceof c)) {
            throw new RuntimeException(String.format("%s does not implement %s", application.getClass().getCanonicalName(), c.class.getCanonicalName()));
        }
        e(service, (c) application);
    }

    public static void c(BroadcastReceiver broadcastReceiver, Context context) {
        d.c(broadcastReceiver, "broadcastReceiver");
        d.c(context, "context");
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof c)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), c.class.getCanonicalName()));
        }
        e(broadcastReceiver, (c) componentCallbacks2);
    }

    public static void d(ContentProvider contentProvider) {
        d.c(contentProvider, "contentProvider");
        ComponentCallbacks2 componentCallbacks2 = (Application) contentProvider.getContext().getApplicationContext();
        if (!(componentCallbacks2 instanceof c)) {
            throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), c.class.getCanonicalName()));
        }
        e(contentProvider, (c) componentCallbacks2);
    }

    private static void e(Object obj, c cVar) {
        cVar.a();
        d.d(null, "%s.androidInjector() returned null", cVar.getClass());
        throw null;
    }
}
