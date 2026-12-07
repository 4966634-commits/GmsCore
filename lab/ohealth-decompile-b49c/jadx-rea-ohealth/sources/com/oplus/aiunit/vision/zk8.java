package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.TsExtractor;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class zk8 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("gyroscope_data", FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.UINT16;
        m4cVar.a(new yk7("timestamp_ms", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type));
        m4cVar.a(new yk7("sample_time_offset", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, profile$Type));
        m4cVar.a(new yk7("gyro_x", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type));
        m4cVar.a(new yk7("gyro_y", 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type));
        m4cVar.a(new yk7("gyro_z", 4, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.FLOAT32;
        m4cVar.a(new yk7("calibrated_gyro_x", 5, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "deg/s", false, profile$Type2));
        m4cVar.a(new yk7("calibrated_gyro_y", 6, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "deg/s", false, profile$Type2));
        m4cVar.a(new yk7("calibrated_gyro_z", 7, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "deg/s", false, profile$Type2));
    }
}
