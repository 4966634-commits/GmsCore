package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class wl7 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("file_capabilities", 37);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("type", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FILE));
        m4cVar.a(new yk7("flags", 1, 10, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.FILE_FLAGS));
        m4cVar.a(new yk7("directory", 2, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
        m4cVar.a(new yk7("max_count", 3, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("max_size", 4, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bytes", false, Profile$Type.UINT32));
    }
}
