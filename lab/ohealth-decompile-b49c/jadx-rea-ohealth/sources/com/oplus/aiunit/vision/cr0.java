package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class cr0 extends nb1 {
    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        int iO = hnh.m("health_share_preference_medal").o("ALL_REDENVELOPE_JOINTIMES");
        if (iO >= iE && cao.a(medalListBeanG)) {
            list.add(cao.f(medalListBeanG, iO, 1, 0));
            list2.add(medalListBeanG);
            k();
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_attend_act");
    }
}
