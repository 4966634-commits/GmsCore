package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes9.dex */
public final class s1e implements ylf {
    public static final m2h[] a = new m2h[0];

    public static m2h[] c(xk1 xk1Var, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException, ChecksumException, FormatException {
        ArrayList arrayList = new ArrayList();
        r1e r1eVarC = ip5.c(xk1Var, map, z);
        for (v2h[] v2hVarArr : r1eVarC.b()) {
            o85 o85VarI = u1e.i(r1eVarC.a(), v2hVarArr[4], v2hVarArr[5], v2hVarArr[6], v2hVarArr[7], f(v2hVarArr), d(v2hVarArr));
            m2h m2hVar = new m2h(o85VarI.k(), o85VarI.g(), v2hVarArr, BarcodeFormat.PDF_417);
            m2hVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, o85VarI.b());
            m2hVar.h(ResultMetadataType.ERRORS_CORRECTED, o85VarI.d());
            m2hVar.h(ResultMetadataType.ERASURES_CORRECTED, o85VarI.c());
            t1e t1eVar = (t1e) o85VarI.f();
            if (t1eVar != null) {
                m2hVar.h(ResultMetadataType.PDF417_EXTRA_METADATA, t1eVar);
            }
            m2hVar.h(ResultMetadataType.ORIENTATION, Integer.valueOf(r1eVarC.c()));
            m2hVar.h(ResultMetadataType.SYMBOLOGY_IDENTIFIER, "]L" + o85VarI.j());
            arrayList.add(m2hVar);
        }
        return (m2h[]) arrayList.toArray(a);
    }

    public static int d(v2h[] v2hVarArr) {
        return Math.max(Math.max(e(v2hVarArr[0], v2hVarArr[4]), (e(v2hVarArr[6], v2hVarArr[2]) * 17) / 18), Math.max(e(v2hVarArr[1], v2hVarArr[5]), (e(v2hVarArr[7], v2hVarArr[3]) * 17) / 18));
    }

    public static int e(v2h v2hVar, v2h v2hVar2) {
        if (v2hVar == null || v2hVar2 == null) {
            return 0;
        }
        return (int) Math.abs(v2hVar.c() - v2hVar2.c());
    }

    public static int f(v2h[] v2hVarArr) {
        return Math.min(Math.min(g(v2hVarArr[0], v2hVarArr[4]), (g(v2hVarArr[6], v2hVarArr[2]) * 17) / 18), Math.min(g(v2hVarArr[1], v2hVarArr[5]), (g(v2hVarArr[7], v2hVarArr[3]) * 17) / 18));
    }

    public static int g(v2h v2hVar, v2h v2hVar2) {
        if (v2hVar == null || v2hVar2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(v2hVar.c() - v2hVar2.c());
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        m2h m2hVar;
        m2h[] m2hVarArrC = c(xk1Var, map, false);
        if (m2hVarArrC.length == 0 || (m2hVar = m2hVarArrC[0]) == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        return m2hVar;
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h b(xk1 xk1Var) throws NotFoundException, ChecksumException, FormatException {
        return a(xk1Var, null);
    }

    @Override // com.oplus.aiunit.vision.ylf
    public void reset() {
    }
}
