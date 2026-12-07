package com.oplus.aiunit.vision;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.health.watchpair.clause.ClauseActivity;
import com.heytap.health.watchpair.oversea.ui.DeviceTypeChoiceActivity;
import com.heytap.health.watchpair.oversea.ui.NodeListPairActivity;
import com.heytap.health.watchpair.setting.ui.BackgroundPermissionGuideNoCActivity;
import com.heytap.health.watchpair.watchconnect.pair.common.datacommon.HandSettingActivity;

/* loaded from: classes2.dex */
public class pxn implements qx9 {
    public Context a;

    public pxn(Context context) {
        this.a = context;
    }

    @Override // com.oplus.aiunit.vision.qx9
    public void a(int i, Intent intent) {
        gp4.d("UIControllerOverseaImpl", "[onNext] state:" + i);
        if (intent == null) {
            intent = new Intent();
        }
        if (i == 0) {
            String stringExtra = intent.getStringExtra("device_address");
            String stringExtra2 = intent.getStringExtra("device_model");
            gp4.a("UIControllerOverseaImpl", "[onNext] deviceMac:" + stringExtra);
            if (TextUtils.isEmpty(stringExtra)) {
                dxg.h("610120", "1");
                d(intent);
                return;
            } else {
                dxg.h("610120", "0");
                intent.putExtras(g5d.e(stringExtra, stringExtra2));
                g(intent);
                return;
            }
        }
        if (i != 100) {
            if (i == 110) {
                e();
                return;
            }
            if (i == 126) {
                i(intent);
                return;
            }
            if (i == 145) {
                f(intent);
                return;
            }
            if (i == 155) {
                h(intent);
                return;
            }
            if (i != 113) {
                if (i == 114) {
                    j();
                    return;
                } else if (i == 165) {
                    b(intent);
                    return;
                } else {
                    if (i != 166) {
                        return;
                    }
                    BackgroundPermissionGuideNoCActivity.ra(this.a);
                    return;
                }
            }
        }
        g(intent);
    }

    public final void b(Intent intent) {
        u1.c().a("/app/MainActivity").withFlags(67108864).addFlags(268435456).withBoolean("from_oobe", true).withString("oobe_node_id", intent.getStringExtra("device_address")).navigation();
    }

    public final void c(Intent intent) {
        intent.setClass(this.a, DeviceTypeChoiceActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        zs.a(this.a, intent);
    }

    public final void d(Intent intent) {
        if (TextUtils.isEmpty(intent.getStringExtra("connected_pair_node"))) {
            c(intent);
        } else {
            g(intent);
        }
    }

    public final void e() {
        al0.c();
    }

    public final void f(Intent intent) {
        intent.setClass(this.a, HandSettingActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        zs.a(this.a, intent);
    }

    public final void g(Intent intent) {
        intent.setClass(this.a, NodeListPairActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        zs.a(this.a, intent);
    }

    public final void h(Intent intent) {
        intent.setClass(this.a, gjd.c(intent.getStringExtra("device_model")).A4());
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        zs.a(this.a, intent);
    }

    public final void i(Intent intent) {
        intent.setClass(this.a, ClauseActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        zs.a(this.a, intent);
    }

    public final void j() {
        try {
            Intent intent = new Intent();
            intent.setPackage("com.google.android.wearable.app");
            intent.setAction("com.android.setupwizard.PARTNER_SETUP");
            intent.setFlags(335544320);
            this.a.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            gp4.b("UIControllerOverseaImpl", "[jumpToGoogleStore] activity not found");
        }
    }
}
