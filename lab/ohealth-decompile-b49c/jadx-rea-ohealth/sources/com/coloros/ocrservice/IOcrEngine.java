package com.coloros.ocrservice;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.coloros.ocrservice.IOcrObserver;

/* loaded from: classes9.dex */
public interface IOcrEngine extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IOcrEngine";

    public static class Default implements IOcrEngine {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public int getOcrVersionCode() {
            return 0;
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public void ocr(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver) {
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public void ocrPathWithPriority(String str, int i, boolean z, IOcrObserver iOcrObserver) {
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public String ocrPathZiyanOffline(String str, int i) {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public void ocrWithPath(String str, int i, boolean z, IOcrObserver iOcrObserver) {
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public void ocrWithPriority(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver) {
        }

        @Override // com.coloros.ocrservice.IOcrEngine
        public String ocrZiyanOffline(Bitmap bitmap, int i) {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IOcrEngine {
        static final int TRANSACTION_getOcrVersionCode = 3;
        static final int TRANSACTION_ocr = 1;
        static final int TRANSACTION_ocrPathWithPriority = 5;
        static final int TRANSACTION_ocrPathZiyanOffline = 7;
        static final int TRANSACTION_ocrWithPath = 2;
        static final int TRANSACTION_ocrWithPriority = 4;
        static final int TRANSACTION_ocrZiyanOffline = 6;

        public static class Proxy implements IOcrEngine {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOcrEngine.DESCRIPTOR;
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public int getOcrVersionCode() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public void ocr(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongInterface(iOcrObserver);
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

            @Override // com.coloros.ocrservice.IOcrEngine
            public void ocrPathWithPriority(String str, int i, boolean z, IOcrObserver iOcrObserver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongInterface(iOcrObserver);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public String ocrPathZiyanOffline(String str, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public void ocrWithPath(String str, int i, boolean z, IOcrObserver iOcrObserver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongInterface(iOcrObserver);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public void ocrWithPriority(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongInterface(iOcrObserver);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.coloros.ocrservice.IOcrEngine
            public String ocrZiyanOffline(Bitmap bitmap, int i) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrEngine.DESCRIPTOR);
                    if (bitmap != null) {
                        parcelObtain.writeInt(1);
                        bitmap.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }

        public Stub() {
            attachInterface(this, IOcrEngine.DESCRIPTOR);
        }

        public static IOcrEngine asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOcrEngine.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOcrEngine)) ? new Proxy(iBinder) : (IOcrEngine) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOcrEngine.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IOcrEngine.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    ocr((Bitmap) (parcel.readInt() != 0 ? Bitmap.CREATOR.createFromParcel(parcel) : null), parcel.readInt(), parcel.readInt() != 0, IOcrObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    ocrWithPath(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, IOcrObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 3:
                    int ocrVersionCode = getOcrVersionCode();
                    parcel2.writeNoException();
                    parcel2.writeInt(ocrVersionCode);
                    return true;
                case 4:
                    ocrWithPriority((Bitmap) (parcel.readInt() != 0 ? Bitmap.CREATOR.createFromParcel(parcel) : null), parcel.readInt(), parcel.readInt() != 0, IOcrObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    ocrPathWithPriority(parcel.readString(), parcel.readInt(), parcel.readInt() != 0, IOcrObserver.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    String strOcrZiyanOffline = ocrZiyanOffline((Bitmap) (parcel.readInt() != 0 ? Bitmap.CREATOR.createFromParcel(parcel) : null), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strOcrZiyanOffline);
                    return true;
                case 7:
                    String strOcrPathZiyanOffline = ocrPathZiyanOffline(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeString(strOcrPathZiyanOffline);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    int getOcrVersionCode();

    void ocr(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver);

    void ocrPathWithPriority(String str, int i, boolean z, IOcrObserver iOcrObserver);

    String ocrPathZiyanOffline(String str, int i);

    void ocrWithPath(String str, int i, boolean z, IOcrObserver iOcrObserver);

    void ocrWithPriority(Bitmap bitmap, int i, boolean z, IOcrObserver iOcrObserver);

    String ocrZiyanOffline(Bitmap bitmap, int i);
}
