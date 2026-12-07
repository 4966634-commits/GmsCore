package com.google.zxing.multi.qrcode.detector;

import androidx.camera.video.AudioStats;
import com.oplus.aiunit.vision.er7;
import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes9.dex */
final class MultiFinderPatternFinder$ModuleSizeComparator implements Comparator<er7>, Serializable {
    private MultiFinderPatternFinder$ModuleSizeComparator() {
    }

    @Override // java.util.Comparator
    public int compare(er7 er7Var, er7 er7Var2) {
        double dI = er7Var2.i() - er7Var.i();
        if (dI < AudioStats.AUDIO_AMPLITUDE_NONE) {
            return -1;
        }
        return dI > AudioStats.AUDIO_AMPLITUDE_NONE ? 1 : 0;
    }
}
