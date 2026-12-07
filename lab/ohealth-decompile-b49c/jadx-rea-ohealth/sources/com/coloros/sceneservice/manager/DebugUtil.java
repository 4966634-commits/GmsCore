package com.coloros.sceneservice.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.coloros.sceneservice.utils.LogUtils;

/* loaded from: classes9.dex */
class DebugUtil {
    private static final String DEBUG_TYPE = "scene_sdk_debug";
    public static final String SERVICELOG = "servicelog";

    public static class Holder {
        private static DebugUtil sInstance = new DebugUtil();

        private Holder() {
        }
    }

    public static DebugUtil getInstance() {
        return Holder.sInstance;
    }

    public void register(Context context) {
        if (LogUtils.isCanDebugApp) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(DEBUG_TYPE);
            context.registerReceiver(new BroadcastReceiver() { // from class: com.coloros.sceneservice.manager.DebugUtil.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context2, Intent intent) {
                    String action = intent.getAction();
                    action.getClass();
                    if (action.equals(DebugUtil.DEBUG_TYPE)) {
                        String stringExtra = intent.getStringExtra("type");
                        stringExtra.getClass();
                        if (stringExtra.equals(DebugUtil.SERVICELOG)) {
                            SceneManager.getInstance().logInfo();
                            ProcessorManager.getInstance().logInfo();
                        }
                    }
                }
            }, intentFilter);
        }
    }
}
