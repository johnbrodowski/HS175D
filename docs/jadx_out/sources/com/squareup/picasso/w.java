package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.squareup.picasso.q;
import com.squareup.picasso.v;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
class w extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f7110a;

    w(Context context) {
        this.f7110a = context;
    }

    private static Bitmap j(Resources resources, int i7, t tVar) {
        BitmapFactory.Options optionsD = v.d(tVar);
        if (v.g(optionsD)) {
            BitmapFactory.decodeResource(resources, i7, optionsD);
            v.b(tVar.f7063h, tVar.f7064i, optionsD, tVar);
        }
        return BitmapFactory.decodeResource(resources, i7, optionsD);
    }

    @Override // com.squareup.picasso.v
    public boolean c(t tVar) {
        if (tVar.f7060e != 0) {
            return true;
        }
        return "android.resource".equals(tVar.f7059d.getScheme());
    }

    @Override // com.squareup.picasso.v
    public v.a f(t tVar, int i7) throws FileNotFoundException {
        Resources resourcesM = a0.m(this.f7110a, tVar);
        return new v.a(j(resourcesM, a0.l(resourcesM, tVar), tVar), q.e.DISK);
    }
}
