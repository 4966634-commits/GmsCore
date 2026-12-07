package com.oplus.aiunit.vision;

import android.health.connect.datatypes.BoneMassRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Mass;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class zeg {
    public static /* synthetic */ BoneMassRecord.Builder a(Metadata metadata, Instant instant, Mass mass) {
        return new BoneMassRecord.Builder(metadata, instant, mass);
    }
}
