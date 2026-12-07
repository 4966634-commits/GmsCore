package com.oplus.aiunit.vision.slot.ocr;

import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.result.ocr.OCRResult;

/* loaded from: classes11.dex */
public class OCROutputSlot extends j78 {
    public OCROutputSlot(l1 l1Var) {
        super(l1Var);
    }

    public OCRResult getResult() {
        return new OCRResult(getJsonResult());
    }
}
