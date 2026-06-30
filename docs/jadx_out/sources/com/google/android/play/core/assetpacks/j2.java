package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class j2 implements e4 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final y2.i0 f3094i = new y2.i0("FakeAssetPackService");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AtomicInteger f3095j = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f3097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m1 f3098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f3099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y2 f3100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w2 f3101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Handler f3102g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y2.o f3103h;

    j2(File file, b0 b0Var, m1 m1Var, Context context, y2 y2Var, y2.o oVar, w2 w2Var) {
        this.f3096a = file.getAbsolutePath();
        this.f3097b = b0Var;
        this.f3098c = m1Var;
        this.f3099d = context;
        this.f3100e = y2Var;
        this.f3103h = oVar;
        this.f3101f = w2Var;
    }

    static long g(int i7, long j7) {
        if (i7 == 2) {
            return j7 / 2;
        }
        if (i7 == 3 || i7 == 4) {
            return j7;
        }
        return 0L;
    }

    private final Bundle j(int i7, String str, int i8) throws a3.a {
        Bundle bundle = new Bundle();
        bundle.putInt("app_version_code", this.f3100e.a());
        bundle.putInt("session_id", i7);
        File[] fileArrL = l(str);
        ArrayList<String> arrayList = new ArrayList<>();
        long length = 0;
        for (File file : fileArrL) {
            length += file.length();
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            arrayList2.add(i8 == 3 ? new Intent().setData(Uri.EMPTY) : null);
            String strA = y2.i.a(file);
            bundle.putParcelableArrayList(z2.b.b("chunk_intents", str, strA), arrayList2);
            bundle.putString(z2.b.b("uncompressed_hash_sha256", str, strA), k(file));
            bundle.putLong(z2.b.b("uncompressed_size", str, strA), file.length());
            arrayList.add(strA);
        }
        bundle.putStringArrayList(z2.b.a("slice_ids", str), arrayList);
        bundle.putLong(z2.b.a("pack_version", str), this.f3100e.a());
        bundle.putInt(z2.b.a(NotificationCompat.CATEGORY_STATUS, str), i8);
        bundle.putInt(z2.b.a("error_code", str), 0);
        bundle.putLong(z2.b.a("bytes_downloaded", str), g(i8, length));
        bundle.putLong(z2.b.a("total_bytes_to_download", str), length);
        bundle.putStringArrayList("pack_names", new ArrayList<>(Arrays.asList(str)));
        bundle.putLong("bytes_downloaded", g(i8, length));
        bundle.putLong("total_bytes_to_download", length);
        final Intent intentPutExtra = new Intent("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE").putExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE", bundle);
        this.f3102g.post(new Runnable() { // from class: com.google.android.play.core.assetpacks.i2
            @Override // java.lang.Runnable
            public final void run() {
                this.f3068a.h(intentPutExtra);
            }
        });
        return bundle;
    }

    private static String k(File file) throws a3.a {
        try {
            return l2.a(Arrays.asList(file));
        } catch (IOException e8) {
            throw new a3.a(String.format("Could not digest file: %s.", file), e8);
        } catch (NoSuchAlgorithmException e9) {
            throw new a3.a("SHA256 algorithm not supported.", e9);
        }
    }

    private final File[] l(final String str) throws a3.a {
        File file = new File(this.f3096a);
        if (!file.isDirectory()) {
            throw new a3.a(String.format("Local testing directory '%s' not found.", file));
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: com.google.android.play.core.assetpacks.g2
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return str2.startsWith(String.valueOf(str).concat("-")) && str2.endsWith(".apk");
            }
        });
        if (fileArrListFiles == null) {
            throw new a3.a(String.format("Failed fetching APKs for pack '%s'.", str));
        }
        if (fileArrListFiles.length == 0) {
            throw new a3.a(String.format("No APKs available for pack '%s'.", str));
        }
        for (File file2 : fileArrListFiles) {
            if (y2.i.a(file2).equals(str)) {
                return fileArrListFiles;
            }
        }
        throw new a3.a(String.format("No main slice available for pack '%s'.", str));
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void a(List list) {
        f3094i.d("cancelDownload(%s)", list);
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final i2.g b(Map map) {
        f3094i.d("syncPacks()", new Object[0]);
        return i2.j.c(new ArrayList());
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void c(int i7, String str, String str2, int i8) {
        f3094i.d("notifyChunkTransferred", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void d(int i7) {
        f3094i.d("notifySessionFailed", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final i2.g e(int i7, String str, String str2, int i8) {
        int i9;
        f3094i.d("getChunkFileDescriptor(session=%d, %s, %s, %d)", Integer.valueOf(i7), str, str2, Integer.valueOf(i8));
        i2.h hVar = new i2.h();
        try {
        } catch (a3.a e8) {
            f3094i.e("getChunkFileDescriptor failed", e8);
            hVar.b(e8);
        } catch (FileNotFoundException e9) {
            f3094i.e("getChunkFileDescriptor failed", e9);
            hVar.b(new a3.a("Asset Slice file not found.", e9));
        }
        for (File file : l(str)) {
            if (y2.i.a(file).equals(str2)) {
                hVar.c(ParcelFileDescriptor.open(file, 268435456));
                return hVar.a();
            }
        }
        throw new a3.a(String.format("Local testing slice for '%s' not found.", str2));
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void f() {
        f3094i.d("keepAlive", new Object[0]);
    }

    final /* synthetic */ void h(Intent intent) {
        this.f3097b.b(this.f3099d, intent);
    }

    final /* synthetic */ void i(int i7, String str) {
        try {
            j(i7, str, 4);
        } catch (a3.a e8) {
            f3094i.e("notifyModuleCompleted failed", e8);
        }
    }

    @Override // com.google.android.play.core.assetpacks.e4
    public final void f(final int i7, final String str) {
        f3094i.d("notifyModuleCompleted", new Object[0]);
        ((Executor) this.f3103h.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.h2
            @Override // java.lang.Runnable
            public final void run() {
                this.f3057a.i(i7, str);
            }
        });
    }
}
