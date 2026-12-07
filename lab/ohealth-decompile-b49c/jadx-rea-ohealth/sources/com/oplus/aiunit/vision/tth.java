package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class tth extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("sdm_profile", 5);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.BOOL;
        m4cVar.a(new yk7("enabled", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("sdm_ant_id", 1, 139, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16Z));
        m4cVar.a(new yk7("sdm_cal_factor", 2, 132, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "%", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("odometer", 3, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, Profile$Type.UINT32));
        m4cVar.a(new yk7("speed_source", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("sdm_ant_id_trans_type", 5, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8Z));
        m4cVar.a(new yk7("odometer_rollover", 7, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
    }
}
