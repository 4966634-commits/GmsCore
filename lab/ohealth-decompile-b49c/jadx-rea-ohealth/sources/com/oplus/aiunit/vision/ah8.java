package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class ah8 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("goal", 15);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("sport", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("sub_sport", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("start_date", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("end_date", 3, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("type", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.GOAL));
        Profile$Type profile$Type2 = Profile$Type.UINT32;
        m4cVar.a(new yk7("value", 5, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.BOOL;
        m4cVar.a(new yk7("repeat", 6, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("target_value", 7, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("recurrence", 8, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.GOAL_RECURRENCE));
        m4cVar.a(new yk7("recurrence_value", 9, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("enabled", 10, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("source", 11, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.GOAL_SOURCE));
    }
}
