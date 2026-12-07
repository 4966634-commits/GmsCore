package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public class cri extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("slave_device", 106);
        h = m4cVar;
        m4cVar.a(new yk7(DBTableConstants.BloodPressure.MANUFACTURER, 0, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MANUFACTURER));
        m4cVar.a(new yk7("product", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.d.get(1).k.add(new dtl("favero_product", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(1).k.get(0).b(0, 263L);
        m4cVar.d.get(1).k.add(new dtl("garmin_product", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(1).k.get(1).b(0, 1L);
        m4cVar.d.get(1).k.get(1).b(0, 15L);
        m4cVar.d.get(1).k.get(1).b(0, 13L);
        m4cVar.d.get(1).k.get(1).b(0, 89L);
    }
}
