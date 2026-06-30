package com.google.android.gms.maps.model;

/* JADX INFO: loaded from: classes.dex */
public final class Dash extends PatternItem {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1304c;

    @Override // com.google.android.gms.maps.model.PatternItem
    public final String toString() {
        float f7 = this.f1304c;
        StringBuilder sb = new StringBuilder(30);
        sb.append("[Dash: length=");
        sb.append(f7);
        sb.append("]");
        return sb.toString();
    }
}
