package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;

/* loaded from: classes9.dex */
public class e1h extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("respiration_rate", 297);
        h = m4cVar;
        m4cVar.a(new yk7("timestamp", 253, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.DATE_TIME));
        m4cVar.a(new yk7("respiration_rate", 0, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 100.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "breaths/min", false, Profile$Type.SINT16));
    }
}
