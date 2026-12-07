package com.heytap.health.home;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.homev4.cards.insight.InsightViewModel;

@Route(path = "/home/PreloadData")
/* loaded from: classes10.dex */
public class PreloadDataImpl implements IInsightPreloadData {
    @Override // com.heytap.health.home.IInsightPreloadData
    public void G3() {
        InsightViewModel.a.g();
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }
}
