package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface ItemTouchUIUtil {
    void clearView(View view);

    void onDraw(Canvas canvas, RecyclerView recyclerView, View view, float f7, float f8, int i7, boolean z7);

    void onDrawOver(Canvas canvas, RecyclerView recyclerView, View view, float f7, float f8, int i7, boolean z7);

    void onSelected(View view);
}
