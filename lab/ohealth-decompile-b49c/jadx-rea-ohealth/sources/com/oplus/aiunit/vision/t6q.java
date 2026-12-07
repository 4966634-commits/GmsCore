package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSConnectState;

/* loaded from: classes7.dex */
public class t6q extends rgd {
    public final /* synthetic */ l6q a;

    public t6q(l6q l6qVar) {
        this.a = l6qVar;
    }

    @Override // com.oplus.aiunit.vision.rgd
    public void a(String str, int i, p2 p2Var) {
        if (p2Var == null || !(p2Var instanceof p4)) {
            return;
        }
        String str2 = "upload done=" + ((p4) p2Var).l();
        l6q l6qVar = this.a;
        l6qVar.m(l6qVar.j(str, str2, com.lifesense.plugin.ble.b.a.a.Callback_Message, null, true));
        l6q l6qVar2 = this.a;
        l6qVar2.x(l6qVar2.f);
        this.a.b();
    }

    @Override // com.oplus.aiunit.vision.rgd
    public void c(String str, LSConnectState lSConnectState) {
        if (LSConnectState.ConnectSuccess != lSConnectState) {
            this.a.s(str);
        }
    }
}
