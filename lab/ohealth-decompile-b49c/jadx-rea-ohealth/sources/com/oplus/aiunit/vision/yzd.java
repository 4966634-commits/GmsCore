package com.oplus.aiunit.vision;

import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class yzd extends ez8 {
    public static /* synthetic */ void c(MutableLiveData mutableLiveData, Throwable th) {
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(new Pair(bool, bool));
        f2b.o("OHRepository", "queryUserDeviceBindList fail");
    }

    public final void d(z2h<List<UserDeviceInfo>> z2hVar, MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData) {
        boolean z;
        List<UserDeviceInfo> listB = z2hVar.b();
        if (df3.a(listB)) {
            Boolean bool = Boolean.FALSE;
            mutableLiveData.postValue(new Pair<>(bool, bool));
            return;
        }
        Iterator<UserDeviceInfo> it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (a(it.next().getModel())) {
                z = true;
                break;
            }
        }
        f2b.o("OHRepository", "handleQueryResult size=" + listB.size() + " supportBloodOxygen=" + z);
        mutableLiveData.postValue(new Pair<>(Boolean.valueOf(listB.size() > 0), Boolean.valueOf(z)));
    }

    public final /* synthetic */ void e(MutableLiveData mutableLiveData, z2h z2hVar) throws Throwable {
        f2b.o("OHRepository", "commonBackBean = " + z2hVar);
        d(z2hVar, mutableLiveData);
    }

    public io.reactivex.rxjava3.disposables.a f(final MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData) {
        return lo4.managerApi.g().n().D0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.wzd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.e(mutableLiveData, (z2h) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.xzd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                yzd.c(mutableLiveData, (Throwable) obj);
            }
        });
    }

    public io.reactivex.rxjava3.disposables.a g(MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData) {
        return f(mutableLiveData);
    }
}
