package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class ViewParentCompat {
    private static final String TAG = "ViewParentCompat";
    private static int[] sTempNestedScrollConsumed;

    private ViewParentCompat() {
    }

    private static int[] getTempNestedScrollConsumed() {
        int[] iArr = sTempNestedScrollConsumed;
        if (iArr == null) {
            sTempNestedScrollConsumed = new int[2];
        } else {
            iArr[0] = 0;
            iArr[1] = 0;
        }
        return sTempNestedScrollConsumed;
    }

    public static void notifySubtreeAccessibilityStateChanged(ViewParent viewParent, View view, View view2, int i7) {
        viewParent.notifySubtreeAccessibilityStateChanged(view, view2, i7);
    }

    public static boolean onNestedFling(ViewParent viewParent, View view, float f7, float f8, boolean z7) {
        try {
            return viewParent.onNestedFling(view, f7, f8, z7);
        } catch (AbstractMethodError e8) {
            Log.e(TAG, "ViewParent " + viewParent + " does not implement interface method onNestedFling", e8);
            return false;
        }
    }

    public static boolean onNestedPreFling(ViewParent viewParent, View view, float f7, float f8) {
        try {
            return viewParent.onNestedPreFling(view, f7, f8);
        } catch (AbstractMethodError e8) {
            Log.e(TAG, "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e8);
            return false;
        }
    }

    public static void onNestedPreScroll(ViewParent viewParent, View view, int i7, int i8, int[] iArr) {
        onNestedPreScroll(viewParent, view, i7, i8, iArr, 0);
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int i7, int i8, int i9, int i10) {
        onNestedScroll(viewParent, view, i7, i8, i9, i10, 0, getTempNestedScrollConsumed());
    }

    public static void onNestedScrollAccepted(ViewParent viewParent, View view, View view2, int i7) {
        onNestedScrollAccepted(viewParent, view, view2, i7, 0);
    }

    public static boolean onStartNestedScroll(ViewParent viewParent, View view, View view2, int i7) {
        return onStartNestedScroll(viewParent, view, view2, i7, 0);
    }

    public static void onStopNestedScroll(ViewParent viewParent, View view) {
        onStopNestedScroll(viewParent, view, 0);
    }

    @Deprecated
    public static boolean requestSendAccessibilityEvent(ViewParent viewParent, View view, AccessibilityEvent accessibilityEvent) {
        return viewParent.requestSendAccessibilityEvent(view, accessibilityEvent);
    }

    public static void onNestedPreScroll(ViewParent viewParent, View view, int i7, int i8, int[] iArr, int i9) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).onNestedPreScroll(view, i7, i8, iArr, i9);
            return;
        }
        if (i9 == 0) {
            try {
                viewParent.onNestedPreScroll(view, i7, i8, iArr);
            } catch (AbstractMethodError e8) {
                Log.e(TAG, "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e8);
            }
        }
    }

    public static void onNestedScrollAccepted(ViewParent viewParent, View view, View view2, int i7, int i8) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).onNestedScrollAccepted(view, view2, i7, i8);
            return;
        }
        if (i8 == 0) {
            try {
                viewParent.onNestedScrollAccepted(view, view2, i7);
            } catch (AbstractMethodError e8) {
                Log.e(TAG, "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e8);
            }
        }
    }

    public static boolean onStartNestedScroll(ViewParent viewParent, View view, View view2, int i7, int i8) {
        if (viewParent instanceof NestedScrollingParent2) {
            return ((NestedScrollingParent2) viewParent).onStartNestedScroll(view, view2, i7, i8);
        }
        if (i8 != 0) {
            return false;
        }
        try {
            return viewParent.onStartNestedScroll(view, view2, i7);
        } catch (AbstractMethodError e8) {
            Log.e(TAG, "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e8);
            return false;
        }
    }

    public static void onStopNestedScroll(ViewParent viewParent, View view, int i7) {
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).onStopNestedScroll(view, i7);
            return;
        }
        if (i7 == 0) {
            try {
                viewParent.onStopNestedScroll(view);
            } catch (AbstractMethodError e8) {
                Log.e(TAG, "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e8);
            }
        }
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int i7, int i8, int i9, int i10, int i11) {
        onNestedScroll(viewParent, view, i7, i8, i9, i10, i11, getTempNestedScrollConsumed());
    }

    public static void onNestedScroll(ViewParent viewParent, View view, int i7, int i8, int i9, int i10, int i11, @NonNull int[] iArr) {
        if (viewParent instanceof NestedScrollingParent3) {
            ((NestedScrollingParent3) viewParent).onNestedScroll(view, i7, i8, i9, i10, i11, iArr);
            return;
        }
        iArr[0] = iArr[0] + i9;
        iArr[1] = iArr[1] + i10;
        if (viewParent instanceof NestedScrollingParent2) {
            ((NestedScrollingParent2) viewParent).onNestedScroll(view, i7, i8, i9, i10, i11);
            return;
        }
        if (i11 == 0) {
            try {
                viewParent.onNestedScroll(view, i7, i8, i9, i10);
            } catch (AbstractMethodError e8) {
                Log.e(TAG, "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e8);
            }
        }
    }
}
