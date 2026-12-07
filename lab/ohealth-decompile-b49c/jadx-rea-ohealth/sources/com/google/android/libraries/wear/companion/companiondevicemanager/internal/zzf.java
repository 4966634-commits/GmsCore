package com.google.android.libraries.wear.companion.companiondevicemanager.internal;

import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;

/* loaded from: classes4.dex */
public final class zzf extends CdmAssociationManager.WatchPairingStatus {
    public static final zzf zza = new zzf();

    private zzf() {
        super(null);
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zzf);
    }

    public final int hashCode() {
        return -425893438;
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager.WatchPairingStatus
    public final String toString() {
        return "NotPaired";
    }
}
