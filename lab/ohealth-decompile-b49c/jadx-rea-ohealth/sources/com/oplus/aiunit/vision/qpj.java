package com.oplus.aiunit.vision;

import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.option.DataReadOption;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class qpj {
    public final String a = "SnoreRepository";

    public static /* synthetic */ List a(CommonBackBean commonBackBean) {
        return (commonBackBean.getErrorCode() != 0 || commonBackBean.getObj() == null) ? new ArrayList() : (List) commonBackBean.getObj();
    }

    public static /* synthetic */ List b(Throwable th) {
        return new ArrayList();
    }

    public ocd<List<BloodOxygenSaturation>> c(long j, long j2) {
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setDataTable(1014);
        dataReadOption.setStartTime(j);
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setEndTime(j2);
        dataReadOption.setSortOrder(0);
        dataReadOption.setReadHealthDataType(0);
        return SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).e0(new g98() { // from class: com.oplus.aiunit.vision.opj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return qpj.a((CommonBackBean) obj);
            }
        }).n0(new g98() { // from class: com.oplus.aiunit.vision.ppj
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return qpj.b((Throwable) obj);
            }
        });
    }
}
