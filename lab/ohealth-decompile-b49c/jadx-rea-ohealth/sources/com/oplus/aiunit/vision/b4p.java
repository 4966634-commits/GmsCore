package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.fastjson.asm.Opcodes;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class b4p extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("watchface_settings", Opcodes.IF_ICMPEQ);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("mode", 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.WATCHFACE_MODE));
        m4cVar.a(new yk7(TtmlNode.TAG_LAYOUT, 1, 13, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.BYTE));
        m4cVar.d.get(2).k.add(new dtl("digital_layout", 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(2).k.get(0).b(0, 0L);
        m4cVar.d.get(2).k.add(new dtl("analog_layout", 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, ""));
        m4cVar.d.get(2).k.get(1).b(0, 1L);
    }
}
