package com.heytap.health.settings.watch.preferences.controlcenter;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.health.settings.watch.preferences.dragutils.DragItemBean;
import com.oplus.aiunit.vision.nk6;
import java.util.List;

/* loaded from: classes11.dex */
public class ControlCenterViewModel extends ViewModel {
    public MutableLiveData<nk6> i = new MutableLiveData<>();
    public MutableLiveData<Integer> j = new MutableLiveData<>();
    public ControlCenterRepository k = new ControlCenterRepository();

    public List<DragItemBean> n() {
        return this.k.d();
    }

    public void o(String str) {
        this.k.e(str);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.k.c();
    }

    public MutableLiveData<nk6> p() {
        this.k.f(this.i);
        return this.i;
    }

    public void r(List<DragItemBean> list) {
        this.k.g(list);
    }

    public MutableLiveData<Integer> s(List<DragItemBean> list) {
        this.k.h(list, this.j);
        return this.j;
    }
}
