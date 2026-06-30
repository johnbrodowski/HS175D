package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface a {
    View a(int i7);

    int b(View view, int i7, int i8);

    int c(int i7, int i8, int i9);

    void d(View view, int i7, int i8, b bVar);

    void e(b bVar);

    View f(int i7);

    int g(int i7, int i8, int i9);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void h(int i7, View view);

    boolean i();

    int j(View view);

    void setFlexLines(List list);
}
