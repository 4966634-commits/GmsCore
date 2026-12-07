package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;

/* loaded from: classes2.dex */
public class txo extends oxo {
    public String c;
    public String d = "";

    @Override // com.oplus.aiunit.vision.qg1
    public void j(Intent intent) {
        if (intent == null) {
            return;
        }
        this.c = intent.getStringExtra("currentMac");
        this.d = gvo.a();
        hnp.a("WatchFaceOverViewPresenter", "[initArguments] --> mOperateMacAddress=" + this.c);
    }

    @Override // com.oplus.aiunit.vision.qg1
    public void k(Bundle bundle) {
    }

    @Override // com.oplus.aiunit.vision.oxo
    public void p() {
        d1h.d().b();
    }

    @Override // com.oplus.aiunit.vision.oxo
    public void q(BaseWatchFaceBean baseWatchFaceBean, eli<Boolean> eliVar) {
        t51 t51VarD = rnp.j().d();
        if (t51VarD != null) {
            t51VarD.f().a(baseWatchFaceBean, eliVar);
        } else {
            hnp.g("WatchFaceOverViewPresenter", "[setCurrentSelectWatchFace] --> no dataManager");
        }
    }

    @Override // com.oplus.aiunit.vision.oxo
    public void r() {
        String str = this.c;
        if (str == null || lo4.managerApi.isConnected(str)) {
            g7l.a(6, 2);
            j8m.c().h(this.d);
        } else {
            g7l.a(2, 2);
            hnp.b("WatchFaceOverViewPresenter", "[syncWatchFaceData] --> current operate watch  is not connected");
        }
    }

    public String s() {
        hnp.a("WatchFaceOverViewPresenter", "[getDeviceMac] --> " + this.d);
        return this.d;
    }
}
