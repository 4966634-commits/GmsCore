package com.heytap.health.watch.music.transfer.viewmodel;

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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class SecondListViewModel extends BaseViewModel {
    public final MediatorLiveData<Map<String, List<wmc>>> j;
    public MediatorLiveData<List<wmc>> k;
    public boolean l;

    public static class SecondListViewModelFactory implements ViewModelProvider.Factory {
        public final int a;
        public final String b;
        public final String c;

        public SecondListViewModelFactory(int i, String str, String str2) {
            this.a = i;
            this.b = str;
            this.c = str2;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new SecondListViewModel(this.a, this.b, this.c);
        }
    }

    public SecondListViewModel(final int i, final String str, String str2) {
        MediatorLiveData<Map<String, List<wmc>>> mediatorLiveData = new MediatorLiveData<>();
        this.j = mediatorLiveData;
        this.k = new MediatorLiveData<>();
        mediatorLiveData.addSource(jnc.G(str2).d, new Observer() { // from class: com.oplus.aiunit.vision.quh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.r(i, (List) obj);
            }
        });
        this.k.addSource(mediatorLiveData, new Observer() { // from class: com.oplus.aiunit.vision.ruh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.s(str, (Map) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(int i, List list) {
        if (list == null) {
            return;
        }
        if (i == 1) {
            HashMap map = new HashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wmc wmcVar = (wmc) it.next();
                if (!map.containsKey(wmcVar.c())) {
                    map.put(wmcVar.c(), new ArrayList());
                }
                ((List) map.get(wmcVar.c())).add(wmcVar);
            }
            this.j.postValue(map);
            return;
        }
        if (i == 2) {
            HashMap map2 = new HashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                wmc wmcVar2 = (wmc) it2.next();
                if (!map2.containsKey(wmcVar2.a())) {
                    map2.put(wmcVar2.a(), new ArrayList());
                }
                ((List) map2.get(wmcVar2.a())).add(wmcVar2);
            }
            this.j.postValue(map2);
            return;
        }
        if (i == 3) {
            HashMap map3 = new HashMap();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                wmc wmcVar3 = (wmc) it3.next();
                if (!map3.containsKey(wmcVar3.f())) {
                    map3.put(wmcVar3.f(), new ArrayList());
                }
                ((List) map3.get(wmcVar3.f())).add(wmcVar3);
            }
            this.j.postValue(map3);
        }
    }

    public final /* synthetic */ void s(String str, Map map) {
        if (map == null) {
            return;
        }
        if (!map.containsKey(str)) {
            this.k.postValue(new ArrayList());
            return;
        }
        List<wmc> list = (List) map.get(str);
        if (list != null && !list.isEmpty()) {
            Collections.sort(list, new xmc());
        }
        this.k.postValue(list);
    }
}
