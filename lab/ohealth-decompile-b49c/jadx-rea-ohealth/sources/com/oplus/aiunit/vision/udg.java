package com.oplus.aiunit.vision;

import android.health.connect.datatypes.BloodPressureRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Pressure;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class udg {
    public static /* synthetic */ BloodPressureRecord.Builder a(Metadata metadata, Instant instant, int i, Pressure pressure, Pressure pressure2, int i2) {
        return new BloodPressureRecord.Builder(metadata, instant, i, pressure, pressure2, i2);
    }
}
