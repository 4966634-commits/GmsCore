package com.oplus.aiunit.vision;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes.dex */
public final class fkc implements ylf {
    public static final ylf[] c = new ylf[0];
    public Map<DecodeHintType, ?> a;
    public ylf[] b;

    @Override // com.oplus.aiunit.vision.ylf
    public m2h a(xk1 xk1Var, Map<DecodeHintType, ?> map) throws NotFoundException {
        e(map);
        return c(xk1Var);
    }

    @Override // com.oplus.aiunit.vision.ylf
    public m2h b(xk1 xk1Var) throws NotFoundException {
        e(null);
        return c(xk1Var);
    }

    public final m2h c(xk1 xk1Var) throws NotFoundException {
        ylf[] ylfVarArr = this.b;
        if (ylfVarArr != null) {
            for (ylf ylfVar : ylfVarArr) {
                if (Thread.currentThread().isInterrupted()) {
                    throw NotFoundException.getNotFoundInstance();
                }
                try {
                    return ylfVar.a(xk1Var, this.a);
                } catch (ReaderException unused) {
                }
            }
            Map<DecodeHintType, ?> map = this.a;
            if (map != null && map.containsKey(DecodeHintType.ALSO_INVERTED)) {
                xk1Var.a().c();
                for (ylf ylfVar2 : this.b) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    try {
                        return ylfVar2.a(xk1Var, this.a);
                    } catch (ReaderException unused2) {
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public m2h d(xk1 xk1Var) throws NotFoundException {
        if (this.b == null) {
            e(null);
        }
        return c(xk1Var);
    }

    public void e(Map<DecodeHintType, ?> map) {
        this.a = map;
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z2 = collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.UPC_E) || collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.CODABAR) || collection.contains(BarcodeFormat.CODE_39) || collection.contains(BarcodeFormat.CODE_93) || collection.contains(BarcodeFormat.CODE_128) || collection.contains(BarcodeFormat.ITF) || collection.contains(BarcodeFormat.RSS_14) || collection.contains(BarcodeFormat.RSS_EXPANDED);
            if (z2 && !z) {
                arrayList.add(new ekc(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new z4f());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new my4());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new iy0());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new s1e());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new xib());
            }
            if (z2 && z) {
                arrayList.add(new ekc(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z) {
                arrayList.add(new ekc(map));
            }
            arrayList.add(new z4f());
            arrayList.add(new my4());
            arrayList.add(new iy0());
            arrayList.add(new s1e());
            arrayList.add(new xib());
            if (z) {
                arrayList.add(new ekc(map));
            }
        }
        this.b = (ylf[]) arrayList.toArray(c);
    }

    @Override // com.oplus.aiunit.vision.ylf
    public void reset() {
        ylf[] ylfVarArr = this.b;
        if (ylfVarArr != null) {
            for (ylf ylfVar : ylfVarArr) {
                ylfVar.reset();
            }
        }
    }
}
