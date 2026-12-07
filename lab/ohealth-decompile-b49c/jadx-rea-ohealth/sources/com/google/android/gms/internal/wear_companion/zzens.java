package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzens extends zzenr {
    private final zzenv zza;
    private final boolean zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzens(zzenv networkType, boolean z) {
        super(null);
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        this.zza = networkType;
        this.zzb = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzens)) {
            return false;
        }
        zzens zzensVar = (zzens) obj;
        return this.zza == zzensVar.zza && this.zzb == zzensVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb);
    }

    public final String toString() {
        zzenv zzenvVar = this.zza;
        int length = String.valueOf(zzenvVar).length();
        boolean z = this.zzb;
        StringBuilder sb = new StringBuilder(length + 47 + String.valueOf(z).length() + 1);
        sb.append("NetworkStatusConnected(networkType=");
        sb.append(zzenvVar);
        sb.append(", isMetered=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenr
    public final zzenv zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzenr
    public final boolean zzb() {
        return this.zzb;
    }
}
