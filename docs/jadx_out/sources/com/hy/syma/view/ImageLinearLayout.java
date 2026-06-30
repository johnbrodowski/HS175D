package com.hy.syma.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.hy.hs_fly2.R;
import com.hy.syma.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class ImageLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f6337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f6338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f6339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f6340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f6341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f6342f;

    public ImageLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6342f = "ImageLinearLayout";
        this.f6341e = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ImageViewWithText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(4, -1);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(9, 0.0f);
        int integer = typedArrayObtainStyledAttributes.getInteger(10, 8);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(5, -1);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(8, 0);
        int dimension3 = (int) typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        int integer3 = typedArrayObtainStyledAttributes.getInteger(2, 0);
        int integer4 = typedArrayObtainStyledAttributes.getInteger(3, 0);
        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(6, -1);
        typedArrayObtainStyledAttributes.recycle();
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.group_text_image, this);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.group_layout);
        this.f6337a = linearLayout;
        linearLayout.setOrientation(integer3 == 1 ? 1 : 0);
        this.f6338b = (ImageView) findViewById(R.id.mode_img);
        this.f6339c = (ImageView) findViewById(R.id.yellow_img);
        this.f6340d = (TextView) findViewById(R.id.title_tv);
        this.f6338b.setImageResource(resourceId);
        this.f6340d.setText(resourceId3);
        Log.d("ImageLinearLayout", "textSizeId:" + integer2 + " / " + this.f6340d.getTextSize());
        if (integer2 > 0) {
            this.f6340d.setTextSize(2, integer2);
        }
        if (resourceId2 > 0) {
            this.f6340d.setTextColor(getResources().getColorStateList(resourceId2));
        }
        if (resourceId4 != -1) {
            this.f6340d.setHint(resourceId4);
        }
        this.f6340d.setPadding(dimension3, dimension3, dimension3, dimension3);
        this.f6338b.setPadding(dimension, dimension, dimension, dimension);
        ImageView imageView = this.f6339c;
        if (imageView != null) {
            imageView.setPadding(dimension2, dimension2, dimension2, dimension2);
            setYellowImgVisible(integer);
        }
        this.f6338b.setSelected(integer4 == 1);
        this.f6340d.setSelected(integer4 == 1);
    }

    public ImageView getImageView() {
        return this.f6338b;
    }

    @Override // android.widget.LinearLayout
    public int getOrientation() {
        return super.getOrientation();
    }

    public void setImageView(int i7) {
        this.f6338b.setImageResource(i7);
    }

    public void setText(int i7) {
        this.f6340d.setText(i7);
    }

    public void setTextColor(int i7) {
        this.f6340d.setTextColor(i7);
    }

    public void setYellowImgVisible(int i7) {
        if (i7 == 0) {
            this.f6339c.setVisibility(0);
        } else if (i7 == 4) {
            this.f6339c.setVisibility(4);
        } else {
            if (i7 != 8) {
                return;
            }
            this.f6339c.setVisibility(8);
        }
    }

    public void setText(CharSequence charSequence) {
        this.f6340d.setText(charSequence);
    }
}
