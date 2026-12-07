package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class vpi extends mki {
    public TrackMetaData d;

    public vpi(TrackMetaData trackMetaData) {
        this.d = trackMetaData;
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        TrackMetaData trackMetaData = this.d;
        if (trackMetaData != null) {
            if (trackMetaData.getSportMode() == 2 || this.d.getSportMode() == 10) {
                MedalListBean medalListBeanG = g();
                int iS = s(medalListBeanG.getCode());
                int totalDistance = this.d.getTotalDistance();
                f2b.c(this.a, "SingleRunMile:mMetaData: " + this.d);
                f2b.c(this.a, "SingleRunMile: " + totalDistance + ",target: " + iS);
                if (totalDistance > iS * 1000) {
                    q(this.d, iS, medalListBeanG, list, list2);
                } else {
                    f(list, list2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        b("cme_single_runmile_42.195");
        b("cme_single_runmile_21.0975");
        b("cme_single_runmile_10");
        b("cme_single_runmile_5");
        b("cme_single_runmile_3");
    }

    public final int s(String str) {
        try {
            return (int) Float.parseFloat(str.substring(str.lastIndexOf("_") + 1));
        } catch (Exception e) {
            f2b.g(this.a, e.toString());
            return Integer.MAX_VALUE;
        }
    }
}
