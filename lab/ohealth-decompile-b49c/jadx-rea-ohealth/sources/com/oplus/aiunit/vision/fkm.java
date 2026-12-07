package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class fkm extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("tank_summary", 323);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("sensor", 0, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ANT_CHANNEL_ID));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("start_pressure", 1, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bar", false, profile$Type));
        m4cVar.a(new yk7("end_pressure", 2, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bar", false, profile$Type));
        m4cVar.a(new yk7("volume_used", 3, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "L", false, Profile$Type.UINT32));
    }
}
