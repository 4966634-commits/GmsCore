package com.oplus.aiunit.vision;

import android.health.connect.datatypes.BodyFatRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Percentage;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class jdg {
    public static /* synthetic */ BodyFatRecord.Builder a(Metadata metadata, Instant instant, Percentage percentage) {
        return new BodyFatRecord.Builder(metadata, instant, percentage);
    }
}
