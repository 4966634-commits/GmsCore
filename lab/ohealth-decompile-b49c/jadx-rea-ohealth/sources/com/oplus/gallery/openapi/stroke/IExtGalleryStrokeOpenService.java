package com.oplus.gallery.openapi.stroke;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback;
import java.util.List;

/* loaded from: classes7.dex */
public interface IExtGalleryStrokeOpenService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService";

    public static class Default implements IExtGalleryStrokeOpenService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
        public ExtStrokeCancelResult cancelAnimatedStrokeTask(String str) throws RemoteException {
            return null;
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
        public ExtStrokeCancelResult cancelStrokeTask(String str) throws RemoteException {
            return null;
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
        public int getApiVersion() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
        public List<String> getSupportedCapabilities() throws RemoteException {
            return null;
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
        public int[] getSupportedStrokeStyles() throws RemoteException {
            return null;
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
        public ExtAnimatedStrokeAcceptResult startAnimatedStrokeTask(ExtAnimatedStrokeRequest extAnimatedStrokeRequest, IExtGalleryAnimatedStrokeCallback iExtGalleryAnimatedStrokeCallback) throws RemoteException {
            return null;
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
        public ExtStrokeAcceptResult startStaticStrokeTask(ExtStaticStrokeRequest extStaticStrokeRequest, IExtGalleryStrokeCallback iExtGalleryStrokeCallback) throws RemoteException {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IExtGalleryStrokeOpenService {
        static final int TRANSACTION_cancelAnimatedStrokeTask = 7;
        static final int TRANSACTION_cancelStrokeTask = 5;
        static final int TRANSACTION_getApiVersion = 1;
        static final int TRANSACTION_getSupportedCapabilities = 2;
        static final int TRANSACTION_getSupportedStrokeStyles = 3;
        static final int TRANSACTION_startAnimatedStrokeTask = 6;
        static final int TRANSACTION_startStaticStrokeTask = 4;

        public static class Proxy implements IExtGalleryStrokeOpenService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
            public ExtStrokeCancelResult cancelAnimatedStrokeTask(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStrokeOpenService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ExtStrokeCancelResult) _Parcel.readTypedObject(parcelObtain2, ExtStrokeCancelResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
            public ExtStrokeCancelResult cancelStrokeTask(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStrokeOpenService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ExtStrokeCancelResult) _Parcel.readTypedObject(parcelObtain2, ExtStrokeCancelResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
            public int getApiVersion() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStrokeOpenService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IExtGalleryStrokeOpenService.DESCRIPTOR;
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
            public List<String> getSupportedCapabilities() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStrokeOpenService.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
            public int[] getSupportedStrokeStyles() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStrokeOpenService.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createIntArray();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
            public ExtAnimatedStrokeAcceptResult startAnimatedStrokeTask(ExtAnimatedStrokeRequest extAnimatedStrokeRequest, IExtGalleryAnimatedStrokeCallback iExtGalleryAnimatedStrokeCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStrokeOpenService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, extAnimatedStrokeRequest, 0);
                    parcelObtain.writeStrongInterface(iExtGalleryAnimatedStrokeCallback);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ExtAnimatedStrokeAcceptResult) _Parcel.readTypedObject(parcelObtain2, ExtAnimatedStrokeAcceptResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService
            public ExtStrokeAcceptResult startStaticStrokeTask(ExtStaticStrokeRequest extStaticStrokeRequest, IExtGalleryStrokeCallback iExtGalleryStrokeCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStrokeOpenService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, extStaticStrokeRequest, 0);
                    parcelObtain.writeStrongInterface(iExtGalleryStrokeCallback);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ExtStrokeAcceptResult) _Parcel.readTypedObject(parcelObtain2, ExtStrokeAcceptResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IExtGalleryStrokeOpenService.DESCRIPTOR);
        }

        public static IExtGalleryStrokeOpenService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IExtGalleryStrokeOpenService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IExtGalleryStrokeOpenService)) ? new Proxy(iBinder) : (IExtGalleryStrokeOpenService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IExtGalleryStrokeOpenService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IExtGalleryStrokeOpenService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    int apiVersion = getApiVersion();
                    parcel2.writeNoException();
                    parcel2.writeInt(apiVersion);
                    return true;
                case 2:
                    List<String> supportedCapabilities = getSupportedCapabilities();
                    parcel2.writeNoException();
                    parcel2.writeStringList(supportedCapabilities);
                    return true;
                case 3:
                    int[] supportedStrokeStyles = getSupportedStrokeStyles();
                    parcel2.writeNoException();
                    parcel2.writeIntArray(supportedStrokeStyles);
                    return true;
                case 4:
                    ExtStrokeAcceptResult extStrokeAcceptResultStartStaticStrokeTask = startStaticStrokeTask((ExtStaticStrokeRequest) _Parcel.readTypedObject(parcel, ExtStaticStrokeRequest.CREATOR), IExtGalleryStrokeCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, extStrokeAcceptResultStartStaticStrokeTask, 1);
                    return true;
                case 5:
                    ExtStrokeCancelResult extStrokeCancelResultCancelStrokeTask = cancelStrokeTask(parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, extStrokeCancelResultCancelStrokeTask, 1);
                    return true;
                case 6:
                    ExtAnimatedStrokeAcceptResult extAnimatedStrokeAcceptResultStartAnimatedStrokeTask = startAnimatedStrokeTask((ExtAnimatedStrokeRequest) _Parcel.readTypedObject(parcel, ExtAnimatedStrokeRequest.CREATOR), IExtGalleryAnimatedStrokeCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, extAnimatedStrokeAcceptResultStartAnimatedStrokeTask, 1);
                    return true;
                case 7:
                    ExtStrokeCancelResult extStrokeCancelResultCancelAnimatedStrokeTask = cancelAnimatedStrokeTask(parcel.readString());
                    parcel2.writeNoException();
                    _Parcel.writeTypedObject(parcel2, extStrokeCancelResultCancelAnimatedStrokeTask, 1);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T> T readTypedObject(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedObject(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    ExtStrokeCancelResult cancelAnimatedStrokeTask(String str) throws RemoteException;

    ExtStrokeCancelResult cancelStrokeTask(String str) throws RemoteException;

    int getApiVersion() throws RemoteException;

    List<String> getSupportedCapabilities() throws RemoteException;

    int[] getSupportedStrokeStyles() throws RemoteException;

    ExtAnimatedStrokeAcceptResult startAnimatedStrokeTask(ExtAnimatedStrokeRequest extAnimatedStrokeRequest, IExtGalleryAnimatedStrokeCallback iExtGalleryAnimatedStrokeCallback) throws RemoteException;

    ExtStrokeAcceptResult startStaticStrokeTask(ExtStaticStrokeRequest extStaticStrokeRequest, IExtGalleryStrokeCallback iExtGalleryStrokeCallback) throws RemoteException;
}
