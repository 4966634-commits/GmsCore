package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class caq implements Runnable {
    public final /* synthetic */ u9q i;

    public caq(u9q u9qVar) {
        this.i = u9qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = "connection timeout message >> " + this.i.f;
        u9q u9qVar = this.i;
        u9qVar.m(u9qVar.l(u9qVar.g, str, com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
        this.i.H();
    }
}
