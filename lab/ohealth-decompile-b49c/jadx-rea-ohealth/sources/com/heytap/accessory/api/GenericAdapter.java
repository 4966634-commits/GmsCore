package com.heytap.accessory.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media3.common.C;
import com.heytap.accessory.Config;
import com.heytap.accessory.Initializer;
import com.heytap.accessory.accessorymanager.ConnectConfig;
import com.heytap.accessory.api.ICMDeathCallback;
import com.heytap.accessory.api.IGenFrameworkManager;
import com.heytap.accessory.bean.AccountInfo;
import com.heytap.accessory.bean.PeerAccessory;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.bean.TrafficControlConfig;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.misc.constants.FrameworkServiceConstants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class GenericAdapter {
    private static final int COMMAND_MAKE_FW_CONNECTION = 1;
    private static final int ERROR_FATAL = 20001;
    private static final int ERROR_INVALID_PARAM = 1;
    private static final int ERROR_NO_ADMIN_PERMISSION = 2;
    private static final String EXTRA_CLIENT_ID = "clientId";
    private static final String EXTRA_CONNECTED_ACCESSORIES = "connectedAccessories";
    private static final String EXTRA_ERROR_CODE = "errorCode";
    private static final String EXTRA_GET_LOCAL_REGISTERED_SERVICE_PROFILE = "get_local_registered_service_profile";
    private static final String EXTRA_PACKAGE_NAME = "packageName";
    private static final String EXTRA_REGISTER_SERVICE_PROFILE = "register_service_profile";
    private static final String EXTRA_REMOTE_SERVICES = "remoteServices";
    private static final String EXTRA_RESULT_RECEIVER = "resultReceiver";
    private static final String EXTRA_SDK_VERSION_CODE = "sdkVersionCode";
    private static final String EXTRA_STATUS_CODE = "statusCode";
    private static final String EXTRA_TRANSPORT_ADDRESS = "address";
    private static final String EXTRA_TRANSPORT_TYPE = "transportType";
    private static final String EXTRA_TRANSPORT_UUID = "uuid";
    private static final int STATUS_SUCCESS = 0;
    private static final String TAG = "GenericAdapter";
    private static final int TIMEOUT_3000 = 3000;
    private static ICMDeathCallback sCMDeathCallback;
    static ServiceConnection sGenericConnection = new ServiceConnection() { // from class: com.heytap.accessory.api.GenericAdapter.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IGenFrameworkManager iGenFrameworkManager;
            GenericAdapter.sOnlyInstance.mProxy = IGenFrameworkManager.Stub.asInterface(iBinder);
            Bundle bundle = new Bundle();
            synchronized (GenericAdapter.sOnlyInstance) {
                try {
                    String packageName = GenericAdapter.sOnlyInstance.mContext.getPackageName();
                    SdkLog.d(GenericAdapter.TAG, "onServiceConnected: packageName: " + packageName);
                    bundle.putString("packageName", packageName);
                    bundle.putInt(GenericAdapter.EXTRA_SDK_VERSION_CODE, Config.getSdkVersionCode());
                    iGenFrameworkManager = GenericAdapter.sOnlyInstance.mProxy != null ? GenericAdapter.sOnlyInstance.mProxy : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iGenFrameworkManager != null) {
                try {
                    Bundle bundleSendCommand = iGenFrameworkManager.sendCommand(-1L, 1, bundle);
                    if (bundleSendCommand.containsKey("clientId")) {
                        GenericAdapter.sOnlyInstance.mClientId = bundleSendCommand.getLong("clientId");
                        iGenFrameworkManager.registerDeathCallback(GenericAdapter.sOnlyInstance.mClientId, GenericAdapter.sCMDeathCallback);
                    }
                } catch (Exception e) {
                    SdkLog.e(GenericAdapter.TAG, "exception: " + e.getMessage());
                }
                if (GenericAdapter.sOnlyInstance.mAccessoryEventReceiver != null) {
                    GenericAdapter.sOnlyInstance.registerAccessoryCallback(GenericAdapter.sOnlyInstance.mAccessoryEventReceiver);
                }
            }
            SdkLog.d(GenericAdapter.TAG, "Client ID:" + GenericAdapter.sOnlyInstance.mClientId);
            synchronized (GenericAdapter.sOnlyInstance) {
                GenericAdapter.sOnlyInstance.notifyAll();
                SdkLog.i(GenericAdapter.TAG, "onServiceConnected: Just notified");
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            SdkLog.i(GenericAdapter.TAG, "Disconnected from Generic service");
            GenericAdapter.sOnlyInstance.mProxy = null;
            GenericAdapter.sOnlyInstance.mClientId = -1L;
            if (GenericAdapter.sOnlyInstance.mAccessoryEventReceiver != null) {
                GenericAdapter.sOnlyInstance.mAccessoryEventReceiver.send(20001, new Bundle());
            }
        }
    };
    private static volatile GenericAdapter sOnlyInstance;
    private ResultReceiver mAccessoryEventReceiver;
    private long mClientId = -1;
    private Context mContext;
    private IGenFrameworkManager mProxy;

    public static final class ICMDeathCallbackStub extends ICMDeathCallback.Stub {
        private String mPackageName;

        public ICMDeathCallbackStub(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Invalid packageName:null");
            }
            this.mPackageName = str;
        }

        @Override // com.heytap.accessory.api.ICMDeathCallback
        public String getAppName() throws RemoteException {
            return this.mPackageName;
        }
    }

    private GenericAdapter(Context context) {
        this.mContext = context;
        sCMDeathCallback = new ICMDeathCallbackStub(context.getPackageName());
    }

    public static boolean bindOAF(Context context) {
        if (sOnlyInstance.mProxy == null) {
            if (context == null) {
                SdkLog.e(TAG, "context must not be null");
                return false;
            }
            if (Looper.getMainLooper() == Looper.myLooper()) {
                SdkLog.e(TAG, "could not bind oaf in main thread!");
                return false;
            }
            Intent intent = new Intent("com.heytap.accessory.action.BASE_FRAMEWORK_MANAGER");
            if (Initializer.useOAFApp(context)) {
                intent.setPackage("com.heytap.accessory");
            } else {
                intent.setPackage(context.getPackageName());
            }
            String str = TAG;
            SdkLog.i(str, "bind oaf service");
            if (!context.bindService(intent, sGenericConnection, 1)) {
                SdkLog.w(str, "bind INTENT_BASE_FRAMEWORK_SERVICE failed!");
                if (sOnlyInstance.mAccessoryEventReceiver != null) {
                    sOnlyInstance.mAccessoryEventReceiver.send(20001, new Bundle());
                }
                return false;
            }
            synchronized (sOnlyInstance) {
                try {
                    try {
                        sOnlyInstance.wait(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                    } catch (Exception unused) {
                        SdkLog.e(TAG, "bind GAdapter error.");
                        return false;
                    }
                } finally {
                }
            }
        }
        return true;
    }

    public static GenericAdapter getInstance(Context context) {
        if (sOnlyInstance == null) {
            synchronized (GenericAdapter.class) {
                try {
                    if (sOnlyInstance == null) {
                        sOnlyInstance = new GenericAdapter(context);
                    }
                } finally {
                }
            }
        }
        if (sOnlyInstance.mProxy == null) {
            if (!bindOAF(context)) {
                SdkLog.w(TAG, "bind INTENT_BASE_FRAMEWORK_SERVICE failed!");
                if (sOnlyInstance.mAccessoryEventReceiver != null) {
                    sOnlyInstance.mAccessoryEventReceiver.send(20001, new Bundle());
                }
                return sOnlyInstance;
            }
            synchronized (sOnlyInstance) {
                try {
                    sOnlyInstance.wait(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                } catch (Exception unused) {
                    SdkLog.e(TAG, "bind GAdapter error.");
                }
            }
        }
        return sOnlyInstance;
    }

    private ResultReceiver prepareResultReceiver(ResultReceiver resultReceiver) {
        Parcel parcelObtain = Parcel.obtain();
        resultReceiver.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver2 = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return resultReceiver2;
    }

    @NonNull
    private synchronized Bundle sendCommand(IGenFrameworkManager iGenFrameworkManager, long j, int i, Bundle bundle) throws RemoteException {
        try {
            Bundle bundle2 = new Bundle();
            if (iGenFrameworkManager == null) {
                String str = TAG;
                SdkLog.i(str, "current proxy is null,try rebind");
                if (bindOAF(this.mContext)) {
                    if (this.mProxy == null) {
                    }
                }
                SdkLog.e(str, "rebind OAF failed!");
                bundle2.putInt(EXTRA_STATUS_CODE, -1);
                return bundle2;
            }
            Bundle bundleSendCommand = this.mProxy.sendCommand(j, i, bundle);
            if (bundleSendCommand != null) {
                return bundleSendCommand;
            }
            throw new RemoteException("command not support:" + i + ", please update oaf.");
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean checkAuthentication(String str) {
        try {
            IGenFrameworkManager iGenFrameworkManager = this.mProxy;
            if (iGenFrameworkManager != null) {
                return iGenFrameworkManager.handleAuthenticationWithPermission(Config.getSdkVersionCode(), str);
            }
        } catch (RemoteException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
        }
        return false;
    }

    public synchronized int checkKscExist(byte[] bArr, byte[] bArr2) {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putByteArray(Constants.EXTRA_CONNECT_PARAM_DEVICE_ID, bArr);
                bundle.putByteArray(Constants.EXTRA_CONNECT_PARAM_KSC_ALIAS, bArr2);
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    int i = genericAdapter.sendCommand(this.mProxy, this.mClientId, 20, bundle).getInt(EXTRA_STATUS_CODE);
                    return i;
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.e(TAG, "exception: " + remoteException.getMessage());
                    return -1;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized int connect(ConnectConfig connectConfig) {
        GenericAdapter genericAdapter;
        int i;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putAll(connectConfig.getBundle());
                try {
                    genericAdapter = this;
                    try {
                        i = genericAdapter.sendCommand(this.mProxy, this.mClientId, 8, bundle).getInt(EXTRA_STATUS_CODE);
                    } catch (RemoteException e) {
                        e = e;
                        RemoteException remoteException = e;
                        SdkLog.e(TAG, "exception: connect " + remoteException.getMessage());
                        i = -1;
                        return i;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
                return i;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized int disconnect(String str, int i) {
        return disconnect(str, i, 0);
    }

    public synchronized List<AccountInfo> getAccountInfoList() throws Throwable {
        GenericAdapter genericAdapter;
        Bundle bundleSendCommand;
        try {
            try {
                Bundle bundle = new Bundle();
                SdkLog.d(TAG, "adapter getAccountInfoArray = " + bundle);
                ArrayList arrayList = new ArrayList();
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    bundleSendCommand = genericAdapter.sendCommand(this.mProxy, this.mClientId, 10, bundle);
                    bundleSendCommand.setClassLoader(AccountInfo.class.getClassLoader());
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.e(TAG, "exception: " + remoteException.getMessage());
                    return arrayList;
                }
                if (bundleSendCommand.getInt(Constants.EXTRA_CONNECT_PARAM_ACCOUNT_SIZE) == 0) {
                    return arrayList;
                }
                arrayList = bundleSendCommand.getParcelableArrayList(Constants.EXTRA_CONNECT_PARAM_ACCOUNT_LIST);
                return arrayList;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized List<ServiceProfile> getAvailableServices(long j) throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                ArrayList arrayList = new ArrayList();
                Bundle bundle = new Bundle();
                bundle.putLong(FrameworkServiceConstants.EXTRA_ACCESSORY_ID, j);
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    Bundle bundleSendCommand = genericAdapter.sendCommand(this.mProxy, this.mClientId, 12, bundle);
                    bundleSendCommand.setClassLoader(ServiceProfile.class.getClassLoader());
                    if (bundleSendCommand.getInt(EXTRA_STATUS_CODE, -1) == 0) {
                        arrayList = bundleSendCommand.getParcelableArrayList(EXTRA_REMOTE_SERVICES);
                    }
                    SdkLog.d(TAG, "return accessoryId:" + j + " services size:" + arrayList.size());
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.e(TAG, "getAvailableServices exception: " + remoteException.getMessage());
                    return arrayList;
                }
                return arrayList;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized List<PeerAccessory> getConnectedAccessories() throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                ArrayList arrayList = new ArrayList();
                try {
                    genericAdapter = this;
                    try {
                        Bundle bundleSendCommand = genericAdapter.sendCommand(this.mProxy, this.mClientId, 4, new Bundle());
                        bundleSendCommand.setClassLoader(PeerAccessory.class.getClassLoader());
                        if (bundleSendCommand.getInt(EXTRA_STATUS_CODE, -1) == 0) {
                            arrayList = bundleSendCommand.getParcelableArrayList(EXTRA_CONNECTED_ACCESSORIES);
                        }
                    } catch (RemoteException e) {
                        e = e;
                        RemoteException remoteException = e;
                        SdkLog.e(TAG, "exception: " + remoteException.getMessage());
                        return arrayList;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
                return arrayList;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    @Nullable
    public synchronized byte[] getLocalDeviceId() {
        GenericAdapter genericAdapter;
        try {
            try {
                genericAdapter = this;
                try {
                    byte[] byteArray = genericAdapter.sendCommand(this.mProxy, this.mClientId, 22, new Bundle()).getByteArray("extra_local_device_id");
                    if (byteArray == null) {
                        SdkLog.w(TAG, "getLocalDeviceId null");
                    } else {
                        SdkLog.d(TAG, "getLocalDeviceId success");
                    }
                    return byteArray;
                } catch (RemoteException e) {
                    e = e;
                    RemoteException remoteException = e;
                    SdkLog.e(TAG, "getLocalDeviceId exception: " + remoteException.getMessage());
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (RemoteException e2) {
            e = e2;
            genericAdapter = this;
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized int getLocalDeviceType() throws Throwable {
        try {
            try {
                return sendCommand(this.mProxy, this.mClientId, 23, new Bundle()).getInt(Constants.EXTRA_LOCAL_DEVICE_TYPE);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public synchronized List<ServiceProfile> getLocalRegisteredProfile() throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("packageName", sOnlyInstance.mContext.getPackageName());
                try {
                    genericAdapter = this;
                    try {
                        Bundle bundleSendCommand = genericAdapter.sendCommand(this.mProxy, this.mClientId, 35, bundle);
                        bundleSendCommand.setClassLoader(ServiceProfile.class.getClassLoader());
                        ArrayList parcelableArrayList = bundleSendCommand.getParcelableArrayList(EXTRA_GET_LOCAL_REGISTERED_SERVICE_PROFILE);
                        return parcelableArrayList;
                    } catch (RemoteException e) {
                        e = e;
                        RemoteException remoteException = e;
                        SdkLog.e(TAG, "exception: getLocalRegisteredProfile " + remoteException.getMessage());
                        ArrayList arrayList = new ArrayList();
                        return arrayList;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized boolean hasBoundFramework() {
        return this.mProxy != null;
    }

    public synchronized boolean isAccessoryCallbackSet() {
        return sOnlyInstance.mAccessoryEventReceiver != null;
    }

    public synchronized boolean isAccessoryEnabled() throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                boolean z = false;
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    int i = genericAdapter.sendCommand(this.mProxy, this.mClientId, 31, new Bundle()).getInt(Constants.EXTRA_OAF_SWITCH_STATE, -1);
                    SdkLog.d(TAG, "isQuickConnectSwitchOpened state:" + i);
                    if (i != 0) {
                        z = true;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.e(TAG, "exception: isQuickConnectSwitchOpened " + remoteException.getMessage());
                    return z;
                }
                return z;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized boolean isSupportDynamicRegisterAgent() throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("packageName", sOnlyInstance.mContext.getPackageName());
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    if (genericAdapter.sendCommand(this.mProxy, this.mClientId, 35, bundle).getInt(EXTRA_STATUS_CODE, -1) == 0) {
                        return true;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.d(TAG, "exception: registerServiceProfile " + remoteException.getMessage());
                    return false;
                }
                return false;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized boolean registerAccessoryCallback(ResultReceiver resultReceiver) {
        GenericAdapter genericAdapter;
        try {
            try {
                SdkLog.d(TAG, "Register callback");
                Bundle bundle = new Bundle();
                sOnlyInstance.mAccessoryEventReceiver = resultReceiver;
                bundle.putParcelable(EXTRA_RESULT_RECEIVER, prepareResultReceiver(resultReceiver));
                try {
                    genericAdapter = this;
                    try {
                        if (genericAdapter.sendCommand(this.mProxy, this.mClientId, 6, bundle).getInt(EXTRA_STATUS_CODE, -1) == 0) {
                            return true;
                        }
                    } catch (RemoteException e) {
                        e = e;
                        RemoteException remoteException = e;
                        SdkLog.e(TAG, "exception: " + remoteException.getMessage());
                        return false;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
                return false;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized boolean registerServiceProfile(byte[] bArr) throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("packageName", sOnlyInstance.mContext.getPackageName());
                bundle.putByteArray(EXTRA_REGISTER_SERVICE_PROFILE, bArr);
                try {
                    genericAdapter = this;
                    try {
                        if (genericAdapter.sendCommand(this.mProxy, this.mClientId, 33, bundle).getInt(EXTRA_STATUS_CODE, -1) == 0) {
                            return true;
                        }
                    } catch (RemoteException e) {
                        e = e;
                        RemoteException remoteException = e;
                        SdkLog.d(TAG, "exception: registerServiceProfile " + remoteException.getMessage());
                        return false;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
                return false;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void release() {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                if (sOnlyInstance.mProxy != null) {
                    try {
                        genericAdapter = this;
                        try {
                            if (genericAdapter.sendCommand(sOnlyInstance.mProxy, sOnlyInstance.mClientId, 5, bundle).getInt(EXTRA_STATUS_CODE, -1) == 0) {
                                SdkLog.d(TAG, "Framework connection terminated successfully.");
                            }
                        } catch (RemoteException e) {
                            e = e;
                            RemoteException remoteException = e;
                            SdkLog.e(TAG, "exception: " + remoteException.getMessage());
                            if (sOnlyInstance.mContext != null) {
                            }
                            sOnlyInstance.mProxy = null;
                            sOnlyInstance.mClientId = -1L;
                            sOnlyInstance.mAccessoryEventReceiver = null;
                        }
                    } catch (RemoteException e2) {
                        e = e2;
                        genericAdapter = this;
                    }
                    if (sOnlyInstance.mContext != null) {
                        try {
                            sOnlyInstance.mContext.unbindService(sGenericConnection);
                        } catch (Exception unused) {
                            SdkLog.e(TAG, "exception: unbind");
                        }
                    }
                    sOnlyInstance.mProxy = null;
                    sOnlyInstance.mClientId = -1L;
                    sOnlyInstance.mAccessoryEventReceiver = null;
                } else {
                    genericAdapter = this;
                }
            } catch (Throwable th) {
                th = th;
                genericAdapter = this;
                Throwable th2 = th;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public synchronized int removeKsc(byte[] bArr, byte[] bArr2) {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putByteArray(Constants.EXTRA_CONNECT_PARAM_DEVICE_ID, bArr);
                bundle.putByteArray(Constants.EXTRA_CONNECT_PARAM_KSC_ALIAS, bArr2);
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    int i = genericAdapter.sendCommand(this.mProxy, this.mClientId, 21, bundle).getInt(EXTRA_STATUS_CODE);
                    return i;
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.e(TAG, "exception: " + remoteException.getMessage());
                    return -1;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }

    public synchronized int setAccessoryDormant(boolean z) throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putBoolean(Constants.EXTRA_DORMANT_STATE, z);
                try {
                    genericAdapter = this;
                    try {
                        int i = genericAdapter.sendCommand(this.mProxy, this.mClientId, 11, bundle).getInt(EXTRA_STATUS_CODE);
                        return i;
                    } catch (RemoteException e) {
                        e = e;
                        RemoteException remoteException = e;
                        SdkLog.e(TAG, "exception: connect " + remoteException.getMessage());
                        return -1;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized int setKsc(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putByteArray(Constants.EXTRA_CONNECT_PARAM_DEVICE_ID, bArr);
                bundle.putByteArray(Constants.EXTRA_CONNECT_PARAM_KSC_ALIAS, bArr2);
                bundle.putByteArray(Constants.EXTRA_CONNECT_PARAM_KSC, bArr3);
                SdkLog.d(TAG, "adapter setKsc = " + bundle);
                try {
                    genericAdapter = this;
                    try {
                        int i = genericAdapter.sendCommand(this.mProxy, this.mClientId, 9, bundle).getInt(EXTRA_STATUS_CODE);
                        return i;
                    } catch (RemoteException e) {
                        e = e;
                        RemoteException remoteException = e;
                        SdkLog.e(TAG, "exception: " + remoteException.getMessage());
                        return -1;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized int setTrafficControlConfig(TrafficControlConfig trafficControlConfig) {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = trafficControlConfig.getBundle();
                SdkLog.d(TAG, "setTrafficControlConfig = " + trafficControlConfig);
                try {
                    genericAdapter = this;
                    try {
                        int i = genericAdapter.sendCommand(this.mProxy, this.mClientId, 30, bundle).getInt(EXTRA_STATUS_CODE);
                        return i;
                    } catch (RemoteException e) {
                        e = e;
                        RemoteException remoteException = e;
                        SdkLog.e(TAG, "exception: " + remoteException.getMessage());
                        return -1;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    genericAdapter = this;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized boolean unRegisterServiceProfile() throws Throwable {
        GenericAdapter genericAdapter;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("packageName", sOnlyInstance.mContext.getPackageName());
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    if (genericAdapter.sendCommand(this.mProxy, this.mClientId, 34, bundle).getInt(EXTRA_STATUS_CODE, -1) == 0) {
                        return true;
                    }
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.d(TAG, "exception: unRegisterServiceProfile " + remoteException.getMessage());
                    return false;
                }
                return false;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    public synchronized int disconnect(String str, int i, int i2) throws Throwable {
        GenericAdapter genericAdapter;
        int i3;
        try {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("address", str);
                bundle.putInt(EXTRA_TRANSPORT_TYPE, i);
                bundle.putInt("uuid", i2);
                try {
                    genericAdapter = this;
                } catch (RemoteException e) {
                    e = e;
                    genericAdapter = this;
                }
                try {
                    i3 = genericAdapter.sendCommand(this.mProxy, this.mClientId, 3, bundle).getInt(EXTRA_STATUS_CODE);
                } catch (RemoteException e2) {
                    e = e2;
                    RemoteException remoteException = e;
                    SdkLog.e(TAG, "exception: disconnect " + remoteException.getMessage());
                    i3 = -1;
                    return i3;
                }
                return i3;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
        throw th;
    }
}
