package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
public final class j implements a5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final LruCache f6972a;

    class a extends LruCache {
        a(int i7) {
            super(i7);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, b bVar) {
            return bVar.f6975b;
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bitmap f6974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f6975b;

        b(Bitmap bitmap, int i7) {
            this.f6974a = bitmap;
            this.f6975b = i7;
        }
    }

    public j(Context context) {
        this(a0.b(context));
    }

    @Override // a5.a
    public int a() {
        return this.f6972a.maxSize();
    }

    @Override // a5.a
    public void b(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        int i7 = a0.i(bitmap);
        if (i7 > a()) {
            this.f6972a.remove(str);
        } else {
            this.f6972a.put(str, new b(bitmap, i7));
        }
    }

    @Override // a5.a
    public Bitmap get(String str) {
        b bVar = (b) this.f6972a.get(str);
        if (bVar != null) {
            return bVar.f6974a;
        }
        return null;
    }

    @Override // a5.a
    public int size() {
        return this.f6972a.size();
    }

    public j(int i7) {
        this.f6972a = new a(i7);
    }
}
