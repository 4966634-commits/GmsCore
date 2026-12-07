package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class cse extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("power_zone", 9);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("high_value", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("name", 2, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
    }
}
