package com.heytap.health.devicemanager.deviceinfo;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes10.dex */
public interface IParentalControlEnableListener extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.health.devicemanager.deviceinfo.IParentalControlEnableListener";

    public static class Default implements IParentalControlEnableListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.health.devicemanager.deviceinfo.IParentalControlEnableListener
        public void onChange(boolean z) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IParentalControlEnableListener {
        static final int TRANSACTION_onChange = 1;

        public static class Proxy implements IParentalControlEnableListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IParentalControlEnableListener.DESCRIPTOR;
            }

            @Override // com.heytap.health.devicemanager.deviceinfo.IParentalControlEnableListener
            public void onChange(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IParentalControlEnableListener.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IParentalControlEnableListener.DESCRIPTOR);
        }

        public static IParentalControlEnableListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IParentalControlEnableListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IParentalControlEnableListener)) ? new Proxy(iBinder) : (IParentalControlEnableListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IParentalControlEnableListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IParentalControlEnableListener.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onChange(parcel.readInt() != 0);
            parcel2.writeNoException();
            return true;
        }
    }

    void onChange(boolean z) throws RemoteException;
}
