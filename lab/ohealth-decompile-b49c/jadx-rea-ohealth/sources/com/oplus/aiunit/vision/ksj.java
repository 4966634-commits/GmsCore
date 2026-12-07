package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class ksj extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("software", 35);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("version", 3, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("part_number", 5, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
    }
}
