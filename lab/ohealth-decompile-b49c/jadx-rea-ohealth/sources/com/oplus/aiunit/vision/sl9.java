package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class sl9 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("hsa_gyroscope_data", 376);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("timestamp_ms", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type));
        m4cVar.a(new yk7("sampling_interval", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "1/32768 s", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.SINT16;
        m4cVar.a(new yk7("gyro_x", 2, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 28.57143d, AudioStats.AUDIO_AMPLITUDE_NONE, "deg/s", false, profile$Type2));
        m4cVar.a(new yk7("gyro_y", 3, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 28.57143d, AudioStats.AUDIO_AMPLITUDE_NONE, "deg/s", false, profile$Type2));
        m4cVar.a(new yk7("gyro_z", 4, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 28.57143d, AudioStats.AUDIO_AMPLITUDE_NONE, "deg/s", false, profile$Type2));
        m4cVar.a(new yk7("timestamp_32k", 5, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "1/32768 s", false, Profile$Type.UINT32));
    }
}
