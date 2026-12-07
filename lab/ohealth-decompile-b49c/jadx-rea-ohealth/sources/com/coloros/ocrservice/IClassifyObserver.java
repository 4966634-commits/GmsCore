package com.coloros.ocrservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.ocrservice.ClassifyLabel;

/* loaded from: classes9.dex */
public interface IClassifyObserver extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IClassifyObserver";

    public static class Default implements IClassifyObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyObserver
        public void onError(int i, String str) {
        }

        @Override // com.coloros.ocrservice.IClassifyObserver
        public void onResult(ClassifyLabel[] classifyLabelArr) {
        }
    }

    public static abstract class Stub extends Binder implements IClassifyObserver {
        static final int TRANSACTION_onError = 1;
        static final int TRANSACTION_onResult = 2;

        public static class Proxy implements IClassifyObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IClassifyObserver.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IClassifyObserver
            public void onError(int i, String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClassifyObserver.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IClassifyObserver
            public void onResult(ClassifyLabel[] classifyLabelArr) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClassifyObserver.DESCRIPTOR);
                    parcelObtain.writeTypedArray(classifyLabelArr, 0);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IClassifyObserver.DESCRIPTOR);
        }

        public static IClassifyObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IClassifyObserver.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IClassifyObserver)) ? new Proxy(iBinder) : (IClassifyObserver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IClassifyObserver.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IClassifyObserver.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onError(parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
            } else {
                if (i != 2) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                onResult((ClassifyLabel[]) parcel.createTypedArray(ClassifyLabel.CREATOR));
                parcel2.writeNoException();
            }
            return true;
        }
    }

    void onError(int i, String str);

    void onResult(ClassifyLabel[] classifyLabelArr);
}
