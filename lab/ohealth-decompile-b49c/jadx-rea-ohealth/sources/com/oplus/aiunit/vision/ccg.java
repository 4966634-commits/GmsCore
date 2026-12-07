package com.oplus.aiunit.vision;

import android.health.connect.datatypes.BodyTemperatureRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Temperature;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class ccg {
    public static /* synthetic */ BodyTemperatureRecord.Builder a(Metadata metadata, Instant instant, int i, Temperature temperature) {
        return new BodyTemperatureRecord.Builder(metadata, instant, i, temperature);
    }
}
