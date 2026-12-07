package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class wld extends nb1 {
    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) throws NumberFormatException {
        long j;
        long j2;
        MedalListBean medalListBeanG = g();
        int iE = cao.e(medalListBeanG.getCode());
        String remark = medalListBeanG.getRemark();
        String[] strArrSplit = new String[2];
        if (cao.n(remark)) {
            strArrSplit = remark.split("-");
        } else {
            strArrSplit[0] = "0";
            strArrSplit[1] = "0";
        }
        if (strArrSplit.length == 2) {
            j = Long.parseLong(strArrSplit[0]);
            j2 = Long.parseLong(strArrSplit[1]);
        } else {
            j = 0;
            j2 = 0;
        }
        boolean zM = cao.m(j);
        if (zM) {
            j2++;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        sb.append("-");
        sb.append(j2);
        if (j2 >= iE) {
            if (cao.a(medalListBeanG)) {
                list.add(cao.c(medalListBeanG, sb.toString(), 1));
                list2.add(medalListBeanG);
                k();
            }
        } else if (zM && cao.b(medalListBeanG)) {
            list.add(cao.c(medalListBeanG, sb.toString(), medalListBeanG.getGetResult()));
        }
        f(list, list2);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
        d("cme_all_open");
    }
}
