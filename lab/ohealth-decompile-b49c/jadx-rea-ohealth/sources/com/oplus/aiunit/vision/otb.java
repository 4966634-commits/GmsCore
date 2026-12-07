package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.health.watch.commonnotification.NTFCmdId;

/* loaded from: classes9.dex */
public class otb extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("memo_glob", NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE);
        h = m4cVar;
        m4cVar.a(new yk7("part_index", 250, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT32));
        m4cVar.a(new yk7("memo", 0, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        m4cVar.a(new yk7("mesg_num", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESG_NUM));
        m4cVar.a(new yk7("parent_index", 2, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("field_num", 3, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
        m4cVar.a(new yk7("data", 4, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8Z));
    }
}
