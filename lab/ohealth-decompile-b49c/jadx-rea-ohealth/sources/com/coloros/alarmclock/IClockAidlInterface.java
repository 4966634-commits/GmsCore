package com.coloros.alarmclock;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.coloros.alarmclock.IClockUpdateAidlInterface;
import com.coloros.platformalarmclock.PlatformClockInfo;

/* loaded from: classes9.dex */
public interface IClockAidlInterface extends IInterface {
    public static final String DESCRIPTOR = "com.coloros.alarmclock.IClockAidlInterface";

    public static class Default implements IClockAidlInterface {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.coloros.alarmclock.IClockAidlInterface
        public void bindAlarmClock() {
        }

        @Override // com.coloros.alarmclock.IClockAidlInterface
        public boolean dismissClock(long j) {
            return false;
        }

        @Override // com.coloros.alarmclock.IClockAidlInterface
        public PlatformClockInfo getCurrentAlarm() {
            return null;
        }

        @Override // com.coloros.alarmclock.IClockAidlInterface
        public void notifyDataChange(int i, long j) {
        }

        @Override // com.coloros.alarmclock.IClockAidlInterface
        public void reWakeUpCurrentAlarmRing() {
        }

        @Override // com.coloros.alarmclock.IClockAidlInterface
        public boolean registerListener(IClockUpdateAidlInterface iClockUpdateAidlInterface) {
            return false;
        }

        @Override // com.coloros.alarmclock.IClockAidlInterface
        public boolean snoozeClock(long j) {
            return false;
        }

        @Override // com.coloros.alarmclock.IClockAidlInterface
        public void unbindAlarmClock() {
        }
    }

    public static abstract class Stub extends Binder implements IClockAidlInterface {
        public static final int TRANSACTION_bindAlarmClock = 1;
        public static final int TRANSACTION_dismissClock = 2;
        public static final int TRANSACTION_getCurrentAlarm = 7;
        public static final int TRANSACTION_notifyDataChange = 8;
        public static final int TRANSACTION_reWakeUpCurrentAlarmRing = 6;
        public static final int TRANSACTION_registerListener = 4;
        public static final int TRANSACTION_snoozeClock = 3;
        public static final int TRANSACTION_unbindAlarmClock = 5;

        public static class Proxy implements IClockAidlInterface {
            public static IClockAidlInterface sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.coloros.alarmclock.IClockAidlInterface
            public void bindAlarmClock() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockAidlInterface.DESCRIPTOR);
                    if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().bindAlarmClock();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockAidlInterface
            public boolean dismissClock(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockAidlInterface.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().dismissClock(j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockAidlInterface
            public PlatformClockInfo getCurrentAlarm() {
                PlatformClockInfo platformClockInfoCreateFromParcel;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockAidlInterface.DESCRIPTOR);
                    if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        platformClockInfoCreateFromParcel = parcelObtain2.readInt() != 0 ? PlatformClockInfo.CREATOR.createFromParcel(parcelObtain2) : null;
                    } else {
                        platformClockInfoCreateFromParcel = Stub.getDefaultImpl().getCurrentAlarm();
                    }
                    return platformClockInfoCreateFromParcel;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IClockAidlInterface.DESCRIPTOR;
            }

            @Override // com.coloros.alarmclock.IClockAidlInterface
            public void notifyDataChange(int i, long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockAidlInterface.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    if (this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().notifyDataChange(i, j);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockAidlInterface
            public void reWakeUpCurrentAlarmRing() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockAidlInterface.DESCRIPTOR);
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().reWakeUpCurrentAlarmRing();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockAidlInterface
            public boolean registerListener(IClockUpdateAidlInterface iClockUpdateAidlInterface) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockAidlInterface.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iClockUpdateAidlInterface != null ? iClockUpdateAidlInterface.asBinder() : null);
                    if (!this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        boolean zRegisterListener = Stub.getDefaultImpl().registerListener(iClockUpdateAidlInterface);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return zRegisterListener;
                    }
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.coloros.alarmclock.IClockAidlInterface
            public boolean snoozeClock(long j) {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockAidlInterface.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (!this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().snoozeClock(j);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.coloros.alarmclock.IClockAidlInterface
            public void unbindAlarmClock() {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IClockAidlInterface.DESCRIPTOR);
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unbindAlarmClock();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IClockAidlInterface.DESCRIPTOR);
        }

        public static IClockAidlInterface asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IClockAidlInterface.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IClockAidlInterface)) ? new Proxy(iBinder) : (IClockAidlInterface) iInterfaceQueryLocalInterface;
        }

        public static IClockAidlInterface getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IClockAidlInterface iClockAidlInterface) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iClockAidlInterface == null) {
                return false;
            }
            Proxy.sDefaultImpl = iClockAidlInterface;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1598968902) {
                parcel2.writeString(IClockAidlInterface.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(IClockAidlInterface.DESCRIPTOR);
                    bindAlarmClock();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface(IClockAidlInterface.DESCRIPTOR);
                    boolean zDismissClock = dismissClock(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zDismissClock ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface(IClockAidlInterface.DESCRIPTOR);
                    boolean zSnoozeClock = snoozeClock(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(zSnoozeClock ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(IClockAidlInterface.DESCRIPTOR);
                    boolean zRegisterListener = registerListener(IClockUpdateAidlInterface.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(zRegisterListener ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface(IClockAidlInterface.DESCRIPTOR);
                    unbindAlarmClock();
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface(IClockAidlInterface.DESCRIPTOR);
                    reWakeUpCurrentAlarmRing();
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface(IClockAidlInterface.DESCRIPTOR);
                    PlatformClockInfo currentAlarm = getCurrentAlarm();
                    parcel2.writeNoException();
                    if (currentAlarm != null) {
                        parcel2.writeInt(1);
                        currentAlarm.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 8:
                    parcel.enforceInterface(IClockAidlInterface.DESCRIPTOR);
                    notifyDataChange(parcel.readInt(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void bindAlarmClock();

    boolean dismissClock(long j);

    PlatformClockInfo getCurrentAlarm();

    void notifyDataChange(int i, long j);

    void reWakeUpCurrentAlarmRing();

    boolean registerListener(IClockUpdateAidlInterface iClockUpdateAidlInterface);

    boolean snoozeClock(long j);

    void unbindAlarmClock();
}
