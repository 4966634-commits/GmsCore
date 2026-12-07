package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class zuj extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("split", 312);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("split_type", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPLIT_TYPE));
        Profile$Type profile$Type = Profile$Type.UINT32;
        m4cVar.a(new yk7("total_elapsed_time", 1, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("total_timer_time", 2, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("total_distance", 3, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        m4cVar.a(new yk7("avg_speed", 4, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("start_time", 9, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.UINT16;
        m4cVar.a(new yk7("total_ascent", 13, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        m4cVar.a(new yk7("total_descent", 14, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type3));
        Profile$Type profile$Type4 = Profile$Type.SINT32;
        m4cVar.a(new yk7("start_position_lat", 21, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type4));
        m4cVar.a(new yk7("start_position_long", 22, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type4));
        m4cVar.a(new yk7("end_position_lat", 23, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type4));
        m4cVar.a(new yk7("end_position_long", 24, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type4));
        m4cVar.a(new yk7("max_speed", 25, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        m4cVar.a(new yk7("avg_vert_speed", 26, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type4));
        m4cVar.a(new yk7("end_time", 27, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("total_calories", 28, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type));
        m4cVar.a(new yk7("start_elevation", 74, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        m4cVar.a(new yk7("total_moving_time", 110, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
    }
}
