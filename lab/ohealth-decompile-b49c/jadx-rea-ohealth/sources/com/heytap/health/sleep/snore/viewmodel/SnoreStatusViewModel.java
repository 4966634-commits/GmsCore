package com.heytap.health.sleep.snore.viewmodel;

import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;

/* loaded from: classes11.dex */
public class SnoreStatusViewModel extends BaseViewModel {
    public final OLiveData<Boolean> j = new OLiveData<>();
    public final OLiveData<Integer> k = new OLiveData<>();

    public OLiveData<Boolean> o() {
        return this.j;
    }
}
