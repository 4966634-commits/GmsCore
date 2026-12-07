package com.coloros.sceneservice.manager;

import android.content.Context;
import com.coloros.sceneservice.utils.LogUtils;

/* loaded from: classes9.dex */
public class SceneSDKInit {
    private static final String TAG = "SceneServiceInit";

    public static void init(Context context, SceneObjectFactory sceneObjectFactory) {
        try {
            LogUtils.HEAD += context.getPackageName().split("\\.")[r0.length - 1] + ".";
        } catch (Exception e) {
            LogUtils.e(TAG, "init", e);
        }
        DebugUtil.getInstance().register(context);
        SceneManager.getInstance().init(context);
        SceneObjectFactory.setObjectFactory(sceneObjectFactory);
    }
}
