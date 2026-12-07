package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class lip extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("weight_scale", 30);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("weight", 0, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg", false, Profile$Type.WEIGHT));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("percent_fat", 1, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type));
        m4cVar.a(new yk7("percent_hydration", 2, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, profile$Type));
        m4cVar.a(new yk7("visceral_fat_mass", 3, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg", false, profile$Type));
        m4cVar.a(new yk7("bone_mass", 4, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg", false, profile$Type));
        m4cVar.a(new yk7("muscle_mass", 5, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg", false, profile$Type));
        m4cVar.a(new yk7("basal_met", 7, 132, 4.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal/day", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT8;
        m4cVar.a(new yk7("physique_rating", 8, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("active_met", 9, 132, 4.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal/day", false, profile$Type));
        m4cVar.a(new yk7("metabolic_age", 10, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "years", false, profile$Type2));
        m4cVar.a(new yk7("visceral_fat_rating", 11, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("user_profile_index", 12, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("bmi", 13, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kg/m^2", false, profile$Type));
    }
}
