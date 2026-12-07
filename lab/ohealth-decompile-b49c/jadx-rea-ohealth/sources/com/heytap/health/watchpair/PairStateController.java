package com.heytap.health.watchpair;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.bandpair.setting.SetLocationPermissionActivity;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import com.heytap.health.watchpair.clause.ClauseActivity;
import com.heytap.health.watchpair.setting.ui.ConnectErrorActivity;
import com.heytap.health.watchpair.setting.ui.OobePermissionActivity;
import com.heytap.health.watchpair.setting.ui.SetNotificationPermissionActivity;
import com.heytap.health.watchpair.watchconnect.pair.common.datacommon.HandSettingActivity;
import com.heytap.health.wearos.SetupNavigator;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fsa;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nxn;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ur5;
import java.lang.ref.WeakReference;
import java.security.InvalidParameterException;
import kotlin.jvm.functions.Function1;

@Route(path = "/watch/pair/PairStateControl")
/* loaded from: classes2.dex */
public class PairStateController implements PairStateControl {
    public WeakReference<Context> i;
    public String j = null;

    public final void B3(Class<?> cls, String str, boolean z) {
        WeakReference<Context> weakReference = this.i;
        if (weakReference == null || weakReference.get() == null) {
            f2b.v("PairStateController", "mContextRef is null");
            return;
        }
        Context context = this.i.get();
        Intent intent = new Intent(context, cls);
        intent.setFlags(603979776);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("device_model", str);
        if (!TextUtils.isEmpty("")) {
            intent.putExtra("pair_ssoid", "");
            intent.putExtra("device_pair_type", "type_family");
        }
        context.startActivity(intent);
        ConnectErrorActivity.R();
    }

    @Override // com.heytap.health.watchpair.PairStateControl
    public void D1(Context context, Intent intent) {
        if (context == null) {
            throw new InvalidParameterException("activity cannot be null");
        }
        this.i = new WeakReference<>(context);
        if (intent != null) {
            this.j = oea.h(intent, "NEXT_ROUTER_PATH");
            int iE = oea.e(intent, "OOBE_STATUS", -1);
            String strH = oea.h(intent, "device_model");
            if (TextUtils.isEmpty(strH)) {
                strH = g5d.d(context);
            }
            String strH2 = oea.h(intent, "device_address");
            f2b.o("PairStateController", "handlePairState,status=" + iE + "   deviceModel=" + strH);
            if (((Boolean) ur5.e(strH).a(new Function1() { // from class: com.oplus.aiunit.vision.i7e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((DeviceModel) obj).F7());
                }
            })).booleanValue() && (iE == 0 || iE == 1)) {
                g4(context, strH2, strH);
                if (iE == 1) {
                    J2(ClauseActivity.class, strH);
                    return;
                }
                Intent intent2 = new Intent(context, (Class<?>) PairGuideActivity.class);
                intent2.setFlags(335544320);
                intent2.putExtra("device_address", strH2);
                intent2.putExtra("device_model", strH);
                context.startActivity(intent2);
                return;
            }
            if (-1 != iE) {
                g4(context, strH2, strH);
                f4(iE, strH2, strH);
                return;
            }
        }
        nxn.a(context).a(0, intent);
    }

    public final void J2(Class<?> cls, String str) {
        B3(cls, str, false);
    }

    public final void e4(int i, String str, String str2) {
        WeakReference<Context> weakReference = this.i;
        if (weakReference == null || weakReference.get() == null) {
            f2b.v("PairStateController", "mContextRef is null");
            return;
        }
        this.i.get();
        if (i == 11 || i == 20) {
            J2(ClauseActivity.class, str2);
            return;
        }
        if (i == 22) {
            J2(SetLocationPermissionActivity.class, str2);
            return;
        }
        if (i == 30) {
            J2(OobePermissionActivity.class, str2);
            return;
        }
        if (i == 52) {
            J2(gjd.c(str2).A4(), str2);
            return;
        }
        if (i == 33) {
            J2(SetNotificationPermissionActivity.class, str2);
            return;
        }
        if (i != 34) {
            switch (i) {
            }
            return;
        }
        J2(HandSettingActivity.class, str2);
    }

    public final void f4(int i, String str, String str2) {
        WeakReference<Context> weakReference = this.i;
        if (weakReference == null || weakReference.get() == null) {
            f2b.v("PairStateController", "mContextRef is null");
            return;
        }
        Context context = this.i.get();
        int iB = g5d.b(context, str);
        f2b.o("PairStateController", "handleState,watchState=" + i + ",phoneState=" + iB + ", mac:" + d7b.a(str));
        if (iB < 11) {
            g5d.k(context, str, i);
            iB = i;
        }
        if (!((Boolean) ur5.e(str2).a(new fsa())).booleanValue()) {
            e4(iB, str, str2);
            return;
        }
        Activity activityL = bt.j().l();
        boolean z = activityL != null && ConnectErrorActivity.class.getSimpleName().equals(activityL.getClass().getSimpleName());
        boolean zG = SetupNavigator.i(context).getCurrIsTransfer();
        f2b.o("PairStateController", "handleState wearos4 topIsConnectError:" + z + " watchState:" + i + " currIsTransfer:" + zG);
        if (z && i > 11) {
            ConnectErrorActivity.R();
            return;
        }
        Intent intent = new Intent(context, (Class<?>) PairGuideActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("device_address", str);
        intent.putExtra("device_model", str2);
        intent.putExtra("device_skip_pair", true);
        intent.putExtra("device_pair_transfer", zG);
        context.startActivity(intent);
    }

    public final void g4(Context context, String str, String str2) {
        g5d.l(true);
        g5d.h(context, str);
        g5d.i(context, str2);
        lo4.managerApi.disableTryConnect(true, "prepareEnterOOBE");
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
