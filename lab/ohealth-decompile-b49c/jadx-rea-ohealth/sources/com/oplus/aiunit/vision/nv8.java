package com.oplus.aiunit.vision;

import androidx.media3.common.C;

/* loaded from: classes11.dex */
public interface nv8 {
    static long a(long j) {
        if (fwk.L()) {
            if (j < 180) {
                return 180L;
            }
            if (j > 3600) {
                return 3600L;
            }
        } else {
            if (j < 120) {
                return 120L;
            }
            if (j > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                return C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            }
        }
        return j;
    }
}
