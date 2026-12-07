package com.google.android.gms.internal.wear_companion;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public abstract class zzjsc extends Binder implements zzjsd {
    public static zzjsd zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.mno.entitlement.IEuiccProvisioningService");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof zzjsd)) ? new zzjsb(iBinder) : (zzjsd) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        throw null;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        throw null;
    }
}
