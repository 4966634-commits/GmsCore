package com.oplus.aiunit.vision;

import android.health.connect.datatypes.PowerRecord;
import android.health.connect.datatypes.units.Power;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class hdg {
    public static /* synthetic */ PowerRecord.PowerRecordSample a(Power power, Instant instant) {
        return new PowerRecord.PowerRecordSample(power, instant);
    }
}
