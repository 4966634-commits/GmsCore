package com.oplus.aiunit.vision;

import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.OxygenSaturationRecord;
import android.health.connect.datatypes.units.Percentage;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class qdg {
    public static /* synthetic */ OxygenSaturationRecord.Builder a(Metadata metadata, Instant instant, Percentage percentage) {
        return new OxygenSaturationRecord.Builder(metadata, instant, percentage);
    }
}
