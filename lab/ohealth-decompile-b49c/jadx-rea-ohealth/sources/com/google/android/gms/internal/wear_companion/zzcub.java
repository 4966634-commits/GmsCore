package com.google.android.gms.internal.wear_companion;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcub {
    private Map zza;
    private final Set zzb;
    private final Set zzc;
    private final Set zzd;

    public zzcub() {
        this(null, null, null, null, 15, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzcub)) {
            return false;
        }
        zzcub zzcubVar = (zzcub) obj;
        return Intrinsics.areEqual(this.zza, zzcubVar.zza) && Intrinsics.areEqual(this.zzb, zzcubVar.zzb) && Intrinsics.areEqual(this.zzc, zzcubVar.zzc) && Intrinsics.areEqual(this.zzd, zzcubVar.zzd);
    }

    public final int hashCode() {
        return (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode();
    }

    public final String toString() {
        Map map = this.zza;
        int length = String.valueOf(map).length();
        Set set = this.zzb;
        int length2 = set.toString().length();
        Set set2 = this.zzc;
        int length3 = set2.toString().length();
        Set set3 = this.zzd;
        StringBuilder sb = new StringBuilder(length + 67 + length2 + 22 + length3 + 25 + set3.toString().length() + 1);
        sb.append("ConnectionParamsBuilder(supportedConnectionTypes=");
        sb.append(map);
        sb.append(", allowedPackages=");
        sb.append(set);
        sb.append(", allowedCapabilities=");
        sb.append(set2);
        sb.append(", allowedDataItemFilters=");
        sb.append(set3);
        sb.append(")");
        return sb.toString();
    }

    public final Map zza() {
        return this.zza;
    }

    public final void zzb(Map map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.zza = map;
    }

    public final Set zzc() {
        return this.zzb;
    }

    public final Set zzd() {
        return this.zzc;
    }

    public final Set zze() {
        return this.zzd;
    }

    public /* synthetic */ zzcub(Map map, Set set, Set set2, Set set3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Map supportedConnectionTypes = MapsKt.emptyMap();
        HashSet allowedPackages = new HashSet();
        HashSet allowedCapabilities = new HashSet();
        HashSet allowedDataItemFilters = new HashSet();
        Intrinsics.checkNotNullParameter(supportedConnectionTypes, "supportedConnectionTypes");
        Intrinsics.checkNotNullParameter(allowedPackages, "allowedPackages");
        Intrinsics.checkNotNullParameter(allowedCapabilities, "allowedCapabilities");
        Intrinsics.checkNotNullParameter(allowedDataItemFilters, "allowedDataItemFilters");
        this.zza = supportedConnectionTypes;
        this.zzb = allowedPackages;
        this.zzc = allowedCapabilities;
        this.zzd = allowedDataItemFilters;
    }
}
