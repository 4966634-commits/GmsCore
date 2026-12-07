package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhtw {
    private final ComponentName zza;
    private final String zzb;
    private final String zzc;
    private final boolean zzd;
    private final String zze;
    private final zzbjc zzf;
    private final zzbpu zzg;

    public zzhtw(ComponentName componentName, String name, String app, boolean z, String str, zzbjc zzbjcVar, zzbpu zzbpuVar) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(app, "app");
        this.zza = componentName;
        this.zzb = name;
        this.zzc = app;
        this.zzd = z;
        this.zze = str;
        this.zzf = zzbjcVar;
        this.zzg = zzbpuVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzhtw)) {
            return false;
        }
        zzhtw zzhtwVar = (zzhtw) obj;
        return Intrinsics.areEqual(this.zza, zzhtwVar.zza) && Intrinsics.areEqual(this.zzb, zzhtwVar.zzb) && Intrinsics.areEqual(this.zzc, zzhtwVar.zzc) && this.zzd == zzhtwVar.zzd && Intrinsics.areEqual(this.zze, zzhtwVar.zze) && Intrinsics.areEqual(this.zzf, zzhtwVar.zzf) && Intrinsics.areEqual(this.zzg, zzhtwVar.zzg);
    }

    public final int hashCode() {
        int iHashCode = (((((this.zza.hashCode() * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode()) * 31) + Boolean.hashCode(this.zzd);
        String str = this.zze;
        int iHashCode2 = ((iHashCode * 31) + (str == null ? 0 : str.hashCode())) * 31;
        zzbjc zzbjcVar = this.zzf;
        int iHashCode3 = (iHashCode2 + (zzbjcVar == null ? 0 : zzbjcVar.hashCode())) * 31;
        zzbpu zzbpuVar = this.zzg;
        return iHashCode3 + (zzbpuVar != null ? zzbpuVar.hashCode() : 0);
    }

    public final String toString() {
        ComponentName componentName = this.zza;
        int length = componentName.toString().length();
        String str = this.zzb;
        int length2 = String.valueOf(str).length();
        String str2 = this.zzc;
        int length3 = String.valueOf(str2).length();
        boolean z = this.zzd;
        int length4 = String.valueOf(z).length();
        String str3 = this.zze;
        int length5 = String.valueOf(str3).length();
        zzbjc zzbjcVar = this.zzf;
        int length6 = String.valueOf(zzbjcVar).length();
        zzbpu zzbpuVar = this.zzg;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 6 + length3 + 24 + length4 + 14 + length5 + 15 + length6 + 17 + String.valueOf(zzbpuVar).length() + 1);
        sb.append("TileProviderInfo(componentName=");
        sb.append(componentName);
        sb.append(", name=");
        sb.append(str);
        sb.append(", app=");
        sb.append(str2);
        sb.append(", supportsMultiInstance=");
        sb.append(z);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", previewAsset=");
        sb.append(zzbjcVar);
        sb.append(", vendorMetadata=");
        sb.append(zzbpuVar);
        sb.append(")");
        return sb.toString();
    }

    public final ComponentName zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzd;
    }

    public final String zze() {
        return this.zze;
    }

    public final zzbjc zzf() {
        return this.zzf;
    }

    public final zzbpu zzg() {
        return this.zzg;
    }
}
