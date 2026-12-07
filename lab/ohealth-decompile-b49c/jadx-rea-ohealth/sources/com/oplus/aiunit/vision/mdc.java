package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class mdc extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("monitoring", 55);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("device_index", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DEVICE_INDEX));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("calories", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT32;
        m4cVar.a(new yk7("distance", 2, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("cycles", 3, 134, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "cycles", false, profile$Type2));
        m4cVar.d.get(4).k.add(new dtl(DBTableConstants.DBSportDetailTable.STEPS, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, DBTableConstants.DBSportDetailTable.STEPS));
        m4cVar.d.get(4).k.get(0).b(5, 6L);
        m4cVar.d.get(4).k.get(0).b(5, 1L);
        m4cVar.d.get(4).k.add(new dtl("strokes", 134, 2.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strokes"));
        m4cVar.d.get(4).k.get(1).b(5, 2L);
        m4cVar.d.get(4).k.get(1).b(5, 5L);
        m4cVar.a(new yk7("active_time", 4, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        m4cVar.a(new yk7("activity_type", 5, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ACTIVITY_TYPE));
        m4cVar.a(new yk7("activity_subtype", 6, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ACTIVITY_SUBTYPE));
        m4cVar.a(new yk7("activity_level", 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ACTIVITY_LEVEL));
        m4cVar.a(new yk7("distance_16", 8, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "100 * m", false, profile$Type));
        m4cVar.a(new yk7("cycles_16", 9, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "2 * cycles (steps)", false, profile$Type));
        m4cVar.a(new yk7("active_time_16", 10, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("local_timestamp", 11, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LOCAL_DATE_TIME));
        Profile$Type profile$Type3 = Profile$Type.SINT16;
        m4cVar.a(new yk7("temperature", 12, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type3));
        m4cVar.a(new yk7("temperature_min", 14, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type3));
        m4cVar.a(new yk7("temperature_max", 15, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type3));
        m4cVar.a(new yk7("activity_time", 16, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "minutes", false, profile$Type));
        m4cVar.a(new yk7("active_calories", 19, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type));
        m4cVar.a(new yk7("current_activity_type_intensity", 24, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        m4cVar.d.get(18).j.add(new dl7(5, false, 5, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(18).j.add(new dl7(28, false, 3, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        Profile$Type profile$Type4 = Profile$Type.UINT8;
        m4cVar.a(new yk7("timestamp_min_8", 25, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "min", false, profile$Type4));
        m4cVar.a(new yk7("timestamp_16", 26, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("heart_rate", 27, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type4));
        m4cVar.a(new yk7("intensity", 28, 2, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("duration_min", 29, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "min", false, profile$Type));
        m4cVar.a(new yk7("duration", 30, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        m4cVar.a(new yk7("ascent", 31, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("descent", 32, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("moderate_activity_minutes", 33, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "minutes", false, profile$Type));
        m4cVar.a(new yk7("vigorous_activity_minutes", 34, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "minutes", false, profile$Type));
    }
}
