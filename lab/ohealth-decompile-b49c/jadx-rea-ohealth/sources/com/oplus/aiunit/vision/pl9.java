package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class pl9 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("hsa_body_battery_data", 314);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("processing_interval", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.UINT16));
        m4cVar.a(new yk7(DBPhysicalMentalAchievement.LEVEL, 1, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, Profile$Type.SINT8));
        Profile$Type profile$Type = Profile$Type.SINT16;
        m4cVar.a(new yk7("charged", 2, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("uncharged", 3, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
    }
}
