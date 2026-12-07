package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.garmin.fit.Profile$Type;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;

/* loaded from: classes9.dex */
public class pnl extends m4c {
    public static final m4c h;

    static {
        m4c m4cVar = new m4c("stress_level", ScreenMirrorSportProto.OPPO_SPORT_TYPE.WUSHU_VALUE);
        h = m4cVar;
        m4cVar.a(new yk7("stress_level_value", 0, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, "", false, Profile$Type.SINT16));
        m4cVar.a(new yk7("stress_level_time", 1, 134, 1.0d, AudioStats.AUDIO_AMPLITUDE_NONE, CmcdData.STREAMING_FORMAT_SS, false, Profile$Type.DATE_TIME));
    }
}
