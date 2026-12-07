package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class v84 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("course", 31);
        h = m4cVar;
        m4cVar.a(new yk7("sport", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("name", 5, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
        m4cVar.a(new yk7("capabilities", 6, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.COURSE_CAPABILITIES));
        m4cVar.a(new yk7("sub_sport", 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
    }
}
