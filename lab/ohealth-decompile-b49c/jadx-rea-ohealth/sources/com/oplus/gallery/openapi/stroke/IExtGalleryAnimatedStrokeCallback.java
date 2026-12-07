package com.oplus.gallery.openapi.stroke;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* loaded from: classes7.dex */
public interface IExtGalleryAnimatedStrokeCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback";

    public static class Default implements IExtGalleryAnimatedStrokeCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
        public void onAccepted(String str) throws RemoteException {
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
        public void onCancelled(String str) throws RemoteException {
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
        public void onCompleted(ExtAnimatedStrokeResult extAnimatedStrokeResult) throws RemoteException {
        }

        @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
        public void onFailed(int i, String str) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IExtGalleryAnimatedStrokeCallback {
        static final int TRANSACTION_onAccepted = 1;
        static final int TRANSACTION_onCancelled = 4;
        static final int TRANSACTION_onCompleted = 2;
        static final int TRANSACTION_onFailed = 3;

        public static class Proxy implements IExtGalleryAnimatedStrokeCallback {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IExtGalleryAnimatedStrokeCallback.DESCRIPTOR;
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
            public void onAccepted(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryAnimatedStrokeCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
            public void onCancelled(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryAnimatedStrokeCallback.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
            public void onCompleted(ExtAnimatedStrokeResult extAnimatedStrokeResult) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryAnimatedStrokeCallback.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, extAnimatedStrokeResult, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryAnimatedStrokeCallback
            public void onFailed(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryAnimatedStrokeCallback.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IExtGalleryAnimatedStrokeCallback.DESCRIPTOR);
        }

        public static IExtGalleryAnimatedStrokeCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IExtGalleryAnimatedStrokeCallback.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IExtGalleryAnimatedStrokeCallback)) ? new Proxy(iBinder) : (IExtGalleryAnimatedStrokeCallback) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IExtGalleryAnimatedStrokeCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IExtGalleryAnimatedStrokeCallback.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onAccepted(parcel.readString());
                parcel2.writeNoException();
            } else if (i == 2) {
                onCompleted((ExtAnimatedStrokeResult) _Parcel.readTypedObject(parcel, ExtAnimatedStrokeResult.CREATOR));
                parcel2.writeNoException();
            } else if (i == 3) {
                onFailed(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onCancelled(parcel.readString());
                parcel2.writeNoException();
            }
            return true;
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

    void onAccepted(String str) throws RemoteException;

    void onCancelled(String str) throws RemoteException;

    void onCompleted(ExtAnimatedStrokeResult extAnimatedStrokeResult) throws RemoteException;

    void onFailed(int i, String str) throws RemoteException;
}
