package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.fastjson.asm.Opcodes;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class wvp extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("workout_session", Opcodes.IFLE);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("sport", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("sub_sport", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("num_valid_steps", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("first_step_index", 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("pool_length", 4, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        m4cVar.a(new yk7("pool_length_unit", 5, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DISPLAY_MEASURE));
    }
}
