package com.heytap.wearable.watch.clock;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes7.dex */
public interface IWorldClockMainApi extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.wearable.watch.clock.IWorldClockMainApi";

    public static class Default implements IWorldClockMainApi {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.wearable.watch.clock.IWorldClockMainApi
        public void notifyWatchCityListUpdated(String str) throws RemoteException {
        }

        @Override // com.heytap.wearable.watch.clock.IWorldClockMainApi
        public void notifyWatchSpUpdated() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IWorldClockMainApi {
        static final int TRANSACTION_notifyWatchCityListUpdated = 2;
        static final int TRANSACTION_notifyWatchSpUpdated = 1;

        public static class Proxy implements IWorldClockMainApi {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IWorldClockMainApi.DESCRIPTOR;
            }

            @Override // com.heytap.wearable.watch.clock.IWorldClockMainApi
            public void notifyWatchCityListUpdated(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWorldClockMainApi.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.wearable.watch.clock.IWorldClockMainApi
            public void notifyWatchSpUpdated() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IWorldClockMainApi.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IWorldClockMainApi.DESCRIPTOR);
        }

        public static IWorldClockMainApi asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IWorldClockMainApi.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IWorldClockMainApi)) ? new Proxy(iBinder) : (IWorldClockMainApi) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IWorldClockMainApi.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IWorldClockMainApi.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                notifyWatchSpUpdated();
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                notifyWatchCityListUpdated(parcel.readString());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void notifyWatchCityListUpdated(String str) throws RemoteException;

    void notifyWatchSpUpdated() throws RemoteException;
}
