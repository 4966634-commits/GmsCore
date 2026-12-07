package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes9.dex */
public final class gkc extends zgd {
    public static final byn[] b = new byn[0];
    public final byn[] a;

    public gkc(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new en6());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new xxn());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new fn6());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new cyn());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new en6());
            arrayList.add(new fn6());
            arrayList.add(new cyn());
        }
        this.a = (byn[]) arrayList.toArray(b);
    }

    @Override // com.oplus.aiunit.vision.zgd
    public m2h c(int i, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException {
        int[] iArrP = byn.p(ul1Var);
        for (byn bynVar : this.a) {
            try {
                m2h m2hVarM = bynVar.m(i, ul1Var, iArrP, map);
                boolean z = m2hVarM.b() == BarcodeFormat.EAN_13 && m2hVarM.f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                boolean z2 = collection == null || collection.contains(BarcodeFormat.UPC_A);
                if (!z || !z2) {
                    return m2hVarM;
                }
                m2h m2hVar = new m2h(m2hVarM.f().substring(1), m2hVarM.c(), m2hVarM.e(), BarcodeFormat.UPC_A);
                m2hVar.g(m2hVarM.d());
                return m2hVar;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.oplus.aiunit.vision.zgd, com.oplus.aiunit.vision.ylf
    public void reset() {
        for (byn bynVar : this.a) {
            bynVar.reset();
        }
    }
}
