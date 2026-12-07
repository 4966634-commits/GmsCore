package com.heytap.health.watch.notification;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.heytap.health.watch.notification.INotificationBooleanCallback;

/* loaded from: classes2.dex */
public interface INotificationMainAidl extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.health.watch.notification.INotificationMainAidl";

    public static class Default implements INotificationMainAidl {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.health.watch.notification.INotificationMainAidl
        public void cancelAlarm() throws RemoteException {
        }

        @Override // com.heytap.health.watch.notification.INotificationMainAidl
        public void getWearOSNotificationListenerStatus(INotificationBooleanCallback iNotificationBooleanCallback) throws RemoteException {
        }

        @Override // com.heytap.health.watch.notification.INotificationMainAidl
        public void requestWearOSNotificationListener(INotificationBooleanCallback iNotificationBooleanCallback) throws RemoteException {
        }

        @Override // com.heytap.health.watch.notification.INotificationMainAidl
        public void setAlarm() throws RemoteException {
        }

        @Override // com.heytap.health.watch.notification.INotificationMainAidl
        public void syncWearOSSwitchesStatusToStub() throws RemoteException {
        }

        @Override // com.heytap.health.watch.notification.INotificationMainAidl
        public void toggleWearOSNotificationListener(boolean z) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements INotificationMainAidl {
        static final int TRANSACTION_cancelAlarm = 2;
        static final int TRANSACTION_getWearOSNotificationListenerStatus = 4;
        static final int TRANSACTION_requestWearOSNotificationListener = 5;
        static final int TRANSACTION_setAlarm = 1;
        static final int TRANSACTION_syncWearOSSwitchesStatusToStub = 6;
        static final int TRANSACTION_toggleWearOSNotificationListener = 3;

        public static class Proxy implements INotificationMainAidl {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.health.watch.notification.INotificationMainAidl
            public void cancelAlarm() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationMainAidl.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return INotificationMainAidl.DESCRIPTOR;
            }

            @Override // com.heytap.health.watch.notification.INotificationMainAidl
            public void getWearOSNotificationListenerStatus(INotificationBooleanCallback iNotificationBooleanCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationMainAidl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iNotificationBooleanCallback);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.watch.notification.INotificationMainAidl
            public void requestWearOSNotificationListener(INotificationBooleanCallback iNotificationBooleanCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationMainAidl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iNotificationBooleanCallback);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.watch.notification.INotificationMainAidl
            public void setAlarm() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationMainAidl.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.watch.notification.INotificationMainAidl
            public void syncWearOSSwitchesStatusToStub() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationMainAidl.DESCRIPTOR);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.watch.notification.INotificationMainAidl
            public void toggleWearOSNotificationListener(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(INotificationMainAidl.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, INotificationMainAidl.DESCRIPTOR);
        }

        public static INotificationMainAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(INotificationMainAidl.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof INotificationMainAidl)) ? new Proxy(iBinder) : (INotificationMainAidl) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(INotificationMainAidl.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(INotificationMainAidl.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    setAlarm();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    cancelAlarm();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    toggleWearOSNotificationListener(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    getWearOSNotificationListenerStatus(INotificationBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    requestWearOSNotificationListener(INotificationBooleanCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    syncWearOSSwitchesStatusToStub();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void cancelAlarm() throws RemoteException;

    void getWearOSNotificationListenerStatus(INotificationBooleanCallback iNotificationBooleanCallback) throws RemoteException;

    void requestWearOSNotificationListener(INotificationBooleanCallback iNotificationBooleanCallback) throws RemoteException;

    void setAlarm() throws RemoteException;

    void syncWearOSSwitchesStatusToStub() throws RemoteException;

    void toggleWearOSNotificationListener(boolean z) throws RemoteException;
}
