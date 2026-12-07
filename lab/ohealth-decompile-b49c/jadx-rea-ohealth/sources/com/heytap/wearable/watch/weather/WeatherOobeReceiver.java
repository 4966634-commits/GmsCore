package com.heytap.wearable.watch.weather;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes7.dex */
public class WeatherOobeReceiver extends BroadcastReceiver {
    public static void a(Context context) {
        f2b.c("HtWeather_OOBEReceiver", "registerSyncReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.op.smartwear.native.weather.RECEIVER");
        LocalBroadcastManager.getInstance(context).registerReceiver(new WeatherOobeReceiver(), intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            String action = intent.getAction();
            f2b.c("HtWeather_OOBEReceiver", "onReceive() called with: action = [" + action + "]");
            if ("com.op.smartwear.native.weather.RECEIVER".equals(action)) {
                WeatherTransportApi.k();
            }
        }
    }
}
