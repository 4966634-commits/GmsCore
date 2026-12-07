package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import org.simpleframework.xml.strategy.Name;

/* loaded from: classes9.dex */
public class dta extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c(Name.LENGTH, 101);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        Profile$Type profile$Type = Profile$Type.DATE_TIME;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        m4cVar.a(new yk7(NotificationCompat.CATEGORY_EVENT, 0, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT));
        m4cVar.a(new yk7("event_type", 1, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.EVENT_TYPE));
        m4cVar.a(new yk7("start_time", 2, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type));
        Profile$Type profile$Type2 = Profile$Type.UINT32;
        m4cVar.a(new yk7("total_elapsed_time", 3, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        m4cVar.a(new yk7("total_timer_time", 4, 134, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, profile$Type2));
        Profile$Type profile$Type3 = Profile$Type.UINT16;
        m4cVar.a(new yk7("total_strokes", 5, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strokes", false, profile$Type3));
        m4cVar.a(new yk7("avg_speed", 6, 132, 1000.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "m/s", false, profile$Type3));
        m4cVar.a(new yk7("swim_stroke", 7, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "swim_stroke", false, Profile$Type.SWIM_STROKE));
        Profile$Type profile$Type4 = Profile$Type.UINT8;
        m4cVar.a(new yk7("avg_swimming_cadence", 9, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "strokes/min", false, profile$Type4));
        m4cVar.a(new yk7("event_group", 10, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.a(new yk7("total_calories", 11, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "kcal", false, profile$Type3));
        m4cVar.a(new yk7("length_type", 12, 0, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.LENGTH_TYPE));
        m4cVar.a(new yk7("player_score", 18, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("opponent_score", 19, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type3));
        m4cVar.a(new yk7("stroke_count", 20, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type3));
        m4cVar.a(new yk7("zone_count", 21, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "counts", false, profile$Type3));
        m4cVar.a(new yk7("enhanced_avg_respiration_rate", 22, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Breaths/min", false, profile$Type3));
        m4cVar.a(new yk7("enhanced_max_respiration_rate", 23, 132, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "Breaths/min", false, profile$Type3));
        m4cVar.a(new yk7("avg_respiration_rate", 24, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.d.get(20).j.add(new dl7(22, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
        m4cVar.a(new yk7("max_respiration_rate", 25, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, profile$Type4));
        m4cVar.d.get(21).j.add(new dl7(23, false, 8, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE));
    }
}
