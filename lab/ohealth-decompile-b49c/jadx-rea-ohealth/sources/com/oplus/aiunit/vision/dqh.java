package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public class dqh extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("schedule", 28);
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
        m4cVar.a(new yk7(DBTableConstants.UserBoundDeviceTable.SERIAL_NUMBER, 2, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32Z));
        m4cVar.a(new yk7("time_created", 3, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("completed", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BOOL));
        m4cVar.a(new yk7("type", 5, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SCHEDULE));
        m4cVar.a(new yk7("scheduled_time", 6, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LOCAL_DATE_TIME));
    }
}
