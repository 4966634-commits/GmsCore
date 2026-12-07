package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;

/* loaded from: classes9.dex */
public class e27 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("exd_data_field_configuration", 201);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("screen_index", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("concept_field", 1, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        m4cVar.d.get(1).j.add(new dl7(2, false, 4, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(1).j.add(new dl7(3, false, 4, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("field_id", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("concept_count", 3, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("display_type", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EXD_DISPLAY_TYPE));
        m4cVar.a(new yk7(DBHealthReviewPlan.TITLE, 5, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
    }
}
