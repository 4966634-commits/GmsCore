package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSUpgradeState;

/* loaded from: classes7.dex */
public class p5q extends e5q {
    public final /* synthetic */ q3q a;

    public p5q(q3q q3qVar) {
        this.a = q3qVar;
    }

    @Override // com.oplus.aiunit.vision.e5q
    public synchronized void h(saq saqVar, String str, int i, int i2) {
        try {
            vgd vgdVarL = this.a.L(str);
            if (LSUpgradeState.UpgradeSuccess.getValue() == i || LSUpgradeState.UpgradeFailure.getValue() == i) {
                q3q q3qVar = this.a;
                q3qVar.m(q3qVar.k("remove upgrade worker and listener >> " + str, 1));
                this.a.S(str);
                this.a.T(str);
                this.a.Q();
            }
            this.a.z(str, vgdVarL, LSUpgradeState.getUpgradeState(i), i2);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void i(String str, int i) {
        vgd vgdVarL = this.a.L(str);
        if (vgdVarL == null) {
            q3q q3qVar = this.a;
            q3qVar.m(q3qVar.l(str, "failed to callback upgrade progress,no listener." + str, com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
            return;
        }
        String str2 = str;
        if (i == 1 || ((i > 0 && i % 10 == 0) || i == 99)) {
            q3q q3qVar2 = this.a;
            b5q b5qVarL = q3qVar2.l(str2, "progress:" + i + "%；listener= true ", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true);
            str2 = str2;
            q3qVar2.m(b5qVarL);
        }
        vgdVarL.b(str2, i);
    }
}
