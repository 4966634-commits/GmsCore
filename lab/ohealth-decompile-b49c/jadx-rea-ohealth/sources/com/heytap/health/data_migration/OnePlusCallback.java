package com.heytap.health.data_migration;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* loaded from: classes10.dex */
public interface OnePlusCallback extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.health.data_migration.OnePlusCallback";

    public static class Default implements OnePlusCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.health.data_migration.OnePlusCallback
        public void onFileGenerated(long j, long j2, Intent intent) throws RemoteException {
        }

        @Override // com.heytap.health.data_migration.OnePlusCallback
        public void onNoSpace() throws RemoteException {
        }

        @Override // com.heytap.health.data_migration.OnePlusCallback
        public void packagingCompleted() throws RemoteException {
        }

        @Override // com.heytap.health.data_migration.OnePlusCallback
        public void password(String str) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements OnePlusCallback {
        static final int TRANSACTION_onFileGenerated = 4;
        static final int TRANSACTION_onNoSpace = 3;
        static final int TRANSACTION_packagingCompleted = 2;
        static final int TRANSACTION_password = 1;

        public static class Proxy implements OnePlusCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return OnePlusCallback.DESCRIPTOR;
            }

            @Override // com.heytap.health.data_migration.OnePlusCallback
            public void onFileGenerated(long j, long j2, Intent intent) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OnePlusCallback.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    a.d(parcelObtain, intent, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.data_migration.OnePlusCallback
            public void onNoSpace() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OnePlusCallback.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.data_migration.OnePlusCallback
            public void packagingCompleted() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OnePlusCallback.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.data_migration.OnePlusCallback
            public void password(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(OnePlusCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, OnePlusCallback.DESCRIPTOR);
        }

        public static OnePlusCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(OnePlusCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof OnePlusCallback)) ? new Proxy(iBinder) : (OnePlusCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(OnePlusCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(OnePlusCallback.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                password(parcel.readString());
                parcel2.writeNoException();
            } else if (i == 2) {
                packagingCompleted();
                parcel2.writeNoException();
            } else if (i == 3) {
                onNoSpace();
                parcel2.writeNoException();
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onFileGenerated(parcel.readLong(), parcel.readLong(), (Intent) a.c(parcel, Intent.CREATOR));
                parcel2.writeNoException();
            }
            return true;
        }
    }

    public static class a {
        public static <T> T c(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static <T extends Parcelable> void d(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    void onFileGenerated(long j, long j2, Intent intent) throws RemoteException;

    void onNoSpace() throws RemoteException;

    void packagingCompleted() throws RemoteException;

    void password(String str) throws RemoteException;
}
