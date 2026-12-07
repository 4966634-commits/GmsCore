package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;

/* loaded from: classes9.dex */
public class ns extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("activity", 34);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("total_timer_time", 0, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.UINT32));
        m4cVar.a(new yk7("num_sessions", 1, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT16));
        m4cVar.a(new yk7("type", 2, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.ACTIVITY));
        m4cVar.a(new yk7(NotificationCompat.CATEGORY_EVENT, 3, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT));
        m4cVar.a(new yk7("event_type", 4, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT_TYPE));
        m4cVar.a(new yk7("local_timestamp", 5, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LOCAL_DATE_TIME));
        m4cVar.a(new yk7("event_group", 6, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.UINT8));
    }

    public ns() {
        super(zd7.b(34));
    }

    public void h(Long l) {
        f(5, 0, l, 65535);
    }

    public void i(Integer num) {
        f(1, 0, num, 65535);
    }

    public void j(d55 d55Var) {
        f(253, 0, d55Var.h(), 65535);
    }

    public void k(Float f) {
        f(0, 0, f, 65535);
    }
}
