package com.oplus.aiunit.vision;

import android.health.connect.datatypes.HeightRecord;
import android.health.connect.datatypes.Metadata;
import android.health.connect.datatypes.units.Length;
import java.time.Instant;

/* loaded from: classes5.dex */
public final /* synthetic */ class beg {
    public static /* synthetic */ HeightRecord.Builder a(Metadata metadata, Instant instant, Length length) {
        return new HeightRecord.Builder(metadata, instant, length);
    }
}
