package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhxj {
    public static final ConnectionState zza(Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "<this>");
        ConnectionState currentValue = watch.isConnected().getCurrentValue();
        return currentValue == null ? ConnectionState.DISCONNECTED : currentValue;
    }
}
