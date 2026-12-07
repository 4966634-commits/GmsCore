package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class u5i extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("set", 225);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 254, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("duration", 0, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.UINT32));
        Profile$Type profile$Type2 = Profile$Type.UINT16;
        m4cVar.a(new yk7("repetitions", 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("weight", 4, 132, 16.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg", false, profile$Type2));
        m4cVar.a(new yk7("set_type", 5, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SET_TYPE));
        m4cVar.a(new yk7("start_time", 6, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("category", 7, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EXERCISE_CATEGORY));
        m4cVar.a(new yk7("category_subtype", 8, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("weight_display_unit", 9, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FIT_BASE_UNIT));
        Profile$Type profile$Type3 = Profile$Type.MESSAGE_INDEX;
        m4cVar.a(new yk7("message_index", 10, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("wkt_step_index", 11, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
    }
}
