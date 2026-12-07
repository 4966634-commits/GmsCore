package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class vdn extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("time_in_zone", 216);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("reference_mesg", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESG_NUM));
        m4cVar.a(new yk7("reference_index", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.UINT32;
        m4cVar.a(new yk7("time_in_hr_zone", 2, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("time_in_speed_zone", 3, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("time_in_cadence_zone", 4, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("time_in_power_zone", 5, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT8;
        m4cVar.a(new yk7("hr_zone_high_boundary", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.UINT16;
        m4cVar.a(new yk7("speed_zone_high_boundary", 7, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type3));
        m4cVar.a(new yk7("cadence_zone_high_bondary", 8, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, profile$Type2));
        m4cVar.a(new yk7("power_zone_high_boundary", 9, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "watts", false, profile$Type3));
        m4cVar.a(new yk7("hr_calc_type", 10, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.HR_ZONE_CALC));
        m4cVar.a(new yk7("max_heart_rate", 11, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("resting_heart_rate", 12, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("threshold_heart_rate", 13, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("pwr_calc_type", 14, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.PWR_ZONE_CALC));
        m4cVar.a(new yk7("functional_threshold_power", 15, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
    }
}
