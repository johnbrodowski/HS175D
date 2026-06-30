package com.hy.syma.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.hy.hs_fly2.R;
import com.hy.syma.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class VideoTutorialLayout extends LinearLayout implements MediaPlayer.OnCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f6630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f6631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f6632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public VideoView f6633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f6634e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f6635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f6636g;

    public VideoTutorialLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6634e = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ImageViewWithText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(5, -1);
        int dimension2 = (int) typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.group_video_tutorial, this);
        this.f6633d = (VideoView) findViewById(R.id.video_view);
        this.f6630a = (ImageView) findViewById(R.id.title_img);
        this.f6631b = (ImageView) findViewById(R.id.play_img);
        this.f6632c = (TextView) findViewById(R.id.title_tv);
        if (resourceId != -1) {
            this.f6630a.setImageResource(resourceId);
        }
        this.f6632c.setText(resourceId2);
        this.f6632c.setPadding(dimension2, dimension2, dimension2, dimension2);
        this.f6630a.setPadding(dimension, dimension, dimension, dimension);
    }

    public Drawable getDrawable() {
        return this.f6636g;
    }

    public ImageView getImageView() {
        return this.f6630a;
    }

    @Override // android.widget.LinearLayout
    public int getOrientation() {
        return super.getOrientation();
    }

    public Uri getUri() {
        return this.f6635f;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
    }

    public void setDrawable(Drawable drawable) {
        this.f6636g = drawable;
    }

    public void setImageView(int i7) {
        this.f6630a.setImageResource(i7);
    }

    public void setText(int i7) {
        this.f6632c.setText(i7);
    }

    public void setTextColor(int i7) {
        this.f6632c.setTextColor(i7);
    }

    public void setUri(Uri uri) {
        this.f6635f = uri;
    }

    public void setYellowImgVisible(int i7) {
        if (i7 == 0) {
            this.f6631b.setVisibility(0);
        } else if (i7 == 4) {
            this.f6631b.setVisibility(4);
        } else {
            if (i7 != 8) {
                return;
            }
            this.f6631b.setVisibility(8);
        }
    }

    public void setText(CharSequence charSequence) {
        this.f6632c.setText(charSequence);
    }
}
