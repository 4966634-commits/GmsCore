package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.TsExtractor;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class fg6 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("dive_settings", 258);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.MESSAGE_INDEX;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("name", 0, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
        m4cVar.a(new yk7("model", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.TISSUE_MODEL_TYPE));
        Profile$Type profile$Type2 = Profile$Type.UINT8;
        m4cVar.a(new yk7("gf_low", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("gf_high", 3, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("water_type", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.WATER_TYPE));
        Profile$Type profile$Type3 = Profile$Type.FLOAT32;
        m4cVar.a(new yk7("water_density", 5, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg/m^3", false, profile$Type3));
        m4cVar.a(new yk7("po2_warn", 6, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("po2_critical", 7, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("po2_deco", 8, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        Profile$Type profile$Type4 = Profile$Type.BOOL;
        m4cVar.a(new yk7("safety_stop_enabled", 9, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("bottom_depth", 10, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        Profile$Type profile$Type5 = Profile$Type.UINT32;
        m4cVar.a(new yk7("bottom_time", 11, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("apnea_countdown_enabled", 12, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("apnea_countdown_time", 13, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type5));
        m4cVar.a(new yk7("backlight_mode", 14, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DIVE_BACKLIGHT_MODE));
        m4cVar.a(new yk7("backlight_brightness", 15, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("backlight_timeout", 16, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BACKLIGHT_TIMEOUT));
        Profile$Type profile$Type6 = Profile$Type.UINT16;
        m4cVar.a(new yk7("repeat_dive_interval", 17, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type6));
        m4cVar.a(new yk7("safety_stop_time", 18, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type6));
        m4cVar.a(new yk7("heart_rate_source_type", 19, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SOURCE_TYPE));
        m4cVar.a(new yk7("heart_rate_source", 20, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.d.get(22).k.add(new dtl("heart_rate_antplus_device_type", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(22).k.get(0).b(19, 1L);
        m4cVar.d.get(22).k.add(new dtl("heart_rate_local_device_type", 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(22).k.get(1).b(19, 5L);
        m4cVar.a(new yk7("travel_gas", 21, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type7 = Profile$Type.CCR_SETPOINT_SWITCH_MODE;
        m4cVar.a(new yk7("ccr_low_setpoint_switch_mode", 22, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type7));
        m4cVar.a(new yk7("ccr_low_setpoint", 23, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("ccr_low_setpoint_depth", 24, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.a(new yk7("ccr_high_setpoint_switch_mode", 25, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type7));
        m4cVar.a(new yk7("ccr_high_setpoint", 26, 2, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("ccr_high_setpoint_depth", 27, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type5));
        m4cVar.a(new yk7("gas_consumption_display", 29, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.GAS_CONSUMPTION_RATE_TYPE));
        m4cVar.a(new yk7("up_key_enabled", 30, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("dive_sounds", 35, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.TONE));
        m4cVar.a(new yk7("last_stop_multiple", 36, 2, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("no_fly_time_mode", 37, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.NO_FLY_TIME_MODE));
    }
}
