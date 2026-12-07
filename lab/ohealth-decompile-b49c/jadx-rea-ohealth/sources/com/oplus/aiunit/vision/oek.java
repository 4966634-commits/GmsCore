package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class oek extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("sport", 12);
        h = m4cVar;
        m4cVar.a(new yk7("sport", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("sub_sport", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
        m4cVar.a(new yk7("name", 3, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
    }
}
