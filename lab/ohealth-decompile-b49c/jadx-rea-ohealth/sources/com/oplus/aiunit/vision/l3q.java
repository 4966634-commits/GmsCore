package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSManagerStatus;

/* loaded from: classes7.dex */
public class l3q extends e5q {
    public final /* synthetic */ vpa a;

    public l3q(vpa vpaVar) {
        this.a = vpaVar;
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void g(p3q p3qVar, LSManagerStatus lSManagerStatus) throws Throwable {
        if (p3qVar == null) {
            return;
        }
        if (p3qVar instanceof a6q) {
            this.a.E(lSManagerStatus, "from LSPairControler");
            kaq.s().b0();
        } else if (p3qVar instanceof q3q) {
            this.a.E(lSManagerStatus, "from LSOtaControler");
        }
    }
}
