package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes7.dex */
public class iaq extends Handler {
    public final /* synthetic */ u9q a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iaq(u9q u9qVar, Looper looper) {
        super(looper);
        this.a = u9qVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.a.r(message);
    }
}
