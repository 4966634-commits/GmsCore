package com.oplus.aiunit.vision;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/yhe;", "b", "(Lcom/oplus/aiunit/vision/yhe;)Lcom/oplus/aiunit/vision/yhe;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class cge {
    public static final PhoneSportSessionIdState b(PhoneSportSessionIdState phoneSportSessionIdState) {
        Long lValueOf = Long.valueOf(phoneSportSessionIdState.getSessionId());
        long jLongValue = lValueOf.longValue();
        if (0 > jLongValue || jLongValue >= 4294967296L) {
            lValueOf = null;
        }
        long jLongValue2 = lValueOf != null ? lValueOf.longValue() : 0L;
        return new PhoneSportSessionIdState(jLongValue2, phoneSportSessionIdState.getActive() && whe.a.a(jLongValue2));
    }
}
