package com.google.android.libraries.wear.companion.companiondevicemanager.internal;

import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzb extends zzc {
    private final String zza;
    private final boolean zzb;
    private final CdmAssociationManager.WatchPairingStatus zzc;
    private final zze zzd;
    private final DeviceExperience zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzb(String deviceAddress, boolean z, CdmAssociationManager.WatchPairingStatus watchPreviousPairingStatus, zze transferRequestSource, DeviceExperience deviceSetupExperience) {
        super(null);
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(watchPreviousPairingStatus, "watchPreviousPairingStatus");
        Intrinsics.checkNotNullParameter(transferRequestSource, "transferRequestSource");
        Intrinsics.checkNotNullParameter(deviceSetupExperience, "deviceSetupExperience");
        this.zza = deviceAddress;
        this.zzb = z;
        this.zzc = watchPreviousPairingStatus;
        this.zzd = transferRequestSource;
        this.zze = deviceSetupExperience;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzb)) {
            return false;
        }
        zzb zzbVar = (zzb) obj;
        return Intrinsics.areEqual(this.zza, zzbVar.zza) && this.zzb == zzbVar.zzb && Intrinsics.areEqual(this.zzc, zzbVar.zzc) && this.zzd == zzbVar.zzd && this.zze == zzbVar.zze;
    }

    public final int hashCode() {
        return (((((((this.zza.hashCode() * 31) + Boolean.hashCode(this.zzb)) * 31) + this.zzc.hashCode()) * 31) + this.zzd.hashCode()) * 31) + this.zze.hashCode();
    }

    public final String toString() {
        boolean z = this.zzb;
        int length = String.valueOf(z).length();
        CdmAssociationManager.WatchPairingStatus watchPairingStatus = this.zzc;
        int length2 = watchPairingStatus.toString().length();
        zze zzeVar = this.zzd;
        int length3 = String.valueOf(zzeVar).length();
        DeviceExperience deviceExperience = this.zze;
        int length4 = String.valueOf(deviceExperience).length();
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 39 + length + 29 + length2 + 24 + length3 + 24 + length4 + 1);
        sb.append("Success(deviceAddress=");
        sb.append(str);
        sb.append(", isWear2xDevice=");
        sb.append(z);
        sb.append(", watchPreviousPairingStatus=");
        sb.append(watchPairingStatus);
        sb.append(", transferRequestSource=");
        sb.append(zzeVar);
        sb.append(", deviceSetupExperience=");
        sb.append(deviceExperience);
        sb.append(")");
        return sb.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final CdmAssociationManager.WatchPairingStatus zzc() {
        return this.zzc;
    }

    public final zze zzd() {
        return this.zzd;
    }

    public final DeviceExperience zze() {
        return this.zze;
    }
}
