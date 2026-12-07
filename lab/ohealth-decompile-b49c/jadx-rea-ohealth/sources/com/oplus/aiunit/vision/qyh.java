package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.alibaba.fastjson.asm.Opcodes;
import com.garmin.fit.Profile$Type;
import com.heytap.accessory.constant.Constants;

/* loaded from: classes9.dex */
public class qyh extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("segment_id", Opcodes.LCMP);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.STRING;
        m4cVar.a(new yk7("name", 0, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7(Constants.EXTRA_UUID, 1, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("sport", 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SPORT));
        m4cVar.a(new yk7("enabled", 3, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BOOL));
        Profile$Type profile$Type2 = Profile$Type.UINT32;
        m4cVar.a(new yk7("user_profile_primary_key", 4, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("device_id", 5, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("default_race_leader", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
        m4cVar.a(new yk7("delete_status", 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SEGMENT_DELETE_STATUS));
        m4cVar.a(new yk7("selection_type", 8, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SEGMENT_SELECTION_TYPE));
    }
}
