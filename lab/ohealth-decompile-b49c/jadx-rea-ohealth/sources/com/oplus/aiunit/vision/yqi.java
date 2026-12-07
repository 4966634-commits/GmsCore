package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.extractor.ts.TsExtractor;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class yqi extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("skin_temp_overnight", 398);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("local_timestamp", 0, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LOCAL_DATE_TIME));
        Profile$Type profile$Type = Profile$Type.FLOAT32;
        m4cVar.a(new yk7("average_deviation", 1, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("average_7_day_deviation", 2, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("nightly_value", 4, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
    }
}
