package com.heytap.health.watch.music.transfer.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.ofl;
import com.oplus.aiunit.vision.ulc;
import com.oplus.aiunit.vision.voc;

/* loaded from: classes2.dex */
public class MusicManageViewModel extends BaseViewModel {
    public final String j;
    public int k;
    public MutableLiveData<Boolean> l = new MutableLiveData<>();
    public MutableLiveData<Boolean> m = new MutableLiveData<>();
    public MutableLiveData<Boolean> n = new MutableLiveData<>();
    public MutableLiveData<Boolean> o = new MutableLiveData<>();
    public MutableLiveData<Boolean> p = new MutableLiveData<>();

    public static class MusicManageViewModelFactory implements ViewModelProvider.Factory {
        public final String a;

        public MusicManageViewModelFactory(String str) {
            this.a = str;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new MusicManageViewModel(this.a);
        }
    }

    public MusicManageViewModel(String str) {
        this.j = str;
        jnc.G(str).d0(false);
    }

    public void o(boolean z, MutableLiveData<Boolean> mutableLiveData) {
        if (mutableLiveData.getValue() == null) {
            mutableLiveData.postValue(Boolean.valueOf(z));
        } else if (z != mutableLiveData.getValue().booleanValue()) {
            mutableLiveData.postValue(Boolean.valueOf(z));
        }
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        jnc.G(this.j).d0(true);
        jnc.G(this.j).g0();
    }

    public int p() {
        return this.k;
    }

    public void r() {
        Boolean value = this.p.getValue();
        if (value == null) {
            return;
        }
        this.o.postValue(value);
    }

    public void s() {
        voc.f();
        if (ulc.a(this.j).z4()) {
            voc.g();
        }
        ofl.a();
        jnc.G(this.j).Q();
    }

    public void t(int i) {
        this.k = i;
    }
}
