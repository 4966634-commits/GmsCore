package com.heytap.health.step.detail.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.databaseengine.model.SportDataStat;
import com.oplus.aiunit.vision.vcl;

/* loaded from: classes11.dex */
public class StepGoalViewModel extends ViewModel {
    public vcl i = new vcl();
    public MutableLiveData<String> j = new MutableLiveData<>();
    public MutableLiveData<Integer> k = new MutableLiveData<>();
    public MutableLiveData<Integer> l = new MutableLiveData<>();
    public SportDataStat m = new SportDataStat();

    public MutableLiveData<String> n() {
        if (this.j == null) {
            MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
            this.j = mutableLiveData;
            this.i.c(mutableLiveData);
        }
        return this.j;
    }

    public MutableLiveData<String> o() {
        this.i.c(this.j);
        return this.j;
    }

    public MutableLiveData<String> p(int i) {
        this.i.d(i, this.k, this.j);
        return this.j;
    }
}
