package com.google.android.libraries.wear.companion.companiondevicemanager.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zza extends zzc {
    private final zzd zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zza(zzd cdmAssociationStatus) {
        super(null);
        Intrinsics.checkNotNullParameter(cdmAssociationStatus, "cdmAssociationStatus");
        this.zza = cdmAssociationStatus;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zza) && this.zza == ((zza) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        zzd zzdVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzdVar).length() + 30);
        sb.append("Failure(cdmAssociationStatus=");
        sb.append(zzdVar);
        sb.append(")");
        return sb.toString();
    }

    public final zzd zza() {
        return this.zza;
    }
}
