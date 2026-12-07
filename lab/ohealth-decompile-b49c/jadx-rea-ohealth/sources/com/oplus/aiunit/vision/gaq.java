package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSConnectState;

/* loaded from: classes7.dex */
public class gaq implements Runnable {
    public final /* synthetic */ u9q i;

    public gaq(u9q u9qVar) {
        this.i = u9qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (LSConnectState.ConnectSuccess == this.i.h) {
            u9q u9qVar = this.i;
            u9qVar.m(u9qVar.l(u9qVar.f, "unhandle discover services timeout...", com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
            return;
        }
        String str = "discover services timeout message >> " + this.i.f;
        u9q u9qVar2 = this.i;
        u9qVar2.m(u9qVar2.l(u9qVar2.g, str, com.lifesense.plugin.ble.b.a.a.Operating_Msg, null, true));
        this.i.q = true;
        this.i.H();
    }
}
