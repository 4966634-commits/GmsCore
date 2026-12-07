package com.heytap.health.health.storemodel.viewmodel;

import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.yfl;

/* loaded from: classes10.dex */
public abstract class StoreViewModel extends BaseViewModel implements fra {
    public final String j = "StoreRealize";
    public OLiveData<yfl> k;

    @Override // com.oplus.aiunit.vision.fra
    public void callBack(Long l, Object obj) {
        f2b.o("StoreRealize", "fetchLastDataTime callback:" + l);
        r().postValue(new yfl(l.longValue(), obj));
    }

    public <T extends StoreViewModel> OLiveData<yfl> o(T t) {
        t.p(this);
        return r();
    }

    public abstract void p(fra fraVar);

    public OLiveData<yfl> r() {
        if (this.k == null) {
            this.k = new OLiveData<>();
        }
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.fra
    public void callBack(Long l) {
        f2b.o("StoreRealize", "fetchLastDataTime callback:" + l);
        r().postValue(new yfl(l.longValue(), null));
    }
}
