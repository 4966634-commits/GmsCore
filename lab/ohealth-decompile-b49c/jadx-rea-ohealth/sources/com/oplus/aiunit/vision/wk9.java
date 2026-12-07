package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public class wk9 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c(DBTableConstants.DBHrvTable.HRV_VALUE, 371);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("value", 0, 132, 128.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "ms", false, Profile$Type.UINT16));
    }
}
