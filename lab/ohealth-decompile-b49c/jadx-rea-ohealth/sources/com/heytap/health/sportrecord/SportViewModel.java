package com.heytap.health.sportrecord;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.databaseengine.model.SportRecord;
import com.oplus.aiunit.vision.rok;

/* loaded from: classes11.dex */
public class SportViewModel extends ViewModel {
    public MutableLiveData<String> i = new MutableLiveData<>();
    public MutableLiveData<SportRecord> j = new MutableLiveData<>();
    public rok k = new rok();

    public MutableLiveData<SportRecord> n() {
        return this.j;
    }

    public void o() {
        this.k.a(this.j);
    }
}
