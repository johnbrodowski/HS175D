package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PathParser {
    private static final String LOGTAG = "PathParser";

    private static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;

        ExtractFloatResult() {
        }
    }

    private PathParser() {
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c8, float[] fArr) {
        arrayList.add(new PathDataNode(c8, fArr));
    }

    public static boolean canMorph(@Nullable PathDataNode[] pathDataNodeArr, @Nullable PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i7 = 0; i7 < pathDataNodeArr.length; i7++) {
            PathDataNode pathDataNode = pathDataNodeArr[i7];
            char c8 = pathDataNode.mType;
            PathDataNode pathDataNode2 = pathDataNodeArr2[i7];
            if (c8 != pathDataNode2.mType || pathDataNode.mParams.length != pathDataNode2.mParams.length) {
                return false;
            }
        }
        return true;
    }

    static float[] copyOfRange(float[] fArr, int i7, int i8) {
        if (i7 > i8) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i7 < 0 || i7 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i9 = i8 - i7;
        int iMin = Math.min(i9, length - i7);
        float[] fArr2 = new float[i9];
        System.arraycopy(fArr, i7, fArr2, 0, iMin);
        return fArr2;
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = 1;
        int i8 = 0;
        while (i7 < str.length()) {
            int iNextStart = nextStart(str, i7);
            String strTrim = str.substring(i8, iNextStart).trim();
            if (strTrim.length() > 0) {
                addNode(arrayList, strTrim.charAt(0), getFloats(strTrim));
            }
            i8 = iNextStart;
            i7 = iNextStart + 1;
        }
        if (i7 - i8 == 1 && i8 < str.length()) {
            addNode(arrayList, str.charAt(i8), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[arrayList.size()]);
    }

    public static Path createPathFromPathData(String str) {
        Path path = new Path();
        PathDataNode[] pathDataNodeArrCreateNodesFromPathData = createNodesFromPathData(str);
        if (pathDataNodeArrCreateNodesFromPathData == null) {
            return null;
        }
        try {
            PathDataNode.nodesToPath(pathDataNodeArrCreateNodesFromPathData, path);
            return path;
        } catch (RuntimeException e8) {
            throw new RuntimeException("Error in parsing " + str, e8);
        }
    }

    public static PathDataNode[] deepCopyNodes(PathDataNode[] pathDataNodeArr) {
        if (pathDataNodeArr == null) {
            return null;
        }
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i7 = 0; i7 < pathDataNodeArr.length; i7++) {
            pathDataNodeArr2[i7] = new PathDataNode(pathDataNodeArr[i7]);
        }
        return pathDataNodeArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[LOOP:0: B:3:0x0007->B:24:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void extract(java.lang.String r8, int r9, androidx.core.graphics.PathParser.ExtractFloatResult r10) {
        /*
            r0 = 0
            r10.mEndWithNegOrDot = r0
            r1 = r9
            r2 = r0
            r3 = r2
            r4 = r3
        L7:
            int r5 = r8.length()
            if (r1 >= r5) goto L3c
            char r5 = r8.charAt(r1)
            r6 = 32
            r7 = 1
            if (r5 == r6) goto L29
            r6 = 69
            if (r5 == r6) goto L35
            r6 = 101(0x65, float:1.42E-43)
            if (r5 == r6) goto L35
            switch(r5) {
                case 44: goto L29;
                case 45: goto L2c;
                case 46: goto L22;
                default: goto L21;
            }
        L21:
            goto L33
        L22:
            if (r3 != 0) goto L27
            r2 = r0
            r3 = r7
            goto L36
        L27:
            r10.mEndWithNegOrDot = r7
        L29:
            r2 = r0
            r4 = r7
            goto L36
        L2c:
            if (r1 == r9) goto L33
            if (r2 != 0) goto L33
            r10.mEndWithNegOrDot = r7
            goto L29
        L33:
            r2 = r0
            goto L36
        L35:
            r2 = r7
        L36:
            if (r4 == 0) goto L39
            goto L3c
        L39:
            int r1 = r1 + 1
            goto L7
        L3c:
            r10.mEndPosition = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathParser.extract(java.lang.String, int, androidx.core.graphics.PathParser$ExtractFloatResult):void");
    }

    private static float[] getFloats(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i7 = 1;
            int i8 = 0;
            while (i7 < length) {
                extract(str, i7, extractFloatResult);
                int i9 = extractFloatResult.mEndPosition;
                if (i7 < i9) {
                    fArr[i8] = Float.parseFloat(str.substring(i7, i9));
                    i8++;
                }
                i7 = extractFloatResult.mEndWithNegOrDot ? i9 : i9 + 1;
            }
            return copyOfRange(fArr, 0, i8);
        } catch (NumberFormatException e8) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e8);
        }
    }

    public static boolean interpolatePathDataNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2, PathDataNode[] pathDataNodeArr3, float f7) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr3 == null) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes cannot be null");
        }
        if (pathDataNodeArr.length != pathDataNodeArr2.length || pathDataNodeArr2.length != pathDataNodeArr3.length) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
        }
        if (!canMorph(pathDataNodeArr2, pathDataNodeArr3)) {
            return false;
        }
        for (int i7 = 0; i7 < pathDataNodeArr.length; i7++) {
            pathDataNodeArr[i7].interpolatePathDataNode(pathDataNodeArr2[i7], pathDataNodeArr3[i7], f7);
        }
        return true;
    }

    private static int nextStart(String str, int i7) {
        while (i7 < str.length()) {
            char cCharAt = str.charAt(i7);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                return i7;
            }
            i7++;
        }
        return i7;
    }

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i7 = 0; i7 < pathDataNodeArr2.length; i7++) {
            pathDataNodeArr[i7].mType = pathDataNodeArr2[i7].mType;
            int i8 = 0;
            while (true) {
                float[] fArr = pathDataNodeArr2[i7].mParams;
                if (i8 < fArr.length) {
                    pathDataNodeArr[i7].mParams[i8] = fArr[i8];
                    i8++;
                }
            }
        }
    }

    public static class PathDataNode {
        public float[] mParams;
        public char mType;

        PathDataNode(char c8, float[] fArr) {
            this.mType = c8;
            this.mParams = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static void addCommand(Path path, float[] fArr, char c8, char c9, float[] fArr2) {
            int i7;
            int i8;
            int i9;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            char c10 = c9;
            boolean z7 = false;
            float f15 = fArr[0];
            float f16 = fArr[1];
            float f17 = fArr[2];
            float f18 = fArr[3];
            float f19 = fArr[4];
            float f20 = fArr[5];
            switch (c10) {
                case 'A':
                case 'a':
                    i7 = 7;
                    i8 = i7;
                    break;
                case 'C':
                case 'c':
                    i7 = 6;
                    i8 = i7;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i8 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i8 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i8 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f19, f20);
                    f15 = f19;
                    f17 = f15;
                    f16 = f20;
                    f18 = f16;
                    i8 = 2;
                    break;
            }
            float f21 = f15;
            float f22 = f16;
            float f23 = f19;
            float f24 = f20;
            int i10 = 0;
            char c11 = c8;
            while (i10 < fArr2.length) {
                if (c10 != 'A') {
                    if (c10 == 'C') {
                        i9 = i10;
                        int i11 = i9 + 2;
                        int i12 = i9 + 3;
                        int i13 = i9 + 4;
                        int i14 = i9 + 5;
                        path.cubicTo(fArr2[i9], fArr2[i9 + 1], fArr2[i11], fArr2[i12], fArr2[i13], fArr2[i14]);
                        f21 = fArr2[i13];
                        float f25 = fArr2[i14];
                        float f26 = fArr2[i11];
                        float f27 = fArr2[i12];
                        f22 = f25;
                        f18 = f27;
                        f17 = f26;
                    } else if (c10 == 'H') {
                        i9 = i10;
                        path.lineTo(fArr2[i9], f22);
                        f21 = fArr2[i9];
                    } else if (c10 == 'Q') {
                        i9 = i10;
                        int i15 = i9 + 1;
                        int i16 = i9 + 2;
                        int i17 = i9 + 3;
                        path.quadTo(fArr2[i9], fArr2[i15], fArr2[i16], fArr2[i17]);
                        float f28 = fArr2[i9];
                        float f29 = fArr2[i15];
                        f21 = fArr2[i16];
                        f22 = fArr2[i17];
                        f17 = f28;
                        f18 = f29;
                    } else if (c10 == 'V') {
                        i9 = i10;
                        path.lineTo(f21, fArr2[i9]);
                        f22 = fArr2[i9];
                    } else if (c10 != 'a') {
                        if (c10 != 'c') {
                            if (c10 == 'h') {
                                path.rLineTo(fArr2[i10], 0.0f);
                                f21 += fArr2[i10];
                            } else if (c10 != 'q') {
                                if (c10 == 'v') {
                                    path.rLineTo(0.0f, fArr2[i10]);
                                    f10 = fArr2[i10];
                                } else if (c10 == 'L') {
                                    int i18 = i10 + 1;
                                    path.lineTo(fArr2[i10], fArr2[i18]);
                                    f21 = fArr2[i10];
                                    f22 = fArr2[i18];
                                } else if (c10 == 'M') {
                                    f21 = fArr2[i10];
                                    f22 = fArr2[i10 + 1];
                                    if (i10 > 0) {
                                        path.lineTo(f21, f22);
                                    } else {
                                        path.moveTo(f21, f22);
                                        i9 = i10;
                                        f24 = f22;
                                        f23 = f21;
                                    }
                                } else if (c10 == 'S') {
                                    if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                        f21 = (f21 * 2.0f) - f17;
                                        f22 = (f22 * 2.0f) - f18;
                                    }
                                    float f30 = f22;
                                    float f31 = f21;
                                    int i19 = i10 + 1;
                                    int i20 = i10 + 2;
                                    int i21 = i10 + 3;
                                    path.cubicTo(f31, f30, fArr2[i10], fArr2[i19], fArr2[i20], fArr2[i21]);
                                    f7 = fArr2[i10];
                                    f8 = fArr2[i19];
                                    f21 = fArr2[i20];
                                    f22 = fArr2[i21];
                                    f17 = f7;
                                    f18 = f8;
                                } else if (c10 == 'T') {
                                    if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                        f21 = (f21 * 2.0f) - f17;
                                        f22 = (f22 * 2.0f) - f18;
                                    }
                                    int i22 = i10 + 1;
                                    path.quadTo(f21, f22, fArr2[i10], fArr2[i22]);
                                    i9 = i10;
                                    f18 = f22;
                                    f17 = f21;
                                    f21 = fArr2[i10];
                                    f22 = fArr2[i22];
                                } else if (c10 == 'l') {
                                    int i23 = i10 + 1;
                                    path.rLineTo(fArr2[i10], fArr2[i23]);
                                    f21 += fArr2[i10];
                                    f10 = fArr2[i23];
                                } else if (c10 == 'm') {
                                    float f32 = fArr2[i10];
                                    f21 += f32;
                                    float f33 = fArr2[i10 + 1];
                                    f22 += f33;
                                    if (i10 > 0) {
                                        path.rLineTo(f32, f33);
                                    } else {
                                        path.rMoveTo(f32, f33);
                                        i9 = i10;
                                        f24 = f22;
                                        f23 = f21;
                                    }
                                } else if (c10 == 's') {
                                    if (c11 == 'c' || c11 == 's' || c11 == 'C' || c11 == 'S') {
                                        float f34 = f21 - f17;
                                        f11 = f22 - f18;
                                        f12 = f34;
                                    } else {
                                        f12 = 0.0f;
                                        f11 = 0.0f;
                                    }
                                    int i24 = i10 + 1;
                                    int i25 = i10 + 2;
                                    int i26 = i10 + 3;
                                    path.rCubicTo(f12, f11, fArr2[i10], fArr2[i24], fArr2[i25], fArr2[i26]);
                                    f7 = fArr2[i10] + f21;
                                    f8 = fArr2[i24] + f22;
                                    f21 += fArr2[i25];
                                    f9 = fArr2[i26];
                                } else if (c10 == 't') {
                                    if (c11 == 'q' || c11 == 't' || c11 == 'Q' || c11 == 'T') {
                                        f13 = f21 - f17;
                                        f14 = f22 - f18;
                                    } else {
                                        f14 = 0.0f;
                                        f13 = 0.0f;
                                    }
                                    int i27 = i10 + 1;
                                    path.rQuadTo(f13, f14, fArr2[i10], fArr2[i27]);
                                    float f35 = f13 + f21;
                                    float f36 = f14 + f22;
                                    f21 += fArr2[i10];
                                    f22 += fArr2[i27];
                                    f18 = f36;
                                    f17 = f35;
                                }
                                f22 += f10;
                            } else {
                                int i28 = i10 + 1;
                                int i29 = i10 + 2;
                                int i30 = i10 + 3;
                                path.rQuadTo(fArr2[i10], fArr2[i28], fArr2[i29], fArr2[i30]);
                                f7 = fArr2[i10] + f21;
                                f8 = fArr2[i28] + f22;
                                f21 += fArr2[i29];
                                f9 = fArr2[i30];
                            }
                            i9 = i10;
                        } else {
                            int i31 = i10 + 2;
                            int i32 = i10 + 3;
                            int i33 = i10 + 4;
                            int i34 = i10 + 5;
                            path.rCubicTo(fArr2[i10], fArr2[i10 + 1], fArr2[i31], fArr2[i32], fArr2[i33], fArr2[i34]);
                            f7 = fArr2[i31] + f21;
                            f8 = fArr2[i32] + f22;
                            f21 += fArr2[i33];
                            f9 = fArr2[i34];
                        }
                        f22 += f9;
                        f17 = f7;
                        f18 = f8;
                        i9 = i10;
                    } else {
                        int i35 = i10 + 5;
                        int i36 = i10 + 6;
                        i9 = i10;
                        drawArc(path, f21, f22, fArr2[i35] + f21, fArr2[i36] + f22, fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3] != 0.0f, fArr2[i10 + 4] != 0.0f);
                        f21 += fArr2[i35];
                        f22 += fArr2[i36];
                    }
                    i10 = i9 + i8;
                    c11 = c9;
                    c10 = c11;
                    z7 = false;
                } else {
                    i9 = i10;
                    int i37 = i9 + 5;
                    int i38 = i9 + 6;
                    drawArc(path, f21, f22, fArr2[i37], fArr2[i38], fArr2[i9], fArr2[i9 + 1], fArr2[i9 + 2], fArr2[i9 + 3] != 0.0f, fArr2[i9 + 4] != 0.0f);
                    f21 = fArr2[i37];
                    f22 = fArr2[i38];
                }
                f18 = f22;
                f17 = f21;
                i10 = i9 + i8;
                c11 = c9;
                c10 = c11;
                z7 = false;
            }
            fArr[z7 ? 1 : 0] = f21;
            fArr[1] = f22;
            fArr[2] = f17;
            fArr[3] = f18;
            fArr[4] = f23;
            fArr[5] = f24;
        }

        private static void arcToBezier(Path path, double d8, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
            double d17 = d10;
            int iCeil = (int) Math.ceil(Math.abs((d16 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d14);
            double dSin = Math.sin(d14);
            double dCos2 = Math.cos(d15);
            double dSin2 = Math.sin(d15);
            double d18 = -d17;
            double d19 = d18 * dCos;
            double d20 = d11 * dSin;
            double d21 = (d19 * dSin2) - (d20 * dCos2);
            double d22 = d18 * dSin;
            double d23 = d11 * dCos;
            double d24 = (dSin2 * d22) + (dCos2 * d23);
            double d25 = d16 / ((double) iCeil);
            double d26 = d24;
            double d27 = d21;
            int i7 = 0;
            double d28 = d12;
            double d29 = d13;
            double d30 = d15;
            while (i7 < iCeil) {
                double d31 = d30 + d25;
                double dSin3 = Math.sin(d31);
                double dCos3 = Math.cos(d31);
                double d32 = (d8 + ((d17 * dCos) * dCos3)) - (d20 * dSin3);
                double d33 = d9 + (d17 * dSin * dCos3) + (d23 * dSin3);
                double d34 = (d19 * dSin3) - (d20 * dCos3);
                double d35 = (dSin3 * d22) + (dCos3 * d23);
                double d36 = d31 - d30;
                double dTan = Math.tan(d36 / 2.0d);
                double dSin4 = (Math.sin(d36) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d37 = d28 + (d27 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d37, (float) (d29 + (d26 * dSin4)), (float) (d32 - (dSin4 * d34)), (float) (d33 - (dSin4 * d35)), (float) d32, (float) d33);
                i7++;
                d25 = d25;
                dSin = dSin;
                d28 = d32;
                d22 = d22;
                dCos = dCos;
                d30 = d31;
                d26 = d35;
                d27 = d34;
                iCeil = iCeil;
                d29 = d33;
                d17 = d10;
            }
        }

        private static void drawArc(Path path, float f7, float f8, float f9, float f10, float f11, float f12, float f13, boolean z7, boolean z8) {
            double d8;
            double d9;
            double radians = Math.toRadians(f13);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d10 = f7;
            double d11 = d10 * dCos;
            double d12 = f8;
            double d13 = f11;
            double d14 = (d11 + (d12 * dSin)) / d13;
            double d15 = (((double) (-f7)) * dSin) + (d12 * dCos);
            double d16 = f12;
            double d17 = d15 / d16;
            double d18 = f10;
            double d19 = ((((double) f9) * dCos) + (d18 * dSin)) / d13;
            double d20 = ((((double) (-f9)) * dSin) + (d18 * dCos)) / d16;
            double d21 = d14 - d19;
            double d22 = d17 - d20;
            double d23 = (d14 + d19) / 2.0d;
            double d24 = (d17 + d20) / 2.0d;
            double d25 = (d21 * d21) + (d22 * d22);
            if (d25 == 0.0d) {
                Log.w(PathParser.LOGTAG, " Points are coincident");
                return;
            }
            double d26 = (1.0d / d25) - 0.25d;
            if (d26 < 0.0d) {
                Log.w(PathParser.LOGTAG, "Points are too far apart " + d25);
                float fSqrt = (float) (Math.sqrt(d25) / 1.99999d);
                drawArc(path, f7, f8, f9, f10, f11 * fSqrt, f12 * fSqrt, f13, z7, z8);
                return;
            }
            double dSqrt = Math.sqrt(d26);
            double d27 = d21 * dSqrt;
            double d28 = dSqrt * d22;
            if (z7 == z8) {
                d8 = d23 - d28;
                d9 = d24 + d27;
            } else {
                d8 = d23 + d28;
                d9 = d24 - d27;
            }
            double dAtan2 = Math.atan2(d17 - d9, d14 - d8);
            double dAtan22 = Math.atan2(d20 - d9, d19 - d8) - dAtan2;
            if (z8 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d29 = d8 * d13;
            double d30 = d9 * d16;
            arcToBezier(path, (d29 * dCos) - (d30 * dSin), (d29 * dSin) + (d30 * dCos), d13, d16, d10, d12, radians, dAtan2, dAtan22);
        }

        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            float[] fArr = new float[6];
            char c8 = 'm';
            for (int i7 = 0; i7 < pathDataNodeArr.length; i7++) {
                PathDataNode pathDataNode = pathDataNodeArr[i7];
                addCommand(path, fArr, c8, pathDataNode.mType, pathDataNode.mParams);
                c8 = pathDataNodeArr[i7].mType;
            }
        }

        public void interpolatePathDataNode(PathDataNode pathDataNode, PathDataNode pathDataNode2, float f7) {
            this.mType = pathDataNode.mType;
            int i7 = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i7 >= fArr.length) {
                    return;
                }
                this.mParams[i7] = (fArr[i7] * (1.0f - f7)) + (pathDataNode2.mParams[i7] * f7);
                i7++;
            }
        }

        PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            float[] fArr = pathDataNode.mParams;
            this.mParams = PathParser.copyOfRange(fArr, 0, fArr.length);
        }
    }
}
