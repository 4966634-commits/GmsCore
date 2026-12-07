package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSConnectState;

/* loaded from: classes7.dex */
public class r8q implements Runnable {
    public final /* synthetic */ e6q i;

    public r8q(e6q e6qVar) {
        this.i = e6qVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str = "#onConnectionnTimeout,count=" + this.i.E + "; mac=" + this.i.f + "; state=" + this.i.h;
        e6q e6qVar = this.i;
        e6qVar.m(e6qVar.j(null, str, com.lifesense.plugin.ble.b.a.a.Warning_Message, null, true));
        if (this.i.h == LSConnectState.ConnectSuccess) {
            return;
        }
        this.i.H();
    }
}
