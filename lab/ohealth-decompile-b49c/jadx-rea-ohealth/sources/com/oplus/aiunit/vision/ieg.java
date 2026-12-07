package com.oplus.aiunit.vision;

import android.health.connect.datatypes.LeanBodyMassRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Mass;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class ieg {
    public static /* synthetic */ LeanBodyMassRecord.Builder a(Metadata metadata, Instant instant, Mass mass) {
        return new LeanBodyMassRecord.Builder(metadata, instant, mass);
    }
}
