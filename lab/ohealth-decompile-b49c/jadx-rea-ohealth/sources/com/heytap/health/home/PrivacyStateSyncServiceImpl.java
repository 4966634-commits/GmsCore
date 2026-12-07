package com.heytap.health.home;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataSyncOption;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gv9;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.xye;
import com.oplus.aiunit.vision.yv0;

@Route(path = "/home/privacyStateSync")
/* loaded from: classes10.dex */
public class PrivacyStateSyncServiceImpl implements PrivacyStateSyncService, gv9 {
    public Context i;

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.c("PrivacyStateSync", "syncDBData errorCode=" + commonBackBean.getErrorCode());
            Intent intent = new Intent("sport_one_time_record_update");
            intent.setPackage(PrivacyStateSyncServiceImpl.this.i.getPackageName());
            PrivacyStateSyncServiceImpl.this.i.sendBroadcast(intent);
        }
    }

    public final void B3(int i) {
        f2b.c("PrivacyStateSync", "syncDBData enter");
        DataSyncOption dataSyncOption = new DataSyncOption();
        dataSyncOption.setSyncAction(i);
        dataSyncOption.setSyncDataType(1000);
        SportHealthDataAPI.getInstance().synCloud(dataSyncOption).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.gv9
    public void R() {
        B3(0);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.i = context.getApplicationContext();
    }

    @Override // com.heytap.health.home.PrivacyStateSyncService
    public MutableLiveData<Integer> r1(int i) {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        xye.j(i, mutableLiveData);
        return mutableLiveData;
    }

    @Override // com.heytap.health.home.PrivacyStateSyncService
    public void y3() {
        f2b.c("PrivacyStateSync", "checkPrivacyDataSyncState begin");
        if (nl0.f() || !hnh.m("privacy_sync_data_state").u("privacy_data_sync_state", "0").equals("0")) {
            B3(0);
        }
    }
}
