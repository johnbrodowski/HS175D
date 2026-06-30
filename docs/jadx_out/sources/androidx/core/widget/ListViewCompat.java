package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class ListViewCompat {
    private ListViewCompat() {
    }

    public static boolean canScrollList(@NonNull ListView listView, int i7) {
        return listView.canScrollList(i7);
    }

    public static void scrollListBy(@NonNull ListView listView, int i7) {
        listView.scrollListBy(i7);
    }
}
