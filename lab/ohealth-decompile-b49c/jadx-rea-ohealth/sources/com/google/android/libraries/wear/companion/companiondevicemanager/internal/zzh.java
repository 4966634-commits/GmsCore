package com.google.android.libraries.wear.companion.companiondevicemanager.internal;

import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zzh extends CdmAssociationManager.WatchPairingStatus {
    private final zzg zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzh(zzg with) {
        super(null);
        Intrinsics.checkNotNullParameter(with, "with");
        this.zza = with;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzh) && this.zza == ((zzh) obj).zza;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager.WatchPairingStatus
    public final String toString() {
        zzg zzgVar = this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(zzgVar).length() + 13);
        sb.append("Paired(with=");
        sb.append(zzgVar);
        sb.append(")");
        return sb.toString();
    }
}
