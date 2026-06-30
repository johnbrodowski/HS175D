package com.shockwave.pdfium;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.shockwave.pdfium.a;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class PdfiumCore {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6876b = "com.shockwave.pdfium.PdfiumCore";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Class f6877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Field f6878d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f6879e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6880a;

    static {
        System.loadLibrary("modpdfium");
        System.loadLibrary("jniPdfium");
        f6877c = FileDescriptor.class;
        f6878d = null;
        f6879e = new Object();
    }

    public PdfiumCore(Context context) {
        this.f6880a = context.getResources().getDisplayMetrics().densityDpi;
    }

    public static int c(ParcelFileDescriptor parcelFileDescriptor) {
        try {
            if (f6878d == null) {
                Field declaredField = f6877c.getDeclaredField("descriptor");
                f6878d = declaredField;
                declaredField.setAccessible(true);
            }
            return f6878d.getInt(parcelFileDescriptor.getFileDescriptor());
        } catch (IllegalAccessException e8) {
            e8.printStackTrace();
            return -1;
        } catch (NoSuchFieldException e9) {
            e9.printStackTrace();
            return -1;
        }
    }

    private void j(List list, a aVar, long j7) {
        a.C0050a c0050a = new a.C0050a();
        c0050a.f6887d = j7;
        c0050a.f6885b = nativeGetBookmarkTitle(j7);
        c0050a.f6886c = nativeGetBookmarkDestIndex(aVar.f6881a, j7);
        list.add(c0050a);
        Long lNativeGetFirstChildBookmark = nativeGetFirstChildBookmark(aVar.f6881a, Long.valueOf(j7));
        if (lNativeGetFirstChildBookmark != null) {
            j(c0050a.a(), aVar, lNativeGetFirstChildBookmark.longValue());
        }
        Long lNativeGetSiblingBookmark = nativeGetSiblingBookmark(aVar.f6881a, j7);
        if (lNativeGetSiblingBookmark != null) {
            j(list, aVar, lNativeGetSiblingBookmark.longValue());
        }
    }

    private native void nativeCloseDocument(long j7);

    private native void nativeClosePage(long j7);

    private native long nativeGetBookmarkDestIndex(long j7, long j8);

    private native String nativeGetBookmarkTitle(long j7);

    private native String nativeGetDocumentMetaText(long j7, String str);

    private native Long nativeGetFirstChildBookmark(long j7, Long l7);

    private native int nativeGetPageCount(long j7);

    private native int nativeGetPageHeightPixel(long j7, int i7);

    private native int nativeGetPageWidthPixel(long j7, int i7);

    private native Long nativeGetSiblingBookmark(long j7, long j8);

    private native long nativeLoadPage(long j7, int i7);

    private native long nativeOpenDocument(int i7, String str);

    private native void nativeRenderPageBitmap(long j7, Bitmap bitmap, int i7, int i8, int i9, int i10, int i11, boolean z7);

    public void a(a aVar) {
        synchronized (f6879e) {
            try {
                Iterator it = aVar.f6883c.keySet().iterator();
                while (it.hasNext()) {
                    nativeClosePage(((Long) aVar.f6883c.get((Integer) it.next())).longValue());
                }
                aVar.f6883c.clear();
                nativeCloseDocument(aVar.f6881a);
                ParcelFileDescriptor parcelFileDescriptor = aVar.f6882b;
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (IOException unused) {
                    }
                    aVar.f6882b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public a.b b(a aVar) {
        a.b bVar;
        synchronized (f6879e) {
            bVar = new a.b();
            bVar.f6888a = nativeGetDocumentMetaText(aVar.f6881a, "Title");
            bVar.f6889b = nativeGetDocumentMetaText(aVar.f6881a, "Author");
            bVar.f6890c = nativeGetDocumentMetaText(aVar.f6881a, "Subject");
            bVar.f6891d = nativeGetDocumentMetaText(aVar.f6881a, "Keywords");
            bVar.f6892e = nativeGetDocumentMetaText(aVar.f6881a, "Creator");
            bVar.f6893f = nativeGetDocumentMetaText(aVar.f6881a, "Producer");
            bVar.f6894g = nativeGetDocumentMetaText(aVar.f6881a, "CreationDate");
            bVar.f6895h = nativeGetDocumentMetaText(aVar.f6881a, "ModDate");
        }
        return bVar;
    }

    public int d(a aVar) {
        int iNativeGetPageCount;
        synchronized (f6879e) {
            iNativeGetPageCount = nativeGetPageCount(aVar.f6881a);
        }
        return iNativeGetPageCount;
    }

    public int e(a aVar, int i7) {
        synchronized (f6879e) {
            try {
                Long l7 = (Long) aVar.f6883c.get(Integer.valueOf(i7));
                if (l7 == null) {
                    return 0;
                }
                return nativeGetPageHeightPixel(l7.longValue(), this.f6880a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int f(a aVar, int i7) {
        synchronized (f6879e) {
            try {
                Long l7 = (Long) aVar.f6883c.get(Integer.valueOf(i7));
                if (l7 == null) {
                    return 0;
                }
                return nativeGetPageWidthPixel(l7.longValue(), this.f6880a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List g(a aVar) {
        ArrayList arrayList;
        synchronized (f6879e) {
            try {
                arrayList = new ArrayList();
                Long lNativeGetFirstChildBookmark = nativeGetFirstChildBookmark(aVar.f6881a, null);
                if (lNativeGetFirstChildBookmark != null) {
                    j(arrayList, aVar, lNativeGetFirstChildBookmark.longValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public a h(ParcelFileDescriptor parcelFileDescriptor, String str) {
        a aVar = new a();
        aVar.f6882b = parcelFileDescriptor;
        synchronized (f6879e) {
            aVar.f6881a = nativeOpenDocument(c(parcelFileDescriptor), str);
        }
        return aVar;
    }

    public long i(a aVar, int i7) {
        long jNativeLoadPage;
        synchronized (f6879e) {
            jNativeLoadPage = nativeLoadPage(aVar.f6881a, i7);
            aVar.f6883c.put(Integer.valueOf(i7), Long.valueOf(jNativeLoadPage));
        }
        return jNativeLoadPage;
    }

    public void k(a aVar, Bitmap bitmap, int i7, int i8, int i9, int i10, int i11, boolean z7) throws Throwable {
        synchronized (f6879e) {
            try {
                try {
                    try {
                        nativeRenderPageBitmap(((Long) aVar.f6883c.get(Integer.valueOf(i7))).longValue(), bitmap, this.f6880a, i8, i9, i10, i11, z7);
                    } catch (NullPointerException e8) {
                        e = e8;
                        Log.e(f6876b, "mContext may be null");
                        e.printStackTrace();
                    } catch (Exception e9) {
                        e = e9;
                        Log.e(f6876b, "Exception throw from native");
                        e.printStackTrace();
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (NullPointerException e10) {
                e = e10;
            } catch (Exception e11) {
                e = e11;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }
}
