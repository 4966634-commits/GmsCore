package com.oplus.aiunit.vision;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.TotalCaloriesBurnedRecord;
import android.health.connect.datatypes.units.Energy;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class veg {
    public static /* synthetic */ TotalCaloriesBurnedRecord.Builder a(Metadata metadata, Instant instant, Instant instant2, Energy energy) {
        return new TotalCaloriesBurnedRecord.Builder(metadata, instant, instant2, energy);
    }
}
