package com.coloros.ocrservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.coloros.ocrservice.IPaddleObserver;
import com.oplus.ocrservice.PaddleResult;

/* loaded from: classes9.dex */
public interface IPaddleEngine extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IPaddleEngine";

    public static class Default implements IPaddleEngine {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IPaddleEngine
        public void predictImage(Bitmap bitmap, IPaddleObserver iPaddleObserver) {
        }

        @Override // com.coloros.ocrservice.IPaddleEngine
        public PaddleResult predictImageBlocking(Bitmap bitmap) {
            return null;
        }

        @Override // com.coloros.ocrservice.IPaddleEngine
        public void predictImagePath(String str, IPaddleObserver iPaddleObserver) {
        }

        @Override // com.coloros.ocrservice.IPaddleEngine
        public PaddleResult predictImagePathBlocking(String str) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPaddleEngine {
        static final int TRANSACTION_predictImage = 1;
        static final int TRANSACTION_predictImageBlocking = 2;
        static final int TRANSACTION_predictImagePath = 3;
        static final int TRANSACTION_predictImagePathBlocking = 4;

        public static class Proxy implements IPaddleEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPaddleEngine.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IPaddleEngine
            public void predictImage(Bitmap bitmap, IPaddleObserver iPaddleObserver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPaddleEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongInterface(iPaddleObserver);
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

            @Override // com.coloros.ocrservice.IPaddleEngine
            public PaddleResult predictImageBlocking(Bitmap bitmap) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPaddleEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    PaddleResult paddleResultCreateFromParcel = parcelObtain2.readInt() != 0 ? PaddleResult.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return paddleResultCreateFromParcel;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.coloros.ocrservice.IPaddleEngine
            public void predictImagePath(String str, IPaddleObserver iPaddleObserver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPaddleEngine.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iPaddleObserver);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IPaddleEngine
            public PaddleResult predictImagePathBlocking(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IPaddleEngine.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    PaddleResult paddleResultCreateFromParcel = parcelObtain2.readInt() != 0 ? PaddleResult.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return paddleResultCreateFromParcel;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, IPaddleEngine.DESCRIPTOR);
        }

        public static IPaddleEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IPaddleEngine.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IPaddleEngine)) ? new Proxy(iBinder) : (IPaddleEngine) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IPaddleEngine.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IPaddleEngine.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                predictImage((Bitmap) (parcel.readInt() != 0 ? Bitmap.CREATOR.createFromParcel(parcel) : null), IPaddleObserver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i == 2) {
                PaddleResult paddleResultPredictImageBlocking = predictImageBlocking((Bitmap) (parcel.readInt() != 0 ? Bitmap.CREATOR.createFromParcel(parcel) : null));
                parcel2.writeNoException();
                if (paddleResultPredictImageBlocking != null) {
                    parcel2.writeInt(1);
                    paddleResultPredictImageBlocking.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
            } else if (i == 3) {
                predictImagePath(parcel.readString(), IPaddleObserver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else {
                if (i != 4) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                PaddleResult paddleResultPredictImagePathBlocking = predictImagePathBlocking(parcel.readString());
                parcel2.writeNoException();
                if (paddleResultPredictImagePathBlocking != null) {
                    parcel2.writeInt(1);
                    paddleResultPredictImagePathBlocking.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
            }
            return true;
        }
    }

    void predictImage(Bitmap bitmap, IPaddleObserver iPaddleObserver);

    PaddleResult predictImageBlocking(Bitmap bitmap);

    void predictImagePath(String str, IPaddleObserver iPaddleObserver);

    PaddleResult predictImagePathBlocking(String str);
}
