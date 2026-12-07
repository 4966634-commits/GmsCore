package com.heytap.sporthealth.blib.basic;

import android.app.Application;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.ocd;
import io.reactivex.rxjava3.disposables.a;

/* loaded from: classes10.dex */
public class BasicViewModel<DA> extends ViewModel {
    public MutableLiveData<NetResult<DA>> i = new MutableLiveData<>();
    public kq3 j = new kq3();
    public Application k;

    public BasicViewModel() {
    }

    private void n() {
        this.j.d();
    }

    public Application getApplication() {
        return this.k;
    }

    public void o(a aVar) {
        this.j.a(aVar);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        n();
    }

    public LiveData<NetResult<DA>> p() {
        return this.i;
    }

    public a r(@Nullable Object obj) {
        this.i.postValue(NetResult.newNetResultSuccess());
        return ocd.I().c();
    }

    @CallSuper
    public LiveData<NetResult<DA>> s(@Nullable Object obj) {
        iha.a(getClass().getName(), " * pullData * -> ", obj);
        o(r(obj));
        return this.i;
    }

    public void t(a aVar) {
        this.i.postValue(NetResult.newNetLoading());
    }

    public BasicViewModel(Application application, Object obj) {
        this.k = application;
        s(obj);
    }
}
