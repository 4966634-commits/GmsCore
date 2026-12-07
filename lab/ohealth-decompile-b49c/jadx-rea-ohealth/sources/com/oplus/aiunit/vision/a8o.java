package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public class a8o extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("user_profile", 3);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("friendly_name", 0, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
        m4cVar.a(new yk7("gender", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.GENDER));
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("age", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "years", false, profile$Type));
        m4cVar.a(new yk7(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, 3, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT16;
        m4cVar.a(new yk7("weight", 4, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg", false, profile$Type2));
        m4cVar.a(new yk7("language", 5, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LANGUAGE));
        Profile$Type profile$Type3 = Profile$Type.DISPLAY_MEASURE;
        m4cVar.a(new yk7("elev_setting", 6, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("weight_setting", 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("resting_heart_rate", 8, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type));
        m4cVar.a(new yk7("default_max_running_heart_rate", 9, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type));
        m4cVar.a(new yk7("default_max_biking_heart_rate", 10, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type));
        m4cVar.a(new yk7("default_max_heart_rate", 11, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type));
        m4cVar.a(new yk7("hr_setting", 12, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DISPLAY_HEART));
        m4cVar.a(new yk7("speed_setting", 13, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("dist_setting", 14, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("power_setting", 16, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DISPLAY_POWER));
        m4cVar.a(new yk7("activity_class", 17, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ACTIVITY_CLASS));
        m4cVar.a(new yk7("position_setting", 18, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DISPLAY_POSITION));
        m4cVar.a(new yk7("temperature_setting", 21, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("local_id", 22, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.USER_LOCAL_ID));
        m4cVar.a(new yk7("global_id", 23, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        Profile$Type profile$Type4 = Profile$Type.LOCALTIME_INTO_DAY;
        m4cVar.a(new yk7("wake_time", 28, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("sleep_time", 29, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("height_setting", 30, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("user_running_step_length", 31, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("user_walking_step_length", 32, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("depth_setting", 47, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("dive_count", 49, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32));
    }
}
