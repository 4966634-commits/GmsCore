package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.DBTableConstants;

/* loaded from: classes9.dex */
public class osn extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("training_file", 72);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("type", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FILE));
        m4cVar.a(new yk7(DBTableConstants.BloodPressure.MANUFACTURER, 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MANUFACTURER));
        m4cVar.a(new yk7("product", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.d.get(3).k.add(new dtl("favero_product", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(3).k.get(0).b(1, 263L);
        m4cVar.d.get(3).k.add(new dtl("garmin_product", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(3).k.get(1).b(1, 1L);
        m4cVar.d.get(3).k.get(1).b(1, 15L);
        m4cVar.d.get(3).k.get(1).b(1, 13L);
        m4cVar.d.get(3).k.get(1).b(1, 89L);
        m4cVar.a(new yk7(DBTableConstants.UserBoundDeviceTable.SERIAL_NUMBER, 3, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32Z));
        m4cVar.a(new yk7("time_created", 4, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
    }
}
