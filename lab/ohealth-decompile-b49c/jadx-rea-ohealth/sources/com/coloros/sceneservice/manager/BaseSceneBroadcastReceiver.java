package com.coloros.sceneservice.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.coloros.sceneservice.utils.LogUtils;

/* loaded from: classes9.dex */
public class BaseSceneBroadcastReceiver extends BroadcastReceiver {
    private static final String TAG = "BaseSceneBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            BroadcastReceiverHelper.parseSceneIntent(intent);
        } catch (Exception e) {
            LogUtils.e(TAG, "parseSceneIntent error", e);
        }
    }
}
