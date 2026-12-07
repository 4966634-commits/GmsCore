package com.oplus.aiunit.vision;

import android.os.Message;

/* loaded from: classes7.dex */
public class qaq implements Runnable {
    public final /* synthetic */ kaq i;

    public qaq(kaq kaqVar) {
        this.i = kaqVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.i.u == null || !p6q.p().M()) {
            return;
        }
        m5q.c(this, "restart scan,pauses time:" + (this.i.F0() / 1000) + " s", 2);
        Message messageObtainMessage = this.i.u.obtainMessage();
        messageObtainMessage.arg1 = 1;
        this.i.u.sendMessage(messageObtainMessage);
    }
}
