package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jp4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes8.dex */
public class jrf {
    public final int a;
    public final int b;
    public final jp4.a c;

    public jrf(jp4.a aVar) {
        this.c = aVar;
        this.a = -1;
        this.b = -1;
    }

    public boolean a(MessageEvent messageEvent) {
        int i = this.a;
        if (i != -1 && i != messageEvent.getServiceId()) {
            return false;
        }
        int i2 = this.b;
        return i2 == -1 || i2 == messageEvent.getCommandId();
    }

    public jrf(jp4.a aVar, int i, int i2) {
        this.c = aVar;
        this.a = i;
        this.b = i2;
    }
}
