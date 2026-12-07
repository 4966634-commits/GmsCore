package com.google.android.libraries.wear.companion.watch.impl;

import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes4.dex */
public final class zzbs {
    private static final long zza;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zza = DurationKt.toDuration(1, DurationUnit.MINUTES);
    }
}
