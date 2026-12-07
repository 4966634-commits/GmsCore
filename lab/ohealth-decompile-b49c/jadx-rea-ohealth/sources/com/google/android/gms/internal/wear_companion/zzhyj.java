package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhyj {
    private final ComponentName zza;
    private final Integer zzb;
    private final boolean zzc;

    public zzhyj(ComponentName componentName, Integer num, boolean z) {
        this.zza = componentName;
        this.zzb = num;
        this.zzc = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhyj)) {
            return false;
        }
        zzhyj zzhyjVar = (zzhyj) obj;
        return Intrinsics.areEqual(this.zza, zzhyjVar.zza) && Intrinsics.areEqual(this.zzb, zzhyjVar.zzb) && this.zzc == zzhyjVar.zzc;
    }

    public final int hashCode() {
        ComponentName componentName = this.zza;
        int iHashCode = componentName == null ? 0 : componentName.hashCode();
        Integer num = this.zzb;
        return (((iHashCode * 31) + (num != null ? num.hashCode() : 0)) * 31) + Boolean.hashCode(this.zzc);
    }

    public final String toString() {
        ComponentName componentName = this.zza;
        int length = String.valueOf(componentName).length();
        Integer num = this.zzb;
        int length2 = String.valueOf(num).length();
        boolean z = this.zzc;
        StringBuilder sb = new StringBuilder(length + 47 + length2 + 12 + String.valueOf(z).length() + 1);
        sb.append("ActiveWatchFaceInfo(componentName=");
        sb.append(componentName);
        sb.append(", favoriteId=");
        sb.append(num);
        sb.append(", isDefault=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final ComponentName zza() {
        return this.zza;
    }

    public final Integer zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zzc;
    }
}
