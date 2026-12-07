package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class uyh extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("segment_point", 150);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.SINT32;
        m4cVar.a(new yk7("position_lat", 1, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type));
        m4cVar.a(new yk7("position_long", 2, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT32;
        m4cVar.a(new yk7("distance", 3, 134, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
        m4cVar.a(new yk7("altitude", 4, 132, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, Profile$Type.UINT16));
        m4cVar.d.get(4).j.add(new dl7(6, false, 16, 5.0d, 500.0d));
        m4cVar.a(new yk7("leader_time", 5, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        m4cVar.a(new yk7("enhanced_altitude", 6, 134, 5.0d, 500.0d, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type2));
    }
}
