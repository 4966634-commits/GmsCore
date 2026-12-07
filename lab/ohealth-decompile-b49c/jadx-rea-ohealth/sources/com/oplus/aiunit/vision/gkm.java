package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.databaseengine.apiv3.data.Element;

/* loaded from: classes9.dex */
public class gkm extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("tank_update", 319);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("sensor", 0, 140, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ANT_CHANNEL_ID));
        m4cVar.a(new yk7(Element.ELEMENT_NAME_PRESSURE, 1, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "bar", false, Profile$Type.UINT16));
    }
}
