package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class f27 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("exd_screen_configuration", 200);
        h = m4cVar;
        Profile$Type profile$Type = Profile$Type.UINT8;
        m4cVar.a(new yk7("screen_index", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7("field_count", 1, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7(TtmlNode.TAG_LAYOUT, 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EXD_LAYOUT));
        m4cVar.a(new yk7("screen_enabled", 3, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BOOL));
    }
}
