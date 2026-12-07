package com.oplus.gallery.openapi.sticker;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes7.dex */
public interface IExtGalleryStickerOpenService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService";

    public static class Default implements IExtGalleryStickerOpenService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
        public int getApiVersion() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
        public List<String> getSupportedCapabilities() throws RemoteException {
            return null;
        }

        @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
        public ExtStickerCategoryResult queryStickerCategories(ExtStickerQueryRequest extStickerQueryRequest) throws RemoteException {
            return null;
        }

        @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
        public ExtStickerListResult queryStickerList(ExtStickerQueryRequest extStickerQueryRequest) throws RemoteException {
            return null;
        }

        @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
        public int refreshStickerCache() throws RemoteException {
            return 0;
        }
    }

    public static abstract class Stub extends Binder implements IExtGalleryStickerOpenService {
        static final int TRANSACTION_getApiVersion = 1;
        static final int TRANSACTION_getSupportedCapabilities = 2;
        static final int TRANSACTION_queryStickerCategories = 3;
        static final int TRANSACTION_queryStickerList = 4;
        static final int TRANSACTION_refreshStickerCache = 5;

        public static class Proxy implements IExtGalleryStickerOpenService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
            public int getApiVersion() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStickerOpenService.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IExtGalleryStickerOpenService.DESCRIPTOR;
            }

            @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
            public List<String> getSupportedCapabilities() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStickerOpenService.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
            public ExtStickerCategoryResult queryStickerCategories(ExtStickerQueryRequest extStickerQueryRequest) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStickerOpenService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, extStickerQueryRequest, 0);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ExtStickerCategoryResult) _Parcel.readTypedObject(parcelObtain2, ExtStickerCategoryResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
            public ExtStickerListResult queryStickerList(ExtStickerQueryRequest extStickerQueryRequest) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStickerOpenService.DESCRIPTOR);
                    _Parcel.writeTypedObject(parcelObtain, extStickerQueryRequest, 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ExtStickerListResult) _Parcel.readTypedObject(parcelObtain2, ExtStickerListResult.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService
            public int refreshStickerCache() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IExtGalleryStickerOpenService.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IExtGalleryStickerOpenService.DESCRIPTOR);
        }

        public static IExtGalleryStickerOpenService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IExtGalleryStickerOpenService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IExtGalleryStickerOpenService)) ? new Proxy(iBinder) : (IExtGalleryStickerOpenService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IExtGalleryStickerOpenService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IExtGalleryStickerOpenService.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                int apiVersion = getApiVersion();
                parcel2.writeNoException();
                parcel2.writeInt(apiVersion);
            } else if (i == 2) {
                List<String> supportedCapabilities = getSupportedCapabilities();
                parcel2.writeNoException();
                parcel2.writeStringList(supportedCapabilities);
            } else if (i == 3) {
                ExtStickerCategoryResult extStickerCategoryResultQueryStickerCategories = queryStickerCategories((ExtStickerQueryRequest) _Parcel.readTypedObject(parcel, ExtStickerQueryRequest.CREATOR));
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, extStickerCategoryResultQueryStickerCategories, 1);
            } else if (i == 4) {
                ExtStickerListResult extStickerListResultQueryStickerList = queryStickerList((ExtStickerQueryRequest) _Parcel.readTypedObject(parcel, ExtStickerQueryRequest.CREATOR));
                parcel2.writeNoException();
                _Parcel.writeTypedObject(parcel2, extStickerListResultQueryStickerList, 1);
            } else {
                if (i != 5) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                int iRefreshStickerCache = refreshStickerCache();
                parcel2.writeNoException();
                parcel2.writeInt(iRefreshStickerCache);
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

    int getApiVersion() throws RemoteException;

    List<String> getSupportedCapabilities() throws RemoteException;

    ExtStickerCategoryResult queryStickerCategories(ExtStickerQueryRequest extStickerQueryRequest) throws RemoteException;

    ExtStickerListResult queryStickerList(ExtStickerQueryRequest extStickerQueryRequest) throws RemoteException;

    int refreshStickerCache() throws RemoteException;
}
