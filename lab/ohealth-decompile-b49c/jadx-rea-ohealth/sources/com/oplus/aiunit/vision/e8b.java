package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.NonNull;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.base.step.StepService;
import com.heytap.health.devicemanager.api.TryConnectAutoService;
import com.heytap.health.devicemanager.api.WatchPairService;
import com.heytap.health.home.PrivacyStateSyncService;
import com.heytap.health.main.MainActivity;
import com.heytap.health.network.core.BaseResponse;
import java.util.HashMap;
import java.util.TimeZone;

/* loaded from: classes10.dex */
public class e8b implements a8b {
    public MainActivity i;
    public PrivacyStateSyncService k;
    public WatchPairService l;
    public TryConnectAutoService j = (TryConnectAutoService) u1.c().a("/devicesetting/TryConnectAutoService").navigation();
    public StepService m = (StepService) u1.c().a("/sports/step").navigation();
    public BroadcastReceiver n = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            f2b.c("MainPresenter", "onReceive syncCloudData");
            e8b.this.m.O3();
        }
    }

    public interface b {
        @x1e("v1/c2s/mobile/terminal/uploadUserMobileTerminalInfo")
        ocd<BaseResponse> a(@gy1 Object obj);
    }

    public e8b(@NonNull MainActivity mainActivity) {
        this.i = mainActivity;
        mainActivity.cb(this);
        u1.c().e(this);
        this.k = (PrivacyStateSyncService) u1.c().a("/home/privacyStateSync").navigation();
        this.l = (WatchPairService) u1.c().a("/watch/WatchPairServiceImpl").navigation();
        y06.b().c();
    }

    public static /* synthetic */ void u(BaseResponse baseResponse) {
        f2b.c("MainPresenter", "uploadUserMobileTerminalInfo---getErrorCode: " + baseResponse.getErrorCode());
        hnh.m(LaunchConstant.OOBE_NAME).A("uploadUserMobileTerminalInfo", System.currentTimeMillis());
    }

    @Override // com.oplus.aiunit.vision.a8b
    public void H() {
        this.m.j2(this.i);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.health.action_sync_total_sport_data");
        orf.a(this.i, this.n, intentFilter, 4);
    }

    @SuppressLint({"CheckResult"})
    public final void O() {
        long jR = hnh.m(LaunchConstant.OOBE_NAME).r("uploadUserMobileTerminalInfo", -1L);
        if (jR == -1 || System.currentTimeMillis() - jR >= 86400000) {
            HashMap map = new HashMap();
            map.put("mobileType", 0);
            map.put("mobileUniqueId", xim.i());
            map.put("model", Build.MODEL);
            map.put("firmwareVersion", Build.DEVICE);
            map.put("hardwareVersion", Build.HARDWARE);
            map.put(DBTableConstants.BloodPressure.MANUFACTURER, Build.MANUFACTURER);
            map.put("mobileSn", xim.q());
            map.put("systemVersion", Integer.valueOf(Build.VERSION.SDK_INT));
            map.put("osVersion", xim.n());
            map.put("timeZone", TimeZone.getDefault().getDisplayName(false, 0));
            ((b) k3h.b(b.class)).a(map).D0(mqh.d()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.c8b
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    e8b.u((BaseResponse) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.d8b
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    f2b.c("MainPresenter", "uploadUserMobileTerminalInfo---throwable: " + ((Throwable) obj).getMessage());
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.a8b
    public void R() {
        this.i.unregisterReceiver(this.n);
    }

    @Override // com.oplus.aiunit.vision.a8b
    public void onDestroy() {
        y06.b().d();
        TryConnectAutoService tryConnectAutoService = this.j;
        if (tryConnectAutoService != null) {
            tryConnectAutoService.onDestroy();
        }
    }

    @Override // com.oplus.aiunit.vision.bd1
    public void start() throws PackageManager.NameNotFoundException {
        dxg.j(this.i, bm.a().getSsoid());
        dxg.f("10100");
        this.j.c1(this.i);
        this.k.y3();
        if (nl0.f()) {
            return;
        }
        O();
    }

    @Override // com.oplus.aiunit.vision.a8b
    public void tryConnectBTAuto() {
        g5d.l(false);
        lo4.managerApi.disableTryConnect(false, "mainactivity onrestart");
        er5.a.i("mainactivity onrestart");
    }
}
