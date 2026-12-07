package com.heytap.wearable.support.watchface.common.vector;

import android.graphics.Path;
import androidx.camera.video.AudioStats;
import com.heytap.wearable.support.watchface.common.log.SdkDebugLog;
import java.util.ArrayList;

/* loaded from: classes7.dex */
class VectorPathParser {
    private static final int COORDINATE_LENGTH_1 = 1;
    private static final int COORDINATE_LENGTH_2 = 2;
    private static final int COORDINATE_LENGTH_4 = 4;
    private static final int COORDINATE_LENGTH_6 = 6;
    private static final int COORDINATE_LENGTH_7 = 7;
    private static final String TAG = "VectorPathParser";

    public static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c, float[] fArr) {
        arrayList.add(new PathDataNode(c, fArr));
    }

    public static boolean canMorph(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            PathDataNode pathDataNode = pathDataNodeArr[i];
            char c = pathDataNode.mChar;
            PathDataNode pathDataNode2 = pathDataNodeArr2[i];
            if (c != pathDataNode2.mChar || pathDataNode.mParams.length != pathDataNode2.mParams.length) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[] copyOfRange(float[] fArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int iMin = Math.min(i, fArr.length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i = 1;
        int i2 = 0;
        while (i < str.length()) {
            int iNextStart = nextStart(str, i);
            String strTrim = str.substring(i2, iNextStart).trim();
            if (strTrim.length() > 0) {
                addNode(arrayList, strTrim.charAt(0), getFloats(strTrim));
            }
            i2 = iNextStart;
            i = iNextStart + 1;
        }
        if (i - i2 == 1 && i2 < str.length()) {
            addNode(arrayList, str.charAt(i2), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[0]);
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
        } catch (RuntimeException e) {
            SdkDebugLog.e(TAG, "[createPathFromPathData] RuntimeException:" + e.toString());
            return path;
        }
    }

    public static PathDataNode[] deepCopyNodes(PathDataNode[] pathDataNodeArr) {
        if (pathDataNodeArr == null) {
            return null;
        }
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            pathDataNodeArr2[i] = new PathDataNode(pathDataNodeArr[i]);
        }
        return pathDataNodeArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[LOOP:0: B:3:0x0007->B:24:0x0039, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void extract(String str, int i, ExtractFloatResult extractFloatResult) {
        extractFloatResult.mEndWithNegOrDot = false;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (int i2 = i; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == ' ') {
                z = false;
                z3 = true;
                if (z3) {
                }
            } else {
                if (cCharAt != 'E' && cCharAt != 'e') {
                    switch (cCharAt) {
                        case ',':
                            break;
                        case '-':
                            if (i2 != i && !z) {
                                extractFloatResult.mEndWithNegOrDot = true;
                                z = false;
                                z3 = true;
                                break;
                            }
                            z = false;
                            break;
                        case '.':
                            if (z2) {
                                extractFloatResult.mEndWithNegOrDot = true;
                                z = false;
                                z3 = true;
                                break;
                            } else {
                                z = false;
                                z2 = true;
                                break;
                            }
                        default:
                            z = false;
                            break;
                    }
                } else {
                    z = true;
                }
                if (z3) {
                }
            }
            extractFloatResult.mEndPosition = i2;
        }
        extractFloatResult.mEndPosition = i2;
    }

    private static float[] getFloats(String str) {
        int i = 0;
        int i2 = 1;
        if ((str.charAt(0) == 'z') || (str.charAt(0) == 'Z')) {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            while (i2 < length) {
                extract(str, i2, extractFloatResult);
                int i3 = extractFloatResult.mEndPosition;
                if (i2 < i3) {
                    fArr[i] = Float.parseFloat(str.substring(i2, i3));
                    i++;
                }
                i2 = extractFloatResult.mEndWithNegOrDot ? i3 : i3 + 1;
            }
            return copyOfRange(fArr, i);
        } catch (NumberFormatException e) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e);
        }
    }

    private static int nextStart(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                break;
            }
            i++;
        }
        return i;
    }

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i = 0; i < pathDataNodeArr2.length; i++) {
            PathDataNode pathDataNode = pathDataNodeArr[i];
            PathDataNode pathDataNode2 = pathDataNodeArr2[i];
            pathDataNode.mChar = pathDataNode2.mChar;
            float[] fArr = pathDataNode2.mParams;
            System.arraycopy(fArr, 0, pathDataNode.mParams, 0, fArr.length);
        }
    }

    public static class PathDataNode {
        char mChar;
        float[] mParams;

        public PathDataNode(char c, float[] fArr) {
            this.mChar = c;
            this.mParams = fArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private void addCommand(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            int i;
            int i2;
            boolean z;
            boolean z2;
            char c3;
            int i3;
            float f;
            float f2;
            int i4;
            boolean z3;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            Path path2 = path;
            boolean z4 = false;
            float f13 = fArr[0];
            boolean z5 = true;
            float f14 = fArr[1];
            char c4 = 2;
            float f15 = fArr[2];
            float f16 = fArr[3];
            float f17 = fArr[4];
            float f18 = fArr[5];
            switch (c2) {
                case 'A':
                case 'a':
                    i = 7;
                    i2 = i;
                    break;
                case 'C':
                case 'c':
                    i = 6;
                    i2 = i;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i2 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i2 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i2 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f17, f18);
                    f13 = f17;
                    f15 = f13;
                    f14 = f18;
                    f16 = f14;
                    i2 = 2;
                    break;
            }
            float f19 = f13;
            float f20 = f14;
            float f21 = f17;
            float f22 = f18;
            int i5 = 0;
            char c5 = c;
            while (i5 < fArr2.length) {
                if (c2 == 'A') {
                    z = z4;
                    z2 = z5;
                    c3 = c4;
                    i3 = i5;
                    int i6 = i3 + 5;
                    int i7 = i3 + 6;
                    drawArc(path, f19, f20, fArr2[i6], fArr2[i7], fArr2[i3], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != 0.0f ? z2 : z, fArr2[i3 + 4] != 0.0f ? z2 : z);
                    f15 = fArr2[i6];
                    f19 = f15;
                    f16 = fArr2[i7];
                    f20 = f16;
                } else if (c2 == 'C') {
                    z = z4;
                    z2 = z5;
                    c3 = c4;
                    i3 = i5;
                    int i8 = i3 + 2;
                    int i9 = i3 + 3;
                    int i10 = i3 + 4;
                    int i11 = i3 + 5;
                    path2.cubicTo(fArr2[i3], fArr2[i3 + 1], fArr2[i8], fArr2[i9], fArr2[i10], fArr2[i11]);
                    float f23 = fArr2[i10];
                    float f24 = fArr2[i11];
                    float f25 = fArr2[i8];
                    float f26 = fArr2[i9];
                    f19 = f23;
                    f20 = f24;
                    f16 = f26;
                    f15 = f25;
                } else if (c2 != 'H') {
                    if (c2 == 'Q') {
                        z = z4;
                        z2 = z5;
                        c3 = c4;
                        i3 = i5;
                        int i12 = i3 + 1;
                        int i13 = i3 + 2;
                        int i14 = i3 + 3;
                        path2.quadTo(fArr2[i3], fArr2[i12], fArr2[i13], fArr2[i14]);
                        f = fArr2[i3];
                        f2 = fArr2[i12];
                        f19 = fArr2[i13];
                        f20 = fArr2[i14];
                    } else if (c2 == 'V') {
                        z = z4;
                        z2 = z5;
                        c3 = c4;
                        i3 = i5;
                        path2.lineTo(f19, fArr2[i3]);
                        f20 = fArr2[i3];
                    } else if (c2 != 'a') {
                        if (c2 != 'c') {
                            z = z4;
                            if (c2 != 'h') {
                                if (c2 != 'q') {
                                    z2 = z5;
                                    if (c2 != 'v') {
                                        if (c2 != 'L') {
                                            if (c2 != 'M') {
                                                c3 = c4;
                                                if (c2 == 'S') {
                                                    if (c5 == 'c' || c5 == 's' || c5 == 'C' || c5 == 'S') {
                                                        f19 = (f19 * 2.0f) - f15;
                                                        f20 = (f20 * 2.0f) - f16;
                                                    }
                                                    float f27 = f19;
                                                    float f28 = f20;
                                                    int i15 = i5 + 1;
                                                    int i16 = i5 + 2;
                                                    int i17 = i5 + 3;
                                                    path2.cubicTo(f27, f28, fArr2[i5], fArr2[i15], fArr2[i16], fArr2[i17]);
                                                    f = fArr2[i5];
                                                    f2 = fArr2[i15];
                                                    f19 = fArr2[i16];
                                                    f20 = fArr2[i17];
                                                    i3 = i5;
                                                } else if (c2 == 'T') {
                                                    if (c5 == 'q' || c5 == 't' || c5 == 'Q' || c5 == 'T') {
                                                        f19 = (f19 * 2.0f) - f15;
                                                        f20 = (f20 * 2.0f) - f16;
                                                    }
                                                    int i18 = i5 + 1;
                                                    path2.quadTo(f19, f20, fArr2[i5], fArr2[i18]);
                                                    f15 = f19;
                                                    f16 = f20;
                                                    i3 = i5;
                                                    f19 = fArr2[i5];
                                                    f20 = fArr2[i18];
                                                } else if (c2 == 'l') {
                                                    int i19 = i5 + 1;
                                                    path2.rLineTo(fArr2[i5], fArr2[i19]);
                                                    f19 += fArr2[i5];
                                                    f6 = fArr2[i19];
                                                } else if (c2 == 'm') {
                                                    float f29 = fArr2[i5];
                                                    f19 += f29;
                                                    float f30 = fArr2[i5 + 1];
                                                    f20 += f30;
                                                    if (i5 > 0) {
                                                        path2.rLineTo(f29, f30);
                                                    } else {
                                                        path2.rMoveTo(f29, f30);
                                                        f21 = f19;
                                                    }
                                                } else if (c2 == 's') {
                                                    if (c5 == 'c' || c5 == 's' || c5 == 'C' || c5 == 'S') {
                                                        f9 = f20 - f16;
                                                        f10 = f19 - f15;
                                                    } else {
                                                        f10 = 0.0f;
                                                        f9 = 0.0f;
                                                    }
                                                    int i20 = i5 + 1;
                                                    int i21 = i5 + 2;
                                                    int i22 = i5 + 3;
                                                    path2.rCubicTo(f10, f9, fArr2[i5], fArr2[i20], fArr2[i21], fArr2[i22]);
                                                    f3 = fArr2[i5] + f19;
                                                    f4 = fArr2[i20] + f20;
                                                    f19 += fArr2[i21];
                                                    f5 = fArr2[i22];
                                                } else if (c2 == 't') {
                                                    if (c5 == 'q' || c5 == 't' || c5 == 'Q' || c5 == 'T') {
                                                        f11 = f19 - f15;
                                                        f12 = f20 - f16;
                                                    } else {
                                                        f12 = 0.0f;
                                                        f11 = 0.0f;
                                                    }
                                                    int i23 = i5 + 1;
                                                    path2.rQuadTo(f11, f12, fArr2[i5], fArr2[i23]);
                                                    float f31 = f11 + f19;
                                                    float f32 = f12 + f20;
                                                    f19 += fArr2[i5];
                                                    f20 += fArr2[i23];
                                                    f16 = f32;
                                                    f15 = f31;
                                                }
                                            } else {
                                                c3 = c4;
                                                f7 = fArr2[i5];
                                                f8 = fArr2[i5 + 1];
                                                if (i5 > 0) {
                                                    path2.lineTo(f7, f8);
                                                } else {
                                                    path2.moveTo(f7, f8);
                                                    f19 = f7;
                                                    f21 = f19;
                                                    f20 = f8;
                                                }
                                            }
                                            f22 = f20;
                                        } else {
                                            c3 = c4;
                                            int i24 = i5 + 1;
                                            path2.lineTo(fArr2[i5], fArr2[i24]);
                                            f7 = fArr2[i5];
                                            f8 = fArr2[i24];
                                        }
                                        f19 = f7;
                                        f20 = f8;
                                    } else {
                                        c3 = c4;
                                        path2.rLineTo(0.0f, fArr2[i5]);
                                        f6 = fArr2[i5];
                                    }
                                    f20 += f6;
                                } else {
                                    z2 = z5;
                                    c3 = c4;
                                    int i25 = i5 + 1;
                                    int i26 = i5 + 2;
                                    int i27 = i5 + 3;
                                    path2.rQuadTo(fArr2[i5], fArr2[i25], fArr2[i26], fArr2[i27]);
                                    f3 = fArr2[i5] + f19;
                                    f4 = fArr2[i25] + f20;
                                    f19 += fArr2[i26];
                                    f5 = fArr2[i27];
                                }
                                f20 += f5;
                                f15 = f3;
                                f16 = f4;
                            } else {
                                z2 = z5;
                                c3 = c4;
                                path2.rLineTo(fArr2[i5], 0.0f);
                                f19 += fArr2[i5];
                            }
                        } else {
                            z = z4;
                            z2 = z5;
                            c3 = c4;
                            int i28 = i5 + 2;
                            int i29 = i5 + 3;
                            int i30 = i5 + 4;
                            int i31 = i5 + 5;
                            path2.rCubicTo(fArr2[i5], fArr2[i5 + 1], fArr2[i28], fArr2[i29], fArr2[i30], fArr2[i31]);
                            float f33 = fArr2[i28] + f19;
                            float f34 = fArr2[i29] + f20;
                            f19 += fArr2[i30];
                            f20 += fArr2[i31];
                            f15 = f33;
                            f16 = f34;
                        }
                        i3 = i5;
                    } else {
                        z = z4;
                        z2 = z5;
                        c3 = c4;
                        int i32 = i5 + 5;
                        float f35 = fArr2[i32] + f19;
                        int i33 = i5 + 6;
                        float f36 = fArr2[i33] + f20;
                        float f37 = fArr2[i5];
                        float f38 = fArr2[i5 + 1];
                        float f39 = fArr2[i5 + 2];
                        if (fArr2[i5 + 3] != 0.0f) {
                            i4 = i5;
                            z3 = z2;
                        } else {
                            i4 = i5;
                            z3 = z;
                        }
                        boolean z6 = fArr2[i4 + 4] != 0.0f ? z2 : z;
                        i3 = i4;
                        float f40 = f19;
                        float f41 = f20;
                        drawArc(path, f40, f41, f35, f36, f37, f38, f39, z3, z6);
                        f19 = f40 + fArr2[i32];
                        f20 = f41 + fArr2[i33];
                        f15 = f19;
                        f16 = f20;
                    }
                    f15 = f;
                    f16 = f2;
                } else {
                    z = z4;
                    z2 = z5;
                    c3 = c4;
                    i3 = i5;
                    path2.lineTo(fArr2[i3], f20);
                    f19 = fArr2[i3];
                }
                i5 = i3 + i2;
                path2 = path;
                c5 = c2;
                z4 = z;
                z5 = z2;
                c4 = c3;
            }
            fArr[z4 ? 1 : 0] = f19;
            fArr[z5 ? 1 : 0] = f20;
            fArr[c4] = f15;
            fArr[3] = f16;
            fArr[4] = f21;
            fArr[5] = f22;
        }

        private void arcToBezier(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
            double d10 = d3;
            int iCeil = (int) Math.ceil(Math.abs((d9 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d7);
            double dSin = Math.sin(d7);
            double dCos2 = Math.cos(d8);
            double dSin2 = Math.sin(d8);
            double d11 = -d10;
            double d12 = d11 * dCos;
            double d13 = d4 * dSin;
            double d14 = (d12 * dSin2) - (d13 * dCos2);
            double d15 = d11 * dSin;
            double d16 = d4 * dCos;
            double d17 = (dSin2 * d15) + (dCos2 * d16);
            double d18 = d9 / iCeil;
            double d19 = d17;
            double d20 = d14;
            int i = 0;
            double d21 = d5;
            double d22 = d6;
            double d23 = d8;
            while (i < iCeil) {
                double d24 = d23 + d18;
                double dSin3 = Math.sin(d24);
                double dCos3 = Math.cos(d24);
                double d25 = (d + ((d10 * dCos) * dCos3)) - (d13 * dSin3);
                int i2 = i;
                double d26 = d2 + (d3 * dSin * dCos3) + (d16 * dSin3);
                double d27 = (d12 * dSin3) - (d13 * dCos3);
                double d28 = (dSin3 * d15) + (dCos3 * d16);
                double d29 = d24 - d23;
                double dTan = Math.tan(d29 / 2.0d);
                double dSin4 = (Math.sin(d29) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d30 = d21 + (d20 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d30, (float) (d22 + (d19 * dSin4)), (float) (d25 - (dSin4 * d27)), (float) (d26 - (dSin4 * d28)), (float) d25, (float) d26);
                d18 = d18;
                dSin = dSin;
                d21 = d25;
                d15 = d15;
                d23 = d24;
                d19 = d28;
                dCos = dCos;
                d10 = d3;
                d22 = d26;
                i = i2 + 1;
                iCeil = iCeil;
                d20 = d27;
            }
        }

        private void drawArc(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            double radians = Math.toRadians(f7);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d3 = f;
            double d4 = d3 * dCos;
            double d5 = f2;
            double d6 = d4 + (d5 * dSin);
            double d7 = f5;
            double d8 = d6 / d7;
            double d9 = f6;
            double d10 = (((-f) * dSin) + (d5 * dCos)) / d9;
            double d11 = f4;
            double d12 = ((f3 * dCos) + (d11 * dSin)) / d7;
            double d13 = (((-f3) * dSin) + (d11 * dCos)) / d9;
            double d14 = d8 - d12;
            double d15 = d10 - d13;
            double d16 = (d8 + d12) / 2.0d;
            double d17 = (d10 + d13) / 2.0d;
            double d18 = (d14 * d14) + (d15 * d15);
            if (d18 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                return;
            }
            double d19 = (1.0d / d18) - 0.25d;
            if (d19 < AudioStats.AUDIO_AMPLITUDE_NONE) {
                float fSqrt = (float) (Math.sqrt(d18) / 1.99999d);
                drawArc(path, f, f2, f3, f4, f5 * fSqrt, fSqrt * f6, f7, z, z2);
                return;
            }
            double dSqrt = Math.sqrt(d19);
            double d20 = d14 * dSqrt;
            double d21 = dSqrt * d15;
            if (z == z2) {
                d = d16 - d21;
                d2 = d17 + d20;
            } else {
                d = d16 + d21;
                d2 = d17 - d20;
            }
            double dAtan2 = Math.atan2(d10 - d2, d8 - d);
            double dAtan22 = Math.atan2(d13 - d2, d12 - d) - dAtan2;
            if (z2 != (dAtan22 >= AudioStats.AUDIO_AMPLITUDE_NONE)) {
                dAtan22 = dAtan22 > AudioStats.AUDIO_AMPLITUDE_NONE ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d22 = d * d7;
            double d23 = d2 * d9;
            arcToBezier(path, (d22 * dCos) - (d23 * dSin), (d22 * dSin) + (d23 * dCos), d7, d9, d3, d5, radians, dAtan2, dAtan22);
        }

        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            float[] fArr = new float[6];
            char c = 'm';
            for (PathDataNode pathDataNode : pathDataNodeArr) {
                pathDataNode.addCommand(path, fArr, c, pathDataNode.mChar, pathDataNode.mParams);
                c = pathDataNode.mChar;
            }
        }

        public void interpolatePathDataNode(PathDataNode pathDataNode, PathDataNode pathDataNode2, float f) {
            int i = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i >= fArr.length) {
                    return;
                }
                this.mParams[i] = (fArr[i] * (1.0f - f)) + (pathDataNode2.mParams[i] * f);
                i++;
            }
        }

        public PathDataNode(PathDataNode pathDataNode) {
            this.mChar = pathDataNode.mChar;
            float[] fArr = pathDataNode.mParams;
            this.mParams = VectorPathParser.copyOfRange(fArr, fArr.length);
        }
    }
}
