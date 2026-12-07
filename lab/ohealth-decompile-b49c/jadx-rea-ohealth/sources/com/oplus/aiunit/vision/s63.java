package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class s63 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("chrono_shot_data", 388);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("shot_speed", 0, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, Profile$Type.UINT32));
        m4cVar.a(new yk7("shot_num", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
    }
}
