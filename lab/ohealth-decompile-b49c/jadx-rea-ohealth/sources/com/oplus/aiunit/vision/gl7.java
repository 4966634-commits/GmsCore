package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.garmin.fit.Profile$Type;
import com.heytap.sports.record.details.SkiFieldListFragment;

/* loaded from: classes9.dex */
public class gl7 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("field_description", 206);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("developer_data_index", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("field_definition_number", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("fit_base_type_id", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FIT_BASE_TYPE));
        Profile$Type profile$Type2 = Profile$Type.STRING;
        m4cVar.a(new yk7(SkiFieldListFragment.ARGUMENTS_KEY_FIELD_NAME, 3, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("array", 4, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("components", 5, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("scale", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7(TypedValues.CycleType.S_WAVE_OFFSET, 7, 1, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SINT8));
        m4cVar.a(new yk7("units", 8, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("bits", 9, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("accumulate", 10, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("fit_base_unit_id", 13, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FIT_BASE_UNIT));
        m4cVar.a(new yk7("native_mesg_num", 14, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESG_NUM));
        m4cVar.a(new yk7("native_field_num", 15, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
    }
}
