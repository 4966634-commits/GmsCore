package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.companiondevicemanager.CompanionDeviceManagerApi;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzcsb implements Function1 {
    static final /* synthetic */ zzcsb zza = new zzcsb();

    private /* synthetic */ zzcsb() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd status = (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzd) obj;
        int i = zzcse.zza;
        Intrinsics.checkNotNullParameter(status, "status");
        switch (zzcsd.zza[status.ordinal()]) {
            case 1:
                return CompanionDeviceManagerApi.AssociationStatus.SUCCEEDED;
            case 2:
                return CompanionDeviceManagerApi.AssociationStatus.FAILED;
            case 3:
                return CompanionDeviceManagerApi.AssociationStatus.USER_DENIED;
            case 4:
                return CompanionDeviceManagerApi.AssociationStatus.CDM_NOT_AVAILABLE;
            case 5:
                return CompanionDeviceManagerApi.AssociationStatus.CDM_ASSOCIATE_CANCELED;
            case 6:
                return CompanionDeviceManagerApi.AssociationStatus.CDM_DISCOVERY_TIMEOUT;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
