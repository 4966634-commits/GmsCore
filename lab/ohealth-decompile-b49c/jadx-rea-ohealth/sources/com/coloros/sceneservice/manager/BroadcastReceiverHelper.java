package com.coloros.sceneservice.manager;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.coloros.sceneservice.utils.LogUtils;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes9.dex */
public class BroadcastReceiverHelper {
    private static final String ACTION_POLICY_SCENE = "coloros.intent.action.POLICY_SCENE";
    private static final String EXTRA_SCENE_ID = "sceneId";
    public static final String KEY_BUNDLE_LIST = "_list";
    private static final String TAG = "BroadcastReceiverHelper";
    private static ExecutorService singleThread = Executors.newSingleThreadExecutor();

    public static void parseSceneIntent(final Intent intent) {
        singleThread.execute(new Runnable() { // from class: com.coloros.sceneservice.manager.BroadcastReceiverHelper.1
            @Override // java.lang.Runnable
            public void run() {
                Intent intent2 = intent;
                if (intent2 == null) {
                    return;
                }
                String action = intent2.getAction();
                if (BroadcastReceiverHelper.ACTION_POLICY_SCENE.equals(action)) {
                    SceneManager.getInstance().bindSceneManagerService();
                    String stringExtra = intent.getStringExtra(BroadcastReceiverHelper.EXTRA_SCENE_ID);
                    if (TextUtils.isEmpty(stringExtra)) {
                        LogUtils.w(BroadcastReceiverHelper.TAG, "onReceive: sceneid is empty");
                        return;
                    }
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        LogUtils.w(BroadcastReceiverHelper.TAG, "onReceive: sceneData is null!");
                        return;
                    }
                    String[] strArrSplit = stringExtra.split(Consistents.CONTACT_DOS);
                    if (strArrSplit.length <= 0) {
                        return;
                    }
                    LogUtils.d(BroadcastReceiverHelper.TAG, "onReceive: action = " + action + "  sceneId:" + stringExtra + "  bundle:" + extras);
                    for (String str : strArrSplit) {
                        ArrayList<Parcelable> parcelableArrayList = extras.getParcelableArrayList(str + BroadcastReceiverHelper.KEY_BUNDLE_LIST);
                        if (parcelableArrayList != null) {
                            for (Parcelable parcelable : parcelableArrayList) {
                                try {
                                    SceneInfo sceneInfo = new SceneInfo(Integer.parseInt(str));
                                    if (parcelable != null) {
                                        sceneInfo.setPolicyData((Bundle) parcelable);
                                    }
                                    try {
                                        LogUtils.i(BroadcastReceiverHelper.TAG, "SceneInfo:" + sceneInfo);
                                        ProcessorManager.getInstance().submitSceneTask(sceneInfo);
                                        LogUtils.i(BroadcastReceiverHelper.TAG, "handle sceneInfo end:");
                                    } catch (Exception e) {
                                        LogUtils.w(BroadcastReceiverHelper.TAG, "handleSceneChangeForBroadcastInWorkThread error e =" + e.getMessage() + ",info =" + sceneInfo);
                                    }
                                } catch (Exception e2) {
                                    LogUtils.e(BroadcastReceiverHelper.TAG, "", e2);
                                }
                            }
                        }
                    }
                }
            }
        });
    }
}
