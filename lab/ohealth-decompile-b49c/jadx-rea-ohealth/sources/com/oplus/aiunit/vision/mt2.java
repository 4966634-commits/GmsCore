package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class mt2 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("capabilities", 1);
        h = m4cVar;
        m4cVar.a(new yk7("languages", 0, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8Z));
        m4cVar.a(new yk7("sports", 1, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT_BITS_0));
        m4cVar.a(new yk7("workouts_supported", 21, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.WORKOUT_CAPABILITIES));
        m4cVar.a(new yk7("connectivity_supported", 23, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.CONNECTIVITY_CAPABILITIES));
    }
}
