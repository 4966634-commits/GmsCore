package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class gy0 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("aviation_attitude", 178);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("timestamp_ms", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type));
        m4cVar.a(new yk7("system_time", 1, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, Profile$Type.UINT32));
        Profile$Type profile$Type2 = Profile$Type.SINT16;
        m4cVar.a(new yk7("pitch", 2, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 10430.38d, AudioStats.AUDIO_AMPLITUDE_NONE, "radians", false, profile$Type2));
        m4cVar.a(new yk7("roll", 3, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 10430.38d, AudioStats.AUDIO_AMPLITUDE_NONE, "radians", false, profile$Type2));
        m4cVar.a(new yk7("accel_lateral", 4, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s^2", false, profile$Type2));
        m4cVar.a(new yk7("accel_normal", 5, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s^2", false, profile$Type2));
        m4cVar.a(new yk7("turn_rate", 6, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "radians/second", false, profile$Type2));
        m4cVar.a(new yk7("stage", 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ATTITUDE_STAGE));
        m4cVar.a(new yk7("attitude_stage_complete", 8, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, Profile$Type.UINT8));
        m4cVar.a(new yk7("track", 9, 132, 10430.38d, AudioStats.AUDIO_AMPLITUDE_NONE, "radians", false, profile$Type));
        m4cVar.a(new yk7(zzfjs.zzaf, 10, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ATTITUDE_VALIDITY));
    }
}
