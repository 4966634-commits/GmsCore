package com.heytap.health.watch.music.transfer.viewmodel;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.szh;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class PlaylistFragmentViewModel extends BaseViewModel {
    public MediatorLiveData<List<Pair<String, Integer>>> j = new MediatorLiveData<>();
    public MediatorLiveData<List<String>> k = new MediatorLiveData<>();
    public String l;

    public static class PlaylistFragmentViewModelFactory implements ViewModelProvider.Factory {
        public final String a;

        public PlaylistFragmentViewModelFactory(String str) {
            this.a = str;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new PlaylistFragmentViewModel(this.a);
        }
    }

    public PlaylistFragmentViewModel(String str) {
        this.j.addSource(jnc.G(str).k, new Observer() { // from class: com.oplus.aiunit.vision.gqe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.r((Map) obj);
            }
        });
        this.k.addSource(this.j, new Observer() { // from class: com.oplus.aiunit.vision.hqe
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.s((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(List list) {
        MediatorLiveData<List<String>> mediatorLiveData = this.k;
        mediatorLiveData.postValue(szh.b(list, mediatorLiveData.getValue()));
    }

    public final /* synthetic */ void r(Map map) {
        if (map == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : new ArrayList(map.keySet())) {
            arrayList.add(Pair.create(str, Integer.valueOf(((List) map.get(str)).size())));
        }
        this.j.postValue(arrayList);
    }

    public void t(String str, boolean z) {
        List<String> arrayList = this.k.getValue() == null ? new ArrayList<>() : this.k.getValue();
        if (z) {
            arrayList.add(str);
        } else {
            arrayList.remove(str);
        }
        this.k.postValue(arrayList);
    }
}
