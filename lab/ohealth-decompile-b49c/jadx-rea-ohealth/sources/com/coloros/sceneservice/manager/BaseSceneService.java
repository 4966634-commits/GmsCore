package com.coloros.sceneservice.manager;

import android.os.Bundle;
import android.text.TextUtils;
import com.coloros.sceneservice.manager.SceneManager;
import com.coloros.sceneservice.utils.ControlDataUtils;
import com.coloros.sceneservice.utils.LogUtils;
import com.coloros.sceneservice.utils.thread.ThreadUtil;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class BaseSceneService {
    private static final String TAG = "BaseSceneService";
    protected int mSceneId;
    protected String mServiceId;
    private ServiceListener mServiceListenter = null;

    public interface ServiceListener {
        void onServiceDestroy(String str);
    }

    public void executeMethodByService(int i, String str, String str2, Bundle bundle, SceneManager.IMethodCallBack iMethodCallBack) {
        LogUtils.d(TAG, "executeMethodByService, sceneId=" + i + ",mServiceId= " + str + " methodName:" + str2);
    }

    public void finishBySelf() {
        LogUtils.d(TAG, "finishBySelf");
        onFinish();
    }

    public void finishByService() {
        onFinish();
    }

    public ServiceListener getServiceListener() {
        return this.mServiceListenter;
    }

    public void handleBundle(Bundle bundle) {
        LogUtils.i(TAG, "handleBundle");
    }

    public void invokeServiceMethod(final String str, final Bundle bundle, final SceneManager.IMethodCallBack iMethodCallBack) {
        ThreadUtil.io(new Runnable() { // from class: com.coloros.sceneservice.manager.BaseSceneService.2
            @Override // java.lang.Runnable
            public void run() {
                SceneManager sceneManager = SceneManager.getInstance();
                BaseSceneService baseSceneService = BaseSceneService.this;
                sceneManager.invokeServiceMethod(baseSceneService.mSceneId, baseSceneService.mServiceId, str, bundle, iMethodCallBack);
            }
        });
    }

    public void onCreate(int i, final String str, Bundle bundle) {
        this.mSceneId = i;
        this.mServiceId = str;
        if (ControlDataUtils.isNoBind(bundle)) {
            return;
        }
        SceneManager.getInstance().subscribeServiceInWorkThread(this.mSceneId, this.mServiceId, new SubscribeServiceListener() { // from class: com.coloros.sceneservice.manager.BaseSceneService.1
            @Override // com.coloros.sceneservice.manager.SubscribeServiceListener
            public void executeMethodByService(int i2, String str2, String str3, Bundle bundle2, SceneManager.IMethodCallBack iMethodCallBack) {
                BaseSceneService.this.executeMethodByService(i2, str2, str3, bundle2, iMethodCallBack);
            }

            @Override // com.coloros.sceneservice.manager.SubscribeServiceListener
            public void finishSceneService(int i2, String str2) {
                LogUtils.d(BaseSceneService.TAG, "finishSceneService, sceneId=" + i2 + ",mServiceId= " + str2);
                BaseSceneService.this.finishByService();
            }

            @Override // com.coloros.sceneservice.manager.SubscribeServiceListener
            public void subscribeFailure() {
                LogUtils.d(BaseSceneService.TAG, "subscribeFailure:" + str);
            }

            @Override // com.coloros.sceneservice.manager.SubscribeServiceListener
            public void subscribeSuccess() {
                LogUtils.d(BaseSceneService.TAG, "subscribeSuccess:" + str);
            }
        });
    }

    public void onFinish() {
        LogUtils.d(TAG, "finish :" + this.mServiceId);
        this.mServiceListenter.onServiceDestroy(this.mServiceId);
        SceneManager.getInstance().unsubscribeServiceInWorkThread(this.mSceneId, this.mServiceId);
    }

    public void setServiceListenter(ServiceListener serviceListener) {
        this.mServiceListenter = serviceListener;
    }

    public String toString() {
        return getClass().getSimpleName() + "{mScenceId=" + this.mSceneId + ", mServiceId=" + this.mServiceId + AbstractJsonLexerKt.END_OBJ;
    }

    public static void finishBySelf(int i, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            LogUtils.d(TAG, "static finish :" + str);
            BaseSceneService service = ProcessorManager.getInstance().getProcessor(i).getService(str);
            if (service != null) {
                service.finishBySelf();
            }
        } catch (Exception e) {
            LogUtils.e(TAG, "static finishBySelf error", e);
        }
    }
}
