package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class t63 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("chrono_shot_session", 387);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.UINT32;
        m4cVar.a(new yk7("min_speed", 0, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        m4cVar.a(new yk7("max_speed", 1, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        m4cVar.a(new yk7("avg_speed", 2, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        m4cVar.a(new yk7("shot_count", 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("projectile_type", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.PROJECTILE_TYPE));
        m4cVar.a(new yk7("grain_weight", 5, 134, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "gr", false, profile$Type));
    }
}
