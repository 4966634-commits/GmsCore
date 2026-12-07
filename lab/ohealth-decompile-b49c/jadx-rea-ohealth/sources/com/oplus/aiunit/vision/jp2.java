package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes8.dex */
public class jp2 {
    public final MessageEvent a;
    public final jjc b;
    public final int c;

    public jp2(MessageEvent messageEvent, int i, jjc jjcVar) {
        this.a = messageEvent;
        this.c = i;
        this.b = jjcVar;
    }

    public jp2(MessageEvent messageEvent, jjc jjcVar) {
        this(messageEvent, 8000, jjcVar);
    }
}
