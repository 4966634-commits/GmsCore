package com.heytap.health.watch.music.transfer.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.jnc;

/* loaded from: classes2.dex */
public class MusicAddViewModel extends BaseViewModel {
    public MutableLiveData<Boolean> j = new MutableLiveData<>();
    public MutableLiveData<Boolean> k = new MutableLiveData<>();
    public MutableLiveData<Boolean> l = new MutableLiveData<>();
    public int m = 0;
    public boolean n = true;
    public boolean o;
    public final String p;

    public static class MusicAddViewModelFactory implements ViewModelProvider.Factory {
        public final String a;

        public MusicAddViewModelFactory(String str) {
            this.a = str;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new MusicAddViewModel(this.a);
        }
    }

    public MusicAddViewModel(String str) {
        this.p = str;
    }

    public void o(int i) {
        this.m = i;
        if (i != 0) {
            this.j.postValue(Boolean.FALSE);
        } else {
            this.j.postValue(Boolean.valueOf(this.n));
        }
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        jnc.G(this.p).C();
    }

    public void p(boolean z) {
        this.n = z;
        if (this.m == 0) {
            this.j.postValue(Boolean.valueOf(z));
        }
    }
}
