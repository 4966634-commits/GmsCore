package com.google.android.gms.internal.wear_companion;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgzy {
    private static final zzgzx zza = new zzgzx(null);
    private final String zzb;
    private final boolean zzc;
    private final zzbpu zzd;

    public zzgzy(String modelId, boolean z, byte[] bArr) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        zzbpu zzbpuVarZza = bArr != null ? zzbpv.zza(bArr) : null;
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        this.zzb = modelId;
        this.zzc = z;
        this.zzd = zzbpuVarZza;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgzy)) {
            return false;
        }
        zzgzy zzgzyVar = (zzgzy) obj;
        return Intrinsics.areEqual(this.zzb, zzgzyVar.zzb) && this.zzc == zzgzyVar.zzc && Intrinsics.areEqual(this.zzd, zzgzyVar.zzd);
    }

    public final int hashCode() {
        int iHashCode = (this.zzb.hashCode() * 31) + Boolean.hashCode(this.zzc);
        zzbpu zzbpuVar = this.zzd;
        return (iHashCode * 31) + (zzbpuVar == null ? 0 : zzbpuVar.hashCode());
    }

    public final String toString() {
        boolean z = this.zzc;
        int length = String.valueOf(z).length();
        zzbpu zzbpuVar = this.zzd;
        int length2 = String.valueOf(zzbpuVar).length();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(str.length() + 36 + length + 7 + length2 + 1);
        sb.append("FastPairData(modelId=");
        sb.append(str);
        sb.append(", needsPairing=");
        sb.append(z);
        sb.append(", data=");
        sb.append(zzbpuVar);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zzb;
    }

    public final boolean zzb() {
        return this.zzc;
    }

    public final Byte zzc() {
        byte[] bArrZza;
        zzbpu zzbpuVar = this.zzd;
        if (zzbpuVar == null || (bArrZza = zzbpuVar.zza()) == null) {
            return null;
        }
        return ArraysKt.getOrNull(bArrZza, 0);
    }

    public final com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze zzd() {
        byte[] bArrZza;
        Byte orNull;
        zzbpu zzbpuVar = this.zzd;
        if (zzbpuVar == null || (bArrZza = zzbpuVar.zza()) == null || (orNull = ArraysKt.getOrNull(bArrZza, 1)) == null) {
            return null;
        }
        return zzcrz.zzc(orNull.byteValue());
    }
}
