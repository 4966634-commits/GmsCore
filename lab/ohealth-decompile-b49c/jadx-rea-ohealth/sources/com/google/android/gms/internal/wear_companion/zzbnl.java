package com.google.android.gms.internal.wear_companion;

import androidx.annotation.VisibleForTesting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbnl extends zzbmw {
    private final Object zza;

    @VisibleForTesting
    public zzbnl(Object obj, long j) {
        super(j);
        this.zza = obj;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbmw
    public final String zzb() {
        return String.valueOf(this.zza);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbmw
    public final boolean zzc(zzbmw other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof zzbnl) {
            return Intrinsics.areEqual(this.zza, ((zzbnl) other).zza);
        }
        return false;
    }
}
