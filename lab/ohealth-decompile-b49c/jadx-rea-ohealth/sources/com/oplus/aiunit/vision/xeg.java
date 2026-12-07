package com.oplus.aiunit.vision;

import android.health.connect.datatypes.ElevationGainedRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Length;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class xeg {
    public static /* synthetic */ ElevationGainedRecord.Builder a(Metadata metadata, Instant instant, Instant instant2, Length length) {
        return new ElevationGainedRecord.Builder(metadata, instant, instant2, length);
    }
}
