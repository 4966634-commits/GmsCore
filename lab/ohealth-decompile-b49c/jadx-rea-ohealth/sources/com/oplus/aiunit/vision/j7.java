package com.oplus.aiunit.vision;

import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes7.dex */
public abstract class j7 extends e6 {
    public j7() {
        ffd.b().d(this);
    }

    @Override // com.oplus.aiunit.vision.e6
    public void l(Object obj) {
        fjm.a(this + "  onComplete  ======>>");
    }

    @Override // com.oplus.aiunit.vision.e6
    public void m(Throwable th) {
        fjm.c(this + "  onError --> " + n9o.a(th));
    }

    public final void s(MessageEvent messageEvent) {
        if (messageEvent == null) {
            fjm.c(toString() + " --> doRequestMessage messageEvent is null, only regest Courier >>>>>");
            return;
        }
        lo4.devicePrimary.messageApi.b(messageEvent);
        fjm.a(toString() + " --> doRequestMessage --> ");
    }
}
