package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class b2q extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("zones_target", 7);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("max_heart_rate", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("threshold_heart_rate", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("functional_threshold_power", 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("hr_calc_type", 5, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.HR_ZONE_CALC));
        m4cVar.a(new yk7("pwr_calc_type", 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.PWR_ZONE_CALC));
    }
}
