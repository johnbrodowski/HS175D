package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.widget.ViewDragHelper;

/* JADX INFO: loaded from: classes.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ViewDragHelper f1542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    c f1543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1544c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1546e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1545d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1547f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f1548g = 0.5f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f1549h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float f1550i = 0.5f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ViewDragHelper.Callback f1551j = new a();

    class a extends ViewDragHelper.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1553b = -1;

        a() {
        }

        private boolean a(View view, float f7) {
            if (f7 == 0.0f) {
                return Math.abs(view.getLeft() - this.f1552a) >= Math.round(((float) view.getWidth()) * SwipeDismissBehavior.this.f1548g);
            }
            boolean z7 = ViewCompat.getLayoutDirection(view) == 1;
            int i7 = SwipeDismissBehavior.this.f1547f;
            if (i7 == 2) {
                return true;
            }
            if (i7 == 0) {
                if (z7) {
                    if (f7 >= 0.0f) {
                        return false;
                    }
                } else if (f7 <= 0.0f) {
                    return false;
                }
                return true;
            }
            if (i7 != 1) {
                return false;
            }
            if (z7) {
                if (f7 <= 0.0f) {
                    return false;
                }
            } else if (f7 >= 0.0f) {
                return false;
            }
            return true;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i7, int i8) {
            int width;
            int width2;
            int width3;
            boolean z7 = ViewCompat.getLayoutDirection(view) == 1;
            int i9 = SwipeDismissBehavior.this.f1547f;
            if (i9 == 0) {
                if (z7) {
                    width = this.f1552a - view.getWidth();
                    width2 = this.f1552a;
                } else {
                    width = this.f1552a;
                    width3 = view.getWidth();
                    width2 = width3 + width;
                }
            } else if (i9 != 1) {
                width = this.f1552a - view.getWidth();
                width2 = view.getWidth() + this.f1552a;
            } else if (z7) {
                width = this.f1552a;
                width3 = view.getWidth();
                width2 = width3 + width;
            } else {
                width = this.f1552a - view.getWidth();
                width2 = this.f1552a;
            }
            return SwipeDismissBehavior.c(width, i7, width2);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i7, int i8) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return view.getWidth();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewCaptured(View view, int i7) {
            this.f1553b = i7;
            this.f1552a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i7) {
            c cVar = SwipeDismissBehavior.this.f1543b;
            if (cVar != null) {
                cVar.b(i7);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewPositionChanged(View view, int i7, int i8, int i9, int i10) {
            float width = this.f1552a + (view.getWidth() * SwipeDismissBehavior.this.f1549h);
            float width2 = this.f1552a + (view.getWidth() * SwipeDismissBehavior.this.f1550i);
            float f7 = i7;
            if (f7 <= width) {
                view.setAlpha(1.0f);
            } else if (f7 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(SwipeDismissBehavior.b(0.0f, 1.0f - SwipeDismissBehavior.e(width, width2, f7), 1.0f));
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f7, float f8) {
            int i7;
            boolean z7;
            c cVar;
            this.f1553b = -1;
            int width = view.getWidth();
            if (a(view, f7)) {
                int left = view.getLeft();
                int i8 = this.f1552a;
                i7 = left < i8 ? i8 - width : i8 + width;
                z7 = true;
            } else {
                i7 = this.f1552a;
                z7 = false;
            }
            if (SwipeDismissBehavior.this.f1542a.settleCapturedViewAt(i7, view.getTop())) {
                ViewCompat.postOnAnimation(view, new d(view, z7));
            } else {
                if (!z7 || (cVar = SwipeDismissBehavior.this.f1543b) == null) {
                    return;
                }
                cVar.a(view);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i7) {
            int i8 = this.f1553b;
            return (i8 == -1 || i8 == i7) && SwipeDismissBehavior.this.a(view);
        }
    }

    class b implements AccessibilityViewCommand {
        b() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        public boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            if (!SwipeDismissBehavior.this.a(view)) {
                return false;
            }
            boolean z7 = ViewCompat.getLayoutDirection(view) == 1;
            int i7 = SwipeDismissBehavior.this.f1547f;
            ViewCompat.offsetLeftAndRight(view, (!(i7 == 0 && z7) && (i7 != 1 || z7)) ? view.getWidth() : -view.getWidth());
            view.setAlpha(0.0f);
            c cVar = SwipeDismissBehavior.this.f1543b;
            if (cVar != null) {
                cVar.a(view);
            }
            return true;
        }
    }

    public interface c {
        void a(View view);

        void b(int i7);
    }

    private class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f1556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f1557b;

        d(View view, boolean z7) {
            this.f1556a = view;
            this.f1557b = z7;
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar;
            ViewDragHelper viewDragHelper = SwipeDismissBehavior.this.f1542a;
            if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
                ViewCompat.postOnAnimation(this.f1556a, this);
            } else {
                if (!this.f1557b || (cVar = SwipeDismissBehavior.this.f1543b) == null) {
                    return;
                }
                cVar.a(this.f1556a);
            }
        }
    }

    static float b(float f7, float f8, float f9) {
        return Math.min(Math.max(f7, f8), f9);
    }

    static int c(int i7, int i8, int i9) {
        return Math.min(Math.max(i7, i8), i9);
    }

    private void d(ViewGroup viewGroup) {
        if (this.f1542a == null) {
            this.f1542a = this.f1546e ? ViewDragHelper.create(viewGroup, this.f1545d, this.f1551j) : ViewDragHelper.create(viewGroup, this.f1551j);
        }
    }

    static float e(float f7, float f8, float f9) {
        return (f9 - f7) / (f8 - f7);
    }

    private void j(View view) {
        ViewCompat.removeAccessibilityAction(view, 1048576);
        if (a(view)) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, null, new b());
        }
    }

    public boolean a(View view) {
        return true;
    }

    public void f(float f7) {
        this.f1550i = b(0.0f, f7, 1.0f);
    }

    public void g(c cVar) {
        this.f1543b = cVar;
    }

    public void h(float f7) {
        this.f1549h = b(0.0f, f7, 1.0f);
    }

    public void i(int i7) {
        this.f1547f = i7;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zIsPointInChildBounds = this.f1544c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zIsPointInChildBounds = coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f1544c = zIsPointInChildBounds;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1544c = false;
        }
        if (!zIsPointInChildBounds) {
            return false;
        }
        d(coordinatorLayout);
        return this.f1542a.shouldInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
        boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, view, i7);
        if (ViewCompat.getImportantForAccessibility(view) == 0) {
            ViewCompat.setImportantForAccessibility(view, 1);
            j(view);
        }
        return zOnLayoutChild;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper = this.f1542a;
        if (viewDragHelper == null) {
            return false;
        }
        viewDragHelper.processTouchEvent(motionEvent);
        return true;
    }
}
