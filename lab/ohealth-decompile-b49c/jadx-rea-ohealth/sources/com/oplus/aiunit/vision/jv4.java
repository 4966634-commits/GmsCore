package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class jv4 extends nb1 {
    public static boolean[] e = null;
    public static int f = 20190101;
    public int d = -1;

    private void q(List<MedalUploadBean> list, List<MedalListBean> list2) {
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        p();
        if (cao.a(medalListBeanG) && this.d >= iE) {
            if (k48.k().l()) {
                list.add(cao.f(medalListBeanG, this.d, 1, 0));
                list2.add(medalListBeanG);
                k();
            } else {
                f2b.o(this.a, "MedalNotificationHelper");
                new rmb(jf8.a(), medalListBeanG.getName());
            }
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        if (h()) {
            q(list, list2);
        } else {
            f2b.c(this.a, "skip DailySportTotalAccomplishTimes intercept because all medal has get");
        }
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        c("cme_day_act_20");
        c("cme_day_act_50");
        c("cme_day_act_100");
        c("cme_day_act_200");
    }

    public final int n() {
        int i = 0;
        for (boolean z : e) {
            i += z ? 1 : 0;
        }
        return i;
    }

    public final void o() {
        e = hv4.b(h55.a(20190101), 10000L);
    }

    public final void p() {
        boolean z = h55.i(System.currentTimeMillis()) - f > 0;
        if (e == null || z) {
            f = h55.i(System.currentTimeMillis());
            o();
        } else {
            r();
        }
        this.d = n();
    }

    public final void r() {
        boolean[] zArr;
        boolean[] zArrA = hv4.a(System.currentTimeMillis());
        if (zArrA == null || zArrA.length <= 0 || (zArr = e) == null || zArr.length <= 0) {
            return;
        }
        zArr[zArr.length - 1] = zArrA[zArrA.length - 1];
    }
}
