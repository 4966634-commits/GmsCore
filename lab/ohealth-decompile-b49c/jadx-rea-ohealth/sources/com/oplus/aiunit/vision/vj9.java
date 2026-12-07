package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class vj9 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("hrv", 78);
        h = m4cVar;
        m4cVar.a(new yk7("time", 0, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.UINT16));
    }
}
