package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class shk extends nb1 {
    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        long jF = xmb.f(medalListBeanG.getRemark()) + 1;
        if (jF >= iE) {
            if (cao.a(medalListBeanG)) {
                list.add(cao.f(medalListBeanG, jF, 1, 0));
                list2.add(medalListBeanG);
                k();
            }
        } else if (cao.b(medalListBeanG)) {
            list.add(cao.f(medalListBeanG, jF, medalListBeanG.getGetResult(), 0));
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_all_sports");
    }
}
