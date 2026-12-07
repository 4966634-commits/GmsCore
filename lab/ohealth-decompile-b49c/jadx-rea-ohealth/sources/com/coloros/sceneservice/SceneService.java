package com.coloros.sceneservice;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.coloros.sceneservice.aidl.IRemoteClientCallBack;
import com.coloros.sceneservice.aidl.ISceneService;
import com.coloros.sceneservice.utils.LogUtils;

/* loaded from: classes9.dex */
public class SceneService {
    private static final String TAG = "SceneService";
    private Context mContext;
    private ISceneService mService;

    public SceneService(Context context, ISceneService iSceneService) {
        this.mContext = context;
        this.mService = iSceneService;
    }

    public void oppoSceneConfirm(Context context, String str, Bundle bundle, int i) {
        try {
            if (str == null || bundle == null) {
                LogUtils.e(TAG, "oppoSceneConfirm keyword or bundle is null");
                return;
            }
            ISceneService iSceneService = this.mService;
            if (iSceneService == null) {
                LogUtils.e(TAG, "oppoSceneConfirm keyword or bundle is null");
            } else {
                iSceneService.oppoSceneConfirm(i, str, bundle);
            }
        } catch (RemoteException e) {
            LogUtils.e(TAG, "oppoSceneConfirm Exception = " + e.getMessage());
        }
    }

    public void queryPoiService(Context context, String str, Bundle bundle, int i) {
        try {
            ISceneService iSceneService = this.mService;
            if (iSceneService == null) {
                LogUtils.e(TAG, "queryPoiService error");
            } else {
                iSceneService.queryPoiService(i, str, bundle);
            }
        } catch (RemoteException e) {
            LogUtils.e(TAG, "queryPoiService Exception = " + e.getMessage());
        }
    }

    public int registerCallBack(IRemoteClientCallBack iRemoteClientCallBack, int i) {
        if (iRemoteClientCallBack != null) {
            try {
                ISceneService iSceneService = this.mService;
                if (iSceneService != null) {
                    return iSceneService.registerCallBack(iRemoteClientCallBack, i);
                }
            } catch (Exception e) {
                LogUtils.e(TAG, "registerCallBack Exception, " + e.getMessage());
                return -2;
            }
        }
        LogUtils.e(TAG, "registerCallBack error");
        return -2;
    }

    public void unRegisterCallBack(IRemoteClientCallBack iRemoteClientCallBack, int i) {
        if (iRemoteClientCallBack != null) {
            try {
                ISceneService iSceneService = this.mService;
                if (iSceneService != null) {
                    iSceneService.unRegisterCallBack(iRemoteClientCallBack, i);
                    return;
                }
            } catch (Exception e) {
                LogUtils.e(TAG, "unRegisterCallBack Exception, " + e.getMessage());
                return;
            }
        }
        LogUtils.e(TAG, "unRegisterCallBack error");
    }
}
