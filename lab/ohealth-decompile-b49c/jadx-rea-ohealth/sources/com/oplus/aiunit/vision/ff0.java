package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class ff0 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("ant_channel_id", 82);
        h = m4cVar;
        m4cVar.a(new yk7("channel_number", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
        Profile$Type profile$Type = Profile$Type.UINT8Z;
        m4cVar.a(new yk7("device_type", 1, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("device_number", 2, 139, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16Z));
        m4cVar.a(new yk7("transmission_type", 3, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("device_index", 4, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DEVICE_INDEX));
    }
}
