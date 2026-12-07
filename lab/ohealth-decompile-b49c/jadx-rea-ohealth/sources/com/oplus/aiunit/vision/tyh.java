package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.fastjson.asm.Opcodes;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class tyh extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("segment_leaderboard_entry", Opcodes.FCMPL);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.STRING;
        m4cVar.a(new yk7("name", 0, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("type", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SEGMENT_LEADERBOARD_TYPE));
        Profile$Type profile$Type2 = Profile$Type.UINT32;
        m4cVar.a(new yk7("group_primary_key", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("activity_id", 3, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type2));
        m4cVar.a(new yk7("segment_time", 4, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        m4cVar.a(new yk7("activity_id_string", 5, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
    }
}
