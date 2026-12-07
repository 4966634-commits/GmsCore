package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class mp5 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("developer_data_id", 207);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.BYTE;
        m4cVar.a(new yk7("developer_id", 0, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("application_id", 1, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("manufacturer_id", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MANUFACTURER));
        m4cVar.a(new yk7("developer_data_index", 3, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
        m4cVar.a(new yk7("application_version", 4, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32));
    }
}
