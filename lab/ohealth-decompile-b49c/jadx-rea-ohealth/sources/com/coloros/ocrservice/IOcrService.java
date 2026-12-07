package com.coloros.ocrservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.coloros.ocrservice.IClassifyEngine;
import com.coloros.ocrservice.IDetEngine;
import com.coloros.ocrservice.IOcrEngine;
import com.coloros.ocrservice.IPaddleEngine;
import java.util.List;

/* loaded from: classes9.dex */
public interface IOcrService extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.ocrservice.IOcrService";

    public static class Default implements IOcrService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrService
        public IClassifyEngine generateClassifyEngine(String str) {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrService
        public IDetEngine generateDetEnginge(String str) {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrService
        public IOcrEngine generateOcrEngine(String str) {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrService
        public IPaddleEngine generatePaddleEngine(String str) {
            return null;
        }

        @Override // com.coloros.ocrservice.IOcrService
        public List<String> getEngines() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IOcrService {
        static final int TRANSACTION_generateClassifyEngine = 3;
        static final int TRANSACTION_generateDetEnginge = 5;
        static final int TRANSACTION_generateOcrEngine = 1;
        static final int TRANSACTION_generatePaddleEngine = 4;
        static final int TRANSACTION_getEngines = 2;

        public static class Proxy implements IOcrService {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.coloros.ocrservice.IOcrService
            public IClassifyEngine generateClassifyEngine(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IClassifyEngine.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrService
            public IDetEngine generateDetEnginge(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IDetEngine.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrService
            public IOcrEngine generateOcrEngine(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IOcrEngine.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrService
            public IPaddleEngine generatePaddleEngine(String str) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrService.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return IPaddleEngine.Stub.asInterface(parcelObtain2.readStrongBinder());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.ocrservice.IOcrService
            public List<String> getEngines() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IOcrService.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createStringArrayList();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IOcrService.DESCRIPTOR;
            }
        }

        public Stub() {
            attachInterface(this, IOcrService.DESCRIPTOR);
        }

        public static IOcrService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IOcrService.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IOcrService)) ? new Proxy(iBinder) : (IOcrService) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOcrService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IOcrService.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                IOcrEngine iOcrEngineGenerateOcrEngine = generateOcrEngine(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongInterface(iOcrEngineGenerateOcrEngine);
            } else if (i == 2) {
                List<String> engines = getEngines();
                parcel2.writeNoException();
                parcel2.writeStringList(engines);
            } else if (i == 3) {
                IClassifyEngine iClassifyEngineGenerateClassifyEngine = generateClassifyEngine(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongInterface(iClassifyEngineGenerateClassifyEngine);
            } else if (i == 4) {
                IPaddleEngine iPaddleEngineGeneratePaddleEngine = generatePaddleEngine(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongInterface(iPaddleEngineGeneratePaddleEngine);
            } else {
                if (i != 5) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                IDetEngine iDetEngineGenerateDetEnginge = generateDetEnginge(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongInterface(iDetEngineGenerateDetEnginge);
            }
            return true;
        }
    }

    IClassifyEngine generateClassifyEngine(String str);

    IDetEngine generateDetEnginge(String str);

    IOcrEngine generateOcrEngine(String str);

    IPaddleEngine generatePaddleEngine(String str);

    List<String> getEngines();
}
