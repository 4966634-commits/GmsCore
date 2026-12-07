package com.coloros.alarmclock;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.coloros.platformalarmclock.PlatformClockInfo;

/* loaded from: classes9.dex */
public interface IClockUpdateAidlInterface extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.alarmclock.IClockUpdateAidlInterface";

    public static class Default implements IClockUpdateAidlInterface {
        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public void alarmClockRing(PlatformClockInfo platformClockInfo) {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public void dismissClock(long j) {
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public String getChannelName() {
            return null;
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public boolean getListenerIsNull() {
            return false;
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public boolean isBindAlarmClock() {
            return false;
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public void onDataChanged(int i, int i2, long j) {
        }

        @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
        public void snoozeClock(long j) {
        }
    }

    public static abstract class Stub extends Binder implements IClockUpdateAidlInterface {
        public static final int TRANSACTION_alarmClockRing = 3;
        public static final int TRANSACTION_dismissClock = 1;
        public static final int TRANSACTION_getChannelName = 5;
        public static final int TRANSACTION_getListenerIsNull = 6;
        public static final int TRANSACTION_isBindAlarmClock = 4;
        public static final int TRANSACTION_onDataChanged = 7;
        public static final int TRANSACTION_snoozeClock = 2;

        public static class Proxy implements IClockUpdateAidlInterface {
            public static IClockUpdateAidlInterface sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
            public void alarmClockRing(PlatformClockInfo platformClockInfo) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockUpdateAidlInterface.DESCRIPTOR);
                    if (platformClockInfo != null) {
                        parcelObtain.writeInt(1);
                        platformClockInfo.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().alarmClockRing(platformClockInfo);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
            public void dismissClock(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockUpdateAidlInterface.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().dismissClock(j);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
            public String getChannelName() {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockUpdateAidlInterface.DESCRIPTOR);
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = Stub.getDefaultImpl().getChannelName();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IClockUpdateAidlInterface.DESCRIPTOR;
            }

            @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
            public boolean getListenerIsNull() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockUpdateAidlInterface.DESCRIPTOR);
                    if (!this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().getListenerIsNull();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
            public boolean isBindAlarmClock() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockUpdateAidlInterface.DESCRIPTOR);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isBindAlarmClock();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
            public void onDataChanged(int i, int i2, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockUpdateAidlInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeLong(j);
                    if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().onDataChanged(i, i2, j);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockUpdateAidlInterface
            public void snoozeClock(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockUpdateAidlInterface.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().snoozeClock(j);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IClockUpdateAidlInterface.DESCRIPTOR);
        }

        public static IClockUpdateAidlInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IClockUpdateAidlInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IClockUpdateAidlInterface)) ? new Proxy(iBinder) : (IClockUpdateAidlInterface) iInterfaceQueryLocalInterface;
        }

        public static IClockUpdateAidlInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IClockUpdateAidlInterface iClockUpdateAidlInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iClockUpdateAidlInterface == null) {
                return false;
            }
            Proxy.sDefaultImpl = iClockUpdateAidlInterface;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(IClockUpdateAidlInterface.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(IClockUpdateAidlInterface.DESCRIPTOR);
                    dismissClock(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(IClockUpdateAidlInterface.DESCRIPTOR);
                    snoozeClock(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(IClockUpdateAidlInterface.DESCRIPTOR);
                    alarmClockRing(parcel.readInt() != 0 ? PlatformClockInfo.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface(IClockUpdateAidlInterface.DESCRIPTOR);
                    boolean zIsBindAlarmClock = isBindAlarmClock();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsBindAlarmClock ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(IClockUpdateAidlInterface.DESCRIPTOR);
                    String channelName = getChannelName();
                    parcel2.writeNoException();
                    parcel2.writeString(channelName);
                    return true;
                case 6:
                    parcel.enforceInterface(IClockUpdateAidlInterface.DESCRIPTOR);
                    boolean listenerIsNull = getListenerIsNull();
                    parcel2.writeNoException();
                    parcel2.writeInt(listenerIsNull ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(IClockUpdateAidlInterface.DESCRIPTOR);
                    onDataChanged(parcel.readInt(), parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void alarmClockRing(PlatformClockInfo platformClockInfo);

    void dismissClock(long j);

    String getChannelName();

    boolean getListenerIsNull();

    boolean isBindAlarmClock();

    void onDataChanged(int i, int i2, long j);

    void snoozeClock(long j);
}
