package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;

/* loaded from: classes9.dex */
public class n4c extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("mesg_capabilities", 38);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("file", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FILE));
        m4cVar.a(new yk7("mesg_num", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESG_NUM));
        m4cVar.a(new yk7("count_type", 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESG_COUNT));
        m4cVar.a(new yk7(DBDataCollection.COUNT, 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.d.get(4).k.add(new dtl("num_per_file", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(0).b(2, 0L);
        m4cVar.d.get(4).k.add(new dtl("max_per_file", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(1).b(2, 1L);
        m4cVar.d.get(4).k.add(new dtl("max_per_file_type", 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(4).k.get(2).b(2, 2L);
    }
}
