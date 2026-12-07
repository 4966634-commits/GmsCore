package com.heytap.health.sleep.disturb.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.sleep.disturb.bean.RankItem;
import com.heytap.health.sleep.disturb.viewmodel.UsageRankViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.oe6;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.uc6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public class UsageRankViewModel extends BaseViewModel {
    public final oe6 j = new oe6();
    public final MutableLiveData<List<RankItem>> k = new MutableLiveData<>();

    public static /* synthetic */ List o(int i, CommonBackBean commonBackBean) {
        List arrayList = (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? new ArrayList() : (List) commonBackBean.getObj();
        jd6.c("UsageRankViewModel", "fetchTopApps disturbStatList size = " + arrayList.size());
        return arrayList.isEmpty() ? new ArrayList() : uc6.h(arrayList, 0, i);
    }

    public void s(long j, long j2, final int i, int i2) {
        jd6.c("UsageRankViewModel", "fetchTopApps startTime = " + h55.t(j, "yyy-MMM-dd HH:mm") + ", endTime = " + op9.d(j2, "yyy-MMM-dd HH:mm"));
        n((i2 == 1 ? this.j.e(4, j, j2) : this.j.c(11, j, j2)).e0(new g98() { // from class: com.oplus.aiunit.vision.a5o
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return UsageRankViewModel.o(i, (CommonBackBean) obj);
            }
        }).b(new a04() { // from class: com.oplus.aiunit.vision.b5o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.u((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.c5o
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.v((Throwable) obj);
            }
        }));
    }

    public MutableLiveData<List<RankItem>> t() {
        return this.k;
    }

    public final /* synthetic */ void u(List list) throws Throwable {
        jd6.c("UsageRankViewModel", "fetchTopApps rankItemList size = " + list.size());
        this.k.postValue(list);
    }

    public final /* synthetic */ void v(Throwable th) throws Throwable {
        jd6.b("UsageRankViewModel", "fetchTopApps failed, message : " + th.getMessage());
        this.k.postValue(Collections.EMPTY_LIST);
    }
}
