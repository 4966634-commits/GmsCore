package com.heytap.health.daily.viewmodel;

import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.j04;

/* loaded from: classes10.dex */
public class ConsumptionGoalViewModel extends BaseViewModel {
    public final j04 j = new j04();
    public final OLiveData<Integer> k = new OLiveData<>();
    public final OLiveData<Integer> l = new OLiveData<>();
    public final OLiveData<Integer> m = new OLiveData<>();

    public OLiveData<Integer> o() {
        return this.m;
    }

    public OLiveData<Integer> p() {
        return this.l;
    }

    public OLiveData<Integer> r() {
        n(this.j.g(this.k).c());
        return this.k;
    }

    public void s(int i) {
        n(this.j.h(i, this.l).c());
    }
}
