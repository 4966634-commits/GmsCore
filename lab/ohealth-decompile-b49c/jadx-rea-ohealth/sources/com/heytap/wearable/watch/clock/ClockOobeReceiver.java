package com.heytap.wearable.watch.clock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplus.aiunit.vision.ka3;
import com.oplus.aiunit.vision.o75;
import com.oplus.aiunit.vision.xim;
import java.util.Locale;

/* loaded from: classes7.dex */
public class ClockOobeReceiver extends BroadcastReceiver {
    public static void a(Context context) {
        o75.a("OOBEReceiver", "registerSyncReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.op.smartwear.native.world.time.RECEIVER");
        LocalBroadcastManager.getInstance(context).registerReceiver(new ClockOobeReceiver(), intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            o75.a("OOBEReceiver", "onReceive() called with: action = [" + action + "]");
            if ("com.op.smartwear.native.world.time.RECEIVER".equals(action) && xim.y()) {
                ka3.a().b(1, Locale.getDefault().toLanguageTag());
            }
        }
    }
}
