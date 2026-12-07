package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import java.util.List;

/* loaded from: classes3.dex */
public final class yiq extends gnq {
    public yiq(k6t k6tVar, String str) {
        super(str);
    }

    @Override // com.oplus.aiunit.vision.gnq
    public final ioq c(krr krrVar, List<ioq> list) {
        return new dmq(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
    }
}
