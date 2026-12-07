package com.heytap.health.devicemanager.connect;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.heytap.health.devicemanager.connect.ITryConnectListener;
import com.heytap.health.devicemanager.deviceinfo.IDeviceStateListener;
import com.heytap.health.devicemanager.deviceinfo.IOobeStatusListener;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.processor.bean.VirtualAccountData;
import java.util.List;

/* loaded from: classes10.dex */
public interface ITryConnectAidl extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.health.devicemanager.connect.ITryConnectAidl";

    public static class Default implements ITryConnectAidl {
        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void addBondDevice(String str, ITryConnectListener iTryConnectListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void addDeviceInfoListenter(IDeviceStateListener iDeviceStateListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void addOobeStatusListener(IOobeStatusListener iOobeStatusListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void addPairMonitor(IBinder iBinder, String str, String str2) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void clearAndDisconnect() throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void clearTryConnectList() throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void deleteBondDevice(String str, ITryConnectListener iTryConnectListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void disableTryConnect(boolean z, ITryConnectListener iTryConnectListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void disconnectConnectingNode(String str) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public List<UserDeviceInfo> getBindDeviceInfos() throws RemoteException {
            return null;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public String getPreviousConnectMac() throws RemoteException {
            return null;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public VirtualAccountData getVirtualAccountData(String str) throws RemoteException {
            return null;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public boolean hasConnectingNode() throws RemoteException {
            return false;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public boolean isDeviceConnected(String str) throws RemoteException {
            return false;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public boolean isGetFromCloud() throws RemoteException {
            return false;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public boolean isInDeviceList(String str) throws RemoteException {
            return false;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void oobeFinish(boolean z) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void putVirtualAccountData(String str, VirtualAccountData virtualAccountData) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void queryDeviceListFromCloud() throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void removeDeviceInfoListenter(IDeviceStateListener iDeviceStateListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void removeOobeStatusListener(IOobeStatusListener iOobeStatusListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void removePairMonitor(IBinder iBinder, String str, String str2) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public boolean requestDeviceBattery(String str) throws RemoteException {
            return false;
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void setInterceptDevice(String str, boolean z) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void setPreviousConnectMac(String str, ITryConnectListener iTryConnectListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void tryConnectBTAuto() throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void updateBindDeviceConnectState(String str, int i) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void updateBindDeviceInfos(List<UserDeviceInfo> list, ITryConnectListener iTryConnectListener) throws RemoteException {
        }

        @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
        public void updateDeviceList(List<String> list) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements ITryConnectAidl {
        static final int TRANSACTION_addBondDevice = 8;
        static final int TRANSACTION_addDeviceInfoListenter = 19;
        static final int TRANSACTION_addOobeStatusListener = 24;
        static final int TRANSACTION_addPairMonitor = 28;
        static final int TRANSACTION_clearAndDisconnect = 12;
        static final int TRANSACTION_clearTryConnectList = 9;
        static final int TRANSACTION_deleteBondDevice = 7;
        static final int TRANSACTION_disableTryConnect = 15;
        static final int TRANSACTION_disconnectConnectingNode = 13;
        static final int TRANSACTION_getBindDeviceInfos = 18;
        static final int TRANSACTION_getPreviousConnectMac = 6;
        static final int TRANSACTION_getVirtualAccountData = 22;
        static final int TRANSACTION_hasConnectingNode = 14;
        static final int TRANSACTION_isDeviceConnected = 21;
        static final int TRANSACTION_isGetFromCloud = 10;
        static final int TRANSACTION_isInDeviceList = 11;
        static final int TRANSACTION_oobeFinish = 26;
        static final int TRANSACTION_putVirtualAccountData = 23;
        static final int TRANSACTION_queryDeviceListFromCloud = 2;
        static final int TRANSACTION_removeDeviceInfoListenter = 20;
        static final int TRANSACTION_removeOobeStatusListener = 25;
        static final int TRANSACTION_removePairMonitor = 29;
        static final int TRANSACTION_requestDeviceBattery = 27;
        static final int TRANSACTION_setInterceptDevice = 4;
        static final int TRANSACTION_setPreviousConnectMac = 5;
        static final int TRANSACTION_tryConnectBTAuto = 1;
        static final int TRANSACTION_updateBindDeviceConnectState = 16;
        static final int TRANSACTION_updateBindDeviceInfos = 17;
        static final int TRANSACTION_updateDeviceList = 3;

        public static class Proxy implements ITryConnectAidl {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void addBondDevice(String str, ITryConnectListener iTryConnectListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iTryConnectListener);
                    this.mRemote.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void addDeviceInfoListenter(IDeviceStateListener iDeviceStateListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iDeviceStateListener);
                    this.mRemote.transact(19, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void addOobeStatusListener(IOobeStatusListener iOobeStatusListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOobeStatusListener);
                    this.mRemote.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void addPairMonitor(IBinder iBinder, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(28, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void clearAndDisconnect() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    this.mRemote.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void clearTryConnectList() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    this.mRemote.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void deleteBondDevice(String str, ITryConnectListener iTryConnectListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iTryConnectListener);
                    this.mRemote.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void disableTryConnect(boolean z, ITryConnectListener iTryConnectListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeStrongInterface(iTryConnectListener);
                    this.mRemote.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void disconnectConnectingNode(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public List<UserDeviceInfo> getBindDeviceInfos() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    this.mRemote.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.createTypedArrayList(UserDeviceInfo.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return ITryConnectAidl.DESCRIPTOR;
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public String getPreviousConnectMac() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    this.mRemote.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public VirtualAccountData getVirtualAccountData(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(22, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return (VirtualAccountData) a.d(parcelObtain2, VirtualAccountData.CREATOR);
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public boolean hasConnectingNode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    this.mRemote.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public boolean isDeviceConnected(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public boolean isGetFromCloud() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    this.mRemote.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public boolean isInDeviceList(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void oobeFinish(boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(26, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void putVirtualAccountData(String str, VirtualAccountData virtualAccountData) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    a.f(parcelObtain, virtualAccountData, 0);
                    this.mRemote.transact(23, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void queryDeviceListFromCloud() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void removeDeviceInfoListenter(IDeviceStateListener iDeviceStateListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iDeviceStateListener);
                    this.mRemote.transact(20, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void removeOobeStatusListener(IOobeStatusListener iOobeStatusListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeStrongInterface(iOobeStatusListener);
                    this.mRemote.transact(25, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void removePairMonitor(IBinder iBinder, String str, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    this.mRemote.transact(29, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public boolean requestDeviceBattery(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    this.mRemote.transact(27, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void setInterceptDevice(String str, boolean z) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    this.mRemote.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void setPreviousConnectMac(String str, ITryConnectListener iTryConnectListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongInterface(iTryConnectListener);
                    this.mRemote.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void tryConnectBTAuto() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void updateBindDeviceConnectState(String str, int i) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    this.mRemote.transact(16, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void updateBindDeviceInfos(List<UserDeviceInfo> list, ITryConnectListener iTryConnectListener) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    a.e(parcelObtain, list, 0);
                    parcelObtain.writeStrongInterface(iTryConnectListener);
                    this.mRemote.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.health.devicemanager.connect.ITryConnectAidl
            public void updateDeviceList(List<String> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(ITryConnectAidl.DESCRIPTOR);
                    parcelObtain.writeStringList(list);
                    this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, ITryConnectAidl.DESCRIPTOR);
        }

        public static ITryConnectAidl asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(ITryConnectAidl.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ITryConnectAidl)) ? new Proxy(iBinder) : (ITryConnectAidl) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ITryConnectAidl.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ITryConnectAidl.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    tryConnectBTAuto();
                    parcel2.writeNoException();
                    return true;
                case 2:
                    queryDeviceListFromCloud();
                    parcel2.writeNoException();
                    return true;
                case 3:
                    updateDeviceList(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    return true;
                case 4:
                    setInterceptDevice(parcel.readString(), parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    setPreviousConnectMac(parcel.readString(), ITryConnectListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 6:
                    String previousConnectMac = getPreviousConnectMac();
                    parcel2.writeNoException();
                    parcel2.writeString(previousConnectMac);
                    return true;
                case 7:
                    deleteBondDevice(parcel.readString(), ITryConnectListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 8:
                    addBondDevice(parcel.readString(), ITryConnectListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    clearTryConnectList();
                    parcel2.writeNoException();
                    return true;
                case 10:
                    boolean zIsGetFromCloud = isGetFromCloud();
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsGetFromCloud ? 1 : 0);
                    return true;
                case 11:
                    boolean zIsInDeviceList = isInDeviceList(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsInDeviceList ? 1 : 0);
                    return true;
                case 12:
                    clearAndDisconnect();
                    parcel2.writeNoException();
                    return true;
                case 13:
                    disconnectConnectingNode(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 14:
                    boolean zHasConnectingNode = hasConnectingNode();
                    parcel2.writeNoException();
                    parcel2.writeInt(zHasConnectingNode ? 1 : 0);
                    return true;
                case 15:
                    disableTryConnect(parcel.readInt() != 0, ITryConnectListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    updateBindDeviceConnectState(parcel.readString(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 17:
                    updateBindDeviceInfos(parcel.createTypedArrayList(UserDeviceInfo.CREATOR), ITryConnectListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 18:
                    List<UserDeviceInfo> bindDeviceInfos = getBindDeviceInfos();
                    parcel2.writeNoException();
                    a.e(parcel2, bindDeviceInfos, 1);
                    return true;
                case 19:
                    addDeviceInfoListenter(IDeviceStateListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 20:
                    removeDeviceInfoListenter(IDeviceStateListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    boolean zIsDeviceConnected = isDeviceConnected(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsDeviceConnected ? 1 : 0);
                    return true;
                case 22:
                    VirtualAccountData virtualAccountData = getVirtualAccountData(parcel.readString());
                    parcel2.writeNoException();
                    a.f(parcel2, virtualAccountData, 1);
                    return true;
                case 23:
                    putVirtualAccountData(parcel.readString(), (VirtualAccountData) a.d(parcel, VirtualAccountData.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 24:
                    addOobeStatusListener(IOobeStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    removeOobeStatusListener(IOobeStatusListener.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    oobeFinish(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    boolean zRequestDeviceBattery = requestDeviceBattery(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zRequestDeviceBattery ? 1 : 0);
                    return true;
                case 28:
                    addPairMonitor(parcel.readStrongBinder(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 29:
                    removePairMonitor(parcel.readStrongBinder(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    public static class a {
        public static <T> T d(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static <T extends Parcelable> void e(Parcel parcel, List<T> list, int i) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                f(parcel, list.get(i2), i);
            }
        }

        public static <T extends Parcelable> void f(Parcel parcel, T t, int i) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
            }
        }
    }

    void addBondDevice(String str, ITryConnectListener iTryConnectListener) throws RemoteException;

    void addDeviceInfoListenter(IDeviceStateListener iDeviceStateListener) throws RemoteException;

    void addOobeStatusListener(IOobeStatusListener iOobeStatusListener) throws RemoteException;

    void addPairMonitor(IBinder iBinder, String str, String str2) throws RemoteException;

    void clearAndDisconnect() throws RemoteException;

    void clearTryConnectList() throws RemoteException;

    void deleteBondDevice(String str, ITryConnectListener iTryConnectListener) throws RemoteException;

    void disableTryConnect(boolean z, ITryConnectListener iTryConnectListener) throws RemoteException;

    void disconnectConnectingNode(String str) throws RemoteException;

    List<UserDeviceInfo> getBindDeviceInfos() throws RemoteException;

    String getPreviousConnectMac() throws RemoteException;

    VirtualAccountData getVirtualAccountData(String str) throws RemoteException;

    boolean hasConnectingNode() throws RemoteException;

    boolean isDeviceConnected(String str) throws RemoteException;

    boolean isGetFromCloud() throws RemoteException;

    boolean isInDeviceList(String str) throws RemoteException;

    void oobeFinish(boolean z) throws RemoteException;

    void putVirtualAccountData(String str, VirtualAccountData virtualAccountData) throws RemoteException;

    void queryDeviceListFromCloud() throws RemoteException;

    void removeDeviceInfoListenter(IDeviceStateListener iDeviceStateListener) throws RemoteException;

    void removeOobeStatusListener(IOobeStatusListener iOobeStatusListener) throws RemoteException;

    void removePairMonitor(IBinder iBinder, String str, String str2) throws RemoteException;

    boolean requestDeviceBattery(String str) throws RemoteException;

    void setInterceptDevice(String str, boolean z) throws RemoteException;

    void setPreviousConnectMac(String str, ITryConnectListener iTryConnectListener) throws RemoteException;

    void tryConnectBTAuto() throws RemoteException;

    void updateBindDeviceConnectState(String str, int i) throws RemoteException;

    void updateBindDeviceInfos(List<UserDeviceInfo> list, ITryConnectListener iTryConnectListener) throws RemoteException;

    void updateDeviceList(List<String> list) throws RemoteException;
}
