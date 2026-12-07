package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class upi extends mki {
    public TrackMetaData d;

    public upi(TrackMetaData trackMetaData) {
        this.d = trackMetaData;
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        TrackMetaData trackMetaData = this.d;
        if (trackMetaData == null || trackMetaData.getSportMode() != 1) {
            return;
        }
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        int totalDistance = this.d.getTotalDistance();
        f2b.c(this.a, "SingleWalkMile: " + totalDistance + ",target: " + iE);
        if (totalDistance <= iE * 1000) {
            f(list, list2);
            return;
        }
        int iP = p(this.d, iE);
        if (cao.a(medalListBeanG)) {
            long j = iP;
            medalListBeanG.setRecordDuration(j);
            list.add(cao.f(medalListBeanG, j, 1, 0));
            list2.add(medalListBeanG);
            k();
        }
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        b("cme_single_workmile_5");
        b("cme_single_workmile_3");
        b("cme_single_workmile_1");
    }
}
