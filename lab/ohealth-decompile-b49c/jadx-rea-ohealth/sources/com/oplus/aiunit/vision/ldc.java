package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class ldc extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("monitoring_info", 103);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("local_timestamp", 0, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.LOCAL_DATE_TIME));
        m4cVar.a(new yk7("activity_type", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ACTIVITY_TYPE));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("cycles_to_distance", 3, 132, 5000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/cycle", false, profile$Type));
        m4cVar.a(new yk7("cycles_to_calories", 4, 132, 5000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal/cycle", false, profile$Type));
        m4cVar.a(new yk7("resting_metabolic_rate", 5, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal / day", false, profile$Type));
    }
}
