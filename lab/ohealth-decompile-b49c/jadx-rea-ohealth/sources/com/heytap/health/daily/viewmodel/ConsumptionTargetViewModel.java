package com.heytap.health.daily.viewmodel;

import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.j04;

/* loaded from: classes10.dex */
public class ConsumptionTargetViewModel extends BaseViewModel {
    public final OLiveData<Integer> k = new OLiveData<>();
    public final j04 j = new j04();

    public OLiveData<Integer> o() {
        n(this.j.g(this.k).c());
        return this.k;
    }
}
