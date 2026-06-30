package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.annotation.BoolRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.q;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f1689k = "MaterialButtonToggleGroup";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f1690l = R$style.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f1691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f1692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f1693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f1694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Comparator f1695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer[] f1696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1700j;

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    class b extends AccessibilityDelegateCompat {
        b() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, MaterialButtonToggleGroup.this.n(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    private class c implements MaterialButton.a {
        private c() {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public void a(MaterialButton materialButton, boolean z7) {
            if (MaterialButtonToggleGroup.this.f1697g) {
                return;
            }
            if (MaterialButtonToggleGroup.this.f1698h) {
                MaterialButtonToggleGroup.this.f1700j = z7 ? materialButton.getId() : -1;
            }
            if (MaterialButtonToggleGroup.this.u(materialButton.getId(), z7)) {
                MaterialButtonToggleGroup.this.l(materialButton.getId(), materialButton.isChecked());
            }
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ c(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    private static class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final v2.c f1704e = new v2.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        v2.c f1705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        v2.c f1706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v2.c f1707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        v2.c f1708d;

        d(v2.c cVar, v2.c cVar2, v2.c cVar3, v2.c cVar4) {
            this.f1705a = cVar;
            this.f1706b = cVar3;
            this.f1707c = cVar4;
            this.f1708d = cVar2;
        }

        public static d a(d dVar) {
            v2.c cVar = f1704e;
            return new d(cVar, dVar.f1708d, cVar, dVar.f1707c);
        }

        public static d b(d dVar, View view) {
            return q.h(view) ? c(dVar) : d(dVar);
        }

        public static d c(d dVar) {
            v2.c cVar = dVar.f1705a;
            v2.c cVar2 = dVar.f1708d;
            v2.c cVar3 = f1704e;
            return new d(cVar, cVar2, cVar3, cVar3);
        }

        public static d d(d dVar) {
            v2.c cVar = f1704e;
            return new d(cVar, cVar, dVar.f1706b, dVar.f1707c);
        }

        public static d e(d dVar, View view) {
            return q.h(view) ? d(dVar) : c(dVar);
        }

        public static d f(d dVar) {
            v2.c cVar = dVar.f1705a;
            v2.c cVar2 = f1704e;
            return new d(cVar, cVar2, dVar.f1706b, cVar2);
        }
    }

    public interface e {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i7, boolean z7);
    }

    private class f implements MaterialButton.b {
        private f() {
        }

        @Override // com.google.android.material.button.MaterialButton.b
        public void a(MaterialButton materialButton, boolean z7) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        /* synthetic */ f(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context) {
        this(context, null);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            if (p(i7)) {
                return i7;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (p(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i7 = 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            if ((getChildAt(i8) instanceof MaterialButton) && p(i8)) {
                i7++;
            }
        }
        return i7;
    }

    private void h() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i7 = firstVisibleChildIndex + 1; i7 < getChildCount(); i7++) {
            MaterialButton materialButtonM = m(i7);
            int iMin = Math.min(materialButtonM.getStrokeWidth(), m(i7 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsI = i(materialButtonM);
            if (getOrientation() == 0) {
                MarginLayoutParamsCompat.setMarginEnd(layoutParamsI, 0);
                MarginLayoutParamsCompat.setMarginStart(layoutParamsI, -iMin);
                layoutParamsI.topMargin = 0;
            } else {
                layoutParamsI.bottomMargin = 0;
                layoutParamsI.topMargin = -iMin;
                MarginLayoutParamsCompat.setMarginStart(layoutParamsI, 0);
            }
            materialButtonM.setLayoutParams(layoutParamsI);
        }
        r(firstVisibleChildIndex);
    }

    private LinearLayout.LayoutParams i(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void j(int i7, boolean z7) {
        MaterialButton materialButton = (MaterialButton) findViewById(i7);
        if (materialButton != null) {
            materialButton.setChecked(z7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(int i7, boolean z7) {
        Iterator it = this.f1694d.iterator();
        while (it.hasNext()) {
            ((e) it.next()).a(this, i7, z7);
        }
    }

    private MaterialButton m(int i7) {
        return (MaterialButton) getChildAt(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            if (getChildAt(i8) == view) {
                return i7;
            }
            if ((getChildAt(i8) instanceof MaterialButton) && p(i8)) {
                i7++;
            }
        }
        return -1;
    }

    private d o(int i7, int i8, int i9) {
        d dVar = (d) this.f1691a.get(i7);
        if (i8 == i9) {
            return dVar;
        }
        boolean z7 = getOrientation() == 0;
        if (i7 == i8) {
            return z7 ? d.e(dVar, this) : d.f(dVar);
        }
        if (i7 == i9) {
            return z7 ? d.b(dVar, this) : d.a(dVar);
        }
        return null;
    }

    private boolean p(int i7) {
        return getChildAt(i7).getVisibility() != 8;
    }

    private void r(int i7) {
        if (getChildCount() == 0 || i7 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m(i7).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            MarginLayoutParamsCompat.setMarginEnd(layoutParams, 0);
            MarginLayoutParamsCompat.setMarginStart(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void s(int i7, boolean z7) {
        View viewFindViewById = findViewById(i7);
        if (viewFindViewById instanceof MaterialButton) {
            this.f1697g = true;
            ((MaterialButton) viewFindViewById).setChecked(z7);
            this.f1697g = false;
        }
    }

    private void setCheckedId(int i7) {
        this.f1700j = i7;
        l(i7, true);
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(ViewCompat.generateViewId());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.a(this.f1692b);
        materialButton.setOnPressedChangeListenerInternal(this.f1693c);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private static void t(m.b bVar, d dVar) {
        if (dVar == null) {
            bVar.o(0.0f);
        } else {
            bVar.F(dVar.f1705a).w(dVar.f1708d).J(dVar.f1706b).A(dVar.f1707c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean u(int i7, boolean z7) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f1699i && checkedButtonIds.isEmpty()) {
            s(i7, true);
            this.f1700j = i7;
            return false;
        }
        if (z7 && this.f1698h) {
            checkedButtonIds.remove(Integer.valueOf(i7));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                s(iIntValue, false);
                l(iIntValue, false);
            }
        }
        return true;
    }

    private void v() {
        TreeMap treeMap = new TreeMap(this.f1695e);
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            treeMap.put(m(i7), Integer.valueOf(i7));
        }
        this.f1696f = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(f1689k, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i7, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            u(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        m shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f1691a.add(new d(shapeAppearanceModel.r(), shapeAppearanceModel.j(), shapeAppearanceModel.t(), shapeAppearanceModel.l()));
        ViewCompat.setAccessibilityDelegate(materialButton, new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        v();
        super.dispatchDraw(canvas);
    }

    public void g(e eVar) {
        this.f1694d.add(eVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    @NonNull
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    @IdRes
    public int getCheckedButtonId() {
        if (this.f1698h) {
            return this.f1700j;
        }
        return -1;
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            MaterialButton materialButtonM = m(i7);
            if (materialButtonM.isChecked()) {
                arrayList.add(Integer.valueOf(materialButtonM.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i7, int i8) {
        Integer[] numArr = this.f1696f;
        if (numArr != null && i8 < numArr.length) {
            return numArr[i8].intValue();
        }
        Log.w(f1689k, "Child order wasn't updated");
        return i8;
    }

    public void k() {
        this.f1697g = true;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            MaterialButton materialButtonM = m(i7);
            materialButtonM.setChecked(false);
            l(materialButtonM.getId(), false);
        }
        this.f1697g = false;
        setCheckedId(-1);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i7 = this.f1700j;
        if (i7 != -1) {
            j(i7, true);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getVisibleButtonCount(), false, q() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        w();
        h();
        super.onMeasure(i7, i8);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.h(this.f1692b);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f1691a.remove(iIndexOfChild);
        }
        w();
        h();
    }

    public boolean q() {
        return this.f1698h;
    }

    public void setSelectionRequired(boolean z7) {
        this.f1699i = z7;
    }

    public void setSingleSelection(boolean z7) {
        if (this.f1698h != z7) {
            this.f1698h = z7;
            k();
        }
    }

    void w() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i7 = 0; i7 < childCount; i7++) {
            MaterialButton materialButtonM = m(i7);
            if (materialButtonM.getVisibility() != 8) {
                m.b bVarV = materialButtonM.getShapeAppearanceModel().v();
                t(bVarV, o(i7, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonM.setShapeAppearanceModel(bVarV.m());
            }
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialButtonToggleGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = f1690l;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        this.f1691a = new ArrayList();
        a aVar = null;
        this.f1692b = new c(this, aVar);
        this.f1693c = new f(this, aVar);
        this.f1694d = new LinkedHashSet();
        this.f1695e = new a();
        this.f1697g = false;
        TypedArray typedArrayH = com.google.android.material.internal.m.h(getContext(), attributeSet, R$styleable.MaterialButtonToggleGroup, i7, i8, new int[0]);
        setSingleSelection(typedArrayH.getBoolean(R$styleable.MaterialButtonToggleGroup_singleSelection, false));
        this.f1700j = typedArrayH.getResourceId(R$styleable.MaterialButtonToggleGroup_checkedButton, -1);
        this.f1699i = typedArrayH.getBoolean(R$styleable.MaterialButtonToggleGroup_selectionRequired, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayH.recycle();
        ViewCompat.setImportantForAccessibility(this, 1);
    }

    public void setSingleSelection(@BoolRes int i7) {
        setSingleSelection(getResources().getBoolean(i7));
    }
}
