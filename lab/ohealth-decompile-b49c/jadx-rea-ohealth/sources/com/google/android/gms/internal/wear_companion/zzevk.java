package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.init.configuration.ISdkConfiguration;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzevk {
    public static final zzevk zza = new zzevk();

    private zzevk() {
    }

    public final NotificationHandler zza(ISdkConfiguration sdkConfiguration) {
        Intrinsics.checkNotNullParameter(sdkConfiguration, "sdkConfiguration");
        return sdkConfiguration.getNotificationConfiguration().getZza();
    }
}
