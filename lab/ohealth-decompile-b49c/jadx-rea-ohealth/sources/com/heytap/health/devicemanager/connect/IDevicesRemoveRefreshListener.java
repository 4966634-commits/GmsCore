package com.heytap.health.devicemanager.connect;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.List;

/* loaded from: classes10.dex */
public interface IDevicesRemoveRefreshListener extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.health.devicemanager.connect.IDevicesRemoveRefreshListener";

    public static class Default implements IDevicesRemoveRefreshListener {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.health.devicemanager.connect.IDevicesRemoveRefreshListener
        public void onRefresh(List<UserDeviceInfo> list) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IDevicesRemoveRefreshListener {
        static final int TRANSACTION_onRefresh = 1;

        public static class Proxy implements IDevicesRemoveRefreshListener {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDevicesRemoveRefreshListener.DESCRIPTOR;
            }

            @Override // com.heytap.health.devicemanager.connect.IDevicesRemoveRefreshListener
            public void onRefresh(List<UserDeviceInfo> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IDevicesRemoveRefreshListener.DESCRIPTOR);
                    a.b(parcelObtain, list, 0);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IDevicesRemoveRefreshListener.DESCRIPTOR);
        }

        public static IDevicesRemoveRefreshListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IDevicesRemoveRefreshListener.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDevicesRemoveRefreshListener)) ? new Proxy(iBinder) : (IDevicesRemoveRefreshListener) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IDevicesRemoveRefreshListener.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IDevicesRemoveRefreshListener.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onRefresh(parcel.createTypedArrayList(UserDeviceInfo.CREATOR));
            parcel2.writeNoException();
            return true;
        }
    }

    public static class a {
        public static <T extends Parcelable> void b(Parcel parcel, List<T> list, int i) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                c(parcel, list.get(i2), i);
            }
        }

        public static <T extends Parcelable> void c(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    void onRefresh(List<UserDeviceInfo> list) throws RemoteException;
}
