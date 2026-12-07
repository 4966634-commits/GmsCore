package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class cwj extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("spo2_data", 269);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("reading_spo2", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type));
        m4cVar.a(new yk7("reading_confidence", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("mode", 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPO2_MEASUREMENT_TYPE));
    }
}
