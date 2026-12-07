package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class cl2 extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("cadence_zone", FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE);
        h = m4cVar;
        m4cVar.a(new yk7("message_index", 254, 132, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.MESSAGE_INDEX));
        m4cVar.a(new yk7("high_value", 0, 2, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "rpm", false, Profile$Type.UINT8));
        m4cVar.a(new yk7("name", 1, 7, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.STRING));
    }
}
