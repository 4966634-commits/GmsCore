package com.oplus.aiunit.vision;

import android.health.connect.datatypes.BodyWaterMassRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Mass;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class wbg {
    public static /* synthetic */ BodyWaterMassRecord.Builder a(Metadata metadata, Instant instant, Mass mass) {
        return new BodyWaterMassRecord.Builder(metadata, instant, mass);
    }
}
