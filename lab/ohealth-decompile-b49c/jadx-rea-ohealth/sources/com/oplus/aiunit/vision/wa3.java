package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class wa3 extends nb1 {
    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        MedalListBean medalListBeanG = g();
        if (medalListBeanG.getFlag() == 1) {
            if (k48.k().l()) {
                list.add(cao.h(medalListBeanG, 0L, 1, 0));
                list2.add(medalListBeanG);
                k();
            } else {
                f2b.o(this.a, "MedalNotificationHelper");
                new rmb(jf8.a(), medalListBeanG.getName());
            }
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_step_ranking");
        d("cme_habit_days");
    }
}
