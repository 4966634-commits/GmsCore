package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes10.dex */
public class ip2 {
    public final MessageEvent a;
    public final kjc b;
    public final int c;

    public ip2(MessageEvent messageEvent, int i, kjc kjcVar) {
        this.a = messageEvent;
        this.c = i;
        this.b = kjcVar;
    }

    public ip2(MessageEvent messageEvent, kjc kjcVar) {
        this(messageEvent, 8000, kjcVar);
    }
}
