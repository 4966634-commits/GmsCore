package com.heytap.health.watchpair.watchconnect;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.api.WatchPairService;
import com.heytap.health.devicemanager.processor.bean.DeviceTypeChoiceBean;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.tp5;
import com.oplus.aiunit.vision.vv4;
import java.util.HashMap;
import java.util.Map;

@Route(path = "/watch/WatchPairServiceImpl")
/* loaded from: classes2.dex */
public class WatchPairServiceImpl implements WatchPairService {
    public mz0 i;
    public final Map<String, String> j = new HashMap();
    public final BroadcastReceiver k = new b();

    public class a implements odd<Void> {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<Void> addVar) throws Exception {
            gp4.d("WatchPairSImpl", "send calorie goal to watch, is success is " + WatchPairServiceImpl.this.i.r(this.a));
        }
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null) {
                f2b.v("WatchPairSImpl", "receiver intent is null or empty!");
                return;
            }
            if (intent.getAction().equals("com.heytap.health.action_send_user_info_2_device")) {
                String strH = oea.h(intent, "USER_INFO_VALUE");
                f2b.c("WatchPairSImpl", "receiver send user info 2 device, data=" + strH);
                String currentConnectId = lo4.managerApi.getCurrentConnectId();
                if (TextUtils.isEmpty(currentConnectId)) {
                    f2b.o("WatchPairSImpl", "Device not connect, sync user info fail");
                    return;
                }
                String str = (String) WatchPairServiceImpl.this.j.get(currentConnectId);
                if (str != null && str.equals(strH)) {
                    f2b.o("WatchPairSImpl", "User info not change, no need sync");
                    return;
                }
                if (strH == null || strH.isEmpty() || strH.split(Consistents.CONTACT_DOS).length != 7) {
                    return;
                }
                String str2 = strH.split(Consistents.CONTACT_DOS)[0];
                int iG4 = WatchPairServiceImpl.this.g4(strH.split(Consistents.CONTACT_DOS)[1]);
                int iG42 = WatchPairServiceImpl.this.g4(strH.split(Consistents.CONTACT_DOS)[2]);
                int iG43 = WatchPairServiceImpl.this.g4(strH.split(Consistents.CONTACT_DOS)[3]);
                int iG44 = WatchPairServiceImpl.this.g4(strH.split(Consistents.CONTACT_DOS)[4]);
                long jH4 = WatchPairServiceImpl.this.h4(strH.split(Consistents.CONTACT_DOS)[5]);
                int iG45 = WatchPairServiceImpl.this.g4(strH.split(Consistents.CONTACT_DOS)[6]);
                if (iG4 >= 0 && iG42 >= 0) {
                    WatchPairServiceImpl.this.j.put(currentConnectId, strH);
                    mz0.h().p(str2, iG4, iG42, iG43, iG44, jH4, iG45);
                    return;
                }
                f2b.o("WatchPairSImpl", "send user info 2 device stop! height: " + iG4 + ", weight: " + iG42 + ", modifierTime:" + jH4);
            }
        }
    }

    private void f4() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.health.action_send_user_info_2_device");
        intentFilter.addAction("com.heytap.health.action_send_user_goal_info_2_device");
        orf.a(jf8.a(), this.k, intentFilter, 4);
    }

    @Override // com.heytap.health.devicemanager.api.WatchPairService
    public void K3(int i) {
        this.i.u(i);
    }

    public final int g4(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            f2b.g("WatchPairSImpl", "parseString2Int e = " + e.getMessage());
            return 0;
        }
    }

    public final long h4(String str) {
        try {
            return Long.parseLong(str);
        } catch (Exception e) {
            f2b.g("WatchPairSImpl", "parseString2Long e = " + e.getMessage());
            return 0L;
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.i = mz0.h();
        f4();
    }

    @Override // com.heytap.health.devicemanager.api.WatchPairService
    public void j(vv4<DeviceTypeChoiceBean> vv4Var) {
        tp5.a().j(vv4Var);
    }

    @Override // com.heytap.health.devicemanager.api.WatchPairService
    public void w1(int i) {
        gp4.d("WatchPairSImpl", "send calorie goal to watch");
        ocd.q(new a(i)).D0(mqh.d()).c();
    }
}
