package com.garmin.fit;

import androidx.camera.video.AudioStats;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.d55;
import com.oplus.aiunit.vision.dl7;
import com.oplus.aiunit.vision.dtl;
import com.oplus.aiunit.vision.m4c;
import com.oplus.aiunit.vision.yk7;
import com.oplus.aiunit.vision.zd7;

/* loaded from: classes9.dex */
public class a extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c(NotificationCompat.CATEGORY_EVENT, 21);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7(NotificationCompat.CATEGORY_EVENT, 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT));
        m4cVar.a(new yk7("event_type", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT_TYPE));
        Profile$Type profile$Type2 = Profile$Type.UINT16;
        m4cVar.a(new yk7("data16", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.d.get(3).j.add(new dl7(3, false, 16, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("data", 3, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32));
        m4cVar.d.get(4).k.add(new dtl("timer_trigger", 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(0).b(0, 0L);
        m4cVar.d.get(4).k.add(new dtl("course_point_index", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(1).b(0, 10L);
        m4cVar.d.get(4).k.add(new dtl("battery_level", 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ExifInterface.GPS_MEASUREMENT_INTERRUPTED));
        m4cVar.d.get(4).k.get(2).b(0, 11L);
        m4cVar.d.get(4).k.add(new dtl("virtual_partner_speed", 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s"));
        m4cVar.d.get(4).k.get(3).b(0, 12L);
        m4cVar.d.get(4).k.add(new dtl("hr_high_alert", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm"));
        m4cVar.d.get(4).k.get(4).b(0, 13L);
        m4cVar.d.get(4).k.add(new dtl("hr_low_alert", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm"));
        m4cVar.d.get(4).k.get(5).b(0, 14L);
        m4cVar.d.get(4).k.add(new dtl("speed_high_alert", 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s"));
        m4cVar.d.get(4).k.get(6).b(0, 15L);
        m4cVar.d.get(4).k.add(new dtl("speed_low_alert", 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s"));
        m4cVar.d.get(4).k.get(7).b(0, 16L);
        m4cVar.d.get(4).k.add(new dtl("cad_high_alert", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm"));
        m4cVar.d.get(4).k.get(8).b(0, 17L);
        m4cVar.d.get(4).k.add(new dtl("cad_low_alert", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm"));
        m4cVar.d.get(4).k.get(9).b(0, 18L);
        m4cVar.d.get(4).k.add(new dtl("power_high_alert", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts"));
        m4cVar.d.get(4).k.get(10).b(0, 19L);
        m4cVar.d.get(4).k.add(new dtl("power_low_alert", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts"));
        m4cVar.d.get(4).k.get(11).b(0, 20L);
        m4cVar.d.get(4).k.add(new dtl("time_duration_alert", 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS));
        m4cVar.d.get(4).k.get(12).b(0, 23L);
        m4cVar.d.get(4).k.add(new dtl("distance_duration_alert", 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST));
        m4cVar.d.get(4).k.get(13).b(0, 24L);
        m4cVar.d.get(4).k.add(new dtl("calorie_duration_alert", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "calories"));
        m4cVar.d.get(4).k.get(14).b(0, 25L);
        m4cVar.d.get(4).k.add(new dtl("fitness_equipment_state", 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(15).b(0, 27L);
        m4cVar.d.get(4).k.add(new dtl("sport_point", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(16).b(0, 33L);
        m4cVar.d.get(4).k.get(16).a(new dl7(7, false, 16, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.get(16).a(new dl7(8, false, 16, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.add(new dtl("gear_change_data", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(17).b(0, 42L);
        m4cVar.d.get(4).k.get(17).b(0, 43L);
        m4cVar.d.get(4).k.get(17).a(new dl7(11, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.get(17).a(new dl7(12, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.get(17).a(new dl7(9, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.get(17).a(new dl7(10, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.add(new dtl("rider_position", 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(18).b(0, 44L);
        m4cVar.d.get(4).k.add(new dtl("comm_timeout", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(19).b(0, 47L);
        m4cVar.d.get(4).k.add(new dtl("dive_alert", 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(20).b(0, 56L);
        m4cVar.d.get(4).k.add(new dtl("auto_activity_detect_duration", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "min"));
        m4cVar.d.get(4).k.get(21).b(0, 54L);
        m4cVar.d.get(4).k.add(new dtl("radar_threat_alert", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(22).b(0, 75L);
        m4cVar.d.get(4).k.get(22).a(new dl7(21, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.get(22).a(new dl7(22, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.get(22).a(new dl7(23, false, 8, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(4).k.get(22).a(new dl7(24, false, 8, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        Profile$Type profile$Type3 = Profile$Type.UINT8;
        m4cVar.a(new yk7("event_group", 4, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("score", 7, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("opponent_score", 8, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        Profile$Type profile$Type4 = Profile$Type.UINT8Z;
        m4cVar.a(new yk7("front_gear_num", 9, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("front_gear", 10, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("rear_gear_num", 11, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("rear_gear", 12, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("device_index", 13, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DEVICE_INDEX));
        m4cVar.a(new yk7("activity_type", 14, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ACTIVITY_TYPE));
        m4cVar.a(new yk7("start_timestamp", 15, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.d.get(14).k.add(new dtl("auto_activity_detect_start_timestamp", 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS));
        m4cVar.d.get(14).k.get(0).b(0, 54L);
        m4cVar.a(new yk7("radar_threat_level_max", 21, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.RADAR_THREAT_LEVEL_TYPE));
        m4cVar.a(new yk7("radar_threat_count", 22, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("radar_threat_avg_approach_speed", 23, 2, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type3));
        m4cVar.a(new yk7("radar_threat_max_approach_speed", 24, 2, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type3));
    }

    public a() {
        super(zd7.b(21));
    }

    public void h(Event event) {
        f(0, 0, Short.valueOf(event.value), 65535);
    }

    public void i(EventType eventType) {
        f(1, 0, Short.valueOf(eventType.value), 65535);
    }

    public void j(TimerTrigger timerTrigger) {
        f(3, 0, Short.valueOf(timerTrigger.value), 0);
    }

    public void k(d55 d55Var) {
        f(253, 0, d55Var.h(), 65535);
    }
}
