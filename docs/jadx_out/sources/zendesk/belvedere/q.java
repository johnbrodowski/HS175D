package zendesk.belvedere;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.core.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f13495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f13496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f13497c;

    q(Context context, u uVar, o oVar) {
        this.f13497c = context;
        this.f13495a = uVar;
        this.f13496b = oVar;
    }

    private boolean a(Context context) {
        return g(context);
    }

    private List b(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent.getClipData() != null) {
            ClipData clipData = intent.getClipData();
            int itemCount = clipData.getItemCount();
            for (int i7 = 0; i7 < itemCount; i7++) {
                ClipData.Item itemAt = clipData.getItemAt(i7);
                if (itemAt.getUri() != null) {
                    arrayList.add(itemAt.getUri());
                }
            }
        } else if (intent.getData() != null) {
            arrayList.add(intent.getData());
        }
        return arrayList;
    }

    private Intent d(String str, boolean z7, List list) {
        p.a("Belvedere", "Gallery Intent, using 'ACTION_OPEN_DOCUMENT'");
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.setType(str);
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z7);
        if (list != null && !list.isEmpty()) {
            intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) list.toArray(new String[0]));
        }
        return intent;
    }

    private boolean g(Context context) {
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        PackageManager packageManager = context.getPackageManager();
        boolean z7 = packageManager.hasSystemFeature("android.hardware.camera") || packageManager.hasSystemFeature("android.hardware.camera.front");
        boolean zI = i(intent, context);
        p.a("Belvedere", String.format(Locale.US, "Camera present: %b, Camera App present: %b", Boolean.valueOf(z7), Boolean.valueOf(zI)));
        return z7 && zI;
    }

    private boolean h(Context context) {
        return i(d("*/*", false, new ArrayList()), context);
    }

    private boolean i(Intent intent, Context context) {
        return context.getPackageManager().queryIntentActivities(intent, 0).size() > 0;
    }

    private Pair j(Context context, int i7) {
        File fileE = this.f13495a.e(context);
        if (fileE == null) {
            p.e("Belvedere", "Camera Intent: Image path is null. There's something wrong with the storage.");
            return null;
        }
        Uri uriI = this.f13495a.i(context, fileE);
        if (uriI == null) {
            p.e("Belvedere", "Camera Intent: Uri to file is null. There's something wrong with the storage or FileProvider configuration.");
            return null;
        }
        p.a("Belvedere", String.format(Locale.US, "Camera Intent: Request Id: %s - File: %s - Uri: %s", Integer.valueOf(i7), fileE, uriI));
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", uriI);
        this.f13495a.l(context, intent, uriI, 3);
        boolean z7 = s.a(context, "android.permission.CAMERA") && !s.b(context, "android.permission.CAMERA");
        MediaResult mediaResultJ = u.j(context, uriI);
        return new Pair(new MediaIntent(i7, intent, z7 ? "android.permission.CAMERA" : null, true, 2), new MediaResult(fileE, uriI, uriI, fileE.getName(), mediaResultJ.D(), mediaResultJ.G(), mediaResultJ.I(), mediaResultJ.C()));
    }

    Pair c(int i7) {
        return a(this.f13497c) ? j(this.f13497c, i7) : new Pair(MediaIntent.D(), null);
    }

    void e(Context context, int i7, int i8, Intent intent, c cVar, boolean z7) {
        ArrayList arrayList = new ArrayList();
        MediaResult mediaResultB = this.f13496b.b(i7);
        if (mediaResultB != null) {
            if (mediaResultB.B() == null || mediaResultB.H() == null) {
                Locale locale = Locale.US;
                p.a("Belvedere", String.format(locale, "Parsing activity result - Gallery - Ok: %s", Boolean.valueOf(i8 == -1)));
                if (i8 == -1) {
                    List listB = b(intent);
                    p.a("Belvedere", String.format(locale, "Number of items received from gallery: %s", Integer.valueOf(listB.size())));
                    if (z7) {
                        p.a("Belvedere", "Resolving items");
                        t.c(context, this.f13495a, cVar, listB);
                        return;
                    } else {
                        p.a("Belvedere", "Resolving items turned off");
                        Iterator it = listB.iterator();
                        while (it.hasNext()) {
                            arrayList.add(u.j(context, (Uri) it.next()));
                        }
                    }
                }
            } else {
                Locale locale2 = Locale.US;
                p.a("Belvedere", String.format(locale2, "Parsing activity result - Camera - Ok: %s", Boolean.valueOf(i8 == -1)));
                this.f13495a.m(context, mediaResultB.H(), 3);
                if (i8 == -1) {
                    MediaResult mediaResultJ = u.j(context, mediaResultB.H());
                    arrayList.add(new MediaResult(mediaResultB.B(), mediaResultB.H(), mediaResultB.F(), mediaResultB.E(), mediaResultJ.D(), mediaResultJ.G(), mediaResultJ.I(), mediaResultJ.C()));
                    p.a("Belvedere", String.format(locale2, "Image from camera: %s", mediaResultB.B()));
                }
                this.f13496b.a(i7);
            }
        }
        if (cVar != null) {
            cVar.internalSuccess(arrayList);
        }
    }

    MediaIntent f(int i7, String str, boolean z7, List list) {
        return h(this.f13497c) ? new MediaIntent(i7, d(str, z7, list), null, true, 1) : MediaIntent.D();
    }
}
