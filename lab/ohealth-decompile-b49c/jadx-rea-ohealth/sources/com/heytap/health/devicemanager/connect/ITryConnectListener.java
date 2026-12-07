package com.heytap.health.devicemanager.connect;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes10.dex */
public interface ITryConnectListener extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.health.devicemanager.connect.ITryConnectListener";

    public static class Default implements ITryConnectListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectListener
        public void onResult(boolean z) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ITryConnectListener {
        static final int TRANSACTION_onResult = 1;

        public static class Proxy implements ITryConnectListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITryConnectListener.DESCRIPTOR;
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectListener
            public void onResult(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectListener.DESCRIPTOR);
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
            attachInterface(this, ITryConnectListener.DESCRIPTOR);
        }

        public static ITryConnectListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ITryConnectListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITryConnectListener)) ? new Proxy(iBinder) : (ITryConnectListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ITryConnectListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ITryConnectListener.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onResult(parcel.readInt() != 0);
            parcel2.writeNoException();
            return true;
        }
    }

    void onResult(boolean z) throws RemoteException;
}
