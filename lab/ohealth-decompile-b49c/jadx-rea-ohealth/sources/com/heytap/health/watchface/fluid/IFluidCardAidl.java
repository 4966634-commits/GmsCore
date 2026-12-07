package com.heytap.health.watchface.fluid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public interface IFluidCardAidl extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.health.watchface.fluid.IFluidCardAidl";

    public static class Default implements IFluidCardAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.health.watchface.fluid.IFluidCardAidl
        public void closeCard(String str) throws RemoteException {
        }

        @Override // com.heytap.health.watchface.fluid.IFluidCardAidl
        public void sendCard(String str) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IFluidCardAidl {
        static final int TRANSACTION_closeCard = 2;
        static final int TRANSACTION_sendCard = 1;

        public static class Proxy implements IFluidCardAidl {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.health.watchface.fluid.IFluidCardAidl
            public void closeCard(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFluidCardAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IFluidCardAidl.DESCRIPTOR;
            }

            @Override // com.heytap.health.watchface.fluid.IFluidCardAidl
            public void sendCard(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFluidCardAidl.DESCRIPTOR);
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
            attachInterface(this, IFluidCardAidl.DESCRIPTOR);
        }

        public static IFluidCardAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IFluidCardAidl.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IFluidCardAidl)) ? new Proxy(iBinder) : (IFluidCardAidl) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IFluidCardAidl.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IFluidCardAidl.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                sendCard(parcel.readString());
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                closeCard(parcel.readString());
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void closeCard(String str) throws RemoteException;

    void sendCard(String str) throws RemoteException;
}
