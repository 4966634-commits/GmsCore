package com.oplus.aiunit.vision;

import com.heytap.health.operations.bean.MedalListBean;
import java.util.Comparator;

/* loaded from: classes10.dex */
public class pmb implements Comparator<MedalListBean> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(MedalListBean medalListBean, MedalListBean medalListBean2) {
        if (medalListBean == null || medalListBean2 == null) {
            return -1;
        }
        int sort = medalListBean.getSort();
        int sort2 = medalListBean2.getSort();
        int status = medalListBean.getStatus();
        return sort >= sort2 ? (medalListBean2.getGetResult() == 0 && medalListBean2.getStatus() == 2) ? -1 : 1 : (medalListBean.getGetResult() == 0 && status == 2) ? 1 : -1;
    }
}
