package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class w5q implements Runnable {
    public final /* synthetic */ l5q i;

    public w5q(l5q l5qVar) {
        this.i = l5qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.i.g == null) {
            return;
        }
        String str = "try to connect next device=" + this.i.g.e();
        l5q l5qVar = this.i;
        l5qVar.m(l5qVar.l(l5qVar.g.e(), str, com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
        l5q l5qVar2 = this.i;
        l5qVar2.u(l5qVar2.g);
    }
}
