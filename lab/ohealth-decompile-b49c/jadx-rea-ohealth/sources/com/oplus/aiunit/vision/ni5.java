package com.oplus.aiunit.vision;

import androidx.work.impl.background.systemalarm.DelayMetCommandHandler;

/* loaded from: classes9.dex */
public final /* synthetic */ class ni5 implements Runnable {
    public final /* synthetic */ DelayMetCommandHandler i;

    public /* synthetic */ ni5(DelayMetCommandHandler delayMetCommandHandler) {
        this.i = delayMetCommandHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.i.startWork();
    }
}
