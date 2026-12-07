package com.oplus.aiunit.vision;

import com.heytap.health.base.constant.LaunchConstant;
import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.io.IOException;
import java.util.List;

/* loaded from: classes10.dex */
public class iz4 extends nb1 {
    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        MedalListBean medalListBeanG = g();
        String ssoid = bm.a().getSsoid();
        try {
            ssoid = u1q.c(ssoid);
        } catch (IOException e) {
            f2b.g(this.a, e.getMessage());
        }
        int iP = hnh.m(LaunchConstant.OOBE_NAME).p(LaunchConstant.USER_INFO_GUIDE_FLAG + ssoid, 0);
        if ((iP & 1) == 0 || (iP & 2) == 0 || !cao.a(medalListBeanG)) {
            return;
        }
        list.add(cao.f(medalListBeanG, 0L, 1, 0));
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        b("sme_perfect_files");
    }
}
