package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class iv4 extends nb1 {
    public boolean[] d;

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        if (h()) {
            p(list, list2);
        } else {
            f2b.c(this.a, "skip DailySportContinuousAccomplishDays intercept because all medal has get");
        }
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        b("cme_all_act_3");
        b("cme_all_act_7");
    }

    public final boolean n(boolean[] zArr, int i) {
        if (zArr != null && zArr.length >= i) {
            int length = zArr.length - i;
            for (int i2 = 0; i2 <= length; i2++) {
                int i3 = 0;
                for (int i4 = i2; i4 < i2 + i; i4++) {
                    i3 += zArr[i4] ? 1 : 0;
                }
                if (i3 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void o(long j) {
        this.d = hv4.b(j, 10000L);
    }

    public final void p(List<MedalUploadBean> list, List<MedalListBean> list2) {
        int iIntValue;
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        medalListBeanG.setRemark(medalListBeanG.getRemark() == null ? "" : medalListBeanG.getRemark());
        long jL = i55.l(System.currentTimeMillis(), 30);
        if (medalListBeanG.getRemark().contains("_")) {
            jL = Long.valueOf(medalListBeanG.getRemark().split("_")[0]).longValue();
            iIntValue = Integer.valueOf(medalListBeanG.getRemark().split("_")[1]).intValue();
        } else {
            iIntValue = 0;
        }
        o(jL);
        f2b.c(this.a, "DailySportContinuousAccomplishDays: ,target: " + iE);
        if (cao.b(medalListBeanG) && n(this.d, iE)) {
            if (k48.k().l()) {
                list.add(cao.g(medalListBeanG, i55.m(System.currentTimeMillis(), 1) + "_" + (iIntValue + 1), 1, 0));
                list2.add(medalListBeanG);
                k();
            } else {
                f2b.o(this.a, "MedalNotificationHelper");
                new rmb(jf8.a(), medalListBeanG.getName());
            }
        }
        f(list, list2);
    }
}
