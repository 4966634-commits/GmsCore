package com.oplus.aiunit.vision;

import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class zgd implements ylf {
    public static float e(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }

    public static void f(ul1 ul1Var, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i2 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iL = ul1Var.l();
        if (i >= iL) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z = !ul1Var.g(i);
        while (i < iL) {
            if (ul1Var.g(i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                i2++;
                if (i2 == length) {
                    break;
                }
                iArr[i2] = 1;
                z = !z;
            }
            i++;
        }
        if (i2 != length) {
            if (i2 != length - 1 || i != iL) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public static void g(ul1 ul1Var, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean zG = ul1Var.g(i);
        while (i > 0 && length >= 0) {
            i--;
            if (ul1Var.g(i) != zG) {
                length--;
                zG = !zG;
            }
        }
        if (length >= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        f(ul1Var, i + 1, iArr);
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        try {
            return d(xk1Var, map);
        } catch (NotFoundException e) {
            if (map == null || !map.containsKey(DecodeHintType.TRY_HARDER) || !xk1Var.e()) {
                throw e;
            }
            xk1 xk1VarF = xk1Var.f();
            m2h m2hVarD = this.d(xk1VarF, map);
            Map<ResultMetadataType, Object> mapD = m2hVarD.d();
            int iIntValue = 270;
            if (mapD != null) {
                ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                if (mapD.containsKey(resultMetadataType)) {
                    iIntValue = (((Integer) mapD.get(resultMetadataType)).intValue() + 270) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
                }
            }
            m2hVarD.h(ResultMetadataType.ORIENTATION, Integer.valueOf(iIntValue));
            v2h[] v2hVarArrE = m2hVarD.e();
            if (v2hVarArrE != null) {
                int iC = xk1VarF.c();
                for (int i = 0; i < v2hVarArrE.length; i++) {
                    v2hVarArrE[i] = new v2h((iC - v2hVarArrE[i].d()) - 1.0f, v2hVarArrE[i].c());
                }
            }
            return m2hVarD;
        }
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h b(xk1 xk1Var) throws NotFoundException, FormatException {
        return a(xk1Var, null);
    }

    public abstract m2h c(int i, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    public final m2h d(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException {
        Map<DecodeHintType, ?> map2;
        int i;
        int i2;
        Map<DecodeHintType, ?> map3 = map;
        int iD = xk1Var.d();
        int iC = xk1Var.c();
        ul1 ul1Var = new ul1(iD);
        int i3 = 1;
        boolean z = map3 != null && map3.containsKey(DecodeHintType.TRY_HARDER);
        int iMax = Math.max(1, iC >> (z ? 8 : 5));
        int i4 = z ? iC : 15;
        int i5 = iC / 2;
        int i6 = 0;
        while (i6 < i4) {
            int i7 = i6 + 1;
            int i8 = i7 / 2;
            if ((i6 & 1) != 0) {
                i8 = -i8;
            }
            int i9 = (i8 * iMax) + i5;
            if (i9 < 0 || i9 >= iC) {
                break;
            }
            try {
                ul1Var = xk1Var.b(i9, ul1Var);
                int i10 = 0;
                while (i10 < 2) {
                    if (i10 == i3) {
                        ul1Var.p();
                        if (map3 != null) {
                            DecodeHintType decodeHintType = DecodeHintType.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(decodeHintType)) {
                                EnumMap enumMap = new EnumMap(DecodeHintType.class);
                                enumMap.putAll(map3);
                                enumMap.remove(decodeHintType);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        m2h m2hVarC = c(i9, ul1Var, map3);
                        if (i10 == i3) {
                            try {
                                m2hVarC.h(ResultMetadataType.ORIENTATION, 180);
                                v2h[] v2hVarArrE = m2hVarC.e();
                                if (v2hVarArrE != null) {
                                    i2 = i3;
                                    float f = iD;
                                    try {
                                        map2 = map3;
                                    } catch (ReaderException unused) {
                                        map2 = map3;
                                    }
                                    try {
                                        i = iD;
                                        try {
                                            v2hVarArrE[0] = new v2h((f - v2hVarArrE[0].c()) - 1.0f, v2hVarArrE[0].d());
                                            v2hVarArrE[i2] = new v2h((f - v2hVarArrE[i2].c()) - 1.0f, v2hVarArrE[i2].d());
                                        } catch (ReaderException unused2) {
                                            continue;
                                            i10++;
                                            map3 = map2;
                                            i3 = i2;
                                            iD = i;
                                        }
                                    } catch (ReaderException unused3) {
                                        i = iD;
                                        i10++;
                                        map3 = map2;
                                        i3 = i2;
                                        iD = i;
                                    }
                                }
                            } catch (ReaderException unused4) {
                                map2 = map3;
                                i = iD;
                                i2 = i3;
                            }
                        }
                        return m2hVarC;
                    } catch (ReaderException unused5) {
                        map2 = map3;
                        i = iD;
                        i2 = i3;
                    }
                }
            } catch (NotFoundException unused6) {
            }
            i6 = i7;
            i3 = i3;
            iD = iD;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.oplus.aiunit.vision.ylf
    public void reset() {
    }
}
