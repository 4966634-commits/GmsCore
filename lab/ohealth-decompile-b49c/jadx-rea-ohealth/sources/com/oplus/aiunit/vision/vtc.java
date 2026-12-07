package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class vtc extends nb1 {
    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        long jF = xmb.f(medalListBeanG.getRemark());
        if (jF == 0) {
            jF = System.currentTimeMillis();
        }
        boolean zM = cao.m(jF);
        if (cao.d(jF) >= iE) {
            if (cao.a(medalListBeanG)) {
                list.add(cao.f(medalListBeanG, System.currentTimeMillis(), 1, 0));
                list2.add(medalListBeanG);
                k();
            }
        } else if (zM && cao.b(medalListBeanG) && medalListBeanG.getGetResult() != 1) {
            list.add(cao.f(medalListBeanG, System.currentTimeMillis(), 0, 0));
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_long_time");
    }
}
