package com.oplus.aiunit.vision;

import android.app.Activity;
import com.heytap.health.settings.me.google.transfer.WearosTransferGuideActivity;
import com.heytap.health.watchpair.setting.wearos.transfer.WearosTransferActivity;
import com.oplus.aiunit.vision.k48;

/* loaded from: classes11.dex */
public class y06 implements k48.b, g22 {
    public static y06 d = new y06();
    public String a = "DevicePageRefreshHelper";
    public int b = k48.k().l() ? 1 : 0;
    public boolean c = false;

    public static y06 b() {
        return d;
    }

    @Override // com.oplus.aiunit.vision.k48.b
    public void a(int i) {
        gp4.d(this.a, "onChanged state:" + i);
        this.b = i;
        e();
    }

    public void c() {
        gp4.d(this.a, "init appForeGroundState:" + this.b);
        k48.k().g(this, true);
        lo4.businessApi.d(this);
    }

    public void d() {
        k48.k().p(this);
        lo4.businessApi.r(this);
    }

    public final void e() {
        gp4.d(this.a, "updateDevicePage appForeGroundState:" + this.b + " refresh:" + this.c);
        if (this.c) {
            this.c = false;
            if (this.b != 1) {
                gp4.d(this.a, "app is background,finish all");
                bt.j().i();
                return;
            }
            gp4.d(this.a, "updateDevicePage");
            Activity activityL = bt.j().l();
            if (activityL == null || !(WearosTransferGuideActivity.class.getSimpleName().equals(activityL.getClass().getSimpleName()) || WearosTransferActivity.class.getSimpleName().equals(activityL.getClass().getSimpleName()))) {
                u1.c().a("/app/MainActivity").withBoolean("from_oobe", true).withFlags(335544320).navigation();
                return;
            }
            gp4.d(this.a, "updateDevicePage,curr is transfer,not jump " + activityL.getClass().getSimpleName());
        }
    }

    @Override // com.oplus.aiunit.vision.g22
    public void onRefresh() {
        gp4.d(this.a, "onRefresh");
        this.c = true;
        e();
    }
}
