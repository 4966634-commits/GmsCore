package com.heytap.health.data_migration;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.heytap.health.data_migration.OnePlusCallback;

/* loaded from: classes10.dex */
public interface OnePlusInterface extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.health.data_migration.OnePlusInterface";

    public static class Default implements OnePlusInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.health.data_migration.OnePlusInterface
        public void setCallback(OnePlusCallback onePlusCallback) throws RemoteException {
        }

        @Override // com.heytap.health.data_migration.OnePlusInterface
        public void startMigrate() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements OnePlusInterface {
        static final int TRANSACTION_setCallback = 1;
        static final int TRANSACTION_startMigrate = 2;

        public static class Proxy implements OnePlusInterface {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return OnePlusInterface.DESCRIPTOR;
            }

            @Override // com.heytap.health.data_migration.OnePlusInterface
            public void setCallback(OnePlusCallback onePlusCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OnePlusInterface.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(onePlusCallback);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.data_migration.OnePlusInterface
            public void startMigrate() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OnePlusInterface.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, OnePlusInterface.DESCRIPTOR);
        }

        public static OnePlusInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(OnePlusInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof OnePlusInterface)) ? new Proxy(iBinder) : (OnePlusInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(OnePlusInterface.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(OnePlusInterface.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                setCallback(OnePlusCallback.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                startMigrate();
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void setCallback(OnePlusCallback onePlusCallback) throws RemoteException;

    void startMigrate() throws RemoteException;
}
