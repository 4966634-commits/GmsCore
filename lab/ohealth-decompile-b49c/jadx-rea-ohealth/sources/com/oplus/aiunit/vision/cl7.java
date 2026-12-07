package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;

/* loaded from: classes9.dex */
public class cl7 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("field_capabilities", 39);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("file", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FILE));
        m4cVar.a(new yk7("mesg_num", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESG_NUM));
        m4cVar.a(new yk7("field_num", 2, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
        m4cVar.a(new yk7(DBDataCollection.COUNT, 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
    }
}
