package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class vl9 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("hsa_spo2_data", 305);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("processing_interval", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.UINT16));
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("reading_spo2", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type));
        m4cVar.a(new yk7("confidence", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
    }
}
