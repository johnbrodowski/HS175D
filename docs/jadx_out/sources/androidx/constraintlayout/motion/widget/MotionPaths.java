package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionPaths implements Comparable<MotionPaths> {
    static final int CARTESIAN = 2;
    public static final boolean DEBUG = false;
    static final int OFF_HEIGHT = 4;
    static final int OFF_PATH_ROTATE = 5;
    static final int OFF_POSITION = 0;
    static final int OFF_WIDTH = 3;
    static final int OFF_X = 1;
    static final int OFF_Y = 2;
    public static final boolean OLD_WAY = false;
    static final int PERPENDICULAR = 1;
    static final int SCREEN = 3;
    public static final String TAG = "MotionPaths";
    static String[] names = {"position", "x", "y", "width", "height", "pathRotate"};
    LinkedHashMap<String, ConstraintAttribute> attributes;
    float height;
    int mDrawPath;
    Easing mKeyFrameEasing;
    int mMode;
    int mPathMotionArc;
    float mPathRotate;
    float mProgress;
    double[] mTempDelta;
    double[] mTempValue;
    float position;
    float time;
    float width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float f203x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    float f204y;

    public MotionPaths() {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = Key.UNSET;
        this.attributes = new LinkedHashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
    }

    private boolean diff(float f7, float f8) {
        return (Float.isNaN(f7) || Float.isNaN(f8)) ? Float.isNaN(f7) != Float.isNaN(f8) : Math.abs(f7 - f8) > 1.0E-6f;
    }

    private static final float xRotate(float f7, float f8, float f9, float f10, float f11, float f12) {
        return (((f11 - f9) * f8) - ((f12 - f10) * f7)) + f9;
    }

    private static final float yRotate(float f7, float f8, float f9, float f10, float f11, float f12) {
        return ((f11 - f9) * f7) + ((f12 - f10) * f8) + f10;
    }

    public void applyParameters(ConstraintSet.Constraint constraint) {
        this.mKeyFrameEasing = Easing.getInterpolator(constraint.motion.mTransitionEasing);
        ConstraintSet.Motion motion = constraint.motion;
        this.mPathMotionArc = motion.mPathMotionArc;
        this.mPathRotate = motion.mPathRotate;
        this.mDrawPath = motion.mDrawPath;
        this.mProgress = constraint.propertySet.mProgress;
        for (String str : constraint.mCustomConstraints.keySet()) {
            ConstraintAttribute constraintAttribute = constraint.mCustomConstraints.get(str);
            if (constraintAttribute.getType() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.attributes.put(str, constraintAttribute);
            }
        }
    }

    void different(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z7) {
        zArr[0] = zArr[0] | diff(this.position, motionPaths.position);
        zArr[1] = zArr[1] | diff(this.f203x, motionPaths.f203x) | z7;
        zArr[2] = z7 | diff(this.f204y, motionPaths.f204y) | zArr[2];
        zArr[3] = zArr[3] | diff(this.width, motionPaths.width);
        zArr[4] = diff(this.height, motionPaths.height) | zArr[4];
    }

    void fillStandard(double[] dArr, int[] iArr) {
        float[] fArr = {this.position, this.f203x, this.f204y, this.width, this.height, this.mPathRotate};
        int i7 = 0;
        for (int i8 : iArr) {
            if (i8 < 6) {
                dArr[i7] = fArr[r2];
                i7++;
            }
        }
    }

    void getBounds(int[] iArr, double[] dArr, float[] fArr, int i7) {
        float f7 = this.width;
        float f8 = this.height;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f9 = (float) dArr[i8];
            int i9 = iArr[i8];
            if (i9 == 3) {
                f7 = f9;
            } else if (i9 == 4) {
                f8 = f9;
            }
        }
        fArr[i7] = f7;
        fArr[i7 + 1] = f8;
    }

    void getCenter(int[] iArr, double[] dArr, float[] fArr, int i7) {
        float f7 = this.f203x;
        float f8 = this.f204y;
        float f9 = this.width;
        float f10 = this.height;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f11 = (float) dArr[i8];
            int i9 = iArr[i8];
            if (i9 == 1) {
                f7 = f11;
            } else if (i9 == 2) {
                f8 = f11;
            } else if (i9 == 3) {
                f9 = f11;
            } else if (i9 == 4) {
                f10 = f11;
            }
        }
        fArr[i7] = f7 + (f9 / 2.0f) + 0.0f;
        fArr[i7 + 1] = f8 + (f10 / 2.0f) + 0.0f;
    }

    int getCustomData(String str, double[] dArr, int i7) {
        ConstraintAttribute constraintAttribute = this.attributes.get(str);
        if (constraintAttribute.noOfInterpValues() == 1) {
            dArr[i7] = constraintAttribute.getValueToInterpolate();
            return 1;
        }
        int iNoOfInterpValues = constraintAttribute.noOfInterpValues();
        constraintAttribute.getValuesToInterpolate(new float[iNoOfInterpValues]);
        int i8 = 0;
        while (i8 < iNoOfInterpValues) {
            dArr[i7] = r1[i8];
            i8++;
            i7++;
        }
        return iNoOfInterpValues;
    }

    int getCustomDataCount(String str) {
        return this.attributes.get(str).noOfInterpValues();
    }

    void getRect(int[] iArr, double[] dArr, float[] fArr, int i7) {
        float f7 = this.f203x;
        float f8 = this.f204y;
        float f9 = this.width;
        float f10 = this.height;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f11 = (float) dArr[i8];
            int i9 = iArr[i8];
            if (i9 == 1) {
                f7 = f11;
            } else if (i9 == 2) {
                f8 = f11;
            } else if (i9 == 3) {
                f9 = f11;
            } else if (i9 == 4) {
                f10 = f11;
            }
        }
        float f12 = f9 + f7;
        float f13 = f10 + f8;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i7] = f7 + 0.0f;
        fArr[i7 + 1] = f8 + 0.0f;
        fArr[i7 + 2] = f12 + 0.0f;
        fArr[i7 + 3] = f8 + 0.0f;
        fArr[i7 + 4] = f12 + 0.0f;
        int i10 = i7 + 6;
        fArr[i7 + 5] = f13 + 0.0f;
        fArr[i10] = f7 + 0.0f;
        fArr[i7 + 7] = f13 + 0.0f;
    }

    boolean hasCustomData(String str) {
        return this.attributes.containsKey(str);
    }

    void initCartesian(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f7 = keyPosition.mFramePosition / 100.0f;
        this.time = f7;
        this.mDrawPath = keyPosition.mDrawPath;
        float f8 = Float.isNaN(keyPosition.mPercentWidth) ? f7 : keyPosition.mPercentWidth;
        float f9 = Float.isNaN(keyPosition.mPercentHeight) ? f7 : keyPosition.mPercentHeight;
        float f10 = motionPaths2.width;
        float f11 = motionPaths.width;
        float f12 = motionPaths2.height;
        float f13 = motionPaths.height;
        this.position = this.time;
        float f14 = motionPaths.f203x;
        float f15 = motionPaths.f204y;
        float f16 = (motionPaths2.f203x + (f10 / 2.0f)) - ((f11 / 2.0f) + f14);
        float f17 = (motionPaths2.f204y + (f12 / 2.0f)) - (f15 + (f13 / 2.0f));
        float f18 = ((f10 - f11) * f8) / 2.0f;
        this.f203x = (int) ((f14 + (f16 * f7)) - f18);
        float f19 = ((f12 - f13) * f9) / 2.0f;
        this.f204y = (int) ((f15 + (f17 * f7)) - f19);
        this.width = (int) (f11 + r9);
        this.height = (int) (f13 + r12);
        float f20 = Float.isNaN(keyPosition.mPercentX) ? f7 : keyPosition.mPercentX;
        float f21 = Float.isNaN(keyPosition.mAltPercentY) ? 0.0f : keyPosition.mAltPercentY;
        if (!Float.isNaN(keyPosition.mPercentY)) {
            f7 = keyPosition.mPercentY;
        }
        float f22 = Float.isNaN(keyPosition.mAltPercentX) ? 0.0f : keyPosition.mAltPercentX;
        this.mMode = 2;
        this.f203x = (int) (((motionPaths.f203x + (f20 * f16)) + (f22 * f17)) - f18);
        this.f204y = (int) (((motionPaths.f204y + (f16 * f21)) + (f17 * f7)) - f19);
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    void initPath(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f7 = keyPosition.mFramePosition / 100.0f;
        this.time = f7;
        this.mDrawPath = keyPosition.mDrawPath;
        float f8 = Float.isNaN(keyPosition.mPercentWidth) ? f7 : keyPosition.mPercentWidth;
        float f9 = Float.isNaN(keyPosition.mPercentHeight) ? f7 : keyPosition.mPercentHeight;
        float f10 = motionPaths2.width - motionPaths.width;
        float f11 = motionPaths2.height - motionPaths.height;
        this.position = this.time;
        if (!Float.isNaN(keyPosition.mPercentX)) {
            f7 = keyPosition.mPercentX;
        }
        float f12 = motionPaths.f203x;
        float f13 = motionPaths.width;
        float f14 = motionPaths.f204y;
        float f15 = motionPaths.height;
        float f16 = (motionPaths2.f203x + (motionPaths2.width / 2.0f)) - ((f13 / 2.0f) + f12);
        float f17 = (motionPaths2.f204y + (motionPaths2.height / 2.0f)) - ((f15 / 2.0f) + f14);
        float f18 = f16 * f7;
        float f19 = (f10 * f8) / 2.0f;
        this.f203x = (int) ((f12 + f18) - f19);
        float f20 = f7 * f17;
        float f21 = (f11 * f9) / 2.0f;
        this.f204y = (int) ((f14 + f20) - f21);
        this.width = (int) (f13 + r7);
        this.height = (int) (f15 + r8);
        float f22 = Float.isNaN(keyPosition.mPercentY) ? 0.0f : keyPosition.mPercentY;
        this.mMode = 1;
        float f23 = (int) ((motionPaths.f203x + f18) - f19);
        float f24 = (int) ((motionPaths.f204y + f20) - f21);
        this.f203x = f23 + ((-f17) * f22);
        this.f204y = f24 + (f16 * f22);
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    void initScreen(int i7, int i8, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f7 = keyPosition.mFramePosition / 100.0f;
        this.time = f7;
        this.mDrawPath = keyPosition.mDrawPath;
        float f8 = Float.isNaN(keyPosition.mPercentWidth) ? f7 : keyPosition.mPercentWidth;
        float f9 = Float.isNaN(keyPosition.mPercentHeight) ? f7 : keyPosition.mPercentHeight;
        float f10 = motionPaths2.width;
        float f11 = motionPaths.width;
        float f12 = motionPaths2.height;
        float f13 = motionPaths.height;
        this.position = this.time;
        float f14 = motionPaths.f203x;
        float f15 = motionPaths.f204y;
        float f16 = motionPaths2.f203x + (f10 / 2.0f);
        float f17 = motionPaths2.f204y + (f12 / 2.0f);
        float f18 = (f10 - f11) * f8;
        this.f203x = (int) ((f14 + ((f16 - ((f11 / 2.0f) + f14)) * f7)) - (f18 / 2.0f));
        float f19 = (f12 - f13) * f9;
        this.f204y = (int) ((f15 + ((f17 - (f15 + (f13 / 2.0f))) * f7)) - (f19 / 2.0f));
        this.width = (int) (f11 + f18);
        this.height = (int) (f13 + f19);
        this.mMode = 3;
        if (!Float.isNaN(keyPosition.mPercentX)) {
            this.f203x = (int) (keyPosition.mPercentX * ((int) (i7 - this.width)));
        }
        if (!Float.isNaN(keyPosition.mPercentY)) {
            this.f204y = (int) (keyPosition.mPercentY * ((int) (i8 - this.height)));
        }
        this.mKeyFrameEasing = Easing.getInterpolator(keyPosition.mTransitionEasing);
        this.mPathMotionArc = keyPosition.mPathMotionArc;
    }

    void setBounds(float f7, float f8, float f9, float f10) {
        this.f203x = f7;
        this.f204y = f8;
        this.width = f9;
        this.height = f10;
    }

    void setDpDt(float f7, float f8, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f13 = (float) dArr[i7];
            double d8 = dArr2[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f9 = f13;
            } else if (i8 == 2) {
                f11 = f13;
            } else if (i8 == 3) {
                f10 = f13;
            } else if (i8 == 4) {
                f12 = f13;
            }
        }
        float f14 = f9 - ((0.0f * f10) / 2.0f);
        float f15 = f11 - ((0.0f * f12) / 2.0f);
        fArr[0] = (f14 * (1.0f - f7)) + (((f10 * 1.0f) + f14) * f7) + 0.0f;
        fArr[1] = (f15 * (1.0f - f8)) + (((f12 * 1.0f) + f15) * f8) + 0.0f;
    }

    void setView(View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f7;
        boolean z7;
        float f8 = this.f203x;
        float f9 = this.f204y;
        float f10 = this.width;
        float f11 = this.height;
        boolean z8 = true;
        if (iArr.length != 0 && this.mTempValue.length <= iArr[iArr.length - 1]) {
            int i7 = iArr[iArr.length - 1] + 1;
            this.mTempValue = new double[i7];
            this.mTempDelta = new double[i7];
        }
        Arrays.fill(this.mTempValue, Double.NaN);
        int i8 = 0;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            double[] dArr4 = this.mTempValue;
            int i10 = iArr[i9];
            dArr4[i10] = dArr[i9];
            this.mTempDelta[i10] = dArr2[i9];
        }
        float f12 = Float.NaN;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (true) {
            double[] dArr5 = this.mTempValue;
            if (i8 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i8]) && (dArr3 == null || dArr3[i8] == 0.0d)) {
                z7 = z8;
                f7 = f12;
            } else {
                double d8 = dArr3 != null ? dArr3[i8] : 0.0d;
                if (!Double.isNaN(this.mTempValue[i8])) {
                    d8 = this.mTempValue[i8] + d8;
                }
                f7 = f12;
                float f17 = (float) d8;
                float f18 = (float) this.mTempDelta[i8];
                z7 = true;
                if (i8 == 1) {
                    f12 = f7;
                    f8 = f17;
                    f13 = f18;
                } else if (i8 == 2) {
                    f12 = f7;
                    f9 = f17;
                    f15 = f18;
                } else if (i8 == 3) {
                    f12 = f7;
                    f10 = f17;
                    f14 = f18;
                } else if (i8 == 4) {
                    f12 = f7;
                    f11 = f17;
                    f16 = f18;
                } else if (i8 == 5) {
                    f12 = f17;
                }
                i8++;
                z8 = z7;
            }
            f12 = f7;
            i8++;
            z8 = z7;
        }
        float f19 = f12;
        if (!Float.isNaN(f19)) {
            view.setRotation((float) (((double) (Float.isNaN(Float.NaN) ? 0.0f : Float.NaN)) + ((double) f19) + Math.toDegrees(Math.atan2(f15 + (f16 / 2.0f), f13 + (f14 / 2.0f)))));
        } else if (!Float.isNaN(Float.NaN)) {
            view.setRotation(Float.NaN);
        }
        float f20 = f8 + 0.5f;
        int i11 = (int) f20;
        float f21 = f9 + 0.5f;
        int i12 = (int) f21;
        int i13 = (int) (f20 + f10);
        int i14 = (int) (f21 + f11);
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        if (i15 != view.getMeasuredWidth() || i16 != view.getMeasuredHeight()) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i15, BasicMeasure.EXACTLY), View.MeasureSpec.makeMeasureSpec(i16, BasicMeasure.EXACTLY));
        }
        view.layout(i11, i12, i13, i14);
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull MotionPaths motionPaths) {
        return Float.compare(this.position, motionPaths.position);
    }

    public MotionPaths(int i7, int i8, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        this.mDrawPath = 0;
        this.mPathRotate = Float.NaN;
        this.mProgress = Float.NaN;
        this.mPathMotionArc = Key.UNSET;
        this.attributes = new LinkedHashMap<>();
        this.mMode = 0;
        this.mTempValue = new double[18];
        this.mTempDelta = new double[18];
        int i9 = keyPosition.mPositionType;
        if (i9 == 1) {
            initPath(keyPosition, motionPaths, motionPaths2);
        } else if (i9 != 2) {
            initCartesian(keyPosition, motionPaths, motionPaths2);
        } else {
            initScreen(i7, i8, keyPosition, motionPaths, motionPaths2);
        }
    }
}
