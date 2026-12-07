package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class d27 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("exd_data_concept_configuration", 202);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("screen_index", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("concept_field", 1, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        m4cVar.d.get(1).j.add(new dl7(2, false, 4, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(1).j.add(new dl7(3, false, 4, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("field_id", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("concept_index", 3, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("data_page", 4, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("concept_key", 5, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("scaling", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("data_units", 8, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EXD_DATA_UNITS));
        m4cVar.a(new yk7("qualifier", 9, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EXD_QUALIFIERS));
        m4cVar.a(new yk7("descriptor", 10, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EXD_DESCRIPTORS));
        m4cVar.a(new yk7("is_signed", 11, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BOOL));
    }
}
