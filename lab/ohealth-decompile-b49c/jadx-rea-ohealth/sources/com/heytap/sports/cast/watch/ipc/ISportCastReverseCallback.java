package com.heytap.sports.cast.watch.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes7.dex */
public interface ISportCastReverseCallback extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback";

    public static class Default implements ISportCastReverseCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
        public void onFailed(int i, int[] iArr) throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
        public void onStarted() throws RemoteException {
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
        public void onWaiting() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ISportCastReverseCallback {
        static final int TRANSACTION_onFailed = 3;
        static final int TRANSACTION_onStarted = 2;
        static final int TRANSACTION_onWaiting = 1;

        public static class Proxy implements ISportCastReverseCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISportCastReverseCallback.DESCRIPTOR;
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
            public void onFailed(int i, int[] iArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastReverseCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeIntArray(iArr);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
            public void onStarted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastReverseCallback.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
            public void onWaiting() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastReverseCallback.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISportCastReverseCallback.DESCRIPTOR);
        }

        public static ISportCastReverseCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISportCastReverseCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISportCastReverseCallback)) ? new Proxy(iBinder) : (ISportCastReverseCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISportCastReverseCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ISportCastReverseCallback.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onWaiting();
                parcel2.writeNoException();
            } else if (i == 2) {
                onStarted();
                parcel2.writeNoException();
            } else {
                if (i != 3) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onFailed(parcel.readInt(), parcel.createIntArray());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void onFailed(int i, int[] iArr) throws RemoteException;

    void onStarted() throws RemoteException;

    void onWaiting() throws RemoteException;
}
