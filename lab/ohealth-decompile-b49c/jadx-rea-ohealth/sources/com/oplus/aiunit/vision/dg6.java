package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class dg6 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("dive_apnea_alarm", 393);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.UINT32;
        m4cVar.a(new yk7("depth", 0, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.SINT32;
        m4cVar.a(new yk7("time", 1, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.BOOL;
        m4cVar.a(new yk7("enabled", 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("alarm_type", 3, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DIVE_ALARM_TYPE));
        m4cVar.a(new yk7("sound", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.TONE));
        m4cVar.a(new yk7("dive_types", 5, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SUB_SPORT));
        m4cVar.a(new yk7("id", 6, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("popup_enabled", 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("trigger_on_descent", 8, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("trigger_on_ascent", 9, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("repeating", 10, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7(RecordCombinedLineChart.KEY_SPEED, 11, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "mps", false, profile$Type2));
    }
}
