package com.oplus.aiunit.vision;

import com.heytap.health.operation.medal.bean.MedalUploadBean;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class bog extends nb1 {
    public String d;

    public bog(String str) {
        this.d = str;
    }

    @Override // com.oplus.aiunit.vision.yea
    public void a(List<MedalUploadBean> list, List<MedalListBean> list2) {
        hnh.m("health_share_preference_medal").B("ALL_BONES", this.d);
    }

    @Override // com.oplus.aiunit.vision.nb1
    public void m() {
    }
}
