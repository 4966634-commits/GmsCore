package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhtz {
    private final zzhtx zza;
    private final zzhtv zzb;
    private final zzhtv zzc;

    public zzhtz(zzhtx zzhtxVar, zzhtv zzhtvVar, zzhtv zzhtvVar2) {
        this.zza = zzhtxVar;
        this.zzb = zzhtvVar;
        this.zzc = zzhtvVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhtz)) {
            return false;
        }
        zzhtz zzhtzVar = (zzhtz) obj;
        return Intrinsics.areEqual(this.zza, zzhtzVar.zza) && Intrinsics.areEqual(this.zzb, zzhtzVar.zzb) && Intrinsics.areEqual(this.zzc, zzhtzVar.zzc);
    }

    public final int hashCode() {
        zzhtx zzhtxVar = this.zza;
        int iHashCode = zzhtxVar == null ? 0 : zzhtxVar.hashCode();
        zzhtv zzhtvVar = this.zzb;
        int iHashCode2 = zzhtvVar == null ? 0 : zzhtvVar.hashCode();
        int i = iHashCode * 31;
        zzhtv zzhtvVar2 = this.zzc;
        return ((i + iHashCode2) * 31) + (zzhtvVar2 != null ? zzhtvVar2.hashCode() : 0);
    }

    public final String toString() {
        zzhtx zzhtxVar = this.zza;
        int length = String.valueOf(zzhtxVar).length();
        zzhtv zzhtvVar = this.zzb;
        int length2 = String.valueOf(zzhtvVar).length();
        zzhtv zzhtvVar2 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 73 + length2 + 30 + String.valueOf(zzhtvVar2).length() + 1);
        sb.append("TilesFetchResult(tileProvidersFetchResult=");
        sb.append(zzhtxVar);
        sb.append(", remoteTileConfigsFetchResult=");
        sb.append(zzhtvVar);
        sb.append(", localTileConfigsFetchResult=");
        sb.append(zzhtvVar2);
        sb.append(")");
        return sb.toString();
    }

    public final zzhtx zza() {
        return this.zza;
    }

    public final zzhtv zzb() {
        return this.zzb;
    }

    public final zzhtv zzc() {
        return this.zzc;
    }
}
