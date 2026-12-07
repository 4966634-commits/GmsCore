package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class rh9 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("hr", 132);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("fractional_timestamp", 0, 132, 32768.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.UINT16));
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("time256", 1, 2, 256.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.d.get(2).j.add(new dl7(0, false, 8, 256.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("filtered_bpm", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bpm", false, profile$Type));
        m4cVar.a(new yk7("event_timestamp", 9, 134, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, true, Profile$Type.UINT32));
        m4cVar.a(new yk7("event_timestamp_12", 10, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.d.get(5).j.add(new dl7(9, true, 12, 1024.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
    }
}
