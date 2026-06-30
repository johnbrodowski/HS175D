package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes.dex */
public final class CustomCap extends Cap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h2.a f1302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1303e;

    @Override // com.google.android.gms.maps.model.Cap
    public final String toString() {
        String strValueOf = String.valueOf(this.f1302d);
        float f7 = this.f1303e;
        StringBuilder sb = new StringBuilder(strValueOf.length() + 55);
        sb.append("[CustomCap: bitmapDescriptor=");
        sb.append(strValueOf);
        sb.append(" refWidth=");
        sb.append(f7);
        sb.append("]");
        return sb.toString();
    }
}
