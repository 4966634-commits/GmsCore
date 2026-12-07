package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.dumpable.Dumpable;
import com.google.android.libraries.wear.companion.init.configuration.NotificationConfiguration;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* loaded from: classes3.dex */
public final class zzdsj extends NotificationConfiguration {
    private final long zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zzdsj(NotificationHandler notificationHandler, boolean z, Set autoflushPackages, boolean z2, boolean z3, boolean z4, Integer num, long j, int i, Dumpable dumpable, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        super(notificationHandler, z, autoflushPackages, z2, z3, z4, dumpable);
        Duration.Companion companion = Duration.INSTANCE;
        long duration = DurationKt.toDuration(1, DurationUnit.SECONDS);
        Intrinsics.checkNotNullParameter(autoflushPackages, "autoflushPackages");
        this.zza = duration;
    }

    public final long zza() {
        return this.zza;
    }
}
