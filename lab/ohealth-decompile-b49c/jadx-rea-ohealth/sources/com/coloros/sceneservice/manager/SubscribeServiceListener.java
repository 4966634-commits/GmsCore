package com.coloros.sceneservice.manager;

import android.os.Bundle;
import com.coloros.sceneservice.manager.SceneManager;

/* loaded from: classes9.dex */
public interface SubscribeServiceListener {
    void executeMethodByService(int i, String str, String str2, Bundle bundle, SceneManager.IMethodCallBack iMethodCallBack);

    void finishSceneService(int i, String str);

    void subscribeFailure();

    void subscribeSuccess();
}
