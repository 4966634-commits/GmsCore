package com.coloros.ocrservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.ocrservice.PaddleResult;

/* loaded from: classes9.dex */
public interface IPaddleObserver extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IPaddleObserver";

    public static class Default implements IPaddleObserver {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IPaddleObserver
        public void onResult(PaddleResult paddleResult) {
        }
    }

    public static abstract class Stub extends Binder implements IPaddleObserver {
        static final int TRANSACTION_onResult = 1;

        public static class Proxy implements IPaddleObserver {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPaddleObserver.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IPaddleObserver
            public void onResult(PaddleResult paddleResult) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPaddleObserver.DESCRIPTOR);
                    if (paddleResult != null) {
                        parcelObtain.writeInt(1);
                        paddleResult.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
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
            attachInterface(this, IPaddleObserver.DESCRIPTOR);
        }

        public static IPaddleObserver asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPaddleObserver.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPaddleObserver)) ? new Proxy(iBinder) : (IPaddleObserver) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPaddleObserver.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IPaddleObserver.DESCRIPTOR);
                return true;
            }
            if (i != 1) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            onResult(parcel.readInt() != 0 ? PaddleResult.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }
    }

    void onResult(PaddleResult paddleResult);
}
