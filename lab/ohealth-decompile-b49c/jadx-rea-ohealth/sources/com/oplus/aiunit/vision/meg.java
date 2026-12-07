package com.oplus.aiunit.vision;

import android.health.connect.datatypes.BasalBodyTemperatureRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Temperature;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class meg {
    public static /* synthetic */ BasalBodyTemperatureRecord.Builder a(Metadata metadata, Instant instant, int i, Temperature temperature) {
        return new BasalBodyTemperatureRecord.Builder(metadata, instant, i, temperature);
    }
}
