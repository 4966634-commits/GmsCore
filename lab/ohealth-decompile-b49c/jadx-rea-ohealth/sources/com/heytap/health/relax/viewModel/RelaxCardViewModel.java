package com.heytap.health.relax.viewModel;

import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.relax.Relax;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.xtg;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class RelaxCardViewModel extends BaseViewModel {
    public final xtg j = new xtg();
    public final OLiveData<List<Relax>> k = new OLiveData<>();

    public void r(long j, long j2) {
        n(this.j.a(j, j2).b(new a04() { // from class: com.oplus.aiunit.vision.dsg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.t((CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.esg
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                rtg.b("RelaxCardViewModel", "fetchCardData failed, " + ((Throwable) obj).toString());
            }
        }));
    }

    public OLiveData<List<Relax>> s() {
        return this.k;
    }

    public final /* synthetic */ void t(CommonBackBean commonBackBean) throws Throwable {
        List<Relax> arrayList = (List) commonBackBean.getObj();
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.k.postValue(arrayList);
    }
}
