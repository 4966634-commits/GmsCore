package com.heytap.sports.ui.statistics.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.databaseengine.model.SportDataStat;
import com.oplus.aiunit.vision.ucl;

/* loaded from: classes7.dex */
public class StepGoalViewModel extends ViewModel {
    public ucl i = new ucl();
    public MutableLiveData<String> j = new MutableLiveData<>();
    public MutableLiveData<Integer> k = new MutableLiveData<>();
    public SportDataStat l;

    public MutableLiveData<String> n() {
        if (this.j == null) {
            MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
            this.j = mutableLiveData;
            this.i.d(mutableLiveData);
        }
        return this.j;
    }

    public SportDataStat o() {
        return this.l;
    }

    public MutableLiveData<String> p() {
        this.i.d(this.j);
        return this.j;
    }

    public MutableLiveData<String> r(int i) {
        this.j.setValue(String.valueOf(i));
        this.i.e(i, this.k);
        return this.j;
    }

    public void s(SportDataStat sportDataStat) {
        this.l = sportDataStat;
    }
}
