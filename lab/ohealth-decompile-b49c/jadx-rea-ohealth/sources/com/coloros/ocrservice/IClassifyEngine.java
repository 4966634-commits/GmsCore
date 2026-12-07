package com.coloros.ocrservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.coloros.ocrservice.IClassifyObserver;
import com.oplus.ocrservice.ClassifyLabel;

/* loaded from: classes9.dex */
public interface IClassifyEngine extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IClassifyEngine";

    public static class Default implements IClassifyEngine {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public void classifyImage(Bitmap bitmap, IClassifyObserver iClassifyObserver) {
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public ClassifyLabel[] classifyImageBlocking(Bitmap bitmap) {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public void classifyImagePath(String str, IClassifyObserver iClassifyObserver) {
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public ClassifyLabel[] classifyImagePathBlocking(String str) {
            return null;
        }

        @Override // com.coloros.ocrservice.IClassifyEngine
        public String getVersion() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IClassifyEngine {
        static final int TRANSACTION_classifyImage = 1;
        static final int TRANSACTION_classifyImageBlocking = 2;
        static final int TRANSACTION_classifyImagePath = 3;
        static final int TRANSACTION_classifyImagePathBlocking = 4;
        static final int TRANSACTION_getVersion = 5;

        public static class Proxy implements IClassifyEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public void classifyImage(Bitmap bitmap, IClassifyObserver iClassifyObserver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongInterface(iClassifyObserver);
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

            @Override // com.coloros.ocrservice.IClassifyEngine
            public ClassifyLabel[] classifyImageBlocking(Bitmap bitmap) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    ClassifyLabel[] classifyLabelArr = (ClassifyLabel[]) parcelObtain2.createTypedArray(ClassifyLabel.CREATOR);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return classifyLabelArr;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public void classifyImagePath(String str, IClassifyObserver iClassifyObserver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iClassifyObserver);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public ClassifyLabel[] classifyImagePathBlocking(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (ClassifyLabel[]) parcelObtain2.createTypedArray(ClassifyLabel.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IClassifyEngine.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IClassifyEngine
            public String getVersion() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClassifyEngine.DESCRIPTOR);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IClassifyEngine.DESCRIPTOR);
        }

        public static IClassifyEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IClassifyEngine.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IClassifyEngine)) ? new Proxy(iBinder) : (IClassifyEngine) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IClassifyEngine.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IClassifyEngine.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                classifyImage((Bitmap) (parcel.readInt() != 0 ? Bitmap.CREATOR.createFromParcel(parcel) : null), IClassifyObserver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i == 2) {
                ClassifyLabel[] classifyLabelArrClassifyImageBlocking = classifyImageBlocking((Bitmap) (parcel.readInt() != 0 ? Bitmap.CREATOR.createFromParcel(parcel) : null));
                parcel2.writeNoException();
                parcel2.writeTypedArray(classifyLabelArrClassifyImageBlocking, 1);
            } else if (i == 3) {
                classifyImagePath(parcel.readString(), IClassifyObserver.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
            } else if (i == 4) {
                ClassifyLabel[] classifyLabelArrClassifyImagePathBlocking = classifyImagePathBlocking(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedArray(classifyLabelArrClassifyImagePathBlocking, 1);
            } else {
                if (i != 5) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                String version = getVersion();
                parcel2.writeNoException();
                parcel2.writeString(version);
            }
            return true;
        }
    }

    void classifyImage(Bitmap bitmap, IClassifyObserver iClassifyObserver);

    ClassifyLabel[] classifyImageBlocking(Bitmap bitmap);

    void classifyImagePath(String str, IClassifyObserver iClassifyObserver);

    ClassifyLabel[] classifyImagePathBlocking(String str);

    String getVersion();
}
