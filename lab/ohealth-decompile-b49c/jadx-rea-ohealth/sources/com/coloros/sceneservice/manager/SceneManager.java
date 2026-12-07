package com.coloros.sceneservice.manager;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.coloros.sceneservice.aidl.IInvokeMethodCallBack;
import com.coloros.sceneservice.aidl.ISceneClientCallBack;
import com.coloros.sceneservice.aidl.ISceneCorrespondInterface;
import com.coloros.sceneservice.utils.LogUtils;
import com.coloros.sceneservice.utils.thread.ThreadUtil;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class SceneManager {
    private static final String SCENE_SERVICE_ACTION = "coloros.intent.action.SCENE_MANAGER_SERVICE";
    private static final String SCENE_SERVICE_PACKAGE = "com.coloros.sceneservice";
    private static final String TAG = "SceneManager";
    private static final int WAIT_TIMEOUT = 5000;
    private ISceneClientCallBack mCallback;
    private ServiceConnection mConn;
    private Context mContext;
    private volatile boolean mIsBound;
    private volatile boolean mIsRegistered;
    private final Object mLock;
    private ISceneCorrespondInterface mService;
    private Map<String, SubscribeServiceListener> mSubscriberMap;
    private volatile boolean mWaitConnecting;

    public static abstract class IInvokeMethodCallBackProxy extends IInvokeMethodCallBack.Stub {
        protected IMethodCallBack mIMethodCallBack;

        public IInvokeMethodCallBackProxy(IMethodCallBack iMethodCallBack) {
            this.mIMethodCallBack = iMethodCallBack;
        }
    }

    public interface IMethodCallBack {
        void callBack(Bundle bundle);
    }

    public static class SceneManagerFactory {
        private static SceneManager sInstance = new SceneManager();

        private SceneManagerFactory() {
        }
    }

    public static SceneManager getInstance() {
        return SceneManagerFactory.sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyWait() {
        synchronized (this.mLock) {
            if (this.mWaitConnecting) {
                try {
                    this.mLock.notifyAll();
                } catch (Exception e) {
                    LogUtils.e(TAG, "notifyWait, error " + e.getMessage());
                }
                this.mWaitConnecting = false;
            }
        }
    }

    private boolean subscribeService(String str, int i, String str2) {
        LogUtils.i(TAG, "subscribeService clientPkgName:" + str + " sceneId:" + i + " serviceId:" + str2);
        if (this.mService == null || !this.mIsBound || !this.mIsRegistered) {
            return false;
        }
        try {
            return this.mService.subscribeService(str, i, str2);
        } catch (RemoteException e) {
            LogUtils.e(TAG, "subscibeService", e);
            return false;
        }
    }

    private void waitForResult() {
        synchronized (this.mLock) {
            try {
                this.mLock.wait(5000L);
            } catch (InterruptedException e) {
                LogUtils.e(TAG, "waitForResult", e);
            }
        }
    }

    public boolean bindSceneManagerService() {
        LogUtils.d(TAG, "bindSceneManagerService, mIsBound=" + this.mIsBound + ",mIsRegistered=" + this.mIsRegistered);
        if (!this.mIsBound) {
            try {
                Intent intent = new Intent(SCENE_SERVICE_ACTION);
                intent.setPackage("com.coloros.sceneservice");
                this.mContext.bindService(intent, this.mConn, 65);
                this.mWaitConnecting = true;
            } catch (Exception e) {
                LogUtils.e(TAG, "bindSceneManagerService, error " + e.getMessage());
            }
        } else if (!this.mIsRegistered) {
            try {
                this.mIsRegistered = this.mService.registerSceneClient(this.mCallback, this.mContext.getPackageName());
            } catch (Exception e2) {
                LogUtils.e(TAG, "bindSceneManagerService, error " + e2.getMessage());
            }
        }
        return this.mIsBound;
    }

    public void init(Context context) {
        if (context != null) {
            this.mContext = context.getApplicationContext();
        }
    }

    public void invokeServiceMethod(int i, String str, String str2, Bundle bundle, IMethodCallBack iMethodCallBack) {
        String str3;
        Exception exc;
        try {
            if (!this.mIsBound) {
                try {
                    waitForResult();
                } catch (Exception e) {
                    exc = e;
                    str3 = str2;
                    LogUtils.e(TAG, "invokeServiceMethod:" + str3, exc);
                }
            }
            if (this.mIsBound) {
                LogUtils.d(TAG, "invokeServiceMethod scenceId:" + i + " serviceId:" + str + " methodName:" + str2);
                str3 = str2;
                try {
                    this.mService.invokeServiceMethod(this.mContext.getPackageName(), i, str, str3, bundle, new IInvokeMethodCallBackProxy(iMethodCallBack) { // from class: com.coloros.sceneservice.manager.SceneManager.4
                        @Override // com.coloros.sceneservice.aidl.IInvokeMethodCallBack
                        public void callBack(Bundle bundle2) {
                            IMethodCallBack iMethodCallBack2 = this.mIMethodCallBack;
                            if (iMethodCallBack2 != null) {
                                iMethodCallBack2.callBack(bundle2);
                                this.mIMethodCallBack = null;
                            }
                        }
                    });
                } catch (Exception e2) {
                    e = e2;
                    exc = e;
                    LogUtils.e(TAG, "invokeServiceMethod:" + str3, exc);
                }
            }
        } catch (Exception e3) {
            e = e3;
            str3 = str2;
        }
    }

    public void logInfo() {
        LogUtils.d(TAG, "mSubscriberMap:" + this.mSubscriberMap);
    }

    public void subscribeServiceInWorkThread(int i, String str, SubscribeServiceListener subscribeServiceListener) {
        LogUtils.d(TAG, "subscribeServiceInWorkThread, start");
        synchronized (this.mLock) {
            try {
                if (this.mSubscriberMap.get(i + ":" + str) == null) {
                    LogUtils.d(TAG, "subscribeServiceInWorkThread, sceneId=" + i + ",serviceId=" + str + ",mIsBound=" + this.mIsBound + ",mIsRegistered=" + this.mIsRegistered);
                    String packageName = this.mContext.getPackageName();
                    if (!this.mIsBound && !this.mWaitConnecting) {
                        this.mWaitConnecting = true;
                        bindSceneManagerService();
                    }
                    if (this.mWaitConnecting) {
                        waitForResult();
                    }
                    if (this.mIsBound) {
                        this.mSubscriberMap.put(i + ":" + str, subscribeServiceListener);
                        boolean zSubscribeService = subscribeService(packageName, i, str);
                        LogUtils.d(TAG, "subscribeServiceInWorkThread, result=" + zSubscribeService);
                        if (zSubscribeService) {
                            subscribeServiceListener.subscribeSuccess();
                        } else {
                            this.mSubscriberMap.remove(i + ":" + str);
                            subscribeServiceListener.subscribeFailure();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unsubscribeServiceInWorkThread(final int i, final String str) {
        LogUtils.d(TAG, "unsubscribeServiceInWorkThread, start");
        ThreadUtil.io(new Runnable() { // from class: com.coloros.sceneservice.manager.SceneManager.3
            /* JADX WARN: Removed duplicated region for block: B:20:0x00d9 A[Catch: all -> 0x00cf, DONT_GENERATE, TryCatch #1 {, blocks: (B:4:0x0007, B:6:0x002b, B:8:0x007b, B:10:0x0083, B:12:0x008b, B:14:0x00a4, B:19:0x00d2, B:20:0x00d9), top: B:26:0x0007, inners: #0 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                synchronized (SceneManager.this.mLock) {
                    if (SceneManager.this.mSubscriberMap.remove(i + ":" + str) != null) {
                        LogUtils.d(SceneManager.TAG, "unsubscribeServiceInWorkThread, sceneId=" + i + ",serviceId=" + str + ",mIsBound=" + SceneManager.this.mIsBound + ",mIsRegistered=" + SceneManager.this.mIsRegistered);
                        String packageName = SceneManager.this.mContext.getPackageName();
                        if (SceneManager.this.mService != null && SceneManager.this.mIsBound && SceneManager.this.mIsRegistered) {
                            try {
                                SceneManager.this.mService.unsubscribeService(packageName, i, str);
                            } catch (RemoteException e) {
                                LogUtils.e(SceneManager.TAG, "unsubscribeServiceInWorkThread", e);
                            }
                            if (SceneManager.this.mSubscriberMap.isEmpty()) {
                                LogUtils.d(SceneManager.TAG, "unsubscribeServiceInWorkThread, mSubscriberMap is empty so unbindService");
                                SceneManager.this.mService.unregisterSceneClient(packageName);
                                SceneManager.this.mContext.unbindService(SceneManager.this.mConn);
                                SceneManager.this.mIsBound = false;
                                SceneManager.this.mIsRegistered = false;
                            }
                        }
                    }
                }
            }
        });
    }

    private SceneManager() {
        this.mIsBound = false;
        this.mIsRegistered = false;
        this.mWaitConnecting = false;
        this.mLock = new Object();
        this.mService = null;
        this.mSubscriberMap = new HashMap();
        this.mCallback = new ISceneClientCallBack.Stub() { // from class: com.coloros.sceneservice.manager.SceneManager.1
            @Override // com.coloros.sceneservice.aidl.ISceneClientCallBack
            public void finishSceneService(int i, String str) throws RemoteException {
                LogUtils.i(SceneManager.TAG, "finishSceneService sceneId=" + i + ",serviceId=" + str);
                SubscribeServiceListener subscribeServiceListener = (SubscribeServiceListener) SceneManager.this.mSubscriberMap.remove(i + ":" + str);
                if (subscribeServiceListener != null) {
                    subscribeServiceListener.finishSceneService(i, str);
                }
            }

            @Override // com.coloros.sceneservice.aidl.ISceneClientCallBack
            public void invokeClientMethod(int i, String str, final String str2, Bundle bundle, final IInvokeMethodCallBack iInvokeMethodCallBack) throws RemoteException {
                LogUtils.i(SceneManager.TAG, "executeMethodByService sceneId=" + i + ",serviceId=" + str);
                SubscribeServiceListener subscribeServiceListener = (SubscribeServiceListener) SceneManager.this.mSubscriberMap.get(i + ":" + str);
                if (subscribeServiceListener != null) {
                    subscribeServiceListener.executeMethodByService(i, str, str2, bundle, new IMethodCallBack() { // from class: com.coloros.sceneservice.manager.SceneManager.1.1
                        @Override // com.coloros.sceneservice.manager.SceneManager.IMethodCallBack
                        public void callBack(Bundle bundle2) {
                            try {
                                IInvokeMethodCallBack iInvokeMethodCallBack2 = iInvokeMethodCallBack;
                                if (iInvokeMethodCallBack2 != null) {
                                    iInvokeMethodCallBack2.callBack(bundle2);
                                }
                            } catch (Exception e) {
                                LogUtils.e(SceneManager.TAG, "invokeClientMethod error:" + str2, e);
                            }
                        }
                    });
                }
            }
        };
        this.mConn = new ServiceConnection() { // from class: com.coloros.sceneservice.manager.SceneManager.2
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                LogUtils.i(SceneManager.TAG, "onServiceConnected");
                SceneManager.this.mService = ISceneCorrespondInterface.Stub.asInterface(iBinder);
                try {
                    SceneManager sceneManager = SceneManager.this;
                    sceneManager.mIsRegistered = sceneManager.mService.registerSceneClient(SceneManager.this.mCallback, SceneManager.this.mContext.getPackageName());
                } catch (RemoteException e) {
                    LogUtils.e(SceneManager.TAG, "onServiceConnected", e);
                }
                SceneManager.this.mIsBound = true;
                SceneManager.this.notifyWait();
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                LogUtils.i(SceneManager.TAG, "onServiceDisconnected");
                SceneManager.this.mService = null;
                SceneManager.this.mIsBound = false;
                SceneManager.this.mIsRegistered = false;
                SceneManager.this.mWaitConnecting = false;
                SceneManager.this.mSubscriberMap.clear();
            }
        };
    }
}
