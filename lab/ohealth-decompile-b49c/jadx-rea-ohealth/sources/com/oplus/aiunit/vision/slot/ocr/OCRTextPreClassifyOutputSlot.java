package com.oplus.aiunit.vision.slot.ocr;

import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.result.ocr.OCRTextPreClassifyResult;

/* loaded from: classes11.dex */
public class OCRTextPreClassifyOutputSlot extends j78 {
    public OCRTextPreClassifyOutputSlot(l1 l1Var) {
        super(l1Var);
    }

    public OCRTextPreClassifyResult getTextPreClassifyResult() {
        return OCRTextPreClassifyResult.fromJson(getJsonResult());
    }
}
