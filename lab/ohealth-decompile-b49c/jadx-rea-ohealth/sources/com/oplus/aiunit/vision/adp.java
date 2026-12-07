package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class adp extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("weather_conditions", 128);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("weather_report", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.WEATHER_REPORT));
        Profile$Type profile$Type2 = Profile$Type.SINT8;
        m4cVar.a(new yk7("temperature", 1, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type2));
        m4cVar.a(new yk7("condition", 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.WEATHER_STATUS));
        Profile$Type profile$Type3 = Profile$Type.UINT16;
        m4cVar.a(new yk7("wind_direction", 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "degrees", false, profile$Type3));
        m4cVar.a(new yk7("wind_speed", 4, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type3));
        Profile$Type profile$Type4 = Profile$Type.UINT8;
        m4cVar.a(new yk7("precipitation_probability", 5, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("temperature_feels_like", 6, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type2));
        m4cVar.a(new yk7("relative_humidity", 7, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("location", 8, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
        m4cVar.a(new yk7("observed_at_time", 9, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type5 = Profile$Type.SINT32;
        m4cVar.a(new yk7("observed_location_lat", 10, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type5));
        m4cVar.a(new yk7("observed_location_long", 11, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type5));
        m4cVar.a(new yk7("day_of_week", 12, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DAY_OF_WEEK));
        m4cVar.a(new yk7("high_temperature", 13, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type2));
        m4cVar.a(new yk7("low_temperature", 14, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "C", false, profile$Type2));
    }
}
