package com.oppo.servicesdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oppo.servicesdk.ICommonCallBack;

/* loaded from: classes12.dex */
public interface ICommonService extends IInterface {

    public static class Default implements ICommonService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oppo.servicesdk.ICommonService
        public String execute(WeatherRequest weatherRequest) throws RemoteException {
            return null;
        }

        @Override // com.oppo.servicesdk.ICommonService
        public void register(String str, ICommonCallBack iCommonCallBack) throws RemoteException {
        }

        @Override // com.oppo.servicesdk.ICommonService
        public void unregister(ICommonCallBack iCommonCallBack) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ICommonService {
        private static final String DESCRIPTOR = "com.oppo.servicesdk.ICommonService";
        static final int TRANSACTION_execute = 1;
        static final int TRANSACTION_register = 2;
        static final int TRANSACTION_unregister = 3;

        public static class Proxy implements ICommonService {
            public static ICommonService sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oppo.servicesdk.ICommonService
            public String execute(WeatherRequest weatherRequest) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    if (weatherRequest != null) {
                        parcelObtain.writeInt(1);
                        weatherRequest.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = Stub.getDefaultImpl().execute(weatherRequest);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // com.oppo.servicesdk.ICommonService
            public void register(String str, ICommonCallBack iCommonCallBack) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iCommonCallBack != null ? iCommonCallBack.asBinder() : null);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().register(str, iCommonCallBack);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.oppo.servicesdk.ICommonService
            public void unregister(ICommonCallBack iCommonCallBack) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iCommonCallBack != null ? iCommonCallBack.asBinder() : null);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregister(iCommonCallBack);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static ICommonService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ICommonService)) ? new Proxy(iBinder) : (ICommonService) iInterfaceQueryLocalInterface;
        }

        public static ICommonService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(ICommonService iCommonService) {
            if (Proxy.sDefaultImpl != null || iCommonService == null) {
                return false;
            }
            Proxy.sDefaultImpl = iCommonService;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(DESCRIPTOR);
                String strExecute = execute(parcel.readInt() != 0 ? WeatherRequest.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeString(strExecute);
                return true;
            }
            if (i == 2) {
                parcel.enforceInterface(DESCRIPTOR);
                register(parcel.readString(), ICommonCallBack.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i != 3) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(DESCRIPTOR);
                return true;
            }
            parcel.enforceInterface(DESCRIPTOR);
            unregister(ICommonCallBack.Stub.asInterface(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }
    }

    String execute(WeatherRequest weatherRequest) throws RemoteException;

    void register(String str, ICommonCallBack iCommonCallBack) throws RemoteException;

    void unregister(ICommonCallBack iCommonCallBack) throws RemoteException;
}
