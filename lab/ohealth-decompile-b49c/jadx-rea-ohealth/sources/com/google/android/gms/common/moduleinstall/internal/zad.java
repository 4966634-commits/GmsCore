package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallIntentResponse;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.internal.base.zab;
import com.oplus.aiunit.vision.ldq;

/* loaded from: classes3.dex */
public abstract class zad extends zab implements zae {
    public zad() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            Status status = (Status) ldq.a(parcel, Status.CREATOR);
            ModuleAvailabilityResponse moduleAvailabilityResponse = (ModuleAvailabilityResponse) ldq.a(parcel, ModuleAvailabilityResponse.CREATOR);
            ldq.d(parcel);
            zab(status, moduleAvailabilityResponse);
        } else if (i == 2) {
            Status status2 = (Status) ldq.a(parcel, Status.CREATOR);
            ModuleInstallResponse moduleInstallResponse = (ModuleInstallResponse) ldq.a(parcel, ModuleInstallResponse.CREATOR);
            ldq.d(parcel);
            zac(status2, moduleInstallResponse);
        } else if (i == 3) {
            Status status3 = (Status) ldq.a(parcel, Status.CREATOR);
            ModuleInstallIntentResponse moduleInstallIntentResponse = (ModuleInstallIntentResponse) ldq.a(parcel, ModuleInstallIntentResponse.CREATOR);
            ldq.d(parcel);
            zad(status3, moduleInstallIntentResponse);
        } else {
            if (i != 4) {
                return false;
            }
            Status status4 = (Status) ldq.a(parcel, Status.CREATOR);
            ldq.d(parcel);
            zae(status4);
        }
        return true;
    }
}
