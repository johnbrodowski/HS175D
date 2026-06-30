package com.google.android.gms.common;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.app.NotificationCompat;
import androidx.core.app.b0;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.base.R$drawable;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
public class a extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f1012d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f1013e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f1014f = b.f1033a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1015c;

    /* JADX INFO: renamed from: com.google.android.gms.common.a$a, reason: collision with other inner class name */
    private class HandlerC0015a extends b2.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f1016a;

        public HandlerC0015a(Context context) {
            super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
            this.f1016a = context.getApplicationContext();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 != 1) {
                StringBuilder sb = new StringBuilder(50);
                sb.append("Don't know how to handle this message: ");
                sb.append(i7);
                Log.w("GoogleApiAvailability", sb.toString());
                return;
            }
            int iF = a.this.f(this.f1016a);
            if (a.this.h(iF)) {
                a.this.m(this.f1016a, iF);
            }
        }
    }

    public static a k() {
        return f1013e;
    }

    static Dialog n(Context context, int i7, u1.c cVar, DialogInterface.OnCancelListener onCancelListener) {
        if (i7 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(u1.b.d(context, i7));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strC = u1.b.c(context, i7);
        if (strC != null) {
            builder.setPositiveButton(strC, cVar);
        }
        String strG = u1.b.g(context, i7);
        if (strG != null) {
            builder.setTitle(strG);
        }
        return builder.create();
    }

    static void o(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        if (activity instanceof FragmentActivity) {
            r1.d.b(dialog, onCancelListener).show(((FragmentActivity) activity).getSupportFragmentManager(), str);
        } else {
            r1.a.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
        }
    }

    private final void q(Context context, int i7, String str, PendingIntent pendingIntent) {
        int i8;
        if (i7 == 18) {
            p(context);
            return;
        }
        if (pendingIntent == null) {
            if (i7 == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strF = u1.b.f(context, i7);
        String strE = u1.b.e(context, i7);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        NotificationCompat.Builder style = new NotificationCompat.Builder(context).setLocalOnly(true).setAutoCancel(true).setContentTitle(strF).setStyle(new NotificationCompat.BigTextStyle().bigText(strE));
        if (x1.f.a(context)) {
            u1.g.l(x1.i.d());
            style.setSmallIcon(context.getApplicationInfo().icon).setPriority(2);
            if (x1.f.b(context)) {
                style.addAction(R$drawable.common_full_open_on_phone, resources.getString(com.google.android.gms.base.R$string.common_open_on_phone), pendingIntent);
            } else {
                style.setContentIntent(pendingIntent);
            }
        } else {
            style.setSmallIcon(R.drawable.stat_sys_warning).setTicker(resources.getString(com.google.android.gms.base.R$string.common_google_play_services_notification_ticker)).setWhen(System.currentTimeMillis()).setContentIntent(pendingIntent).setContentText(strE);
        }
        if (x1.i.g()) {
            u1.g.l(x1.i.g());
            String strS = s();
            if (strS == null) {
                strS = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String strB = u1.b.b(context);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(b0.a("com.google.android.gms.availability", strB, 4));
                } else if (!strB.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(strB);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            style.setChannelId(strS);
        }
        Notification notificationBuild = style.build();
        if (i7 == 1 || i7 == 2 || i7 == 3) {
            d.f1037b.set(false);
            i8 = 10436;
        } else {
            i8 = 39789;
        }
        notificationManager.notify(i8, notificationBuild);
    }

    private final String s() {
        String str;
        synchronized (f1012d) {
            str = this.f1015c;
        }
        return str;
    }

    @Override // com.google.android.gms.common.b
    public Intent a(Context context, int i7, String str) {
        return super.a(context, i7, str);
    }

    @Override // com.google.android.gms.common.b
    public PendingIntent b(Context context, int i7, int i8) {
        return super.b(context, i7, i8);
    }

    @Override // com.google.android.gms.common.b
    public final String d(int i7) {
        return super.d(i7);
    }

    @Override // com.google.android.gms.common.b
    public int f(Context context) {
        return super.f(context);
    }

    @Override // com.google.android.gms.common.b
    public int g(Context context, int i7) {
        return super.g(context, i7);
    }

    @Override // com.google.android.gms.common.b
    public final boolean h(int i7) {
        return super.h(i7);
    }

    public Dialog i(Activity activity, int i7, int i8, DialogInterface.OnCancelListener onCancelListener) {
        return n(activity, i7, u1.c.a(activity, a(activity, i7, "d"), i8), onCancelListener);
    }

    public PendingIntent j(Context context, ConnectionResult connectionResult) {
        return connectionResult.D() ? connectionResult.C() : b(context, connectionResult.A(), 0);
    }

    public boolean l(Activity activity, int i7, int i8, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogI = i(activity, i7, i8, onCancelListener);
        if (dialogI == null) {
            return false;
        }
        o(activity, dialogI, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void m(Context context, int i7) {
        q(context, i7, null, c(context, i7, 0, "n"));
    }

    final void p(Context context) {
        new HandlerC0015a(context).sendEmptyMessageDelayed(1, 120000L);
    }

    public final boolean r(Context context, ConnectionResult connectionResult, int i7) {
        PendingIntent pendingIntentJ = j(context, connectionResult);
        if (pendingIntentJ == null) {
            return false;
        }
        q(context, connectionResult.A(), null, GoogleApiActivity.a(context, pendingIntentJ, i7));
        return true;
    }
}
