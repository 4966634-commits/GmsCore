package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.connectionparams.ConnectionParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcuz implements ConnectionParams {
    private final List zza;
    private final List zzb;
    private final List zzc;

    public zzcuz(List allowedCapabilities, List allowedPackages, List allowedDataItemFilters) {
        Intrinsics.checkNotNullParameter(allowedCapabilities, "allowedCapabilities");
        Intrinsics.checkNotNullParameter(allowedPackages, "allowedPackages");
        Intrinsics.checkNotNullParameter(allowedDataItemFilters, "allowedDataItemFilters");
        this.zza = allowedCapabilities;
        this.zzb = allowedPackages;
        this.zzc = allowedDataItemFilters;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcuz)) {
            return false;
        }
        zzcuz zzcuzVar = (zzcuz) obj;
        return Intrinsics.areEqual(this.zza, zzcuzVar.zza) && Intrinsics.areEqual(this.zzb, zzcuzVar.zzb) && Intrinsics.areEqual(this.zzc, zzcuzVar.zzc);
    }

    @Override // com.google.android.libraries.wear.companion.connectionparams.ConnectionParams
    public final List<String> getAllowedCapabilities() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.connectionparams.ConnectionParams
    public final List<zzcva> getAllowedDataItemFilters() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.connectionparams.ConnectionParams
    public final List<String> getAllowedPackages() {
        return this.zzb;
    }

    public final int hashCode() {
        return (((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }

    public final String toString() {
        List list = this.zza;
        int length = String.valueOf(list).length();
        List list2 = this.zzb;
        int length2 = String.valueOf(list2).length();
        List list3 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 59 + length2 + 25 + String.valueOf(list3).length() + 1);
        sb.append("ConnectionParamsImpl(allowedCapabilities=");
        sb.append(list);
        sb.append(", allowedPackages=");
        sb.append(list2);
        sb.append(", allowedDataItemFilters=");
        sb.append(list3);
        sb.append(")");
        return sb.toString();
    }
}
