package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class h31 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("barometer_data", 209);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("timestamp_ms", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type));
        m4cVar.a(new yk7("sample_time_offset", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type));
        m4cVar.a(new yk7("baro_pres", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Pa", false, Profile$Type.UINT32));
    }
}
