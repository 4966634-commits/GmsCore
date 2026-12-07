package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public class wl9 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("hsa_step_data", 304);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("processing_interval", 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.UINT16));
        m4cVar.a(new yk7(DBTableConstants.DBSportDetailTable.STEPS, 1, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, DBTableConstants.DBSportDetailTable.STEPS, false, Profile$Type.UINT32));
    }
}
