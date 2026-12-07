package com.heytap.health.main.viewmodel;

import androidx.lifecycle.ViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.wcl;

/* loaded from: classes10.dex */
public class StepViewModel extends ViewModel {
    public final OLiveData<String> j = new OLiveData<>();
    public final wcl i = new wcl();

    public OLiveData<String> n() {
        return this.j;
    }

    public OLiveData<String> o() {
        this.i.b(this.j);
        return this.j;
    }
}
