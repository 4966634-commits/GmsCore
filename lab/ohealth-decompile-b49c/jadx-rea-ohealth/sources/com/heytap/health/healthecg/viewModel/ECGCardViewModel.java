package com.heytap.health.healthecg.viewModel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.health.base.switchManager.SpecialSwitchBean;
import com.oplus.aiunit.vision.sn6;

/* loaded from: classes10.dex */
public class ECGCardViewModel extends ViewModel {
    public final MutableLiveData<ECGRecord> i = new MutableLiveData<>();
    public final MutableLiveData<ECGRecord> j = new MutableLiveData<>();
    public final MutableLiveData<SpecialSwitchBean> k = new MutableLiveData<>();
    public final sn6 l = new sn6();

    public void n() {
        this.l.b(this.i);
    }

    public MutableLiveData<ECGRecord> o() {
        return this.i;
    }

    public MutableLiveData<ECGRecord> p() {
        return this.j;
    }

    public MutableLiveData<SpecialSwitchBean> r() {
        return this.k;
    }

    public void s(int i) {
        this.l.c(this.k, i);
    }
}
