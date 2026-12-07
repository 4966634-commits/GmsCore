package com.heytap.health.watch.music.transfer.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.szh;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class PlaylistDetailViewModel extends BaseViewModel {
    public MediatorLiveData<List<wmc>> j = new MediatorLiveData<>();
    public MediatorLiveData<List<wmc>> k = new MediatorLiveData<>();
    public MutableLiveData<Boolean> l = new MutableLiveData<>();
    public final String m;
    public final String n;
    public boolean o;

    public static class PlaylistDetailViewModelFactory implements ViewModelProvider.Factory {
        public final String a;
        public final String b;

        public PlaylistDetailViewModelFactory(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new PlaylistDetailViewModel(this.a, this.b);
        }
    }

    public PlaylistDetailViewModel(String str, String str2) {
        this.m = str;
        this.n = str2;
        r();
    }

    private void r() {
        this.j.addSource(jnc.G(this.n).k, new Observer() { // from class: com.oplus.aiunit.vision.vpe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.t((Map) obj);
            }
        });
        this.k.addSource(this.j, new Observer() { // from class: com.oplus.aiunit.vision.wpe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.u((List) obj);
            }
        });
    }

    public boolean s() {
        List<wmc> value = this.j.getValue();
        return value == null || value.isEmpty();
    }

    public final /* synthetic */ void t(Map map) {
        if (map == null || !map.containsKey(this.m)) {
            this.j.postValue(new ArrayList());
        } else {
            this.j.postValue((List) map.get(this.m));
        }
    }

    public final /* synthetic */ void u(List list) {
        MediatorLiveData<List<wmc>> mediatorLiveData = this.k;
        mediatorLiveData.postValue(szh.a(list, mediatorLiveData.getValue()));
    }

    public void v(wmc wmcVar, boolean z) {
        List<wmc> arrayList = this.k.getValue() == null ? new ArrayList<>() : this.k.getValue();
        if (z) {
            arrayList.add(wmcVar);
        } else {
            arrayList.remove(wmcVar);
        }
        this.k.postValue(arrayList);
    }
}
