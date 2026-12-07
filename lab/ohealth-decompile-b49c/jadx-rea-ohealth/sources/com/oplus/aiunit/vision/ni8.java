package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.fastjson.asm.Opcodes;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class ni8 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("gps_metadata", Opcodes.IF_ICMPNE);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT16;
        m4cVar.a(new yk7("timestamp_ms", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.SINT32;
        m4cVar.a(new yk7("position_lat", 1, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type3));
        m4cVar.a(new yk7("position_long", 2, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type3));
        Profile$Type profile$Type4 = Profile$Type.UINT32;
        m4cVar.a(new yk7("enhanced_altitude", 3, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type4));
        m4cVar.a(new yk7("enhanced_speed", 4, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.a(new yk7("heading", 5, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type2));
        m4cVar.a(new yk7("utc_timestamp", 6, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("velocity", 7, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, Profile$Type.SINT16));
    }
}
