package com.heytap.health.sleep;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.base.base.BaseViewModel;

/* loaded from: classes11.dex */
public class SleepHistoryViewModel extends BaseViewModel {
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();

    public void o(boolean z) {
        this.j.postValue(Boolean.valueOf(z));
    }

    public MutableLiveData<Boolean> p() {
        return this.j;
    }
}
