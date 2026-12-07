package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhtv {
    private final List zza;
    private final long zzb;

    public zzhtv(List tileConfigInfoList, long j) {
        Intrinsics.checkNotNullParameter(tileConfigInfoList, "tileConfigInfoList");
        this.zza = tileConfigInfoList;
        this.zzb = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhtv)) {
            return false;
        }
        zzhtv zzhtvVar = (zzhtv) obj;
        return Intrinsics.areEqual(this.zza, zzhtvVar.zza) && this.zzb == zzhtvVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + Long.hashCode(this.zzb);
    }

    public final String toString() {
        List list = this.zza;
        int length = String.valueOf(list).length();
        long j = this.zzb;
        StringBuilder sb = new StringBuilder(length + 59 + String.valueOf(j).length() + 1);
        sb.append("TileConfigsFetchResult(tileConfigInfoList=");
        sb.append(list);
        sb.append(", lastModifiedMs=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }

    public final long zzb() {
        return this.zzb;
    }
}
