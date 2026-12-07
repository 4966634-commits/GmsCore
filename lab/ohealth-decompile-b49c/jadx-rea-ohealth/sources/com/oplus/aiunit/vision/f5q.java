package com.oplus.aiunit.vision;

import com.lifesense.plugin.ble.data.LSConnectState;
import com.lifesense.plugin.ble.data.LSErrorCode;
import com.lifesense.plugin.ble.data.LSUpgradeState;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes7.dex */
public class f5q extends e5q {
    public final /* synthetic */ q3q a;

    public f5q(q3q q3qVar) {
        this.a = q3qVar;
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void f(ao1 ao1Var) throws Throwable {
        if (ao1Var == null || ao1Var.a() == null) {
            return;
        }
        this.a.u(ao1Var);
    }

    @Override // com.oplus.aiunit.vision.e5q
    public void p() throws Throwable {
        if (this.a.i == null && this.a.i.size() == 0) {
            return;
        }
        Set<String> setKeySet = this.a.i.keySet();
        ArrayList<String> arrayList = new ArrayList();
        for (String str : setKeySet) {
            saq saqVarF = this.a.F(str);
            if (saqVarF == null || LSConnectState.ConnectSuccess != saqVarF.h()) {
                if (((vgd) this.a.i.get(str)) != null) {
                    q3q q3qVar = this.a;
                    q3qVar.m(q3qVar.j(str, "failed to upgrade device,scan timeout...", com.lifesense.plugin.ble.b.a.a.Upgrade_Message, null, true));
                    arrayList.add(str);
                }
            }
        }
        if (arrayList.size() > 0) {
            for (String str2 : arrayList) {
                vgd vgdVarT = this.a.T(str2);
                this.a.S(str2);
                this.a.z(str2, vgdVarT, LSUpgradeState.UpgradeFailure, LSErrorCode.ScanTimeout.getCode());
            }
        }
        if (this.a.h == null || this.a.h.size() == 0) {
            q3q q3qVar2 = this.a;
            q3qVar2.m(q3qVar2.j(null, "cancel upgrade scan timeout...", com.lifesense.plugin.ble.b.a.a.Scan_Message, null, true));
            kaq.s().f0();
            kaq.s().V();
        }
    }
}
