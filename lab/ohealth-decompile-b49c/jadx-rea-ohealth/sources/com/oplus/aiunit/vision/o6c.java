package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class o6c extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("met_zone", 10);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("high_bpm", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("calories", 2, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal / min", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("fat_calories", 3, 2, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal / min", false, profile$Type));
    }
}
