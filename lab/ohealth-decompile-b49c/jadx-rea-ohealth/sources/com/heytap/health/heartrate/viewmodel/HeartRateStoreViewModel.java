package com.heytap.health.heartrate.viewmodel;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HeartRateDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.storemodel.viewmodel.StoreViewModel;
import com.heytap.health.heartrate.viewmodel.HeartRateStoreViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.sm8;
import com.oplus.aiunit.vision.v2b;
import java.util.List;

/* loaded from: classes10.dex */
public class HeartRateStoreViewModel extends StoreViewModel {
    public static /* synthetic */ void s(fra fraVar, CommonBackBean commonBackBean) {
        if (commonBackBean.getObj() != null) {
            String str = "fetchLastDataTime result:" + commonBackBean.getObj().toString();
            f2b.c("HeartRateStoreViewModel", str);
            v2b.e("HeartRateStoreViewModel", str);
            List list = (List) commonBackBean.getObj();
            if (list.size() > 0) {
                long jA = h55.a(((HeartRateDataStat) list.get(0)).getDate());
                sm8.c("HeartRateStoreViewModel", "fetchLastDataTime result: timestamp is " + jA);
                fraVar.callBack(Long.valueOf(jA));
                return;
            }
        }
        fraVar.callBack(Long.MIN_VALUE);
    }

    public static /* synthetic */ void t(fra fraVar, Throwable th) {
        sm8.b("HeartRateStoreViewModel", "fetchLastDataTime error:" + th.getMessage());
        fraVar.callBack(Long.MIN_VALUE);
    }

    @Override // com.heytap.health.health.storemodel.viewmodel.StoreViewModel
    @SuppressLint({"CheckResult"})
    public void p(@NonNull final fra fraVar) {
        String ssoid = bm.a().getSsoid();
        f2b.c("HeartRateStoreViewModel", "fetchLastDataTime ssoid is " + ssoid);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1009);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).b(new a04() { // from class: com.oplus.aiunit.vision.o99
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                HeartRateStoreViewModel.s(fraVar, (CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.p99
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                HeartRateStoreViewModel.t(fraVar, (Throwable) obj);
            }
        });
    }
}
