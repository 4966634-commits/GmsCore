package com.heytap.health.cervical_vertebra.viewmodel;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpine;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.cervical_vertebra.viewmodel.CSStoreViewModel;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.storemodel.viewmodel.StoreViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.hnh;
import java.util.List;

/* loaded from: classes8.dex */
public class CSStoreViewModel extends StoreViewModel {
    public static /* synthetic */ void s(fra fraVar, CommonBackBean commonBackBean) {
        if (commonBackBean.getObj() != null) {
            f2b.o("CSStoreViewModel", "fetchLastDataTime result:" + commonBackBean.getObj().toString());
            List list = (List) commonBackBean.getObj();
            if (list.size() > 0) {
                long startTimestamp = ((CervicalSpine) list.get(0)).getStartTimestamp();
                f2b.o("CSStoreViewModel", "fetchLastDataTime result: timestamp is " + startTimestamp);
                fraVar.callBack(Long.valueOf(startTimestamp));
                return;
            }
        }
        fraVar.callBack(Long.MIN_VALUE);
    }

    public static /* synthetic */ void t(fra fraVar, Throwable th) {
        f2b.g("CSStoreViewModel", "fetchLastDataTime error:" + th.getMessage());
        fraVar.callBack(Long.MIN_VALUE);
    }

    @Override // com.heytap.health.health.storemodel.viewmodel.StoreViewModel
    @SuppressLint({"CheckResult"})
    public void p(@NonNull final fra fraVar) {
        f2b.c("CSStoreViewModel", "fetchLastDataTime");
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1057);
        dataReadOption.setSortOrder(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).b(new a04() { // from class: com.oplus.aiunit.vision.qj2
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                CSStoreViewModel.s(fraVar, (CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.rj2
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                CSStoreViewModel.t(fraVar, (Throwable) obj);
            }
        });
    }
}
