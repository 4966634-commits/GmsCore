package com.heytap.health.sport.viewmodel;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.storemodel.viewmodel.StoreViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.v2b;
import java.util.List;

/* loaded from: classes11.dex */
public class StepStoreViewModel extends StoreViewModel {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(fra fraVar, CommonBackBean commonBackBean) throws Throwable {
        if (commonBackBean.getObj() != null) {
            v2b.e("StoreRealize", "fetchLastDataTime result:" + commonBackBean.getObj().toString());
            List list = (List) commonBackBean.getObj();
            if (list.size() > 0) {
                long jA = h55.a(((SportDataStat) list.get(0)).getDate());
                f2b.o("StoreRealize", "fetchHeartRateDayLastData result:" + jA);
                fraVar.callBack(Long.valueOf(jA), list.get(0));
                return;
            }
        }
        fraVar.callBack(Long.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(fra fraVar, Throwable th) throws Throwable {
        f2b.g("StoreRealize", "fetchLastDataTime error:" + th.getMessage());
        fraVar.callBack(Long.MIN_VALUE);
    }

    @Override // com.heytap.health.health.storemodel.viewmodel.StoreViewModel
    @SuppressLint({"CheckResult"})
    public void p(@NonNull final fra fraVar) {
        String ssoid = bm.a().getSsoid();
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(ssoid);
        dataReadOption.setStartTime(SlicePageUtil.CHART_DETAILS_START_TIME);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setCount(1);
        dataReadOption.setDataTable(1002);
        dataReadOption.setGroupUnitType(4);
        dataReadOption.setSortOrder(1);
        dataReadOption.setReadSportMode(-2);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).b(new a04() { // from class: com.oplus.aiunit.vision.iel
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.u(fraVar, (CommonBackBean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.jel
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.v(fraVar, (Throwable) obj);
            }
        });
    }
}
