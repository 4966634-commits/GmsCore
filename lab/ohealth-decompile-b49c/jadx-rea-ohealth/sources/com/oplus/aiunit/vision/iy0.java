package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.aztec.decoder.Decoder;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class iy0 implements ylf {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073 A[LOOP:0: B:36:0x0071->B:37:0x0073, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3  */
    @Override // com.oplus.aiunit.vision.ylf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        v2h[] v2hVarArrB;
        int iC;
        NotFoundException notFoundException;
        v2h[] v2hVarArrB2;
        int iC2;
        FormatException formatException;
        v2h[] v2hVarArr;
        List<byte[]> listA;
        String strB;
        w2h w2hVar;
        hy0 hy0VarA;
        gp5 gp5Var = new gp5(xk1Var.a());
        o85 o85VarC = null;
        try {
            hy0VarA = gp5Var.a(false);
            v2hVarArrB = hy0VarA.b();
            try {
                iC = hy0VarA.c();
            } catch (FormatException e) {
                e = e;
                iC = 0;
                iC2 = iC;
                formatException = e;
                v2hVarArrB2 = v2hVarArrB;
                notFoundException = null;
                if (o85VarC == null) {
                }
                v2hVarArr = v2hVarArrB2;
                int i = iC2;
                if (map != null) {
                    while (i < r0) {
                    }
                }
                m2h m2hVar = new m2h(o85VarC.k(), o85VarC.g(), o85VarC.e(), v2hVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
                listA = o85VarC.a();
                if (listA != null) {
                }
                strB = o85VarC.b();
                if (strB != null) {
                }
                m2hVar.h(ResultMetadataType.ERRORS_CORRECTED, Integer.valueOf(i + o85VarC.d().intValue()));
                m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + o85VarC.j());
                return m2hVar;
            } catch (NotFoundException e2) {
                e = e2;
                iC = 0;
                v2h[] v2hVarArr2 = v2hVarArrB;
                notFoundException = e;
                v2hVarArrB2 = v2hVarArr2;
                iC2 = iC;
                formatException = null;
                if (o85VarC == null) {
                }
                v2hVarArr = v2hVarArrB2;
                int i2 = iC2;
                if (map != null) {
                }
                m2h m2hVar2 = new m2h(o85VarC.k(), o85VarC.g(), o85VarC.e(), v2hVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
                listA = o85VarC.a();
                if (listA != null) {
                }
                strB = o85VarC.b();
                if (strB != null) {
                }
                m2hVar2.h(ResultMetadataType.ERRORS_CORRECTED, Integer.valueOf(i2 + o85VarC.d().intValue()));
                m2hVar2.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + o85VarC.j());
                return m2hVar2;
            }
        } catch (FormatException e3) {
            e = e3;
            v2hVarArrB = null;
        } catch (NotFoundException e4) {
            e = e4;
            v2hVarArrB = null;
        }
        try {
            iC2 = iC;
            formatException = null;
            o85VarC = new Decoder().c(hy0VarA);
            v2hVarArrB2 = v2hVarArrB;
            notFoundException = null;
        } catch (FormatException e5) {
            e = e5;
            iC2 = iC;
            formatException = e;
            v2hVarArrB2 = v2hVarArrB;
            notFoundException = null;
            if (o85VarC == null) {
            }
            v2hVarArr = v2hVarArrB2;
            int i22 = iC2;
            if (map != null) {
            }
            m2h m2hVar22 = new m2h(o85VarC.k(), o85VarC.g(), o85VarC.e(), v2hVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
            listA = o85VarC.a();
            if (listA != null) {
            }
            strB = o85VarC.b();
            if (strB != null) {
            }
            m2hVar22.h(ResultMetadataType.ERRORS_CORRECTED, Integer.valueOf(i22 + o85VarC.d().intValue()));
            m2hVar22.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + o85VarC.j());
            return m2hVar22;
        } catch (NotFoundException e6) {
            e = e6;
            v2h[] v2hVarArr22 = v2hVarArrB;
            notFoundException = e;
            v2hVarArrB2 = v2hVarArr22;
            iC2 = iC;
            formatException = null;
            if (o85VarC == null) {
            }
            v2hVarArr = v2hVarArrB2;
            int i222 = iC2;
            if (map != null) {
            }
            m2h m2hVar222 = new m2h(o85VarC.k(), o85VarC.g(), o85VarC.e(), v2hVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
            listA = o85VarC.a();
            if (listA != null) {
            }
            strB = o85VarC.b();
            if (strB != null) {
            }
            m2hVar222.h(ResultMetadataType.ERRORS_CORRECTED, Integer.valueOf(i222 + o85VarC.d().intValue()));
            m2hVar222.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + o85VarC.j());
            return m2hVar222;
        }
        if (o85VarC == null) {
            try {
                hy0 hy0VarA2 = gp5Var.a(true);
                v2hVarArrB2 = hy0VarA2.b();
                iC2 = hy0VarA2.c();
                o85VarC = new Decoder().c(hy0VarA2);
            } catch (FormatException | NotFoundException e7) {
                if (notFoundException != null) {
                    throw notFoundException;
                }
                if (formatException != null) {
                    throw formatException;
                }
                throw e7;
            }
        }
        v2hVarArr = v2hVarArrB2;
        int i2222 = iC2;
        if (map != null && (w2hVar = (w2h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (v2h v2hVar : v2hVarArr) {
                w2hVar.a(v2hVar);
            }
        }
        m2h m2hVar2222 = new m2h(o85VarC.k(), o85VarC.g(), o85VarC.e(), v2hVarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
        listA = o85VarC.a();
        if (listA != null) {
            m2hVar2222.h(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        strB = o85VarC.b();
        if (strB != null) {
            m2hVar2222.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        m2hVar2222.h(ResultMetadataType.ERRORS_CORRECTED, Integer.valueOf(i2222 + o85VarC.d().intValue()));
        m2hVar2222.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]z" + o85VarC.j());
        return m2hVar2222;
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h b(xk1 xk1Var) throws NotFoundException, FormatException {
        return a(xk1Var, null);
    }

    @Override // com.oplus.aiunit.vision.ylf
    public void reset() {
    }
}
