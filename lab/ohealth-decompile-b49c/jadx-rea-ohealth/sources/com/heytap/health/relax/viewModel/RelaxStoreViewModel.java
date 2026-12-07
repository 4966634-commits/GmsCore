package com.heytap.health.relax.viewModel;

import android.annotation.SuppressLint;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.relax.RelaxStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.storemodel.viewmodel.StoreViewModel;
import com.heytap.health.relax.viewModel.RelaxStoreViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.rtg;
import java.util.List;

/* loaded from: classes11.dex */
public class RelaxStoreViewModel extends StoreViewModel {
    public static /* synthetic */ void s(fra fraVar, CommonBackBean commonBackBean) {
        if (commonBackBean.getObj() != null) {
            List list = (List) commonBackBean.getObj();
            if (list.size() > 0) {
                long jA = h55.a(((RelaxStat) list.get(0)).getDate());
                rtg.c("RelaxStoreViewModel", "fetchLastDataTime result:" + jA);
                fraVar.callBack(Long.valueOf(jA));
                return;
            }
        }
        fraVar.callBack(Long.MIN_VALUE);
    }

    public static /* synthetic */ void t(fra fraVar, Throwable th) {
        rtg.b("RelaxStoreViewModel", "fetchLastDataTime error:" + th.toString());
        fraVar.callBack(Long.MIN_VALUE);
    }

    @Override // com.heytap.health.health.storemodel.viewmodel.StoreViewModel
    @SuppressLint({"CheckResult"})
    public void p(final fra fraVar) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1025);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(1);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).b(new a04() { // from class: com.oplus.aiunit.vision.lug
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                RelaxStoreViewModel.s(fraVar, (CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.mug
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                RelaxStoreViewModel.t(fraVar, (Throwable) obj);
            }
        });
    }
}
