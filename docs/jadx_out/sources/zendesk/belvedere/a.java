package zendesk.belvedere;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import zendesk.belvedere.MediaIntent;
import zendesk.belvedere.p;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static a f13404e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f13405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u f13406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f13407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q f13408d;

    /* JADX INFO: renamed from: zendesk.belvedere.a$a, reason: collision with other inner class name */
    public static class C0174a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f13409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        p.b f13410b = new p.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f13411c = false;

        public C0174a(Context context) {
            this.f13409a = context.getApplicationContext();
        }

        public a a() {
            return new a(this);
        }
    }

    a(C0174a c0174a) {
        Context context = c0174a.f13409a;
        this.f13405a = context;
        c0174a.f13410b.c(c0174a.f13411c);
        p.d(c0174a.f13410b);
        this.f13407c = new o();
        u uVar = new u();
        this.f13406b = uVar;
        this.f13408d = new q(context, uVar, this.f13407c);
        p.a("Belvedere", "Belvedere initialized");
    }

    public static a c(Context context) {
        synchronized (a.class) {
            try {
                if (f13404e == null) {
                    if (context == null || context.getApplicationContext() == null) {
                        throw new IllegalArgumentException("Invalid context provided");
                    }
                    f13404e = new C0174a(context.getApplicationContext()).a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f13404e;
    }

    public MediaIntent.b a() {
        return new MediaIntent.b(this.f13407c.d(), this.f13408d, this.f13407c);
    }

    public MediaIntent.c b() {
        return new MediaIntent.c(this.f13407c.d(), this.f13408d);
    }

    public MediaResult d(String str, String str2) {
        Uri uriI;
        long j7;
        long jIntValue;
        File fileD = this.f13406b.d(this.f13405a, str, str2);
        p.a("Belvedere", String.format(Locale.US, "Get internal File: %s", fileD));
        if (fileD == null || (uriI = this.f13406b.i(this.f13405a, fileD)) == null) {
            return null;
        }
        MediaResult mediaResultJ = u.j(this.f13405a, uriI);
        if (mediaResultJ.D().contains("image")) {
            Pair pairA = b.a(fileD);
            long jIntValue2 = ((Integer) pairA.first).intValue();
            jIntValue = ((Integer) pairA.second).intValue();
            j7 = jIntValue2;
        } else {
            j7 = -1;
            jIntValue = -1;
        }
        return new MediaResult(fileD, uriI, uriI, str2, mediaResultJ.D(), mediaResultJ.G(), j7, jIntValue);
    }

    public void e(int i7, int i8, Intent intent, c cVar, boolean z7) {
        this.f13408d.e(this.f13405a, i7, i8, intent, cVar, z7);
    }

    public Intent f(Uri uri, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        if (!TextUtils.isEmpty(str)) {
            intent.setDataAndType(uri, str);
        }
        g(intent, uri);
        return intent;
    }

    public void g(Intent intent, Uri uri) {
        p.a("Belvedere", String.format(Locale.US, "Grant Permission - Intent: %s - Uri: %s", intent, uri));
        this.f13406b.l(this.f13405a, intent, uri, 3);
    }

    public void h(List list, String str, c cVar) {
        if (list == null || list.size() <= 0) {
            cVar.internalSuccess(new ArrayList(0));
        } else {
            t.d(this.f13405a, this.f13406b, cVar, list, str);
        }
    }
}
