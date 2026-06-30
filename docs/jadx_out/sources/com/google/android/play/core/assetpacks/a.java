package com.google.android.play.core.assetpacks;

import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class a extends s1.a {
    a(int i7) {
        super(new Status(i7, String.format(Locale.getDefault(), "Asset Pack Download Error(%d): %s", Integer.valueOf(i7), z2.a.a(i7))));
        if (i7 == 0) {
            throw new IllegalArgumentException("errorCode should not be 0.");
        }
    }
}
