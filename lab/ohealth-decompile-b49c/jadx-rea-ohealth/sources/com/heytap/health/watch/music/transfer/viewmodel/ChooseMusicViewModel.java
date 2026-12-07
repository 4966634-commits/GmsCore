package com.heytap.health.watch.music.transfer.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.szh;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes2.dex */
public class ChooseMusicViewModel extends BaseViewModel {
    public MediatorLiveData<List<wmc>> j;
    public boolean k;

    public static class ChooseMusicViewModelFactory implements ViewModelProvider.Factory {
        public final String a;

        public ChooseMusicViewModelFactory(String str) {
            this.a = str;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new ChooseMusicViewModel(this.a);
        }
    }

    public ChooseMusicViewModel(String str) {
        MediatorLiveData<List<wmc>> mediatorLiveData = new MediatorLiveData<>();
        this.j = mediatorLiveData;
        mediatorLiveData.addSource(jnc.G(str).j, new Observer() { // from class: com.oplus.aiunit.vision.f63
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.r((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(List list) {
        MediatorLiveData<List<wmc>> mediatorLiveData = this.j;
        mediatorLiveData.postValue(szh.a(list, mediatorLiveData.getValue()));
    }

    public void p(List<wmc> list, List<wmc> list2, boolean z) {
        LinkedHashSet linkedHashSet = this.j.getValue() == null ? new LinkedHashSet() : new LinkedHashSet(this.j.getValue());
        if (z) {
            linkedHashSet.addAll(list);
            linkedHashSet.removeAll(list2);
        } else {
            linkedHashSet.clear();
        }
        this.j.postValue(new ArrayList(linkedHashSet));
    }

    public void s(wmc wmcVar, boolean z) {
        LinkedHashSet linkedHashSet = this.j.getValue() == null ? new LinkedHashSet() : new LinkedHashSet(this.j.getValue());
        if (z) {
            linkedHashSet.add(wmcVar);
        } else {
            linkedHashSet.remove(wmcVar);
        }
        this.j.postValue(new ArrayList(linkedHashSet));
    }
}
