package com.heytap.device.sleep;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.heytap.device.sleep.SleepModeManager$initSleepSettingChangeReceiver$receiver$1;
import com.heytap.health.device_settings.health.SportHealthSetting;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/heytap/device/sleep/SleepModeManager$initSleepSettingChangeReceiver$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SleepModeManager$initSleepSettingChangeReceiver$receiver$1 extends BroadcastReceiver {
    public static final Unit b(String str) {
        SleepModeManager.a.B(SportHealthSetting.valueOf(str));
        return Unit.INSTANCE;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        final String stringExtra;
        if (intent == null || (stringExtra = intent.getStringExtra("type")) == null) {
            return;
        }
        SleepModeManager.a.o(new Function0() { // from class: com.oplus.aiunit.vision.m7j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SleepModeManager$initSleepSettingChangeReceiver$receiver$1.b(stringExtra);
            }
        });
    }
}
