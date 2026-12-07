package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.ts.TsExtractor;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class cja extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("jump", 285);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        Profile$Type profile$Type = Profile$Type.FLOAT32;
        m4cVar.a(new yk7("distance", 0, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        m4cVar.a(new yk7(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, 1, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.OBJECT_TYPE_MANIFEST, false, profile$Type));
        m4cVar.a(new yk7("rotations", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
        m4cVar.a(new yk7("hang_time", 3, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type));
        m4cVar.a(new yk7("score", 4, TsExtractor.TS_STREAM_TYPE_DTS_HD, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.SINT32;
        m4cVar.a(new yk7("position_lat", 5, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7("position_long", 6, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "semicircles", false, profile$Type2));
        m4cVar.a(new yk7(RecordCombinedLineChart.KEY_SPEED, 7, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, Profile$Type.UINT16));
        m4cVar.d.get(8).j.add(new dl7(8, false, 16, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("enhanced_speed", 8, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, Profile$Type.UINT32));
    }
}
