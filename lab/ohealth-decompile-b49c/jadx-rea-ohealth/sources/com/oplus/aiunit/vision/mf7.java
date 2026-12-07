package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class mf7 extends nb1 {
    public TrackMetaData d;

    public mf7(TrackMetaData trackMetaData) {
        this.d = trackMetaData;
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        TrackMetaData trackMetaData = this.d;
        if (trackMetaData != null) {
            if (trackMetaData.getSportMode() == 2 || this.d.getSportMode() == 10) {
                MedalListBean medalListBeanG = g();
                if (xmb.f(medalListBeanG.getRemark()) < this.d.getTotalDistance() && this.d.getTotalDistance() > 5000 && cao.b(medalListBeanG)) {
                    list.add(cao.f(medalListBeanG, this.d.getTotalDistance(), 1, 0));
                    list2.add(medalListBeanG);
                    k();
                }
                f(list, list2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        b("sme_farthest_run");
    }
}
