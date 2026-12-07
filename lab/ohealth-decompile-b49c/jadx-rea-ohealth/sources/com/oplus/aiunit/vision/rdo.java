package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class rdo extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("video_clip", 187);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("clip_number", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("start_timestamp", 1, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("start_timestamp_ms", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("end_timestamp", 3, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("end_timestamp_ms", 4, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type3 = Profile$Type.UINT32;
        m4cVar.a(new yk7("clip_start", 6, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type3));
        m4cVar.a(new yk7("clip_end", 7, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type3));
    }
}
