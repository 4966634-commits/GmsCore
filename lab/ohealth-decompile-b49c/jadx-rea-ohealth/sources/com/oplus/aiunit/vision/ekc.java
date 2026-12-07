package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes9.dex */
public final class ekc extends zgd {
    public static final zgd[] b = new zgd[0];
    public final zgd[] a;

    public ekc(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new gkc(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new nb3(z));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new ob3());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new mb3());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new hx9());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new lb3());
            }
            if (collection.contains(BarcodeFormat.RSS_14)) {
                arrayList.add(new kkf());
            }
            if (collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                arrayList.add(new lkf());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new gkc(map));
            arrayList.add(new nb3());
            arrayList.add(new lb3());
            arrayList.add(new ob3());
            arrayList.add(new mb3());
            arrayList.add(new hx9());
            arrayList.add(new kkf());
            arrayList.add(new lkf());
        }
        this.a = (zgd[]) arrayList.toArray(b);
    }

    @Override // com.oplus.aiunit.vision.zgd
    public m2h c(int i, ul1 ul1Var, Map<DecodeHintType, ?> map) throws NotFoundException {
        zgd[] zgdVarArr = this.a;
        for (int i2 = 0; i2 < zgdVarArr.length; i2++) {
            try {
                return zgdVarArr[i2].c(i, ul1Var, map);
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.oplus.aiunit.vision.zgd, com.oplus.aiunit.vision.ylf
    public void reset() {
        for (zgd zgdVar : this.a) {
            zgdVar.reset();
        }
    }
}
