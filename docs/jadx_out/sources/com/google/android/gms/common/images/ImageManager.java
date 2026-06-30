package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import androidx.collection.LruCache;
import com.google.android.gms.common.annotation.KeepName;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class ImageManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f1064a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashSet f1065b = new HashSet();

    @KeepName
    private final class ImageReceiver extends ResultReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f1066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f1067b;

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i7, Bundle bundle) {
            ImageManager.g(null).execute(new b(null, this.f1066a, (ParcelFileDescriptor) bundle.getParcelable("com.google.android.gms.extra.fileDescriptor")));
        }
    }

    private static final class a extends LruCache {
    }

    private final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f1068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ParcelFileDescriptor f1069b;

        public b(ImageManager imageManager, Uri uri, ParcelFileDescriptor parcelFileDescriptor) {
            this.f1068a = uri;
            this.f1069b = parcelFileDescriptor;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmapDecodeFileDescriptor;
            Bitmap bitmap;
            boolean z7;
            u1.a.b("LoadBitmapFromDiskRunnable can't be executed in the main thread");
            ParcelFileDescriptor parcelFileDescriptor = this.f1069b;
            boolean z8 = false;
            if (parcelFileDescriptor != null) {
                try {
                    bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor());
                } catch (OutOfMemoryError e8) {
                    String strValueOf = String.valueOf(this.f1068a);
                    StringBuilder sb = new StringBuilder(strValueOf.length() + 34);
                    sb.append("OOM while loading bitmap for uri: ");
                    sb.append(strValueOf);
                    Log.e("ImageManager", sb.toString(), e8);
                    z8 = true;
                    bitmapDecodeFileDescriptor = null;
                }
                try {
                    this.f1069b.close();
                } catch (IOException e9) {
                    Log.e("ImageManager", "closed failed", e9);
                }
                bitmap = bitmapDecodeFileDescriptor;
                z7 = z8;
            } else {
                z7 = false;
                bitmap = null;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ImageManager.h(null).post(new c(null, this.f1068a, bitmap, z7, countDownLatch));
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                String strValueOf2 = String.valueOf(this.f1068a);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 32);
                sb2.append("Latch interrupted while posting ");
                sb2.append(strValueOf2);
                Log.w("ImageManager", sb2.toString());
            }
        }
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Uri f1070a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bitmap f1071b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final CountDownLatch f1072c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1073d;

        public c(ImageManager imageManager, Uri uri, Bitmap bitmap, boolean z7, CountDownLatch countDownLatch) {
            this.f1070a = uri;
            this.f1071b = bitmap;
            this.f1073d = z7;
            this.f1072c = countDownLatch;
        }

        @Override // java.lang.Runnable
        public final void run() {
            u1.a.a("OnBitmapLoadedRunnable must be executed in the main thread");
            boolean z7 = this.f1071b != null;
            ImageManager.i(null);
            ImageReceiver imageReceiver = (ImageReceiver) ImageManager.f(null).remove(this.f1070a);
            if (imageReceiver != null) {
                ArrayList arrayList = imageReceiver.f1067b;
                if (arrayList.size() > 0) {
                    h.c.a(arrayList.get(0));
                    if (z7) {
                        ImageManager.a(null);
                        throw null;
                    }
                    ImageManager.e(null).put(this.f1070a, Long.valueOf(SystemClock.elapsedRealtime()));
                    ImageManager.a(null);
                    ImageManager.b(null);
                    throw null;
                }
            }
            this.f1072c.countDown();
            synchronized (ImageManager.f1064a) {
                ImageManager.f1065b.remove(this.f1070a);
            }
        }
    }

    static /* synthetic */ Context a(ImageManager imageManager) {
        throw null;
    }

    static /* synthetic */ b2.c b(ImageManager imageManager) {
        throw null;
    }

    static /* synthetic */ Map e(ImageManager imageManager) {
        throw null;
    }

    static /* synthetic */ Map f(ImageManager imageManager) {
        throw null;
    }

    static /* synthetic */ ExecutorService g(ImageManager imageManager) {
        throw null;
    }

    static /* synthetic */ Handler h(ImageManager imageManager) {
        throw null;
    }

    static /* synthetic */ a i(ImageManager imageManager) {
        throw null;
    }
}
