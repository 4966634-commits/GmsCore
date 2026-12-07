package com.coloros.ocrservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.ocrservice.OcrResult;

/* loaded from: classes9.dex */
public interface IOcrObserver extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IOcrObserver";

    public static class Default implements IOcrObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrObserver
        public void onError(int i, String str) {
        }

        @Override // com.coloros.ocrservice.IOcrObserver
        public void onResult(OcrResult ocrResult) {
        }
    }

    public static abstract class Stub extends Binder implements IOcrObserver {
        static final int TRANSACTION_onError = 1;
        static final int TRANSACTION_onResult = 2;

        public static class Proxy implements IOcrObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOcrObserver.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IOcrObserver
            public void onError(int i, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrObserver.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrObserver
            public void onResult(OcrResult ocrResult) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrObserver.DESCRIPTOR);
                    if (ocrResult != null) {
                        parcelObtain.writeInt(1);
                        ocrResult.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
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
            attachInterface(this, IOcrObserver.DESCRIPTOR);
        }

        public static IOcrObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOcrObserver.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOcrObserver)) ? new Proxy(iBinder) : (IOcrObserver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOcrObserver.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IOcrObserver.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onError(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onResult(parcel.readInt() != 0 ? OcrResult.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void onError(int i, String str);

    void onResult(OcrResult ocrResult);
}
