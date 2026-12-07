package com.heytap.device.data.sporthealth.receive;

import androidx.annotation.NonNull;
import com.heytap.device.data.sporthealth.receive.o;
import com.heytap.device.sleep.SleepModeManager;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public class t implements o {
    @Override // com.heytap.device.data.sporthealth.receive.o
    public List<o.a> U9() {
        return Arrays.asList(o.a.a(5, 73), o.a.a(5, 79), o.a.a(5, 74), o.a.a(5, 204), o.a.a(5, 209), o.a.a(5, 205));
    }

    @Override // com.oplus.aiunit.vision.jp4.a
    public void onMessageReceived(@NonNull String str, @NonNull MessageEvent messageEvent) {
        SleepModeManager.a.x(messageEvent);
    }
}
