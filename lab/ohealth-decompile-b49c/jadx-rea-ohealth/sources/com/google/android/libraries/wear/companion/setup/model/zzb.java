package com.google.android.libraries.wear.companion.setup.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzb {
    public static final boolean zza(ConnectionUserType connectionUserType) {
        Intrinsics.checkNotNullParameter(connectionUserType, "<this>");
        return connectionUserType.getZza() == UserType.SUPERVISED_CHILD;
    }

    public static final boolean zzb(ConnectionUserType connectionUserType) {
        Intrinsics.checkNotNullParameter(connectionUserType, "<this>");
        return connectionUserType.getZzb() == ConnectionType.TETHERED;
    }
}
