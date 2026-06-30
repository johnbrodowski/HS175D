package zendesk.belvedere;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class t extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f13506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f13507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f13508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f13509d;

    private t(Context context, u uVar, c cVar, String str) {
        this.f13507b = context;
        this.f13508c = uVar;
        this.f13509d = str;
        this.f13506a = new WeakReference(cVar);
    }

    static void c(Context context, u uVar, c cVar, List list) {
        d(context, uVar, cVar, list, null);
    }

    static void d(Context context, u uVar, c cVar, List list, String str) {
        new t(context, uVar, cVar, str).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (Uri[]) list.toArray(new Uri[list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0114 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ea A[Catch: IOException -> 0x00ee, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x00ee, blocks: (B:72:0x0114, B:81:0x0134, B:57:0x00ea), top: B:101:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0134 A[Catch: IOException -> 0x00ee, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x00ee, blocks: (B:72:0x0114, B:81:0x0134, B:57:0x00ea), top: B:101:0x0114 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List doInBackground(android.net.Uri... r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zendesk.belvedere.t.doInBackground(android.net.Uri[]):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(List list) {
        super.onPostExecute(list);
        c cVar = (c) this.f13506a.get();
        if (cVar != null) {
            cVar.internalSuccess(list);
        } else {
            p.e("Belvedere", "Callback null");
        }
    }
}
