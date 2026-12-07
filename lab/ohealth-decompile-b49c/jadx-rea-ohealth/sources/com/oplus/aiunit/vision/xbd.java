package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class xbd extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("obdii_data", FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT16;
        m4cVar.a(new yk7("timestamp_ms", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type2));
        m4cVar.a(new yk7("time_offset", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.BYTE;
        m4cVar.a(new yk7("pid", 2, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("raw_data", 3, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("pid_data_size", 4, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
        m4cVar.a(new yk7("system_time", 5, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32));
        m4cVar.a(new yk7("start_timestamp", 6, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("start_timestamp_ms", 7, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type2));
    }
}
