package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class ql9 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("hsa_configuration_data", 389);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("data", 0, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        m4cVar.a(new yk7("data_size", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
    }
}
