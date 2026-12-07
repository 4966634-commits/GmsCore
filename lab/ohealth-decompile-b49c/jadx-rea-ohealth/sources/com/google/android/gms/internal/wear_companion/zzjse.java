package com.google.android.gms.internal.wear_companion;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public abstract class zzjse extends Binder implements zzjsf {
    public zzjse() {
        attachInterface(this, "com.mno.entitlement.IResponseCallback");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i > 0 && i <= 16777215) {
            parcel.enforceInterface("com.mno.entitlement.IResponseCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.mno.entitlement.IResponseCallback");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        zza(parcel.readString());
        parcel2.writeNoException();
        return true;
    }
}
