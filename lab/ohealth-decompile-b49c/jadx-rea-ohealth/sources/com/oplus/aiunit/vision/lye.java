package com.oplus.aiunit.vision;

import android.content.Intent;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.device_settings.setting.IDeviceSettingService;

/* loaded from: classes11.dex */
public class lye implements bd1 {
    public hv9 i;
    public BaseActivity j;

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.b("fetchUserInfoExternal  syncDBData errorCode=" + commonBackBean.getErrorCode());
            Intent intent = new Intent("sport_one_time_record_update");
            intent.setPackage(lye.this.j.getPackageName());
            lye.this.j.sendBroadcast(intent);
        }
    }

    public class b extends yb1<Object> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable th, String str) {
            iin.e(str);
            f2b.f("updatePrivacySyncStatus result fail:" + str);
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void d(Object obj) {
            f2b.n("deleteAllUserInfo result success");
            hnh.m("privacy_sync_data_state").B("privacy_data_sync_state", "0");
            lye.this.i.n8(false);
        }
    }

    public lye(BaseActivity baseActivity, hv9 hv9Var) {
        this.j = baseActivity;
        this.i = hv9Var;
    }

    private void Z() {
        f2b.b("fetchUserInfoExternal syncDBData enter");
        DataSyncOption dataSyncOption = new DataSyncOption();
        dataSyncOption.setSyncAction(0);
        dataSyncOption.setSyncDataType(1000);
        SportHealthDataAPI.getInstance().synCloud(dataSyncOption).subscribe(new a());
    }

    public void O() {
        ((wdd) ((rye) k3h.b(rye.class)).a().D0(mqh.d()).h0(oc0.b()).P0(kfh.a(this.j))).subscribe(new b());
    }

    public void o0(boolean z) {
        this.i.n8(z);
        xye.h(z ? "1" : "0");
        if (z) {
            Z();
        }
        ((IDeviceSettingService) u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation()).Y();
    }

    @Override // com.oplus.aiunit.vision.bd1
    public void start() {
        if (hnh.m("privacy_sync_data_state").u("privacy_data_sync_state", "0").equals("0")) {
            this.i.n8(false);
        } else {
            this.i.n8(true);
            Z();
        }
    }
}
