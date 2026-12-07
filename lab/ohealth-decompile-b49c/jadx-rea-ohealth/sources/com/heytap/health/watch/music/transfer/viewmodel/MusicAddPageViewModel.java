package com.heytap.health.watch.music.transfer.viewmodel;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.jnc;
import com.oplus.aiunit.vision.wmc;
import com.oplus.aiunit.vision.xmc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class MusicAddPageViewModel extends BaseViewModel {
    public final MediatorLiveData<Map<String, List<wmc>>> j;
    public MediatorLiveData<List<Pair<String, Integer>>> k;

    public static class MusicPageViewModelFactory implements ViewModelProvider.Factory {
        public final int a;
        public final String b;

        public MusicPageViewModelFactory(int i, String str) {
            this.a = i;
            this.b = str;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new MusicAddPageViewModel(this.a, this.b);
        }
    }

    public MusicAddPageViewModel(final int i, String str) {
        MediatorLiveData<Map<String, List<wmc>>> mediatorLiveData = new MediatorLiveData<>();
        this.j = mediatorLiveData;
        this.k = new MediatorLiveData<>();
        mediatorLiveData.addSource(jnc.G(str).d, new Observer() { // from class: com.oplus.aiunit.vision.emc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.r(i, (List) obj);
            }
        });
        this.k.addSource(mediatorLiveData, new Observer() { // from class: com.oplus.aiunit.vision.fmc
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.s((Map) obj);
            }
        });
    }

    public final /* synthetic */ void r(int i, List list) {
        if (list == null) {
            return;
        }
        ArrayList<wmc> arrayList = new ArrayList(list);
        Collections.sort(arrayList, new xmc(i));
        if (i == 1) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (wmc wmcVar : arrayList) {
                if (!linkedHashMap.containsKey(wmcVar.c())) {
                    linkedHashMap.put(wmcVar.c(), new ArrayList());
                }
                ((List) linkedHashMap.get(wmcVar.c())).add(wmcVar);
            }
            this.j.postValue(linkedHashMap);
            return;
        }
        if (i == 2) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (wmc wmcVar2 : arrayList) {
                if (!linkedHashMap2.containsKey(wmcVar2.a())) {
                    linkedHashMap2.put(wmcVar2.a(), new ArrayList());
                }
                ((List) linkedHashMap2.get(wmcVar2.a())).add(wmcVar2);
            }
            this.j.postValue(linkedHashMap2);
            return;
        }
        if (i == 3) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (wmc wmcVar3 : arrayList) {
                if (!linkedHashMap3.containsKey(wmcVar3.f())) {
                    linkedHashMap3.put(wmcVar3.f(), new ArrayList());
                }
                ((List) linkedHashMap3.get(wmcVar3.f())).add(wmcVar3);
            }
            this.j.postValue(linkedHashMap3);
        }
    }

    public final /* synthetic */ void s(Map map) {
        if (map == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : new ArrayList(map.keySet())) {
            arrayList.add(Pair.create(str, Integer.valueOf(((List) map.get(str)).size())));
        }
        this.k.postValue(arrayList);
    }
}
