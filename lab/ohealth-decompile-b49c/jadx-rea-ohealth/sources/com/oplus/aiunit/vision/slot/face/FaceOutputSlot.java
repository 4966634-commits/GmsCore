package com.oplus.aiunit.vision.slot.face;

import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.result.face.FaceResultList;

/* loaded from: classes11.dex */
public class FaceOutputSlot extends j78 {
    public FaceOutputSlot(l1 l1Var) {
        super(l1Var);
    }

    public FaceResultList getFaceList() {
        return FaceResultList.fromJson(getJsonResult());
    }
}
