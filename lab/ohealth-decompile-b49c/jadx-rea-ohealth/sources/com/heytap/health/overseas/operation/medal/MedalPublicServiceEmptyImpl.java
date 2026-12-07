package com.heytap.health.overseas.operation.medal;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.operations.bean.MedalListBean;
import com.heytap.health.operations.router.MedalPublicService;
import com.oplus.aiunit.vision.f2b;
import java.util.List;

@Route(path = "/empty/operation/medal")
/* loaded from: classes10.dex */
public class MedalPublicServiceEmptyImpl implements MedalPublicService {
    @Override // com.heytap.health.operations.router.MedalPublicService
    public void D(String str) {
        f2b.o("MedalPublicServiceEmptyImpl", "setRedPacketMedal money=" + str);
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public LiveData<List<MedalListBean>> N() {
        f2b.o("MedalPublicServiceEmptyImpl", "getHomeShowMedal");
        return null;
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void S2() {
        f2b.o("MedalPublicServiceEmptyImpl", "setSignUpMedal");
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void T0(String str) {
        f2b.o("MedalPublicServiceEmptyImpl", "ackUserMedal code=" + str);
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void Y0() {
        f2b.o("MedalPublicServiceEmptyImpl", "cacheMedalList");
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void h1() {
        f2b.o("MedalPublicServiceEmptyImpl", "automaticGetDataPerfection");
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        f2b.o("MedalPublicServiceEmptyImpl", "init");
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void n(TrackMetaData trackMetaData) {
        f2b.c("MedalPublicServiceEmptyImpl", "setSportMedal sportInfo=" + trackMetaData);
    }

    @Override // com.heytap.health.operations.router.MedalPublicService
    public void p2(boolean z) {
        f2b.o("MedalPublicServiceEmptyImpl", "setMedalHome first=" + z);
    }
}
