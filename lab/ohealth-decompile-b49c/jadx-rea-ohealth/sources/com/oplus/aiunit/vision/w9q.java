package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class w9q implements Runnable {
    public final /* synthetic */ o8q i;

    public w9q(o8q o8qVar) {
        this.i = o8qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o8q o8qVar = this.i;
        o8qVar.m(o8qVar.l(null, "reset phone state:" + this.i.H, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        this.i.H = 0;
    }
}
