package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes10.dex */
public class irf {
    public final int a;
    public final int b;
    public final jp4.a c;

    public boolean a(MessageEvent messageEvent) {
        int i = this.a;
        if (i != -1 && i != messageEvent.getServiceId()) {
            return false;
        }
        int i2 = this.b;
        return i2 == -1 || i2 == messageEvent.getCommandId();
    }
}
