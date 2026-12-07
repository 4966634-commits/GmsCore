package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalAllListBean;
import java.util.Comparator;

/* loaded from: classes10.dex */
public class umb implements Comparator<MedalAllListBean> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(MedalAllListBean medalAllListBean, MedalAllListBean medalAllListBean2) {
        if (medalAllListBean == null || medalAllListBean2 == null) {
            return -1;
        }
        int medalSort = medalAllListBean.getMedalSort();
        int medalSort2 = medalAllListBean2.getMedalSort();
        if (medalSort > medalSort2) {
            return 1;
        }
        return medalSort < medalSort2 ? -1 : 0;
    }
}
