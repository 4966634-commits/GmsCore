package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class ecn extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("three_d_sensor_calibration", 167);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("sensor_type", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SENSOR_TYPE));
        Profile$Type profile$Type = Profile$Type.UINT32;
        m4cVar.a(new yk7("calibration_factor", 1, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.d.get(2).k.add(new dtl("accel_cal_factor", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "g"));
        m4cVar.d.get(2).k.get(0).b(0, 0L);
        m4cVar.d.get(2).k.add(new dtl("gyro_cal_factor", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "deg/s"));
        m4cVar.d.get(2).k.get(1).b(0, 1L);
        m4cVar.a(new yk7("calibration_divisor", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type));
        m4cVar.a(new yk7("level_shift", 3, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.SINT32;
        m4cVar.a(new yk7("offset_cal", 4, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("orientation_matrix", 5, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 65535.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
    }
}
