package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.ConnectionConfiguration;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcpv {
    public static final boolean zza(ConnectionConfiguration connectionConfiguration) {
        Intrinsics.checkNotNullParameter(connectionConfiguration, "<this>");
        return connectionConfiguration.isValid() && connectionConfiguration.getType() == 2;
    }
}
