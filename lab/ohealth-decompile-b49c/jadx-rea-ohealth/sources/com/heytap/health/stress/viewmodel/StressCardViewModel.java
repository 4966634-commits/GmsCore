package com.heytap.health.stress.viewmodel;

import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.stress.Stress;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.rnl;
import com.oplus.aiunit.vision.unl;
import java.util.List;

/* loaded from: classes11.dex */
public class StressCardViewModel extends BaseViewModel {
    public final unl j = new unl();
    public final OLiveData<List<Stress>> k = new OLiveData<>();

    public void r(long j, long j2) {
        n(this.j.b(bm.a().getSsoid(), j, j2, -1, 0).b(new a04() { // from class: com.oplus.aiunit.vision.iil
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.t((CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.jil
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.u((Throwable) obj);
            }
        }));
    }

    public OLiveData<List<Stress>> s() {
        return this.k;
    }

    public final /* synthetic */ void t(CommonBackBean commonBackBean) throws Throwable {
        List<Stress> list = (List) commonBackBean.getObj();
        if (list == null || list.isEmpty()) {
            rnl.c("StressCardViewModel", "fetchStressCardData, data is null");
            this.k.postValue(null);
            return;
        }
        rnl.c("StressCardViewModel", "fetchStressCardData, size = " + list.size());
        this.k.postValue(list);
    }

    public final /* synthetic */ void u(Throwable th) throws Throwable {
        rnl.b("StressCardViewModel", "fetchStressCardData failed, " + th.getMessage());
        this.k.postValue(null);
    }
}
