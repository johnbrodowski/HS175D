package com.squareup.picasso;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.provider.MediaStore;
import com.squareup.picasso.q;
import com.squareup.picasso.v;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
class l extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f6983b = {"orientation"};

    enum a {
        MICRO(3, 96, 96),
        MINI(1, 512, 384),
        FULL(2, -1, -1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f6988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f6989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f6990c;

        a(int i7, int i8, int i9) {
            this.f6988a = i7;
            this.f6989b = i8;
            this.f6990c = i9;
        }
    }

    l(Context context) {
        super(context);
    }

    static int k(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, f6983b, null, null, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                int i7 = cursorQuery.getInt(0);
                cursorQuery.close();
                return i7;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (RuntimeException unused) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    static a l(int i7, int i8) {
        a aVar = a.MICRO;
        if (i7 <= aVar.f6989b && i8 <= aVar.f6990c) {
            return aVar;
        }
        a aVar2 = a.MINI;
        return (i7 > aVar2.f6989b || i8 > aVar2.f6990c) ? a.FULL : aVar2;
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.v
    public boolean c(t tVar) {
        Uri uri = tVar.f7059d;
        return "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    @Override // com.squareup.picasso.e, com.squareup.picasso.v
    public v.a f(t tVar, int i7) {
        Bitmap thumbnail;
        ContentResolver contentResolver = this.f6947a.getContentResolver();
        int iK = k(contentResolver, tVar.f7059d);
        String type = contentResolver.getType(tVar.f7059d);
        boolean z7 = type != null && type.startsWith("video/");
        if (tVar.c()) {
            a aVarL = l(tVar.f7063h, tVar.f7064i);
            if (!z7 && aVarL == a.FULL) {
                return new v.a(null, Okio.source(j(tVar)), q.e.DISK, iK);
            }
            long id = ContentUris.parseId(tVar.f7059d);
            BitmapFactory.Options optionsD = v.d(tVar);
            optionsD.inJustDecodeBounds = true;
            v.a(tVar.f7063h, tVar.f7064i, aVarL.f6989b, aVarL.f6990c, optionsD, tVar);
            if (z7) {
                thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, id, aVarL == a.FULL ? 1 : aVarL.f6988a, optionsD);
            } else {
                thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver, id, aVarL.f6988a, optionsD);
            }
            if (thumbnail != null) {
                return new v.a(thumbnail, null, q.e.DISK, iK);
            }
        }
        return new v.a(null, Okio.source(j(tVar)), q.e.DISK, iK);
    }
}
