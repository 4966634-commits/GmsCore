package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanagerimpl.processor.DMLocalDeviceManager;
import com.heytap.health.watchpair.PairStateControl;
import com.heytap.health.watchpair.setting.ui.ConnectErrorActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class e21 extends jc1 {
    public String m;

    public class a extends yv0<List<UserDeviceInfo>> {
        public final /* synthetic */ String i;
        public final /* synthetic */ boolean j;
        public final /* synthetic */ BaseActivity k;

        public a(String str, boolean z, BaseActivity baseActivity) {
            this.i = str;
            this.j = z;
            this.k = baseActivity;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(List<UserDeviceInfo> list) {
            for (UserDeviceInfo userDeviceInfo : list) {
                if (userDeviceInfo.getDeviceUniqueId().equalsIgnoreCase(this.i)) {
                    gp4.a("BandOOBEOperator", "next: " + userDeviceInfo);
                    e21.this.m = userDeviceInfo.getModel();
                    if (this.j) {
                        e21.this.g(0, this.k, this.i);
                        return;
                    } else {
                        e21.this.n(this.k, 0, this.i);
                        return;
                    }
                }
            }
        }
    }

    public static class b {
        public static final e21 a = new e21();
    }

    public static /* synthetic */ List q(z2h z2hVar) {
        return (List) z2hVar.a(new ArrayList());
    }

    public static mt9 s() {
        return b.a;
    }

    @Override // com.oplus.aiunit.vision.mt9
    public void a(BaseActivity baseActivity, int i, String str, int i2, int i3) {
        if (g5d.g(str, i)) {
            Activity activityL = bt.j().l();
            boolean z = activityL != null && ConnectErrorActivity.class.getSimpleName().equals(activityL.getClass().getSimpleName());
            gp4.d("BandOOBEOperator", " receive message from watch，status = " + i);
            boolean zI = i();
            if (i == 0 && zI) {
                ((wdd) DMLocalDeviceManager.a.H().n().e0(new g98() { // from class: com.oplus.aiunit.vision.d21
                    @Override // com.oplus.aiunit.vision.g98
                    public final Object apply(Object obj) {
                        return e21.q((z2h) obj);
                    }
                }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(baseActivity))).subscribe(new a(str, z, baseActivity));
                return;
            }
            if (1 == i && zI) {
                gp4.d("BandOOBEOperator", "showInitSettingDialog()");
                if (z) {
                    g(1, baseActivity, str);
                } else {
                    n(baseActivity, 1, str);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jc1
    public void g(int i, BaseActivity baseActivity, String str) {
        gp4.d("BandOOBEOperator", "enterOOBE()");
        if (TextUtils.isEmpty(this.m)) {
            this.m = w56.c(str);
        }
        g5d.l(true);
        g5d.h(baseActivity, str);
        g5d.i(baseActivity, this.m);
        PairStateControl pairStateControl = (PairStateControl) u1.c().a("/watch/pair/PairStateControl").navigation();
        Intent intentE = g5d.e(str, this.m);
        intentE.putExtra("OOBE_STATUS", i);
        pairStateControl.D1(baseActivity, intentE);
    }

    public e21() {
    }
}
