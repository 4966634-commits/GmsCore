package com.coloros.sceneservice.manager;

import android.os.Bundle;
import android.text.TextUtils;
import com.coloros.sceneservice.manager.BaseSceneService;
import com.coloros.sceneservice.utils.ControlDataUtils;
import com.coloros.sceneservice.utils.LogUtils;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class BaseSceneClientProcessor {
    private static final String TAG = "BaseSceneClientProcessor";
    private int mSceneId;
    protected Map<String, BaseSceneService> mServiceMap = new HashMap();

    private BaseSceneService getService(Bundle bundle) {
        boolean z;
        String serviceId = ControlDataUtils.getServiceId(bundle);
        LogUtils.i(TAG, "getService:" + serviceId);
        if (TextUtils.isEmpty(serviceId)) {
            return null;
        }
        BaseSceneService baseSceneServiceCreateService = this.mServiceMap.get(serviceId);
        if (baseSceneServiceCreateService == null) {
            baseSceneServiceCreateService = SceneObjectFactory.getObjectFactory().createService(this.mSceneId, serviceId);
            if (baseSceneServiceCreateService == null) {
                LogUtils.w(TAG, "getService:" + serviceId + " return null!");
                return null;
            }
            this.mServiceMap.put(serviceId, baseSceneServiceCreateService);
            z = true;
        } else {
            z = bundle.getBoolean(ControlDataUtils.SILENCE_SHOW, false);
        }
        if (z) {
            subscribeService(baseSceneServiceCreateService, bundle);
        }
        if (baseSceneServiceCreateService.getServiceListener() == null) {
            baseSceneServiceCreateService.setServiceListenter(new BaseSceneService.ServiceListener() { // from class: com.coloros.sceneservice.manager.BaseSceneClientProcessor.1
                @Override // com.coloros.sceneservice.manager.BaseSceneService.ServiceListener
                public void onServiceDestroy(String str) {
                    BaseSceneService baseSceneService = BaseSceneClientProcessor.this.mServiceMap.get(str);
                    BaseSceneClientProcessor.this.mServiceMap.remove(str);
                    SceneObjectFactory.getObjectFactory().leakCanaryWatch(baseSceneService);
                    if (BaseSceneClientProcessor.this.mServiceMap.isEmpty()) {
                        ProcessorManager.getInstance().destroyProcessor(BaseSceneClientProcessor.this.mSceneId);
                        BaseSceneClientProcessor.this.destroy();
                    }
                }
            });
        }
        return baseSceneServiceCreateService;
    }

    private void subscribeService(BaseSceneService baseSceneService, Bundle bundle) {
        LogUtils.i(TAG, "subscribeService");
        baseSceneService.onCreate(this.mSceneId, bundle.getString("serviceId"), bundle);
    }

    public void destroy() {
    }

    public final int getSceneId() {
        return this.mSceneId;
    }

    public void handleBundle(Bundle bundle) {
        BaseSceneService service;
        LogUtils.d(TAG, "handleBundle");
        if (bundle == null || (service = getService(bundle)) == null) {
            return;
        }
        service.handleBundle(bundle);
    }

    public final void setSceneId(int i) {
        this.mSceneId = i;
    }

    public String toString() {
        return "AbsSceneClientProcessor{mSceneId=" + this.mSceneId + ", mServiceMap=" + this.mServiceMap + AbstractJsonLexerKt.END_OBJ;
    }

    public BaseSceneService getService(String str) {
        return this.mServiceMap.get(str);
    }
}
