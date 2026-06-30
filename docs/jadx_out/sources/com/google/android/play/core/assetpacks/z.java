package com.google.android.play.core.assetpacks;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class z extends y2.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y2.i0 f3305a = new y2.i0("AssetPackExtractionService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f3307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r3 f3308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g1 f3309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final NotificationManager f3310f;

    z(Context context, h0 h0Var, r3 r3Var, g1 g1Var) {
        this.f3306b = context;
        this.f3307c = h0Var;
        this.f3308d = r3Var;
        this.f3309e = g1Var;
        this.f3310f = (NotificationManager) context.getSystemService("notification");
    }

    private final synchronized void u0(String str) {
        if (str == null) {
            str = "File downloads by Play";
        }
        try {
            androidx.core.app.c0.a();
            this.f3310f.createNotificationChannel(androidx.core.app.b0.a("playcore-assetpacks-service-notification-channel", str, 2));
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void v0(Bundle bundle, y2.d0 d0Var) {
        Notification.Builder priority;
        try {
            this.f3305a.a("updateServiceState AIDL call", new Object[0]);
            if (y2.h.b(this.f3306b) && y2.h.a(this.f3306b)) {
                int i7 = bundle.getInt("action_type");
                this.f3309e.c(d0Var);
                if (i7 != 1) {
                    if (i7 == 2) {
                        this.f3308d.d(false);
                        this.f3309e.b();
                        return;
                    } else {
                        this.f3305a.b("Unknown action type received: %d", Integer.valueOf(i7));
                        d0Var.F(new Bundle());
                        return;
                    }
                }
                int i8 = Build.VERSION.SDK_INT;
                if (i8 >= 26) {
                    u0(bundle.getString("notification_channel_name"));
                }
                this.f3308d.d(true);
                g1 g1Var = this.f3309e;
                String string = bundle.getString("notification_title");
                String string2 = bundle.getString("notification_subtext");
                long j7 = bundle.getLong("notification_timeout", 600000L);
                Parcelable parcelable = bundle.getParcelable("notification_on_click_intent");
                if (i8 >= 26) {
                    Context context = this.f3306b;
                    androidx.core.app.r1.a();
                    priority = androidx.core.app.q1.a(context, "playcore-assetpacks-service-notification-channel").setTimeoutAfter(j7);
                } else {
                    priority = new Notification.Builder(this.f3306b).setPriority(-2);
                }
                if (parcelable instanceof PendingIntent) {
                    priority.setContentIntent((PendingIntent) parcelable);
                }
                Notification.Builder ongoing = priority.setSmallIcon(R.drawable.stat_sys_download).setOngoing(false);
                if (string == null) {
                    string = "Downloading additional file";
                }
                Notification.Builder contentTitle = ongoing.setContentTitle(string);
                if (string2 == null) {
                    string2 = "Transferring";
                }
                contentTitle.setSubText(string2);
                int i9 = bundle.getInt("notification_color");
                if (i9 != 0) {
                    priority.setColor(i9).setVisibility(-1);
                }
                g1Var.a(priority.build());
                this.f3306b.bindService(new Intent(this.f3306b, (Class<?>) ExtractionForegroundService.class), this.f3309e, 1);
                return;
            }
            d0Var.F(new Bundle());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // y2.c0
    public final void J(Bundle bundle, y2.d0 d0Var) {
        v0(bundle, d0Var);
    }

    @Override // y2.c0
    public final void x(Bundle bundle, y2.d0 d0Var) {
        this.f3305a.a("clearAssetPackStorage AIDL call", new Object[0]);
        if (!y2.h.b(this.f3306b) || !y2.h.a(this.f3306b)) {
            d0Var.F(new Bundle());
        } else {
            this.f3307c.H();
            d0Var.V(new Bundle());
        }
    }
}
