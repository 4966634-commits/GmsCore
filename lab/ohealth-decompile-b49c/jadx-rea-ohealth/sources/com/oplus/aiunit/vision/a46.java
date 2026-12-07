package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class a46 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("device_settings", 2);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("active_time_zone", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT32;
        m4cVar.a(new yk7("utc_offset", 1, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("time_offset", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        m4cVar.a(new yk7("time_mode", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.TIME_MODE));
        m4cVar.a(new yk7("time_zone_offset", 5, 1, 4.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "hr", false, Profile$Type.SINT8));
        m4cVar.a(new yk7("backlight_mode", 12, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BACKLIGHT_MODE));
        Profile$Type profile$Type3 = Profile$Type.BOOL;
        m4cVar.a(new yk7("activity_tracker_enabled", 36, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("clock_time", 39, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type4 = Profile$Type.UINT16;
        m4cVar.a(new yk7("pages_enabled", 40, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("move_alert_enabled", 46, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("date_mode", 47, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_MODE));
        Profile$Type profile$Type5 = Profile$Type.DISPLAY_ORIENTATION;
        m4cVar.a(new yk7("display_orientation", 55, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("mounting_side", 56, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SIDE));
        m4cVar.a(new yk7("default_page", 57, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("autosync_min_steps", 58, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, DBTableConstants.DBSportDetailTable.STEPS, false, profile$Type4));
        m4cVar.a(new yk7("autosync_min_time", 59, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "minutes", false, profile$Type4));
        m4cVar.a(new yk7("lactate_threshold_autodetect_enabled", 80, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("ble_auto_upload_enabled", 86, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("auto_sync_frequency", 89, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.AUTO_SYNC_FREQUENCY));
        m4cVar.a(new yk7("auto_activity_detect", 90, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.AUTO_ACTIVITY_DETECT));
        m4cVar.a(new yk7("number_of_screens", 94, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("smart_notification_display_orientation", 95, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("tap_interface", 134, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SWITCH));
        m4cVar.a(new yk7("tap_sensitivity", FitnessProto$FitnessCmdId.CMD_MCU_EXERCISE_TIME_GOAL_VALUE, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.TAP_SENSITIVITY));
    }
}
