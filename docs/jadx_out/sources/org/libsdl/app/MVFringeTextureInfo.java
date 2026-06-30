package org.libsdl.app;

import com.hy.syma.model.h;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class MVFringeTextureInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f9966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9967b;
    private float baseAlpha;
    private String bitmapPath;
    private float brightness;
    private float contrast;
    private float[] filterOtherParam;
    private FringeLevel fringeLevel;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f9968g;
    private float[] highLights;
    private float[] midtones;
    private MVFringeScaleInfo[] mvFringeScaleInfos;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f9969r;
    private int scaleInfoLength;
    private float[] showdows;
    private h[] mvBuoyInfos = null;
    private int filterIndex = 1;

    public enum FringeLevel {
        ZERO,
        ONE,
        TWO,
        THREE,
        FOUR,
        FIVE,
        SIX,
        SEVEN,
        EIGHT
    }

    public MVFringeTextureInfo() {
        FringeLevel fringeLevel = FringeLevel.FOUR;
        this.fringeLevel = fringeLevel;
        setLevel(fringeLevel);
        this.scaleInfoLength = 0;
        this.mvFringeScaleInfos = new MVFringeScaleInfo[12];
        this.filterOtherParam = new float[10];
        this.baseAlpha = 1.0f;
        for (int i7 = 0; i7 < 10; i7++) {
            this.mvFringeScaleInfos[i7] = new MVFringeScaleInfo();
        }
    }

    public boolean addLevel() {
        if (this.fringeLevel.ordinal() == FringeLevel.values().length - 1) {
            return false;
        }
        FringeLevel fringeLevel = FringeLevel.values()[this.fringeLevel.ordinal() + 1];
        this.fringeLevel = fringeLevel;
        setLevel(fringeLevel);
        return true;
    }

    public void copyLevel(MVFringeTextureInfo mVFringeTextureInfo) {
        this.showdows = (float[]) mVFringeTextureInfo.getShowdows().clone();
        this.midtones = (float[]) mVFringeTextureInfo.getShowdows().clone();
        this.highLights = (float[]) mVFringeTextureInfo.getShowdows().clone();
        this.contrast = mVFringeTextureInfo.getContrast();
        this.brightness = mVFringeTextureInfo.getBrightness();
        this.fringeLevel = mVFringeTextureInfo.getFringeLevel();
    }

    public float getA() {
        return this.f9966a;
    }

    public float getB() {
        return this.f9967b;
    }

    public float getBaseAlpha() {
        return this.baseAlpha;
    }

    public float getBrightness() {
        return this.brightness;
    }

    public float getContrast() {
        return this.contrast;
    }

    public int getFilterIndex() {
        return this.filterIndex;
    }

    public float[] getFilterOtherParam() {
        return this.filterOtherParam;
    }

    public FringeLevel getFringeLevel() {
        return this.fringeLevel;
    }

    public float getG() {
        return this.f9968g;
    }

    public float[] getHighLights() {
        return this.highLights;
    }

    public float[] getMVFringeScaleInfoToFloats() {
        float[] fArr = new float[this.mvFringeScaleInfos.length * 10];
        int i7 = 0;
        for (int i8 = 0; i8 < this.scaleInfoLength; i8++) {
            fArr[i7] = this.mvFringeScaleInfos[i8].getAlpha();
            fArr[i7 + 1] = this.mvFringeScaleInfos[i8].getScale();
            fArr[i7 + 2] = this.mvFringeScaleInfos[i8].getMoveX();
            fArr[i7 + 3] = this.mvFringeScaleInfos[i8].getMoveY();
            fArr[i7 + 4] = this.mvFringeScaleInfos[i8].getxLimitStart();
            fArr[i7 + 5] = this.mvFringeScaleInfos[i8].getxLimitEnd();
            fArr[i7 + 6] = this.mvFringeScaleInfos[i8].getyLimitStart();
            fArr[i7 + 7] = this.mvFringeScaleInfos[i8].getyLimitEnd();
            fArr[i7 + 8] = this.mvFringeScaleInfos[i8].getAngle();
            fArr[i7 + 9] = this.mvFringeScaleInfos[i8].getMultiple();
            fArr[i7 + 10] = this.mvFringeScaleInfos[i8].getRotateX();
            fArr[i7 + 11] = this.mvFringeScaleInfos[i8].getRotateY();
            i7 += 12;
        }
        return fArr;
    }

    public float[] getMidtones() {
        return this.midtones;
    }

    public h[] getMvBuoyInfos() {
        return this.mvBuoyInfos;
    }

    public MVFringeScaleInfo[] getMvFringeScaleInfos() {
        return this.mvFringeScaleInfos;
    }

    public float getR() {
        return this.f9969r;
    }

    public int getScaleInfoLength() {
        return this.scaleInfoLength;
    }

    public float[] getShowdows() {
        return this.showdows;
    }

    public boolean oddLevel() {
        if (this.fringeLevel == FringeLevel.ZERO) {
            return false;
        }
        FringeLevel fringeLevel = FringeLevel.values()[this.fringeLevel.ordinal() - 1];
        this.fringeLevel = fringeLevel;
        setLevel(fringeLevel);
        return true;
    }

    public void setA(float f7) {
        this.f9966a = f7;
    }

    public void setB(float f7) {
        this.f9967b = f7;
    }

    public void setBaseAlpha(float f7) {
        this.baseAlpha = f7;
    }

    public void setBrightness(float f7) {
        this.brightness = f7;
    }

    public void setContrast(float f7) {
        this.contrast = f7;
    }

    public void setFilterIndex(int i7) {
        this.filterIndex = i7;
    }

    public void setFilterOtherParam(float[] fArr) {
        this.filterOtherParam = fArr;
    }

    public void setG(float f7) {
        this.f9968g = f7;
    }

    public void setHighLights(float[] fArr) {
        this.highLights = fArr;
    }

    public void setLevel(FringeLevel fringeLevel) {
        switch (fringeLevel) {
            case ZERO:
                this.brightness = 0.13f;
                this.contrast = 1.25f;
                this.showdows = new float[]{0.2f, 0.0f, 0.4f};
                this.midtones = new float[]{0.0f, 0.0f, 0.2f};
                this.highLights = new float[]{0.0f, 0.0f, 0.0f};
                break;
            case ONE:
                this.brightness = 0.13f;
                this.contrast = 1.25f;
                this.showdows = new float[]{0.0f, 0.0f, 0.0f};
                this.midtones = new float[]{0.5f, 0.0f, 0.4f};
                this.highLights = new float[]{0.3f, 0.2f, 0.3f};
                break;
            case TWO:
                this.brightness = 0.076f;
                this.contrast = 1.24f;
                this.showdows = new float[]{0.4f, 0.0f, 0.4f};
                this.midtones = new float[]{0.0f, 0.08f, 0.0f};
                this.highLights = new float[]{0.15f, 0.0f, 0.4f};
                break;
            case THREE:
                this.brightness = 0.1f;
                this.contrast = 1.2f;
                this.showdows = new float[]{0.2f, 0.0f, 0.0f};
                this.midtones = new float[]{0.0f, 0.2f, 0.5f};
                this.highLights = new float[]{0.5f, 0.0f, 0.6f};
                break;
            case FOUR:
                this.brightness = 0.13f;
                this.contrast = 1.25f;
                this.showdows = new float[]{0.0f, 0.0f, 0.0f};
                this.midtones = new float[]{0.0f, 0.0f, 0.0f};
                this.highLights = new float[]{0.4f, 0.0f, 0.2f};
                break;
            case FIVE:
                this.brightness = 0.2f;
                this.contrast = 0.7f;
                this.showdows = new float[]{-0.12f, -0.06f, 0.4f};
                this.midtones = new float[]{0.0f, -0.26f, 0.06f};
                this.highLights = new float[]{0.24f, 0.0f, -0.08f};
                break;
            case SIX:
                this.brightness = 0.13f;
                this.contrast = 1.25f;
                this.showdows = new float[]{0.0f, 0.0f, 0.5f};
                this.midtones = new float[]{0.0f, 0.0f, 0.5f};
                this.highLights = new float[]{0.0f, 0.0f, 0.0f};
                break;
            case SEVEN:
                this.brightness = 0.083f;
                this.contrast = 1.25f;
                this.showdows = new float[]{0.0f, 0.3f, 0.3f};
                this.midtones = new float[]{0.0f, 0.0f, 0.3f};
                this.highLights = new float[]{0.3f, 0.1f, 0.0f};
                break;
            case EIGHT:
                this.brightness = 0.167f;
                this.contrast = 1.3f;
                this.showdows = new float[]{0.3f, -0.4f, 0.3f};
                this.midtones = new float[]{0.0f, 0.0f, -0.12f};
                this.highLights = new float[]{0.3f, 0.0f, -0.08f};
                break;
            default:
                this.brightness = 0.0f;
                this.contrast = 1.0f;
                this.showdows = new float[]{0.0f, 0.0f, 0.0f};
                this.midtones = new float[]{0.0f, 0.0f, 0.0f};
                this.highLights = new float[]{0.0f, 0.0f, 0.0f};
                break;
        }
    }

    public void setMidtones(float[] fArr) {
        this.midtones = fArr;
    }

    public void setMvBuoyInfos(h[] hVarArr) {
        this.mvBuoyInfos = hVarArr;
    }

    public void setMvFringeScaleInfos(MVFringeScaleInfo[] mVFringeScaleInfoArr) {
        this.mvFringeScaleInfos = mVFringeScaleInfoArr;
    }

    public void setR(float f7) {
        this.f9969r = f7;
    }

    public void setRGBA(float f7, float f8, float f9, float f10) {
        this.f9969r = f7;
        this.f9968g = f8;
        this.f9967b = f9;
        this.f9966a = f10;
    }

    public void setScaleInfoLength(int i7) {
        this.scaleInfoLength = i7;
    }

    public void setShowdows(float[] fArr) {
        this.showdows = fArr;
    }

    public String toString() {
        return "MVFringeTextureInfo{brightness=" + this.brightness + ", contrast=" + this.contrast + ", showdows=" + Arrays.toString(this.showdows) + ", midtones=" + Arrays.toString(this.midtones) + ", highLights=" + Arrays.toString(this.highLights) + ", scaleInfoLength=" + this.scaleInfoLength + ", mvFringeScaleInfos=" + Arrays.toString(this.mvFringeScaleInfos) + '}';
    }
}
