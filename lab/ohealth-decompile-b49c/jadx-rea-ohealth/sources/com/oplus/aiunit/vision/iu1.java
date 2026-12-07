package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public class iu1 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("blood_pressure", 51);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("systolic_pressure", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mmHg", false, profile$Type));
        m4cVar.a(new yk7("diastolic_pressure", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mmHg", false, profile$Type));
        m4cVar.a(new yk7("mean_arterial_pressure", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mmHg", false, profile$Type));
        m4cVar.a(new yk7("map_3_sample_mean", 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mmHg", false, profile$Type));
        m4cVar.a(new yk7("map_morning_values", 4, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mmHg", false, profile$Type));
        m4cVar.a(new yk7("map_evening_values", 5, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mmHg", false, profile$Type));
        m4cVar.a(new yk7("heart_rate", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, Profile$Type.UINT8));
        m4cVar.a(new yk7(DBTableConstants.DBHeartRateTable.HEART_RATE_TYPE, 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.HR_TYPE));
        m4cVar.a(new yk7("status", 8, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BP_STATUS));
        m4cVar.a(new yk7("user_profile_index", 9, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
    }
}
