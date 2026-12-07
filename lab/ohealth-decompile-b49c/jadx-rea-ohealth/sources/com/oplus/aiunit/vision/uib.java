package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;

/* loaded from: classes9.dex */
public class uib extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("max_met_data", ScreenMirrorSportProto.OPPO_SPORT_TYPE.CHEST_TRAINING_VALUE);
        h = m4cVar;
        m4cVar.a(new yk7("update_time", 0, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7(DBTableConstants.PhysicalFitnessTable.VO2_MAX, 2, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mL/kg/min", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("sport", 5, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("sub_sport", 6, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
        m4cVar.a(new yk7("max_met_category", 8, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MAX_MET_CATEGORY));
        m4cVar.a(new yk7("calibrated_data", 9, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BOOL));
        m4cVar.a(new yk7("hr_source", 12, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MAX_MET_HEART_RATE_SOURCE));
        m4cVar.a(new yk7("speed_source", 13, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MAX_MET_SPEED_SOURCE));
    }
}
