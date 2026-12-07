package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhtu {
    private final int zza;
    private final ComponentName zzb;
    private final zzbpu zzc;

    public zzhtu(int i, ComponentName componentName, zzbpu zzbpuVar) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.zza = i;
        this.zzb = componentName;
        this.zzc = zzbpuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhtu)) {
            return false;
        }
        zzhtu zzhtuVar = (zzhtu) obj;
        return this.zza == zzhtuVar.zza && Intrinsics.areEqual(this.zzb, zzhtuVar.zzb) && Intrinsics.areEqual(this.zzc, zzhtuVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.zza) * 31) + this.zzb.hashCode();
        zzbpu zzbpuVar = this.zzc;
        return (iHashCode * 31) + (zzbpuVar == null ? 0 : zzbpuVar.hashCode());
    }

    public final String toString() {
        int i = this.zza;
        int length = String.valueOf(i).length();
        ComponentName componentName = this.zzb;
        int length2 = String.valueOf(componentName).length();
        zzbpu zzbpuVar = this.zzc;
        StringBuilder sb = new StringBuilder(length + 34 + length2 + 17 + String.valueOf(zzbpuVar).length() + 1);
        sb.append("TileConfigInfo(id=");
        sb.append(i);
        sb.append(", componentName=");
        sb.append(componentName);
        sb.append(", vendorMetadata=");
        sb.append(zzbpuVar);
        sb.append(")");
        return sb.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final ComponentName zzb() {
        return this.zzb;
    }

    public final zzbpu zzc() {
        return this.zzc;
    }
}
