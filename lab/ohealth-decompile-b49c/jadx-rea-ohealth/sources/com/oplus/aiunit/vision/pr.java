package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class pr extends nb1 {
    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        float fD = xmb.d(hnh.m("health_share_preference_medal").t("ALL_BONES"));
        if (fD >= iE) {
            if (cao.a(medalListBeanG)) {
                list.add(cao.j(medalListBeanG, fD, 1));
                list2.add(medalListBeanG);
            } else if (cao.b(medalListBeanG)) {
                list.add(cao.j(medalListBeanG, fD, medalListBeanG.getGetResult()));
            }
            k();
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_all_actbonus");
    }
}
