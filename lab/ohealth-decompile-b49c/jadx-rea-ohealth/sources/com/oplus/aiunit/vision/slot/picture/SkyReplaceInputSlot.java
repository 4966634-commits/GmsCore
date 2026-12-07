package com.oplus.aiunit.vision.slot.picture;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.o1;

/* loaded from: classes11.dex */
public class SkyReplaceInputSlot extends i78 {
    public Bitmap a;
    public Bitmap b;

    public SkyReplaceInputSlot(FrameDetector frameDetector) {
        super(frameDetector);
    }

    public Bitmap getBaseBitmap() {
        return this.a;
    }

    public Bitmap getSkyBitmap() {
        return this.b;
    }

    public int setBaseBitmap(Bitmap bitmap) {
        o1.a("SkyReplaceInputSlot", "setBaseBitmap");
        this.a = bitmap;
        removeFrameUnit("input_0");
        return transErrorCode(setBitmap(this.a, "input_0", Boolean.FALSE)).value();
    }

    public int setSkyBitmap(Bitmap bitmap) {
        o1.a("SkyReplaceInputSlot", "setSkyBitmap");
        this.b = bitmap;
        removeFrameUnit("sky");
        return transErrorCode(setBitmap(this.b, "sky", Boolean.FALSE)).value();
    }
}
