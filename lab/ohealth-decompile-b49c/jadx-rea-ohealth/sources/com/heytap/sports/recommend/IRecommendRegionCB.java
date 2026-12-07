package com.heytap.sports.recommend;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes7.dex */
public interface IRecommendRegionCB extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.sports.recommend.IRecommendRegionCB";

    public static class Default implements IRecommendRegionCB {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.sports.recommend.IRecommendRegionCB
        public void onResult(int i) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IRecommendRegionCB {
        static final int TRANSACTION_onResult = 1;

        public static class Proxy implements IRecommendRegionCB {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IRecommendRegionCB.DESCRIPTOR;
            }

            @Override // com.heytap.sports.recommend.IRecommendRegionCB
            public void onResult(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IRecommendRegionCB.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IRecommendRegionCB.DESCRIPTOR);
        }

        public static IRecommendRegionCB asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IRecommendRegionCB.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IRecommendRegionCB)) ? new Proxy(iBinder) : (IRecommendRegionCB) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IRecommendRegionCB.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IRecommendRegionCB.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onResult(parcel.readInt());
            return true;
        }
    }

    void onResult(int i) throws RemoteException;
}
