package com.heytap.health.main.viewmodel;

import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.main.bean.ResourceBean;
import com.oplus.aiunit.vision.yzd;

/* loaded from: classes10.dex */
public class HealthViewModel extends BaseViewModel {
    public MutableLiveData<Pair<Boolean, Boolean>> j = new MutableLiveData<>();
    public MutableLiveData<Boolean> k = new MutableLiveData<>();
    public MutableLiveData<ResourceBean> l = new MutableLiveData<>();
    public yzd m = new yzd();

    public MutableLiveData<Pair<Boolean, Boolean>> o() {
        n(this.m.g(this.j));
        return this.j;
    }
}
