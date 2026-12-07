package com.oplus.aiunit.vision;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.RespiratoryRateRecord;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class keg {
    public static /* synthetic */ RespiratoryRateRecord.Builder a(Metadata metadata, Instant instant, double d) {
        return new RespiratoryRateRecord.Builder(metadata, instant, d);
    }
}
