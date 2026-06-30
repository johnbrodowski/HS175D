package androidx.transition;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class PathMotion {
    public PathMotion() {
    }

    public abstract Path getPath(float f7, float f8, float f9, float f10);

    public PathMotion(Context context, AttributeSet attributeSet) {
    }
}
