package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.health.device.protocol.findwatch.FindWatchProto$FindWatchServiceId;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class gg6 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("dive_summary", FindWatchProto$FindWatchServiceId.SERVICE_ID_FIND_WATCH_VALUE);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("reference_mesg", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESG_NUM));
        m4cVar.a(new yk7("reference_index", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.UINT32;
        m4cVar.a(new yk7("avg_depth", 2, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        m4cVar.a(new yk7("max_depth", 3, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        m4cVar.a(new yk7("surface_interval", 4, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT8;
        m4cVar.a(new yk7("start_cns", 5, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        m4cVar.a(new yk7("end_cns", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.UINT16;
        m4cVar.a(new yk7("start_n2", 7, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("end_n2", 8, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "percent", false, profile$Type3));
        m4cVar.a(new yk7("o2_toxicity", 9, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "OTUs", false, profile$Type3));
        m4cVar.a(new yk7("dive_number", 10, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("bottom_time", 11, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("avg_pressure_sac", 12, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bar/min", false, profile$Type3));
        m4cVar.a(new yk7("avg_volume_sac", 13, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "L/min", false, profile$Type3));
        m4cVar.a(new yk7("avg_rmv", 14, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "L/min", false, profile$Type3));
        m4cVar.a(new yk7("descent_time", 15, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("ascent_time", 16, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("avg_ascent_rate", 17, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, Profile$Type.SINT32));
        m4cVar.a(new yk7("avg_descent_rate", 22, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        m4cVar.a(new yk7("max_ascent_rate", 23, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        m4cVar.a(new yk7("max_descent_rate", 24, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type));
        m4cVar.a(new yk7("hang_time", 25, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
    }
}
