package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class sk1 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("bike_profile", 6);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("name", 0, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
        m4cVar.a(new yk7("sport", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("sub_sport", 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
        m4cVar.a(new yk7("odometer", 3, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, Profile$Type.UINT32));
        Profile$Type profile$Type = Profile$Type.UINT16Z;
        m4cVar.a(new yk7("bike_spd_ant_id", 4, 139, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("bike_cad_ant_id", 5, 139, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("bike_spdcad_ant_id", 6, 139, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("bike_power_ant_id", 7, 139, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT16;
        m4cVar.a(new yk7("custom_wheelsize", 8, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("auto_wheelsize", 9, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("bike_weight", 10, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg", false, profile$Type2));
        m4cVar.a(new yk7("power_cal_factor", 11, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.BOOL;
        m4cVar.a(new yk7("auto_wheel_cal", 12, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("auto_power_zero", 13, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        Profile$Type profile$Type4 = Profile$Type.UINT8;
        m4cVar.a(new yk7("id", 14, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("spd_enabled", 15, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("cad_enabled", 16, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("spdcad_enabled", 17, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("power_enabled", 18, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("crank_length", 19, 2, 2.0d, -110.0d, "mm", false, profile$Type4));
        m4cVar.a(new yk7("enabled", 20, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        Profile$Type profile$Type5 = Profile$Type.UINT8Z;
        m4cVar.a(new yk7("bike_spd_ant_id_trans_type", 21, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("bike_cad_ant_id_trans_type", 22, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("bike_spdcad_ant_id_trans_type", 23, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("bike_power_ant_id_trans_type", 24, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("odometer_rollover", 37, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("front_gear_num", 38, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("front_gear", 39, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("rear_gear_num", 40, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("rear_gear", 41, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("shimano_di2_enabled", 44, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
    }
}
