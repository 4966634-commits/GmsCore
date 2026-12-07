package com.google.android.gms.internal.wear_companion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhtx {
    private final List zza;
    private final int zzb;

    public zzhtx(List tileProviderInfoList, int i) {
        Intrinsics.checkNotNullParameter(tileProviderInfoList, "tileProviderInfoList");
        this.zza = tileProviderInfoList;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhtx)) {
            return false;
        }
        zzhtx zzhtxVar = (zzhtx) obj;
        return Intrinsics.areEqual(this.zza, zzhtxVar.zza) && this.zzb == zzhtxVar.zzb;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + Integer.hashCode(this.zzb);
    }

    public final String toString() {
        List list = this.zza;
        int length = list.toString().length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 60 + String.valueOf(i).length() + 1);
        sb.append("TileProvidersFetchResult(tileProviderInfoList=");
        sb.append(list);
        sb.append(", maxNumTiles=");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }

    public final List zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }
}
