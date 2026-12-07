package com.heytap.accessory.api;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.heytap.accessory.api.IDeathCallback;
import com.heytap.accessory.api.IMsgExpCallback;
import com.heytap.accessory.api.IPeerAgentAuthCallback;
import com.heytap.accessory.api.IPeerAgentCallback;
import com.heytap.accessory.api.IServiceChannelCallback;
import com.heytap.accessory.api.IServiceConnectionCallback;
import com.heytap.accessory.api.IServiceConnectionIndicationCallback;
import com.heytap.accessory.bean.PeerAgent;

/* loaded from: classes3.dex */
public interface IFrameworkManager extends IInterface {
    public static final String DESCRIPTOR = "com.heytap.accessory.api.IFrameworkManager";

    public static class Default implements IFrameworkManager {
        @Override // com.heytap.accessory.api.IFrameworkManager
        public Bundle acceptServiceConnection(long j, String str, PeerAgent peerAgent, long j2, IServiceConnectionCallback iServiceConnectionCallback, IServiceChannelCallback iServiceChannelCallback) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int authenticatePeerAgent(long j, String str, PeerAgent peerAgent, IPeerAgentAuthCallback iPeerAgentAuthCallback, long j2) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public void cleanupAgent(long j, String str) throws RemoteException {
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public void cleanupChannelCache(long j, String str, long j2) throws RemoteException {
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int closeServiceConnection(long j, String str) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int findPeerAgents(long j, long j2, String str, IPeerAgentCallback iPeerAgentCallback) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public Bundle getAgentDetails(long j, String str) throws RemoteException {
            return null;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public String getAgentId(long j, String str, String str2) throws RemoteException {
            return null;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public ResultReceiver getClientCallback(long j) throws RemoteException {
            return null;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public Bundle getLocalAgentId(long j, String str) throws RemoteException {
            return null;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int getVersion() throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int handleAuthentication(int i) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public boolean handleAuthenticationWithPermission(int i, String str) throws RemoteException {
            return false;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public boolean isSocketConnected(long j, String str) throws RemoteException {
            return false;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public Bundle makeFrameworkConnection(int i, String str, IDeathCallback iDeathCallback, int i2, IServiceConnectionIndicationCallback iServiceConnectionIndicationCallback) throws RemoteException {
            return null;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public void registerComponent(long j, byte[] bArr) throws RemoteException {
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public void registerMexCallback(long j, String str, IMsgExpCallback iMsgExpCallback) throws RemoteException {
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int rejectServiceConnection(long j, String str, PeerAgent peerAgent, long j2) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int requestServiceConnection(long j, String str, PeerAgent peerAgent, IServiceConnectionCallback iServiceConnectionCallback, IServiceChannelCallback iServiceChannelCallback) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int send(long j, String str, long j2, byte[] bArr, boolean z, int i, int i2, int i3) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int sendMessage(long j, String str, String str2, long j2, byte[] bArr, boolean z, int i, int i2) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public void sendMessageDeliveryStatus(long j, long j2, int i, int i2) throws RemoteException {
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public void sendMessageDeliveryStatusV2(long j, long j2, String str, int i, int i2) throws RemoteException {
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int sendV2(long j, String str, long j2, String str2, long j3, byte[] bArr, boolean z, int i, int i2, int i3, boolean z2) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public int tearFrameworkConnection(long j) throws RemoteException {
            return 0;
        }

        @Override // com.heytap.accessory.api.IFrameworkManager
        public void unregisterMexCallback(long j, String str) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IFrameworkManager {
        static final int TRANSACTION_acceptServiceConnection = 7;
        static final int TRANSACTION_authenticatePeerAgent = 5;
        static final int TRANSACTION_cleanupAgent = 18;
        static final int TRANSACTION_cleanupChannelCache = 26;
        static final int TRANSACTION_closeServiceConnection = 9;
        static final int TRANSACTION_findPeerAgents = 4;
        static final int TRANSACTION_getAgentDetails = 10;
        static final int TRANSACTION_getAgentId = 19;
        static final int TRANSACTION_getClientCallback = 13;
        static final int TRANSACTION_getLocalAgentId = 3;
        static final int TRANSACTION_getVersion = 21;
        static final int TRANSACTION_handleAuthentication = 22;
        static final int TRANSACTION_handleAuthenticationWithPermission = 23;
        static final int TRANSACTION_isSocketConnected = 12;
        static final int TRANSACTION_makeFrameworkConnection = 1;
        static final int TRANSACTION_registerComponent = 2;
        static final int TRANSACTION_registerMexCallback = 14;
        static final int TRANSACTION_rejectServiceConnection = 8;
        static final int TRANSACTION_requestServiceConnection = 6;
        static final int TRANSACTION_send = 20;
        static final int TRANSACTION_sendMessage = 16;
        static final int TRANSACTION_sendMessageDeliveryStatus = 17;
        static final int TRANSACTION_sendMessageDeliveryStatusV2 = 25;
        static final int TRANSACTION_sendV2 = 24;
        static final int TRANSACTION_tearFrameworkConnection = 11;
        static final int TRANSACTION_unregisterMexCallback = 15;

        public static class Proxy implements IFrameworkManager {
            public static IFrameworkManager sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public Bundle acceptServiceConnection(long j, String str, PeerAgent peerAgent, long j2, IServiceConnectionCallback iServiceConnectionCallback, IServiceChannelCallback iServiceChannelCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (peerAgent != null) {
                        parcelObtain.writeInt(1);
                        peerAgent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeStrongBinder(iServiceConnectionCallback != null ? iServiceConnectionCallback.asBinder() : null);
                    parcelObtain.writeStrongBinder(iServiceChannelCallback != null ? iServiceChannelCallback.asBinder() : null);
                    if (!this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Bundle bundleAcceptServiceConnection = Stub.getDefaultImpl().acceptServiceConnection(j, str, peerAgent, j2, iServiceConnectionCallback, iServiceChannelCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return bundleAcceptServiceConnection;
                    }
                    parcelObtain2.readException();
                    Bundle bundle = parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return bundle;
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

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int authenticatePeerAgent(long j, String str, PeerAgent peerAgent, IPeerAgentAuthCallback iPeerAgentAuthCallback, long j2) throws RemoteException {
                int iAuthenticatePeerAgent;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (peerAgent != null) {
                        parcelObtain.writeInt(1);
                        peerAgent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iPeerAgentAuthCallback != null ? iPeerAgentAuthCallback.asBinder() : null);
                    parcelObtain.writeLong(j2);
                    if (this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iAuthenticatePeerAgent = parcelObtain2.readInt();
                    } else {
                        iAuthenticatePeerAgent = Stub.getDefaultImpl().authenticatePeerAgent(j, str, peerAgent, iPeerAgentAuthCallback, j2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iAuthenticatePeerAgent;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public void cleanupAgent(long j, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(18, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cleanupAgent(j, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public void cleanupChannelCache(long j, String str, long j2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j2);
                    if (this.mRemote.transact(26, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().cleanupChannelCache(j, str, j2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int closeServiceConnection(long j, String str) throws RemoteException {
                int iCloseServiceConnection;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iCloseServiceConnection = parcelObtain2.readInt();
                    } else {
                        iCloseServiceConnection = Stub.getDefaultImpl().closeServiceConnection(j, str);
                    }
                    return iCloseServiceConnection;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int findPeerAgents(long j, long j2, String str, IPeerAgentCallback iPeerAgentCallback) throws RemoteException {
                int iFindPeerAgents;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iPeerAgentCallback != null ? iPeerAgentCallback.asBinder() : null);
                    if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iFindPeerAgents = parcelObtain2.readInt();
                    } else {
                        iFindPeerAgents = Stub.getDefaultImpl().findPeerAgents(j, j2, str, iPeerAgentCallback);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iFindPeerAgents;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public Bundle getAgentDetails(long j, String str) throws RemoteException {
                Bundle agentDetails;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        agentDetails = parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                    } else {
                        agentDetails = Stub.getDefaultImpl().getAgentDetails(j, str);
                    }
                    return agentDetails;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public String getAgentId(long j, String str, String str2) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (this.mRemote.transact(19, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = Stub.getDefaultImpl().getAgentId(j, str, str2);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public ResultReceiver getClientCallback(long j) throws RemoteException {
                ResultReceiver clientCallback;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        clientCallback = parcelObtain2.readInt() != 0 ? (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain2) : null;
                    } else {
                        clientCallback = Stub.getDefaultImpl().getClientCallback(j);
                    }
                    return clientCallback;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IFrameworkManager.DESCRIPTOR;
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public Bundle getLocalAgentId(long j, String str) throws RemoteException {
                Bundle localAgentId;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        localAgentId = parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                    } else {
                        localAgentId = Stub.getDefaultImpl().getLocalAgentId(j, str);
                    }
                    return localAgentId;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int getVersion() throws RemoteException {
                int version;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    if (this.mRemote.transact(21, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        version = parcelObtain2.readInt();
                    } else {
                        version = Stub.getDefaultImpl().getVersion();
                    }
                    return version;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int handleAuthentication(int i) throws RemoteException {
                int iHandleAuthentication;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    if (this.mRemote.transact(22, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iHandleAuthentication = parcelObtain2.readInt();
                    } else {
                        iHandleAuthentication = Stub.getDefaultImpl().handleAuthentication(i);
                    }
                    return iHandleAuthentication;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public boolean handleAuthenticationWithPermission(int i, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(23, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().handleAuthenticationWithPermission(i, str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public boolean isSocketConnected(long j, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (!this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().isSocketConnected(j, str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public Bundle makeFrameworkConnection(int i, String str, IDeathCallback iDeathCallback, int i2, IServiceConnectionIndicationCallback iServiceConnectionIndicationCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iDeathCallback != null ? iDeathCallback.asBinder() : null);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeStrongBinder(iServiceConnectionIndicationCallback != null ? iServiceConnectionIndicationCallback.asBinder() : null);
                    if (!this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) && Stub.getDefaultImpl() != null) {
                        Bundle bundleMakeFrameworkConnection = Stub.getDefaultImpl().makeFrameworkConnection(i, str, iDeathCallback, i2, iServiceConnectionIndicationCallback);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return bundleMakeFrameworkConnection;
                    }
                    parcelObtain2.readException();
                    Bundle bundle = parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return bundle;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public void registerComponent(long j, byte[] bArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeByteArray(bArr);
                    if (this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerComponent(j, bArr);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public void registerMexCallback(long j, String str, IMsgExpCallback iMsgExpCallback) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStrongBinder(iMsgExpCallback != null ? iMsgExpCallback.asBinder() : null);
                    if (this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().registerMexCallback(j, str, iMsgExpCallback);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int rejectServiceConnection(long j, String str, PeerAgent peerAgent, long j2) throws RemoteException {
                int iRejectServiceConnection;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (peerAgent != null) {
                        parcelObtain.writeInt(1);
                        peerAgent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeLong(j2);
                    if (this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iRejectServiceConnection = parcelObtain2.readInt();
                    } else {
                        iRejectServiceConnection = Stub.getDefaultImpl().rejectServiceConnection(j, str, peerAgent, j2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iRejectServiceConnection;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int requestServiceConnection(long j, String str, PeerAgent peerAgent, IServiceConnectionCallback iServiceConnectionCallback, IServiceChannelCallback iServiceChannelCallback) throws RemoteException {
                int iRequestServiceConnection;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (peerAgent != null) {
                        parcelObtain.writeInt(1);
                        peerAgent.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStrongBinder(iServiceConnectionCallback != null ? iServiceConnectionCallback.asBinder() : null);
                    parcelObtain.writeStrongBinder(iServiceChannelCallback != null ? iServiceChannelCallback.asBinder() : null);
                    if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iRequestServiceConnection = parcelObtain2.readInt();
                    } else {
                        iRequestServiceConnection = Stub.getDefaultImpl().requestServiceConnection(j, str, peerAgent, iServiceConnectionCallback, iServiceChannelCallback);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iRequestServiceConnection;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int send(long j, String str, long j2, byte[] bArr, boolean z, int i, int i2, int i3) throws RemoteException {
                int iSend;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    if (this.mRemote.transact(20, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iSend = parcelObtain2.readInt();
                    } else {
                        iSend = Stub.getDefaultImpl().send(j, str, j2, bArr, z, i, i2, i3);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iSend;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int sendMessage(long j, String str, String str2, long j2, byte[] bArr, boolean z, int i, int i2) throws RemoteException {
                int iSendMessage;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (this.mRemote.transact(16, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iSendMessage = parcelObtain2.readInt();
                    } else {
                        iSendMessage = Stub.getDefaultImpl().sendMessage(j, str, str2, j2, bArr, z, i, i2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return iSendMessage;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public void sendMessageDeliveryStatus(long j, long j2, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (this.mRemote.transact(17, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendMessageDeliveryStatus(j, j2, i, i2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public void sendMessageDeliveryStatusV2(long j, long j2, String str, int i, int i2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    if (this.mRemote.transact(25, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().sendMessageDeliveryStatusV2(j, j2, str, i, i2);
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int sendV2(long j, String str, long j2, String str2, long j3, byte[] bArr, boolean z, int i, int i2, int i3, boolean z2) throws RemoteException {
                int iSendV2;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeLong(j3);
                    parcelObtain.writeByteArray(bArr);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(i2);
                    parcelObtain.writeInt(i3);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    if (this.mRemote.transact(24, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iSendV2 = parcelObtain2.readInt();
                    } else {
                        iSendV2 = Stub.getDefaultImpl().sendV2(j, str, j2, str2, j3, bArr, z, i, i2, i3, z2);
                    }
                    return iSendV2;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public int tearFrameworkConnection(long j) throws RemoteException {
                int iTearFrameworkConnection;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    if (this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                        iTearFrameworkConnection = parcelObtain2.readInt();
                    } else {
                        iTearFrameworkConnection = Stub.getDefaultImpl().tearFrameworkConnection(j);
                    }
                    return iTearFrameworkConnection;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.heytap.accessory.api.IFrameworkManager
            public void unregisterMexCallback(long j, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(IFrameworkManager.DESCRIPTOR);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str);
                    if (this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) || Stub.getDefaultImpl() == null) {
                        parcelObtain2.readException();
                    } else {
                        Stub.getDefaultImpl().unregisterMexCallback(j, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IFrameworkManager.DESCRIPTOR);
        }

        public static IFrameworkManager asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IFrameworkManager.DESCRIPTOR);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IFrameworkManager)) ? new Proxy(iBinder) : (IFrameworkManager) iInterfaceQueryLocalInterface;
        }

        public static IFrameworkManager getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(IFrameworkManager iFrameworkManager) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (iFrameworkManager == null) {
                return false;
            }
            Proxy.sDefaultImpl = iFrameworkManager;
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            Object[] objArr;
            boolean z;
            if (i == 1598968902) {
                parcel2.writeString(IFrameworkManager.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    Bundle bundleMakeFrameworkConnection = makeFrameworkConnection(parcel.readInt(), parcel.readString(), IDeathCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readInt(), IServiceConnectionIndicationCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (bundleMakeFrameworkConnection != null) {
                        parcel2.writeInt(1);
                        bundleMakeFrameworkConnection.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    registerComponent(parcel.readLong(), parcel.createByteArray());
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    Bundle localAgentId = getLocalAgentId(parcel.readLong(), parcel.readString());
                    parcel2.writeNoException();
                    if (localAgentId != null) {
                        parcel2.writeInt(1);
                        localAgentId.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 4:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    int iFindPeerAgents = findPeerAgents(parcel.readLong(), parcel.readLong(), parcel.readString(), IPeerAgentCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iFindPeerAgents);
                    return true;
                case 5:
                    PeerAgent peerAgentCreateFromParcel = null;
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    long j = parcel.readLong();
                    String string = parcel.readString();
                    if (parcel.readInt() != 0) {
                        peerAgentCreateFromParcel = PeerAgent.CREATOR.createFromParcel(parcel);
                    }
                    int iAuthenticatePeerAgent = authenticatePeerAgent(j, string, peerAgentCreateFromParcel, IPeerAgentAuthCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(iAuthenticatePeerAgent);
                    return true;
                case 6:
                    PeerAgent peerAgentCreateFromParcel2 = null;
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    long j2 = parcel.readLong();
                    String string2 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        peerAgentCreateFromParcel2 = PeerAgent.CREATOR.createFromParcel(parcel);
                    }
                    int iRequestServiceConnection = requestServiceConnection(j2, string2, peerAgentCreateFromParcel2, IServiceConnectionCallback.Stub.asInterface(parcel.readStrongBinder()), IServiceChannelCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(iRequestServiceConnection);
                    return true;
                case 7:
                    PeerAgent peerAgentCreateFromParcel3 = null;
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    long j3 = parcel.readLong();
                    String string3 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        peerAgentCreateFromParcel3 = PeerAgent.CREATOR.createFromParcel(parcel);
                    }
                    Bundle bundleAcceptServiceConnection = acceptServiceConnection(j3, string3, peerAgentCreateFromParcel3, parcel.readLong(), IServiceConnectionCallback.Stub.asInterface(parcel.readStrongBinder()), IServiceChannelCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    if (bundleAcceptServiceConnection != null) {
                        parcel2.writeInt(1);
                        bundleAcceptServiceConnection.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 8:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    PeerAgent peerAgentCreateFromParcel4 = null;
                    long j4 = parcel.readLong();
                    String string4 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        peerAgentCreateFromParcel4 = PeerAgent.CREATOR.createFromParcel(parcel);
                    }
                    int iRejectServiceConnection = rejectServiceConnection(j4, string4, peerAgentCreateFromParcel4, parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(iRejectServiceConnection);
                    return true;
                case 9:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    int iCloseServiceConnection = closeServiceConnection(parcel.readLong(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(iCloseServiceConnection);
                    return true;
                case 10:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    Bundle agentDetails = getAgentDetails(parcel.readLong(), parcel.readString());
                    parcel2.writeNoException();
                    if (agentDetails != null) {
                        parcel2.writeInt(1);
                        agentDetails.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 11:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    int iTearFrameworkConnection = tearFrameworkConnection(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(iTearFrameworkConnection);
                    return true;
                case 12:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    boolean zIsSocketConnected = isSocketConnected(parcel.readLong(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zIsSocketConnected ? 1 : 0);
                    return true;
                case 13:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    ResultReceiver clientCallback = getClientCallback(parcel.readLong());
                    parcel2.writeNoException();
                    if (clientCallback != null) {
                        parcel2.writeInt(1);
                        clientCallback.writeToParcel(parcel2, 1);
                    } else {
                        parcel2.writeInt(0);
                    }
                    return true;
                case 14:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    registerMexCallback(parcel.readLong(), parcel.readString(), IMsgExpCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    unregisterMexCallback(parcel.readLong(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    int iSendMessage = sendMessage(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.createByteArray(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iSendMessage);
                    return true;
                case 17:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    sendMessageDeliveryStatus(parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    cleanupAgent(parcel.readLong(), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    String agentId = getAgentId(parcel.readLong(), parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(agentId);
                    return true;
                case 20:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    int iSend = send(parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.createByteArray(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iSend);
                    return true;
                case 21:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    int version = getVersion();
                    parcel2.writeNoException();
                    parcel2.writeInt(version);
                    return true;
                case 22:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    int iHandleAuthentication = handleAuthentication(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeInt(iHandleAuthentication);
                    return true;
                case 23:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    boolean zHandleAuthenticationWithPermission = handleAuthenticationWithPermission(parcel.readInt(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zHandleAuthenticationWithPermission ? 1 : 0);
                    return true;
                case 24:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    long j5 = parcel.readLong();
                    String string5 = parcel.readString();
                    long j6 = parcel.readLong();
                    String string6 = parcel.readString();
                    boolean z2 = true;
                    long j7 = parcel.readLong();
                    byte[] bArrCreateByteArray = parcel.createByteArray();
                    if (parcel.readInt() != 0) {
                        objArr = true;
                        z = false;
                    } else {
                        objArr = true;
                        z2 = false;
                        z = false;
                    }
                    int i3 = parcel.readInt();
                    int i4 = parcel.readInt();
                    boolean z3 = z;
                    int i5 = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        z3 = true;
                    }
                    int iSendV2 = sendV2(j5, string5, j6, string6, j7, bArrCreateByteArray, z2, i3, i4, i5, z3);
                    parcel2.writeNoException();
                    parcel2.writeInt(iSendV2);
                    return true;
                case 25:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    sendMessageDeliveryStatusV2(parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface(IFrameworkManager.DESCRIPTOR);
                    cleanupChannelCache(parcel.readLong(), parcel.readString(), parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    Bundle acceptServiceConnection(long j, String str, PeerAgent peerAgent, long j2, IServiceConnectionCallback iServiceConnectionCallback, IServiceChannelCallback iServiceChannelCallback) throws RemoteException;

    int authenticatePeerAgent(long j, String str, PeerAgent peerAgent, IPeerAgentAuthCallback iPeerAgentAuthCallback, long j2) throws RemoteException;

    void cleanupAgent(long j, String str) throws RemoteException;

    void cleanupChannelCache(long j, String str, long j2) throws RemoteException;

    int closeServiceConnection(long j, String str) throws RemoteException;

    int findPeerAgents(long j, long j2, String str, IPeerAgentCallback iPeerAgentCallback) throws RemoteException;

    Bundle getAgentDetails(long j, String str) throws RemoteException;

    String getAgentId(long j, String str, String str2) throws RemoteException;

    ResultReceiver getClientCallback(long j) throws RemoteException;

    Bundle getLocalAgentId(long j, String str) throws RemoteException;

    int getVersion() throws RemoteException;

    int handleAuthentication(int i) throws RemoteException;

    boolean handleAuthenticationWithPermission(int i, String str) throws RemoteException;

    boolean isSocketConnected(long j, String str) throws RemoteException;

    Bundle makeFrameworkConnection(int i, String str, IDeathCallback iDeathCallback, int i2, IServiceConnectionIndicationCallback iServiceConnectionIndicationCallback) throws RemoteException;

    void registerComponent(long j, byte[] bArr) throws RemoteException;

    void registerMexCallback(long j, String str, IMsgExpCallback iMsgExpCallback) throws RemoteException;

    int rejectServiceConnection(long j, String str, PeerAgent peerAgent, long j2) throws RemoteException;

    int requestServiceConnection(long j, String str, PeerAgent peerAgent, IServiceConnectionCallback iServiceConnectionCallback, IServiceChannelCallback iServiceChannelCallback) throws RemoteException;

    int send(long j, String str, long j2, byte[] bArr, boolean z, int i, int i2, int i3) throws RemoteException;

    int sendMessage(long j, String str, String str2, long j2, byte[] bArr, boolean z, int i, int i2) throws RemoteException;

    void sendMessageDeliveryStatus(long j, long j2, int i, int i2) throws RemoteException;

    void sendMessageDeliveryStatusV2(long j, long j2, String str, int i, int i2) throws RemoteException;

    int sendV2(long j, String str, long j2, String str2, long j3, byte[] bArr, boolean z, int i, int i2, int i3, boolean z2) throws RemoteException;

    int tearFrameworkConnection(long j) throws RemoteException;

    void unregisterMexCallback(long j, String str) throws RemoteException;
}
