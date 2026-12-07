package com.oplus.aiunit.vision;

import android.health.connect.datatypes.BasalMetabolicRateRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Power;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class scg {
    public static /* synthetic */ BasalMetabolicRateRecord.Builder a(Metadata metadata, Instant instant, Power power) {
        return new BasalMetabolicRateRecord.Builder(metadata, instant, power);
    }
}
