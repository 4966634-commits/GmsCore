package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class mki extends nb1 {
    public final int n(Integer num) {
        Integer num2 = 120;
        if (num == null) {
            num = num2;
        }
        if (num.intValue() > 1800) {
            num2 = 1800;
        } else if (num.intValue() >= 120) {
            num2 = num;
        }
        return num2.intValue();
    }

    public int o(TrackMetaData trackMetaData, float f) {
        try {
            return (((int) (trackMetaData.getTotalTime() / (r() ? 1000 : 1))) * ((int) (f * 1000.0f))) / trackMetaData.getTotalDistance();
        } catch (Exception e) {
            f2b.f("SingleBreakLogic: getByEquallyDivided" + e.getMessage());
            return Integer.MAX_VALUE;
        }
    }

    public int p(TrackMetaData trackMetaData, int i) {
        Map<Integer, Integer> paceMap = trackMetaData.getPaceMap();
        f2b.n("getKmCostTimes: " + paceMap + ",km:" + i);
        if (paceMap != null && paceMap.size() > 0) {
            int iN = 0;
            for (Map.Entry<Integer, Integer> entry : paceMap.entrySet()) {
                if (entry.getKey().intValue() < i) {
                    iN += n(entry.getValue());
                }
            }
            f2b.n("getKmCostTimes: " + paceMap + ",km:" + i + ":totalSeconds: " + iN);
            if (iN > 0) {
                return iN;
            }
        }
        f2b.b("getKmCostTimes: paceMap not get");
        return o(trackMetaData, i);
    }

    public void q(TrackMetaData trackMetaData, int i, MedalListBean medalListBean, List<MedalUploadBean> list, List<MedalListBean> list2) {
        int iP = p(trackMetaData, i);
        if (cao.a(medalListBean)) {
            long j = iP;
            medalListBean.setRecordDuration(j);
            list.add(cao.f(medalListBean, j, 1, 0));
            list2.add(medalListBean);
            k();
            return;
        }
        if (cao.b(medalListBean)) {
            long j2 = iP;
            if (j2 < xmb.b(medalListBean)) {
                medalListBean.setRecordDuration(j2);
                medalListBean.setBreakRecordTimes(medalListBean.getBreakRecordTimes() + 1);
                list.add(cao.i(medalListBean));
                list2.add(medalListBean);
                e();
            }
        }
    }

    public boolean r() {
        return true;
    }
}
