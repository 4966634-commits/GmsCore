package com.google.android.libraries.wear.companion.calling.service;

import com.google.android.gms.internal.wear_companion.zzcee;
import com.google.android.gms.internal.wear_companion.zzceh;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzb {
    private zzcee zza;
    private zzceh zzb;

    public zzb(zzcee zzceeVar, zzceh zzcehVar) {
        this.zza = null;
        this.zzb = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzb)) {
            return false;
        }
        zzb zzbVar = (zzb) obj;
        return Intrinsics.areEqual(this.zza, zzbVar.zza) && Intrinsics.areEqual(this.zzb, zzbVar.zzb);
    }

    public final int hashCode() {
        zzcee zzceeVar = this.zza;
        int iHashCode = zzceeVar == null ? 0 : zzceeVar.hashCode();
        zzceh zzcehVar = this.zzb;
        return (iHashCode * 31) + (zzcehVar != null ? zzcehVar.hashCode() : 0);
    }

    public final String toString() {
        zzcee zzceeVar = this.zza;
        zzceh zzcehVar = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(zzceeVar).length() + 36 + String.valueOf(zzcehVar).length() + 1);
        sb.append("Result(preQueryResult=");
        sb.append(zzceeVar);
        sb.append(", queryResult=");
        sb.append(zzcehVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzcee zza() {
        return this.zza;
    }

    public final void zzb(zzcee zzceeVar) {
        this.zza = zzceeVar;
    }

    public final zzceh zzc() {
        return this.zzb;
    }

    public final void zzd(zzceh zzcehVar) {
        this.zzb = zzcehVar;
    }

    public zzb() {
        this(null, null);
    }
}
