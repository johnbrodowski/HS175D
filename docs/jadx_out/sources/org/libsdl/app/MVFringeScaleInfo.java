package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class MVFringeScaleInfo {
    private float alpha;
    private float angle;
    private float moveX;
    private float moveY;
    private float multiple;
    private float rotateX;
    private float rotateY;
    private float scale;
    private float xLimitEnd;
    private float xLimitStart;
    private float yLimitEnd;
    private float yLimitStart;

    public MVFringeScaleInfo() {
        this.multiple = 1.0f;
        this.rotateX = 0.0f;
        this.rotateY = 0.0f;
    }

    public float getAlpha() {
        return this.alpha;
    }

    public float getAngle() {
        return this.angle;
    }

    public float getMoveX() {
        return this.moveX;
    }

    public float getMoveY() {
        return this.moveY;
    }

    public float getMultiple() {
        return this.multiple;
    }

    public float getRotateX() {
        return this.rotateX;
    }

    public float getRotateY() {
        return this.rotateY;
    }

    public float getScale() {
        return this.scale;
    }

    public float getxLimitEnd() {
        return this.xLimitEnd;
    }

    public float getxLimitStart() {
        return this.xLimitStart;
    }

    public float getyLimitEnd() {
        return this.yLimitEnd;
    }

    public float getyLimitStart() {
        return this.yLimitStart;
    }

    public void setAlpha(float f7) {
        this.alpha = f7;
    }

    public void setAngle(float f7) {
        this.angle = f7;
    }

    public void setMoveX(float f7) {
        this.moveX = f7;
    }

    public void setMoveY(float f7) {
        this.moveY = f7;
    }

    public void setMultiple(float f7) {
        this.multiple = f7;
    }

    public void setRotateX(float f7) {
        this.rotateX = f7;
    }

    public void setRotateY(float f7) {
        this.rotateY = f7;
    }

    public void setScale(float f7) {
        this.scale = f7;
    }

    public void setxLimitEnd(float f7) {
        this.xLimitEnd = f7;
    }

    public void setxLimitStart(float f7) {
        this.xLimitStart = f7;
    }

    public void setyLimitEnd(float f7) {
        this.yLimitEnd = f7;
    }

    public void setyLimitStart(float f7) {
        this.yLimitStart = f7;
    }

    public float[] toFloats() {
        float[] fArr = new float[8];
        for (int i7 = 0; i7 < 8; i7++) {
            fArr[0] = this.alpha;
            fArr[1] = this.scale;
            fArr[2] = this.moveX;
            fArr[3] = this.moveY;
            fArr[4] = this.xLimitStart;
            fArr[5] = this.xLimitEnd;
            fArr[6] = this.yLimitStart;
            fArr[7] = this.yLimitEnd;
        }
        return fArr;
    }

    public String toString() {
        return "MVFringeScaleInfo{alpha=" + this.alpha + ", scale=" + this.scale + ", moveX=" + this.moveX + ", moveY=" + this.moveY + ", xLimitStart=" + this.xLimitStart + ", xLimitEnd=" + this.xLimitEnd + ", yLimitStart=" + this.yLimitStart + ", yLimitEnd=" + this.yLimitEnd + ", angle=" + this.angle + ", multiple=" + this.multiple + '}';
    }

    public MVFringeScaleInfo(float f7) {
        this.multiple = 1.0f;
        this.rotateX = 0.0f;
        this.rotateY = 0.0f;
        this.alpha = f7;
        this.scale = 1.0f;
        this.moveX = 0.0f;
        this.moveY = 0.0f;
        this.xLimitStart = 0.0f;
        this.xLimitEnd = 1.0f;
        this.yLimitStart = 0.0f;
        this.yLimitEnd = 1.0f;
    }

    public MVFringeScaleInfo(float f7, float f8) {
        this.multiple = 1.0f;
        this.rotateX = 0.0f;
        this.rotateY = 0.0f;
        this.alpha = f7;
        this.scale = f8;
        this.moveX = 0.0f;
        this.moveY = 0.0f;
        this.xLimitStart = 0.0f;
        this.xLimitEnd = 1.0f;
        this.yLimitStart = 0.0f;
        this.yLimitEnd = 1.0f;
    }

    public MVFringeScaleInfo(float f7, float f8, float f9, float f10) {
        this.multiple = 1.0f;
        this.rotateX = 0.0f;
        this.rotateY = 0.0f;
        this.alpha = f7;
        this.scale = f8;
        this.moveX = f9;
        this.moveY = f10;
        this.xLimitStart = 0.0f;
        this.xLimitEnd = 1.0f;
        this.yLimitStart = 0.0f;
        this.yLimitEnd = 1.0f;
    }
}
