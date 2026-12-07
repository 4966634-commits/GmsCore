package com.oplus.aiunit.vision;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes3.dex */
public final class skq extends tgr {
    public final /* synthetic */ d7h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public skq(d7h d7hVar, Looper looper) {
        super(looper);
        this.b = d7hVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        d7h.g(this.b, message);
    }
}
