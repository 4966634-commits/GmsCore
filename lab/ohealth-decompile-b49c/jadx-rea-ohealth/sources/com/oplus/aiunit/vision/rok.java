package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSportStat;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.List;

/* loaded from: classes11.dex */
public class rok {
    public OneTimeSportStat a = null;

    public class a extends yv0<CommonBackBean> {
        public final /* synthetic */ MutableLiveData i;

        public a(MutableLiveData mutableLiveData) {
            this.i = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            if (commonBackBean == null) {
                this.i.postValue(new SportRecord());
                return;
            }
            List list = (List) commonBackBean.getObj();
            if (bwa.a(list)) {
                this.i.postValue(new SportRecord());
            } else {
                this.i.postValue((SportRecord) list.get(0));
            }
        }
    }

    public void a(MutableLiveData<SportRecord> mutableLiveData) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(hnh.l().t("user_ssoid"));
        dataReadOption.setStartTime(0L);
        dataReadOption.setEndTime(System.currentTimeMillis());
        dataReadOption.setReadSportMode(-2);
        dataReadOption.setDataTable(1003);
        dataReadOption.setGroupUnitType(8);
        dataReadOption.setSortOrder(0);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).subscribe(new a(mutableLiveData));
    }
}
