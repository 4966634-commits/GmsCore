package com.oplus.aiunit.vision.slot.gesture;

import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.result.gesture.GestureResultList;

/* loaded from: classes11.dex */
public class GestureOutputSlot extends j78 {
    public GestureOutputSlot(FrameDetector frameDetector) {
        super(frameDetector);
    }

    public GestureResultList getHandList() {
        return GestureResultList.fromJson(getJsonResult());
    }
}
