package com.google.android.gms.internal.wear_companion;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
final class zzjsb implements zzjsd {
    private final IBinder zza;

    public zzjsb(IBinder iBinder) {
        this.zza = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjsd
    public final void zza(String str, zzjsf zzjsfVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.mno.entitlement.IEuiccProvisioningService");
            parcelObtain.writeString(str);
            parcelObtain.writeStrongInterface(zzjsfVar);
            this.zza.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
