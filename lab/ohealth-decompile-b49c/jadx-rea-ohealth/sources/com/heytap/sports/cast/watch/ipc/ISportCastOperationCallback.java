package com.heytap.sports.cast.watch.ipc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes7.dex */
public interface ISportCastOperationCallback extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.sports.cast.watch.ipc.ISportCastOperationCallback";

    public static class Default implements ISportCastOperationCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.sports.cast.watch.ipc.ISportCastOperationCallback
        public void onResult(String str, boolean z, int i) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ISportCastOperationCallback {
        static final int TRANSACTION_onResult = 1;

        public static class Proxy implements ISportCastOperationCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISportCastOperationCallback.DESCRIPTOR;
            }

            @Override // com.heytap.sports.cast.watch.ipc.ISportCastOperationCallback
            public void onResult(String str, boolean z, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportCastOperationCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISportCastOperationCallback.DESCRIPTOR);
        }

        public static ISportCastOperationCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISportCastOperationCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISportCastOperationCallback)) ? new Proxy(iBinder) : (ISportCastOperationCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISportCastOperationCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ISportCastOperationCallback.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onResult(parcel.readString(), parcel.readInt() != 0, parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    void onResult(String str, boolean z, int i) throws RemoteException;
}
