package com.heytap.remote;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.heytap.remote.step.bean.ExtendStepData;

/* loaded from: classes8.dex */
public interface ISportStepInterface extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.remote.ISportStepInterface";

    public static class Default implements ISportStepInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.remote.ISportStepInterface
        public int getCurrentTimeSportStep() throws RemoteException {
            return 0;
        }

        @Override // com.heytap.remote.ISportStepInterface
        public ExtendStepData getExtendStepData() throws RemoteException {
            return null;
        }

        @Override // com.heytap.remote.ISportStepInterface
        public int getSportStep() throws RemoteException {
            return 0;
        }

        @Override // com.heytap.remote.ISportStepInterface
        public String getTodaySportStepArray() throws RemoteException {
            return null;
        }

        @Override // com.heytap.remote.ISportStepInterface
        public void pauseSport(int i) throws RemoteException {
        }

        @Override // com.heytap.remote.ISportStepInterface
        public void recoverSport(int i) throws RemoteException {
        }

        @Override // com.heytap.remote.ISportStepInterface
        public void startSport(int i) throws RemoteException {
        }

        @Override // com.heytap.remote.ISportStepInterface
        public void stopSport(int i) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ISportStepInterface {
        static final int TRANSACTION_getCurrentTimeSportStep = 1;
        static final int TRANSACTION_getExtendStepData = 8;
        static final int TRANSACTION_getSportStep = 2;
        static final int TRANSACTION_getTodaySportStepArray = 3;
        static final int TRANSACTION_pauseSport = 5;
        static final int TRANSACTION_recoverSport = 6;
        static final int TRANSACTION_startSport = 4;
        static final int TRANSACTION_stopSport = 7;

        public static class Proxy implements ISportStepInterface {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.remote.ISportStepInterface
            public int getCurrentTimeSportStep() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportStepInterface.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.remote.ISportStepInterface
            public ExtendStepData getExtendStepData() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportStepInterface.DESCRIPTOR);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ExtendStepData) a.c(parcelObtain2, ExtendStepData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ISportStepInterface.DESCRIPTOR;
            }

            @Override // com.heytap.remote.ISportStepInterface
            public int getSportStep() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportStepInterface.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.remote.ISportStepInterface
            public String getTodaySportStepArray() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportStepInterface.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.remote.ISportStepInterface
            public void pauseSport(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportStepInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.remote.ISportStepInterface
            public void recoverSport(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportStepInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.remote.ISportStepInterface
            public void startSport(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportStepInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.remote.ISportStepInterface
            public void stopSport(int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ISportStepInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ISportStepInterface.DESCRIPTOR);
        }

        public static ISportStepInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ISportStepInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ISportStepInterface)) ? new Proxy(iBinder) : (ISportStepInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ISportStepInterface.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ISportStepInterface.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    int currentTimeSportStep = getCurrentTimeSportStep();
                    parcel2.writeNoException();
                    parcel2.writeInt(currentTimeSportStep);
                    return true;
                case 2:
                    int sportStep = getSportStep();
                    parcel2.writeNoException();
                    parcel2.writeInt(sportStep);
                    return true;
                case 3:
                    String todaySportStepArray = getTodaySportStepArray();
                    parcel2.writeNoException();
                    parcel2.writeString(todaySportStepArray);
                    return true;
                case 4:
                    startSport(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    pauseSport(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    recoverSport(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 7:
                    stopSport(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 8:
                    ExtendStepData extendStepData = getExtendStepData();
                    parcel2.writeNoException();
                    a.d(parcel2, extendStepData, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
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

    int getCurrentTimeSportStep() throws RemoteException;

    ExtendStepData getExtendStepData() throws RemoteException;

    int getSportStep() throws RemoteException;

    String getTodaySportStepArray() throws RemoteException;

    void pauseSport(int i) throws RemoteException;

    void recoverSport(int i) throws RemoteException;

    void startSport(int i) throws RemoteException;

    void stopSport(int i) throws RemoteException;
}
