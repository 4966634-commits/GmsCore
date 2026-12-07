package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class eg6 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("dive_gas", 259);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("helium_content", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type));
        m4cVar.a(new yk7("oxygen_content", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type));
        m4cVar.a(new yk7("status", 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DIVE_GAS_STATUS));
        m4cVar.a(new yk7("mode", 3, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DIVE_GAS_MODE));
    }
}
