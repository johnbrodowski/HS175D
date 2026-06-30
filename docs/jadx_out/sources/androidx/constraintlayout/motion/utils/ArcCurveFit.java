package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ArcCurveFit extends CurveFit {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    Arc[] mArcs;
    private final double[] mTime;

    private static class Arc {
        private static final double EPSILON = 0.001d;
        private static final String TAG = "Arc";
        private static double[] ourPercent = new double[91];
        boolean linear;
        double mArcDistance;
        double mArcVelocity;
        double mEllipseA;
        double mEllipseB;
        double mEllipseCenterX;
        double mEllipseCenterY;
        double[] mLut;
        double mOneOverDeltaTime;
        double mTime1;
        double mTime2;
        double mTmpCosAngle;
        double mTmpSinAngle;
        boolean mVertical;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

        Arc(int i7, double d8, double d9, double d10, double d11, double d12, double d13) {
            this.linear = false;
            this.mVertical = i7 == 1;
            this.mTime1 = d8;
            this.mTime2 = d9;
            this.mOneOverDeltaTime = 1.0d / (d9 - d8);
            if (3 == i7) {
                this.linear = true;
            }
            double d14 = d12 - d10;
            double d15 = d13 - d11;
            if (!this.linear && Math.abs(d14) >= EPSILON && Math.abs(d15) >= EPSILON) {
                this.mLut = new double[101];
                boolean z7 = this.mVertical;
                this.mEllipseA = d14 * ((double) (z7 ? -1 : 1));
                this.mEllipseB = d15 * ((double) (z7 ? 1 : -1));
                this.mEllipseCenterX = z7 ? d12 : d10;
                this.mEllipseCenterY = z7 ? d11 : d13;
                buildTable(d10, d11, d12, d13);
                this.mArcVelocity = this.mArcDistance * this.mOneOverDeltaTime;
                return;
            }
            this.linear = true;
            this.mX1 = d10;
            this.mX2 = d12;
            this.mY1 = d11;
            this.mY2 = d13;
            double dHypot = Math.hypot(d15, d14);
            this.mArcDistance = dHypot;
            this.mArcVelocity = dHypot * this.mOneOverDeltaTime;
            double d16 = this.mTime2;
            double d17 = this.mTime1;
            this.mEllipseCenterX = d14 / (d16 - d17);
            this.mEllipseCenterY = d15 / (d16 - d17);
        }

        private void buildTable(double d8, double d9, double d10, double d11) {
            double dHypot;
            double d12 = d10 - d8;
            double d13 = d9 - d11;
            int i7 = 0;
            double d14 = 0.0d;
            double d15 = 0.0d;
            double d16 = 0.0d;
            while (true) {
                if (i7 >= ourPercent.length) {
                    break;
                }
                double d17 = d14;
                double radians = Math.toRadians((((double) i7) * 90.0d) / ((double) (r15.length - 1)));
                double dSin = Math.sin(radians) * d12;
                double dCos = Math.cos(radians) * d13;
                if (i7 > 0) {
                    dHypot = Math.hypot(dSin - d15, dCos - d16) + d17;
                    ourPercent[i7] = dHypot;
                } else {
                    dHypot = d17;
                }
                i7++;
                d16 = dCos;
                d14 = dHypot;
                d15 = dSin;
            }
            double d18 = d14;
            this.mArcDistance = d18;
            int i8 = 0;
            while (true) {
                double[] dArr = ourPercent;
                if (i8 >= dArr.length) {
                    break;
                }
                dArr[i8] = dArr[i8] / d18;
                i8++;
            }
            int i9 = 0;
            while (true) {
                if (i9 >= this.mLut.length) {
                    return;
                }
                double length = ((double) i9) / ((double) (r1.length - 1));
                int iBinarySearch = Arrays.binarySearch(ourPercent, length);
                if (iBinarySearch >= 0) {
                    this.mLut[i9] = iBinarySearch / (ourPercent.length - 1);
                } else if (iBinarySearch == -1) {
                    this.mLut[i9] = 0.0d;
                } else {
                    int i10 = -iBinarySearch;
                    int i11 = i10 - 2;
                    double[] dArr2 = ourPercent;
                    double d19 = dArr2[i11];
                    this.mLut[i9] = (((double) i11) + ((length - d19) / (dArr2[i10 - 1] - d19))) / ((double) (dArr2.length - 1));
                }
                i9++;
            }
        }

        double getDX() {
            double d8 = this.mEllipseA * this.mTmpCosAngle;
            double dHypot = this.mArcVelocity / Math.hypot(d8, (-this.mEllipseB) * this.mTmpSinAngle);
            if (this.mVertical) {
                d8 = -d8;
            }
            return d8 * dHypot;
        }

        double getDY() {
            double d8 = this.mEllipseA * this.mTmpCosAngle;
            double d9 = (-this.mEllipseB) * this.mTmpSinAngle;
            double dHypot = this.mArcVelocity / Math.hypot(d8, d9);
            return this.mVertical ? (-d9) * dHypot : d9 * dHypot;
        }

        public double getLinearDX(double d8) {
            return this.mEllipseCenterX;
        }

        public double getLinearDY(double d8) {
            return this.mEllipseCenterY;
        }

        public double getLinearX(double d8) {
            double d9 = (d8 - this.mTime1) * this.mOneOverDeltaTime;
            double d10 = this.mX1;
            return d10 + (d9 * (this.mX2 - d10));
        }

        public double getLinearY(double d8) {
            double d9 = (d8 - this.mTime1) * this.mOneOverDeltaTime;
            double d10 = this.mY1;
            return d10 + (d9 * (this.mY2 - d10));
        }

        double getX() {
            return this.mEllipseCenterX + (this.mEllipseA * this.mTmpSinAngle);
        }

        double getY() {
            return this.mEllipseCenterY + (this.mEllipseB * this.mTmpCosAngle);
        }

        double lookup(double d8) {
            if (d8 <= 0.0d) {
                return 0.0d;
            }
            if (d8 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.mLut;
            double length = d8 * ((double) (dArr.length - 1));
            int i7 = (int) length;
            double d9 = length - ((double) i7);
            double d10 = dArr[i7];
            return d10 + (d9 * (dArr[i7 + 1] - d10));
        }

        void setPoint(double d8) {
            double dLookup = lookup((this.mVertical ? this.mTime2 - d8 : d8 - this.mTime1) * this.mOneOverDeltaTime) * 1.5707963267948966d;
            this.mTmpSinAngle = Math.sin(dLookup);
            this.mTmpCosAngle = Math.cos(dLookup);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ArcCurveFit(int[] r25, double[] r26, double[][] r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r24.<init>()
            r0.mTime = r1
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc[] r2 = new androidx.constraintlayout.motion.utils.ArcCurveFit.Arc[r2]
            r0.mArcs = r2
            r2 = 0
            r4 = r2
            r5 = r3
            r6 = r5
        L14:
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc[] r7 = r0.mArcs
            int r8 = r7.length
            if (r4 >= r8) goto L4f
            r8 = r25[r4]
            r9 = 3
            if (r8 == 0) goto L2f
            if (r8 == r3) goto L2d
            r10 = 2
            if (r8 == r10) goto L2b
            if (r8 == r9) goto L26
            goto L30
        L26:
            if (r5 != r3) goto L2d
            goto L2b
        L29:
            r6 = r5
            goto L30
        L2b:
            r5 = r10
            goto L29
        L2d:
            r5 = r3
            goto L29
        L2f:
            r6 = r9
        L30:
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc r22 = new androidx.constraintlayout.motion.utils.ArcCurveFit$Arc
            r10 = r1[r4]
            int r23 = r4 + 1
            r12 = r1[r23]
            r8 = r27[r4]
            r14 = r8[r2]
            r16 = r8[r3]
            r8 = r27[r23]
            r18 = r8[r2]
            r20 = r8[r3]
            r8 = r22
            r9 = r6
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r22
            r4 = r23
            goto L14
        L4f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.ArcCurveFit.<init>(int[], double[], double[][]):void");
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public void getPos(double d8, double[] dArr) {
        Arc[] arcArr = this.mArcs;
        double d9 = arcArr[0].mTime1;
        if (d8 < d9) {
            d8 = d9;
        }
        if (d8 > arcArr[arcArr.length - 1].mTime2) {
            d8 = arcArr[arcArr.length - 1].mTime2;
        }
        int i7 = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i7 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i7];
            if (d8 <= arc.mTime2) {
                if (arc.linear) {
                    dArr[0] = arc.getLinearX(d8);
                    dArr[1] = this.mArcs[i7].getLinearY(d8);
                    return;
                } else {
                    arc.setPoint(d8);
                    dArr[0] = this.mArcs[i7].getX();
                    dArr[1] = this.mArcs[i7].getY();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public void getSlope(double d8, double[] dArr) {
        Arc[] arcArr = this.mArcs;
        double d9 = arcArr[0].mTime1;
        if (d8 < d9) {
            d8 = d9;
        } else if (d8 > arcArr[arcArr.length - 1].mTime2) {
            d8 = arcArr[arcArr.length - 1].mTime2;
        }
        int i7 = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i7 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i7];
            if (d8 <= arc.mTime2) {
                if (arc.linear) {
                    dArr[0] = arc.getLinearDX(d8);
                    dArr[1] = this.mArcs[i7].getLinearDY(d8);
                    return;
                } else {
                    arc.setPoint(d8);
                    dArr[0] = this.mArcs[i7].getDX();
                    dArr[1] = this.mArcs[i7].getDY();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mTime;
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public void getPos(double d8, float[] fArr) {
        Arc[] arcArr = this.mArcs;
        double d9 = arcArr[0].mTime1;
        if (d8 < d9) {
            d8 = d9;
        } else if (d8 > arcArr[arcArr.length - 1].mTime2) {
            d8 = arcArr[arcArr.length - 1].mTime2;
        }
        int i7 = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i7 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i7];
            if (d8 <= arc.mTime2) {
                if (arc.linear) {
                    fArr[0] = (float) arc.getLinearX(d8);
                    fArr[1] = (float) this.mArcs[i7].getLinearY(d8);
                    return;
                } else {
                    arc.setPoint(d8);
                    fArr[0] = (float) this.mArcs[i7].getX();
                    fArr[1] = (float) this.mArcs[i7].getY();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public double getSlope(double d8, int i7) {
        Arc[] arcArr = this.mArcs;
        int i8 = 0;
        double d9 = arcArr[0].mTime1;
        if (d8 < d9) {
            d8 = d9;
        }
        if (d8 > arcArr[arcArr.length - 1].mTime2) {
            d8 = arcArr[arcArr.length - 1].mTime2;
        }
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i8 >= arcArr2.length) {
                return Double.NaN;
            }
            Arc arc = arcArr2[i8];
            if (d8 <= arc.mTime2) {
                if (arc.linear) {
                    if (i7 == 0) {
                        return arc.getLinearDX(d8);
                    }
                    return arc.getLinearDY(d8);
                }
                arc.setPoint(d8);
                if (i7 == 0) {
                    return this.mArcs[i8].getDX();
                }
                return this.mArcs[i8].getDY();
            }
            i8++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public double getPos(double d8, int i7) {
        Arc[] arcArr = this.mArcs;
        int i8 = 0;
        double d9 = arcArr[0].mTime1;
        if (d8 < d9) {
            d8 = d9;
        } else if (d8 > arcArr[arcArr.length - 1].mTime2) {
            d8 = arcArr[arcArr.length - 1].mTime2;
        }
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i8 >= arcArr2.length) {
                return Double.NaN;
            }
            Arc arc = arcArr2[i8];
            if (d8 <= arc.mTime2) {
                if (arc.linear) {
                    if (i7 == 0) {
                        return arc.getLinearX(d8);
                    }
                    return arc.getLinearY(d8);
                }
                arc.setPoint(d8);
                if (i7 == 0) {
                    return this.mArcs[i8].getX();
                }
                return this.mArcs[i8].getY();
            }
            i8++;
        }
    }
}
