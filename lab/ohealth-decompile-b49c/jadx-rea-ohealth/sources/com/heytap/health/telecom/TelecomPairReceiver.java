package com.heytap.health.telecom;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.vmm;

/* loaded from: classes11.dex */
public class TelecomPairReceiver extends BroadcastReceiver {
    public static void a(Context context) {
        f2b.o("TelHealth.TelecomPairReceiver", "registerLocalReceiver() called");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.op.smartwear.public.wearable.RECEIVER");
        intentFilter.addAction("com.op.smartwear.public.wearable.PERMISSION_RECEIVER");
        LocalBroadcastManager.getInstance(context).registerReceiver(new TelecomPairReceiver(), intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    @SuppressLint({"CheckResult"})
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            f2b.o("TelHealth.TelecomPairReceiver", "onReceive() called with: action = [" + action + "]");
            if ("com.op.smartwear.public.wearable.RECEIVER".equals(action)) {
                if (intent.getIntExtra("server_action_detail", 0) == 23) {
                    vmm.b(context);
                }
            } else if ("com.op.smartwear.public.wearable.PERMISSION_RECEIVER".equals(action) && "permission_group_phone".equals(oea.h(intent, "wearable_permission_group"))) {
                vmm.b(context);
            }
        }
    }
}
