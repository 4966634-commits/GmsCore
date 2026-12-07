package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.google.android.libraries.wear.companion.setup.model.ConnectionUserType;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgps {
    public static final boolean zza(zzdrl zzdrlVar, ConnectionUserType connectionUserType, Boolean bool) {
        if (zzdrlVar != null) {
            return (connectionUserType != null ? connectionUserType.getZzb() : null) == ConnectionType.TETHERED && Intrinsics.areEqual(bool, Boolean.FALSE);
        }
        return false;
    }

    public static final boolean zzb(zzdrl zzdrlVar, zzgzz zzgzzVar) {
        return zza(zzdrlVar, zzgzzVar != null ? zzgzzVar.getConnectionUserType() : null, zzgzzVar != null ? Boolean.valueOf(zzgzzVar.isPhoneSwitching()) : null);
    }
}
